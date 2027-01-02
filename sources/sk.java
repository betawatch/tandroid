// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongFunction;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class sk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static bf A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = pm.X2(md6.M0(2131746836, null));
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        int i = eve.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, eve.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(md6.M0(2131746832, null), new kg(activity, (byte) 0));
        alertDialog$Builder.g(md6.M0(2131751695, null), null);
        return bfVar;
    }

    public static bf B(Activity activity, boolean z, w8d w8dVar, ag7 ag7Var, ave aveVar) {
        int[] iArr = new int[1];
        String[] strArr = {md6.M0(2131745140, null), md6.M0(2131745139, null), md6.M0(2131745138, null), md6.M0(2131745137, null)};
        LinearLayout n = vd4.n(activity, 1);
        n.setPadding(0, 0, 0, pm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(md6.M0(2131748480, null));
        } else if (w8dVar != null) {
            textView.setText(md6.a0(null, null, 2131748477, hif.k(w8dVar, true)));
        } else {
            textView.setText(md6.M0(2131748478, null));
        }
        fwe.X(textView, eve.d5, aveVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        byte b = 4;
        n.addView(textView, f2i.t(-2, -2, (md6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            u39 u39Var = new u39(activity, aveVar);
            u39Var.d = (byte) 42;
            u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            u39Var.setTag(Integer.valueOf(i));
            a(u39Var, eve.a7, eve.y5, aveVar);
            u39Var.b(strArr[i], iArr[0] == i);
            n.addView(u39Var);
            u39Var.setOnClickListener(new ih(iArr, n));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = md6.M0(2131748479, null);
        } else {
            int i2 = eve.F5;
            int f = aveVar != null ? aveVar.f(i2) : eve.v0(null, i2, false);
            bfVar.f0 = new pda(activity, 0);
            bfVar.g0 = f;
            bfVar.h0 = -1;
            if (aveVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(md6.M0(2131744982, null), new n(iArr, ag7Var, b));
        alertDialog$Builder.h(md6.M0(2131752532, null), null);
        return bfVar;
    }

    public static ny0 C(final long j, final long j2, final ave aveVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        ny0 j3 = qm8.j(eVar.getParentActivity(), false, 1, aveVar);
        j3.R = md6.M0(2131747456, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {md6.a0("MuteFor", null, 2131747913, md6.G(1, "Hours", new Object[0])), md6.a0("MuteFor", null, 2131747913, md6.G(8, "Hours", new Object[0])), md6.a0("MuteFor", null, 2131747913, md6.G(2, "Days", new Object[0])), md6.M0(2131747914, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: oi
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                is7.o(yhf.w0).Y(j, i2, j2);
                e eVar2 = eVar;
                if (d41.a(eVar2)) {
                    d41.z(eVar2, i2, 0, aveVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, ave aveVar, qk qkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = eve.d5;
        if (aveVar != null) {
            v0 = aveVar.f(i);
            v02 = aveVar.f(eve.b5);
            aveVar.f(eve.sj);
            aveVar.f(eve.wj);
            aveVar.f(eve.y8);
            aveVar.f(eve.A8);
            aveVar.f(eve.c6);
            v03 = aveVar.f(eve.Bi);
            v04 = aveVar.f(eve.xi);
            v05 = aveVar.f(eve.zi);
        } else {
            v0 = eve.v0(null, i, false);
            v02 = eve.v0(null, eve.b5, false);
            eve.v0(null, eve.sj, false);
            eve.v0(null, eve.wj, false);
            eve.v0(null, eve.y8, false);
            eve.v0(null, eve.A8, false);
            eve.v0(null, eve.c6, false);
            v03 = eve.v0(null, eve.Bi, false);
            v04 = eve.v0(null, eve.xi, false);
            v05 = eve.v0(null, eve.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        t25 t25Var = new t25(context, aveVar);
        ((ny0) t25Var.a).x0 = false;
        int[] iArr = {30, 60, jq7.E1, jq7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        hk hkVar = new hk(context, aveVar, iArr);
        hkVar.setMinValue(0);
        hkVar.setMaxValue(20);
        hkVar.setTextColor(v0);
        hkVar.setValue(0);
        byte b = 1;
        hkVar.setFormatter(new li(iArr, b));
        dk dkVar = new dk(context, hkVar, b);
        dkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        dkVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131747911, null));
        textView.setTextColor(v0);
        sr2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        dkVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 10);
        linearLayout.addView(hkVar, f2i.l(1.0f, 0, jq7.s4));
        hkVar.setOnValueChangedListener(new wh((byte) 19));
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int M = pm.M(8.0f);
        acVar.setBackgroundDrawable(eve.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(md6.M0(2131753820, null));
        dkVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new xh((Object) iArr, (Object) hkVar, (Object) qkVar, (Object) t25Var, (byte) 2));
        ny0 ny0Var = (ny0) t25Var.a;
        ny0Var.Q = dkVar;
        ny0Var.show();
        ny0Var.p0(v02);
        ny0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        HashMap hashMap = new HashMap();
        int i = eve.F5;
        hashMap.put("info1", Integer.valueOf(eve.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(eve.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, eve.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        bfVar.a0 = true;
        alertDialog$Builder.j(md6.M0(2131751964, null), null);
        bfVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bf F(Activity activity, long j, final long j2, int i, final Runnable runnable, ave aveVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = rd7.w1(yhf.w0).c4;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{md6.M0(2131747412, null), md6.M0(2131747414, null), md6.M0(2131747413, null), md6.M0(2131747415, null), md6.M0(2131747411, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = md6.M0(2131747414, null);
                charSequenceArr2[1] = md6.M0(2131747413, null);
                charSequenceArr2[c] = md6.M0(2131747415, null);
                charSequenceArr2[3] = md6.M0(2131747411, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = md6.M0(2131747414, null);
            charSequenceArr22[1] = md6.M0(2131747413, null);
            charSequenceArr22[c] = md6.M0(2131747415, null);
            charSequenceArr22[3] = md6.M0(2131747411, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout n = vd4.n(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, aveVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            u39 u39Var = new u39(activity, aveVar);
            u39Var.setPadding(pm.M(4.0f), i7, pm.M(4.0f), i7);
            u39Var.setTag(Integer.valueOf(i8));
            a(u39Var, eve.a7, eve.y5, aveVar);
            u39Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            n.addView(u39Var);
            u39Var.setOnClickListener(new View.OnClickListener() { // from class: th
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = rd7.w1(yhf.w0).c4.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i10 = iArr2[0];
                        if (i10 == 0) {
                            i9 = 3;
                        } else if (i10 == 1) {
                            i9 = 4;
                        } else if (i10 == 2) {
                            i9 = 5;
                        } else if (i10 != 3) {
                            i9 = 1;
                        }
                        edit.putInt("priority_" + j4, i9);
                        is7.o(yhf.w0).f(j4, j2);
                    } else {
                        int i11 = iArr2[0];
                        int i12 = i11 == 0 ? 4 : i11 == 1 ? 5 : i11 == 2 ? 0 : 1;
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        is7.o(yhf.w0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = md6.M0(2131747438, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(md6.M0(2131752532, null), null);
        return bfVar;
    }

    public static void G(int i, long j, e53 e53Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ji jiVar = new ji(i, j, e53Var, context, photo);
            ny0 ny0Var = new ny0(1, (ave) e53Var, context, true);
            ny0Var.D();
            ny0Var.R = md6.M0(2131745741, null);
            ny0Var.S = true;
            CharSequence[] charSequenceArr = {md6.M0(2131745750, null), md6.M0(2131745756, null), md6.M0(2131745749, null), md6.M0(2131745758, null), md6.M0(2131745755, null), md6.M0(2131745753, null), md6.M0(2131745752, null), md6.M0(2131745754, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ki kiVar = new ki(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, e53Var, jiVar, (byte) 0);
            ny0Var.O = charSequenceArr;
            ny0Var.P = iArr;
            ny0Var.N = kiVar;
            ny0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v8, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [v97] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static t25 H(final Context context, final long j, long j2, int i, boolean z, final qk qkVar, Runnable runnable, pk pkVar, ave aveVar) {
        int i2;
        nj njVar;
        Context context2;
        boolean[] zArr;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        gt7 gt7Var;
        long j3;
        int i3;
        t7 t7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        boolean[] zArr3;
        n39 n39Var;
        float f;
        int i4;
        int i5;
        String[] strArr2;
        final Calendar calendar;
        int[] iArr2;
        nj njVar2;
        t7 t7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        ny0 ny0Var;
        final t7 t7Var3;
        int i6;
        p39 p39Var;
        w8d b2;
        x9d x9dVar;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = yhf.h(yhf.w0).e();
        final t25 t25Var = new t25(context, aveVar);
        ((ny0) t25Var.a).x0 = false;
        gt7 gt7Var2 = new gt7(context, aveVar);
        int i7 = pkVar.a;
        int i8 = pkVar.c;
        int i9 = pkVar.b;
        gt7Var2.setTextColor(i7);
        gt7Var2.setTextOffset(pm.M(10.0f));
        gt7Var2.setItemCount(5);
        final qj qjVar = new qj(context, aveVar);
        qjVar.setWrapSelectorWheel(true);
        qjVar.setAllItemsCount(24);
        qjVar.setItemCount(5);
        qjVar.setTextColor(i7);
        qjVar.setTextOffset(-pm.M(10.0f));
        final rj rjVar = new rj(context, aveVar);
        rjVar.setWrapSelectorWheel(true);
        rjVar.setAllItemsCount(60);
        rjVar.setItemCount(5);
        rjVar.setTextColor(i7);
        rjVar.setTextOffset(-pm.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        nj njVar3 = new nj(context, gt7Var2, qjVar, rjVar, (byte) 1);
        njVar3.setClipToPadding(false);
        njVar3.setClipChildren(false);
        njVar3.setOrientation(1);
        frameLayout2.addView(njVar3, f2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        njVar3.addView(frameLayout4, f2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(md6.M0(2131745037, null));
        } else {
            i2 = 0;
            textView4.setText(md6.M0(2131745388, null));
        }
        textView4.setTextColor(i7);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(pm.o());
        frameLayout4.addView(textView4, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new s8((byte) 13));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!pth.D(j) || j == e || (b2 = rd7.w1(yhf.w0).b2(Long.valueOf(j))) == null || b2.bot || (x9dVar = b2.status) == null || x9dVar.expires <= 0) {
            njVar = njVar3;
            context2 = context;
            zArr = zArr4;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            gt7Var = gt7Var2;
            j3 = e;
            i3 = -1;
            t7Var = null;
        } else {
            String k = hif.k(b2, true);
            if (k.length() > 10) {
                k = k.substring(i2, 10).concat("…");
            }
            frameLayout = frameLayout3;
            njVar = njVar3;
            gt7Var = gt7Var2;
            zArr = zArr4;
            j3 = e;
            i3 = -1;
            t7 t7Var4 = new t7(context, null, 0, pkVar.a, false, aveVar);
            context2 = context;
            t7Var4.setLongClickEnabled(false);
            t7Var4.setSubMenuOpenSide(2);
            t7Var4.setIcon(R.drawable.ic_ab_other);
            t7Var4.setBackground(eve.d0(i8, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(t7Var4, f2i.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var4.g(1, md6.a0(null, null, 2131745379, k));
            t7Var4.setContentDescription(md6.M0(2131754834, null));
            t7Var = t7Var4;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, pkVar, (byte) 13));
            zArr2 = zArr;
            t7Var.setDelegate(new eg((Object) qkVar, (Object) zArr2, (Object) t25Var, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        p39 p39Var2 = new p39(context2);
        n39 n39Var2 = new n39(R.raw.notify_toggle, pm.M(24.0f), pm.M(24.0f), true, null);
        n39Var2.F(true);
        n39Var2.h = true;
        n39Var2.start();
        n39Var2.I(40);
        n39Var2.L(40);
        p39Var2.setScaleType(ImageView.ScaleType.CENTER);
        p39Var2.setAnimation(n39Var2);
        p39Var2.setColorFilter(new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN));
        p39Var2.setBackground(eve.d0(i8, 1, i3));
        viewGroup.addView(p39Var2, f2i.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        nj njVar4 = njVar;
        njVar4.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final ac acVar = new ac(context2, (byte) 4);
        linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
        gt7Var.setMinValue(0);
        gt7Var.setMaxValue(365);
        gt7Var.setWrapSelectorWheel(false);
        gt7Var.setFormatter(new v83((byte) 19));
        final gt7 gt7Var3 = gt7Var;
        final long j4 = j3;
        et7 et7Var = new et7() { // from class: tg
            @Override // et7
            public final void f(gt7 gt7Var4, int i10) {
                sk.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, gt7Var3, qjVar, rjVar);
            }
        };
        gt7Var3.setOnValueChangedListener(et7Var);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(23);
        linearLayout.addView(qjVar, f2i.l(0.2f, 0, jq7.s4));
        qjVar.setFormatter(new v83((byte) 21));
        qjVar.setOnValueChangedListener(et7Var);
        rjVar.setMinValue(0);
        rjVar.setMaxValue(59);
        rjVar.setValue(0);
        rjVar.setFormatter(new v83((byte) 22));
        linearLayout.addView(rjVar, f2i.l(0.3f, 0, jq7.s4));
        rjVar.setOnValueChangedListener(et7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                rjVar.setValue(calendar2.get(12));
                qjVar.setValue(calendar2.get(11));
                gt7Var3 = gt7Var3;
                gt7Var3.setValue(timeInMillis);
            } else {
                gt7Var3 = gt7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, gt7Var3, qjVar, rjVar);
        if (ConnectionsManager.getInstance(yhf.w0).isTestBackend()) {
            iArr = new int[]{0, 60, jq7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{md6.M0(2131748106, null), "Every minute", "Every 5 minutes", md6.M0(2131748108, null), md6.M0(2131748105, null), md6.M0(2131748109, null), md6.M0(2131748107, null), md6.M0(2131748111, null), md6.M0(2131748110, null), md6.M0(2131748104, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{md6.M0(2131748106, null), md6.M0(2131748108, null), md6.M0(2131748105, null), md6.M0(2131748109, null), md6.M0(2131748107, null), md6.M0(2131748111, null), md6.M0(2131748110, null), md6.M0(2131748104, null)};
        }
        if (z) {
            zArr3 = zArr2;
            n39Var = n39Var2;
            f = 34.0f;
            i4 = 0;
            i5 = i9;
            strArr2 = strArr;
            calendar = calendar2;
            iArr2 = iArr;
            njVar2 = njVar4;
            t7Var2 = t7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int s = eve.s(i9, eve.q1(0.075f, i7));
            String[] strArr3 = strArr;
            int q1 = eve.q1(0.1f, i7);
            n39Var = n39Var2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            zArr3 = zArr2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i7);
            i4 = 0;
            textView3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            int M = pm.M(14.0f);
            int s2 = eve.s(s, q1);
            textView3.setBackground(eve.h0(M, M, M, M, s, s2, s2));
            textView3.setGravity(17);
            strArr2 = strArr3;
            i5 = i9;
            f = 34.0f;
            calendar = calendar2;
            v97 v97Var = new v97(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            v97Var.run();
            frameLayout5.addView(textView3, f2i.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = njVar4;
            r2.addView(frameLayout5, f2i.o(-1, -2));
            t7Var2 = t7Var;
            r8 = v97Var;
            textView2 = frameLayout5;
            njVar2 = r2;
        }
        acVar.setPadding(pm.M(f), i4, pm.M(f), i4);
        acVar.setGravity(17);
        acVar.setTextColor(pkVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int i10 = pkVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        acVar.setBackground(wue.e(i10, fArr));
        njVar2.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
        int i11 = i5;
        final boolean[] zArr6 = zArr3;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: oh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i12 = j4 == j ? 1 : 0;
                gt7 gt7Var4 = gt7Var3;
                qj qjVar2 = qjVar;
                rj rjVar2 = rjVar;
                boolean g = sk.g(null, null, 0L, 0L, i12, gt7Var4, qjVar2, rjVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar3 = calendar;
                calendar3.setTimeInMillis(currentTimeMillis);
                calendar3.add(6, gt7Var4.getValue());
                calendar3.set(11, qjVar2.getValue());
                calendar3.set(12, rjVar2.getValue());
                if (g) {
                    calendar3.set(13, 0);
                    calendar3.set(14, 0);
                }
                qkVar.y((int) (calendar3.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((ny0) t25Var.a).z0.run();
            }
        });
        ny0 ny0Var2 = (ny0) t25Var.a;
        ny0Var2.Q = frameLayout2;
        ny0Var2.show();
        ny0Var2.setOnDismissListener(new rh(runnable, zArr5));
        ny0Var2.p0(i11);
        ny0Var2.E(i11);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            t7Var3 = t7Var2;
            i6 = 1;
            p39Var = p39Var2;
            ny0Var = ny0Var2;
            textView3.setOnClickListener(new ui(frameLayout, aveVar, ny0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (v97) r8));
        } else {
            ny0Var = ny0Var2;
            t7Var3 = t7Var2;
            i6 = 1;
            p39Var = p39Var2;
        }
        final yh5[] yh5VarArr = new yh5[i6];
        final ny0 ny0Var3 = ny0Var;
        final boolean[] zArr7 = zArr3;
        final n39 n39Var3 = n39Var;
        p39Var.setOnClickListener(new View.OnClickListener() { // from class: sf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b = 0;
                boolean z2 = zArr8[0];
                zArr8[0] = !z2;
                n39 n39Var4 = n39Var3;
                int i12 = n39Var4.e0;
                if (z2) {
                    if (i12 < 40) {
                        n39Var4.I(40);
                    }
                    n39Var4.L(80);
                    n39Var4.start();
                } else {
                    if (i12 >= 40) {
                        n39Var4.I(0);
                    }
                    n39Var4.L(40);
                    n39Var4.start();
                }
                yh5[] yh5VarArr2 = yh5VarArr;
                yh5 yh5Var = yh5VarArr2[0];
                if (yh5Var != null) {
                    yh5Var.f(true);
                    yh5VarArr2[0] = null;
                }
                rd7 w1 = rd7.w1(yhf.w0);
                long j6 = j;
                w8d b22 = w1.b2(Long.valueOf(j6));
                jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-j6));
                yh5 yh5Var2 = new yh5(context, 3);
                yh5VarArr2[0] = yh5Var2;
                yh5Var2.t();
                yh5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                yh5Var2.s(20.0f);
                yh5Var2.u(pm.M(12.0f), pm.M(4.0f), eve.q1(0.25f, -16777216));
                if (lc2.V(O0)) {
                    M0 = md6.M0(zArr8[0] ? 2131745383 : 2131745387, null);
                } else if (O0 != null || b22 == null) {
                    M0 = md6.M0(zArr8[0] ? 2131745381 : 2131745385, null);
                } else if (j6 == j4) {
                    M0 = md6.M0(zArr8[0] ? 2131745380 : 2131745384, null);
                } else {
                    M0 = md6.a0(null, null, zArr8[0] ? 2131745382 : 2131745386, hif.l(b22));
                }
                yh5Var2.v(M0);
                yh5Var2.d = 5000L;
                yh5Var2.p(1.0f, -((t7Var3 != null ? 42 : -8) + 20));
                yh5Var2.u0 = new qi(yh5Var2, b);
                ny0 ny0Var4 = ny0Var3;
                ny0Var4.b.setClipToPadding(false);
                ny0Var4.b.setClipChildren(false);
                ny0Var4.b.addView(yh5Var2, f2i.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                yh5Var2.y();
            }
        });
        return t25Var;
    }

    public static t25 I(Context context, long j, qk qkVar, ave aveVar) {
        return H(context, j, -1L, 0, false, qkVar, null, new pk(aveVar), aveVar);
    }

    public static void J(Context context, long j, qk qkVar) {
        H(context, j, -1L, 0, false, qkVar, null, new pk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, ave aveVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        if (str == null) {
            str = md6.M0(R.string.AppName, null);
        }
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new gg(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static bf M(Context context, ave aveVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = charSequence;
        alertDialog$Builder.j(str2, new gg(runnable, (byte) 4));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        return bfVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        o8Var.e = true;
        o8Var.c = (short) 220;
        o8Var.setOutsideTouchable(true);
        o8Var.setClippingEnabled(true);
        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
        o8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
        o8Var.setInputMethodMode(2);
        o8Var.getContentView().setFocusableInTouchMode(true);
        float f3 = 0.0f;
        View view2 = view;
        float f4 = 0.0f;
        while (view2 != view.getRootView()) {
            f3 += view2.getX();
            f4 += view2.getY();
            view2 = (View) view2.getParent();
            if (view2 == null) {
                break;
            }
        }
        o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        o8Var.b();
        return o8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, ave aveVar, fg7 fg7Var) {
        Activity X = pm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        bf[] bfVarArr = new bf[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        rk rkVar = new rk(context);
        rkVar.setTextSize(1, 16.0f);
        int i2 = eve.d5;
        fwe.X(rkVar, i2, aveVar);
        fwe.D(rkVar, eve.Gi, aveVar);
        rkVar.setHint(str3);
        rkVar.setFocusable(true);
        rkVar.setInputType(147457);
        rkVar.setImeOptions(6);
        rkVar.setMaxLines(10);
        rkVar.setPadding(pm.M(16.0f), pm.M(11.0f), pm.M(16.0f), pm.M(11.0f));
        rkVar.setCursorWidth(1.5f);
        rkVar.B(eve.k6, aveVar);
        if (str4 != null) {
            rkVar.setText(str4);
        }
        rkVar.setOnEditorActionListener(new wg(rkVar, i, fg7Var, bfVarArr, currentFocus, (byte) 0));
        rkVar.addTextChangedListener(new tj(i, rkVar));
        ShapeDrawable Z = eve.Z(pm.M(22.0f), eve.q1(0.06f, eve.u0(i2, aveVar)));
        bwe K = fwe.K(0.06f, i2);
        rkVar.setBackground(Z);
        fwe.j(rkVar, Z, K, null, aveVar);
        LinearLayout j = s98.j(context, 1);
        j.addView(rkVar, f2i.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new xg(rkVar, i, fg7Var, b));
        alertDialog$Builder.g(md6.M0(2131752532, null), new v83((byte) 20));
        bfVarArr[0] = bfVar;
        if (eVar != null) {
            pm.Z2(X, eVar.getClassGuid());
        }
        bf bfVar2 = bfVarArr[0];
        bfVar2.n0 = false;
        bfVar2.setOnDismissListener(new yg(rkVar, eVar, X, b));
        bfVarArr[0].setOnShowListener(new zg(rkVar, b));
        bfVarArr[0].show();
        rkVar.setSelection(rkVar.getText().length());
    }

    public static void P(Context context, e eVar, ave aveVar, fg7 fg7Var) {
        O(context, eVar, md6.M0(2131744182, null), md6.M0(2131744189, null), md6.M0(2131744163, null), null, 12, md6.M0(2131751676, null), aveVar, fg7Var);
    }

    public static t25 Q(Context context, long j, final qk qkVar, ave aveVar, int i) {
        mk mkVar;
        int v0 = eve.v0(null, eve.d5, false);
        int v02 = eve.v0(null, eve.b5, false);
        eve.v0(null, eve.sj, false);
        eve.v0(null, eve.wj, false);
        eve.v0(null, eve.y8, false);
        eve.v0(null, eve.A8, false);
        int i2 = eve.c6;
        eve.v0(null, i2, false);
        int v03 = eve.v0(null, eve.Bi, false);
        int v04 = eve.v0(null, eve.xi, false);
        eve.v0(null, eve.zi, false);
        if (context == null) {
            return null;
        }
        final t25 t25Var = new t25(context, aveVar);
        ((ny0) t25Var.a).x0 = false;
        final gt7 gt7Var = new gt7(context, aveVar);
        gt7Var.setTextColor(v0);
        gt7Var.setTextOffset(pm.M(10.0f));
        gt7Var.setItemCount(5);
        final mk mkVar2 = new mk(context, aveVar);
        mkVar2.setWrapSelectorWheel(true);
        mkVar2.setAllItemsCount(24);
        mkVar2.setItemCount(5);
        mkVar2.setTextColor(v0);
        mkVar2.setTextOffset(-pm.M(10.0f));
        final nk nkVar = new nk(context, aveVar);
        nkVar.setWrapSelectorWheel(true);
        nkVar.setAllItemsCount(60);
        nkVar.setItemCount(5);
        nkVar.setTextColor(v0);
        nkVar.setTextOffset(-pm.M(34.0f));
        nj njVar = new nj(context, gt7Var, mkVar2, nkVar, (byte) 6);
        njVar.setOrientation(1);
        LinearLayout j2 = s98.j(context, 1);
        njVar.addView(j2, f2i.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(i == 1 ? 2131743725 : 2131746626, null));
        textView.setTextColor(v0);
        sr2.s(textView, 1, 20.0f);
        j2.addView(textView, f2i.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        fwe.X(textView2, eve.t6, aveVar);
        s98.l(14.0f, 1, 2131746625, textView2, null);
        j2.addView(textView2, f2i.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        njVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i3 = calendar.get(1);
        cs2 cs2Var = rd7.w1(yhf.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = cs2Var.g(timeUnit) << 1;
        final long g2 = rd7.w1(yhf.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 12);
        linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
        gt7Var.setMinValue(0);
        gt7Var.setMaxValue(365);
        gt7Var.setWrapSelectorWheel(false);
        gt7Var.setFormatter(new zf(i3, (byte) 1));
        final int i4 = i == 1 ? 5 : 3;
        et7 et7Var = new et7() { // from class: ph
            @Override // et7
            public final void f(gt7 gt7Var2, int i5) {
                sk.g(ac.this, null, g, g2, i4, gt7Var, mkVar2, nkVar);
            }
        };
        gt7Var.setOnValueChangedListener(et7Var);
        mkVar2.setMinValue(0);
        mkVar2.setMaxValue(23);
        linearLayout.addView(mkVar2, f2i.l(0.2f, 0, jq7.s4));
        mkVar2.setFormatter(new v83((byte) 24));
        mkVar2.setOnValueChangedListener(et7Var);
        nkVar.setMinValue(0);
        nkVar.setMaxValue(59);
        nkVar.setValue(0);
        nkVar.setFormatter(new v83((byte) 25));
        linearLayout.addView(nkVar, f2i.l(0.3f, 0, jq7.s4));
        nkVar.setOnValueChangedListener(et7Var);
        if (j <= 0 || j == 2147483646) {
            mkVar = mkVar2;
        } else {
            long j3 = 1000 * j;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            mkVar = mkVar2;
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                nkVar.setValue(calendar.get(12));
                mkVar.setValue(calendar.get(11));
                gt7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        final mk mkVar3 = mkVar;
        g(acVar, null, g, g2, i4, gt7Var, mkVar3, nkVar);
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        acVar.setBackground(wue.e(v04, 8.0f));
        njVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 4));
        final int i5 = i4;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: qh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i5;
                gt7 gt7Var2 = gt7Var;
                mk mkVar4 = mkVar3;
                nk nkVar2 = nkVar;
                boolean g3 = sk.g(null, null, j4, j5, b, gt7Var2, mkVar4, nkVar2);
                long epochMilli = LocalDate.now().plusDays(gt7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, mkVar4.getValue());
                calendar2.set(12, nkVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                qkVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((ny0) t25Var.a).z0.run();
            }
        });
        bai.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 13);
        acVar2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(md6.M0(i == 1 ? 2131748072 : 2131746623, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = pm.M(8.0f);
        int i6 = eve.X5;
        int v05 = eve.v0(null, i6, false);
        int v06 = eve.v0(null, i2, false);
        km9 h0 = eve.h0(M, M, M, M, v05, v06, v06);
        bwe M2 = fwe.M(i6);
        bwe M3 = fwe.M(i2);
        acVar2.setBackground(h0);
        fwe.j(acVar2, h0, M2, M3, null);
        njVar.addView(acVar2, f2i.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, qkVar, t25Var, (byte) 3));
        bai.b(acVar2, 0.02f, 1.2f);
        ny0 ny0Var = (ny0) t25Var.a;
        ny0Var.Q = njVar;
        ny0Var.show();
        ny0Var.setOnDismissListener(new j5(zArr));
        ny0Var.p0(v02);
        ny0Var.E(v02);
        return t25Var;
    }

    public static bf R(e eVar, ave aveVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        x76 x76Var = new x76(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(md6.M0(2131753938, null).replace("\n", "<br>")));
        byte b = 0;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        int i = 0;
        while (true) {
            byte b2 = 1;
            if (i >= uRLSpanArr.length) {
                x76Var.setText(spannableString);
                x76Var.setTextSize(1, 16.0f);
                fwe.G(x76Var, eve.e5, aveVar);
                fwe.C(x76Var, eve.f5, aveVar);
                x76Var.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                x76Var.setMovementMethod(new lm(b));
                fwe.X(x76Var, eve.d5, aveVar);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, eVar.getParentActivity());
                alertDialog$Builder.n(x76Var);
                String M0 = md6.M0(2131753939, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                alertDialog$Builder.j(md6.M0(2131753937, null), new j6(eVar, (byte) 2));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                return bfVar;
            }
            URLSpan uRLSpan = uRLSpanArr[i];
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new lj(uRLSpan.getURL(), eVar, b2), spanStart, spanEnd, 0);
            i++;
        }
    }

    public static AlertDialog$Builder S(Context context, eub eubVar, ave aveVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        alertDialog$Builder.a.V = md6.M0(2131748193, null);
        gt7 gt7Var = new gt7(context, null);
        gt7Var.setMinValue(0);
        gt7Var.setMaxValue(20);
        int i = eubVar.ttl;
        if (i > 0 && i < 16) {
            gt7Var.setValue(i);
        } else if (i == 30) {
            gt7Var.setValue(16);
        } else if (i == 60) {
            gt7Var.setValue(17);
        } else if (i == 3600) {
            gt7Var.setValue(18);
        } else if (i == 86400) {
            gt7Var.setValue(19);
        } else if (i == 604800) {
            gt7Var.setValue(20);
        } else if (i == 0) {
            gt7Var.setValue(0);
        }
        gt7Var.setFormatter(new wh((byte) 11));
        alertDialog$Builder.n(gt7Var);
        alertDialog$Builder.g(md6.M0(2131751277, null), new n(eubVar, gt7Var, (byte) 7));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, dve dveVar, cve cveVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        rk rkVar = new rk(parentActivity);
        String str2 = null;
        rkVar.setBackground(null);
        fwe.F(rkVar, eve.o5, eve.p5, eve.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = md6.M0(2131747859, null);
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131751676, null), new d7a((byte) 7));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(pm.X2(md6.M0(2131751037, null)));
        } else {
            textView.setText(md6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pm.M(23.0f), pm.M(12.0f), pm.M(23.0f), pm.M(6.0f));
        int i3 = eve.d5;
        fwe.X(textView, i3, null);
        linearLayout.addView(textView, f2i.o(-1, -2));
        rkVar.setTextSize(1, 16.0f);
        fwe.X(rkVar, i3, null);
        rkVar.setMaxLines(1);
        rkVar.setLines(1);
        rkVar.setInputType(16385);
        rkVar.setGravity(51);
        rkVar.setSingleLine(true);
        rkVar.setImeOptions(6);
        rkVar.B(eve.A6, null);
        rkVar.setCursorSize(pm.M(20.0f));
        rkVar.setCursorWidth(1.5f);
        rkVar.setPadding(0, pm.M(4.0f), 0, 0);
        linearLayout.addView(rkVar, f2i.t(-1, 36, 51, 24, 6, 24, 0));
        rkVar.setOnEditorActionListener(new zi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        b50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        b50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        b50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        b50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        b50.s(16711680, hashMap, "Red", 16711807, "Rose");
        b50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        b50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        b50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        b50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        b50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        b50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        b50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        b50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        b50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        b50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        b50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        b50.s(65280, hashMap, "Green", 43115, "Jade");
        b50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        b50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        b50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        b50.s(jq7.d4, hashMap, "Blue", 18347, "Cobalt");
        b50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        b50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        b50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        b50.s(7788522, hashMap, "Sky", 32896, "Teal");
        b50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        b50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        b50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        b50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        b50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        b50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        b50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        b50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        b50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        b50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        b50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        b50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        b50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        b50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        b50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        b50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        b50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        b50.s(16777215, hashMap, "White", 8421504, "Gray");
        b50.s(0, hashMap, "Black", 15266260, "Chrome");
        b50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        b50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        b50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        b50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        b50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        cve i4 = cveVar == null ? eve.B0().i(false) : cveVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = pm.q(eve.q0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Iterator it = hashMap.entrySet().iterator();
        int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i6 = (red + red2) / 2;
            int i7 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = tm6.r((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        rkVar.setText(str);
        rkVar.setSelection(rkVar.length());
        zg zgVar = new zg(rkVar, b);
        bf bfVar = alertDialog$Builder.a;
        bfVar.setOnShowListener(zgVar);
        eVar.showDialog(bfVar);
        rkVar.requestFocus();
        bfVar.d(-1).setOnClickListener(new aj(eVar, rkVar, cveVar, dveVar, bfVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, xjf xjfVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = eve.v0(null, eve.d5, false);
        int v02 = eve.v0(null, eve.b5, false);
        eve.v0(null, eve.sj, false);
        eve.v0(null, eve.wj, false);
        eve.v0(null, eve.y8, false);
        eve.v0(null, eve.A8, false);
        eve.v0(null, eve.c6, false);
        eve.v0(null, eve.Bi, false);
        eve.v0(null, eve.xi, false);
        eve.v0(null, eve.zi, false);
        final byte b2 = 1;
        ny0 j = qm8.j(activity, false, 1, null);
        j.x0 = false;
        mj mjVar = new mj(activity, null);
        nj njVar = new nj(activity, mjVar);
        njVar.setOrientation(0);
        njVar.setWeightSum(1.0f);
        mjVar.setAllItemsCount(24);
        mjVar.setItemCount(5);
        mjVar.setTextColor(v0);
        mjVar.setGravity(5);
        mjVar.setTextOffset(-pm.M(12.0f));
        oj ojVar = new oj(activity, null);
        ojVar.setWrapSelectorWheel(true);
        ojVar.setAllItemsCount(60);
        ojVar.setItemCount(5);
        ojVar.setTextColor(v0);
        ojVar.setGravity(3);
        ojVar.setTextOffset(pm.M(12.0f));
        final ci ciVar = new ci(i2, i3, mjVar, ojVar, i, njVar);
        njVar.addView(mjVar, f2i.l(0.5f, 0, jq7.s4));
        mjVar.setFormatter(new wh((byte) 8));
        mjVar.setOnValueChangedListener(new et7() { // from class: di
            @Override // et7
            public final void f(gt7 gt7Var, int i4) {
                byte b3 = b;
                ci ciVar2 = ciVar;
                switch (b3) {
                    case 0:
                        ciVar2.a(Boolean.TRUE);
                        break;
                    default:
                        ciVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        njVar.addView(ojVar, f2i.l(0.5f, 0, jq7.s4));
        ojVar.setFormatter(new wh((byte) 9));
        ojVar.setOnValueChangedListener(new et7() { // from class: di
            @Override // et7
            public final void f(gt7 gt7Var, int i4) {
                byte b3 = b2;
                ci ciVar2 = ciVar;
                switch (b3) {
                    case 0:
                        ciVar2.a(Boolean.TRUE);
                        break;
                    default:
                        ciVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        ciVar.a(Boolean.FALSE);
        pj pjVar = new pj(activity, mjVar, ojVar);
        pjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        pjVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
        pjVar.addView(njVar, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        e61 e61Var = new e61(null, activity, true);
        e61Var.setRoundRadius(24);
        e61Var.i(md6.M0(2131745195, null), false, true);
        e61Var.setOnClickListener(new i5(r1, b2));
        pjVar.addView(e61Var, f2i.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = pjVar;
        j.show();
        j.setOnDismissListener(new yg(xjfVar, mjVar, ojVar, b2));
        j.p0(v02);
        j.E(v02);
        ny0[] ny0VarArr = {j};
    }

    public static bf V(Activity activity, final long j, final long j2, String str, final Runnable runnable, ave aveVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = rd7.w1(yhf.w0).c4;
        boolean z = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{md6.M0(2131742964, null), md6.M0(2131744889, null), md6.M0(2131748329, null), md6.M0(2131742963, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{md6.M0(2131742963, null), md6.M0(2131742964, null), md6.M0(2131744889, null), md6.M0(2131748329, null), md6.M0(2131747353, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout n = vd4.n(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            u39 u39Var = new u39(activity, aveVar);
            u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            u39Var.setTag(Integer.valueOf(i3));
            a(u39Var, eve.a7, eve.y5, aveVar);
            u39Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            n.addView(u39Var);
            u39Var.setOnClickListener(new View.OnClickListener() { // from class: kh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = rd7.w1(yhf.w0).c4.edit();
                    long j3 = j;
                    String str3 = str2;
                    if (j3 != 0) {
                        int i4 = iArr2[0];
                        if (i4 == 0) {
                            edit.putInt(str3, 0);
                        } else if (i4 == 1) {
                            edit.putInt(str3, 1);
                        } else if (i4 == 2) {
                            edit.putInt(str3, 3);
                        } else if (i4 == 3) {
                            edit.putInt(str3, 2);
                        }
                        is7.o(yhf.w0).f(j3, j2);
                    } else {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str3, 2);
                        } else if (i5 == 1) {
                            edit.putInt(str3, 0);
                        } else if (i5 == 2) {
                            edit.putInt(str3, 1);
                        } else if (i5 == 3) {
                            edit.putInt(str3, 3);
                        } else if (i5 == 4) {
                            edit.putInt(str3, 4);
                        }
                        if (str3.equals("vibrate_channel")) {
                            is7.o(yhf.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            is7.o(yhf.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = yhf.w0;
                            if (equals) {
                                is7.o(i6).g(4);
                            } else {
                                is7.o(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = md6.M0(2131742965, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(md6.M0(2131752532, null), null);
        return bfVar;
    }

    public static bf W(Context context, ave aveVar, String[] strArr, int i, String str, String str2, dt2 dt2Var) {
        ave aveVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    aveVar2 = aveVar;
                    z = true;
                    break;
                }
            }
        }
        aveVar2 = aveVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar2, context);
        int i2 = eve.F5;
        alertDialog$Builder.l(i, 72, eve.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = pm.X2(str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        alertDialog$Builder.j(md6.M0(z ? 2131746832 : 2131752852, null), new vh(z, (Object) context, (Object) atomicBoolean, (Object) dt2Var, (byte) 0));
        alertDialog$Builder.g(md6.M0(2131752847, null), new n(atomicBoolean, dt2Var, (byte) 3));
        bfVar.setOnDismissListener(new ch(atomicBoolean, dt2Var, b));
        return bfVar;
    }

    public static void X(int i, long j, int i2, xjf xjfVar) {
        Y(i, j, i2, xjfVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, xjf xjfVar, long j2) {
        ave e53Var;
        ave aveVar;
        jlb jlbVar;
        char c;
        Activity activity;
        long Q1 = rd7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = pth.j(rd7.w1(i).R2(j));
        }
        long j3 = i2 * Q1;
        nva.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            xjfVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = Q1;
        final uf ufVar = new uf(i, j3, j, xjfVar, j4, (byte) 1);
        if (j4 <= rd7.w1(i).d4.getLong(qm8.n(j, "ask_paid_message_", "_price"), 0L)) {
            ufVar.run();
            return true;
        }
        Activity v0 = pm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                aveVar = null;
                String r = pth.r(i, j);
                if (lc2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, md6.M0(2131748160, null), spannableStringBuilder, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xjf() { // from class: xf
                    @Override // xjf
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = rd7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(qm8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            nva.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        pm.h3(ufVar);
                    }
                }, aveVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                e53Var = T.getResourceProvider();
                aveVar = e53Var;
                String r2 = pth.r(i, j);
                if (lc2.o0(i, j)) {
                    r2 = dp4.h(i, j);
                } else if (T instanceof ku1) {
                    ku1 ku1Var = (ku1) T;
                    if (ku1Var.z4 && ku1Var.a() == j && (jlbVar = ku1Var.y4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = pth.r(i, -jlbVar.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) pm.X2(md6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) pm.X2(md6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) pm.X2(md6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, md6.M0(2131748160, null), spannableStringBuilder2, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xjf() { // from class: xf
                            @Override // xjf
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = rd7.w1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(qm8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    nva.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                pm.h3(ufVar);
                            }
                        }, aveVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, md6.M0(2131748160, null), spannableStringBuilder22, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xjf() { // from class: xf
                    @Override // xjf
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = rd7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(qm8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            nva.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        pm.h3(ufVar);
                    }
                }, aveVar, true);
                return true;
            }
        }
        e53Var = new e53();
        aveVar = e53Var;
        String r22 = pth.r(i, j);
        if (lc2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, md6.M0(2131748160, null), spannableStringBuilder222, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new xjf() { // from class: xf
            @Override // xjf
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = rd7.w1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(qm8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    nva.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                pm.h3(ufVar);
            }
        }, aveVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, xjf xjfVar) {
        ave e53Var;
        ave aveVar;
        if (arrayList.isEmpty()) {
            xjfVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long Q1 = rd7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = pth.j(rd7.w1(i).R2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            nva.v(i, false).P.put(l, Integer.valueOf(i2));
            if (Q1 > j3) {
                i5++;
            }
            if (Q1 > j3 && z && rd7.w1(i).d4.getLong(qm8.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            xjfVar.a(hashMap);
            return false;
        }
        Activity v0 = pm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.s0().W0()) {
            if (T == null) {
                aveVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) pm.X2(md6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', md6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, md6.M0(2131748160, null), spannableStringBuilder, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, aveVar, xjfVar, v0, arrayList, hashMap), aveVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                e53Var = T.getResourceProvider();
                aveVar = e53Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) pm.X2(md6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', md6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, md6.M0(2131748160, null), spannableStringBuilder2, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, aveVar, xjfVar, v0, arrayList, hashMap), aveVar, true);
                return true;
            }
        }
        e53Var = new e53();
        aveVar = e53Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) pm.X2(md6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) pm.X2(md6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', md6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, md6.M0(2131748160, null), spannableStringBuilder22, md6.M0(2131748173, null), md6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, aveVar, xjfVar, v0, arrayList, hashMap), aveVar, true);
        return true;
    }

    public static void a(u39 u39Var, int i, int i2, ave aveVar) {
        for (int i3 = 0; i3 < u39Var.getChildCount(); i3++) {
            View childAt = u39Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                fwe.O((RadioButton) childAt, i, i2, aveVar);
                return;
            }
        }
        u39Var.a(eve.u0(i, aveVar), eve.u0(i2, aveVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = rd7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = pth.j(rd7.w1(i).R2(j));
        }
        return Q1 > 0 && Q1 > rd7.w1(i).d4.getLong(qm8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        gt7Var3.setMaxValue(i5);
        gt7Var3.setMinValue(i2);
        int value = gt7Var3.getValue();
        gt7Var2.setMaxValue(value == i5 ? i6 : 11);
        gt7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = gt7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        gt7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        gt7Var.setMinValue(i);
    }

    public static void b0(rk rkVar, bf bfVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            pm.x1(rkVar);
            String obj = rkVar.getText().toString();
            int i = eve.a;
            dve dveVar = new dve();
            dveVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            dveVar.a = obj;
            eve.e0 = eve.b1(eve.I.m0);
            dveVar.I = yhf.w0;
            eve.w1(dveVar, true, true, false);
            jq7.e().k(jq7.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), dveVar);
            bfVar.dismiss();
            SharedPreferences g1 = rd7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), md6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public static long c(e61 e61Var, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, gt7 gt7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((gt7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (gt7Var2.getValue() - 120) % 12);
        gt7Var.setMinValue(1);
        gt7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = gt7Var.getValue();
        int value3 = gt7Var3.getValue();
        int value4 = gt7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (e61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            e61Var.setText(md6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dialog c0(final int i, bvb bvbVar, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (bvbVar != null && bvbVar.code != 406 && (str = bvbVar.text) != null && !"SIM_BIND_REQUIRED".equals(str)) {
            if (!"SIM_BIND_LIMITED".equals(bvbVar.text)) {
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(bvbVar.text)) {
                    final long l = nva.l(tLObject);
                    if (tLObject instanceof dfe) {
                        m = pth.m(((dfe) tLObject).peer);
                    } else if (tLObject instanceof efe) {
                        m = pth.m(((efe) tLObject).peer);
                    } else if (tLObject instanceof bfe) {
                        m = pth.m(((bfe) tLObject).peer);
                    } else if (tLObject instanceof h9e) {
                        m = pth.m(((h9e) tLObject).to_peer);
                    } else if (tLObject instanceof cfe) {
                        m = pth.m(((cfe) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            nva.v(i, false).n(new Runnable() { // from class: ei
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ave e53Var;
                                    Activity v0 = pm.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.s0().W0()) {
                                        if (T == null) {
                                            e53Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            e53Var = T.getResourceProvider();
                                        }
                                        ave aveVar = e53Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new dxa(v0, aveVar, l, 13, pth.r(i2, j2), new ud((byte) 10), j2).show();
                                    }
                                    e53Var = new e53();
                                    ave aveVar2 = e53Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new dxa(v0, aveVar2, l, 13, pth.r(i22, j22), new ud((byte) 10), j22).show();
                                }
                            }, true, true);
                            return null;
                        }
                    }
                    j = m;
                    if (l > 0) {
                    }
                } else {
                    if (bvbVar.text.equals("JOIN_GUARD_TIMEOUT")) {
                        r0(eVar, md6.M0(2131749008, null), md6.M0(2131749009, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof dfe;
                    if (z && bvbVar.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = pth.m(((dfe) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = hif.k(rd7.w1(i).b2(Long.valueOf(m2)), true);
                        } else {
                            jlb O0 = rd7.w1(i).O0(Long.valueOf(-m2));
                            str2 = O0 != null ? O0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, md6.M0(2131748145, null), md6.a0(null, null, 2131748146, str2), null);
                        rd7.w1(i).o2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof ade;
                    if (z2 || (tLObject instanceof t7e) || (tLObject instanceof s7e) || (tLObject instanceof vfe)) {
                        r2c r2cVar = z2 ? ((ade) tLObject).peer : tLObject instanceof vfe ? ((vfe) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (bvbVar.text.contains("USER_IS_BLOCKED")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748894, null), null);
                            return null;
                        }
                        if (bvbVar.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748886, null), null);
                            return null;
                        }
                        if (bvbVar.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (r2cVar instanceof b3c) {
                                r0(R, md6.M0(2131748895, null), md6.M0(2131748900, null), null);
                                return null;
                            }
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748901, null), null);
                            return null;
                        }
                        if (bvbVar.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748897, null), null);
                            return null;
                        }
                        if (bvbVar.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748899, null), null);
                            return null;
                        }
                        if (bvbVar.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748896, null), null);
                            return null;
                        }
                        if (bvbVar.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748898, null), null);
                            return null;
                        }
                        if (bvbVar.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, md6.M0(2131748895, null), md6.M0(2131748893, null), null);
                            return null;
                        }
                        if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                            j0(bvbVar.text, R);
                            return null;
                        }
                        r0(R, md6.M0(2131748895, null), md6.M0(2131751028, null) + "\n" + bvbVar.text, null);
                    } else {
                        if ((tLObject instanceof fyd) || (tLObject instanceof nwd)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (bvbVar.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, md6.M0(2131748821, null), null);
                                return null;
                            }
                            if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, md6.M0(2131750605, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(bvbVar.text)) {
                                u0(R2.getParentActivity(), md6.M0(2131743171, null), true);
                                return null;
                            }
                            r0(R2, null, md6.M0(2131751028, null) + "\n" + bvbVar.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof e3e;
                        int i2 = jq7.O0;
                        if (z3 || (tLObject instanceof l2e) || (tLObject instanceof d3e) || (tLObject instanceof o7e) || (tLObject instanceof ufe) || (tLObject instanceof m2e) || (tLObject instanceof w8e) || (tLObject instanceof v8e) || (tLObject instanceof ede) || (tLObject instanceof mke)) {
                            String str3 = bvbVar.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(bvbVar, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new u56(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof d3e)) {
                                    eVar.presentFragment(new e4f(0));
                                    return null;
                                }
                                eVar.presentFragment(new e4f(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                jq7.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof a8e) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (bvbVar.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new u56(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new e4f(2));
                                    return null;
                                }
                                e eVar2 = R3;
                                if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                                    j0(bvbVar.text, eVar2);
                                    return null;
                                }
                                e0(bvbVar, eVar2, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof f2e) {
                                e R4 = eVar == null ? LaunchActivity.R() : eVar;
                                if (bvbVar.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R4.getParentActivity() != null) {
                                        R4.showDialog(new u56(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new e4f(2));
                                    return null;
                                }
                                e eVar3 = R4;
                                if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                                    j0(bvbVar.text, eVar3);
                                    return null;
                                }
                                e0(bvbVar, eVar3, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof d9e) {
                                if (!bvbVar.text.equals("MESSAGE_NOT_MODIFIED")) {
                                    if (eVar != null) {
                                        r0(eVar, null, md6.M0(2131751194, null), null);
                                        return null;
                                    }
                                    t0(md6.M0(2131751194, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof d6e) || (tLObject instanceof cfe) || (tLObject instanceof bfe) || (tLObject instanceof h9e) || (tLObject instanceof efe) || (tLObject instanceof ife)) {
                                    long m3 = z ? pth.m(((dfe) tLObject).peer) : tLObject instanceof cfe ? pth.m(((cfe) tLObject).peer) : tLObject instanceof d6e ? pth.m(((d6e) tLObject).peer) : tLObject instanceof bfe ? pth.m(((bfe) tLObject).peer) : tLObject instanceof h9e ? pth.m(((h9e) tLObject).to_peer) : tLObject instanceof efe ? pth.m(((efe) tLObject).peer) : tLObject instanceof ife ? pth.m(((ife) tLObject).peer) : 0L;
                                    String str4 = bvbVar.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !bvbVar.text.endsWith("FORBIDDEN")) {
                                        String str5 = bvbVar.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                jq7.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                jq7.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(md6.M0(2131748135, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = bvbVar.text;
                                    jlb O02 = m3 < 0 ? rd7.w1(i).O0(Long.valueOf(-m3)) : null;
                                    String str7 = bvbVar.text;
                                    str7.getClass();
                                    switch (str7.hashCode()) {
                                        case -1813346101:
                                            if (str7.equals("CHAT_SEND_VOICES_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -1755013292:
                                            if (str7.equals("CHAT_SEND_PLAIN_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -1463451737:
                                            if (str7.equals("CHAT_SEND_AUDIOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case -446466679:
                                            if (str7.equals("CHAT_SEND_POLL_FORBIDDEN")) {
                                                c = 3;
                                                break;
                                            }
                                            break;
                                        case 469767429:
                                            if (str7.equals("CHAT_SEND_DOCS_FORBIDDEN")) {
                                                c = 4;
                                                break;
                                            }
                                            break;
                                        case 788688112:
                                            if (str7.equals("CHAT_SEND_ROUNDVIDEOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case 963091938:
                                            if (str7.equals("CHAT_SEND_VIDEOS_FORBIDDEN")) {
                                                c = 6;
                                                break;
                                            }
                                            break;
                                        case 1100757753:
                                            if (str7.equals("CHAT_SEND_GIFS_FORBIDDEN")) {
                                                c = 7;
                                                break;
                                            }
                                            break;
                                        case 1146489803:
                                            if (str7.equals("CHAT_SEND_PHOTOS_FORBIDDEN")) {
                                                break;
                                            }
                                            break;
                                        case 1701620704:
                                            if (str7.equals("CHAT_SEND_STICKERS_FORBIDDEN")) {
                                                c = '\t';
                                                break;
                                            }
                                            break;
                                    }
                                    /*  JADX ERROR: Method code generation error
                                        java.lang.NullPointerException: Switch insn not found in header
                                        	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                                        */
                                    /*
                                        Method dump skipped, instructions count: 2654
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: sk.c0(int, bvb, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
                                }

                                public static void d(gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    gt7Var3.setMinValue(i2);
                                    int value = gt7Var3.getValue();
                                    gt7Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = gt7Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    gt7Var.setMinValue(i);
                                }

                                public static void d0(Context context, ave aveVar, String str, xcd xcdVar, final xjf xjfVar, a62 a62Var) {
                                    Activity X = pm.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final bf[] bfVarArr = new bf[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                                    String M0 = md6.M0(2131746684, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = md6.M0(2131746685, null);
                                    final zj zjVar = new zj(context);
                                    zjVar.setTextSize(1, 16.0f);
                                    int i = eve.d5;
                                    fwe.X(zjVar, i, aveVar);
                                    fwe.D(zjVar, eve.Gi, aveVar);
                                    zjVar.setHint(md6.M0(2131746683, null));
                                    zjVar.setInputType(17);
                                    zjVar.setImeOptions(6);
                                    zjVar.setMaxLines(10);
                                    zjVar.setSingleLine(false);
                                    zjVar.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(13.0f));
                                    zjVar.setCursorWidth(1.5f);
                                    zjVar.B(eve.k6, aveVar);
                                    if (str != null) {
                                        zjVar.setText(str);
                                        zjVar.setSelection(str.length());
                                    }
                                    zjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: fi
                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                            if (i2 != 6) {
                                                return false;
                                            }
                                            zj zjVar2 = zj.this;
                                            String trim = zjVar2.getText().toString().trim();
                                            if (!(TextUtils.isEmpty(trim) ? false : sk.a.matcher(trim.trim()).matches())) {
                                                pm.E3(zjVar2);
                                                return true;
                                            }
                                            xjfVar.a(trim);
                                            bf bfVar2 = bfVarArr[0];
                                            if (bfVar2 != null) {
                                                bfVar2.dismiss();
                                            }
                                            View view = currentFocus;
                                            if (view != null) {
                                                view.requestFocus();
                                            }
                                            return true;
                                        }
                                    });
                                    ShapeDrawable Z = eve.Z(pm.M(22.0f), eve.q1(0.06f, eve.u0(i, aveVar)));
                                    bwe K = fwe.K(0.06f, i);
                                    zjVar.setBackground(Z);
                                    fwe.j(zjVar, Z, K, null, aveVar);
                                    LinearLayout j = s98.j(context, 1);
                                    j.addView(zjVar, f2i.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i2 = z6g.f;
                                    if (xcdVar != null && (xcdVar.site_name != null || xcdVar.title != null || xcdVar.description != null || xcdVar.photo != null || xcdVar.document != null)) {
                                        z6g z6gVar = new z6g(context, aveVar);
                                        z6gVar.setWebPage(xcdVar);
                                        j.addView(z6gVar, f2i.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(j);
                                    bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                                    alertDialog$Builder.j(md6.M0(2131751277, null), new n(zjVar, xjfVar, (byte) 5));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), new wh((byte) 10));
                                    if (a62Var != null) {
                                        alertDialog$Builder.h(md6.M0(2131751521, null), new l0(a62Var, (byte) 16));
                                    }
                                    bfVarArr[0] = bfVar;
                                    bfVar.n0 = false;
                                    bfVar.setOnDismissListener(new n1(zjVar, (byte) 2));
                                    bfVarArr[0].setOnShowListener(new gi(zjVar, b));
                                    bfVarArr[0].show();
                                    TextView textView = (TextView) bfVarArr[0].d(-3);
                                    if (textView != null) {
                                        fwe.X(textView, eve.k7, null);
                                    }
                                }

                                public static void e(TextView textView, gt7 gt7Var, xj xjVar, yj yjVar) {
                                    int value = gt7Var.getValue();
                                    int value2 = xjVar.getValue();
                                    int value3 = yjVar.getValue();
                                    Calendar calendar = Calendar.getInstance();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    calendar.setTimeInMillis(currentTimeMillis);
                                    calendar.add(6, value);
                                    calendar.set(11, value2);
                                    calendar.set(12, value3);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
                                    int i = timeInMillis / 86400;
                                    int i2 = (timeInMillis % 86400) / 3600;
                                    int i3 = (timeInMillis % 3600) / 60;
                                    textView.setText(md6.a0(null, null, 2131746705, md6.a0(null, null, 2131746704, i > 0 ? md6.G(i, "Days", new Object[0]) : "", i2 > 0 ? md6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? md6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(bvb bvbVar, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    bf bfVar;
                                    byte b;
                                    if (bvbVar == null || bvbVar.code == 406 || bvbVar.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = md6.M0(R.string.AppName, null);
                                    bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    String str = bvbVar.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            bfVar.X = md6.M0(2131748364, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            bfVar.X = md6.M0(2131746123, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            bfVar.X = md6.M0(2131751671, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                bfVar.X = md6.M0(2131749031, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131752195, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            bfVar.X = md6.M0(2131743079, null);
                                            break;
                                        case "PEER_FLOOD":
                                            bfVar.X = md6.M0(2131747662, null);
                                            alertDialog$Builder.g(md6.M0(2131747932, null), new j6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                bfVar.X = md6.M0(2131749029, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131752193, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof d3e)) {
                                                bfVar.X = md6.M0(2131754470, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            bfVar.X = md6.M0(2131742089, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            bfVar.X = md6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                bfVar.X = md6.M0(2131749032, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131752196, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                bfVar.X = md6.M0(2131749030, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131752194, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            bfVar.V = md6.M0(2131752207, null);
                                            if (!(tLObject instanceof f2e)) {
                                                bfVar.X = md6.M0(2131752208, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131752209, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            bfVar.V = md6.M0(2131752207, null);
                                            bfVar.X = md6.M0(2131743108, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                bfVar.X = md6.M0(2131749028, null);
                                                break;
                                            } else {
                                                bfVar.X = md6.M0(2131752192, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            bfVar.X = md6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    bfVar.X = md6.M0(2131748751, null);
                                                    break;
                                                } else {
                                                    bfVar.X = md6.M0(2131748754, null);
                                                    break;
                                                }
                                            } else {
                                                bfVar.X = md6.M0(2131748753, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            bfVar.V = md6.M0(2131742652, null);
                                            bfVar.X = md6.M0(2131742722, null);
                                            break;
                                        default:
                                            bfVar.X = md6.M0(2131751028, null) + "\n" + bvbVar.text;
                                            break;
                                    }
                                    b50.v(null, 2131747363, alertDialog$Builder, null);
                                }

                                public static void f(int i, jlb jlbVar, qnd qndVar) {
                                    w8d w8dVar;
                                    if (qndVar == null || qndVar.missing_invitees.isEmpty() || jlbVar == null) {
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<uhc> arrayList4 = qndVar.missing_invitees;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        uhc uhcVar = arrayList4.get(i2);
                                        i2++;
                                        uhc uhcVar2 = uhcVar;
                                        if (qndVar.updates != null) {
                                            for (int i3 = 0; i3 < qndVar.updates.users.size(); i3++) {
                                                w8dVar = qndVar.updates.users.get(i3);
                                                if (w8dVar.id == uhcVar2.user_id) {
                                                    break;
                                                }
                                            }
                                        }
                                        w8dVar = null;
                                        if (w8dVar == null) {
                                            w8dVar = rd7.w1(i).b2(Long.valueOf(uhcVar2.user_id));
                                        }
                                        if (w8dVar != null) {
                                            arrayList.add(w8dVar);
                                            if (uhcVar2.premium_required_for_pm) {
                                                arrayList2.add(Long.valueOf(w8dVar.id));
                                            }
                                            if (uhcVar2.premium_would_allow_invite) {
                                                arrayList3.add(Long.valueOf(w8dVar.id));
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        return;
                                    }
                                    pm.i3(new h87(i, (Object) jlbVar, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 2), 200L);
                                }

                                public static bf f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, xjf xjfVar, ave aveVar, boolean z) {
                                    if (activity == null) {
                                        xjfVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
                                    byte b2 = 1;
                                    gg2[] gg2VarArr = new gg2[1];
                                    boolean[] zArr = {false};
                                    ac acVar = new ac(activity, (byte) 14);
                                    jq7.i(acVar);
                                    fwe.X(acVar, eve.d5, aveVar);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((md6.a0 ? 5 : 3) | 48);
                                    acVar.setText(charSequence);
                                    hj hjVar = new hj(activity, gg2VarArr, (byte) 4);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.K = (byte) 6;
                                    alertDialog$Builder.n(hjVar);
                                    TextView textView = new TextView(activity);
                                    vd4.x(textView, eve.y8, aveVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    hjVar.addView(textView, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    hjVar.addView(acVar, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        gg2 gg2Var = new gg2(1, aveVar, activity);
                                        gg2VarArr[0] = gg2Var;
                                        int i = eve.c6;
                                        km9 d0 = eve.d0(eve.u0(i, aveVar), 7, pm.M(12.0f));
                                        bwe M = fwe.M(i);
                                        gg2Var.setBackground(d0);
                                        fwe.j(gg2Var, d0, null, M, aveVar);
                                        gg2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (md6.a0 ? 5 : 3) | 16;
                                        gg2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        gg2VarArr[0].e(charSequence2, "", false, false, false);
                                        gg2VarArr[0].setPadding(md6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), md6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                                        hjVar.addView(gg2VarArr[0], f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        gg2VarArr[0].setOnClickListener(new kf(zArr, b2));
                                    }
                                    alertDialog$Builder.j(str2, new vf(b, xjfVar, zArr));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    if (z) {
                                        bfVar.Y0 = true;
                                    }
                                    bfVar.show();
                                    return bfVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = gt7Var.getValue();
                                    int value2 = gt7Var2.getValue();
                                    int value3 = gt7Var3.getValue();
                                    Calendar calendar = Calendar.getInstance();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    calendar.setTimeInMillis(currentTimeMillis);
                                    int i6 = calendar.get(1);
                                    calendar.get(6);
                                    if (j2 > 0) {
                                        i2 = i6;
                                        calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
                                        calendar.set(11, 23);
                                        calendar.set(12, 59);
                                        calendar.set(13, 59);
                                        calendar.set(14, 0);
                                        j3 = currentTimeMillis;
                                        i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
                                        j4 = calendar.getTimeInMillis();
                                        i4 = 23;
                                        i5 = 59;
                                    } else {
                                        j3 = currentTimeMillis;
                                        i2 = i6;
                                        j4 = j2;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    int i7 = i5;
                                    long millis = j > 0 ? TimeUnit.SECONDS.toMillis(j) : 60000L;
                                    long j5 = j3 + millis;
                                    calendar.setTimeInMillis(j5);
                                    int i8 = calendar.get(11);
                                    int i9 = calendar.get(12);
                                    long j6 = j4;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.add(6, value);
                                    calendar.set(11, value2);
                                    calendar.set(12, value3);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    long timeInMillis = calendar.getTimeInMillis();
                                    gt7Var.setMinValue(0);
                                    if (j6 > 0) {
                                        gt7Var.setMaxValue(i3);
                                    }
                                    int value4 = gt7Var.getValue();
                                    gt7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        gt7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = gt7Var2.getValue();
                                    gt7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        gt7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = gt7Var3.getValue();
                                    if (timeInMillis <= j5) {
                                        calendar.setTimeInMillis(j5);
                                    } else if (j6 > 0 && timeInMillis > j6) {
                                        calendar.setTimeInMillis(j6);
                                    }
                                    int i10 = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.add(6, value4);
                                    calendar.set(11, value5);
                                    calendar.set(12, value6);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    long timeInMillis2 = calendar.getTimeInMillis();
                                    if (textView != null) {
                                        textView.setText(md6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = md6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? md6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? md6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : md6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(md6.a0("VoipChannelScheduleInfo", null, 2131742809, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(md6.a0("VoipGroupScheduleInfo", null, 2131742688, objArr2));
                                        }
                                    } else {
                                        z = true;
                                        z2 = false;
                                    }
                                    return timeInMillis - j3 > millis ? z : z2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                                /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
                                /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
                                /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r0v37, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
                                /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                                /* JADX WARN: Type inference failed for: r14v15 */
                                /* JADX WARN: Type inference failed for: r14v6, types: [ave, java.lang.String, te] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [gg2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [gg2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [gg2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final w8d w8dVar, final jlb jlbVar, final eub eubVar, final boolean z, nlb nlbVar, final ag7 ag7Var, ave aveVar) {
                                    long j2;
                                    boolean z2;
                                    String str;
                                    String M0;
                                    ?? r9;
                                    ?? r14;
                                    TextView textView;
                                    String str2;
                                    if (eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    final l5 accountInstance = eVar.getAccountInstance();
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, aveVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = rd7.w1(eVar.getCurrentAccount()).c4;
                                    int i = 1;
                                    if (eubVar == null) {
                                        j2 = j;
                                        if (!tm6.z("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            bf bfVar = alertDialog$Builder.a;
                                            if (w8dVar == null) {
                                                bfVar.V = md6.a0("BlockUserTitle", null, 2131753639, hif.k(w8dVar, true));
                                                bfVar.X = pm.X2(md6.a0("BlockUserAlert", null, 2131753645, hif.k(w8dVar, true)));
                                                String M02 = md6.M0(2131753647, null);
                                                int i2 = 2;
                                                r9 = new gg2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        gg2 gg2Var = new gg2(i, aveVar, eVar.getParentActivity());
                                                        r9[i4] = gg2Var;
                                                        gg2Var.setBackgroundDrawable(eve.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(md6.M0(2131751425, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(md6.a0("DeleteThisChat", null, 2131751405, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], f2i.o(-1, -2));
                                                        r9[i4].setOnClickListener(new cg(r9, b));
                                                    } else {
                                                        str2 = M02;
                                                    }
                                                    i4++;
                                                    M02 = str2;
                                                    i = 1;
                                                    i2 = 2;
                                                    i3 = 0;
                                                }
                                                alertDialog$Builder.n(linearLayout);
                                                M0 = M02;
                                                r14 = 0;
                                            } else {
                                                if (jlbVar == null || !z) {
                                                    str = null;
                                                    str = null;
                                                    bfVar.V = md6.M0(2131745729, null);
                                                    if (!lc2.T(jlbVar) || jlbVar.megagroup) {
                                                        bfVar.X = md6.M0(2131745733, null);
                                                    } else {
                                                        bfVar.X = md6.M0(2131745734, null);
                                                    }
                                                } else {
                                                    bfVar.V = md6.M0(2131745718, null);
                                                    if (nlbVar != null) {
                                                        ykb ykbVar = nlbVar.location;
                                                        if (ykbVar instanceof zkb) {
                                                            str = null;
                                                            bfVar.X = pm.X2(md6.a0("ReportUnrelatedGroupText", null, 2131745717, ((zkb) ykbVar).address));
                                                        }
                                                    }
                                                    str = null;
                                                    bfVar.X = md6.M0(2131745716, null);
                                                }
                                                M0 = md6.M0(2131745759, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final gg2[] gg2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new te() { // from class: dg
                                                @Override // te
                                                public final void r(bf bfVar2, int i5) {
                                                    gg2 gg2Var2;
                                                    w8d w8dVar2 = w8d.this;
                                                    l5 l5Var = accountInstance;
                                                    if (w8dVar2 != null) {
                                                        rd7.w1(l5Var.a).u(w8dVar2.id);
                                                    }
                                                    gg2[] gg2VarArr2 = gg2VarArr;
                                                    long j4 = j3;
                                                    jlb jlbVar2 = jlbVar;
                                                    if (gg2VarArr2 == null || ((gg2Var2 = gg2VarArr2[0]) != null && gg2Var2.b())) {
                                                        rd7.w1(l5Var.a).E4(j4, w8dVar2, jlbVar2, eubVar, jlbVar2 != null && z);
                                                    }
                                                    ag7 ag7Var2 = ag7Var;
                                                    if (gg2VarArr2 != null && !gg2VarArr2[1].b()) {
                                                        ag7Var2.a(0);
                                                        return;
                                                    }
                                                    if (jlbVar2 == null) {
                                                        rd7.w1(l5Var.a).V(0, j4, false);
                                                    } else if (lc2.r0(jlbVar2)) {
                                                        rd7.w1(l5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = l5Var.a;
                                                        rd7.w1(i6).e0(-j4, rd7.w1(i6).b2(Long.valueOf(yhf.h(i6).e())));
                                                    }
                                                    ag7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(md6.M0(2131752532, r14), r14);
                                            eVar.showDialog(bfVar);
                                            textView = (TextView) bfVar.d(-1);
                                            if (textView == null) {
                                                fwe.X(textView, eve.k7, r14);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        j2 = j;
                                    }
                                    z2 = true;
                                    bf bfVar2 = alertDialog$Builder.a;
                                    if (w8dVar == null) {
                                    }
                                    final gg2[] gg2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new te() { // from class: dg
                                        @Override // te
                                        public final void r(bf bfVar22, int i5) {
                                            gg2 gg2Var2;
                                            w8d w8dVar2 = w8d.this;
                                            l5 l5Var = accountInstance;
                                            if (w8dVar2 != null) {
                                                rd7.w1(l5Var.a).u(w8dVar2.id);
                                            }
                                            gg2[] gg2VarArr22 = gg2VarArr2;
                                            long j4 = j32;
                                            jlb jlbVar2 = jlbVar;
                                            if (gg2VarArr22 == null || ((gg2Var2 = gg2VarArr22[0]) != null && gg2Var2.b())) {
                                                rd7.w1(l5Var.a).E4(j4, w8dVar2, jlbVar2, eubVar, jlbVar2 != null && z);
                                            }
                                            ag7 ag7Var2 = ag7Var;
                                            if (gg2VarArr22 != null && !gg2VarArr22[1].b()) {
                                                ag7Var2.a(0);
                                                return;
                                            }
                                            if (jlbVar2 == null) {
                                                rd7.w1(l5Var.a).V(0, j4, false);
                                            } else if (lc2.r0(jlbVar2)) {
                                                rd7.w1(l5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = l5Var.a;
                                                rd7.w1(i6).e0(-j4, rd7.w1(i6).b2(Long.valueOf(yhf.h(i6).e())));
                                            }
                                            ag7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, r14), r14);
                                    eVar.showDialog(bfVar2);
                                    textView = (TextView) bfVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    jlb O0;
                                    if (!pth.y(j) || (O0 = rd7.w1(i).O0(Long.valueOf(-j))) == null || !O0.slowmode_enabled || lc2.N(O0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        nlb P0 = rd7.w1(i).P0(O0.id);
                                        if (P0 == null) {
                                            P0 = hg7.c0(i).J0(O0.id, lc2.T(O0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, O0.title, md6.M0(2131744794, null)).o();
                                    return true;
                                }

                                public static void h0(ku1 ku1Var, n57 n57Var, long j, ave aveVar, hm1 hm1Var) {
                                    if (ku1Var.getParentActivity() == null || n57Var == null) {
                                        return;
                                    }
                                    l5 accountInstance = ku1Var.getAccountInstance();
                                    w8d b2 = j > 0 ? rd7.w1(accountInstance.a).b2(Long.valueOf(j)) : null;
                                    jlb O0 = j < 0 ? rd7.w1(accountInstance.a).O0(Long.valueOf(-j)) : null;
                                    if (b2 == null && O0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, ku1Var.getParentActivity());
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.Q0 = false;
                                    bfVar.R = new n1(hm1Var, (byte) 3);
                                    bfVar.V = md6.M0(2131753646, null);
                                    byte b = 1;
                                    if (b2 != null) {
                                        bfVar.X = pm.X2(md6.a0("BlockUserReplyAlert", null, 2131753640, hif.k(b2, true)));
                                    } else {
                                        bfVar.X = pm.X2(md6.a0("BlockUserReplyAlert", null, 2131753640, O0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(ku1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    gg2[] gg2VarArr = {new gg2(1, aveVar, ku1Var.getParentActivity())};
                                    gg2VarArr[0].setBackgroundDrawable(eve.L0(false));
                                    gg2VarArr[0].setTag(0);
                                    gg2VarArr[0].e(md6.M0(2131751425, null), "", true, false, false);
                                    gg2VarArr[0].setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                    linearLayout.addView(gg2VarArr[0], f2i.o(-1, -2));
                                    gg2VarArr[0].setOnClickListener(new cg(gg2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(md6.M0(2131753649, null), new vi(b2, accountInstance, ku1Var, O0, n57Var, gg2VarArr, aveVar));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    ku1Var.showDialog(bfVar);
                                    TextView textView = (TextView) bfVar.d(-1);
                                    if (textView != null) {
                                        fwe.X(textView, eve.k7, null);
                                    }
                                }

                                public static bf i(Activity activity, ok okVar) {
                                    if (yhf.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    bf bfVar = alertDialog$Builder.a;
                                    ee eeVar = bfVar.M0;
                                    bf[] bfVarArr = new bf[1];
                                    LinearLayout n = vd4.n(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            bfVar.V = md6.M0(2131745194, null);
                                            alertDialog$Builder.n(n);
                                            alertDialog$Builder.j(md6.M0(2131752532, null), null);
                                            bfVarArr[0] = bfVar;
                                            return bfVar;
                                        }
                                        if (yhf.h(i).f() != null) {
                                            m5 m5Var = new m5(activity, false);
                                            m5Var.f = i;
                                            w8d f = yhf.h(i).f();
                                            md0 md0Var = m5Var.e;
                                            md0Var.p(f);
                                            m5Var.a.l(wu2.m(0, f.first_name, f.last_name), false);
                                            vf0 vf0Var = m5Var.c;
                                            vf0Var.getImageReceiver().d = i;
                                            vf0Var.h(f, md0Var);
                                            m5Var.d.setVisibility(4);
                                            m5Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                                            m5Var.setBackgroundDrawable(eve.L0(false));
                                            n.addView(m5Var, f2i.o(-1, 50));
                                            m5Var.setOnClickListener(new b0(bfVarArr, eeVar, okVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    ny0 g = s98.g(1, null, context, false);
                                    LinearLayout j2 = s98.j(context, 1);
                                    j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    j2.addView(frameLayout, f2i.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, f2i.e(-1, -1, 17));
                                    int M = pm.M(80.0f);
                                    int i2 = eve.xi;
                                    ShapeDrawable I = eve.I(M, eve.v0(null, i2, false));
                                    bwe M2 = fwe.M(i2);
                                    frameLayout2.setBackground(I);
                                    fwe.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, f2i.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i3 = eve.A6;
                                    vd4.x(textView, i3, null, 1, 20.0f);
                                    textView.setText(md6.M0(2131752567, null));
                                    textView.setGravity(17);
                                    TextView i4 = dja.i(j2, textView, f2i.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    fwe.X(i4, i3, null);
                                    i4.setTextSize(1, 14.0f);
                                    s98.p(null, null, 2131752568, new Object[]{pth.k(i, j)}, i4);
                                    i4.setGravity(17);
                                    j2.addView(i4, f2i.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    e61 e61Var = new e61(null, context, true);
                                    e61Var.i(md6.M0(2131752569, null), false, true);
                                    j2.addView(e61Var, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    g.Q = j2;
                                    e61Var.setOnClickListener(new yi(i, e61Var, g, j));
                                    g.D();
                                    g.show();
                                }

                                public static bf j(Context context, ave aveVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                                    String M0 = md6.M0(2131754196, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = M0;
                                    int i = eve.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, eve.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(md6.M0(2131746832, null), new pi(context, (byte) 1));
                                    alertDialog$Builder.g(md6.M0(2131751695, null), null);
                                    return bfVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.A(str).intValue();
                                    String G = intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = md6.M0(R.string.AppName, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = md6.a0("FloodWaitTime", null, 2131750604, G);
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    eVar.showDialog(bfVar, true, null);
                                }

                                public static void k(Context context, ave aveVar, qk qkVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    boolean z = false;
                                    int i = eve.d5;
                                    if (aveVar != null) {
                                        v0 = aveVar.f(i);
                                        v02 = aveVar.f(eve.b5);
                                        aveVar.f(eve.sj);
                                        aveVar.f(eve.wj);
                                        aveVar.f(eve.y8);
                                        aveVar.f(eve.A8);
                                        aveVar.f(eve.c6);
                                        v03 = aveVar.f(eve.Bi);
                                        v04 = aveVar.f(eve.xi);
                                        v05 = aveVar.f(eve.zi);
                                    } else {
                                        v0 = eve.v0(null, i, false);
                                        v02 = eve.v0(null, eve.b5, false);
                                        eve.v0(null, eve.sj, false);
                                        eve.v0(null, eve.wj, false);
                                        eve.v0(null, eve.y8, false);
                                        eve.v0(null, eve.A8, false);
                                        eve.v0(null, eve.c6, false);
                                        v03 = eve.v0(null, eve.Bi, false);
                                        v04 = eve.v0(null, eve.xi, false);
                                        v05 = eve.v0(null, eve.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    t25 t25Var = new t25(context, aveVar);
                                    ((ny0) t25Var.a).x0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    ck ckVar = new ck(context, aveVar, iArr);
                                    ckVar.setMinValue(0);
                                    ckVar.setMaxValue(16);
                                    ckVar.setTextColor(v0);
                                    ckVar.setValue(0);
                                    byte b = 0;
                                    ckVar.setFormatter(new li(iArr, b));
                                    dk dkVar = new dk(context, ckVar, b);
                                    boolean z2 = true;
                                    dkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    dkVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(md6.M0(2131753831, null));
                                    textView.setTextColor(v0);
                                    sr2.s(textView, 1, 20.0f);
                                    frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    dkVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    ek ekVar = new ek(context, z2, z2, z, (byte) 0);
                                    linearLayout.addView(ckVar, f2i.l(1.0f, 0, jq7.s4));
                                    ekVar.setPadding(0, 0, 0, 0);
                                    ekVar.setGravity(17);
                                    ekVar.setTextColor(i5);
                                    ekVar.setTextSize(pm.M(14.0f));
                                    ekVar.setTypeface(pm.o());
                                    int M = pm.M(8.0f);
                                    ekVar.setBackgroundDrawable(eve.h0(M, M, M, M, i2, i3, i3));
                                    dkVar.addView(ekVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    ekVar.setText(md6.M0(2131751357, null));
                                    ckVar.setOnValueChangedListener(new l0(ekVar, (byte) 17));
                                    ekVar.setOnClickListener(new xh((Object) iArr, (Object) ckVar, (Object) qkVar, (Object) t25Var, (byte) 1));
                                    ny0 ny0Var = (ny0) t25Var.a;
                                    ny0Var.Q = dkVar;
                                    ny0Var.show();
                                    ny0Var.p0(i4);
                                    ny0Var.E(i4);
                                }

                                public static void k0(Context context, ave aveVar, int i, cwc cwcVar, long j, Runnable runnable) {
                                    TLObject f2 = rd7.w1(i).f2(j);
                                    LinearLayout j2 = s98.j(context, 1);
                                    j2.addView(new bd(context, cwcVar, f2), f2i.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    fwe.X(textView, eve.d5, aveVar);
                                    textView.setTextSize(1, 16.0f);
                                    s98.p(null, null, 2131749265, new Object[]{pth.G(null, null, f2)}, textView);
                                    j2.addView(textView, f2i.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                                    alertDialog$Builder.n(j2);
                                    alertDialog$Builder.j(md6.M0(2131749266, null), new gg(runnable, (byte) 2));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static t25 l(Context context, String str, String str2, wfb wfbVar, xjf xjfVar, Runnable runnable, boolean z, boolean z2, ave aveVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    t25 t25Var = new t25(context, aveVar);
                                    byte b = 0;
                                    ((ny0) t25Var.a).x0 = false;
                                    gt7 gt7Var = new gt7(context, aveVar);
                                    gt7Var.setTextOffset(pm.M(10.0f));
                                    gt7Var.setItemCount(5);
                                    gt7 gt7Var2 = new gt7(context, aveVar);
                                    gt7Var2.setItemCount(5);
                                    gt7Var2.setTextOffset(-pm.M(10.0f));
                                    gt7 gt7Var3 = new gt7(context, aveVar);
                                    gt7Var3.setItemCount(5);
                                    gt7Var3.setTextOffset(-pm.M(24.0f));
                                    vj vjVar = new vj(context, gt7Var, gt7Var2, gt7Var3, (byte) 0);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    vjVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    vd4.x(textView, eve.d5, aveVar, 1, 20.0f);
                                    frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    yf yfVar = new yf(gt7Var3, i5, gt7Var, gt7Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    ac acVar = new ac(context, (byte) 6);
                                    linearLayout.addView(gt7Var, f2i.l(0.25f, 0, jq7.s4));
                                    gt7Var.setMinValue(1);
                                    gt7Var.setMaxValue(31);
                                    gt7Var.setWrapSelectorWheel(false);
                                    gt7Var.setFormatter(new v83((byte) 17));
                                    l0 l0Var = new l0(yfVar, (byte) 11);
                                    gt7Var.setOnScrollListener(l0Var);
                                    gt7Var2.setMinValue(0);
                                    gt7Var2.setMaxValue(11);
                                    gt7Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                    gt7Var2.setFormatter(new v83((byte) 18));
                                    gt7Var2.setOnScrollListener(l0Var);
                                    gt7Var3.setMinValue(i);
                                    gt7Var3.setMaxValue(i5);
                                    gt7Var3.setWrapSelectorWheel(false);
                                    gt7Var3.setFormatter(new zf(i5, b));
                                    linearLayout.addView(gt7Var3, f2i.l(0.25f, 0, jq7.s4));
                                    gt7Var3.setOnScrollListener(l0Var);
                                    if (wfbVar != null) {
                                        gt7Var.setValue(wfbVar.day);
                                        gt7Var2.setValue(wfbVar.month - 1);
                                        if ((wfbVar.flags & 1) != 0) {
                                            gt7Var3.setValue(wfbVar.year);
                                        } else {
                                            gt7Var3.setValue(i5);
                                        }
                                    } else {
                                        gt7Var.setValue(calendar.get(5));
                                        gt7Var2.setValue(calendar.get(2));
                                        gt7Var3.setValue(i5);
                                    }
                                    yfVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        x76 x76Var = new x76(context, null);
                                        x76Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                        x76Var.setTextSize(1, 13.0f);
                                        fwe.X(x76Var, eve.k5, aveVar);
                                        fwe.G(x76Var, eve.Rc, aveVar);
                                        x76Var.setGravity(17);
                                        frameLayout2.addView(x76Var, f2i.e(-2, -2, 17));
                                        vjVar.addView(frameLayout2, f2i.o(-1, -2));
                                        int i6 = yhf.w0;
                                        ze zeVar = new ze(i6, (Object) x76Var, (byte) 1);
                                        zeVar.run();
                                        jq7.f(i6).h(frameLayout2, jq7.m0, new fe2(zeVar, (byte) 2));
                                        wu2.r(i6).D(false);
                                    }
                                    if (z) {
                                        e61 e61Var = new e61(aveVar, context, false);
                                        e61Var.i(md6.M0(2131751593, null), false, true);
                                        e61Var.setOnClickListener(new ag(gt7Var3, i5, yfVar, b));
                                        vjVar.addView(e61Var, f2i.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    fwe.X(acVar, eve.Bi, aveVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(pm.o());
                                    acVar.setText(str2);
                                    int M = pm.M(24.0f);
                                    int i7 = eve.xi;
                                    int u0 = eve.u0(i7, aveVar);
                                    int i8 = eve.zi;
                                    int u02 = eve.u0(i8, aveVar);
                                    km9 h0 = eve.h0(M, M, M, M, u0, u02, u02);
                                    bwe M2 = fwe.M(i7);
                                    bwe M3 = fwe.M(i8);
                                    acVar.setBackground(h0);
                                    fwe.j(acVar, h0, M2, M3, aveVar);
                                    bai.b(acVar, 0.02f, 1.2f);
                                    vjVar.addView(acVar, f2i.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    acVar.setOnClickListener(new bg(gt7Var, gt7Var2, gt7Var3, i5, t25Var, xjfVar));
                                    if (z2) {
                                        e61 e61Var2 = new e61(aveVar, context, false);
                                        e61Var2.i(md6.M0(2131753669, null), false, true);
                                        e61Var2.f();
                                        e61Var2.setOnClickListener(new s(t25Var, xjfVar, (byte) 12));
                                        vjVar.addView(e61Var2, f2i.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((ny0) t25Var.a).Q = vjVar;
                                    return t25Var;
                                }

                                public static void l0(Context context, ave aveVar, String str, boolean z, final qjf qjfVar) {
                                    if (pm.G1(context)) {
                                        final byte b = 1;
                                        final bf[] bfVarArr = new bf[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                                        String M0 = md6.M0(2131747311, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = eve.d5;
                                        fwe.X(textView, i, aveVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
                                        ShapeDrawable Z = eve.Z(pm.M(22.0f), eve.q1(0.06f, eve.u0(i, aveVar)));
                                        bwe K = fwe.K(0.06f, i);
                                        textView.setBackground(Z);
                                        fwe.j(textView, Z, K, null, aveVar);
                                        final gg2 gg2Var = new gg2(1, aveVar, context);
                                        gg2Var.setMultiline(true);
                                        gg2Var.getTextView().getLayoutParams().width = -1;
                                        gg2Var.getTextView().setSingleLine(false);
                                        gg2Var.getTextView().setMaxLines(3);
                                        gg2Var.getTextView().setTextSize(1, 16.0f);
                                        gg2Var.e(md6.M0(z ? 2131752820 : 2131752819, null), "", false, false, false);
                                        gg2Var.setOnClickListener(new cj(gg2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, f2i.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(gg2Var, f2i.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                                        alertDialog$Builder.j(md6.M0(2131747349, null), new te() { // from class: dj
                                            @Override // te
                                            public final void r(bf bfVar2, int i2) {
                                                byte b3 = b2;
                                                bf[] bfVarArr2 = bfVarArr;
                                                gg2 gg2Var2 = gg2Var;
                                                qjf qjfVar2 = qjfVar;
                                                switch (b3) {
                                                    case 0:
                                                        qjfVar2.a(Boolean.TRUE, Boolean.valueOf(gg2Var2.b()));
                                                        bf bfVar3 = bfVarArr2[0];
                                                        if (bfVar3 != null) {
                                                            bfVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        qjfVar2.a(Boolean.FALSE, Boolean.valueOf(gg2Var2.b()));
                                                        bf bfVar4 = bfVarArr2[0];
                                                        if (bfVar4 != null) {
                                                            bfVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(md6.M0(2131752532, null), new te() { // from class: dj
                                            @Override // te
                                            public final void r(bf bfVar2, int i2) {
                                                byte b3 = b;
                                                bf[] bfVarArr2 = bfVarArr;
                                                gg2 gg2Var2 = gg2Var;
                                                qjf qjfVar2 = qjfVar;
                                                switch (b3) {
                                                    case 0:
                                                        qjfVar2.a(Boolean.TRUE, Boolean.valueOf(gg2Var2.b()));
                                                        bf bfVar3 = bfVarArr2[0];
                                                        if (bfVar3 != null) {
                                                            bfVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        qjfVar2.a(Boolean.FALSE, Boolean.valueOf(gg2Var2.b()));
                                                        bf bfVar4 = bfVarArr2[0];
                                                        if (bfVar4 != null) {
                                                            bfVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        bfVarArr[0] = alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v17 */
                                /* JADX WARN: Type inference failed for: r5v18, types: [ave, java.lang.String, te] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void m(e eVar, w8d w8dVar, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    kk kkVar = new kk(context, null, (byte) 0);
                                    jq7.i(kkVar);
                                    fwe.X(kkVar, eve.d5, null);
                                    fwe.G(kkVar, eve.Rc, null);
                                    kkVar.setTextSize(1, 16.0f);
                                    kkVar.setGravity((md6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.K = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    md0 md0Var = new md0((ave) null);
                                    md0Var.s(pm.M(18.0f));
                                    vf0 vf0Var = new vf0(context);
                                    vf0Var.setRoundRadius(pm.M(20.0f));
                                    frameLayout.addView(vf0Var, f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    nka nkaVar = new nka(context);
                                    fwe.W(nkaVar, eve.y8, null);
                                    nkaVar.setTextSize(20);
                                    nkaVar.setTypeface(pm.o());
                                    nkaVar.setGravity((md6.a0 ? 5 : 3) | 16);
                                    nkaVar.setEllipsizeByGradient(true);
                                    nkaVar.l(w8dVar.first_name, false);
                                    if (w8dVar.scam) {
                                        nkaVar.i(eve.d1);
                                    } else if (w8dVar.fake) {
                                        nkaVar.i(eve.e1);
                                    } else if (w8dVar.verified) {
                                        Drawable e = b50.e(context, R.drawable.verified_area);
                                        int i = eve.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        fwe.x(nkaVar, e, i, null, mode);
                                        Drawable e2 = b50.e(context, R.drawable.verified_check);
                                        fwe.x(nkaVar, e2, eve.u9, null, mode);
                                        nkaVar.i(new mm2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    fwe.X(textView, eve.g5, null);
                                    qm8.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new fg(w8dVar, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(md6.M0(2131747936, null).concat("  "));
                                    jm2 jm2Var = new jm2(R.drawable.attach_arrow_right, 0);
                                    jm2Var.n = 1;
                                    jm2Var.c(pm.M(10.0f));
                                    valueOf.setSpan(jm2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = md6.a0;
                                    frameLayout.addView(nkaVar, f2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = md6.a0;
                                    frameLayout.addView(textView, f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(kkVar, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (hif.B(w8dVar)) {
                                        md0Var.p = 0.8f;
                                        md0Var.f(12);
                                        r5 = 0;
                                        vf0Var.m(null, null, md0Var, w8dVar);
                                    } else {
                                        r5 = 0;
                                        md0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        md0Var.p(w8dVar);
                                        vf0Var.h(w8dVar, md0Var);
                                    }
                                    byte b = 0;
                                    alertDialog$Builder.j(md6.M0(2131744323, r5), new gg(runnable, b));
                                    alertDialog$Builder.g(md6.M0(2131752532, r5), r5);
                                    eVar.showDialog(bfVar, false, new hg(runnable2, b));
                                    kkVar.setText(pm.S2(md6.M0(2131752839, r5), -1, 0, new ig(bfVar, context, b), r5));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, o11 o11Var, xcd xcdVar, ave aveVar) {
                                    if (pm.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (i4h.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            i4h.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), o11Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = i4h.d(str, z);
                                        je2 je2Var = new je2(context, str, j, z2, o11Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                                        String M0 = md6.M0(2131747311, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = eve.d5;
                                        fwe.X(textView, i, aveVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
                                        ShapeDrawable Z = eve.Z(pm.M(22.0f), eve.q1(0.06f, eve.u0(i, aveVar)));
                                        bwe K = fwe.K(0.06f, i);
                                        textView.setBackground(Z);
                                        fwe.j(textView, Z, K, null, aveVar);
                                        LinearLayout j2 = s98.j(context, 1);
                                        j2.addView(textView, f2i.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i2 = z6g.f;
                                        if (xcdVar != null && (xcdVar.site_name != null || xcdVar.title != null || xcdVar.description != null || xcdVar.photo != null || xcdVar.document != null)) {
                                            z6g z6gVar = new z6g(context, aveVar);
                                            z6gVar.setWebPage(xcdVar);
                                            j2.addView(z6gVar, f2i.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(j2);
                                        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                                        alertDialog$Builder.j(md6.M0(2131747349, null), new l0(je2Var, (byte) 18));
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:20:0x0101  */
                                /* JADX WARN: Removed duplicated region for block: B:23:0x0150  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x015b  */
                                /* JADX WARN: Removed duplicated region for block: B:29:0x0161  */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x017c  */
                                /* JADX WARN: Removed duplicated region for block: B:35:0x0183  */
                                /* JADX WARN: Removed duplicated region for block: B:38:0x0189  */
                                /* JADX WARN: Removed duplicated region for block: B:41:0x01a2  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x01ce  */
                                /* JADX WARN: Removed duplicated region for block: B:47:0x020d  */
                                /* JADX WARN: Removed duplicated region for block: B:50:0x021a  */
                                /* JADX WARN: Removed duplicated region for block: B:54:0x0257  */
                                /* JADX WARN: Removed duplicated region for block: B:57:0x0266  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x0220  */
                                /* JADX WARN: Removed duplicated region for block: B:59:0x0212  */
                                /* JADX WARN: Removed duplicated region for block: B:60:0x01a4  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x017e  */
                                /* JADX WARN: Removed duplicated region for block: B:63:0x0163  */
                                /* JADX WARN: Removed duplicated region for block: B:64:0x015d  */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x0103  */
                                /* JADX WARN: Type inference failed for: r8v7 */
                                /* JADX WARN: Type inference failed for: r8v8, types: [ave, java.lang.String, te] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void n(e eVar, AtomicBoolean atomicBoolean, w8d w8dVar, Runnable runnable) {
                                    gg2[] gg2VarArr;
                                    gg2 gg2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    gg2[] gg2VarArr2 = new gg2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    kk kkVar = new kk(context, null, (byte) 1);
                                    jq7.i(kkVar);
                                    fwe.X(kkVar, eve.d5, null);
                                    fwe.G(kkVar, eve.Rc, null);
                                    kkVar.setTextSize(1, 16.0f);
                                    byte b = 3;
                                    kkVar.setGravity((md6.a0 ? 5 : 3) | 48);
                                    hj hjVar = new hj(context, gg2VarArr2, b);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.K = (byte) 6;
                                    alertDialog$Builder.n(hjVar);
                                    md0 md0Var = new md0((ave) null);
                                    md0Var.s(pm.M(18.0f));
                                    vf0 vf0Var = new vf0(context);
                                    vf0Var.setRoundRadius(pm.M(20.0f));
                                    hjVar.addView(vf0Var, f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    nka nkaVar = new nka(context);
                                    fwe.W(nkaVar, eve.y8, null);
                                    nkaVar.setTextSize(20);
                                    nkaVar.setTypeface(pm.o());
                                    nkaVar.setGravity((md6.a0 ? 5 : 3) | 16);
                                    nkaVar.setEllipsizeByGradient(true);
                                    nkaVar.l(w8dVar.first_name, false);
                                    if (w8dVar.scam) {
                                        nkaVar.i(eve.d1);
                                    } else if (w8dVar.fake) {
                                        nkaVar.i(eve.e1);
                                    } else if (w8dVar.verified) {
                                        Drawable e = b50.e(context, R.drawable.verified_area);
                                        int i = eve.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        fwe.x(nkaVar, e, i, null, mode);
                                        Drawable e2 = b50.e(context, R.drawable.verified_check);
                                        gg2VarArr = gg2VarArr2;
                                        fwe.x(nkaVar, e2, eve.u9, null, mode);
                                        nkaVar.i(new mm2(e, e2));
                                        TextView textView = new TextView(context);
                                        fwe.X(textView, eve.g5, null);
                                        byte b2 = 1;
                                        qm8.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!md6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new fg(w8dVar, eVar, alertDialog$Builder, b2));
                                        SpannableString valueOf = SpannableString.valueOf(md6.M0(2131747936, null).concat("  "));
                                        jm2 jm2Var = new jm2(R.drawable.attach_arrow_right, 0);
                                        jm2Var.n = 1;
                                        jm2Var.c(pm.M(10.0f));
                                        valueOf.setSpan(jm2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = md6.a0;
                                        hjVar.addView(nkaVar, f2i.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = md6.a0;
                                        hjVar.addView(textView, f2i.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        hjVar.addView(kkVar, f2i.d(-2, -2.0f, (!md6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        gg2Var = new gg2(1, eVar.getResourceProvider(), context);
                                        gg2VarArr[0] = gg2Var;
                                        if (!gg2Var.L) {
                                            qf1 qf1Var = gg2Var.c;
                                            qf1Var.setLines(3);
                                            qf1Var.setMaxLines(3);
                                            qf1Var.setSingleLine(false);
                                        }
                                        gg2VarArr[0].setBackgroundDrawable(eve.L0(false));
                                        gg2VarArr[0].e(pm.X2(md6.a0(null, null, 2131747312, hif.r(w8dVar))), "", true, false, false);
                                        gg2VarArr[0].setPadding(!md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, !md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                        gg2VarArr[0].c(true, false);
                                        hjVar.addView(gg2VarArr[0], f2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        gg2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                        if (hif.B(w8dVar)) {
                                            r8 = 0;
                                            md0Var.p = 1.0f;
                                            eVar.getCurrentAccount();
                                            md0Var.p(w8dVar);
                                            vf0Var.h(w8dVar, md0Var);
                                        } else {
                                            md0Var.p = 0.8f;
                                            md0Var.f(12);
                                            r8 = 0;
                                            vf0Var.m(null, null, md0Var, w8dVar);
                                        }
                                        byte b3 = 1;
                                        alertDialog$Builder.j(md6.M0(2131744323, r8), new gg(runnable, b3));
                                        alertDialog$Builder.g(md6.M0(2131752532, r8), r8);
                                        eVar.showDialog(bfVar);
                                        kkVar.setText(pm.S2(md6.M0(2131752839, r8), -1, 0, new ig(bfVar, context, b3), r8));
                                    }
                                    gg2VarArr = gg2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    fwe.X(textView2, eve.g5, null);
                                    byte b22 = 1;
                                    qm8.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!md6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new fg(w8dVar, eVar, alertDialog$Builder, b22));
                                    SpannableString valueOf2 = SpannableString.valueOf(md6.M0(2131747936, null).concat("  "));
                                    jm2 jm2Var2 = new jm2(R.drawable.attach_arrow_right, 0);
                                    jm2Var2.n = 1;
                                    jm2Var2.c(pm.M(10.0f));
                                    valueOf2.setSpan(jm2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = md6.a0;
                                    hjVar.addView(nkaVar, f2i.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = md6.a0;
                                    hjVar.addView(textView2, f2i.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    hjVar.addView(kkVar, f2i.d(-2, -2.0f, (!md6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    gg2Var = new gg2(1, eVar.getResourceProvider(), context);
                                    gg2VarArr[0] = gg2Var;
                                    if (!gg2Var.L) {
                                    }
                                    gg2VarArr[0].setBackgroundDrawable(eve.L0(false));
                                    gg2VarArr[0].e(pm.X2(md6.a0(null, null, 2131747312, hif.r(w8dVar))), "", true, false, false);
                                    gg2VarArr[0].setPadding(!md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, !md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                    gg2VarArr[0].c(true, false);
                                    hjVar.addView(gg2VarArr[0], f2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    gg2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                    if (hif.B(w8dVar)) {
                                    }
                                    byte b32 = 1;
                                    alertDialog$Builder.j(md6.M0(2131744323, r8), new gg(runnable, b32));
                                    alertDialog$Builder.g(md6.M0(2131752532, r8), r8);
                                    eVar.showDialog(bfVar);
                                    kkVar.setText(pm.S2(md6.M0(2131752839, r8), -1, 0, new ig(bfVar, context, b32), r8));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static t25 o(Activity activity, ag7 ag7Var, ave aveVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    t25 t25Var = new t25(activity, aveVar);
                                    ((ny0) t25Var.a).x0 = false;
                                    gt7 gt7Var = new gt7(activity, aveVar);
                                    gt7Var.setTextOffset(pm.M(10.0f));
                                    gt7Var.setItemCount(5);
                                    gt7 gt7Var2 = new gt7(activity, aveVar);
                                    gt7Var2.setItemCount(5);
                                    gt7Var2.setTextOffset(-pm.M(10.0f));
                                    gt7 gt7Var3 = new gt7(activity, aveVar);
                                    gt7Var3.setItemCount(5);
                                    gt7Var3.setTextOffset(-pm.M(24.0f));
                                    vj vjVar = new vj(activity, gt7Var, gt7Var2, gt7Var3, (byte) 1);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    vjVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(md6.M0(2131752055, null));
                                    vd4.x(textView, eve.d5, aveVar, 1, 20.0f);
                                    frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    ac acVar = new ac(activity, (byte) 11);
                                    linearLayout.addView(gt7Var, f2i.l(0.25f, 0, jq7.s4));
                                    gt7Var.setMinValue(1);
                                    gt7Var.setMaxValue(31);
                                    gt7Var.setWrapSelectorWheel(false);
                                    gt7Var.setFormatter(new wh((byte) 12));
                                    mh mhVar = new mh(gt7Var, gt7Var2, gt7Var3, (byte) 2);
                                    gt7Var.setOnValueChangedListener(mhVar);
                                    gt7Var2.setMinValue(0);
                                    gt7Var2.setMaxValue(11);
                                    gt7Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                    gt7Var2.setFormatter(new wh((byte) 13));
                                    gt7Var2.setOnValueChangedListener(mhVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    gt7Var3.setMinValue(i);
                                    gt7Var3.setMaxValue(i2);
                                    gt7Var3.setWrapSelectorWheel(false);
                                    gt7Var3.setFormatter(new wh((byte) 14));
                                    linearLayout.addView(gt7Var3, f2i.l(0.25f, 0, jq7.s4));
                                    gt7Var3.setOnValueChangedListener(mhVar);
                                    gt7Var.setValue(31);
                                    gt7Var2.setValue(12);
                                    gt7Var3.setValue(i2);
                                    b(gt7Var, gt7Var2, gt7Var3);
                                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    fwe.X(acVar, eve.Bi, aveVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(pm.o());
                                    acVar.setText(md6.M0(2131748707, null));
                                    int M = pm.M(8.0f);
                                    int i3 = eve.xi;
                                    int u0 = eve.u0(i3, aveVar);
                                    int i4 = eve.zi;
                                    int u02 = eve.u0(i4, aveVar);
                                    km9 h0 = eve.h0(M, M, M, M, u0, u02, u02);
                                    bwe M2 = fwe.M(i3);
                                    bwe M3 = fwe.M(i4);
                                    acVar.setBackground(h0);
                                    fwe.j(acVar, h0, M2, M3, aveVar);
                                    vjVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new sh(gt7Var, gt7Var2, gt7Var3, calendar, ag7Var, t25Var, (byte) 2));
                                    ((ny0) t25Var.a).Q = vjVar;
                                    return t25Var;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, o11 o11Var, xcd xcdVar, ave aveVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof ku1 ? ((ku1) eVar).E8 : 0L, o11Var, xcdVar, aveVar);
                                }

                                public static void p(e eVar, w8d w8dVar, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || w8dVar == null || hif.z(w8dVar) || yhf.h(eVar.getCurrentAccount()).e() == w8dVar.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = md6.M0(2131742960, null);
                                        a0 = md6.a0("VideoCallAlert", null, 2131742961, hif.r(w8dVar));
                                    } else {
                                        M0 = md6.M0(2131752574, null);
                                        a0 = md6.a0("CallAlert", null, 2131752575, hif.r(w8dVar));
                                    }
                                    ac acVar = new ac(parentActivity, (byte) 3);
                                    jq7.i(acVar);
                                    fwe.X(acVar, eve.d5, null);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((md6.a0 ? 5 : 3) | 48);
                                    acVar.setText(pm.X2(a0));
                                    md0 md0Var = new md0((ave) null);
                                    md0Var.s(pm.M(12.0f));
                                    md0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    md0Var.p(w8dVar);
                                    vf0 vf0Var = new vf0(parentActivity);
                                    vf0Var.setRoundRadius(pm.M(20.0f));
                                    vf0Var.h(w8dVar, md0Var);
                                    frameLayout.addView(vf0Var, f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    vd4.x(textView, eve.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = md6.a0;
                                    frameLayout.addView(textView, f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(acVar, f2i.d(-2, -2.0f, (md6.a0 ? (byte) 5 : (byte) 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(md6.M0(2131752577, null), new mi(eVar, w8dVar, z, b));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, ave aveVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = rd7.w1(i).l3;
                                    if ((i2 & 1) != 0) {
                                        b50.t(null, 2131748292, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        b50.t(null, 2131748294, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        b50.t(null, 2131748290, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(md6.M0(2131748293, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
                                    alertDialog$Builder.a.V = md6.M0(2131748291, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        u39 u39Var = new u39(activity, aveVar);
                                        u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                                        u39Var.setTag(Integer.valueOf(i3));
                                        a(u39Var, eve.a7, eve.y5, null);
                                        u39Var.b((CharSequence) arrayList.get(i3), yda.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = eve.c6;
                                        km9 d0 = eve.d0(eve.v0(null, i4, false), 2, -1);
                                        bwe M = fwe.M(i4);
                                        u39Var.setBackground(d0);
                                        fwe.j(u39Var, d0, null, M, null);
                                        linearLayout.addView(u39Var);
                                        u39Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    }
                                    bf o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x017d, code lost:
                                
                                    if (lc2.p0(r34) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0195, code lost:
                                
                                    r8 = new gg2(1, r37, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(eve.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a5, code lost:
                                
                                    if (r34 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01a7, code lost:
                                
                                    r11[0].e(md6.M0(2131751447, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01da, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e0, code lost:
                                
                                    if (md6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e2, code lost:
                                
                                    r4 = pm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01ed, code lost:
                                
                                    if (md6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01ef, code lost:
                                
                                    r5 = pm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fa, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r14.addView(r11[0], f2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    r11[0].c(false, false);
                                    r11[0].setOnClickListener(new kf(r1, 3));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:64:0x01f5, code lost:
                                
                                    r5 = pm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:65:0x01e7, code lost:
                                
                                    r4 = pm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:66:0x01bc, code lost:
                                
                                    r11[0].e(md6.a0("DeleteMessagesOptionAlso", null, 2131751448, hif.k(r33, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0193, code lost:
                                
                                    if (lc2.p0(r34) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, w8d w8dVar, jlb jlbVar, boolean z, yf7 yf7Var, ave aveVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (w8dVar == null && jlbVar == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, parentActivity);
                                    long e = yhf.h(currentAccount).e();
                                    gg2[] gg2VarArr = new gg2[1];
                                    byte b = 2;
                                    ac acVar = new ac(parentActivity, b);
                                    jq7.i(acVar);
                                    fwe.X(acVar, eve.d5, null);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((md6.a0 ? 5 : 3) | 48);
                                    hj hjVar = new hj(parentActivity, gg2VarArr, b);
                                    alertDialog$Builder.n(hjVar);
                                    TextView textView = new TextView(parentActivity);
                                    vd4.x(textView, eve.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    hjVar.addView(textView, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    hjVar.addView(acVar, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(md6.a0("ClearHistory", null, 2131752012, new Object[0]));
                                        if (w8dVar != null) {
                                            acVar.setText(pm.X2(md6.a0("AreYouSureClearHistoryWithUser", null, 2131754060, hif.r(w8dVar))));
                                        } else if (z) {
                                            if (lc2.V(jlbVar)) {
                                                acVar.setText(pm.X2(md6.a0("AreYouSureClearHistoryWithChannel", null, 2131754063, jlbVar.title)));
                                                z2 = false;
                                            } else {
                                                acVar.setText(pm.X2(md6.a0("AreYouSureClearHistoryWithChat", null, 2131754062, jlbVar.title)));
                                            }
                                        } else if (jlbVar.megagroup) {
                                            acVar.setText(md6.M0(2131754065, null));
                                        } else {
                                            acVar.setText(md6.M0(2131754067, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(md6.G(i, "DeleteDays", new Object[0]));
                                        acVar.setText(md6.M0(2131751458, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (jlbVar != null && z && lc2.t0(jlbVar)) {
                                        zArr[z2 ? 1 : 0] = true;
                                    }
                                    if (w8dVar != null) {
                                        long j = w8dVar.id;
                                        if (j != e) {
                                            if (j != 489000) {
                                            }
                                        }
                                    }
                                    if (jlbVar != null) {
                                        if (z) {
                                            if (!lc2.t0(jlbVar)) {
                                                if (!lc2.V(jlbVar)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = md6.M0(2131751521, null);
                                    if (jlbVar != null && z && lc2.t0(jlbVar) && !lc2.V(jlbVar)) {
                                        M0 = md6.M0(2131752014, null);
                                    }
                                    alertDialog$Builder.j(M0, new n(yf7Var, zArr, (byte) 6));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    bf bfVar = alertDialog$Builder.a;
                                    eVar.showDialog(bfVar);
                                    TextView textView2 = (TextView) bfVar.d(-1);
                                    if (textView2 != null) {
                                        fwe.X(textView2, eve.k7, null);
                                    }
                                }

                                public static void q0(int i, ave aveVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, eVar.getParentActivity());
                                    String M0 = md6.M0(2131743267, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    if (i == 1) {
                                        bfVar.X = md6.M0(2131751010, null);
                                    } else if (i == 2) {
                                        bfVar.X = md6.M0(2131751022, null);
                                    } else if (i == 3) {
                                        bfVar.X = md6.M0(2131751016, null);
                                    } else if (i == 4) {
                                        bfVar.X = md6.M0(2131751009, null);
                                    } else if (i == 5) {
                                        bfVar.X = md6.M0(2131751021, null);
                                    } else if (i == 6) {
                                        bfVar.X = md6.M0(2131751015, null);
                                    } else if (i == 7) {
                                        bfVar.X = md6.M0(2131751013, null);
                                    } else if (i == 8) {
                                        bfVar.X = md6.M0(2131751014, null);
                                    } else if (i == 9) {
                                        bfVar.X = md6.M0(2131751005, null);
                                    } else if (i == 10) {
                                        bfVar.X = md6.M0(2131751017, null);
                                    } else if (i == 11) {
                                        bfVar.X = md6.M0(2131751006, null);
                                    } else if (i == 12) {
                                        bfVar.X = md6.M0(2131751018, null);
                                    } else if (i == 13) {
                                        bfVar.X = md6.M0(2131751003, null);
                                    } else if (i == 14) {
                                        bfVar.X = md6.M0(2131751004, null);
                                    } else if (i == 15) {
                                        bfVar.X = md6.M0(2131751011, null);
                                    } else if (i == 16) {
                                        bfVar.X = md6.M0(2131751012, null);
                                    } else if (i == 17) {
                                        bfVar.X = md6.M0(2131751023, null);
                                    } else if (i == 18) {
                                        bfVar.X = md6.M0(2131751024, null);
                                    } else if (i == 19) {
                                        bfVar.X = md6.M0(2131751019, null);
                                    } else if (i == 20) {
                                        bfVar.X = md6.M0(2131751020, null);
                                    } else if (i == 21) {
                                        bfVar.X = md6.M0(2131751007, null);
                                    } else if (i == 22) {
                                        bfVar.X = md6.M0(2131751008, null);
                                    }
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    eVar.showDialog(bfVar, true, null);
                                }

                                public static void r(e eVar, boolean z, jlb jlbVar, w8d w8dVar, boolean z2, boolean z3, boolean z4, boolean z5, yf7 yf7Var) {
                                    s(eVar, z, false, jlbVar, w8dVar, z2, z3, z4, z5, yf7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static bf r0(e eVar, String str, String str2, ave aveVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    bf bfVar = L(eVar.getParentActivity(), str, str2, null, null, aveVar).a;
                                    eVar.showDialog(bfVar);
                                    return bfVar;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:101:0x069e  */
                                /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:104:0x0609  */
                                /* JADX WARN: Removed duplicated region for block: B:133:0x0486  */
                                /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
                                /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
                                /* JADX WARN: Removed duplicated region for block: B:213:0x038f  */
                                /* JADX WARN: Removed duplicated region for block: B:216:0x03a0  */
                                /* JADX WARN: Removed duplicated region for block: B:220:0x03e2  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
                                /* JADX WARN: Removed duplicated region for block: B:223:0x0394  */
                                /* JADX WARN: Removed duplicated region for block: B:225:0x0345  */
                                /* JADX WARN: Removed duplicated region for block: B:236:0x03ef  */
                                /* JADX WARN: Removed duplicated region for block: B:90:0x03f4  */
                                /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
                                /* JADX WARN: Removed duplicated region for block: B:98:0x0601  */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void s(final e eVar, final boolean z, final boolean z2, final jlb jlbVar, final w8d w8dVar, final boolean z3, final boolean z4, boolean z5, final boolean z6, final yf7 yf7Var, final ave aveVar) {
                                    long j;
                                    boolean z7;
                                    md0 md0Var;
                                    jlb jlbVar2;
                                    gg2[] gg2VarArr;
                                    ac acVar;
                                    ArrayList arrayList;
                                    bf bfVar;
                                    md0 md0Var2;
                                    float f;
                                    float f2;
                                    boolean z8;
                                    md0 md0Var3;
                                    boolean z9;
                                    boolean z10;
                                    String str;
                                    CharSequence M0;
                                    TextView textView;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (jlbVar == null && w8dVar == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    final Activity parentActivity = eVar.getParentActivity();
                                    byte b = 0;
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, parentActivity);
                                    long e = yhf.h(currentAccount).e();
                                    gg2[] gg2VarArr2 = new gg2[1];
                                    ac acVar2 = new ac(parentActivity, (byte) 1);
                                    jq7.i(acVar2);
                                    fwe.X(acVar2, eve.d5, null);
                                    acVar2.setTextSize(1, 16.0f);
                                    acVar2.setGravity((md6.a0 ? 5 : 3) | 48);
                                    if (!z6 && lc2.T(jlbVar) && lc2.t0(jlbVar)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    hj hjVar = new hj(parentActivity, gg2VarArr2, b);
                                    bf bfVar2 = alertDialog$Builder.a;
                                    bfVar2.K = (byte) 6;
                                    alertDialog$Builder.n(hjVar);
                                    md0 md0Var4 = new md0((ave) null);
                                    md0Var4.s(pm.M(18.0f));
                                    vf0 vf0Var = new vf0(parentActivity);
                                    vf0Var.setRoundRadius(pm.M(15.0f));
                                    hjVar.addView(vf0Var, f2i.d(30, 30.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    xo xoVar = new xo(parentActivity, false, false, false);
                                    fwe.U(xoVar, eve.y8, null);
                                    xoVar.setTextSize(pm.M(20.0f));
                                    xoVar.setTypeface(pm.o());
                                    xoVar.setGravity((md6.a0 ? 5 : 3) | 16);
                                    xoVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            xoVar.setText(md6.M0(2131752011, null));
                                        } else {
                                            xoVar.setText(md6.M0(2131752012, null));
                                        }
                                    } else if (jlbVar == null) {
                                        xoVar.setText(md6.M0(2131751476, null));
                                    } else if (lc2.Y(jlbVar)) {
                                        xoVar.setText(md6.M0(2131751857, null));
                                    } else if (!lc2.T(jlbVar)) {
                                        xoVar.setText(md6.M0(2131748627, null));
                                    } else if (jlbVar.monoforum) {
                                        xoVar.setText(md6.M0(2131748631, null));
                                    } else if (jlbVar.megagroup) {
                                        xoVar.setText(md6.M0(2131748627, null));
                                    } else {
                                        xoVar.setText(md6.M0(2131748640, null));
                                    }
                                    boolean z12 = md6.a0;
                                    hjVar.addView(xoVar, f2i.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    hjVar.addView(acVar2, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (lc2.p0(jlbVar)) {
                                        md0Var = md0Var4;
                                        jlbVar2 = eVar.getMessagesController().y1(jlbVar.id);
                                    } else {
                                        md0Var = md0Var4;
                                        jlbVar2 = null;
                                    }
                                    boolean z13 = !z3 && w8dVar != null && (w8dVar != null && !w8dVar.bot && (w8dVar.id > j ? 1 : (w8dVar.id == j ? 0 : -1)) != 0 && rd7.w1(currentAccount).a3) && (w8dVar != null ? rd7.w1(currentAccount).Z2 : rd7.w1(currentAccount).Y2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (w8dVar != null) {
                                        gg2VarArr = gg2VarArr2;
                                        acVar = acVar2;
                                        arrayList = (ArrayList) rd7.w1(currentAccount).X.f(w8dVar.id);
                                    } else {
                                        gg2VarArr = gg2VarArr2;
                                        acVar = acVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((n57) arrayList.get(0)).k == null || (!(((n57) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((n57) arrayList.get(0)).k.action instanceof cac))) ? false : true;
                                    if (w8dVar != null) {
                                        f = 10.0f;
                                        if (w8dVar.bot) {
                                            md0Var2 = md0Var;
                                            f2 = 8.0f;
                                            if (w8dVar.id != 489000) {
                                                gg2 gg2Var = new gg2(1, aveVar, parentActivity);
                                                gg2VarArr[0] = gg2Var;
                                                gg2Var.setBackground(eve.L0(false));
                                                gg2VarArr[0].e(md6.M0(2131753648, null), "", false, false, false);
                                                bfVar = bfVar2;
                                                gg2VarArr[0].setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), pm.M(10.0f), md6.a0 ? pm.M(8.0f) : pm.M(16.0f), pm.M(10.0f));
                                                gg2 gg2Var2 = gg2VarArr[0];
                                                zArr[0] = true;
                                                gg2Var2.c(true, false);
                                                gg2VarArr[0].setMultiline(true);
                                                hjVar.addView(gg2VarArr[0], f2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                gg2VarArr[0].setOnClickListener(new kf(zArr, (byte) 2));
                                                md0Var3 = md0Var2;
                                                z9 = false;
                                                if (w8dVar == null) {
                                                    md0 md0Var5 = md0Var3;
                                                    if (hif.B(w8dVar)) {
                                                        md0Var5.p = 0.6f;
                                                        md0Var5.f(12);
                                                        vf0Var.m(null, null, md0Var5, w8dVar);
                                                    } else if (w8dVar.id == j) {
                                                        md0Var5.p = 0.6f;
                                                        md0Var5.f(1);
                                                        vf0Var.m(null, null, md0Var5, w8dVar);
                                                    } else {
                                                        md0Var5.p = 1.0f;
                                                        eVar.getCurrentAccount();
                                                        md0Var5.p(w8dVar);
                                                        vf0Var.h(w8dVar, md0Var5);
                                                    }
                                                } else {
                                                    md0 md0Var6 = md0Var3;
                                                    eVar.getCurrentAccount();
                                                    md0Var6.o(jlbVar2 != null ? jlbVar2 : jlbVar);
                                                    vf0Var.h(jlbVar2 != null ? jlbVar2 : jlbVar, md0Var6);
                                                }
                                                if (z2) {
                                                    ac acVar3 = acVar;
                                                    if (!z) {
                                                        str = null;
                                                        if (w8dVar != null) {
                                                            if (z3) {
                                                                acVar3.setText(pm.X2(md6.a0(null, null, 2131754040, hif.r(w8dVar))));
                                                            } else if (w8dVar.id == j) {
                                                                acVar3.setText(pm.X2(md6.M0(2131754043, null)));
                                                                str = null;
                                                            } else if (!w8dVar.bot || w8dVar.support) {
                                                                str = null;
                                                                acVar3.setText(pm.X2(md6.a0(null, null, 2131754039, hif.r(w8dVar))));
                                                            } else {
                                                                str = null;
                                                                acVar3.setText(pm.X2(md6.a0(null, null, 2131754041, hif.r(w8dVar))));
                                                            }
                                                        } else if (lc2.T(jlbVar)) {
                                                            String a0 = jlbVar2 != null ? md6.a0(null, null, 2131747947, jlbVar2.title) : jlbVar.title;
                                                            if (jlbVar.megagroup) {
                                                                acVar3.setText(pm.X2(md6.a0(null, null, 2131748249, a0)));
                                                            } else {
                                                                acVar3.setText(pm.X2(md6.a0(null, null, 2131752320, a0)));
                                                            }
                                                        } else {
                                                            acVar3.setText(pm.X2(md6.a0(null, null, 2131754057, jlbVar.title)));
                                                        }
                                                    } else if (w8dVar == null) {
                                                        String a02 = jlbVar2 != null ? md6.a0(null, null, 2131747947, jlbVar2.title) : jlbVar.title;
                                                        if (!lc2.T(jlbVar) || (jlbVar.megagroup && !lc2.t0(jlbVar))) {
                                                            str = null;
                                                            acVar3.setText(pm.X2(md6.a0(null, null, 2131754062, a02)));
                                                        } else if (jlbVar.megagroup) {
                                                            str = null;
                                                            acVar3.setText(md6.M0(2131754065, null));
                                                        } else {
                                                            str = null;
                                                            acVar3.setText(md6.M0(2131754067, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        acVar3.setText(pm.X2(md6.a0(null, null, 2131754061, hif.r(w8dVar))));
                                                    } else {
                                                        str = null;
                                                        if (w8dVar.id == j) {
                                                            acVar3.setText(pm.X2(md6.M0(2131754064, null)));
                                                        } else {
                                                            acVar3.setText(pm.X2(md6.a0(null, null, 2131754060, hif.r(w8dVar))));
                                                        }
                                                    }
                                                } else if (hif.D(w8dVar)) {
                                                    str = null;
                                                    acVar.setText(pm.X2(md6.M0(2131751504, null)));
                                                } else {
                                                    ac acVar4 = acVar;
                                                    str = null;
                                                    if (jlbVar == null || !lc2.V(jlbVar)) {
                                                        acVar4.setText(pm.X2(md6.M0(2131751508, null)));
                                                        str = null;
                                                    } else {
                                                        acVar4.setText(pm.X2(md6.M0(2131751507, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = md6.M0(2131751513, str);
                                                } else if (z) {
                                                    M0 = z11 ? md6.M0(2131752011, str) : md6.M0(2131752013, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = md6.M0(lc2.V(jlbVar) ? 2131752355 : 2131751453, str);
                                                } else {
                                                    M0 = lc2.T(jlbVar) ? jlbVar.monoforum ? md6.M0(2131748631, str) : jlbVar.megagroup ? md6.M0(2131748626, str) : md6.M0(2131748638, str) : md6.M0(2131751476, str);
                                                }
                                                bf bfVar3 = bfVar;
                                                alertDialog$Builder.j(M0, new te() { // from class: ii
                                                    @Override // te
                                                    public final void r(bf bfVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final yf7 yf7Var2 = yf7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final w8d w8dVar2 = w8dVar;
                                                            boolean D = hif.D(w8dVar2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final jlb jlbVar3 = jlbVar;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final ave aveVar2 = aveVar;
                                                            if (D) {
                                                                sk.s(eVar2, z18, true, jlbVar3, w8dVar2, false, z19, zArr2[0], z20, yf7Var2, aveVar2);
                                                                return;
                                                            }
                                                            if (w8dVar2 != null && zArr2[0]) {
                                                                hg7 c0 = hg7.c0(eVar2.getCurrentAccount());
                                                                c0.a.b(new if7(c0, w8dVar2.id, new ag7() { // from class: ej
                                                                    @Override // ag7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        yf7 yf7Var3 = yf7Var2;
                                                                        if (i2 < 50) {
                                                                            yf7Var3.o(zArr3[0]);
                                                                        } else {
                                                                            sk.s(e.this, z18, true, jlbVar3, w8dVar2, false, z19, zArr3[0], z20, yf7Var3, aveVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (lc2.T(jlbVar3) && jlbVar3.creator && !zArr2[0]) {
                                                                o11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                vae vaeVar = new vae();
                                                                vaeVar.peer = rd7.o1(jlbVar3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(vaeVar, new mc((byte) 0), new fj(h, yf7Var2, z16, zArr2, eVar2, jlbVar3, parentActivity, i2, aveVar2));
                                                                return;
                                                            }
                                                            yf7Var2 = yf7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        yf7Var2.o(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                                eVar.showDialog(bfVar3);
                                                textView = (TextView) bfVar3.d(-1);
                                                if (textView == null) {
                                                    fwe.X(textView, eve.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            bfVar = bfVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || hif.z(w8dVar) || z14)) {
                                                z8 = (z4 || z || jlbVar == null || !jlbVar.creator) ? false : true;
                                                if (!z8) {
                                                    md0Var3 = md0Var2;
                                                    z9 = z8;
                                                    if (w8dVar == null) {
                                                    }
                                                    if (z2) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    bf bfVar32 = bfVar;
                                                    alertDialog$Builder.j(M0, new te() { // from class: ii
                                                        @Override // te
                                                        public final void r(bf bfVar4, int i) {
                                                            boolean z15 = z11;
                                                            boolean z16 = z2;
                                                            final boolean[] zArr2 = zArr;
                                                            final yf7 yf7Var2 = yf7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final w8d w8dVar2 = w8dVar;
                                                                boolean D = hif.D(w8dVar2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final jlb jlbVar3 = jlbVar;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final ave aveVar2 = aveVar;
                                                                if (D) {
                                                                    sk.s(eVar2, z18, true, jlbVar3, w8dVar2, false, z19, zArr2[0], z20, yf7Var2, aveVar2);
                                                                    return;
                                                                }
                                                                if (w8dVar2 != null && zArr2[0]) {
                                                                    hg7 c0 = hg7.c0(eVar2.getCurrentAccount());
                                                                    c0.a.b(new if7(c0, w8dVar2.id, new ag7() { // from class: ej
                                                                        @Override // ag7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            yf7 yf7Var3 = yf7Var2;
                                                                            if (i2 < 50) {
                                                                                yf7Var3.o(zArr3[0]);
                                                                            } else {
                                                                                sk.s(e.this, z18, true, jlbVar3, w8dVar2, false, z19, zArr3[0], z20, yf7Var3, aveVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (lc2.T(jlbVar3) && jlbVar3.creator && !zArr2[0]) {
                                                                    o11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    vae vaeVar = new vae();
                                                                    vaeVar.peer = rd7.o1(jlbVar3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(vaeVar, new mc((byte) 0), new fj(h, yf7Var2, z16, zArr2, eVar2, jlbVar3, parentActivity, i2, aveVar2));
                                                                    return;
                                                                }
                                                                yf7Var2 = yf7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            yf7Var2.o(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                                    eVar.showDialog(bfVar32);
                                                    textView = (TextView) bfVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            gg2 gg2Var3 = new gg2(1, aveVar, parentActivity);
                                            gg2VarArr[0] = gg2Var3;
                                            gg2Var3.setBackground(eve.L0(false));
                                            if (!z8) {
                                                if (!lc2.T(jlbVar) || jlbVar.megagroup) {
                                                    gg2VarArr[0].e(md6.M0(2131751459, null), "", false, false, false);
                                                } else {
                                                    gg2VarArr[0].e(md6.M0(2131751480, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                gg2VarArr[0].e(md6.a0(null, null, 2131752003, hif.k(w8dVar, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                gg2VarArr[0].e(md6.a0(null, null, 2131751448, hif.k(w8dVar, true)), "", false, false, false);
                                            }
                                            gg2VarArr[0].setMultiline(z10);
                                            md0Var3 = md0Var2;
                                            gg2VarArr[0].setPadding(!md6.a0 ? pm.M(16.0f) : pm.M(f2), pm.M(f), !md6.a0 ? pm.M(f2) : pm.M(16.0f), pm.M(f));
                                            hjVar.addView(gg2VarArr[0], f2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            hi hiVar = new hi(z8, jlbVar, alertDialog$Builder, zArr);
                                            gg2VarArr[0].setOnClickListener(new s(zArr, hiVar, (byte) 15));
                                            if (z5) {
                                                gg2 gg2Var4 = gg2VarArr[0];
                                                zArr[0] = true;
                                                gg2Var4.c(true, false);
                                                hiVar.run();
                                            }
                                            z9 = z8;
                                            if (w8dVar == null) {
                                            }
                                            if (z2) {
                                            }
                                            if (!z2) {
                                            }
                                            bf bfVar322 = bfVar;
                                            alertDialog$Builder.j(M0, new te() { // from class: ii
                                                @Override // te
                                                public final void r(bf bfVar4, int i) {
                                                    boolean z15 = z11;
                                                    boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final yf7 yf7Var2 = yf7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final w8d w8dVar2 = w8dVar;
                                                        boolean D = hif.D(w8dVar2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final jlb jlbVar3 = jlbVar;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final ave aveVar2 = aveVar;
                                                        if (D) {
                                                            sk.s(eVar2, z18, true, jlbVar3, w8dVar2, false, z19, zArr2[0], z20, yf7Var2, aveVar2);
                                                            return;
                                                        }
                                                        if (w8dVar2 != null && zArr2[0]) {
                                                            hg7 c0 = hg7.c0(eVar2.getCurrentAccount());
                                                            c0.a.b(new if7(c0, w8dVar2.id, new ag7() { // from class: ej
                                                                @Override // ag7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    yf7 yf7Var3 = yf7Var2;
                                                                    if (i2 < 50) {
                                                                        yf7Var3.o(zArr3[0]);
                                                                    } else {
                                                                        sk.s(e.this, z18, true, jlbVar3, w8dVar2, false, z19, zArr3[0], z20, yf7Var3, aveVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (lc2.T(jlbVar3) && jlbVar3.creator && !zArr2[0]) {
                                                            o11 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            vae vaeVar = new vae();
                                                            vaeVar.peer = rd7.o1(jlbVar3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(vaeVar, new mc((byte) 0), new fj(h, yf7Var2, z16, zArr2, eVar2, jlbVar3, parentActivity, i2, aveVar2));
                                                            return;
                                                        }
                                                        yf7Var2 = yf7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    yf7Var2.o(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                            eVar.showDialog(bfVar322);
                                            textView = (TextView) bfVar322.d(-1);
                                            if (textView == null) {
                                            }
                                        } else {
                                            bfVar = bfVar2;
                                            md0Var2 = md0Var;
                                        }
                                    } else {
                                        bfVar = bfVar2;
                                        md0Var2 = md0Var;
                                        f = 10.0f;
                                    }
                                    f2 = 8.0f;
                                    if (z2) {
                                    }
                                    if (z4) {
                                    }
                                    if (!z8) {
                                    }
                                    gg2 gg2Var32 = new gg2(1, aveVar, parentActivity);
                                    gg2VarArr[0] = gg2Var32;
                                    gg2Var32.setBackground(eve.L0(false));
                                    if (!z8) {
                                    }
                                    gg2VarArr[0].setMultiline(z10);
                                    md0Var3 = md0Var2;
                                    gg2VarArr[0].setPadding(!md6.a0 ? pm.M(16.0f) : pm.M(f2), pm.M(f), !md6.a0 ? pm.M(f2) : pm.M(16.0f), pm.M(f));
                                    hjVar.addView(gg2VarArr[0], f2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    hi hiVar2 = new hi(z8, jlbVar, alertDialog$Builder, zArr);
                                    gg2VarArr[0].setOnClickListener(new s(zArr, hiVar2, (byte) 15));
                                    if (z5) {
                                    }
                                    z9 = z8;
                                    if (w8dVar == null) {
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    bf bfVar3222 = bfVar;
                                    alertDialog$Builder.j(M0, new te() { // from class: ii
                                        @Override // te
                                        public final void r(bf bfVar4, int i) {
                                            boolean z15 = z11;
                                            boolean z16 = z2;
                                            final boolean[] zArr2 = zArr;
                                            final yf7 yf7Var2 = yf7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final w8d w8dVar2 = w8dVar;
                                                boolean D = hif.D(w8dVar2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final jlb jlbVar3 = jlbVar;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final ave aveVar2 = aveVar;
                                                if (D) {
                                                    sk.s(eVar2, z18, true, jlbVar3, w8dVar2, false, z19, zArr2[0], z20, yf7Var2, aveVar2);
                                                    return;
                                                }
                                                if (w8dVar2 != null && zArr2[0]) {
                                                    hg7 c0 = hg7.c0(eVar2.getCurrentAccount());
                                                    c0.a.b(new if7(c0, w8dVar2.id, new ag7() { // from class: ej
                                                        @Override // ag7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            yf7 yf7Var3 = yf7Var2;
                                                            if (i2 < 50) {
                                                                yf7Var3.o(zArr3[0]);
                                                            } else {
                                                                sk.s(e.this, z18, true, jlbVar3, w8dVar2, false, z19, zArr3[0], z20, yf7Var3, aveVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (lc2.T(jlbVar3) && jlbVar3.creator && !zArr2[0]) {
                                                    o11 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    vae vaeVar = new vae();
                                                    vaeVar.peer = rd7.o1(jlbVar3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(vaeVar, new mc((byte) 0), new fj(h, yf7Var2, z16, zArr2, eVar2, jlbVar3, parentActivity, i2, aveVar2));
                                                    return;
                                                }
                                                yf7Var2 = yf7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            yf7Var2.o(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    eVar.showDialog(bfVar3222);
                                    textView = (TextView) bfVar3222.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static bf s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                    TextView textView;
                                    bf M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                    eVar.showDialog(M);
                                    if (z && (textView = (TextView) M.d(-1)) != null) {
                                        fwe.X(textView, eve.k7, null);
                                    }
                                    return M;
                                }

                                public static bf t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, ave aveVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = rd7.w1(yhf.w0).c4;
                                    final String r = is7.r(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(r);
                                        i2 = sharedPreferences.contains(sb.toString()) ? tm6.j("color_", r, sharedPreferences, -16776961) : pth.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout n = vd4.n(activity, 1);
                                    String[] strArr = {md6.M0(2131751935, null), md6.M0(2131751940, null), md6.M0(2131751929, null), md6.M0(2131751941, null), md6.M0(2131751942, null), md6.M0(2131751943, null), md6.M0(2131751931, null), md6.M0(2131751936, null), md6.M0(2131751930, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        u39 u39Var = new u39(activity, aveVar);
                                        u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                                        u39Var.setTag(Integer.valueOf(i3));
                                        int i4 = cse.e[i3];
                                        u39Var.a(i4, i4);
                                        u39Var.b(strArr[i3], i2 == cse.f[i3]);
                                        n.addView(u39Var);
                                        u39Var.setOnClickListener(new ih(n, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
                                    String M0 = md6.M0(2131748625, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    alertDialog$Builder.n(n);
                                    alertDialog$Builder.j(md6.M0(2131745073, null), new te() { // from class: jh
                                        @Override // te
                                        public final void r(bf bfVar2, int i5) {
                                            SharedPreferences.Editor edit = rd7.w1(yhf.w0).c4.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(b50.i("color_", r), iArr2[0]);
                                                is7.o(yhf.w0).f(j3, j2);
                                            } else {
                                                int i6 = i;
                                                if (i6 == 1) {
                                                    edit.putInt("MessagesLed", iArr2[0]);
                                                } else if (i6 == 0) {
                                                    edit.putInt("GroupLed", iArr2[0]);
                                                } else if (i6 == 3) {
                                                    edit.putInt("StoriesLed", iArr2[0]);
                                                } else if (i6 == 5 || i6 == 4) {
                                                    edit.putInt("ReactionLed", iArr2[0]);
                                                } else {
                                                    edit.putInt("ChannelLed", iArr2[0]);
                                                }
                                                is7.o(yhf.w0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(md6.M0(2131748624, null), new gh(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(md6.M0(2131751523, null), new n(r, runnable, (byte) 2));
                                    }
                                    return bfVar;
                                }

                                public static void t0(String str, e eVar) {
                                    if (str == null) {
                                        return;
                                    }
                                    Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                                }

                                public static void u(e eVar, String str, String str2, String str3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = md6.M0(2131751711, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = md6.a0("ContactNotRegistered", null, 2131751712, wu2.m(0, str, str2));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(md6.M0(2131748816, null), new sg((byte) 0, str3, eVar));
                                    eVar.showDialog(bfVar);
                                }

                                public static bf u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = md6.M0(R.string.AppName, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = str;
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(md6.M0(2131743172, null), new pi(context, (byte) 0));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final ag7 ag7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = eve.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, eve.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.X = pm.X2(md6.M0(2131751697, null));
                                    alertDialog$Builder.j(md6.M0(2131751696, null), new te() { // from class: si
                                        @Override // te
                                        public final void r(bf bfVar, int i2) {
                                            byte b2 = b;
                                            ag7 ag7Var2 = ag7Var;
                                            switch (b2) {
                                                case 0:
                                                    ag7Var2.a(1);
                                                    break;
                                                default:
                                                    ag7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(md6.M0(2131751695, null), new te() { // from class: si
                                        @Override // te
                                        public final void r(bf bfVar, int i2) {
                                            byte b22 = b2;
                                            ag7 ag7Var2 = ag7Var;
                                            switch (b22) {
                                                case 0:
                                                    ag7Var2.a(1);
                                                    break;
                                                default:
                                                    ag7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, gt7Var2.getValue());
                                    calendar.set(1, gt7Var3.getValue());
                                    gt7Var.setMinValue(1);
                                    gt7Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, xg xgVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final gt7 gt7Var = new gt7(context, null);
                                    final gt7 gt7Var2 = new gt7(context, null);
                                    final gt7 gt7Var3 = new gt7(context, null);
                                    linearLayout.addView(gt7Var2, f2i.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    gt7Var2.setOnScrollListener(new dt7() { // from class: lh
                                        @Override // dt7
                                        public final void b(int i7) {
                                            byte b2 = b;
                                            gt7 gt7Var4 = gt7Var3;
                                            gt7 gt7Var5 = gt7Var;
                                            gt7 gt7Var6 = gt7Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    gt7Var.setMinValue(0);
                                    gt7Var.setMaxValue(11);
                                    linearLayout.addView(gt7Var, f2i.l(0.3f, 0, -2));
                                    gt7Var.setFormatter(new v83((byte) 23));
                                    gt7Var.setOnValueChangedListener(new mh(gt7Var2, gt7Var, gt7Var3, (byte) 0));
                                    final byte b2 = 1;
                                    gt7Var.setOnScrollListener(new dt7() { // from class: lh
                                        @Override // dt7
                                        public final void b(int i7) {
                                            byte b22 = b2;
                                            gt7 gt7Var4 = gt7Var3;
                                            gt7 gt7Var5 = gt7Var;
                                            gt7 gt7Var6 = gt7Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    gt7Var3.setMinValue(i + i7);
                                    gt7Var3.setMaxValue(i2 + i7);
                                    gt7Var3.setValue(i7 + i3);
                                    linearLayout.addView(gt7Var3, f2i.l(0.4f, 0, -2));
                                    gt7Var3.setOnValueChangedListener(new mh(gt7Var2, gt7Var, gt7Var3, (byte) 1));
                                    final byte b3 = 2;
                                    gt7Var3.setOnScrollListener(new dt7() { // from class: lh
                                        @Override // dt7
                                        public final void b(int i72) {
                                            byte b22 = b3;
                                            gt7 gt7Var4 = gt7Var3;
                                            gt7 gt7Var5 = gt7Var;
                                            gt7 gt7Var6 = gt7Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        sk.d(gt7Var6, gt7Var5, gt7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(gt7Var2, gt7Var, gt7Var3);
                                    if (z) {
                                        d(gt7Var2, gt7Var, gt7Var3);
                                    }
                                    if (i4 != -1) {
                                        gt7Var2.setValue(i4);
                                        gt7Var.setValue(i5);
                                        gt7Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.V = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(md6.M0(2131745073, null), new nh(z, gt7Var2, gt7Var, gt7Var3, xgVar));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, qk qkVar) {
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = eve.v0(null, eve.d5, false);
                                    int v02 = eve.v0(null, eve.b5, false);
                                    eve.v0(null, eve.sj, false);
                                    eve.v0(null, eve.wj, false);
                                    eve.v0(null, eve.y8, false);
                                    eve.v0(null, eve.A8, false);
                                    eve.v0(null, eve.c6, false);
                                    int v03 = eve.v0(null, eve.Bi, false);
                                    int v04 = eve.v0(null, eve.xi, false);
                                    int v05 = eve.v0(null, eve.zi, false);
                                    t25 t25Var = new t25(context, null);
                                    ((ny0) t25Var.a).x0 = false;
                                    gt7 gt7Var = new gt7(context, null);
                                    gt7Var.setTextColor(v0);
                                    gt7Var.setTextOffset(pm.M(10.0f));
                                    gt7Var.setItemCount(5);
                                    sj sjVar = new sj(context, null);
                                    sjVar.setItemCount(5);
                                    sjVar.setTextColor(v0);
                                    sjVar.setTextOffset(-pm.M(10.0f));
                                    uj ujVar = new uj(context, null);
                                    ujVar.setItemCount(5);
                                    ujVar.setTextColor(v0);
                                    ujVar.setTextOffset(-pm.M(34.0f));
                                    gt7 gt7Var2 = gt7Var;
                                    nj njVar = new nj(context, gt7Var2, sjVar, ujVar, (byte) 2);
                                    njVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    njVar.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(pm.o());
                                    frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    njVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    ac acVar = new ac(context, (byte) 5);
                                    linearLayout.addView(gt7Var2, f2i.l(0.5f, 0, jq7.s4));
                                    gt7Var2.setMinValue(0);
                                    gt7Var2.setMaxValue(365);
                                    gt7Var2.setWrapSelectorWheel(false);
                                    gt7Var2.setFormatter(new v83((byte) 26));
                                    eg egVar = new eg((Object) gt7Var2, (Object) sjVar, (Object) ujVar, (byte) 1);
                                    gt7Var2.setOnValueChangedListener(egVar);
                                    sjVar.setMinValue(0);
                                    sjVar.setMaxValue(23);
                                    linearLayout.addView(sjVar, f2i.l(0.2f, 0, jq7.s4));
                                    sjVar.setFormatter(new v83((byte) 27));
                                    sjVar.setOnValueChangedListener(egVar);
                                    ujVar.setMinValue(0);
                                    ujVar.setMaxValue(59);
                                    ujVar.setValue(0);
                                    ujVar.setFormatter(new v83((byte) 28));
                                    linearLayout.addView(ujVar, f2i.l(0.3f, 0, jq7.s4));
                                    ujVar.setOnValueChangedListener(egVar);
                                    if (j > 0 && j != 2147483646) {
                                        long j2 = j * 1000;
                                        calendar.setTimeInMillis(System.currentTimeMillis());
                                        calendar.set(12, 0);
                                        calendar.set(13, 0);
                                        calendar.set(14, 0);
                                        calendar.set(11, 0);
                                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                        calendar.setTimeInMillis(j2);
                                        if (timeInMillis >= 0) {
                                            ujVar.setValue(calendar.get(12));
                                            sjVar.setValue(calendar.get(11));
                                            gt7Var2 = gt7Var2;
                                            gt7Var2.setValue(timeInMillis);
                                        } else {
                                            gt7Var2 = gt7Var2;
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, gt7Var2, sjVar, ujVar);
                                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    acVar.setTextColor(v03);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(pm.o());
                                    int M = pm.M(8.0f);
                                    acVar.setBackgroundDrawable(eve.h0(M, M, M, M, v04, v05, v05));
                                    acVar.setText(str2);
                                    njVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new sh(gt7Var2, sjVar, ujVar, calendar, qkVar, t25Var, (byte) 0));
                                    ny0 ny0Var = (ny0) t25Var.a;
                                    ny0Var.Q = njVar;
                                    ny0Var.show();
                                    ny0Var.p0(v02);
                                    ny0Var.E(v02);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:412:0x0210, code lost:
                                
                                    if (java.lang.Math.abs(r9 - r4.k.date) > 86400) goto L95;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:32:0x00cb A[ADDED_TO_REGION] */
                                /* JADX WARN: Type inference failed for: r12v11 */
                                /* JADX WARN: Type inference failed for: r12v12, types: [ave, java.lang.String, te] */
                                /* JADX WARN: Type inference failed for: r12v14 */
                                /* JADX WARN: Type inference failed for: r12v24 */
                                /* JADX WARN: Type inference failed for: r12v25 */
                                /* JADX WARN: Type inference failed for: r9v28 */
                                /* JADX WARN: Type inference failed for: r9v31 */
                                /* JADX WARN: Type inference failed for: r9v44 */
                                /* JADX WARN: Type inference failed for: r9v45 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final w8d w8dVar, final jlb jlbVar, final eub eubVar, final nlb nlbVar, final long j, final n57 n57Var, final SparseArray[] sparseArrayArr, final i57 i57Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final hm1 hm1Var, final ave aveVar) {
                                    Activity parentActivity;
                                    final hm1 hm1Var2;
                                    final int i3;
                                    boolean z;
                                    boolean z2;
                                    boolean z3;
                                    int i4;
                                    int i5;
                                    boolean z4;
                                    int i6;
                                    bf bfVar;
                                    boolean z5;
                                    int i7;
                                    boolean z6;
                                    boolean z7;
                                    boolean z8;
                                    gg2 gg2Var;
                                    String str;
                                    int i8;
                                    b9c b9cVar;
                                    bf bfVar2;
                                    int i9;
                                    String str2;
                                    String str3;
                                    boolean z9;
                                    ?? r12;
                                    AlertDialog$Builder alertDialog$Builder;
                                    int i10;
                                    int i11;
                                    boolean z10;
                                    b9c b9cVar2;
                                    ArrayList arrayList;
                                    int i12;
                                    final int i13;
                                    final int i14;
                                    int i15;
                                    int i16;
                                    a9c a9cVar;
                                    n57 n57Var2 = n57Var;
                                    boolean z11 = i2 == 1;
                                    boolean z12 = i2 == 3;
                                    if (eVar != null) {
                                        if ((w8dVar == null && jlbVar == null && eubVar == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                            return;
                                        }
                                        int currentAccount = eVar.getCurrentAccount();
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aveVar, parentActivity);
                                        float f = hm1Var != null ? 0.5f : 0.6f;
                                        bf bfVar3 = alertDialog$Builder2.a;
                                        bfVar3.R0 = f;
                                        int size = i57Var != null ? i57Var.d.size() : n57Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                        long E = eubVar != null ? pth.E(eubVar.id) : w8dVar != null ? w8dVar.id : -jlbVar.id;
                                        if (z11) {
                                            if (n57Var2 == null || (a9cVar = n57Var2.k) == null) {
                                                i12 = currentAccount;
                                            } else {
                                                i12 = currentAccount;
                                                i16 = a9cVar.schedule_repeat_period;
                                                if (i16 > 0) {
                                                    i15 = a9cVar.date;
                                                    i14 = i16;
                                                    i13 = i15;
                                                    if (i13 <= 0 && i14 > 0) {
                                                        String a0 = md6.a0(null, null, 2131748123, Integer.valueOf(i14));
                                                        if (i14 == 31536000) {
                                                            a0 = md6.M0(2131748119, null);
                                                        } else if (i14 >= 2592000) {
                                                            a0 = md6.G(i14 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                                        } else if (i14 >= 604800) {
                                                            a0 = md6.G(i14 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                                        } else if (i14 >= 86400) {
                                                            a0 = md6.G(i14 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                                        }
                                                        String str4 = a0;
                                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, aveVar, parentActivity);
                                                        String M0 = md6.M0(2131748117, null);
                                                        bf bfVar4 = alertDialog$Builder3.a;
                                                        bfVar4.V = M0;
                                                        bfVar4.X = md6.M0(2131748118, null);
                                                        final int i17 = i12;
                                                        alertDialog$Builder3.g(str4, new te() { // from class: gj
                                                            @Override // te
                                                            public final void r(bf bfVar5, int i18) {
                                                                i57 i57Var2 = i57.this;
                                                                int i19 = i17;
                                                                e eVar2 = eVar;
                                                                int i20 = i13;
                                                                int i21 = i14;
                                                                if (i57Var2 != null) {
                                                                    ArrayList arrayList2 = i57Var2.d;
                                                                    if (!arrayList2.isEmpty()) {
                                                                        u6a.B(i19).t((n57) arrayList2.get(0), eVar2, i20 + i21, i21);
                                                                        return;
                                                                    }
                                                                }
                                                                u6a.B(i19).t(n57Var, eVar2, i20 + i21, i21);
                                                            }
                                                        });
                                                        final long j2 = E;
                                                        final boolean z13 = z12;
                                                        alertDialog$Builder3.h(md6.M0(2131748130, null), new te() { // from class: nf
                                                            @Override // te
                                                            public final void r(bf bfVar5, int i18) {
                                                                SparseArray[] sparseArrayArr2;
                                                                ArrayList arrayList2;
                                                                int i19;
                                                                long j3;
                                                                ArrayList arrayList3;
                                                                ylc ylcVar;
                                                                int i20;
                                                                long j4;
                                                                ArrayList arrayList4;
                                                                boolean z14 = z13;
                                                                int i21 = i17;
                                                                long e = z14 ? yhf.h(i21).e() : j2;
                                                                n57 n57Var3 = n57Var;
                                                                eub eubVar2 = eubVar;
                                                                long j5 = j;
                                                                int i22 = i;
                                                                int i23 = i2;
                                                                ArrayList arrayList5 = null;
                                                                if (n57Var3 != null) {
                                                                    ArrayList arrayList6 = new ArrayList();
                                                                    i57 i57Var2 = i57Var;
                                                                    if (i57Var2 != null) {
                                                                        ArrayList arrayList7 = i57Var2.d;
                                                                        int i24 = 0;
                                                                        while (i24 < arrayList7.size()) {
                                                                            n57 n57Var4 = (n57) arrayList7.get(i24);
                                                                            arrayList6.add(Integer.valueOf(n57Var4.j1()));
                                                                            if (eubVar2 != null) {
                                                                                arrayList4 = arrayList6;
                                                                                if (n57Var4.k.random_id == 0 || n57Var4.D == 10) {
                                                                                    i20 = i21;
                                                                                    j4 = e;
                                                                                } else {
                                                                                    if (arrayList5 == null) {
                                                                                        arrayList5 = new ArrayList();
                                                                                    }
                                                                                    ArrayList arrayList8 = arrayList5;
                                                                                    i20 = i21;
                                                                                    j4 = e;
                                                                                    arrayList8.add(Long.valueOf(n57Var4.k.random_id));
                                                                                    arrayList5 = arrayList8;
                                                                                }
                                                                            } else {
                                                                                i20 = i21;
                                                                                j4 = e;
                                                                                arrayList4 = arrayList6;
                                                                            }
                                                                            i24++;
                                                                            arrayList6 = arrayList4;
                                                                            i21 = i20;
                                                                            e = j4;
                                                                        }
                                                                        i19 = i21;
                                                                        j3 = e;
                                                                    } else {
                                                                        i19 = i21;
                                                                        j3 = e;
                                                                        arrayList6.add(Integer.valueOf(n57Var3.j1()));
                                                                        if (eubVar2 != null && n57Var3.k.random_id != 0 && n57Var3.D != 10) {
                                                                            ArrayList arrayList9 = new ArrayList();
                                                                            arrayList9.add(Long.valueOf(n57Var3.k.random_id));
                                                                            arrayList3 = arrayList9;
                                                                            rd7.w1(i19).X(arrayList6, arrayList3, eubVar2, (j5 == 0 && (ylcVar = n57Var3.k.peer_id) != null && ylcVar.chat_id == (-j5)) ? j5 : j3, i22, true, i23);
                                                                        }
                                                                    }
                                                                    arrayList3 = arrayList5;
                                                                    rd7.w1(i19).X(arrayList6, arrayList3, eubVar2, (j5 == 0 && (ylcVar = n57Var3.k.peer_id) != null && ylcVar.chat_id == (-j5)) ? j5 : j3, i22, true, i23);
                                                                } else {
                                                                    long j6 = e;
                                                                    int i25 = 1;
                                                                    while (i25 >= 0) {
                                                                        ArrayList arrayList10 = new ArrayList();
                                                                        int i26 = 0;
                                                                        while (true) {
                                                                            sparseArrayArr2 = sparseArrayArr;
                                                                            if (i26 >= sparseArrayArr2[i25].size()) {
                                                                                break;
                                                                            }
                                                                            arrayList10.add(Integer.valueOf(sparseArrayArr2[i25].keyAt(i26)));
                                                                            i26++;
                                                                        }
                                                                        if (eubVar2 != null) {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            for (int i27 = 0; i27 < sparseArrayArr2[i25].size(); i27++) {
                                                                                n57 n57Var5 = (n57) sparseArrayArr2[i25].valueAt(i27);
                                                                                long j7 = n57Var5.k.random_id;
                                                                                if (j7 != 0 && n57Var5.D != 10) {
                                                                                    arrayList11.add(Long.valueOf(j7));
                                                                                }
                                                                            }
                                                                            arrayList2 = arrayList11;
                                                                        } else {
                                                                            arrayList2 = null;
                                                                        }
                                                                        rd7.w1(i21).X(arrayList10, arrayList2, eubVar2, (i25 != 1 || j5 == 0) ? j6 : j5, i22, true, i23);
                                                                        sparseArrayArr2[i25].clear();
                                                                        i25--;
                                                                    }
                                                                }
                                                                runnable.run();
                                                            }
                                                        });
                                                        alertDialog$Builder3.j(md6.M0(2131752532, null), null);
                                                        alertDialog$Builder3.c(-2);
                                                        alertDialog$Builder3.c(-3);
                                                        final byte b = 1;
                                                        bfVar4.R = new DialogInterface.OnDismissListener() { // from class: mf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b2 = b;
                                                                hm1 hm1Var3 = hm1Var;
                                                                switch (b2) {
                                                                    case 0:
                                                                        if (hm1Var3 != null) {
                                                                            hm1Var3.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        if (hm1Var3 != null) {
                                                                            hm1Var3.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        hm1Var3.run();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        alertDialog$Builder3.o();
                                                        return;
                                                    }
                                                    n57Var2 = n57Var;
                                                    hm1Var2 = hm1Var;
                                                    i3 = i12;
                                                }
                                            }
                                            if (i57Var != null) {
                                                ArrayList arrayList2 = i57Var.d;
                                                if (!arrayList2.isEmpty() && arrayList2.get(0) != null && ((n57) arrayList2.get(0)).k != null && ((n57) arrayList2.get(0)).k.schedule_repeat_period > 0) {
                                                    i15 = ((n57) arrayList2.get(0)).k.date;
                                                    i16 = ((n57) arrayList2.get(0)).k.schedule_repeat_period;
                                                    i14 = i16;
                                                    i13 = i15;
                                                    if (i13 <= 0) {
                                                    }
                                                    n57Var2 = n57Var;
                                                    hm1Var2 = hm1Var;
                                                    i3 = i12;
                                                }
                                            }
                                            i13 = 0;
                                            i14 = 0;
                                            if (i13 <= 0) {
                                            }
                                            n57Var2 = n57Var;
                                            hm1Var2 = hm1Var;
                                            i3 = i12;
                                        } else {
                                            hm1Var2 = hm1Var;
                                            i3 = currentAccount;
                                        }
                                        final long j3 = E;
                                        boolean z14 = z12;
                                        int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                                        rd7.w1(i3).r4.h.g(TimeUnit.SECONDS);
                                        if (n57Var2 != null) {
                                            z3 = !n57Var2.h3() || Math.abs(currentTime - n57Var2.k.date) > 86400;
                                            if (n57Var2.d4()) {
                                                a9c a9cVar2 = n57Var2.k;
                                                boolean z15 = a9cVar2.paid_suggested_post_stars;
                                                z2 = a9cVar2.paid_suggested_post_ton;
                                                z = z15;
                                            } else {
                                                z = false;
                                                z2 = false;
                                            }
                                        } else {
                                            int i18 = 0;
                                            z = false;
                                            z2 = false;
                                            boolean z16 = false;
                                            while (i18 < 2) {
                                                int i19 = 0;
                                                while (true) {
                                                    i4 = i18;
                                                    if (i19 < sparseArrayArr[i18].size()) {
                                                        n57 n57Var3 = (n57) sparseArrayArr[i4].valueAt(i19);
                                                        if (n57Var3.h3()) {
                                                            i5 = i19;
                                                        } else {
                                                            i5 = i19;
                                                        }
                                                        z16 = true;
                                                        if (n57Var3.d4()) {
                                                            a9c a9cVar3 = n57Var3.k;
                                                            z |= a9cVar3.paid_suggested_post_stars;
                                                            z2 |= a9cVar3.paid_suggested_post_ton;
                                                        }
                                                        i19 = i5 + 1;
                                                        i18 = i4;
                                                    }
                                                }
                                                i18 = i4 + 1;
                                            }
                                            z3 = z16;
                                        }
                                        if (i57Var != null) {
                                            ArrayList arrayList3 = i57Var.d;
                                            z4 = z3;
                                            int i20 = 0;
                                            while (i20 < arrayList3.size()) {
                                                n57 n57Var4 = (n57) arrayList3.get(i20);
                                                if (n57Var4.d4()) {
                                                    a9c a9cVar4 = n57Var4.k;
                                                    arrayList = arrayList3;
                                                    z |= a9cVar4.paid_suggested_post_stars;
                                                    z2 |= a9cVar4.paid_suggested_post_ton;
                                                } else {
                                                    arrayList = arrayList3;
                                                }
                                                i20++;
                                                arrayList3 = arrayList;
                                            }
                                        } else {
                                            z4 = z3;
                                        }
                                        boolean z17 = z2;
                                        boolean z18 = z;
                                        final boolean[] zArr = new boolean[1];
                                        boolean z19 = w8dVar != null && rd7.w1(i3).a3;
                                        int i21 = w8dVar != null ? rd7.w1(i3).Z2 : rd7.w1(i3).Y2;
                                        boolean z20 = eubVar == null && w8dVar != null && z19 && i21 == Integer.MAX_VALUE;
                                        boolean z21 = z19;
                                        if (jlbVar == null || !jlbVar.megagroup || z11 || z14) {
                                            i6 = i3;
                                            bfVar = bfVar3;
                                            if (z11 || z14 || lc2.T(jlbVar) || eubVar != null) {
                                                z5 = z14;
                                                i7 = 0;
                                                z6 = false;
                                                z7 = false;
                                            } else {
                                                int i22 = currentTime;
                                                boolean z22 = z14;
                                                if ((w8dVar == null || w8dVar.id == yhf.h(i6).e() || (w8dVar.bot && !w8dVar.support)) && jlbVar == null) {
                                                    z5 = z22;
                                                    z8 = false;
                                                    i7 = 0;
                                                } else if (n57Var2 != null) {
                                                    i7 = (n57Var2.A4() || !((b9cVar = n57Var2.k.action) == null || (b9cVar instanceof eac) || (b9cVar instanceof lbc) || (b9cVar instanceof mbc) || (b9cVar instanceof gac) || (b9cVar instanceof vbc)) || (!(n57Var2.b4() || z21 || lc2.N(jlbVar)) || i22 - n57Var2.k.date > i21)) ? 0 : 1;
                                                    z8 = !n57Var2.b4();
                                                    z5 = z22;
                                                } else {
                                                    boolean z23 = false;
                                                    int i23 = 1;
                                                    int i24 = 0;
                                                    while (true) {
                                                        z5 = z22;
                                                        if (i23 < 0) {
                                                            break;
                                                        }
                                                        int i25 = 0;
                                                        while (i25 < sparseArrayArr[i23].size()) {
                                                            n57 n57Var5 = (n57) sparseArrayArr[i23].valueAt(i25);
                                                            int i26 = i25;
                                                            b9c b9cVar3 = n57Var5.k.action;
                                                            int i27 = i22;
                                                            if ((b9cVar3 == null || (b9cVar3 instanceof eac) || (b9cVar3 instanceof lbc) || (b9cVar3 instanceof mbc) || (b9cVar3 instanceof gac)) && ((n57Var5.b4() || z21 || (jlbVar != null && lc2.w(2, jlbVar))) && i27 - n57Var5.k.date <= i21)) {
                                                                i24++;
                                                                if (!z23 && !n57Var5.b4()) {
                                                                    z23 = true;
                                                                }
                                                            }
                                                            i25 = i26 + 1;
                                                            i22 = i27;
                                                        }
                                                        i23--;
                                                        z22 = z5;
                                                    }
                                                    z8 = z23;
                                                    i7 = i24;
                                                }
                                                if (i7 <= 0 || !z4 || (w8dVar != null && hif.z(w8dVar))) {
                                                    z7 = z8;
                                                    z6 = false;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    gg2 gg2Var2 = new gg2(1, aveVar, parentActivity);
                                                    gg2Var2.setBackgroundDrawable(eve.L0(false));
                                                    if (z20) {
                                                        gg2Var = gg2Var2;
                                                        gg2Var.e(md6.a0("DeleteMessagesOptionAlso", null, 2131751448, hif.k(w8dVar, true)), "", false, false, false);
                                                    } else {
                                                        gg2Var = gg2Var2;
                                                        if (jlbVar == null) {
                                                            str = null;
                                                            i8 = 2131751449;
                                                        } else if (z8 || i7 == size) {
                                                            gg2Var.e(md6.M0(2131751463, null), "", false, false, false);
                                                        } else {
                                                            i8 = 2131751449;
                                                            str = null;
                                                        }
                                                        gg2Var.e(md6.M0(i8, str), "", false, false, false);
                                                    }
                                                    gg2 gg2Var3 = gg2Var;
                                                    byte b2 = 0;
                                                    gg2Var3.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                                    frameLayout.addView(gg2Var3, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    gg2Var3.setOnClickListener(new kf(zArr, b2));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    bfVar.K = (byte) 9;
                                                    z7 = z8;
                                                    z6 = true;
                                                }
                                            }
                                        } else {
                                            ArrayList arrayList4 = new ArrayList();
                                            if (n57Var2 != null) {
                                                b9c b9cVar4 = n57Var2.k.action;
                                                if (b9cVar4 == null || (b9cVar4 instanceof eac) || (b9cVar4 instanceof r9c) || (b9cVar4 instanceof v9c) || (b9cVar4 instanceof m9c)) {
                                                    if (i57Var != null) {
                                                        arrayList4.addAll(i57Var.d);
                                                    } else {
                                                        arrayList4.add(n57Var2);
                                                    }
                                                }
                                                i10 = (!n57Var2.A4() && n57.E0(n57Var2.k) == j && ((b9cVar2 = n57Var2.k.action) == null || (b9cVar2 instanceof eac)) && n57Var2.b4() && currentTime - n57Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i28 = 1;
                                                int i29 = 0;
                                                while (i28 >= 0) {
                                                    int i30 = 0;
                                                    while (i30 < sparseArrayArr[i28].size()) {
                                                        n57 n57Var6 = (n57) sparseArrayArr[i28].valueAt(i30);
                                                        int i31 = i30;
                                                        if (i28 == 1 && n57Var6.b4()) {
                                                            a9c a9cVar5 = n57Var6.k;
                                                            i11 = i28;
                                                            if (a9cVar5.action == null && currentTime - a9cVar5.date <= i21) {
                                                                i29++;
                                                            }
                                                        } else {
                                                            i11 = i28;
                                                        }
                                                        arrayList4.add(n57Var6);
                                                        i30 = i31 + 1;
                                                        i28 = i11;
                                                    }
                                                    i28--;
                                                }
                                                i10 = i29;
                                            }
                                            byte b3 = 0;
                                            ArrayList arrayList5 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new of(b3)).mapToLong(new pf(b3)).distinct().mapToObj(new LongFunction() { // from class: qf
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i3;
                                                    return j4 > 0 ? rd7.w1(i32).b2(Long.valueOf(j4)) : rd7.w1(i32).O0(Long.valueOf(-j4));
                                                }
                                            }).filter(new of((byte) 1)).filter(new rf((byte) 0, yhf.h(i3).e())).collect(Collectors.toCollection(new lm1((byte) 0)));
                                            if (!arrayList5.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    df3 df3Var = new df3(eVar, jlbVar, arrayList4, arrayList5, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (hm1Var2 != null) {
                                                        final byte b4 = 2;
                                                        df3Var.J0 = new DialogInterface.OnDismissListener() { // from class: mf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b4;
                                                                hm1 hm1Var3 = hm1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        if (hm1Var3 != null) {
                                                                            hm1Var3.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                        if (hm1Var3 != null) {
                                                                            hm1Var3.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        hm1Var3.run();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    df3Var.show();
                                                    return;
                                                }
                                                final bf[] bfVarArr = {new bf(3, null, parentActivity)};
                                                final int size2 = arrayList5.size();
                                                TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                int i32 = 0;
                                                while (i32 < size2) {
                                                    a3e a3eVar = new a3e();
                                                    a3eVar.channel = rd7.k1(jlbVar);
                                                    a3eVar.participant = rd7.r1((TLObject) arrayList5.get(i32));
                                                    final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                    ArrayList arrayList6 = arrayList5;
                                                    final hm1 hm1Var3 = hm1Var2;
                                                    final int[] iArr3 = iArr;
                                                    final int[] iArr4 = iArr2;
                                                    final int i33 = i32;
                                                    iArr3[i33] = ConnectionsManager.getInstance(i3).sendRequest(a3eVar, new RequestDelegate() { // from class: tf
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, bvb bvbVar) {
                                                            final int[] iArr5 = iArr4;
                                                            final int[] iArr6 = iArr3;
                                                            final int i34 = i33;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                            final int i35 = size2;
                                                            final bf[] bfVarArr2 = bfVarArr;
                                                            final e eVar2 = eVar;
                                                            final w8d w8dVar2 = w8dVar;
                                                            final jlb jlbVar2 = jlbVar;
                                                            final eub eubVar2 = eubVar;
                                                            final nlb nlbVar2 = nlbVar;
                                                            final long j4 = j;
                                                            final n57 n57Var7 = n57Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final i57 i57Var2 = i57Var;
                                                            final int i36 = i;
                                                            final int i37 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final hm1 hm1Var4 = hm1Var3;
                                                            final ave aveVar2 = aveVar;
                                                            pm.h3(new Runnable() { // from class: lg
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    bf[] bfVarArr3 = bfVarArr2;
                                                                    int[] iArr7 = iArr5;
                                                                    iArr7[0] = iArr7[0] + 1;
                                                                    int[] iArr8 = iArr6;
                                                                    int i38 = i34;
                                                                    iArr8[i38] = 0;
                                                                    TLObject tLObject2 = tLObject;
                                                                    TLRPC.ChannelParticipant[] channelParticipantArr5 = channelParticipantArr4;
                                                                    if (tLObject2 != null) {
                                                                        channelParticipantArr5[i38] = ((jhd) tLObject2).participant;
                                                                    }
                                                                    if (iArr7[0] == i35) {
                                                                        try {
                                                                            bfVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        bfVarArr3[0] = null;
                                                                        sk.y(eVar2, w8dVar2, jlbVar2, eubVar2, nlbVar2, j4, n57Var7, sparseArrayArr2, i57Var2, i36, i37, channelParticipantArr5, runnable2, hm1Var4, aveVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    });
                                                    i32 = i33 + 1;
                                                    hm1Var2 = hm1Var;
                                                    size2 = size2;
                                                    iArr = iArr3;
                                                    channelParticipantArr2 = channelParticipantArr3;
                                                    iArr2 = iArr4;
                                                    arrayList5 = arrayList6;
                                                    i3 = i3;
                                                }
                                                pm.i3(new h87((Object) bfVarArr, (Object) iArr, i3, (Object) hm1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i6 = i3;
                                            if (i10 <= 0 || !z4) {
                                                bfVar = bfVar3;
                                                z10 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                gg2 gg2Var4 = new gg2(1, aveVar, parentActivity);
                                                gg2Var4.setBackgroundDrawable(eve.L0(false));
                                                gg2Var4.e(md6.M0(2131751449, null), "", false, false, false);
                                                gg2Var4.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                                frameLayout2.addView(gg2Var4, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                gg2Var4.setOnClickListener(new kf(zArr, (byte) 5));
                                                alertDialog$Builder2.n(frameLayout2);
                                                bfVar = bfVar3;
                                                bfVar.K = (byte) 9;
                                                z10 = true;
                                            }
                                            z6 = z10;
                                            z5 = z14;
                                            z7 = false;
                                            i7 = i10;
                                        }
                                        final boolean z24 = z5;
                                        bf bfVar5 = bfVar;
                                        int i34 = i7;
                                        final int i35 = i6;
                                        int i36 = size;
                                        te teVar = new te() { // from class: lf
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // te
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void r(bf bfVar6, int i37) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList7;
                                                int i38;
                                                long j4;
                                                char c;
                                                ArrayList arrayList8;
                                                ?? r3;
                                                ArrayList arrayList9;
                                                long j5;
                                                int i39;
                                                int size3;
                                                int i40;
                                                long j6;
                                                ylc ylcVar;
                                                long j7;
                                                boolean z25 = z24;
                                                int i41 = i35;
                                                long e = z25 ? yhf.h(i41).e() : j3;
                                                n57 n57Var7 = n57Var;
                                                eub eubVar2 = eubVar;
                                                long j8 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList10 = null;
                                                if (n57Var7 != null) {
                                                    ArrayList arrayList11 = new ArrayList();
                                                    ArrayList arrayList12 = new ArrayList();
                                                    i57 i57Var2 = i57Var;
                                                    if (i57Var2 != null) {
                                                        ArrayList arrayList13 = i57Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList13.size()) {
                                                            n57 n57Var8 = (n57) arrayList13.get(i44);
                                                            int i45 = i41;
                                                            if (n57.q3(n57Var8.k)) {
                                                                arrayList11.add(n57Var8);
                                                            } else {
                                                                arrayList12.add(Integer.valueOf(n57Var8.j1()));
                                                                if (eubVar2 != null) {
                                                                    j7 = e;
                                                                    if (n57Var8.k.random_id != 0 && n57Var8.D != 10) {
                                                                        if (arrayList10 == null) {
                                                                            arrayList10 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList14 = arrayList10;
                                                                        arrayList14.add(Long.valueOf(n57Var8.k.random_id));
                                                                        arrayList10 = arrayList14;
                                                                    }
                                                                    i44++;
                                                                    e = j7;
                                                                    i41 = i45;
                                                                }
                                                            }
                                                            j7 = e;
                                                            i44++;
                                                            e = j7;
                                                            i41 = i45;
                                                        }
                                                        i38 = i41;
                                                        j4 = e;
                                                    } else {
                                                        i38 = i41;
                                                        j4 = e;
                                                        c = 0;
                                                        if (n57.q3(n57Var7.k)) {
                                                            arrayList11.add(n57Var7);
                                                        } else {
                                                            arrayList12.add(Integer.valueOf(n57Var7.j1()));
                                                            if (eubVar2 != null && n57Var7.k.random_id != 0 && n57Var7.D != 10) {
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Long.valueOf(n57Var7.k.random_id));
                                                                arrayList8 = arrayList15;
                                                                long j9 = (j8 == 0 && (ylcVar = n57Var7.k.peer_id) != null && ylcVar.chat_id == (-j8)) ? j8 : j4;
                                                                if (arrayList12.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList9 = arrayList11;
                                                                    j5 = j9;
                                                                    i39 = 1;
                                                                    rd7.w1(i38).X(arrayList12, arrayList8, eubVar2, j5, i42, zArr2[c], i43);
                                                                } else {
                                                                    r3 = c;
                                                                    arrayList9 = arrayList11;
                                                                    j5 = j9;
                                                                    i39 = 1;
                                                                }
                                                                size3 = arrayList9.size();
                                                                i40 = r3;
                                                                while (i40 < size3) {
                                                                    Object obj = arrayList9.get(i40);
                                                                    i40++;
                                                                    n57 n57Var9 = (n57) obj;
                                                                    rd7 w1 = rd7.w1(i38);
                                                                    ArrayList arrayList16 = new ArrayList();
                                                                    arrayList16.add(Integer.valueOf(n57Var9.j1()));
                                                                    if (j5 == 0 || !pth.y(j5)) {
                                                                        j6 = 0;
                                                                    } else {
                                                                        jlb O0 = w1.O0(Long.valueOf(-j5));
                                                                        j6 = lc2.T(O0) ? O0.id : 0L;
                                                                    }
                                                                    w1.w3(arrayList16, j5);
                                                                    hg7 messagesStorage = w1.getMessagesStorage();
                                                                    int T0 = n57Var9.T0();
                                                                    messagesStorage.getClass();
                                                                    xj6 xj6Var = new xj6(i39);
                                                                    ArrayList arrayList17 = new ArrayList(i39);
                                                                    arrayList17.add(Integer.valueOf(T0));
                                                                    xj6Var.k(j5, arrayList17);
                                                                    messagesStorage.L(new xa7((Object) messagesStorage, (Object) xj6Var, (boolean) r3, (byte) 2));
                                                                    w1.getMessagesStorage().U0(j5, arrayList16, true, true, n57.r5(n57Var9.k) ? 9 : r3, i42);
                                                                    w1.getMessagesStorage().Y1(j5, j6, arrayList16, null);
                                                                    jq7 notificationCenter = w1.getNotificationCenter();
                                                                    Long valueOf = Long.valueOf(j6);
                                                                    Integer valueOf2 = Integer.valueOf((int) r3);
                                                                    Object[] objArr = new Object[6];
                                                                    objArr[r3] = arrayList16;
                                                                    objArr[i39] = valueOf;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    objArr[2] = bool;
                                                                    objArr[3] = bool;
                                                                    objArr[4] = bool;
                                                                    objArr[5] = valueOf2;
                                                                    notificationCenter.k(jq7.v, objArr);
                                                                    if (!n57.r5(n57Var9.k) || n57Var9.p5()) {
                                                                        y5e y5eVar = new y5e();
                                                                        y5eVar.peer = w1.n1(n57.E0(n57Var9.k));
                                                                        a9c a9cVar6 = n57Var9.k;
                                                                        y5eVar.receiver_id = w1.s1(a9cVar6 != null ? a9cVar6.ephemeralReceiverBotId : 0L);
                                                                        y5eVar.id = n57Var9.T0();
                                                                        w1.getConnectionsManager().sendRequestTyped(y5eVar, new ar0(r3));
                                                                    } else {
                                                                        z5e z5eVar = new z5e();
                                                                        z5eVar.peer = w1.n1(n57.E0(n57Var9.k));
                                                                        z5eVar.id = n57Var9.T0();
                                                                        w1.getConnectionsManager().sendRequestTyped(z5eVar, new ar0(r3));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList8 = arrayList10;
                                                    if (j8 == 0) {
                                                    }
                                                    if (arrayList12.isEmpty()) {
                                                    }
                                                    size3 = arrayList9.size();
                                                    i40 = r3;
                                                    while (i40 < size3) {
                                                    }
                                                } else {
                                                    long j10 = e;
                                                    int i46 = 0;
                                                    int i47 = 1;
                                                    while (i47 >= 0) {
                                                        ArrayList arrayList18 = new ArrayList();
                                                        int i48 = i46;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i48 >= sparseArrayArr2[i47].size()) {
                                                                break;
                                                            }
                                                            arrayList18.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                            i48++;
                                                        }
                                                        if (eubVar2 != null) {
                                                            arrayList7 = new ArrayList();
                                                            int i49 = i46;
                                                            while (i49 < sparseArrayArr2[i47].size()) {
                                                                n57 n57Var10 = (n57) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j11 = n57Var10.k.random_id;
                                                                if (j11 != 0 && n57Var10.D != 10) {
                                                                    arrayList7.add(Long.valueOf(j11));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList7 = null;
                                                        }
                                                        int i51 = i46;
                                                        rd7.w1(i41).X(arrayList18, arrayList7, eubVar2, (i47 != 1 || j8 == 0) ? j10 : j8, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z24) {
                                            i9 = 1;
                                            i9 = 1;
                                            if (i36 == 1) {
                                                str2 = null;
                                                bfVar2 = bfVar5;
                                                bfVar2.V = md6.M0(2131743187, null);
                                            } else {
                                                bfVar2 = bfVar5;
                                                str2 = null;
                                                bfVar2.V = md6.a0(null, null, 2131743188, md6.G(i36, "messages", new Object[0]));
                                            }
                                        } else {
                                            bfVar2 = bfVar5;
                                            i9 = 1;
                                            i9 = 1;
                                            str2 = null;
                                            if (i36 == 1) {
                                                bfVar2.V = md6.M0(2131751419, null);
                                            } else {
                                                bfVar2.V = md6.a0(null, null, 2131751442, md6.G(i36, "messages", new Object[0]));
                                            }
                                        }
                                        if (!z24) {
                                            if (jlbVar == null || !z7) {
                                                if (!z6 || z20 || i34 == i36) {
                                                    if (jlbVar == null || !jlbVar.megagroup || z11) {
                                                        if (i36 == i9) {
                                                            bfVar2.X = md6.M0(2131754046, null);
                                                        } else {
                                                            bfVar2.X = md6.M0(2131754054, null);
                                                        }
                                                    } else if (i36 == i9) {
                                                        bfVar2.X = md6.M0((n57Var == null || !n57.q3(n57Var.k)) ? 2131754045 : 2131754046, null);
                                                    } else {
                                                        bfVar2.X = md6.M0(2131754053, null);
                                                    }
                                                } else if (jlbVar != null) {
                                                    Object[] objArr = new Object[i9];
                                                    objArr[0] = md6.G(i34, "messages", new Object[0]);
                                                    bfVar2.X = md6.a0("DeleteMessagesTextGroup", null, 2131751444, objArr);
                                                } else {
                                                    String G = md6.G(i34, "messages", new Object[0]);
                                                    String k = hif.k(w8dVar, i9);
                                                    Object[] objArr2 = new Object[2];
                                                    objArr2[0] = G;
                                                    objArr2[i9] = k;
                                                    bfVar2.X = pm.X2(md6.a0("DeleteMessagesText", null, 2131751445, objArr2));
                                                }
                                            } else if (z6 && i34 != i36) {
                                                Object[] objArr3 = new Object[i9];
                                                objArr3[0] = md6.G(i34, "messages", new Object[0]);
                                                bfVar2.X = md6.a0(null, null, 2131751443, objArr3);
                                            } else if (i36 == i9) {
                                                bfVar2.X = md6.M0(2131754046, null);
                                            } else {
                                                bfVar2.X = md6.M0(2131754054, null);
                                            }
                                        } else if (i36 == i9) {
                                            bfVar2.X = md6.M0(2131754016, str2);
                                        } else {
                                            bfVar2.X = md6.M0(2131754017, str2);
                                        }
                                        if (n57Var != null) {
                                            z9 = (!n57Var.I3() || n57.z3(n57Var.k)) ? false : i9;
                                            if (z9) {
                                                long j4 = ((sec) n57Var.k.media).until_date * 1000;
                                                String format = md6.D0().t0().format(new Date(j4));
                                                z9 = System.currentTimeMillis() < j4 ? i9 : false;
                                                str3 = format;
                                            } else {
                                                str3 = null;
                                            }
                                        } else if (i36 == i9) {
                                            boolean z25 = false;
                                            str3 = null;
                                            for (int i37 = i9; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    n57 n57Var7 = (n57) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z26 = (!n57Var7.I3() || n57.z3(n57Var7.k)) ? false : i9;
                                                    if (z26) {
                                                        long j5 = ((sec) n57Var7.k.media).until_date * 1000;
                                                        String format2 = md6.D0().t0().format(new Date(j5));
                                                        z25 = System.currentTimeMillis() < j5 ? i9 : false;
                                                        str3 = format2;
                                                    } else {
                                                        z25 = z26;
                                                    }
                                                }
                                            }
                                            z9 = z25;
                                        } else {
                                            str3 = null;
                                            z9 = false;
                                        }
                                        TimeUnit timeUnit = TimeUnit.HOURS;
                                        if (z18) {
                                            int g = (int) rd7.w1(i35).r4.h.g(timeUnit);
                                            r12 = 0;
                                            bfVar2.V = md6.M0(2131743688, null);
                                            Object[] objArr4 = new Object[i9];
                                            objArr4[0] = Integer.valueOf(g);
                                            bfVar2.X = pm.X2(md6.a0(null, null, 2131743686, objArr4));
                                            AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                            alertDialog$Builder4.j(md6.M0(2131743687, null), teVar);
                                            alertDialog$Builder = alertDialog$Builder4;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            r12 = 0;
                                            r12 = 0;
                                            r12 = 0;
                                            if (z17) {
                                                int g2 = (int) rd7.w1(i35).r4.h.g(timeUnit);
                                                bfVar2.V = md6.M0(2131743685, null);
                                                Object[] objArr5 = new Object[i9];
                                                objArr5[0] = Integer.valueOf(g2);
                                                bfVar2.X = pm.X2(md6.a0(null, null, 2131743684, objArr5));
                                                alertDialog$Builder5.j(md6.M0(2131743687, null), teVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            } else if (!z9 || z24) {
                                                alertDialog$Builder5.j(md6.M0(z24 ? 2131745852 : 2131751521, null), teVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            } else {
                                                bfVar2.V = md6.M0(2131753434, null);
                                                Object[] objArr6 = new Object[i9];
                                                objArr6[0] = str3;
                                                bfVar2.X = pm.X2(md6.a0(null, null, 2131753435, objArr6));
                                                alertDialog$Builder5.h(md6.M0(2131751521, null), teVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                        }
                                        alertDialog$Builder.g(md6.M0(2131752532, r12), r12);
                                        final byte b5 = 0;
                                        bfVar2.R = new DialogInterface.OnDismissListener() { // from class: mf
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b5;
                                                hm1 hm1Var32 = hm1Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (hm1Var32 != null) {
                                                            hm1Var32.run();
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        if (hm1Var32 != null) {
                                                            hm1Var32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        hm1Var32.run();
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(bfVar2);
                                        TextView textView = (TextView) bfVar2.d(-1);
                                        if (textView != null) {
                                            fwe.X(textView, eve.k7, r12);
                                        }
                                        TextView textView2 = (TextView) bfVar2.d(-3);
                                        if (textView2 != null) {
                                            bfVar2.x0.setPadding(pm.M(12.0f), pm.M(0.0f), pm.M(8.0f), pm.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) bfVar2.x0.getLayoutParams()).topMargin = pm.M(-8.0f);
                                            fwe.X(textView2, eve.k7, null);
                                        }
                                    }
                                }

                                public static bf z(LaunchActivity launchActivity) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                    String M0 = md6.M0(2131748323, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = md6.M0(2131748324, null);
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(md6.M0(2131748326, null), new jf(launchActivity, (byte) 1));
                                    return bfVar;
                                }
                            }
