// default package

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ShapeDrawable;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.RelativeDateTimeFormatter;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.TextUtils;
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
import j$.util.function.Predicate$-CC;
import j$.util.stream.Collectors;
import j$.util.stream.IntStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ej0 {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static IntStream b(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
        return convert;
    }

    public static IntStream c(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        return convert;
    }

    public static Context d(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static LocaleList e(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    public static String f(File file) {
        try {
            StorageManager storageManager = (StorageManager) a.b.getSystemService("storage");
            StorageVolume storageVolume = storageManager != null ? storageManager.getStorageVolume(file) : null;
            if (storageVolume != null) {
                return storageVolume.getDescription(a.b);
            }
            return null;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static String g(long j, Locale locale) {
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

    public static File h(Context context) {
        return context.createDeviceProtectedStorageContext().getCodeCacheDir();
    }

    public static DecimalFormatSymbols i(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }

    public static LocaleList j(Configuration configuration) {
        return configuration.getLocales();
    }

    public static boolean k(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static void l(bf bfVar, t11 t11Var, TLObject tLObject, final int i, Activity activity, f2c f2cVar, jxb jxbVar) {
        ConferenceCall conferenceCall;
        tyb tybVar;
        LaunchActivity launchActivity;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (t11Var != null) {
            t11Var.b();
        }
        if (!(tLObject instanceof csd)) {
            if (jxbVar != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        os2.v(null, 2131748537, j41.b0(T), R.raw.error, 36);
                        return;
                    }
                    return;
                }
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    j41.b0(T2).f0(jxbVar, false);
                    return;
                }
                return;
            }
            return;
        }
        csd csdVar = (csd) tLObject;
        gg7.w1(i).o4(csdVar.users, false);
        gg7.w1(i).h4(csdVar.chats, false);
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (tybVar = conferenceCall.groupCall) != null && csdVar.call.id == tybVar.id && (launchActivity = LaunchActivity.N1) != null) {
            rd5.O0(launchActivity, l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
            return;
        }
        ArrayList<xyb> arrayList = csdVar.participants;
        j63 j63Var = new j63();
        sy0 sy0Var = new sy0(1, (wue) j63Var, (Context) activity, false);
        sy0Var.D();
        LinearLayout n = of4.n(activity, 1);
        n.setPadding(pm.M(14.0f), 0, pm.M(14.0f), pm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(80.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i2, j63Var));
        xve M2 = bwe.M(i2);
        frameLayout.setBackground(I);
        bwe.j(frameLayout, I, M2, null, j63Var);
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.filled_calls_users);
        frameLayout.addView(imageView, g2i.e(56, 56, 17));
        n.addView(frameLayout, g2i.t(80, 80, 1, 2, 21, 2, 13));
        int i3 = ave.A6;
        aa6 a = nci.a(activity, 20.0f, i3, true, j63Var);
        a.setText(rf6.M0(2131749104, null));
        a.setGravity(17);
        n.addView(a, g2i.t(-1, -2, 1, 2, 0, 2, 4));
        List list = (List) Collection.-EL.stream(arrayList).map(new q10((byte) 9)).filter(new Predicate() { // from class: kf5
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
                return (l.longValue() == zhf.h(i).e() || l.longValue() == 0) ? false : true;
            }
        }).collect(Collectors.toList());
        boolean isEmpty = list.isEmpty();
        aa6 a2 = nci.a(activity, 14.0f, i3, false, j63Var);
        a2.setText(pm.X2(rf6.M0(2131749110, null)));
        a2.setGravity(17);
        a2.setMaxWidth(wj5.a(a2.getText(), a2.getPaint()));
        n.addView(a2, g2i.t(-1, -2, 1, 2, 0, 2, 23));
        if (!isEmpty) {
            View view = new View(activity);
            view.setBackgroundColor(-14012362);
            n.addView(view, g2i.n(0.66f, -1, 7, 0, 0, 0, 0));
            de0 de0Var = new de0(activity, false);
            de0Var.setCentered(true);
            de0Var.setSize(pm.M(38.0f));
            int min = Math.min(3, list.size());
            de0Var.setCount(min);
            for (int i4 = 0; i4 < min; i4++) {
                de0Var.b(i4, i, gg7.w1(i).b2((Long) list.get(i4)));
            }
            de0Var.a(false);
            n.addView(de0Var, g2i.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
            aa6 a3 = nci.a(activity, 14.0f, ave.A6, false, j63Var);
            a3.setGravity(17);
            if (list.size() == 1) {
                a3.setText(pm.X2(rf6.a0(null, null, 2131749106, nth.r(i, ((Long) list.get(0)).longValue()))));
            } else if (list.size() == 2) {
                a3.setText(pm.X2(rf6.a0(null, null, 2131749105, nth.r(i, ((Long) list.get(0)).longValue()), nth.r(i, ((Long) list.get(1)).longValue()))));
            } else {
                a3.setText(pm.X2(rf6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', nth.r(i, ((Long) list.get(0)).longValue()), nth.r(i, ((Long) list.get(1)).longValue()))));
            }
            a3.setMaxWidth(wj5.a(a3.getText(), a3.getPaint()));
            n.addView(a3, g2i.t(-1, -2, 1, 2, 0, 2, 25));
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i5 = ave.c6;
        rq9 W = ave.W(ave.u0(i5, j63Var), 20, 20);
        xve M3 = bwe.M(i5);
        linearLayout.setBackground(W);
        bwe.j(linearLayout, W, null, M3, j63Var);
        xg2 xg2Var = new xg2(24, j63Var, activity);
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(gg7.g1().getBoolean("callmiconstart", true), false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        bwe.X(textView, ave.d5, j63Var);
        os2.q(14.0f, 1, 2131749111, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        n.addView(linearLayout, g2i.t(-2, 38, 1, 0, 4, 0, 12));
        u8i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new c15(xg2Var, (byte) 7));
        k61 k61Var = new k61(j63Var, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131749112, null), false, true);
        n.addView(k61Var, g2i.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
        sy0Var.Q = n;
        k61Var.setOnClickListener(new vc2(sy0Var, activity, xg2Var, i, f2cVar, (byte) 2));
        sy0Var.D();
        sy0Var.show();
    }

    public static void n(View view, String str) {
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

    public static void o(Notification.Action.Builder builder, boolean z) {
        builder.setAllowGeneratedReplies(z);
    }

    public static void p(Notification.Builder builder) {
        builder.setRemoteInputHistory(null);
    }

    public static void q(Activity activity, int i, String str, t11 t11Var) {
        bf bfVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        f2c f2cVar = new f2c();
        f2cVar.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            c2c c2cVar = conferenceCall.inputGroupCall;
            if ((c2cVar instanceof f2c) && TextUtils.equals(c2cVar.slug, f2cVar.slug) && (launchActivity = LaunchActivity.N1) != null) {
                rd5.O0(launchActivity, l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (t11Var == null) {
            bf bfVar2 = new bf(3, null, activity);
            bfVar2.r(300L);
            bfVar = bfVar2;
        } else {
            bfVar = null;
        }
        wje wjeVar = new wje();
        wjeVar.call = f2cVar;
        wjeVar.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(wjeVar, new kv0((KeyEvent.Callback) bfVar, (Object) t11Var, i, (Object) activity, (Object) f2cVar, (byte) 4));
        if (t11Var != null) {
            t11Var.b = new pt2(i, sendRequest, (byte) 4);
            t11Var.d();
        }
    }

    public static void r(Window window, nu5 nu5Var) {
        window.removeOnFrameMetricsAvailableListener(nu5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.Window$OnFrameMetricsAvailableListener, nu5] */
    public static nu5 s(Window window, final ol3 ol3Var) {
        ?? r0 = new Window.OnFrameMetricsAvailableListener() { // from class: nu5
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                ol3.this.a(Long.valueOf(frameMetrics.getMetric(8)));
            }
        };
        window.addOnFrameMetricsAvailableListener(r0, new Handler(Looper.getMainLooper()));
        return r0;
    }
}
