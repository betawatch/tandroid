// default package

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ShapeDrawable;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.RelativeDateTimeFormatter;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.FrameMetrics;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.List;
import j$.util.function.Predicate$-CC;
import j$.util.stream.Collectors;
import j$.util.stream.IntStream;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.zip.CRC32;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dj0 {
    public static void A(Window window, os5 os5Var) {
        window.removeOnFrameMetricsAvailableListener(os5Var);
    }

    public static void B(String str, ArrayList arrayList) {
        int i;
        int i2;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        a.l();
        int length = str != null ? str.length() : 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wcc wccVar = (wcc) arrayList.get(i3);
            if (wccVar == null || (i = wccVar.offset) < 0 || i > length || (i2 = wccVar.length) <= 0 || i2 > length - i || ((wccVar instanceof xcc) && ((xcc) wccVar).user_id == null)) {
                arrayList.clear();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.Window$OnFrameMetricsAvailableListener, os5] */
    public static os5 C(Window window, final ik3 ik3Var) {
        ?? r0 = new Window.OnFrameMetricsAvailableListener() { // from class: os5
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                ik3.this.a(Long.valueOf(frameMetrics.getMetric(8)));
            }
        };
        window.addOnFrameMetricsAvailableListener(r0, new Handler(Looper.getMainLooper()));
        return r0;
    }

    public static void a(lwb lwbVar, lwb lwbVar2) {
        if ((lwbVar2 instanceof vwb) && (lwbVar instanceof vwb)) {
            vwb vwbVar = (vwb) lwbVar2;
            vwb vwbVar2 = (vwb) lwbVar;
            int i = vwbVar.flags;
            if ((i & 16) == 0 && (vwbVar2.flags & 16) != 0 && vwbVar.id == vwbVar2.id) {
                vwbVar.stream_dc_id = vwbVar2.stream_dc_id;
                vwbVar.flags = i | 16;
            }
            if (vwbVar.min) {
                vwbVar.can_change_join_muted = vwbVar2.can_change_join_muted;
                vwbVar.can_start_video = vwbVar2.can_start_video;
                vwbVar.creator = vwbVar2.creator;
                vwbVar.can_change_messages_enabled = vwbVar2.can_change_messages_enabled;
            }
        }
    }

    public static boolean b(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static void c(aoc aocVar, long j) {
        if (aocVar != null) {
            int size = aocVar.answers.size();
            for (int i = 0; i < size; i++) {
                aocVar.answers.get(i).unshuffled_index = i;
            }
            if (aocVar.creator || !aocVar.shuffle_answers) {
                return;
            }
            CRC32 crc32 = new CRC32();
            int size2 = aocVar.answers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                boc bocVar = aocVar.answers.get(i2);
                if (bocVar.option != null) {
                    crc32.reset();
                    String l = Long.toString(j);
                    Charset charset = StandardCharsets.UTF_8;
                    crc32.update(l.getBytes(charset));
                    crc32.update(bocVar.option);
                    crc32.update(Long.toString(aocVar.id).getBytes(charset));
                    bocVar.shuffle_hash = crc32.getValue();
                }
            }
            ArrayList<boc> arrayList = new ArrayList<>(aocVar.answers);
            aocVar.shuffled_answers = arrayList;
            List.-EL.sort(arrayList, new et9((byte) 26));
        }
    }

    public static IntStream d(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
        return convert;
    }

    public static IntStream e(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        return convert;
    }

    public static Context f(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static LocaleList g(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    public static String h(File file) {
        try {
            StorageManager storageManager = (StorageManager) a.b.getSystemService("storage");
            StorageVolume storageVolume = storageManager != null ? storageManager.getStorageVolume(file) : null;
            if (storageVolume != null) {
                return storageVolume.getDescription(a.b);
            }
            return null;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static ArrayList i(Class cls, java.util.List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Object obj : list) {
                if (cls.isInstance(obj)) {
                    arrayList.add(cls.cast(obj));
                }
            }
        }
        return arrayList;
    }

    public static Object j(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (cls.isInstance(obj)) {
                return cls.cast(obj);
            }
        }
        return null;
    }

    public static String k(long j, Locale locale) {
        RelativeDateTimeFormatter.RelativeUnit relativeUnit;
        RelativeDateTimeFormatter relativeDateTimeFormatter = RelativeDateTimeFormatter.getInstance(locale);
        boolean z = j > 0;
        long max = Math.max(1L, Math.round(Math.abs(j) / 1000.0d));
        if (max < 60) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.SECONDS;
        } else if (max < 3600) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MINUTES;
            max = Math.round(max / 60.0d);
        } else if (max < 86400) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.HOURS;
            max = Math.round(max / 3600.0d);
        } else if (max < 2592000) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.DAYS;
            max = Math.round(max / 86400.0d);
        } else if (max < 31536000) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MONTHS;
            max = Math.round(max / 2592000.0d);
        } else {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.YEARS;
            max = Math.round(max / 3.1536E7d);
        }
        return relativeDateTimeFormatter.format(max, z ? RelativeDateTimeFormatter.Direction.NEXT : RelativeDateTimeFormatter.Direction.LAST, relativeUnit);
    }

    public static SpannableStringBuilder l(String str) {
        try {
            byte b = 16;
            Spanned fromHtml = Build.VERSION.SDK_INT >= 24 ? Html.fromHtml("<inject>" + str + "</inject>", 63, null, new ow2(new qii(b))) : Html.fromHtml("<inject>" + str + "</inject>", null, new ow2(new qii(b)));
            if (fromHtml == null) {
                return null;
            }
            Object[] spans = fromHtml.getSpans(0, fromHtml.length(), Object.class);
            ArrayList arrayList = new ArrayList(spans.length);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : spans) {
                int spanStart = fromHtml.getSpanStart(obj);
                int spanEnd = fromHtml.getSpanEnd(obj);
                if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if ((style & 1) > 0) {
                        bdc bdcVar = new bdc();
                        bdcVar.offset = spanStart;
                        bdcVar.length = spanEnd - spanStart;
                        arrayList.add(bdcVar);
                    }
                    if ((style & 2) > 0) {
                        mdc mdcVar = new mdc();
                        mdcVar.offset = spanStart;
                        mdcVar.length = spanEnd - spanStart;
                        arrayList.add(mdcVar);
                    }
                } else if (obj instanceof UnderlineSpan) {
                    wdc wdcVar = new wdc();
                    wdcVar.offset = spanStart;
                    wdcVar.length = spanEnd - spanStart;
                    arrayList.add(wdcVar);
                } else if (obj instanceof StrikethroughSpan) {
                    tdc tdcVar = new tdc();
                    tdcVar.offset = spanStart;
                    tdcVar.length = spanEnd - spanStart;
                    arrayList.add(tdcVar);
                } else if (obj instanceof pw2) {
                    pw2 pw2Var = (pw2) obj;
                    byte b2 = pw2Var.a;
                    if (b2 == 0) {
                        sdc sdcVar = new sdc();
                        sdcVar.offset = spanStart;
                        sdcVar.length = spanEnd - spanStart;
                        arrayList.add(sdcVar);
                    } else if (b2 == 1) {
                        if (TextUtils.isEmpty(pw2Var.b)) {
                            rdc rdcVar = new rdc();
                            rdcVar.offset = spanStart;
                            rdcVar.length = spanEnd - spanStart;
                            arrayList.add(rdcVar);
                        } else {
                            arrayList2.add(pw2Var);
                        }
                    } else if (b2 == 2 || b2 == 3) {
                        arrayList3.add(pw2Var);
                    }
                } else if (obj instanceof pn) {
                    fdc fdcVar = new fdc();
                    pn pnVar = (pn) obj;
                    fdcVar.document_id = pnVar.documentId;
                    fdcVar.document = pnVar.document;
                    fdcVar.offset = spanStart;
                    fdcVar.length = spanEnd - spanStart;
                    arrayList.add(fdcVar);
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fromHtml.toString());
            ut6.j(arrayList, spannableStringBuilder, spannableStringBuilder, -1);
            for (Object obj2 : spans) {
                if (obj2 instanceof URLSpan) {
                    int spanStart2 = fromHtml.getSpanStart(obj2);
                    int spanEnd2 = fromHtml.getSpanEnd(obj2);
                    String charSequence = fromHtml.subSequence(spanStart2, spanEnd2).toString();
                    String url = ((URLSpan) obj2).getURL();
                    if (charSequence.equals(url)) {
                        spannableStringBuilder.setSpan(new URLSpan(url), spanStart2, spanEnd2, 33);
                    } else {
                        spannableStringBuilder.setSpan(new fff(url, null), spanStart2, spanEnd2, 33);
                    }
                }
            }
            ut6.a(arrayList, spannableStringBuilder, null);
            for (int i = 0; i < arrayList2.size(); i++) {
                pw2 pw2Var2 = (pw2) arrayList2.get(i);
                int spanStart3 = fromHtml.getSpanStart(pw2Var2);
                int spanEnd3 = fromHtml.getSpanEnd(pw2Var2);
                spannableStringBuilder.setSpan(new uj2(pw2Var2.b, spannableStringBuilder.subSequence(spanStart3, spanEnd3).toString(), true), spanStart3, spanEnd3, 33);
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                pw2 pw2Var3 = (pw2) arrayList3.get(i2);
                d39.e(spannableStringBuilder, fromHtml.getSpanStart(pw2Var3), fromHtml.getSpanEnd(pw2Var3), pw2Var3.a == 3);
            }
            return spannableStringBuilder;
        } catch (Exception e) {
            xc4.e("Html.fromHtml", e);
            return null;
        }
    }

    public static File m(Context context) {
        return context.createDeviceProtectedStorageContext().getCodeCacheDir();
    }

    public static dsb n(cwc cwcVar) {
        dsb dsbVar = cwcVar.sticker;
        ArrayList<ewc> arrayList = cwcVar.attributes;
        if (arrayList != null && dsbVar == null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ewc ewcVar = arrayList.get(i);
                i++;
                ewc ewcVar2 = ewcVar;
                if (ewcVar2 instanceof swc) {
                    return ((swc) ewcVar2).document;
                }
            }
        }
        return dsbVar;
    }

    public static DecimalFormatSymbols o(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }

    public static LocaleList p(Configuration configuration) {
        return configuration.getLocales();
    }

    public static String q(job jobVar) {
        if (jobVar instanceof kob) {
            return ((kob) jobVar).emoticon;
        }
        if (jobVar instanceof lob) {
            return ((lob) jobVar).gift.title;
        }
        return null;
    }

    public static boolean r(Object obj, Class... clsArr) {
        if (obj != null) {
            for (Class cls : clsArr) {
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean s(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static void t(bf bfVar, o11 o11Var, TLObject tLObject, final int i, Activity activity, m0c m0cVar, bvb bvbVar) {
        ConferenceCall conferenceCall;
        lwb lwbVar;
        LaunchActivity launchActivity;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (o11Var != null) {
            o11Var.b();
        }
        if (!(tLObject instanceof hsd)) {
            if (bvbVar != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(bvbVar.text)) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        sr2.u(null, 2131748537, d41.b0(T), R.raw.error, 36);
                        return;
                    }
                    return;
                }
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    d41.b0(T2).f0(bvbVar, false);
                    return;
                }
                return;
            }
            return;
        }
        hsd hsdVar = (hsd) tLObject;
        rd7.w1(i).o4(hsdVar.users, false);
        rd7.w1(i).h4(hsdVar.chats, false);
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (lwbVar = conferenceCall.groupCall) != null && hsdVar.call.id == lwbVar.id && (launchActivity = LaunchActivity.N1) != null) {
            vb5.O0(launchActivity, l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
            return;
        }
        ArrayList<pwb> arrayList = hsdVar.participants;
        e53 e53Var = new e53();
        ny0 ny0Var = new ny0(1, (ave) e53Var, (Context) activity, false);
        ny0Var.D();
        LinearLayout n = vd4.n(activity, 1);
        n.setPadding(pm.M(14.0f), 0, pm.M(14.0f), pm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(80.0f);
        int i2 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i2, e53Var));
        bwe M2 = fwe.M(i2);
        frameLayout.setBackground(I);
        fwe.j(frameLayout, I, M2, null, e53Var);
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.filled_calls_users);
        frameLayout.addView(imageView, f2i.e(56, 56, 17));
        n.addView(frameLayout, f2i.t(80, 80, 1, 2, 21, 2, 13));
        int i3 = eve.A6;
        x76 a = wdi.a(activity, 20.0f, i3, true, e53Var);
        a.setText(md6.M0(2131749104, null));
        a.setGravity(17);
        n.addView(a, f2i.t(-1, -2, 1, 2, 0, 2, 4));
        java.util.List list = (java.util.List) Collection.-EL.stream(arrayList).map(new p10((byte) 9)).filter(new Predicate() { // from class: od5
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$-CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$-CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$-CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Long l = (Long) obj;
                return (l.longValue() == yhf.h(i).e() || l.longValue() == 0) ? false : true;
            }
        }).collect(Collectors.toList());
        boolean isEmpty = list.isEmpty();
        x76 a2 = wdi.a(activity, 14.0f, i3, false, e53Var);
        a2.setText(pm.X2(md6.M0(2131749110, null)));
        a2.setGravity(17);
        a2.setMaxWidth(yh5.a(a2.getText(), a2.getPaint()));
        n.addView(a2, f2i.t(-1, -2, 1, 2, 0, 2, 23));
        if (!isEmpty) {
            View view = new View(activity);
            view.setBackgroundColor(-14012362);
            n.addView(view, f2i.n(0.66f, -1, 7, 0, 0, 0, 0));
            ce0 ce0Var = new ce0(activity, false);
            ce0Var.setCentered(true);
            ce0Var.setSize(pm.M(38.0f));
            int min = Math.min(3, list.size());
            ce0Var.setCount(min);
            for (int i4 = 0; i4 < min; i4++) {
                ce0Var.b(i4, i, rd7.w1(i).b2((Long) list.get(i4)));
            }
            ce0Var.a(false);
            n.addView(ce0Var, f2i.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
            x76 a3 = wdi.a(activity, 14.0f, eve.A6, false, e53Var);
            a3.setGravity(17);
            if (list.size() == 1) {
                a3.setText(pm.X2(md6.a0(null, null, 2131749106, pth.r(i, ((Long) list.get(0)).longValue()))));
            } else if (list.size() == 2) {
                a3.setText(pm.X2(md6.a0(null, null, 2131749105, pth.r(i, ((Long) list.get(0)).longValue()), pth.r(i, ((Long) list.get(1)).longValue()))));
            } else {
                a3.setText(pm.X2(md6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', pth.r(i, ((Long) list.get(0)).longValue()), pth.r(i, ((Long) list.get(1)).longValue()))));
            }
            a3.setMaxWidth(yh5.a(a3.getText(), a3.getPaint()));
            n.addView(a3, f2i.t(-1, -2, 1, 2, 0, 2, 25));
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i5 = eve.c6;
        km9 W = eve.W(eve.u0(i5, e53Var), 20, 20);
        bwe M3 = fwe.M(i5);
        linearLayout.setBackground(W);
        fwe.j(linearLayout, W, null, M3, e53Var);
        cg2 cg2Var = new cg2(24, e53Var, activity);
        cg2Var.b(eve.b7, eve.d7, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(rd7.g1().getBoolean("callmiconstart", true), false);
        cg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(cg2Var, f2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        fwe.X(textView, eve.d5, e53Var);
        s98.l(14.0f, 1, 2131749111, textView, null);
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        n.addView(linearLayout, f2i.t(-2, 38, 1, 0, 4, 0, 12));
        bai.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new gz4(cg2Var, (byte) 7));
        e61 e61Var = new e61(e53Var, activity, true);
        e61Var.setRoundRadius(24);
        e61Var.i(md6.M0(2131749112, null), false, true);
        n.addView(e61Var, f2i.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
        ny0Var.Q = n;
        e61Var.setOnClickListener(new ac2(ny0Var, activity, cg2Var, i, m0cVar, (byte) 2));
        ny0Var.D();
        ny0Var.show();
    }

    public static void v(View view, String str) {
        int i;
        str.getClass();
        i = 0;
        switch (str) {
            case "col-resize":
            case "ew-resize":
            case "e-resize":
            case "w-resize":
                i = 1014;
                break;
            case "se-resize":
            case "nw-resize":
            case "nwse-resize":
                i = 1017;
                break;
            case "n-resize":
            case "s-resize":
            case "row-resize":
            case "ns-resize":
                i = 1015;
                break;
            case "vertical-text":
                i = 1009;
                break;
            case "progress":
            case "wait":
                i = 1004;
                break;
            case "ne-resize":
            case "sw-resize":
            case "nesw-resize":
                i = 1016;
                break;
            case "pointer":
                i = 1002;
                break;
            case "zoom-in":
                i = 1018;
                break;
            case "cell":
                i = 1006;
                break;
            case "copy":
                i = 1011;
                break;
            case "grab":
                i = 1020;
                break;
            case "help":
                i = 1003;
                break;
            case "move":
            case "all-scroll":
                i = 1013;
                break;
            case "none":
                break;
            case "text":
                i = 1008;
                break;
            case "grabbing":
                i = 1021;
                break;
            case "alias":
                i = 1010;
                break;
            case "not-allowed":
            case "no-drop":
                i = 1012;
                break;
            case "zoom-out":
                i = 1019;
                break;
            case "context-menu":
                i = 1001;
                break;
            case "crosshair":
                i = 1007;
                break;
            default:
                view.setPointerIcon(null);
                return;
        }
        view.setPointerIcon(PointerIcon.getSystemIcon(view.getContext(), i));
    }

    public static void w(Notification.Action.Builder builder, boolean z) {
        builder.setAllowGeneratedReplies(z);
    }

    public static void x(Notification.Builder builder) {
        builder.setRemoteInputHistory(null);
    }

    public static void y(Activity activity, int i, String str, o11 o11Var) {
        bf bfVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        m0c m0cVar = new m0c();
        m0cVar.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            j0c j0cVar = conferenceCall.inputGroupCall;
            if ((j0cVar instanceof m0c) && TextUtils.equals(j0cVar.slug, m0cVar.slug) && (launchActivity = LaunchActivity.N1) != null) {
                vb5.O0(launchActivity, l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (o11Var == null) {
            bf bfVar2 = new bf(3, null, activity);
            bfVar2.r(300L);
            bfVar = bfVar2;
        } else {
            bfVar = null;
        }
        eke ekeVar = new eke();
        ekeVar.call = m0cVar;
        ekeVar.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(ekeVar, new gv0((KeyEvent.Callback) bfVar, (Object) o11Var, i, (Object) activity, (Object) m0cVar, (byte) 4));
        if (o11Var != null) {
            o11Var.b = new ss2(i, sendRequest, (byte) 4);
            o11Var.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c1c z(fec fecVar) {
        k1c k1cVar;
        if (fecVar instanceof gfc) {
            y1c y1cVar = new y1c();
            y1cVar.address = fecVar.address;
            y1cVar.title = fecVar.title;
            y1cVar.provider = fecVar.provider;
            y1cVar.venue_id = fecVar.venue_id;
            y1cVar.venue_type = "";
            k1cVar = y1cVar;
        } else if (fecVar instanceof qec) {
            j1c j1cVar = new j1c();
            j1cVar.period = fecVar.period;
            int i = j1cVar.flags;
            int i2 = i | 2;
            j1cVar.flags = i2;
            int i3 = fecVar.heading;
            if (i3 != 0) {
                j1cVar.heading = i3;
                i2 = i | 6;
                j1cVar.flags = i2;
            }
            int i4 = fecVar.proximity_notification_radius;
            k1cVar = j1cVar;
            if (i4 != 0) {
                j1cVar.proximity_notification_radius = i4;
                j1cVar.flags = i2 | 8;
                k1cVar = j1cVar;
            }
        } else {
            k1cVar = new k1c();
        }
        h0c h0cVar = new h0c();
        k1cVar.geo_point = h0cVar;
        dwb dwbVar = fecVar.geo;
        h0cVar.lat = dwbVar.lat;
        h0cVar._long = dwbVar._long;
        return k1cVar;
    }
}
