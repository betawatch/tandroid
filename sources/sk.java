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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class sk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static bf A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746836, null));
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        int i = ave.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, ave.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(rf6.M0(2131746832, null), new ig(activity, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        return bfVar;
    }

    public static bf B(Activity activity, boolean z, s8d s8dVar, pi7 pi7Var, wue wueVar) {
        int[] iArr = new int[1];
        String[] strArr = {rf6.M0(2131745140, null), rf6.M0(2131745139, null), rf6.M0(2131745138, null), rf6.M0(2131745137, null)};
        LinearLayout n = of4.n(activity, 1);
        n.setPadding(0, 0, 0, pm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(rf6.M0(2131748480, null));
        } else if (s8dVar != null) {
            textView.setText(rf6.a0(null, null, 2131748477, iif.k(s8dVar, true)));
        } else {
            textView.setText(rf6.M0(2131748478, null));
        }
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((rf6.a0 ? 5 : 3) | 48);
        byte b = 4;
        n.addView(textView, g2i.t(-2, -2, (rf6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.d = (byte) 42;
            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            i79Var.setTag(Integer.valueOf(i));
            a(i79Var, ave.a7, ave.y5, wueVar);
            i79Var.b(strArr[i], iArr[0] == i);
            n.addView(i79Var);
            i79Var.setOnClickListener(new gh(iArr, n));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = rf6.M0(2131748479, null);
        } else {
            int i2 = ave.F5;
            int f = wueVar != null ? wueVar.f(i2) : ave.v0(null, i2, false);
            bfVar.f0 = new fia(activity, 0);
            bfVar.g0 = f;
            bfVar.h0 = -1;
            if (wueVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131744982, null), new n(iArr, pi7Var, b));
        alertDialog$Builder.h(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static sy0 C(final long j, final long j2, final wue wueVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        sy0 j3 = qp8.j(eVar.getParentActivity(), false, 1, wueVar);
        j3.R = rf6.M0(2131747456, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {rf6.a0("MuteFor", null, 2131747913, rf6.G(1, "Hours", new Object[0])), rf6.a0("MuteFor", null, 2131747913, rf6.G(8, "Hours", new Object[0])), rf6.a0("MuteFor", null, 2131747913, rf6.G(2, "Days", new Object[0])), rf6.M0(2131747914, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ni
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
                vu7.o(zhf.w0).W(j, i2, j2);
                e eVar2 = eVar;
                if (j41.a(eVar2)) {
                    j41.z(eVar2, i2, 0, wueVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, wue wueVar, qk qkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = ave.d5;
        if (wueVar != null) {
            v0 = wueVar.f(i);
            v02 = wueVar.f(ave.b5);
            wueVar.f(ave.sj);
            wueVar.f(ave.wj);
            wueVar.f(ave.y8);
            wueVar.f(ave.A8);
            wueVar.f(ave.c6);
            v03 = wueVar.f(ave.Bi);
            v04 = wueVar.f(ave.xi);
            v05 = wueVar.f(ave.zi);
        } else {
            v0 = ave.v0(null, i, false);
            v02 = ave.v0(null, ave.b5, false);
            ave.v0(null, ave.sj, false);
            ave.v0(null, ave.wj, false);
            ave.v0(null, ave.y8, false);
            ave.v0(null, ave.A8, false);
            ave.v0(null, ave.c6, false);
            v03 = ave.v0(null, ave.Bi, false);
            v04 = ave.v0(null, ave.xi, false);
            v05 = ave.v0(null, ave.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        int[] iArr = {30, 60, ws7.E1, ws7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        hk hkVar = new hk(context, wueVar, iArr);
        hkVar.setMinValue(0);
        hkVar.setMaxValue(20);
        hkVar.setTextColor(v0);
        hkVar.setValue(0);
        byte b = 1;
        hkVar.setFormatter(new ki(iArr, b));
        dk dkVar = new dk(context, hkVar, b);
        dkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        dkVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131747911, null));
        textView.setTextColor(v0);
        os2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        dkVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 10);
        linearLayout.addView(hkVar, g2i.l(1.0f, 0, ws7.s4));
        hkVar.setOnValueChangedListener(new uh((byte) 19));
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int M = pm.M(8.0f);
        acVar.setBackgroundDrawable(ave.h0(M, M, M, M, i2, i3, i3));
        acVar.setText(rf6.M0(2131753820, null));
        dkVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new vh((Object) iArr, (Object) hkVar, (Object) qkVar, (Object) jt2Var, (byte) 2));
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = dkVar;
        sy0Var.show();
        sy0Var.o0(v02);
        sy0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        HashMap hashMap = new HashMap();
        int i = ave.F5;
        hashMap.put("info1", Integer.valueOf(ave.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(ave.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, ave.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        bfVar.a0 = true;
        alertDialog$Builder.j(rf6.M0(2131751964, null), null);
        bfVar.X = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bf F(Activity activity, long j, final long j2, int i, final Runnable runnable, wue wueVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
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
            charSequenceArr = new String[]{rf6.M0(2131747412, null), rf6.M0(2131747414, null), rf6.M0(2131747413, null), rf6.M0(2131747415, null), rf6.M0(2131747411, null)};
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
                charSequenceArr2[0] = rf6.M0(2131747414, null);
                charSequenceArr2[1] = rf6.M0(2131747413, null);
                charSequenceArr2[c] = rf6.M0(2131747415, null);
                charSequenceArr2[3] = rf6.M0(2131747411, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = rf6.M0(2131747414, null);
            charSequenceArr22[1] = rf6.M0(2131747413, null);
            charSequenceArr22[c] = rf6.M0(2131747415, null);
            charSequenceArr22[3] = rf6.M0(2131747411, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout n = of4.n(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, wueVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.setPadding(pm.M(4.0f), i7, pm.M(4.0f), i7);
            i79Var.setTag(Integer.valueOf(i8));
            a(i79Var, ave.a7, ave.y5, wueVar);
            i79Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            n.addView(i79Var);
            i79Var.setOnClickListener(new View.OnClickListener() { // from class: rh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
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
                        vu7.o(zhf.w0).f(j4, j2);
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
                        vu7.o(zhf.w0).g(i13);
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
        String M0 = rf6.M0(2131747438, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static void G(int i, long j, j63 j63Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ii iiVar = new ii(i, j, j63Var, context, photo);
            sy0 sy0Var = new sy0(1, (wue) j63Var, context, true);
            sy0Var.D();
            sy0Var.R = rf6.M0(2131745741, null);
            sy0Var.S = true;
            CharSequence[] charSequenceArr = {rf6.M0(2131745750, null), rf6.M0(2131745756, null), rf6.M0(2131745749, null), rf6.M0(2131745758, null), rf6.M0(2131745755, null), rf6.M0(2131745753, null), rf6.M0(2131745752, null), rf6.M0(2131745754, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ji jiVar = new ji(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, j63Var, iiVar, (byte) 0);
            sy0Var.O = charSequenceArr;
            sy0Var.P = iArr;
            sy0Var.N = jiVar;
            sy0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, nj] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.view.View] */
    public static jt2 H(final Context context, final long j, long j2, int i, boolean z, final qk qkVar, Runnable runnable, pk pkVar, wue wueVar) {
        ?? r22;
        Context context2;
        ViewGroup viewGroup;
        Object obj;
        long j3;
        FrameLayout frameLayout;
        char c;
        ?? r8;
        ViewGroup viewGroup2;
        boolean[] zArr;
        t7 t7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        ic7 ic7Var;
        int[] iArr2;
        a79 a79Var;
        final qj qjVar;
        t7 t7Var2;
        int i2;
        d79 d79Var;
        int i3;
        String[] strArr2;
        ic7 ic7Var2;
        ?? r4;
        int i4;
        final sy0 sy0Var;
        s8d b2;
        t9d t9dVar;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = zhf.h(zhf.w0).e();
        final jt2 jt2Var = new jt2(context, wueVar);
        Object obj2 = jt2Var.b;
        ((sy0) obj2).x0 = false;
        final vv7 vv7Var = new vv7(context, wueVar);
        int i5 = pkVar.a;
        int i6 = pkVar.c;
        int i7 = pkVar.b;
        vv7Var.setTextColor(i5);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        final qj qjVar2 = new qj(context, wueVar);
        qjVar2.setWrapSelectorWheel(true);
        qjVar2.setAllItemsCount(24);
        qjVar2.setItemCount(5);
        qjVar2.setTextColor(i5);
        qjVar2.setTextOffset(-pm.M(10.0f));
        final rj rjVar = new rj(context, wueVar);
        rjVar.setWrapSelectorWheel(true);
        rjVar.setAllItemsCount(60);
        rjVar.setItemCount(5);
        rjVar.setTextColor(i5);
        rjVar.setTextOffset(-pm.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? njVar = new nj(context, vv7Var, qjVar2, rjVar, (byte) 1);
        njVar.setClipToPadding(false);
        njVar.setClipChildren(false);
        njVar.setOrientation(1);
        frameLayout2.addView(njVar, g2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        njVar.addView(frameLayout4, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(rf6.M0(2131745037, null));
        } else {
            r22 = 0;
            textView.setText(rf6.M0(2131745388, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        frameLayout4.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!nth.D(j) || j == e || (b2 = gg7.w1(zhf.w0).b2(Long.valueOf(j))) == null || b2.bot || (t9dVar = b2.status) == null || t9dVar.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = njVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = iif.k(b2, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            viewGroup = frameLayout2;
            obj = obj2;
            frameLayout = frameLayout3;
            r8 = njVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            t7Var = new t7(context, null, 0, pkVar.a, false, wueVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(ave.d0(i6, 1, -1));
            viewGroup2.addView(t7Var, g2i.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, rf6.a0(null, null, 2131745379, str));
            t7Var.setContentDescription(rf6.M0(2131754834, null));
        }
        byte b = 12;
        if (t7Var != null) {
            t7Var.setOnClickListener(new s(t7Var, pkVar, b));
            t7Var.setDelegate(new cg((Object) qkVar, (Object) zArr, (Object) jt2Var, (byte) 0));
        }
        d79 d79Var2 = new d79(context2);
        a79 a79Var2 = new a79(R.raw.notify_toggle, pm.M(24.0f), pm.M(24.0f), true, null);
        a79Var2.F(true);
        a79Var2.h = true;
        a79Var2.start();
        a79Var2.I(40);
        a79Var2.L(40);
        d79Var2.setScaleType(ImageView.ScaleType.CENTER);
        d79Var2.setAnimation(a79Var2);
        d79Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        d79Var2.setBackground(ave.d0(i6, 1, -1));
        viewGroup2.addView(d79Var2, g2i.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 4);
        linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(365);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new aa3((byte) 19));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        tv7 tv7Var = new tv7() { // from class: qg
            @Override // tv7
            public final void f(vv7 vv7Var2, int i8) {
                sk.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, vv7Var, qjVar2, rjVar);
            }
        };
        vv7Var.setOnValueChangedListener(tv7Var);
        qjVar2.setMinValue(0);
        qjVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(qjVar2, g2i.l(0.2f, 0, ws7.s4));
        qjVar2.setFormatter(new aa3((byte) 21));
        qjVar2.setOnValueChangedListener(tv7Var);
        rjVar.setMinValue(0);
        rjVar.setMaxValue(59);
        rjVar.setValue(0);
        rjVar.setFormatter(new aa3((byte) 22));
        linearLayout.addView(rjVar, g2i.l(0.3f, 0, ws7.s4));
        rjVar.setOnValueChangedListener(tv7Var);
        if (j2 <= 0 || j2 == 2147483646) {
            calendar = calendar2;
        } else {
            long j5 = 1000 * j2;
            calendar = calendar2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                rjVar.setValue(calendar.get(12));
                qjVar2.setValue(calendar.get(11));
                vv7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, vv7Var, qjVar2, rjVar);
        if (ConnectionsManager.getInstance(zhf.w0).isTestBackend()) {
            iArr = new int[10];
            iArr[0] = 0;
            iArr[1] = 60;
            iArr[c2] = 300;
            iArr[3] = 86400;
            iArr[4] = 604800;
            iArr[5] = 1209600;
            iArr[6] = 2592000;
            iArr[7] = 7862400;
            iArr[8] = 15724800;
            iArr[9] = 31536000;
            strArr = new String[10];
            strArr[0] = rf6.M0(2131748106, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = rf6.M0(2131748108, null);
            strArr[4] = rf6.M0(2131748105, null);
            strArr[5] = rf6.M0(2131748109, null);
            strArr[6] = rf6.M0(2131748107, null);
            strArr[7] = rf6.M0(2131748111, null);
            strArr[8] = rf6.M0(2131748110, null);
            strArr[9] = rf6.M0(2131748104, null);
            ic7Var = null;
        } else {
            iArr = new int[8];
            iArr[0] = 0;
            iArr[1] = 86400;
            iArr[c2] = 604800;
            iArr[3] = 1209600;
            iArr[4] = 2592000;
            iArr[5] = 7862400;
            iArr[6] = 15724800;
            iArr[7] = 31536000;
            strArr = new String[8];
            ic7Var = null;
            strArr[0] = rf6.M0(2131748106, null);
            strArr[1] = rf6.M0(2131748108, null);
            strArr[c2] = rf6.M0(2131748105, null);
            strArr[3] = rf6.M0(2131748109, null);
            strArr[4] = rf6.M0(2131748107, null);
            strArr[5] = rf6.M0(2131748111, null);
            strArr[6] = rf6.M0(2131748110, null);
            strArr[7] = rf6.M0(2131748104, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            a79Var = a79Var2;
            qjVar = qjVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            d79Var = d79Var2;
            i3 = 0;
            strArr2 = strArr3;
            ic7Var2 = ic7Var;
            r4 = ic7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = ave.s(i2, ave.q1(0.075f, i5));
            int[] iArr4 = iArr;
            int q1 = ave.q1(0.1f, i5);
            a79Var = a79Var2;
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            int M = pm.M(14.0f);
            int s2 = ave.s(s, q1);
            textView2.setBackground(ave.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            qjVar = qjVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            d79Var = d79Var2;
            ic7Var2 = new ic7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            ic7Var2.run();
            frameLayout5.addView(textView2, g2i.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, g2i.o(-1, -2));
            ic7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(pm.M(34.0f), i3, pm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(pkVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        int i8 = pkVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(sue.e(i8, fArr));
        r8.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: mh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                vv7 vv7Var2 = vv7Var;
                qj qjVar3 = qjVar;
                rj rjVar2 = rjVar;
                boolean g = sk.g(null, null, 0L, 0L, i10, vv7Var2, qjVar3, rjVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, vv7Var2.getValue());
                calendar4.set(11, qjVar3.getValue());
                calendar4.set(12, rjVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                qkVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((sy0) jt2Var.b).z0.run();
            }
        });
        sy0 sy0Var2 = (sy0) obj3;
        sy0Var2.Q = viewGroup;
        sy0Var2.show();
        sy0Var2.setOnDismissListener(new ph(runnable, zArr4));
        sy0Var2.o0(i9);
        sy0Var2.E(i9);
        if (ic7Var != null) {
            i4 = 1;
            sy0Var = sy0Var2;
            ic7Var.setOnClickListener(new ti(frameLayout, wueVar, sy0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, ic7Var2));
        } else {
            i4 = 1;
            sy0Var = sy0Var2;
        }
        final wj5[] wj5VarArr = new wj5[i4];
        final t7 t7Var4 = t7Var2;
        final a79 a79Var3 = a79Var;
        d79Var.setOnClickListener(new View.OnClickListener() { // from class: qf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b3 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                a79 a79Var4 = a79Var3;
                int i10 = a79Var4.e0;
                if (z3) {
                    if (i10 < 40) {
                        a79Var4.I(40);
                    }
                    a79Var4.L(80);
                    a79Var4.start();
                } else {
                    if (i10 >= 40) {
                        a79Var4.I(0);
                    }
                    a79Var4.L(40);
                    a79Var4.start();
                }
                wj5[] wj5VarArr2 = wj5VarArr;
                wj5 wj5Var = wj5VarArr2[0];
                if (wj5Var != null) {
                    wj5Var.f(true);
                    wj5VarArr2[0] = null;
                }
                gg7 w1 = gg7.w1(zhf.w0);
                long j6 = j;
                s8d b22 = w1.b2(Long.valueOf(j6));
                iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-j6));
                wj5 wj5Var2 = new wj5(context, 3);
                wj5VarArr2[0] = wj5Var2;
                wj5Var2.t();
                wj5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                wj5Var2.s(20.0f);
                wj5Var2.u(pm.M(12.0f), pm.M(4.0f), ave.q1(0.25f, -16777216));
                if (gd2.V(O0)) {
                    M0 = rf6.M0(zArr5[0] ? 2131745383 : 2131745387, null);
                } else if (O0 != null || b22 == null) {
                    M0 = rf6.M0(zArr5[0] ? 2131745381 : 2131745385, null);
                } else if (j6 == j4) {
                    M0 = rf6.M0(zArr5[0] ? 2131745380 : 2131745384, null);
                } else {
                    M0 = rf6.a0(null, null, zArr5[0] ? 2131745382 : 2131745386, iif.l(b22));
                }
                wj5Var2.v(M0);
                wj5Var2.d = 5000L;
                wj5Var2.p(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                wj5Var2.u0 = new pi(wj5Var2, b3);
                sy0 sy0Var3 = sy0Var;
                sy0Var3.b.setClipToPadding(false);
                sy0Var3.b.setClipChildren(false);
                sy0Var3.b.addView(wj5Var2, g2i.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                wj5Var2.y();
            }
        });
        return jt2Var;
    }

    public static jt2 I(Context context, long j, qk qkVar, wue wueVar) {
        return H(context, j, -1L, 0, false, qkVar, null, new pk(wueVar), wueVar);
    }

    public static void J(Context context, long j, qk qkVar) {
        H(context, j, -1L, 0, false, qkVar, null, new pk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, wue wueVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        if (str == null) {
            str = rf6.M0(R.string.AppName, null);
        }
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new eg(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static bf M(Context context, wue wueVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = charSequence;
        alertDialog$Builder.j(str2, new eg(runnable, (byte) 4));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, wue wueVar, ui7 ui7Var) {
        Activity X = pm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        bf[] bfVarArr = new bf[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        rk rkVar = new rk(context);
        rkVar.setTextSize(1, 16.0f);
        int i2 = ave.d5;
        bwe.X(rkVar, i2, wueVar);
        bwe.D(rkVar, ave.Gi, wueVar);
        rkVar.setHint(str3);
        rkVar.setFocusable(true);
        rkVar.setInputType(147457);
        rkVar.setImeOptions(6);
        rkVar.setMaxLines(10);
        rkVar.setPadding(pm.M(16.0f), pm.M(11.0f), pm.M(16.0f), pm.M(11.0f));
        rkVar.setCursorWidth(1.5f);
        rkVar.B(ave.k6, wueVar);
        if (str4 != null) {
            rkVar.setText(str4);
        }
        rkVar.setOnEditorActionListener(new tg(rkVar, i, ui7Var, bfVarArr, currentFocus, (byte) 0));
        rkVar.addTextChangedListener(new tj(i, rkVar));
        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i2, wueVar)));
        xve K = bwe.K(0.06f, i2);
        rkVar.setBackground(Z);
        bwe.j(rkVar, Z, K, null, wueVar);
        LinearLayout j = dd8.j(context, 1);
        j.addView(rkVar, g2i.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new ug(rkVar, i, ui7Var, b));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new aa3((byte) 20));
        bfVarArr[0] = bfVar;
        if (eVar != null) {
            pm.Z2(X, eVar.getClassGuid());
        }
        bf bfVar2 = bfVarArr[0];
        bfVar2.n0 = false;
        bfVar2.setOnDismissListener(new vg(rkVar, eVar, X, b));
        bfVarArr[0].setOnShowListener(new wg(rkVar, b));
        bfVarArr[0].show();
        rkVar.setSelection(rkVar.getText().length());
    }

    public static void P(Context context, e eVar, wue wueVar, ui7 ui7Var) {
        O(context, eVar, rf6.M0(2131744217, null), rf6.M0(2131744224, null), rf6.M0(2131744198, null), null, 12, rf6.M0(2131751676, null), wueVar, ui7Var);
    }

    public static jt2 Q(Context context, long j, final qk qkVar, wue wueVar, int i) {
        mk mkVar;
        int v0 = ave.v0(null, ave.d5, false);
        int v02 = ave.v0(null, ave.b5, false);
        ave.v0(null, ave.sj, false);
        ave.v0(null, ave.wj, false);
        ave.v0(null, ave.y8, false);
        ave.v0(null, ave.A8, false);
        int i2 = ave.c6;
        ave.v0(null, i2, false);
        int v03 = ave.v0(null, ave.Bi, false);
        int v04 = ave.v0(null, ave.xi, false);
        ave.v0(null, ave.zi, false);
        if (context == null) {
            return null;
        }
        final jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        final vv7 vv7Var = new vv7(context, wueVar);
        vv7Var.setTextColor(v0);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        final mk mkVar2 = new mk(context, wueVar);
        mkVar2.setWrapSelectorWheel(true);
        mkVar2.setAllItemsCount(24);
        mkVar2.setItemCount(5);
        mkVar2.setTextColor(v0);
        mkVar2.setTextOffset(-pm.M(10.0f));
        final nk nkVar = new nk(context, wueVar);
        nkVar.setWrapSelectorWheel(true);
        nkVar.setAllItemsCount(60);
        nkVar.setItemCount(5);
        nkVar.setTextColor(v0);
        nkVar.setTextOffset(-pm.M(34.0f));
        nj njVar = new nj(context, vv7Var, mkVar2, nkVar, (byte) 6);
        njVar.setOrientation(1);
        LinearLayout j2 = dd8.j(context, 1);
        njVar.addView(j2, g2i.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(i == 1 ? 2131743787 : 2131746626, null));
        textView.setTextColor(v0);
        os2.t(textView, 1, 20.0f);
        j2.addView(textView, g2i.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        bwe.X(textView2, ave.t6, wueVar);
        os2.q(14.0f, 1, 2131746625, textView2, null);
        j2.addView(textView2, g2i.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i3 = calendar.get(1);
        ys2 ys2Var = gg7.w1(zhf.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ys2Var.g(timeUnit) << 1;
        final long g2 = gg7.w1(zhf.w0).r4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 12);
        linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(365);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new zf(i3, (byte) 1));
        final int i4 = i == 1 ? 5 : 3;
        tv7 tv7Var = new tv7() { // from class: nh
            @Override // tv7
            public final void f(vv7 vv7Var2, int i5) {
                sk.g(ac.this, null, g, g2, i4, vv7Var, mkVar2, nkVar);
            }
        };
        vv7Var.setOnValueChangedListener(tv7Var);
        mkVar2.setMinValue(0);
        mkVar2.setMaxValue(23);
        linearLayout.addView(mkVar2, g2i.l(0.2f, 0, ws7.s4));
        mkVar2.setFormatter(new aa3((byte) 24));
        mkVar2.setOnValueChangedListener(tv7Var);
        nkVar.setMinValue(0);
        nkVar.setMaxValue(59);
        nkVar.setValue(0);
        nkVar.setFormatter(new aa3((byte) 25));
        linearLayout.addView(nkVar, g2i.l(0.3f, 0, ws7.s4));
        nkVar.setOnValueChangedListener(tv7Var);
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
                vv7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        final mk mkVar3 = mkVar;
        g(acVar, null, g, g2, i4, vv7Var, mkVar3, nkVar);
        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(pm.o());
        acVar.setBackground(sue.e(v04, 8.0f));
        njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 4));
        final int i5 = i4;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: oh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i5;
                vv7 vv7Var2 = vv7Var;
                mk mkVar4 = mkVar3;
                nk nkVar2 = nkVar;
                boolean g3 = sk.g(null, null, j4, j5, b, vv7Var2, mkVar4, nkVar2);
                long epochMilli = LocalDate.now().plusDays(vv7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, mkVar4.getValue());
                calendar2.set(12, nkVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                qkVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((sy0) jt2Var.b).z0.run();
            }
        });
        u8i.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 13);
        acVar2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(rf6.M0(i == 1 ? 2131748072 : 2131746623, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = pm.M(8.0f);
        int i6 = ave.X5;
        int v05 = ave.v0(null, i6, false);
        int v06 = ave.v0(null, i2, false);
        rq9 h0 = ave.h0(M, M, M, M, v05, v06, v06);
        xve M2 = bwe.M(i6);
        xve M3 = bwe.M(i2);
        acVar2.setBackground(h0);
        bwe.j(acVar2, h0, M2, M3, null);
        njVar.addView(acVar2, g2i.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new b0(zArr, qkVar, jt2Var, (byte) 3));
        u8i.b(acVar2, 0.02f, 1.2f);
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = njVar;
        sy0Var.show();
        sy0Var.setOnDismissListener(new j5(zArr));
        sy0Var.o0(v02);
        sy0Var.E(v02);
        return jt2Var;
    }

    public static bf R(e eVar, wue wueVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        aa6 aa6Var = new aa6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(rf6.M0(2131753938, null).replace("\n", "<br>")));
        byte b = 0;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        int i = 0;
        while (true) {
            byte b2 = 1;
            if (i >= uRLSpanArr.length) {
                aa6Var.setText(spannableString);
                aa6Var.setTextSize(1, 16.0f);
                bwe.G(aa6Var, ave.e5, wueVar);
                bwe.C(aa6Var, ave.f5, wueVar);
                aa6Var.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                aa6Var.setMovementMethod(new lm(b));
                bwe.X(aa6Var, ave.d5, wueVar);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, eVar.getParentActivity());
                alertDialog$Builder.n(aa6Var);
                String M0 = rf6.M0(2131753939, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                alertDialog$Builder.j(rf6.M0(2131753937, null), new j6(eVar, (byte) 2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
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

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, wue wueVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        alertDialog$Builder.a.V = rf6.M0(2131748193, null);
        vv7 vv7Var = new vv7(context, null);
        vv7Var.setMinValue(0);
        vv7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            vv7Var.setValue(i);
        } else if (i == 30) {
            vv7Var.setValue(16);
        } else if (i == 60) {
            vv7Var.setValue(17);
        } else if (i == 3600) {
            vv7Var.setValue(18);
        } else if (i == 86400) {
            vv7Var.setValue(19);
        } else if (i == 604800) {
            vv7Var.setValue(20);
        } else if (i == 0) {
            vv7Var.setValue(0);
        }
        vv7Var.setFormatter(new uh((byte) 11));
        alertDialog$Builder.n(vv7Var);
        alertDialog$Builder.g(rf6.M0(2131751277, null), new n(encryptedChat, vv7Var, (byte) 6));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, zue zueVar, yue yueVar) {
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
        bwe.F(rkVar, ave.o5, ave.p5, ave.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = rf6.M0(2131747859, null);
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131751676, null), new qba((byte) 7));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(pm.X2(rf6.M0(2131751037, null)));
        } else {
            textView.setText(rf6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pm.M(23.0f), pm.M(12.0f), pm.M(23.0f), pm.M(6.0f));
        int i3 = ave.d5;
        bwe.X(textView, i3, null);
        linearLayout.addView(textView, g2i.o(-1, -2));
        rkVar.setTextSize(1, 16.0f);
        bwe.X(rkVar, i3, null);
        rkVar.setMaxLines(1);
        rkVar.setLines(1);
        rkVar.setInputType(16385);
        rkVar.setGravity(51);
        rkVar.setSingleLine(true);
        rkVar.setImeOptions(6);
        rkVar.B(ave.A6, null);
        rkVar.setCursorSize(pm.M(20.0f));
        rkVar.setCursorWidth(1.5f);
        rkVar.setPadding(0, pm.M(4.0f), 0, 0);
        linearLayout.addView(rkVar, g2i.t(-1, 36, 51, 24, 6, 24, 0));
        rkVar.setOnEditorActionListener(new aj((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        c50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        c50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        c50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        c50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        c50.s(16711680, hashMap, "Red", 16711807, "Rose");
        c50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        c50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        c50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        c50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        c50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        c50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        c50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        c50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        c50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        c50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        c50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        c50.s(65280, hashMap, "Green", 43115, "Jade");
        c50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        c50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        c50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        c50.s(ws7.d4, hashMap, "Blue", 18347, "Cobalt");
        c50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        c50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        c50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        c50.s(7788522, hashMap, "Sky", 32896, "Teal");
        c50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        c50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        c50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        c50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        c50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        c50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        c50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        c50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        c50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        c50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        c50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        c50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        c50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        c50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        c50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        c50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        c50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        c50.s(16777215, hashMap, "White", 8421504, "Gray");
        c50.s(0, hashMap, "Black", 15266260, "Chrome");
        c50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        c50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        c50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        c50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        c50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        yue i4 = yueVar == null ? ave.B0().i(false) : yueVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = pm.q(ave.q0())[0];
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
            str = zo6.q((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        rkVar.setText(str);
        rkVar.setSelection(rkVar.length());
        wg wgVar = new wg(rkVar, b);
        bf bfVar = alertDialog$Builder.a;
        bfVar.setOnShowListener(wgVar);
        eVar.showDialog(bfVar);
        rkVar.requestFocus();
        bfVar.d(-1).setOnClickListener(new bj(eVar, rkVar, yueVar, zueVar, bfVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, yjf yjfVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = ave.v0(null, ave.d5, false);
        int v02 = ave.v0(null, ave.b5, false);
        ave.v0(null, ave.sj, false);
        ave.v0(null, ave.wj, false);
        ave.v0(null, ave.y8, false);
        ave.v0(null, ave.A8, false);
        ave.v0(null, ave.c6, false);
        ave.v0(null, ave.Bi, false);
        ave.v0(null, ave.xi, false);
        ave.v0(null, ave.zi, false);
        final byte b2 = 1;
        sy0 j = qp8.j(activity, false, 1, null);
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
        final bi biVar = new bi(i2, i3, mjVar, ojVar, i, njVar);
        njVar.addView(mjVar, g2i.l(0.5f, 0, ws7.s4));
        mjVar.setFormatter(new uh((byte) 8));
        mjVar.setOnValueChangedListener(new tv7() { // from class: ci
            @Override // tv7
            public final void f(vv7 vv7Var, int i4) {
                byte b3 = b;
                bi biVar2 = biVar;
                switch (b3) {
                    case 0:
                        biVar2.a(Boolean.TRUE);
                        break;
                    default:
                        biVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        njVar.addView(ojVar, g2i.l(0.5f, 0, ws7.s4));
        ojVar.setFormatter(new uh((byte) 9));
        ojVar.setOnValueChangedListener(new tv7() { // from class: ci
            @Override // tv7
            public final void f(vv7 vv7Var, int i4) {
                byte b3 = b2;
                bi biVar2 = biVar;
                switch (b3) {
                    case 0:
                        biVar2.a(Boolean.TRUE);
                        break;
                    default:
                        biVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        biVar.a(Boolean.FALSE);
        pj pjVar = new pj(activity, mjVar, ojVar);
        pjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        pjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        pjVar.addView(njVar, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        k61 k61Var = new k61(null, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131745195, null), false, true);
        k61Var.setOnClickListener(new i5(r1, b2));
        pjVar.addView(k61Var, g2i.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = pjVar;
        j.show();
        j.setOnDismissListener(new vg(yjfVar, mjVar, ojVar, b2));
        j.o0(v02);
        j.E(v02);
        sy0[] sy0VarArr = {j};
    }

    public static bf V(Activity activity, final long j, final long j2, String str, final Runnable runnable, wue wueVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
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
            strArr = new String[]{rf6.M0(2131743026, null), rf6.M0(2131744889, null), rf6.M0(2131748329, null), rf6.M0(2131743025, null)};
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
            strArr = new String[]{rf6.M0(2131743025, null), rf6.M0(2131743026, null), rf6.M0(2131744889, null), rf6.M0(2131748329, null), rf6.M0(2131747353, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout n = of4.n(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            i79 i79Var = new i79(activity, wueVar);
            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            i79Var.setTag(Integer.valueOf(i3));
            a(i79Var, ave.a7, ave.y5, wueVar);
            i79Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            n.addView(i79Var);
            i79Var.setOnClickListener(new View.OnClickListener() { // from class: ih
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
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
                        vu7.o(zhf.w0).f(j3, j2);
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
                            vu7.o(zhf.w0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            vu7.o(zhf.w0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = zhf.w0;
                            if (equals) {
                                vu7.o(i6).g(4);
                            } else {
                                vu7.o(i6).g(1);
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
        String M0 = rf6.M0(2131743027, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131752532, null), null);
        return bfVar;
    }

    public static bf W(Context context, wue wueVar, String[] strArr, int i, String str, String str2, au2 au2Var) {
        wue wueVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    wueVar2 = wueVar;
                    z = true;
                    break;
                }
            }
        }
        wueVar2 = wueVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, context);
        int i2 = ave.F5;
        alertDialog$Builder.l(i, 72, ave.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = pm.X2(str);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = X2;
        alertDialog$Builder.j(rf6.M0(z ? 2131746832 : 2131752852, null), new th(z, (Object) context, (Object) atomicBoolean, (Object) au2Var, (byte) 0));
        alertDialog$Builder.g(rf6.M0(2131752847, null), new n(atomicBoolean, au2Var, (byte) 3));
        bfVar.setOnDismissListener(new ah(atomicBoolean, au2Var, b));
        return bfVar;
    }

    public static void X(int i, long j, int i2, yjf yjfVar) {
        Y(i, j, i2, yjfVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, yjf yjfVar, long j2) {
        wue j63Var;
        wue wueVar;
        iqb iqbVar;
        char c;
        Activity activity;
        long Q1 = gg7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = nth.j(gg7.w1(i).R2(j));
        }
        long j3 = i2 * Q1;
        l0b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            yjfVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = Q1;
        final xh xhVar = new xh(i, j3, j, yjfVar, j4, (byte) 0);
        if (j4 <= gg7.w1(i).d4.getLong(qp8.n(j, "ask_paid_message_", "_price"), 0L)) {
            xhVar.run();
            return true;
        }
        Activity v0 = pm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.q0().W0()) {
            if (T == null) {
                wueVar = null;
                String r = nth.r(i, j);
                if (gd2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, rf6.M0(2131748160, null), spannableStringBuilder, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yjf() { // from class: xf
                    @Override // yjf
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = gg7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(qp8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            l0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        pm.h3(xhVar);
                    }
                }, wueVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                j63Var = T.getResourceProvider();
                wueVar = j63Var;
                String r2 = nth.r(i, j);
                if (gd2.o0(i, j)) {
                    r2 = xq4.h(i, j);
                } else if (T instanceof wu1) {
                    wu1 wu1Var = (wu1) T;
                    if (wu1Var.z4 && wu1Var.a() == j && (iqbVar = wu1Var.y4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = nth.r(i, -iqbVar.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, rf6.M0(2131748160, null), spannableStringBuilder2, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yjf() { // from class: xf
                            @Override // yjf
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = gg7.w1(i4).d4.edit();
                                    long j5 = j;
                                    edit.putLong(qp8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    l0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                pm.h3(xhVar);
                            }
                        }, wueVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, rf6.M0(2131748160, null), spannableStringBuilder22, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yjf() { // from class: xf
                    @Override // yjf
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = gg7.w1(i4).d4.edit();
                            long j5 = j;
                            edit.putLong(qp8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            l0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        pm.h3(xhVar);
                    }
                }, wueVar, true);
                return true;
            }
        }
        j63Var = new j63();
        wueVar = j63Var;
        String r22 = nth.r(i, j);
        if (gd2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, rf6.M0(2131748160, null), spannableStringBuilder222, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new yjf() { // from class: xf
            @Override // yjf
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = gg7.w1(i4).d4.edit();
                    long j5 = j;
                    edit.putLong(qp8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    l0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                pm.h3(xhVar);
            }
        }, wueVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, yjf yjfVar) {
        wue j63Var;
        wue wueVar;
        if (arrayList.isEmpty()) {
            yjfVar.a(new HashMap());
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
            long Q1 = gg7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = nth.j(gg7.w1(i).R2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            l0b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (Q1 > j3) {
                i5++;
            }
            if (Q1 > j3 && z && gg7.w1(i).d4.getLong(qp8.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            yjfVar.a(hashMap);
            return false;
        }
        Activity v0 = pm.v0();
        e T = LaunchActivity.T();
        if (!PhotoViewer.q0().W0()) {
            if (T == null) {
                wueVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', rf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, rf6.M0(2131748160, null), spannableStringBuilder, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, wueVar, yjfVar, v0, arrayList, hashMap), wueVar, true);
                return true;
            }
            if (!T.hasShownSheet()) {
                j63Var = T.getResourceProvider();
                wueVar = j63Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', rf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, rf6.M0(2131748160, null), spannableStringBuilder2, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, wueVar, yjfVar, v0, arrayList, hashMap), wueVar, true);
                return true;
            }
        }
        j63Var = new j63();
        wueVar = j63Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) pm.X2(rf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) pm.X2(rf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', rf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, rf6.M0(2131748160, null), spannableStringBuilder22, rf6.M0(2131748173, null), rf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new wf(i, max, wueVar, yjfVar, v0, arrayList, hashMap), wueVar, true);
        return true;
    }

    public static void a(i79 i79Var, int i, int i2, wue wueVar) {
        for (int i3 = 0; i3 < i79Var.getChildCount(); i3++) {
            View childAt = i79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                bwe.O((RadioButton) childAt, i, i2, wueVar);
                return;
            }
        }
        i79Var.a(ave.u0(i, wueVar), ave.u0(i2, wueVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = gg7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = nth.j(gg7.w1(i).R2(j));
        }
        return Q1 > 0 && Q1 > gg7.w1(i).d4.getLong(qp8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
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
        vv7Var3.setMaxValue(i5);
        vv7Var3.setMinValue(i2);
        int value = vv7Var3.getValue();
        vv7Var2.setMaxValue(value == i5 ? i6 : 11);
        vv7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = vv7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        vv7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        vv7Var.setMinValue(i);
    }

    public static void b0(rk rkVar, bf bfVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            pm.x1(rkVar);
            String obj = rkVar.getText().toString();
            int i = ave.a;
            zue zueVar = new zue();
            zueVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            zueVar.a = obj;
            ave.e0 = ave.b1(ave.I.m0);
            zueVar.I = zhf.w0;
            ave.w1(zueVar, true, true, false);
            ws7.e().k(ws7.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), zueVar);
            bfVar.dismiss();
            SharedPreferences g1 = gg7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), rf6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public static long c(k61 k61Var, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, vv7 vv7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((vv7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (vv7Var2.getValue() - 120) % 12);
        vv7Var.setMinValue(1);
        vv7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = vv7Var.getValue();
        int value3 = vv7Var3.getValue();
        int value4 = vv7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (k61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            k61Var.setText(rf6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dialog c0(final int i, jxb jxbVar, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (jxbVar != null && jxbVar.code != 406 && (str = jxbVar.text) != null && !"SIM_BIND_REQUIRED".equals(str)) {
            if (!"SIM_BIND_LIMITED".equals(jxbVar.text)) {
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(jxbVar.text)) {
                    final long l = l0b.l(tLObject);
                    if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                        m = nth.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    } else if (tLObject instanceof wee) {
                        m = nth.m(((wee) tLObject).peer);
                    } else if (tLObject instanceof vee) {
                        m = nth.m(((vee) tLObject).peer);
                    } else if (tLObject instanceof c9e) {
                        m = nth.m(((c9e) tLObject).to_peer);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                        m = nth.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                    } else {
                        j = 0;
                        if (l > 0) {
                            l0b.v(i, false).n(new Runnable() { // from class: di
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wue j63Var;
                                    Activity v0 = pm.v0();
                                    e T = LaunchActivity.T();
                                    if (!PhotoViewer.q0().W0()) {
                                        if (T == null) {
                                            j63Var = null;
                                        } else if (!T.hasShownSheet()) {
                                            j63Var = T.getResourceProvider();
                                        }
                                        wue wueVar = j63Var;
                                        int i2 = i;
                                        long j2 = j;
                                        new c2b(v0, wueVar, l, 13, nth.r(i2, j2), new ud((byte) 10), j2).show();
                                    }
                                    j63Var = new j63();
                                    wue wueVar2 = j63Var;
                                    int i22 = i;
                                    long j22 = j;
                                    new c2b(v0, wueVar2, l, 13, nth.r(i22, j22), new ud((byte) 10), j22).show();
                                }
                            }, true, true);
                            return null;
                        }
                    }
                    j = m;
                    if (l > 0) {
                    }
                } else {
                    if (jxbVar.text.equals("JOIN_GUARD_TIMEOUT")) {
                        r0(eVar, rf6.M0(2131749008, null), rf6.M0(2131749009, null), null);
                        return null;
                    }
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                    if (z && jxbVar.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                        long m2 = nth.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                        if (m2 >= 0) {
                            str2 = iif.k(gg7.w1(i).b2(Long.valueOf(m2)), true);
                        } else {
                            iqb O0 = gg7.w1(i).O0(Long.valueOf(-m2));
                            str2 = O0 != null ? O0.title : "";
                        }
                        r0(eVar == null ? LaunchActivity.R() : eVar, rf6.M0(2131748145, null), rf6.a0(null, null, 2131748146, str2), null);
                        gg7.w1(i).o2(0, m2);
                        return null;
                    }
                    boolean z2 = tLObject instanceof uce;
                    if (z2 || (tLObject instanceof o7e) || (tLObject instanceof n7e) || (tLObject instanceof nfe)) {
                        h4c h4cVar = z2 ? ((uce) tLObject).peer : tLObject instanceof nfe ? ((nfe) tLObject).peer : null;
                        e R = eVar == null ? LaunchActivity.R() : eVar;
                        if (jxbVar.text.contains("USER_IS_BLOCKED")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748894, null), null);
                            return null;
                        }
                        if (jxbVar.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748886, null), null);
                            return null;
                        }
                        if (jxbVar.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                            if (h4cVar instanceof r4c) {
                                r0(R, rf6.M0(2131748895, null), rf6.M0(2131748900, null), null);
                                return null;
                            }
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748901, null), null);
                            return null;
                        }
                        if (jxbVar.text.contains("CHAT_ADMIN_REQUIRED")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748897, null), null);
                            return null;
                        }
                        if (jxbVar.text.startsWith("IMPORT_FORMAT")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748899, null), null);
                            return null;
                        }
                        if (jxbVar.text.startsWith("PEER_ID_INVALID")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748896, null), null);
                            return null;
                        }
                        if (jxbVar.text.contains("IMPORT_LANG_NOT_FOUND")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748898, null), null);
                            return null;
                        }
                        if (jxbVar.text.contains("IMPORT_UPLOAD_FAILED")) {
                            r0(R, rf6.M0(2131748895, null), rf6.M0(2131748893, null), null);
                            return null;
                        }
                        if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                            j0(jxbVar.text, R);
                            return null;
                        }
                        r0(R, rf6.M0(2131748895, null), rf6.M0(2131751028, null) + "\n" + jxbVar.text, null);
                    } else {
                        if ((tLObject instanceof ayd) || (tLObject instanceof iwd)) {
                            e R2 = eVar == null ? LaunchActivity.R() : eVar;
                            if (jxbVar.text.contains("PHONE_NUMBER_INVALID")) {
                                r0(R2, null, rf6.M0(2131748821, null), null);
                                return null;
                            }
                            if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                                r0(R2, null, rf6.M0(2131750605, null), null);
                                return null;
                            }
                            if ("APP_VERSION_OUTDATED".equals(jxbVar.text)) {
                                u0(R2.getParentActivity(), rf6.M0(2131743233, null), true);
                                return null;
                            }
                            r0(R2, null, rf6.M0(2131751028, null) + "\n" + jxbVar.text, null);
                            return null;
                        }
                        boolean z3 = tLObject instanceof z2e;
                        int i2 = ws7.O0;
                        if (z3 || (tLObject instanceof g2e) || (tLObject instanceof y2e) || (tLObject instanceof j7e) || (tLObject instanceof mfe) || (tLObject instanceof h2e) || (tLObject instanceof r8e) || (tLObject instanceof q8e) || (tLObject instanceof yce) || (tLObject instanceof eke)) {
                            String str3 = jxbVar.text;
                            if (eVar != null) {
                                if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                    e0(jxbVar, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                    return null;
                                }
                                if (eVar.getParentActivity() != null) {
                                    eVar.showDialog(new z76(5, i, null, eVar.getParentActivity(), eVar));
                                    return null;
                                }
                                if (z3 || (tLObject instanceof y2e)) {
                                    eVar.presentFragment(new a4f(0));
                                    return null;
                                }
                                eVar.presentFragment(new a4f(1));
                                return null;
                            }
                            if (str3.equals("PEER_FLOOD")) {
                                ws7.f(i).k(i2, 1);
                                return null;
                            }
                        } else {
                            if (tLObject instanceof v7e) {
                                e R3 = eVar == null ? LaunchActivity.R() : eVar;
                                if (jxbVar.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R3.getParentActivity() != null) {
                                        R3.showDialog(new z76(5, i, null, R3.getParentActivity(), R3));
                                        return null;
                                    }
                                    R3.presentFragment(new a4f(2));
                                    return null;
                                }
                                e eVar2 = R3;
                                if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                                    j0(jxbVar.text, eVar2);
                                    return null;
                                }
                                e0(jxbVar, eVar2, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof a2e) {
                                e R4 = eVar == null ? LaunchActivity.R() : eVar;
                                if (jxbVar.text.equals("CHANNELS_TOO_MUCH")) {
                                    if (R4.getParentActivity() != null) {
                                        R4.showDialog(new z76(5, i, null, R4.getParentActivity(), R4));
                                        return null;
                                    }
                                    R4.presentFragment(new a4f(2));
                                    return null;
                                }
                                e eVar3 = R4;
                                if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                                    j0(jxbVar.text, eVar3);
                                    return null;
                                }
                                e0(jxbVar, eVar3, false, false, tLObject);
                                return null;
                            }
                            if (tLObject instanceof y8e) {
                                if (!jxbVar.text.equals("MESSAGE_NOT_MODIFIED")) {
                                    if (eVar != null) {
                                        r0(eVar, null, rf6.M0(2131751194, null), null);
                                        return null;
                                    }
                                    t0(rf6.M0(2131751194, null), null);
                                    return null;
                                }
                            } else {
                                if (z || (tLObject instanceof y5e) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof vee) || (tLObject instanceof c9e) || (tLObject instanceof wee) || (tLObject instanceof afe)) {
                                    long m3 = z ? nth.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? nth.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof y5e ? nth.m(((y5e) tLObject).peer) : tLObject instanceof vee ? nth.m(((vee) tLObject).peer) : tLObject instanceof c9e ? nth.m(((c9e) tLObject).to_peer) : tLObject instanceof wee ? nth.m(((wee) tLObject).peer) : tLObject instanceof afe ? nth.m(((afe) tLObject).peer) : 0L;
                                    String str4 = jxbVar.text;
                                    if (str4 == null || !str4.startsWith("CHAT_SEND_") || !jxbVar.text.endsWith("FORBIDDEN")) {
                                        String str5 = jxbVar.text;
                                        str5.getClass();
                                        switch (str5) {
                                            case "USER_BANNED_IN_CHANNEL":
                                                ws7.f(i).k(i2, 5);
                                                return null;
                                            case "PEER_FLOOD":
                                                ws7.f(i).k(i2, 0);
                                                return null;
                                            case "SCHEDULE_TOO_MUCH":
                                                t0(rf6.M0(2131748135, null), eVar);
                                                return null;
                                        }
                                    }
                                    String str6 = jxbVar.text;
                                    iqb O02 = m3 < 0 ? gg7.w1(i).O0(Long.valueOf(-m3)) : null;
                                    String str7 = jxbVar.text;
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
                                    throw new UnsupportedOperationException("Method not decompiled: sk.c0(int, jxb, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
                                }

                                public static void d(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i = 1;
                                    int i2 = calendar.get(1);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(5);
                                    vv7Var3.setMinValue(i2);
                                    int value = vv7Var3.getValue();
                                    vv7Var2.setMinValue(value == i2 ? i3 : 0);
                                    int value2 = vv7Var2.getValue();
                                    if (value == i2 && value2 == i3) {
                                        i = i4;
                                    }
                                    vv7Var.setMinValue(i);
                                }

                                public static void d0(Context context, wue wueVar, String str, tcd tcdVar, final yjf yjfVar, n62 n62Var) {
                                    Activity X = pm.X(context);
                                    final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                    final bf[] bfVarArr = new bf[1];
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                                    String M0 = rf6.M0(2131746684, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131746685, null);
                                    final zj zjVar = new zj(context);
                                    zjVar.setTextSize(1, 16.0f);
                                    int i = ave.d5;
                                    bwe.X(zjVar, i, wueVar);
                                    bwe.D(zjVar, ave.Gi, wueVar);
                                    zjVar.setHint(rf6.M0(2131746683, null));
                                    zjVar.setInputType(17);
                                    zjVar.setImeOptions(6);
                                    zjVar.setMaxLines(10);
                                    zjVar.setSingleLine(false);
                                    zjVar.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(13.0f));
                                    zjVar.setCursorWidth(1.5f);
                                    zjVar.B(ave.k6, wueVar);
                                    if (str != null) {
                                        zjVar.setText(str);
                                        zjVar.setSelection(str.length());
                                    }
                                    zjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ei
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
                                            yjfVar.a(trim);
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
                                    ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i, wueVar)));
                                    xve K = bwe.K(0.06f, i);
                                    zjVar.setBackground(Z);
                                    bwe.j(zjVar, Z, K, null, wueVar);
                                    LinearLayout j = dd8.j(context, 1);
                                    j.addView(zjVar, g2i.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                    int i2 = e7g.f;
                                    if (tcdVar != null && (tcdVar.site_name != null || tcdVar.title != null || tcdVar.description != null || tcdVar.photo != null || tcdVar.document != null)) {
                                        e7g e7gVar = new e7g(context, wueVar);
                                        e7gVar.setWebPage(tcdVar);
                                        j.addView(e7gVar, g2i.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.b();
                                    alertDialog$Builder.n(j);
                                    bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                                    alertDialog$Builder.j(rf6.M0(2131751277, null), new n(zjVar, yjfVar, (byte) 5));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), new uh((byte) 10));
                                    if (n62Var != null) {
                                        alertDialog$Builder.h(rf6.M0(2131751521, null), new l0(n62Var, (byte) 16));
                                    }
                                    bfVarArr[0] = bfVar;
                                    bfVar.n0 = false;
                                    bfVar.setOnDismissListener(new n1(zjVar, (byte) 2));
                                    bfVarArr[0].setOnShowListener(new fi(zjVar, b));
                                    bfVarArr[0].show();
                                    TextView textView = (TextView) bfVarArr[0].d(-3);
                                    if (textView != null) {
                                        bwe.X(textView, ave.k7, null);
                                    }
                                }

                                public static void e(TextView textView, vv7 vv7Var, xj xjVar, yj yjVar) {
                                    int value = vv7Var.getValue();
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
                                    textView.setText(rf6.a0(null, null, 2131746705, rf6.a0(null, null, 2131746704, i > 0 ? rf6.G(i, "Days", new Object[0]) : "", i2 > 0 ? rf6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? rf6.G(i3, "Minutes", new Object[0]) : "").trim()));
                                }

                                public static void e0(jxb jxbVar, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                    AlertDialog$Builder alertDialog$Builder;
                                    bf bfVar;
                                    byte b;
                                    if (jxbVar == null || jxbVar.code == 406 || jxbVar.text == null || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = rf6.M0(R.string.AppName, null);
                                    bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    String str = jxbVar.text;
                                    str.getClass();
                                    b = 1;
                                    switch (str) {
                                        case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                            bfVar.X = rf6.M0(2131748364, null);
                                            break;
                                        case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                            bfVar.X = rf6.M0(2131746123, null);
                                            break;
                                        case "USERS_TOO_FEW":
                                            bfVar.X = rf6.M0(2131751671, null);
                                            break;
                                        case "USER_BLOCKED":
                                        case "USER_BOT":
                                        case "USER_ID_INVALID":
                                            if (!z) {
                                                bfVar.X = rf6.M0(2131749031, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131752195, null);
                                                break;
                                            }
                                        case "USER_RESTRICTED":
                                            bfVar.X = rf6.M0(2131743141, null);
                                            break;
                                        case "PEER_FLOOD":
                                            bfVar.X = rf6.M0(2131747662, null);
                                            alertDialog$Builder.g(rf6.M0(2131747932, null), new j6(eVar, b));
                                            break;
                                        case "BOTS_TOO_MUCH":
                                            if (!z) {
                                                bfVar.X = rf6.M0(2131749029, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131752193, null);
                                                break;
                                            }
                                        case "USER_KICKED":
                                        case "CHAT_ADMIN_BAN_REQUIRED":
                                            if (!(tLObject instanceof y2e)) {
                                                bfVar.X = rf6.M0(2131754470, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131754357, null);
                                                break;
                                            }
                                        case "YOU_BLOCKED_USER":
                                            bfVar.X = rf6.M0(2131742151, null);
                                            break;
                                        case "USER_ADMIN_INVALID":
                                            bfVar.X = rf6.M0(2131754458, null);
                                            break;
                                        case "USERS_TOO_MUCH":
                                            if (!z) {
                                                bfVar.X = rf6.M0(2131749032, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131752196, null);
                                                break;
                                            }
                                        case "ADMINS_TOO_MUCH":
                                            if (!z) {
                                                bfVar.X = rf6.M0(2131749030, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131752194, null);
                                                break;
                                            }
                                        case "CHANNELS_TOO_MUCH":
                                            bfVar.V = rf6.M0(2131752207, null);
                                            if (!(tLObject instanceof a2e)) {
                                                bfVar.X = rf6.M0(2131752208, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131752209, null);
                                                break;
                                            }
                                        case "USER_CHANNELS_TOO_MUCH":
                                            bfVar.V = rf6.M0(2131752207, null);
                                            bfVar.X = rf6.M0(2131743170, null);
                                            break;
                                        case "USER_NOT_MUTUAL_CONTACT":
                                            if (!z) {
                                                bfVar.X = rf6.M0(2131749028, null);
                                                break;
                                            } else {
                                                bfVar.X = rf6.M0(2131752192, null);
                                                break;
                                            }
                                        case "CHAT_ADMIN_INVITE_REQUIRED":
                                            bfVar.X = rf6.M0(2131754469, null);
                                            break;
                                        case "USER_PRIVACY_RESTRICTED":
                                            if (!z2) {
                                                if (!z) {
                                                    bfVar.X = rf6.M0(2131748751, null);
                                                    break;
                                                } else {
                                                    bfVar.X = rf6.M0(2131748754, null);
                                                    break;
                                                }
                                            } else {
                                                bfVar.X = rf6.M0(2131748753, null);
                                                break;
                                            }
                                        case "USER_ALREADY_PARTICIPANT":
                                            bfVar.V = rf6.M0(2131742714, null);
                                            bfVar.X = rf6.M0(2131742784, null);
                                            break;
                                        default:
                                            bfVar.X = rf6.M0(2131751028, null) + "\n" + jxbVar.text;
                                            break;
                                    }
                                    c50.v(null, 2131747363, alertDialog$Builder, null);
                                }

                                public static void f(int i, iqb iqbVar, lnd lndVar) {
                                    s8d s8dVar;
                                    if (lndVar == null || lndVar.missing_invitees.isEmpty() || iqbVar == null) {
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<cjc> arrayList4 = lndVar.missing_invitees;
                                    int size = arrayList4.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        cjc cjcVar = arrayList4.get(i2);
                                        i2++;
                                        cjc cjcVar2 = cjcVar;
                                        if (lndVar.updates != null) {
                                            for (int i3 = 0; i3 < lndVar.updates.users.size(); i3++) {
                                                s8dVar = lndVar.updates.users.get(i3);
                                                if (s8dVar.id == cjcVar2.user_id) {
                                                    break;
                                                }
                                            }
                                        }
                                        s8dVar = null;
                                        if (s8dVar == null) {
                                            s8dVar = gg7.w1(i).b2(Long.valueOf(cjcVar2.user_id));
                                        }
                                        if (s8dVar != null) {
                                            arrayList.add(s8dVar);
                                            if (cjcVar2.premium_required_for_pm) {
                                                arrayList2.add(Long.valueOf(s8dVar.id));
                                            }
                                            if (cjcVar2.premium_would_allow_invite) {
                                                arrayList3.add(Long.valueOf(s8dVar.id));
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        return;
                                    }
                                    pm.i3(new ua7(i, (Object) iqbVar, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 3), 200L);
                                }

                                public static bf f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, yjf yjfVar, wue wueVar, boolean z) {
                                    if (activity == null) {
                                        yjfVar.a(Boolean.FALSE);
                                        return null;
                                    }
                                    byte b = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
                                    bh2[] bh2VarArr = new bh2[1];
                                    boolean[] zArr = {false};
                                    ac acVar = new ac(activity, (byte) 14);
                                    ws7.i(acVar);
                                    bwe.X(acVar, ave.d5, wueVar);
                                    acVar.setTextSize(1, 16.0f);
                                    byte b2 = 5;
                                    acVar.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    acVar.setText(charSequence);
                                    hj hjVar = new hj(activity, bh2VarArr, (byte) 4);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.K = (byte) 6;
                                    alertDialog$Builder.n(hjVar);
                                    TextView textView = new TextView(activity);
                                    of4.x(textView, ave.y8, wueVar, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(str);
                                    hjVar.addView(textView, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                    hjVar.addView(acVar, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                    if (!TextUtils.isEmpty(charSequence2)) {
                                        bh2 bh2Var = new bh2(1, wueVar, activity);
                                        bh2VarArr[0] = bh2Var;
                                        int i = ave.c6;
                                        rq9 d0 = ave.d0(ave.u0(i, wueVar), 7, pm.M(12.0f));
                                        xve M = bwe.M(i);
                                        bh2Var.setBackground(d0);
                                        bwe.j(bh2Var, d0, null, M, wueVar);
                                        bh2VarArr[0].setMultiline(true);
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2VarArr[0].getCheckBoxView().getLayoutParams();
                                        layoutParams.topMargin = 0;
                                        layoutParams.gravity = (rf6.a0 ? 5 : 3) | 16;
                                        bh2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                        bh2VarArr[0].e(charSequence2, "", false, false, false);
                                        bh2VarArr[0].setPadding(rf6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), rf6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                                        hjVar.addView(bh2VarArr[0], g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                        bh2VarArr[0].setOnClickListener(new nf(zArr, b2));
                                    }
                                    alertDialog$Builder.j(str2, new kf(b, yjfVar, zArr));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    if (z) {
                                        bfVar.Y0 = true;
                                    }
                                    bfVar.show();
                                    return bfVar;
                                }

                                public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
                                    long j3;
                                    int i2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    int i5;
                                    boolean z;
                                    boolean z2;
                                    String G;
                                    int value = vv7Var.getValue();
                                    int value2 = vv7Var2.getValue();
                                    int value3 = vv7Var3.getValue();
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
                                    vv7Var.setMinValue(0);
                                    if (j6 > 0) {
                                        vv7Var.setMaxValue(i3);
                                    }
                                    int value4 = vv7Var.getValue();
                                    vv7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                    if (j6 > 0) {
                                        vv7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                    }
                                    int value5 = vv7Var2.getValue();
                                    vv7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                    if (j6 > 0) {
                                        vv7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                    }
                                    int value6 = vv7Var3.getValue();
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
                                        textView.setText(rf6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                    }
                                    if (textView2 != null) {
                                        int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                        if (i11 > 86400) {
                                            z2 = false;
                                            G = rf6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                        } else {
                                            z2 = false;
                                            z2 = false;
                                            z2 = false;
                                            G = i11 >= 3600 ? rf6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? rf6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : rf6.G(i11, "SecondsSchedule", new Object[0]);
                                        }
                                        if (textView2.getTag() != null) {
                                            z = true;
                                            Object[] objArr = new Object[1];
                                            objArr[z2 ? 1 : 0] = G;
                                            textView2.setText(rf6.a0("VoipChannelScheduleInfo", null, 2131742871, objArr));
                                        } else {
                                            z = true;
                                            Object[] objArr2 = new Object[1];
                                            objArr2[z2 ? 1 : 0] = G;
                                            textView2.setText(rf6.a0("VoipGroupScheduleInfo", null, 2131742750, objArr2));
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
                                /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, te, wue] */
                                /* JADX WARN: Type inference failed for: r14v7 */
                                /* JADX WARN: Type inference failed for: r16v1 */
                                /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r16v3 */
                                /* JADX WARN: Type inference failed for: r17v0, types: [bh2] */
                                /* JADX WARN: Type inference failed for: r23v0, types: [bh2] */
                                /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                                /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                                /* JADX WARN: Type inference failed for: r9v0 */
                                /* JADX WARN: Type inference failed for: r9v1 */
                                /* JADX WARN: Type inference failed for: r9v5, types: [bh2[]] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void g0(e eVar, long j, final s8d s8dVar, final iqb iqbVar, final TLRPC.EncryptedChat encryptedChat, final boolean z, lqb lqbVar, final pi7 pi7Var, wue wueVar) {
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
                                    ?? alertDialog$Builder = new AlertDialog$Builder(0, wueVar, eVar.getParentActivity());
                                    SharedPreferences sharedPreferences = gg7.w1(eVar.getCurrentAccount()).c4;
                                    int i = 1;
                                    if (encryptedChat == null) {
                                        j2 = j;
                                        if (!zo6.y("dialog_bar_report", j2, sharedPreferences, false)) {
                                            z2 = false;
                                            bf bfVar = alertDialog$Builder.a;
                                            if (s8dVar == null) {
                                                bfVar.V = rf6.a0("BlockUserTitle", null, 2131753639, iif.k(s8dVar, true));
                                                bfVar.X = pm.X2(rf6.a0("BlockUserAlert", null, 2131753645, iif.k(s8dVar, true)));
                                                String M02 = rf6.M0(2131753647, null);
                                                int i2 = 2;
                                                r9 = new bh2[2];
                                                int i3 = 0;
                                                ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                                linearLayout.setOrientation(1);
                                                int i4 = 0;
                                                while (i4 < i2) {
                                                    if (i4 != 0 || z2) {
                                                        bh2 bh2Var = new bh2(i, wueVar, eVar.getParentActivity());
                                                        r9[i4] = bh2Var;
                                                        bh2Var.setBackgroundDrawable(ave.L0(i3));
                                                        r9[i4].setTag(Integer.valueOf(i4));
                                                        if (i4 == 0) {
                                                            r9[i4].e(rf6.M0(2131751425, null), "", true, false, false);
                                                            str2 = M02;
                                                        } else {
                                                            str2 = M02;
                                                            r9[i4].e(rf6.a0("DeleteThisChat", null, 2131751405, new Object[i3]), "", true, false, false);
                                                        }
                                                        byte b = 0;
                                                        r9[i4].setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                                        linearLayout.addView(r9[i4], g2i.o(-1, -2));
                                                        r9[i4].setOnClickListener(new ui(r9, b));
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
                                                if (iqbVar == null || !z) {
                                                    str = null;
                                                    str = null;
                                                    bfVar.V = rf6.M0(2131745729, null);
                                                    if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                                                        bfVar.X = rf6.M0(2131745733, null);
                                                    } else {
                                                        bfVar.X = rf6.M0(2131745734, null);
                                                    }
                                                } else {
                                                    bfVar.V = rf6.M0(2131745718, null);
                                                    if (lqbVar != null) {
                                                        xpb xpbVar = lqbVar.location;
                                                        if (xpbVar instanceof ypb) {
                                                            str = null;
                                                            bfVar.X = pm.X2(rf6.a0("ReportUnrelatedGroupText", null, 2131745717, ((ypb) xpbVar).address));
                                                        }
                                                    }
                                                    str = null;
                                                    bfVar.X = rf6.M0(2131745716, null);
                                                }
                                                M0 = rf6.M0(2131745759, str);
                                                r9 = str;
                                                r14 = str;
                                            }
                                            final bh2[] bh2VarArr = r9;
                                            final long j3 = j2;
                                            alertDialog$Builder.j(M0, new te() { // from class: vi
                                                @Override // te
                                                public final void q(bf bfVar2, int i5) {
                                                    bh2 bh2Var2;
                                                    s8d s8dVar2 = s8d.this;
                                                    l5 l5Var = accountInstance;
                                                    if (s8dVar2 != null) {
                                                        gg7.w1(l5Var.a).u(s8dVar2.id);
                                                    }
                                                    bh2[] bh2VarArr2 = bh2VarArr;
                                                    long j4 = j3;
                                                    iqb iqbVar2 = iqbVar;
                                                    if (bh2VarArr2 == null || ((bh2Var2 = bh2VarArr2[0]) != null && bh2Var2.b())) {
                                                        gg7.w1(l5Var.a).E4(j4, s8dVar2, iqbVar2, encryptedChat, iqbVar2 != null && z);
                                                    }
                                                    pi7 pi7Var2 = pi7Var;
                                                    if (bh2VarArr2 != null && !bh2VarArr2[1].b()) {
                                                        pi7Var2.a(0);
                                                        return;
                                                    }
                                                    if (iqbVar2 == null) {
                                                        gg7.w1(l5Var.a).V(0, j4, false);
                                                    } else if (gd2.r0(iqbVar2)) {
                                                        gg7.w1(l5Var.a).V(0, j4, false);
                                                    } else {
                                                        int i6 = l5Var.a;
                                                        gg7.w1(i6).e0(-j4, gg7.w1(i6).b2(Long.valueOf(zhf.h(i6).e())));
                                                    }
                                                    pi7Var2.a(1);
                                                }
                                            });
                                            alertDialog$Builder.g(rf6.M0(2131752532, r14), r14);
                                            eVar.showDialog(bfVar);
                                            textView = (TextView) bfVar.d(-1);
                                            if (textView == null) {
                                                bwe.X(textView, ave.k7, r14);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        j2 = j;
                                    }
                                    z2 = true;
                                    bf bfVar2 = alertDialog$Builder.a;
                                    if (s8dVar == null) {
                                    }
                                    final bh2[] bh2VarArr2 = r9;
                                    final long j32 = j2;
                                    alertDialog$Builder.j(M0, new te() { // from class: vi
                                        @Override // te
                                        public final void q(bf bfVar22, int i5) {
                                            bh2 bh2Var2;
                                            s8d s8dVar2 = s8d.this;
                                            l5 l5Var = accountInstance;
                                            if (s8dVar2 != null) {
                                                gg7.w1(l5Var.a).u(s8dVar2.id);
                                            }
                                            bh2[] bh2VarArr22 = bh2VarArr2;
                                            long j4 = j32;
                                            iqb iqbVar2 = iqbVar;
                                            if (bh2VarArr22 == null || ((bh2Var2 = bh2VarArr22[0]) != null && bh2Var2.b())) {
                                                gg7.w1(l5Var.a).E4(j4, s8dVar2, iqbVar2, encryptedChat, iqbVar2 != null && z);
                                            }
                                            pi7 pi7Var2 = pi7Var;
                                            if (bh2VarArr22 != null && !bh2VarArr22[1].b()) {
                                                pi7Var2.a(0);
                                                return;
                                            }
                                            if (iqbVar2 == null) {
                                                gg7.w1(l5Var.a).V(0, j4, false);
                                            } else if (gd2.r0(iqbVar2)) {
                                                gg7.w1(l5Var.a).V(0, j4, false);
                                            } else {
                                                int i6 = l5Var.a;
                                                gg7.w1(i6).e0(-j4, gg7.w1(i6).b2(Long.valueOf(zhf.h(i6).e())));
                                            }
                                            pi7Var2.a(1);
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, r14), r14);
                                    eVar.showDialog(bfVar2);
                                    textView = (TextView) bfVar2.d(-1);
                                    if (textView == null) {
                                    }
                                }

                                public static boolean h(Context context, int i, long j, boolean z) {
                                    iqb O0;
                                    if (!nth.y(j) || (O0 = gg7.w1(i).O0(Long.valueOf(-j))) == null || !O0.slowmode_enabled || gd2.N(O0)) {
                                        return false;
                                    }
                                    if (!z) {
                                        lqb P0 = gg7.w1(i).P0(O0.id);
                                        if (P0 == null) {
                                            P0 = wi7.c0(i).J0(O0.id, gd2.T(O0), new CountDownLatch(1), false, false, 0);
                                        }
                                        if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                            z = true;
                                        }
                                    }
                                    if (!z) {
                                        return false;
                                    }
                                    K(context, O0.title, rf6.M0(2131744794, null)).o();
                                    return true;
                                }

                                public static void h0(wu1 wu1Var, z77 z77Var, long j, wue wueVar, om1 om1Var) {
                                    if (wu1Var.getParentActivity() == null || z77Var == null) {
                                        return;
                                    }
                                    l5 accountInstance = wu1Var.getAccountInstance();
                                    s8d b2 = j > 0 ? gg7.w1(accountInstance.a).b2(Long.valueOf(j)) : null;
                                    iqb O0 = j < 0 ? gg7.w1(accountInstance.a).O0(Long.valueOf(-j)) : null;
                                    if (b2 == null && O0 == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, wu1Var.getParentActivity());
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.Q0 = false;
                                    bfVar.R = new n1(om1Var, (byte) 3);
                                    bfVar.V = rf6.M0(2131753646, null);
                                    byte b = 1;
                                    if (b2 != null) {
                                        bfVar.X = pm.X2(rf6.a0("BlockUserReplyAlert", null, 2131753640, iif.k(b2, true)));
                                    } else {
                                        bfVar.X = pm.X2(rf6.a0("BlockUserReplyAlert", null, 2131753640, O0.title));
                                    }
                                    LinearLayout linearLayout = new LinearLayout(wu1Var.getParentActivity());
                                    linearLayout.setOrientation(1);
                                    bh2[] bh2VarArr = {new bh2(1, wueVar, wu1Var.getParentActivity())};
                                    bh2VarArr[0].setBackgroundDrawable(ave.L0(false));
                                    bh2VarArr[0].setTag(0);
                                    bh2VarArr[0].e(rf6.M0(2131751425, null), "", true, false, false);
                                    bh2VarArr[0].setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                    linearLayout.addView(bh2VarArr[0], g2i.o(-1, -2));
                                    bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, b));
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(rf6.M0(2131753649, null), new wi(b2, accountInstance, wu1Var, O0, z77Var, bh2VarArr, wueVar));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    wu1Var.showDialog(bfVar);
                                    TextView textView = (TextView) bfVar.d(-1);
                                    if (textView != null) {
                                        bwe.X(textView, ave.k7, null);
                                    }
                                }

                                public static bf i(Activity activity, ok okVar) {
                                    if (zhf.c() < 2) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    bf bfVar = alertDialog$Builder.a;
                                    ee eeVar = bfVar.M0;
                                    bf[] bfVarArr = new bf[1];
                                    LinearLayout n = of4.n(activity, 1);
                                    int i = 0;
                                    while (true) {
                                        byte b = 4;
                                        if (i >= 4) {
                                            bfVar.V = rf6.M0(2131745194, null);
                                            alertDialog$Builder.n(n);
                                            alertDialog$Builder.j(rf6.M0(2131752532, null), null);
                                            bfVarArr[0] = bfVar;
                                            return bfVar;
                                        }
                                        if (zhf.h(i).f() != null) {
                                            m5 m5Var = new m5(activity, false);
                                            m5Var.f = i;
                                            s8d f = zhf.h(i).f();
                                            nd0 nd0Var = m5Var.e;
                                            nd0Var.p(f);
                                            m5Var.a.l(uv2.m(0, f.first_name, f.last_name), false);
                                            wf0 wf0Var = m5Var.c;
                                            wf0Var.getImageReceiver().d = i;
                                            wf0Var.g(f, nd0Var);
                                            m5Var.d.setVisibility(4);
                                            m5Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
                                            m5Var.setBackgroundDrawable(ave.L0(false));
                                            n.addView(m5Var, g2i.o(-1, 50));
                                            m5Var.setOnClickListener(new b0(bfVarArr, eeVar, okVar, b));
                                        }
                                        i++;
                                    }
                                }

                                public static void i0(Context context, int i, long j) {
                                    sy0 g = dd8.g(1, null, context, false);
                                    LinearLayout j2 = dd8.j(context, 1);
                                    j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setClipChildren(false);
                                    frameLayout.setClipToPadding(false);
                                    j2.addView(frameLayout, g2i.t(-1, 92, 17, 0, 0, 0, 0));
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    imageView.setImageResource(R.drawable.story_link);
                                    imageView.setScaleX(2.0f);
                                    imageView.setScaleY(2.0f);
                                    frameLayout2.addView(imageView, g2i.e(-1, -1, 17));
                                    int M = pm.M(80.0f);
                                    int i2 = ave.xi;
                                    ShapeDrawable I = ave.I(M, ave.v0(null, i2, false));
                                    xve M2 = bwe.M(i2);
                                    frameLayout2.setBackground(I);
                                    bwe.j(frameLayout2, I, M2, null, null);
                                    frameLayout.addView(frameLayout2, g2i.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                    TextView textView = new TextView(context);
                                    int i3 = ave.A6;
                                    of4.x(textView, i3, null, 1, 20.0f);
                                    textView.setText(rf6.M0(2131752567, null));
                                    textView.setGravity(17);
                                    TextView l = dd8.l(j2, textView, g2i.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                    bwe.X(l, i3, null);
                                    l.setTextSize(1, 14.0f);
                                    dd8.p(null, null, 2131752568, new Object[]{nth.k(i, j)}, l);
                                    l.setGravity(17);
                                    j2.addView(l, g2i.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                    k61 k61Var = new k61(null, context, true);
                                    k61Var.i(rf6.M0(2131752569, null), false, true);
                                    j2.addView(k61Var, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                    g.Q = j2;
                                    k61Var.setOnClickListener(new zi(i, k61Var, g, j));
                                    g.D();
                                    g.show();
                                }

                                public static bf j(Context context, wue wueVar) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                                    String M0 = rf6.M0(2131754196, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = M0;
                                    int i = ave.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, ave.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.j(rf6.M0(2131746832, null), new oi(context, (byte) 1));
                                    alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                                    return bfVar;
                                }

                                public static void j0(String str, e eVar) {
                                    if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    int intValue = Utilities.A(str).intValue();
                                    String G = intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0]);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                    String M0 = rf6.M0(R.string.AppName, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.a0("FloodWaitTime", null, 2131750604, G);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    eVar.showDialog(bfVar, true, null);
                                }

                                public static void k(Context context, wue wueVar, qk qkVar) {
                                    int v0;
                                    int v02;
                                    int v03;
                                    int v04;
                                    int v05;
                                    if (context == null) {
                                        return;
                                    }
                                    int i = ave.d5;
                                    if (wueVar != null) {
                                        v0 = wueVar.f(i);
                                        v02 = wueVar.f(ave.b5);
                                        wueVar.f(ave.sj);
                                        wueVar.f(ave.wj);
                                        wueVar.f(ave.y8);
                                        wueVar.f(ave.A8);
                                        wueVar.f(ave.c6);
                                        v03 = wueVar.f(ave.Bi);
                                        v04 = wueVar.f(ave.xi);
                                        v05 = wueVar.f(ave.zi);
                                    } else {
                                        v0 = ave.v0(null, i, false);
                                        v02 = ave.v0(null, ave.b5, false);
                                        ave.v0(null, ave.sj, false);
                                        ave.v0(null, ave.wj, false);
                                        ave.v0(null, ave.y8, false);
                                        ave.v0(null, ave.A8, false);
                                        ave.v0(null, ave.c6, false);
                                        v03 = ave.v0(null, ave.Bi, false);
                                        v04 = ave.v0(null, ave.xi, false);
                                        v05 = ave.v0(null, ave.zi, false);
                                    }
                                    int i2 = v04;
                                    int i3 = v05;
                                    int i4 = v02;
                                    int i5 = v03;
                                    jt2 jt2Var = new jt2(context, wueVar);
                                    Object obj = jt2Var.b;
                                    ((sy0) obj).x0 = false;
                                    int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                    ck ckVar = new ck(context, wueVar, iArr);
                                    ckVar.setMinValue(0);
                                    ckVar.setMaxValue(16);
                                    ckVar.setTextColor(v0);
                                    ckVar.setValue(0);
                                    byte b = 0;
                                    ckVar.setFormatter(new ki(iArr, b));
                                    dk dkVar = new dk(context, ckVar, b);
                                    boolean z = true;
                                    dkVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    dkVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(rf6.M0(2131753831, null));
                                    textView.setTextColor(v0);
                                    os2.t(textView, 1, 20.0f);
                                    frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 9));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    dkVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    ek ekVar = new ek(context, z, z, false, (byte) 0);
                                    linearLayout.addView(ckVar, g2i.l(1.0f, 0, ws7.s4));
                                    ekVar.setPadding(0, 0, 0, 0);
                                    ekVar.setGravity(17);
                                    ekVar.setTextColor(i5);
                                    ekVar.setTextSize(pm.M(14.0f));
                                    ekVar.setTypeface(pm.o());
                                    int M = pm.M(8.0f);
                                    ekVar.setBackgroundDrawable(ave.h0(M, M, M, M, i2, i3, i3));
                                    dkVar.addView(ekVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    ekVar.setText(rf6.M0(2131751357, null));
                                    ckVar.setOnValueChangedListener(new l0(ekVar, (byte) 17));
                                    ekVar.setOnClickListener(new vh((Object) iArr, (Object) ckVar, (Object) qkVar, (Object) jt2Var, (byte) 1));
                                    sy0 sy0Var = (sy0) obj;
                                    sy0Var.Q = dkVar;
                                    sy0Var.show();
                                    sy0Var.o0(i4);
                                    sy0Var.E(i4);
                                }

                                public static void k0(Context context, wue wueVar, int i, fwc fwcVar, long j, Runnable runnable) {
                                    TLObject f2 = gg7.w1(i).f2(j);
                                    LinearLayout j2 = dd8.j(context, 1);
                                    j2.addView(new bd(context, fwcVar, f2), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                                    TextView textView = new TextView(context);
                                    bwe.X(textView, ave.d5, wueVar);
                                    textView.setTextSize(1, 16.0f);
                                    dd8.p(null, null, 2131749265, new Object[]{nth.G(null, null, f2)}, textView);
                                    j2.addView(textView, g2i.t(-1, -2, 48, 24, 0, 24, 4));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                                    alertDialog$Builder.n(j2);
                                    alertDialog$Builder.j(rf6.M0(2131749266, null), new eg(runnable, (byte) 2));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }

                                public static jt2 l(Context context, String str, String str2, elb elbVar, yjf yjfVar, Runnable runnable, boolean z, boolean z2, wue wueVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    jt2 jt2Var = new jt2(context, wueVar);
                                    Object obj = jt2Var.b;
                                    byte b = 0;
                                    ((sy0) obj).x0 = false;
                                    vv7 vv7Var = new vv7(context, wueVar);
                                    vv7Var.setTextOffset(pm.M(10.0f));
                                    vv7Var.setItemCount(5);
                                    vv7 vv7Var2 = new vv7(context, wueVar);
                                    vv7Var2.setItemCount(5);
                                    vv7Var2.setTextOffset(-pm.M(10.0f));
                                    vv7 vv7Var3 = new vv7(context, wueVar);
                                    vv7Var3.setItemCount(5);
                                    vv7Var3.setTextOffset(-pm.M(24.0f));
                                    vj vjVar = new vj(context, vv7Var, vv7Var2, vv7Var3, (byte) 0);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    vjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    of4.x(textView, ave.d5, wueVar, 1, 20.0f);
                                    frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 1));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setGravity(17);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    int i = calendar.get(1) - 149;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(5);
                                    int i3 = calendar.get(2);
                                    int i4 = calendar.get(1);
                                    int i5 = i4 + 1;
                                    yf yfVar = new yf(vv7Var3, i5, vv7Var, vv7Var2, i4, i3, i2);
                                    System.currentTimeMillis();
                                    ac acVar = new ac(context, (byte) 6);
                                    linearLayout.addView(vv7Var, g2i.l(0.25f, 0, ws7.s4));
                                    vv7Var.setMinValue(1);
                                    vv7Var.setMaxValue(31);
                                    vv7Var.setWrapSelectorWheel(false);
                                    vv7Var.setFormatter(new aa3((byte) 17));
                                    l0 l0Var = new l0(yfVar, (byte) 11);
                                    vv7Var.setOnScrollListener(l0Var);
                                    vv7Var2.setMinValue(0);
                                    vv7Var2.setMaxValue(11);
                                    vv7Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, ws7.s4));
                                    vv7Var2.setFormatter(new aa3((byte) 18));
                                    vv7Var2.setOnScrollListener(l0Var);
                                    vv7Var3.setMinValue(i);
                                    vv7Var3.setMaxValue(i5);
                                    vv7Var3.setWrapSelectorWheel(false);
                                    vv7Var3.setFormatter(new zf(i5, b));
                                    linearLayout.addView(vv7Var3, g2i.l(0.25f, 0, ws7.s4));
                                    vv7Var3.setOnScrollListener(l0Var);
                                    if (elbVar != null) {
                                        vv7Var.setValue(elbVar.day);
                                        vv7Var2.setValue(elbVar.month - 1);
                                        if ((elbVar.flags & 1) != 0) {
                                            vv7Var3.setValue(elbVar.year);
                                        } else {
                                            vv7Var3.setValue(i5);
                                        }
                                    } else {
                                        vv7Var.setValue(calendar.get(5));
                                        vv7Var2.setValue(calendar.get(2));
                                        vv7Var3.setValue(i5);
                                    }
                                    yfVar.run();
                                    if (runnable != null) {
                                        FrameLayout frameLayout2 = new FrameLayout(context);
                                        aa6 aa6Var = new aa6(context, null);
                                        aa6Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                        aa6Var.setTextSize(1, 13.0f);
                                        bwe.X(aa6Var, ave.k5, wueVar);
                                        bwe.G(aa6Var, ave.Rc, wueVar);
                                        aa6Var.setGravity(17);
                                        frameLayout2.addView(aa6Var, g2i.e(-2, -2, 17));
                                        vjVar.addView(frameLayout2, g2i.o(-1, -2));
                                        int i6 = zhf.w0;
                                        ze zeVar = new ze(i6, (Object) aa6Var, (byte) 1);
                                        zeVar.run();
                                        ws7.f(i6).h(frameLayout2, ws7.m0, new af2(zeVar, (byte) 2));
                                        uv2.r(i6).D(false);
                                    }
                                    if (z) {
                                        k61 k61Var = new k61(wueVar, context, false);
                                        k61Var.i(rf6.M0(2131751593, null), false, true);
                                        k61Var.setOnClickListener(new ag(vv7Var3, i5, yfVar, b));
                                        vjVar.addView(k61Var, g2i.t(-1, 48, 83, 16, 15, 16, 4));
                                    }
                                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    bwe.X(acVar, ave.Bi, wueVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(pm.o());
                                    acVar.setText(str2);
                                    int M = pm.M(24.0f);
                                    int i7 = ave.xi;
                                    int u0 = ave.u0(i7, wueVar);
                                    int i8 = ave.zi;
                                    int u02 = ave.u0(i8, wueVar);
                                    rq9 h0 = ave.h0(M, M, M, M, u0, u02, u02);
                                    xve M2 = bwe.M(i7);
                                    xve M3 = bwe.M(i8);
                                    acVar.setBackground(h0);
                                    bwe.j(acVar, h0, M2, M3, wueVar);
                                    u8i.b(acVar, 0.02f, 1.2f);
                                    vjVar.addView(acVar, g2i.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                    acVar.setOnClickListener(new bg(vv7Var, vv7Var2, vv7Var3, i5, jt2Var, yjfVar));
                                    if (z2) {
                                        k61 k61Var2 = new k61(wueVar, context, false);
                                        k61Var2.i(rf6.M0(2131753669, null), false, true);
                                        k61Var2.f();
                                        k61Var2.setOnClickListener(new s(jt2Var, yjfVar, (byte) 13));
                                        vjVar.addView(k61Var2, g2i.t(-1, 48, 83, 16, 4, 16, 16));
                                    }
                                    ((sy0) obj).Q = vjVar;
                                    return jt2Var;
                                }

                                public static void l0(Context context, wue wueVar, String str, boolean z, final rjf rjfVar) {
                                    if (pm.G1(context)) {
                                        final byte b = 1;
                                        final bf[] bfVarArr = new bf[1];
                                        final byte b2 = 0;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                                        String M0 = rf6.M0(2131747311, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(str);
                                        textView.setTextSize(1, 14.0f);
                                        int i = ave.d5;
                                        bwe.X(textView, i, wueVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
                                        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i, wueVar)));
                                        xve K = bwe.K(0.06f, i);
                                        textView.setBackground(Z);
                                        bwe.j(textView, Z, K, null, wueVar);
                                        final bh2 bh2Var = new bh2(1, wueVar, context);
                                        bh2Var.setMultiline(true);
                                        bh2Var.getTextView().getLayoutParams().width = -1;
                                        bh2Var.getTextView().setSingleLine(false);
                                        bh2Var.getTextView().setMaxLines(3);
                                        bh2Var.getTextView().setTextSize(1, 16.0f);
                                        bh2Var.e(rf6.M0(z ? 2131752820 : 2131752819, null), "", false, false, false);
                                        bh2Var.setOnClickListener(new dj(bh2Var, b2));
                                        LinearLayout linearLayout = new LinearLayout(context);
                                        linearLayout.setOrientation(1);
                                        linearLayout.addView(textView, g2i.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        linearLayout.addView(bh2Var, g2i.t(-1, -2, 3, 8, 6, 8, 4));
                                        alertDialog$Builder.n(linearLayout);
                                        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                                        alertDialog$Builder.j(rf6.M0(2131747349, null), new te() { // from class: ej
                                            @Override // te
                                            public final void q(bf bfVar2, int i2) {
                                                byte b3 = b2;
                                                bf[] bfVarArr2 = bfVarArr;
                                                bh2 bh2Var2 = bh2Var;
                                                rjf rjfVar2 = rjfVar;
                                                switch (b3) {
                                                    case 0:
                                                        rjfVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                                                        bf bfVar3 = bfVarArr2[0];
                                                        if (bfVar3 != null) {
                                                            bfVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        rjfVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
                                                        bf bfVar4 = bfVarArr2[0];
                                                        if (bfVar4 != null) {
                                                            bfVar4.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), new te() { // from class: ej
                                            @Override // te
                                            public final void q(bf bfVar2, int i2) {
                                                byte b3 = b;
                                                bf[] bfVarArr2 = bfVarArr;
                                                bh2 bh2Var2 = bh2Var;
                                                rjf rjfVar2 = rjfVar;
                                                switch (b3) {
                                                    case 0:
                                                        rjfVar2.a(Boolean.TRUE, Boolean.valueOf(bh2Var2.b()));
                                                        bf bfVar3 = bfVarArr2[0];
                                                        if (bfVar3 != null) {
                                                            bfVar3.dismiss();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        rjfVar2.a(Boolean.FALSE, Boolean.valueOf(bh2Var2.b()));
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
                                /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, te, wue] */
                                /* JADX WARN: Type inference failed for: r5v21 */
                                public static void m(e eVar, s8d s8dVar, Runnable runnable, Runnable runnable2) {
                                    ?? r5;
                                    Context context = eVar.getContext();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    kk kkVar = new kk(context, null, (byte) 0);
                                    ws7.i(kkVar);
                                    bwe.X(kkVar, ave.d5, null);
                                    bwe.G(kkVar, ave.Rc, null);
                                    kkVar.setTextSize(1, 16.0f);
                                    kkVar.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.K = (byte) 6;
                                    alertDialog$Builder.n(frameLayout);
                                    nd0 nd0Var = new nd0((wue) null);
                                    nd0Var.s(pm.M(18.0f));
                                    wf0 wf0Var = new wf0(context);
                                    wf0Var.setRoundRadius(pm.M(20.0f));
                                    frameLayout.addView(wf0Var, g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    kpa kpaVar = new kpa(context);
                                    bwe.W(kpaVar, ave.y8, null);
                                    kpaVar.setTextSize(20);
                                    kpaVar.setTypeface(pm.o());
                                    kpaVar.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    kpaVar.setEllipsizeByGradient(true);
                                    kpaVar.l(s8dVar.first_name, false);
                                    if (s8dVar.scam) {
                                        kpaVar.i(ave.d1);
                                    } else if (s8dVar.fake) {
                                        kpaVar.i(ave.e1);
                                    } else if (s8dVar.verified) {
                                        Drawable e = c50.e(context, R.drawable.verified_area);
                                        int i = ave.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        bwe.x(kpaVar, e, i, null, mode);
                                        Drawable e2 = c50.e(context, R.drawable.verified_check);
                                        bwe.x(kpaVar, e2, ave.u9, null, mode);
                                        kpaVar.i(new in2(e, e2));
                                    }
                                    TextView textView = new TextView(context);
                                    bwe.X(textView, ave.g5, null);
                                    qp8.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new dg(s8dVar, eVar, alertDialog$Builder, (byte) 0));
                                    SpannableString valueOf = SpannableString.valueOf(rf6.M0(2131747936, null).concat("  "));
                                    fn2 fn2Var = new fn2(R.drawable.attach_arrow_right, 0);
                                    fn2Var.n = 1;
                                    fn2Var.c(pm.M(10.0f));
                                    valueOf.setSpan(fn2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = rf6.a0;
                                    frameLayout.addView(kpaVar, g2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                    boolean z2 = rf6.a0;
                                    frameLayout.addView(textView, g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(kkVar, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    if (iif.B(s8dVar)) {
                                        nd0Var.p = 0.8f;
                                        nd0Var.f(12);
                                        r5 = 0;
                                        wf0Var.n(null, null, nd0Var, s8dVar);
                                    } else {
                                        r5 = 0;
                                        nd0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        nd0Var.p(s8dVar);
                                        wf0Var.g(s8dVar, nd0Var);
                                    }
                                    byte b = 0;
                                    alertDialog$Builder.j(rf6.M0(2131744333, r5), new eg(runnable, b));
                                    alertDialog$Builder.g(rf6.M0(2131752532, r5), r5);
                                    eVar.showDialog(bfVar, false, new fg(runnable2, b));
                                    kkVar.setText(pm.S2(rf6.M0(2131752839, r5), -1, 0, new gg(bfVar, context, b), r5));
                                }

                                public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, t11 t11Var, tcd tcdVar, wue wueVar) {
                                    if (pm.G1(context)) {
                                        String scheme = str == null ? null : Uri.parse(str).getScheme();
                                        if (j4h.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                            j4h.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), t11Var, null, false, true, false, false);
                                            return;
                                        }
                                        String d = j4h.d(str, z);
                                        ef2 ef2Var = new ef2(context, str, j, z2, t11Var);
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                                        String M0 = rf6.M0(2131747311, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        TextView textView = new TextView(context);
                                        textView.setText(d);
                                        textView.setTextSize(1, 14.0f);
                                        int i = ave.d5;
                                        bwe.X(textView, i, wueVar);
                                        textView.setGravity(17);
                                        textView.setMaxLines(5);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
                                        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i, wueVar)));
                                        xve K = bwe.K(0.06f, i);
                                        textView.setBackground(Z);
                                        bwe.j(textView, Z, K, null, wueVar);
                                        LinearLayout j2 = dd8.j(context, 1);
                                        j2.addView(textView, g2i.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                        int i2 = e7g.f;
                                        if (tcdVar != null && (tcdVar.site_name != null || tcdVar.title != null || tcdVar.description != null || tcdVar.photo != null || tcdVar.document != null)) {
                                            e7g e7gVar = new e7g(context, wueVar);
                                            e7gVar.setWebPage(tcdVar);
                                            j2.addView(e7gVar, g2i.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                        }
                                        alertDialog$Builder.n(j2);
                                        bfVar.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                                        alertDialog$Builder.j(rf6.M0(2131747349, null), new l0(ef2Var, (byte) 18));
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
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
                                /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, te, wue] */
                                /* JADX WARN: Type inference failed for: r8v9 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void n(e eVar, AtomicBoolean atomicBoolean, s8d s8dVar, Runnable runnable) {
                                    bh2[] bh2VarArr;
                                    bh2 bh2Var;
                                    ?? r8;
                                    if (eVar == null) {
                                        return;
                                    }
                                    Context context = eVar.getContext();
                                    bh2[] bh2VarArr2 = new bh2[1];
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    kk kkVar = new kk(context, null, (byte) 1);
                                    ws7.i(kkVar);
                                    bwe.X(kkVar, ave.d5, null);
                                    bwe.G(kkVar, ave.Rc, null);
                                    kkVar.setTextSize(1, 16.0f);
                                    byte b = 3;
                                    kkVar.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    hj hjVar = new hj(context, bh2VarArr2, b);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.K = (byte) 6;
                                    alertDialog$Builder.n(hjVar);
                                    nd0 nd0Var = new nd0((wue) null);
                                    nd0Var.s(pm.M(18.0f));
                                    wf0 wf0Var = new wf0(context);
                                    wf0Var.setRoundRadius(pm.M(20.0f));
                                    hjVar.addView(wf0Var, g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    kpa kpaVar = new kpa(context);
                                    bwe.W(kpaVar, ave.y8, null);
                                    kpaVar.setTextSize(20);
                                    kpaVar.setTypeface(pm.o());
                                    kpaVar.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    kpaVar.setEllipsizeByGradient(true);
                                    kpaVar.l(s8dVar.first_name, false);
                                    if (s8dVar.scam) {
                                        kpaVar.i(ave.d1);
                                    } else if (s8dVar.fake) {
                                        kpaVar.i(ave.e1);
                                    } else if (s8dVar.verified) {
                                        Drawable e = c50.e(context, R.drawable.verified_area);
                                        int i = ave.t9;
                                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                        bwe.x(kpaVar, e, i, null, mode);
                                        Drawable e2 = c50.e(context, R.drawable.verified_check);
                                        bh2VarArr = bh2VarArr2;
                                        bwe.x(kpaVar, e2, ave.u9, null, mode);
                                        kpaVar.i(new in2(e, e2));
                                        TextView textView = new TextView(context);
                                        bwe.X(textView, ave.g5, null);
                                        byte b2 = 1;
                                        qp8.x(textView, 1, 14.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((!rf6.a0 ? 5 : 3) | 16);
                                        textView.setEllipsize(TextUtils.TruncateAt.END);
                                        textView.setOnClickListener(new dg(s8dVar, eVar, alertDialog$Builder, b2));
                                        SpannableString valueOf = SpannableString.valueOf(rf6.M0(2131747936, null).concat("  "));
                                        fn2 fn2Var = new fn2(R.drawable.attach_arrow_right, 0);
                                        fn2Var.n = 1;
                                        fn2Var.c(pm.M(10.0f));
                                        valueOf.setSpan(fn2Var, valueOf.length() - 1, valueOf.length(), 33);
                                        textView.setText(valueOf);
                                        boolean z = rf6.a0;
                                        hjVar.addView(kpaVar, g2i.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                        boolean z2 = rf6.a0;
                                        hjVar.addView(textView, g2i.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                        hjVar.addView(kkVar, g2i.d(-2, -2.0f, (!rf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                        atomicBoolean.set(true);
                                        bh2Var = new bh2(1, eVar.getResourceProvider(), context);
                                        bh2VarArr[0] = bh2Var;
                                        if (!bh2Var.L) {
                                            wf1 wf1Var = bh2Var.c;
                                            wf1Var.setLines(3);
                                            wf1Var.setMaxLines(3);
                                            wf1Var.setSingleLine(false);
                                        }
                                        bh2VarArr[0].setBackgroundDrawable(ave.L0(false));
                                        bh2VarArr[0].e(pm.X2(rf6.a0(null, null, 2131747312, iif.r(s8dVar))), "", true, false, false);
                                        bh2VarArr[0].setPadding(!rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, !rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                        bh2VarArr[0].c(true, false);
                                        hjVar.addView(bh2VarArr[0], g2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        bh2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                        if (iif.B(s8dVar)) {
                                            r8 = 0;
                                            nd0Var.p = 1.0f;
                                            eVar.getCurrentAccount();
                                            nd0Var.p(s8dVar);
                                            wf0Var.g(s8dVar, nd0Var);
                                        } else {
                                            nd0Var.p = 0.8f;
                                            nd0Var.f(12);
                                            r8 = 0;
                                            wf0Var.n(null, null, nd0Var, s8dVar);
                                        }
                                        byte b3 = 1;
                                        alertDialog$Builder.j(rf6.M0(2131744333, r8), new eg(runnable, b3));
                                        alertDialog$Builder.g(rf6.M0(2131752532, r8), r8);
                                        eVar.showDialog(bfVar);
                                        kkVar.setText(pm.S2(rf6.M0(2131752839, r8), -1, 0, new gg(bfVar, context, b3), r8));
                                    }
                                    bh2VarArr = bh2VarArr2;
                                    TextView textView2 = new TextView(context);
                                    bwe.X(textView2, ave.g5, null);
                                    byte b22 = 1;
                                    qp8.x(textView2, 1, 14.0f, 1, 1);
                                    textView2.setSingleLine(true);
                                    textView2.setGravity((!rf6.a0 ? 5 : 3) | 16);
                                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                                    textView2.setOnClickListener(new dg(s8dVar, eVar, alertDialog$Builder, b22));
                                    SpannableString valueOf2 = SpannableString.valueOf(rf6.M0(2131747936, null).concat("  "));
                                    fn2 fn2Var2 = new fn2(R.drawable.attach_arrow_right, 0);
                                    fn2Var2.n = 1;
                                    fn2Var2.c(pm.M(10.0f));
                                    valueOf2.setSpan(fn2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                    textView2.setText(valueOf2);
                                    boolean z3 = rf6.a0;
                                    hjVar.addView(kpaVar, g2i.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                    boolean z22 = rf6.a0;
                                    hjVar.addView(textView2, g2i.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                    hjVar.addView(kkVar, g2i.d(-2, -2.0f, (!rf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    bh2Var = new bh2(1, eVar.getResourceProvider(), context);
                                    bh2VarArr[0] = bh2Var;
                                    if (!bh2Var.L) {
                                    }
                                    bh2VarArr[0].setBackgroundDrawable(ave.L0(false));
                                    bh2VarArr[0].e(pm.X2(rf6.a0(null, null, 2131747312, iif.r(s8dVar))), "", true, false, false);
                                    bh2VarArr[0].setPadding(!rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, !rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                    bh2VarArr[0].c(true, false);
                                    hjVar.addView(bh2VarArr[0], g2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    bh2VarArr[0].setOnClickListener(new j1(atomicBoolean, (byte) 10));
                                    if (iif.B(s8dVar)) {
                                    }
                                    byte b32 = 1;
                                    alertDialog$Builder.j(rf6.M0(2131744333, r8), new eg(runnable, b32));
                                    alertDialog$Builder.g(rf6.M0(2131752532, r8), r8);
                                    eVar.showDialog(bfVar);
                                    kkVar.setText(pm.S2(rf6.M0(2131752839, r8), -1, 0, new gg(bfVar, context, b32), r8));
                                }

                                public static void n0(e eVar, String str, boolean z, boolean z2) {
                                    o0(eVar, str, z, true, z2, false, null, null, null);
                                }

                                public static jt2 o(Activity activity, pi7 pi7Var, wue wueVar) {
                                    if (activity == null) {
                                        return null;
                                    }
                                    jt2 jt2Var = new jt2(activity, wueVar);
                                    Object obj = jt2Var.b;
                                    ((sy0) obj).x0 = false;
                                    vv7 vv7Var = new vv7(activity, wueVar);
                                    vv7Var.setTextOffset(pm.M(10.0f));
                                    vv7Var.setItemCount(5);
                                    vv7 vv7Var2 = new vv7(activity, wueVar);
                                    vv7Var2.setItemCount(5);
                                    vv7Var2.setTextOffset(-pm.M(10.0f));
                                    vv7 vv7Var3 = new vv7(activity, wueVar);
                                    vv7Var3.setItemCount(5);
                                    vv7Var3.setTextOffset(-pm.M(24.0f));
                                    vj vjVar = new vj(activity, vv7Var, vv7Var2, vv7Var3, (byte) 1);
                                    vjVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(activity);
                                    vjVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(activity);
                                    textView.setText(rf6.M0(2131752055, null));
                                    of4.x(textView, ave.d5, wueVar, 1, 20.0f);
                                    frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 10));
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    vjVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    System.currentTimeMillis();
                                    ac acVar = new ac(activity, (byte) 11);
                                    linearLayout.addView(vv7Var, g2i.l(0.25f, 0, ws7.s4));
                                    vv7Var.setMinValue(1);
                                    vv7Var.setMaxValue(31);
                                    vv7Var.setWrapSelectorWheel(false);
                                    vv7Var.setFormatter(new uh((byte) 12));
                                    kh khVar = new kh(vv7Var, vv7Var2, vv7Var3, (byte) 2);
                                    vv7Var.setOnValueChangedListener(khVar);
                                    vv7Var2.setMinValue(0);
                                    vv7Var2.setMaxValue(11);
                                    vv7Var2.setWrapSelectorWheel(false);
                                    linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, ws7.s4));
                                    vv7Var2.setFormatter(new uh((byte) 13));
                                    vv7Var2.setOnValueChangedListener(khVar);
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(1375315200000L);
                                    int i = calendar.get(1);
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i2 = calendar.get(1);
                                    vv7Var3.setMinValue(i);
                                    vv7Var3.setMaxValue(i2);
                                    vv7Var3.setWrapSelectorWheel(false);
                                    vv7Var3.setFormatter(new uh((byte) 14));
                                    linearLayout.addView(vv7Var3, g2i.l(0.25f, 0, ws7.s4));
                                    vv7Var3.setOnValueChangedListener(khVar);
                                    vv7Var.setValue(31);
                                    vv7Var2.setValue(12);
                                    vv7Var3.setValue(i2);
                                    b(vv7Var, vv7Var2, vv7Var3);
                                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    bwe.X(acVar, ave.Bi, wueVar);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(pm.o());
                                    acVar.setText(rf6.M0(2131748707, null));
                                    int M = pm.M(8.0f);
                                    int i3 = ave.xi;
                                    int u0 = ave.u0(i3, wueVar);
                                    int i4 = ave.zi;
                                    int u02 = ave.u0(i4, wueVar);
                                    rq9 h0 = ave.h0(M, M, M, M, u0, u02, u02);
                                    xve M2 = bwe.M(i3);
                                    xve M3 = bwe.M(i4);
                                    acVar.setBackground(h0);
                                    bwe.j(acVar, h0, M2, M3, wueVar);
                                    vjVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new qh(vv7Var, vv7Var2, vv7Var3, calendar, pi7Var, jt2Var, (byte) 2));
                                    ((sy0) obj).Q = vjVar;
                                    return jt2Var;
                                }

                                public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, t11 t11Var, tcd tcdVar, wue wueVar) {
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof wu1 ? ((wu1) eVar).E8 : 0L, t11Var, tcdVar, wueVar);
                                }

                                public static void p(e eVar, s8d s8dVar, boolean z) {
                                    String M0;
                                    String a0;
                                    if (eVar.getParentActivity() == null || s8dVar == null || iif.z(s8dVar) || zhf.h(eVar.getCurrentAccount()).e() == s8dVar.id) {
                                        return;
                                    }
                                    eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                    byte b = 0;
                                    if (z) {
                                        M0 = rf6.M0(2131743022, null);
                                        a0 = rf6.a0("VideoCallAlert", null, 2131743023, iif.r(s8dVar));
                                    } else {
                                        M0 = rf6.M0(2131752574, null);
                                        a0 = rf6.a0("CallAlert", null, 2131752575, iif.r(s8dVar));
                                    }
                                    ac acVar = new ac(parentActivity, (byte) 3);
                                    ws7.i(acVar);
                                    bwe.X(acVar, ave.d5, null);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    acVar.setText(pm.X2(a0));
                                    nd0 nd0Var = new nd0((wue) null);
                                    nd0Var.s(pm.M(12.0f));
                                    nd0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    nd0Var.p(s8dVar);
                                    wf0 wf0Var = new wf0(parentActivity);
                                    wf0Var.setRoundRadius(pm.M(20.0f));
                                    wf0Var.g(s8dVar, nd0Var);
                                    frameLayout.addView(wf0Var, g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    TextView textView = new TextView(parentActivity);
                                    of4.x(textView, ave.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setText(M0);
                                    boolean z2 = rf6.a0;
                                    frameLayout.addView(textView, g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                    frameLayout.addView(acVar, g2i.d(-2, -2.0f, (rf6.a0 ? (byte) 5 : (byte) 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                    alertDialog$Builder.n(frameLayout);
                                    alertDialog$Builder.j(rf6.M0(2131752577, null), new li(eVar, s8dVar, z, b));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    eVar.showDialog(alertDialog$Builder.a);
                                }

                                public static void p0(Activity activity, int i, Runnable runnable, boolean z, wue wueVar) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = gg7.w1(i).l3;
                                    if ((i2 & 1) != 0) {
                                        c50.t(null, 2131748292, arrayList, 0, arrayList2);
                                    }
                                    if ((i2 & 2) != 0) {
                                        c50.t(null, 2131748294, arrayList, 1, arrayList2);
                                    }
                                    if ((i2 & 4) != 0) {
                                        c50.t(null, 2131748290, arrayList, 3, arrayList2);
                                    }
                                    arrayList.add(rf6.M0(2131748293, null));
                                    byte b = 2;
                                    arrayList2.add(2);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
                                    alertDialog$Builder.a.V = rf6.M0(2131748291, null);
                                    LinearLayout linearLayout = new LinearLayout(activity);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        i79 i79Var = new i79(activity, wueVar);
                                        i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                                        i79Var.setTag(Integer.valueOf(i3));
                                        a(i79Var, ave.a7, ave.y5, null);
                                        i79Var.b((CharSequence) arrayList.get(i3), oia.j0 == ((Integer) arrayList2.get(i3)).intValue());
                                        int i4 = ave.c6;
                                        rq9 d0 = ave.d0(ave.v0(null, i4, false), 2, -1);
                                        xve M = bwe.M(i4);
                                        i79Var.setBackground(d0);
                                        bwe.j(i79Var, d0, null, M, null);
                                        linearLayout.addView(i79Var);
                                        i79Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, b));
                                    }
                                    if (!z) {
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    }
                                    bf o = alertDialog$Builder.o();
                                    if (z) {
                                        o.setCanceledOnTouchOutside(false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:39:0x017d, code lost:
                                
                                    if (gd2.p0(r34) == false) goto L60;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:40:0x0195, code lost:
                                
                                    r8 = new bh2(1, r37, r6);
                                    r11[0] = r8;
                                    r8.setBackgroundDrawable(ave.L0(false));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x01a5, code lost:
                                
                                    if (r34 == null) goto L63;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x01a7, code lost:
                                
                                    r11[0].e(rf6.M0(2131751447, null), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x01da, code lost:
                                
                                    r2 = r11[0];
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x01e0, code lost:
                                
                                    if (rf6.a0 == false) goto L67;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01e2, code lost:
                                
                                    r4 = pm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x01ed, code lost:
                                
                                    if (rf6.a0 == false) goto L72;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01ef, code lost:
                                
                                    r5 = pm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fa, code lost:
                                
                                    r2.setPadding(r4, 0, r5, 0);
                                    r14.addView(r11[0], g2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    r11[0].c(false, false);
                                    r11[0].setOnClickListener(new nf(r1, 3));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:64:0x01f5, code lost:
                                
                                    r5 = pm.M(16.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:65:0x01e7, code lost:
                                
                                    r4 = pm.M(8.0f);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:66:0x01bc, code lost:
                                
                                    r11[0].e(rf6.a0("DeleteMessagesOptionAlso", null, 2131751448, iif.k(r33, true)), "", false, false, false);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:74:0x0193, code lost:
                                
                                    if (gd2.p0(r34) == false) goto L60;
                                 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void q(e eVar, int i, s8d s8dVar, iqb iqbVar, boolean z, ni7 ni7Var, wue wueVar) {
                                    boolean z2;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (s8dVar == null && iqbVar == null) {
                                        return;
                                    }
                                    int currentAccount = eVar.getCurrentAccount();
                                    Activity parentActivity = eVar.getParentActivity();
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, parentActivity);
                                    long e = zhf.h(currentAccount).e();
                                    bh2[] bh2VarArr = new bh2[1];
                                    byte b = 2;
                                    ac acVar = new ac(parentActivity, b);
                                    ws7.i(acVar);
                                    bwe.X(acVar, ave.d5, null);
                                    acVar.setTextSize(1, 16.0f);
                                    acVar.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    hj hjVar = new hj(parentActivity, bh2VarArr, b);
                                    alertDialog$Builder.n(hjVar);
                                    TextView textView = new TextView(parentActivity);
                                    of4.x(textView, ave.y8, null, 1, 20.0f);
                                    textView.setLines(1);
                                    textView.setMaxLines(1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    hjVar.addView(textView, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                    hjVar.addView(acVar, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                    if (i == -1) {
                                        textView.setText(rf6.a0("ClearHistory", null, 2131752012, new Object[0]));
                                        if (s8dVar != null) {
                                            acVar.setText(pm.X2(rf6.a0("AreYouSureClearHistoryWithUser", null, 2131754060, iif.r(s8dVar))));
                                        } else if (z) {
                                            if (gd2.V(iqbVar)) {
                                                acVar.setText(pm.X2(rf6.a0("AreYouSureClearHistoryWithChannel", null, 2131754063, iqbVar.title)));
                                                z2 = false;
                                            } else {
                                                acVar.setText(pm.X2(rf6.a0("AreYouSureClearHistoryWithChat", null, 2131754062, iqbVar.title)));
                                            }
                                        } else if (iqbVar.megagroup) {
                                            acVar.setText(rf6.M0(2131754065, null));
                                        } else {
                                            acVar.setText(rf6.M0(2131754067, null));
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        textView.setText(rf6.G(i, "DeleteDays", new Object[0]));
                                        acVar.setText(rf6.M0(2131751458, null));
                                    }
                                    boolean[] zArr = new boolean[1];
                                    zArr[z2 ? 1 : 0] = z2;
                                    if (iqbVar != null && z && gd2.t0(iqbVar)) {
                                        zArr[z2 ? 1 : 0] = true;
                                    }
                                    if (s8dVar != null) {
                                        long j = s8dVar.id;
                                        if (j != e) {
                                            if (j != 489000) {
                                            }
                                        }
                                    }
                                    if (iqbVar != null) {
                                        if (z) {
                                            if (!gd2.t0(iqbVar)) {
                                                if (!gd2.V(iqbVar)) {
                                                }
                                            }
                                        }
                                    }
                                    CharSequence M0 = rf6.M0(2131751521, null);
                                    if (iqbVar != null && z && gd2.t0(iqbVar) && !gd2.V(iqbVar)) {
                                        M0 = rf6.M0(2131752014, null);
                                    }
                                    alertDialog$Builder.j(M0, new n(ni7Var, zArr, (byte) 7));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    bf bfVar = alertDialog$Builder.a;
                                    eVar.showDialog(bfVar);
                                    TextView textView2 = (TextView) bfVar.d(-1);
                                    if (textView2 != null) {
                                        bwe.X(textView2, ave.k7, null);
                                    }
                                }

                                public static void q0(int i, wue wueVar, e eVar) {
                                    if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, eVar.getParentActivity());
                                    String M0 = rf6.M0(2131743329, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    if (i == 1) {
                                        bfVar.X = rf6.M0(2131751010, null);
                                    } else if (i == 2) {
                                        bfVar.X = rf6.M0(2131751022, null);
                                    } else if (i == 3) {
                                        bfVar.X = rf6.M0(2131751016, null);
                                    } else if (i == 4) {
                                        bfVar.X = rf6.M0(2131751009, null);
                                    } else if (i == 5) {
                                        bfVar.X = rf6.M0(2131751021, null);
                                    } else if (i == 6) {
                                        bfVar.X = rf6.M0(2131751015, null);
                                    } else if (i == 7) {
                                        bfVar.X = rf6.M0(2131751013, null);
                                    } else if (i == 8) {
                                        bfVar.X = rf6.M0(2131751014, null);
                                    } else if (i == 9) {
                                        bfVar.X = rf6.M0(2131751005, null);
                                    } else if (i == 10) {
                                        bfVar.X = rf6.M0(2131751017, null);
                                    } else if (i == 11) {
                                        bfVar.X = rf6.M0(2131751006, null);
                                    } else if (i == 12) {
                                        bfVar.X = rf6.M0(2131751018, null);
                                    } else if (i == 13) {
                                        bfVar.X = rf6.M0(2131751003, null);
                                    } else if (i == 14) {
                                        bfVar.X = rf6.M0(2131751004, null);
                                    } else if (i == 15) {
                                        bfVar.X = rf6.M0(2131751011, null);
                                    } else if (i == 16) {
                                        bfVar.X = rf6.M0(2131751012, null);
                                    } else if (i == 17) {
                                        bfVar.X = rf6.M0(2131751023, null);
                                    } else if (i == 18) {
                                        bfVar.X = rf6.M0(2131751024, null);
                                    } else if (i == 19) {
                                        bfVar.X = rf6.M0(2131751019, null);
                                    } else if (i == 20) {
                                        bfVar.X = rf6.M0(2131751020, null);
                                    } else if (i == 21) {
                                        bfVar.X = rf6.M0(2131751007, null);
                                    } else if (i == 22) {
                                        bfVar.X = rf6.M0(2131751008, null);
                                    }
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    eVar.showDialog(bfVar, true, null);
                                }

                                public static void r(e eVar, boolean z, iqb iqbVar, s8d s8dVar, boolean z2, boolean z3, boolean z4, boolean z5, ni7 ni7Var) {
                                    s(eVar, z, false, iqbVar, s8dVar, z2, z3, z4, z5, ni7Var, eVar != null ? eVar.getResourceProvider() : null);
                                }

                                public static bf r0(e eVar, String str, String str2, wue wueVar) {
                                    if (eVar == null) {
                                        eVar = LaunchActivity.T();
                                    }
                                    if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                        return null;
                                    }
                                    bf bfVar = L(eVar.getParentActivity(), str, str2, null, null, wueVar).a;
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
                                public static void s(final e eVar, final boolean z, final boolean z2, final iqb iqbVar, final s8d s8dVar, final boolean z3, final boolean z4, boolean z5, final boolean z6, final ni7 ni7Var, final wue wueVar) {
                                    long j;
                                    boolean z7;
                                    nd0 nd0Var;
                                    iqb iqbVar2;
                                    bh2[] bh2VarArr;
                                    ac acVar;
                                    ArrayList arrayList;
                                    bf bfVar;
                                    nd0 nd0Var2;
                                    float f;
                                    float f2;
                                    boolean z8;
                                    nd0 nd0Var3;
                                    boolean z9;
                                    boolean z10;
                                    String str;
                                    CharSequence M0;
                                    TextView textView;
                                    if (eVar == null || eVar.getParentActivity() == null) {
                                        return;
                                    }
                                    if (iqbVar == null && s8dVar == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    final Activity parentActivity = eVar.getParentActivity();
                                    byte b = 0;
                                    final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, parentActivity);
                                    long e = zhf.h(currentAccount).e();
                                    bh2[] bh2VarArr2 = new bh2[1];
                                    ac acVar2 = new ac(parentActivity, (byte) 1);
                                    ws7.i(acVar2);
                                    bwe.X(acVar2, ave.d5, null);
                                    acVar2.setTextSize(1, 16.0f);
                                    acVar2.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    if (!z6 && gd2.T(iqbVar) && gd2.t0(iqbVar)) {
                                        j = e;
                                        z7 = true;
                                    } else {
                                        j = e;
                                        z7 = false;
                                    }
                                    hj hjVar = new hj(parentActivity, bh2VarArr2, b);
                                    bf bfVar2 = alertDialog$Builder.a;
                                    bfVar2.K = (byte) 6;
                                    alertDialog$Builder.n(hjVar);
                                    nd0 nd0Var4 = new nd0((wue) null);
                                    nd0Var4.s(pm.M(18.0f));
                                    wf0 wf0Var = new wf0(parentActivity);
                                    wf0Var.setRoundRadius(pm.M(15.0f));
                                    hjVar.addView(wf0Var, g2i.d(30, 30.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                    xo xoVar = new xo(parentActivity, false, false, false);
                                    bwe.U(xoVar, ave.y8, null);
                                    xoVar.setTextSize(pm.M(20.0f));
                                    xoVar.setTypeface(pm.o());
                                    xoVar.setGravity((rf6.a0 ? 5 : 3) | 16);
                                    xoVar.setEllipsizeByGradient(true);
                                    final boolean z11 = z7;
                                    if (z) {
                                        if (z7) {
                                            xoVar.setText(rf6.M0(2131752011, null));
                                        } else {
                                            xoVar.setText(rf6.M0(2131752012, null));
                                        }
                                    } else if (iqbVar == null) {
                                        xoVar.setText(rf6.M0(2131751476, null));
                                    } else if (gd2.Y(iqbVar)) {
                                        xoVar.setText(rf6.M0(2131751857, null));
                                    } else if (!gd2.T(iqbVar)) {
                                        xoVar.setText(rf6.M0(2131748627, null));
                                    } else if (iqbVar.monoforum) {
                                        xoVar.setText(rf6.M0(2131748631, null));
                                    } else if (iqbVar.megagroup) {
                                        xoVar.setText(rf6.M0(2131748627, null));
                                    } else {
                                        xoVar.setText(rf6.M0(2131748640, null));
                                    }
                                    boolean z12 = rf6.a0;
                                    hjVar.addView(xoVar, g2i.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                    hjVar.addView(acVar2, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                    if (gd2.p0(iqbVar)) {
                                        nd0Var = nd0Var4;
                                        iqbVar2 = eVar.getMessagesController().y1(iqbVar.id);
                                    } else {
                                        nd0Var = nd0Var4;
                                        iqbVar2 = null;
                                    }
                                    boolean z13 = !z3 && s8dVar != null && (s8dVar != null && !s8dVar.bot && (s8dVar.id > j ? 1 : (s8dVar.id == j ? 0 : -1)) != 0 && gg7.w1(currentAccount).a3) && (s8dVar != null ? gg7.w1(currentAccount).Z2 : gg7.w1(currentAccount).Y2) == Integer.MAX_VALUE;
                                    final boolean[] zArr = new boolean[1];
                                    if (s8dVar != null) {
                                        bh2VarArr = bh2VarArr2;
                                        acVar = acVar2;
                                        arrayList = (ArrayList) gg7.w1(currentAccount).X.f(s8dVar.id);
                                    } else {
                                        bh2VarArr = bh2VarArr2;
                                        acVar = acVar2;
                                        arrayList = null;
                                    }
                                    boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((z77) arrayList.get(0)).k == null || (!(((z77) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((z77) arrayList.get(0)).k.action instanceof hbc))) ? false : true;
                                    if (s8dVar != null) {
                                        f = 10.0f;
                                        if (s8dVar.bot) {
                                            nd0Var2 = nd0Var;
                                            f2 = 8.0f;
                                            if (s8dVar.id != 489000) {
                                                bh2 bh2Var = new bh2(1, wueVar, parentActivity);
                                                bh2VarArr[0] = bh2Var;
                                                bh2Var.setBackground(ave.L0(false));
                                                bh2VarArr[0].e(rf6.M0(2131753648, null), "", false, false, false);
                                                bfVar = bfVar2;
                                                bh2VarArr[0].setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), pm.M(10.0f), rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), pm.M(10.0f));
                                                bh2 bh2Var2 = bh2VarArr[0];
                                                zArr[0] = true;
                                                bh2Var2.c(true, false);
                                                bh2VarArr[0].setMultiline(true);
                                                hjVar.addView(bh2VarArr[0], g2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                                bh2VarArr[0].setOnClickListener(new nf(zArr, (byte) 2));
                                                nd0Var3 = nd0Var2;
                                                z9 = false;
                                                if (s8dVar == null) {
                                                    nd0 nd0Var5 = nd0Var3;
                                                    if (iif.B(s8dVar)) {
                                                        nd0Var5.p = 0.6f;
                                                        nd0Var5.f(12);
                                                        wf0Var.n(null, null, nd0Var5, s8dVar);
                                                    } else if (s8dVar.id == j) {
                                                        nd0Var5.p = 0.6f;
                                                        nd0Var5.f(1);
                                                        wf0Var.n(null, null, nd0Var5, s8dVar);
                                                    } else {
                                                        nd0Var5.p = 1.0f;
                                                        eVar.getCurrentAccount();
                                                        nd0Var5.p(s8dVar);
                                                        wf0Var.g(s8dVar, nd0Var5);
                                                    }
                                                } else {
                                                    nd0 nd0Var6 = nd0Var3;
                                                    eVar.getCurrentAccount();
                                                    nd0Var6.o(iqbVar2 != null ? iqbVar2 : iqbVar);
                                                    wf0Var.g(iqbVar2 != null ? iqbVar2 : iqbVar, nd0Var6);
                                                }
                                                if (z2) {
                                                    ac acVar3 = acVar;
                                                    if (!z) {
                                                        str = null;
                                                        if (s8dVar != null) {
                                                            if (z3) {
                                                                acVar3.setText(pm.X2(rf6.a0(null, null, 2131754040, iif.r(s8dVar))));
                                                            } else if (s8dVar.id == j) {
                                                                acVar3.setText(pm.X2(rf6.M0(2131754043, null)));
                                                                str = null;
                                                            } else if (!s8dVar.bot || s8dVar.support) {
                                                                str = null;
                                                                acVar3.setText(pm.X2(rf6.a0(null, null, 2131754039, iif.r(s8dVar))));
                                                            } else {
                                                                str = null;
                                                                acVar3.setText(pm.X2(rf6.a0(null, null, 2131754041, iif.r(s8dVar))));
                                                            }
                                                        } else if (gd2.T(iqbVar)) {
                                                            String a0 = iqbVar2 != null ? rf6.a0(null, null, 2131747947, iqbVar2.title) : iqbVar.title;
                                                            if (iqbVar.megagroup) {
                                                                acVar3.setText(pm.X2(rf6.a0(null, null, 2131748249, a0)));
                                                            } else {
                                                                acVar3.setText(pm.X2(rf6.a0(null, null, 2131752320, a0)));
                                                            }
                                                        } else {
                                                            acVar3.setText(pm.X2(rf6.a0(null, null, 2131754057, iqbVar.title)));
                                                        }
                                                    } else if (s8dVar == null) {
                                                        String a02 = iqbVar2 != null ? rf6.a0(null, null, 2131747947, iqbVar2.title) : iqbVar.title;
                                                        if (!gd2.T(iqbVar) || (iqbVar.megagroup && !gd2.t0(iqbVar))) {
                                                            str = null;
                                                            acVar3.setText(pm.X2(rf6.a0(null, null, 2131754062, a02)));
                                                        } else if (iqbVar.megagroup) {
                                                            str = null;
                                                            acVar3.setText(rf6.M0(2131754065, null));
                                                        } else {
                                                            str = null;
                                                            acVar3.setText(rf6.M0(2131754067, null));
                                                        }
                                                    } else if (z3) {
                                                        str = null;
                                                        acVar3.setText(pm.X2(rf6.a0(null, null, 2131754061, iif.r(s8dVar))));
                                                    } else {
                                                        str = null;
                                                        if (s8dVar.id == j) {
                                                            acVar3.setText(pm.X2(rf6.M0(2131754064, null)));
                                                        } else {
                                                            acVar3.setText(pm.X2(rf6.a0(null, null, 2131754060, iif.r(s8dVar))));
                                                        }
                                                    }
                                                } else if (iif.D(s8dVar)) {
                                                    str = null;
                                                    acVar.setText(pm.X2(rf6.M0(2131751504, null)));
                                                } else {
                                                    ac acVar4 = acVar;
                                                    str = null;
                                                    if (iqbVar == null || !gd2.V(iqbVar)) {
                                                        acVar4.setText(pm.X2(rf6.M0(2131751508, null)));
                                                        str = null;
                                                    } else {
                                                        acVar4.setText(pm.X2(rf6.M0(2131751507, null)));
                                                    }
                                                }
                                                if (!z2) {
                                                    M0 = rf6.M0(2131751513, str);
                                                } else if (z) {
                                                    M0 = z11 ? rf6.M0(2131752011, str) : rf6.M0(2131752013, str);
                                                } else if (z9 && zArr[0]) {
                                                    M0 = rf6.M0(gd2.V(iqbVar) ? 2131752355 : 2131751453, str);
                                                } else {
                                                    M0 = gd2.T(iqbVar) ? iqbVar.monoforum ? rf6.M0(2131748631, str) : iqbVar.megagroup ? rf6.M0(2131748626, str) : rf6.M0(2131748638, str) : rf6.M0(2131751476, str);
                                                }
                                                bf bfVar3 = bfVar;
                                                alertDialog$Builder.j(M0, new te() { // from class: hi
                                                    @Override // te
                                                    public final void q(bf bfVar4, int i) {
                                                        boolean z15 = z11;
                                                        boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final ni7 ni7Var2 = ni7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final s8d s8dVar2 = s8dVar;
                                                            boolean D = iif.D(s8dVar2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final iqb iqbVar3 = iqbVar;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final wue wueVar2 = wueVar;
                                                            if (D) {
                                                                sk.s(eVar2, z18, true, iqbVar3, s8dVar2, false, z19, zArr2[0], z20, ni7Var2, wueVar2);
                                                                return;
                                                            }
                                                            if (s8dVar2 != null && zArr2[0]) {
                                                                wi7 c0 = wi7.c0(eVar2.getCurrentAccount());
                                                                c0.a.b(new xh7(c0, s8dVar2.id, new pi7() { // from class: fj
                                                                    @Override // pi7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        ni7 ni7Var3 = ni7Var2;
                                                                        if (i2 < 50) {
                                                                            ni7Var3.s(zArr3[0]);
                                                                        } else {
                                                                            sk.s(e.this, z18, true, iqbVar3, s8dVar2, false, z19, zArr3[0], z20, ni7Var3, wueVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (gd2.T(iqbVar3) && iqbVar3.creator && !zArr2[0]) {
                                                                t11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                qae qaeVar = new qae();
                                                                qaeVar.peer = gg7.o1(iqbVar3);
                                                                int i2 = currentAccount;
                                                                ConnectionsManager.getInstance(i2).sendRequestTyped(qaeVar, new mc((byte) 0), new gj(h, ni7Var2, z16, zArr2, eVar2, iqbVar3, parentActivity, i2, wueVar2));
                                                                return;
                                                            }
                                                            ni7Var2 = ni7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        ni7Var2.s(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                                eVar.showDialog(bfVar3);
                                                textView = (TextView) bfVar3.d(-1);
                                                if (textView == null) {
                                                    bwe.X(textView, ave.k7, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            bfVar = bfVar2;
                                            if (!z2 || (((!z3 || z) && !z13) || iif.z(s8dVar) || z14)) {
                                                z8 = (z4 || z || iqbVar == null || !iqbVar.creator) ? false : true;
                                                if (!z8) {
                                                    nd0Var3 = nd0Var2;
                                                    z9 = z8;
                                                    if (s8dVar == null) {
                                                    }
                                                    if (z2) {
                                                    }
                                                    if (!z2) {
                                                    }
                                                    bf bfVar32 = bfVar;
                                                    alertDialog$Builder.j(M0, new te() { // from class: hi
                                                        @Override // te
                                                        public final void q(bf bfVar4, int i) {
                                                            boolean z15 = z11;
                                                            boolean z16 = z2;
                                                            final boolean[] zArr2 = zArr;
                                                            final ni7 ni7Var2 = ni7Var;
                                                            boolean z17 = true;
                                                            if (!z15 && !z16 && !z3) {
                                                                final s8d s8dVar2 = s8dVar;
                                                                boolean D = iif.D(s8dVar2);
                                                                final e eVar2 = eVar;
                                                                final boolean z18 = z;
                                                                final iqb iqbVar3 = iqbVar;
                                                                final boolean z19 = z4;
                                                                final boolean z20 = z6;
                                                                final wue wueVar2 = wueVar;
                                                                if (D) {
                                                                    sk.s(eVar2, z18, true, iqbVar3, s8dVar2, false, z19, zArr2[0], z20, ni7Var2, wueVar2);
                                                                    return;
                                                                }
                                                                if (s8dVar2 != null && zArr2[0]) {
                                                                    wi7 c0 = wi7.c0(eVar2.getCurrentAccount());
                                                                    c0.a.b(new xh7(c0, s8dVar2.id, new pi7() { // from class: fj
                                                                        @Override // pi7
                                                                        public final void a(int i2) {
                                                                            boolean[] zArr3 = zArr2;
                                                                            ni7 ni7Var3 = ni7Var2;
                                                                            if (i2 < 50) {
                                                                                ni7Var3.s(zArr3[0]);
                                                                            } else {
                                                                                sk.s(e.this, z18, true, iqbVar3, s8dVar2, false, z19, zArr3[0], z20, ni7Var3, wueVar2);
                                                                            }
                                                                        }
                                                                    }, (byte) 0));
                                                                    return;
                                                                }
                                                                if (gd2.T(iqbVar3) && iqbVar3.creator && !zArr2[0]) {
                                                                    t11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                    h.d();
                                                                    qae qaeVar = new qae();
                                                                    qaeVar.peer = gg7.o1(iqbVar3);
                                                                    int i2 = currentAccount;
                                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(qaeVar, new mc((byte) 0), new gj(h, ni7Var2, z16, zArr2, eVar2, iqbVar3, parentActivity, i2, wueVar2));
                                                                    return;
                                                                }
                                                                ni7Var2 = ni7Var2;
                                                            }
                                                            if (!z16 && !zArr2[0]) {
                                                                z17 = false;
                                                            }
                                                            ni7Var2.s(z17);
                                                        }
                                                    });
                                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                                    eVar.showDialog(bfVar32);
                                                    textView = (TextView) bfVar32.d(-1);
                                                    if (textView == null) {
                                                    }
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            bh2 bh2Var3 = new bh2(1, wueVar, parentActivity);
                                            bh2VarArr[0] = bh2Var3;
                                            bh2Var3.setBackground(ave.L0(false));
                                            if (!z8) {
                                                if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                                                    bh2VarArr[0].e(rf6.M0(2131751459, null), "", false, false, false);
                                                } else {
                                                    bh2VarArr[0].e(rf6.M0(2131751480, null), "", false, false, false);
                                                }
                                                z10 = true;
                                            } else if (z) {
                                                z10 = true;
                                                bh2VarArr[0].e(rf6.a0(null, null, 2131752003, iif.k(s8dVar, true)), "", false, false, false);
                                            } else {
                                                z10 = true;
                                                bh2VarArr[0].e(rf6.a0(null, null, 2131751448, iif.k(s8dVar, true)), "", false, false, false);
                                            }
                                            bh2VarArr[0].setMultiline(z10);
                                            nd0Var3 = nd0Var2;
                                            bh2VarArr[0].setPadding(!rf6.a0 ? pm.M(16.0f) : pm.M(f2), pm.M(f), !rf6.a0 ? pm.M(f2) : pm.M(16.0f), pm.M(f));
                                            hjVar.addView(bh2VarArr[0], g2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            gi giVar = new gi(z8, iqbVar, alertDialog$Builder, zArr);
                                            bh2VarArr[0].setOnClickListener(new s(zArr, giVar, (byte) 15));
                                            if (z5) {
                                                bh2 bh2Var4 = bh2VarArr[0];
                                                zArr[0] = true;
                                                bh2Var4.c(true, false);
                                                giVar.run();
                                            }
                                            z9 = z8;
                                            if (s8dVar == null) {
                                            }
                                            if (z2) {
                                            }
                                            if (!z2) {
                                            }
                                            bf bfVar322 = bfVar;
                                            alertDialog$Builder.j(M0, new te() { // from class: hi
                                                @Override // te
                                                public final void q(bf bfVar4, int i) {
                                                    boolean z15 = z11;
                                                    boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final ni7 ni7Var2 = ni7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final s8d s8dVar2 = s8dVar;
                                                        boolean D = iif.D(s8dVar2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final iqb iqbVar3 = iqbVar;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final wue wueVar2 = wueVar;
                                                        if (D) {
                                                            sk.s(eVar2, z18, true, iqbVar3, s8dVar2, false, z19, zArr2[0], z20, ni7Var2, wueVar2);
                                                            return;
                                                        }
                                                        if (s8dVar2 != null && zArr2[0]) {
                                                            wi7 c0 = wi7.c0(eVar2.getCurrentAccount());
                                                            c0.a.b(new xh7(c0, s8dVar2.id, new pi7() { // from class: fj
                                                                @Override // pi7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    ni7 ni7Var3 = ni7Var2;
                                                                    if (i2 < 50) {
                                                                        ni7Var3.s(zArr3[0]);
                                                                    } else {
                                                                        sk.s(e.this, z18, true, iqbVar3, s8dVar2, false, z19, zArr3[0], z20, ni7Var3, wueVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (gd2.T(iqbVar3) && iqbVar3.creator && !zArr2[0]) {
                                                            t11 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            qae qaeVar = new qae();
                                                            qaeVar.peer = gg7.o1(iqbVar3);
                                                            int i2 = currentAccount;
                                                            ConnectionsManager.getInstance(i2).sendRequestTyped(qaeVar, new mc((byte) 0), new gj(h, ni7Var2, z16, zArr2, eVar2, iqbVar3, parentActivity, i2, wueVar2));
                                                            return;
                                                        }
                                                        ni7Var2 = ni7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    ni7Var2.s(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                            eVar.showDialog(bfVar322);
                                            textView = (TextView) bfVar322.d(-1);
                                            if (textView == null) {
                                            }
                                        } else {
                                            bfVar = bfVar2;
                                            nd0Var2 = nd0Var;
                                        }
                                    } else {
                                        bfVar = bfVar2;
                                        nd0Var2 = nd0Var;
                                        f = 10.0f;
                                    }
                                    f2 = 8.0f;
                                    if (z2) {
                                    }
                                    if (z4) {
                                    }
                                    if (!z8) {
                                    }
                                    bh2 bh2Var32 = new bh2(1, wueVar, parentActivity);
                                    bh2VarArr[0] = bh2Var32;
                                    bh2Var32.setBackground(ave.L0(false));
                                    if (!z8) {
                                    }
                                    bh2VarArr[0].setMultiline(z10);
                                    nd0Var3 = nd0Var2;
                                    bh2VarArr[0].setPadding(!rf6.a0 ? pm.M(16.0f) : pm.M(f2), pm.M(f), !rf6.a0 ? pm.M(f2) : pm.M(16.0f), pm.M(f));
                                    hjVar.addView(bh2VarArr[0], g2i.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    gi giVar2 = new gi(z8, iqbVar, alertDialog$Builder, zArr);
                                    bh2VarArr[0].setOnClickListener(new s(zArr, giVar2, (byte) 15));
                                    if (z5) {
                                    }
                                    z9 = z8;
                                    if (s8dVar == null) {
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    bf bfVar3222 = bfVar;
                                    alertDialog$Builder.j(M0, new te() { // from class: hi
                                        @Override // te
                                        public final void q(bf bfVar4, int i) {
                                            boolean z15 = z11;
                                            boolean z16 = z2;
                                            final boolean[] zArr2 = zArr;
                                            final ni7 ni7Var2 = ni7Var;
                                            boolean z17 = true;
                                            if (!z15 && !z16 && !z3) {
                                                final s8d s8dVar2 = s8dVar;
                                                boolean D = iif.D(s8dVar2);
                                                final e eVar2 = eVar;
                                                final boolean z18 = z;
                                                final iqb iqbVar3 = iqbVar;
                                                final boolean z19 = z4;
                                                final boolean z20 = z6;
                                                final wue wueVar2 = wueVar;
                                                if (D) {
                                                    sk.s(eVar2, z18, true, iqbVar3, s8dVar2, false, z19, zArr2[0], z20, ni7Var2, wueVar2);
                                                    return;
                                                }
                                                if (s8dVar2 != null && zArr2[0]) {
                                                    wi7 c0 = wi7.c0(eVar2.getCurrentAccount());
                                                    c0.a.b(new xh7(c0, s8dVar2.id, new pi7() { // from class: fj
                                                        @Override // pi7
                                                        public final void a(int i2) {
                                                            boolean[] zArr3 = zArr2;
                                                            ni7 ni7Var3 = ni7Var2;
                                                            if (i2 < 50) {
                                                                ni7Var3.s(zArr3[0]);
                                                            } else {
                                                                sk.s(e.this, z18, true, iqbVar3, s8dVar2, false, z19, zArr3[0], z20, ni7Var3, wueVar2);
                                                            }
                                                        }
                                                    }, (byte) 0));
                                                    return;
                                                }
                                                if (gd2.T(iqbVar3) && iqbVar3.creator && !zArr2[0]) {
                                                    t11 h = alertDialog$Builder.a.h(-1, true, true);
                                                    h.d();
                                                    qae qaeVar = new qae();
                                                    qaeVar.peer = gg7.o1(iqbVar3);
                                                    int i2 = currentAccount;
                                                    ConnectionsManager.getInstance(i2).sendRequestTyped(qaeVar, new mc((byte) 0), new gj(h, ni7Var2, z16, zArr2, eVar2, iqbVar3, parentActivity, i2, wueVar2));
                                                    return;
                                                }
                                                ni7Var2 = ni7Var2;
                                            }
                                            if (!z16 && !zArr2[0]) {
                                                z17 = false;
                                            }
                                            ni7Var2.s(z17);
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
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
                                        bwe.X(textView, ave.k7, null);
                                    }
                                    return M;
                                }

                                public static bf t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, wue wueVar) {
                                    int i2;
                                    SharedPreferences sharedPreferences = gg7.w1(zhf.w0).c4;
                                    final String r = vu7.r(j, j2, false);
                                    if (j != 0) {
                                        StringBuilder sb = new StringBuilder("color_");
                                        sb.append(r);
                                        i2 = sharedPreferences.contains(sb.toString()) ? zo6.i("color_", r, sharedPreferences, -16776961) : nth.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                    } else {
                                        i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                    }
                                    LinearLayout n = of4.n(activity, 1);
                                    String[] strArr = {rf6.M0(2131751935, null), rf6.M0(2131751940, null), rf6.M0(2131751929, null), rf6.M0(2131751941, null), rf6.M0(2131751942, null), rf6.M0(2131751943, null), rf6.M0(2131751931, null), rf6.M0(2131751936, null), rf6.M0(2131751930, null)};
                                    final int[] iArr = {i2};
                                    for (int i3 = 0; i3 < 9; i3++) {
                                        i79 i79Var = new i79(activity, wueVar);
                                        i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                                        i79Var.setTag(Integer.valueOf(i3));
                                        int i4 = xre.e[i3];
                                        i79Var.a(i4, i4);
                                        i79Var.b(strArr[i3], i2 == xre.f[i3]);
                                        n.addView(i79Var);
                                        i79Var.setOnClickListener(new gh(n, iArr));
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
                                    String M0 = rf6.M0(2131748625, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    alertDialog$Builder.n(n);
                                    alertDialog$Builder.j(rf6.M0(2131745073, null), new te() { // from class: hh
                                        @Override // te
                                        public final void q(bf bfVar2, int i5) {
                                            SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
                                            long j3 = j;
                                            int[] iArr2 = iArr;
                                            if (j3 != 0) {
                                                edit.putInt(c50.i("color_", r), iArr2[0]);
                                                vu7.o(zhf.w0).f(j3, j2);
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
                                                vu7.o(zhf.w0).g(i6);
                                            }
                                            edit.commit();
                                            runnable.run();
                                        }
                                    });
                                    alertDialog$Builder.h(rf6.M0(2131748624, null), new eh(j, i, (Object) runnable, (byte) 1));
                                    if (j != 0) {
                                        alertDialog$Builder.g(rf6.M0(2131751523, null), new n(r, runnable, (byte) 2));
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
                                    String M0 = rf6.M0(2131751711, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.a0("ContactNotRegistered", null, 2131751712, uv2.m(0, str, str2));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(rf6.M0(2131748816, null), new pg((byte) 0, str3, eVar));
                                    eVar.showDialog(bfVar);
                                }

                                public static bf u0(Context context, String str, boolean z) {
                                    if (context == null || str == null) {
                                        return null;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    String M0 = rf6.M0(R.string.AppName, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = str;
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    if (z) {
                                        alertDialog$Builder.g(rf6.M0(2131743234, null), new oi(context, (byte) 0));
                                    }
                                    return alertDialog$Builder.o();
                                }

                                public static AlertDialog$Builder v(Activity activity, final pi7 pi7Var) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                    int i = ave.F5;
                                    final byte b = 0;
                                    alertDialog$Builder.l(R.raw.permission_request_contacts, 72, ave.v0(null, i, false), null);
                                    alertDialog$Builder.m(i, null);
                                    alertDialog$Builder.a.X = pm.X2(rf6.M0(2131751697, null));
                                    alertDialog$Builder.j(rf6.M0(2131751696, null), new te() { // from class: ri
                                        @Override // te
                                        public final void q(bf bfVar, int i2) {
                                            byte b2 = b;
                                            pi7 pi7Var2 = pi7Var;
                                            switch (b2) {
                                                case 0:
                                                    pi7Var2.a(1);
                                                    break;
                                                default:
                                                    pi7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    final byte b2 = 1;
                                    alertDialog$Builder.g(rf6.M0(2131751695, null), new te() { // from class: ri
                                        @Override // te
                                        public final void q(bf bfVar, int i2) {
                                            byte b22 = b2;
                                            pi7 pi7Var2 = pi7Var;
                                            switch (b22) {
                                                case 0:
                                                    pi7Var2.a(1);
                                                    break;
                                                default:
                                                    pi7Var2.a(0);
                                                    break;
                                            }
                                        }
                                    });
                                    return alertDialog$Builder;
                                }

                                public static void v0(vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3) {
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.set(2, vv7Var2.getValue());
                                    calendar.set(1, vv7Var3.getValue());
                                    vv7Var.setMinValue(1);
                                    vv7Var.setMaxValue(calendar.getActualMaximum(5));
                                }

                                public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, ug ugVar) {
                                    if (context == null) {
                                        return null;
                                    }
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    final vv7 vv7Var = new vv7(context, null);
                                    final vv7 vv7Var2 = new vv7(context, null);
                                    final vv7 vv7Var3 = new vv7(context, null);
                                    linearLayout.addView(vv7Var2, g2i.l(0.3f, 0, -2));
                                    final byte b = 0;
                                    vv7Var2.setOnScrollListener(new sv7() { // from class: jh
                                        @Override // sv7
                                        public final void c(int i7) {
                                            byte b2 = b;
                                            vv7 vv7Var4 = vv7Var3;
                                            vv7 vv7Var5 = vv7Var;
                                            vv7 vv7Var6 = vv7Var2;
                                            boolean z2 = z;
                                            switch (b2) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    vv7Var.setMinValue(0);
                                    vv7Var.setMaxValue(11);
                                    linearLayout.addView(vv7Var, g2i.l(0.3f, 0, -2));
                                    vv7Var.setFormatter(new aa3((byte) 23));
                                    vv7Var.setOnValueChangedListener(new kh(vv7Var2, vv7Var, vv7Var3, (byte) 0));
                                    final byte b2 = 1;
                                    vv7Var.setOnScrollListener(new sv7() { // from class: jh
                                        @Override // sv7
                                        public final void c(int i7) {
                                            byte b22 = b2;
                                            vv7 vv7Var4 = vv7Var3;
                                            vv7 vv7Var5 = vv7Var;
                                            vv7 vv7Var6 = vv7Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i7 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    Calendar calendar = Calendar.getInstance();
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    int i7 = calendar.get(1);
                                    vv7Var3.setMinValue(i + i7);
                                    vv7Var3.setMaxValue(i2 + i7);
                                    vv7Var3.setValue(i7 + i3);
                                    linearLayout.addView(vv7Var3, g2i.l(0.4f, 0, -2));
                                    vv7Var3.setOnValueChangedListener(new kh(vv7Var2, vv7Var, vv7Var3, (byte) 1));
                                    final byte b3 = 2;
                                    vv7Var3.setOnScrollListener(new sv7() { // from class: jh
                                        @Override // sv7
                                        public final void c(int i72) {
                                            byte b22 = b3;
                                            vv7 vv7Var4 = vv7Var3;
                                            vv7 vv7Var5 = vv7Var;
                                            vv7 vv7Var6 = vv7Var2;
                                            boolean z2 = z;
                                            switch (b22) {
                                                case 0:
                                                    if (z2 && i72 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (z2 && i72 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (z2 && i72 == 0) {
                                                        sk.d(vv7Var6, vv7Var5, vv7Var4);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    v0(vv7Var2, vv7Var, vv7Var3);
                                    if (z) {
                                        d(vv7Var2, vv7Var, vv7Var3);
                                    }
                                    if (i4 != -1) {
                                        vv7Var2.setValue(i4);
                                        vv7Var.setValue(i5);
                                        vv7Var3.setValue(i6);
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                    alertDialog$Builder.a.V = str;
                                    alertDialog$Builder.n(linearLayout);
                                    alertDialog$Builder.j(rf6.M0(2131745073, null), new lh(z, vv7Var2, vv7Var, vv7Var3, ugVar));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    return alertDialog$Builder;
                                }

                                public static void x(Context context, String str, String str2, long j, qk qkVar) {
                                    Object obj;
                                    int i;
                                    if (context == null) {
                                        return;
                                    }
                                    int v0 = ave.v0(null, ave.d5, false);
                                    int v02 = ave.v0(null, ave.b5, false);
                                    ave.v0(null, ave.sj, false);
                                    ave.v0(null, ave.wj, false);
                                    ave.v0(null, ave.y8, false);
                                    ave.v0(null, ave.A8, false);
                                    ave.v0(null, ave.c6, false);
                                    int v03 = ave.v0(null, ave.Bi, false);
                                    int v04 = ave.v0(null, ave.xi, false);
                                    int v05 = ave.v0(null, ave.zi, false);
                                    jt2 jt2Var = new jt2(context, (wue) null);
                                    Object obj2 = jt2Var.b;
                                    ((sy0) obj2).x0 = false;
                                    vv7 vv7Var = new vv7(context, null);
                                    vv7Var.setTextColor(v0);
                                    vv7Var.setTextOffset(pm.M(10.0f));
                                    vv7Var.setItemCount(5);
                                    sj sjVar = new sj(context, null);
                                    sjVar.setItemCount(5);
                                    sjVar.setTextColor(v0);
                                    sjVar.setTextOffset(-pm.M(10.0f));
                                    uj ujVar = new uj(context, null);
                                    ujVar.setItemCount(5);
                                    ujVar.setTextColor(v0);
                                    ujVar.setTextOffset(-pm.M(34.0f));
                                    nj njVar = new nj(context, vv7Var, sjVar, ujVar, (byte) 2);
                                    njVar.setOrientation(1);
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    njVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextColor(v0);
                                    textView.setTextSize(1, 20.0f);
                                    textView.setTypeface(pm.o());
                                    frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView.setOnTouchListener(new s8((byte) 4));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                    Calendar calendar = Calendar.getInstance();
                                    ac acVar = new ac(context, (byte) 5);
                                    linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                                    vv7Var.setMinValue(0);
                                    vv7Var.setMaxValue(365);
                                    vv7Var.setWrapSelectorWheel(false);
                                    vv7Var.setFormatter(new aa3((byte) 26));
                                    cg cgVar = new cg((Object) vv7Var, (Object) sjVar, (Object) ujVar, (byte) 1);
                                    vv7Var.setOnValueChangedListener(cgVar);
                                    sjVar.setMinValue(0);
                                    sjVar.setMaxValue(23);
                                    linearLayout.addView(sjVar, g2i.l(0.2f, 0, ws7.s4));
                                    sjVar.setFormatter(new aa3((byte) 27));
                                    sjVar.setOnValueChangedListener(cgVar);
                                    ujVar.setMinValue(0);
                                    ujVar.setMaxValue(59);
                                    ujVar.setValue(0);
                                    ujVar.setFormatter(new aa3((byte) 28));
                                    linearLayout.addView(ujVar, g2i.l(0.3f, 0, ws7.s4));
                                    ujVar.setOnValueChangedListener(cgVar);
                                    if (j <= 0 || j == 2147483646) {
                                        obj = obj2;
                                        i = v04;
                                    } else {
                                        long j2 = 1000 * j;
                                        obj = obj2;
                                        calendar.setTimeInMillis(System.currentTimeMillis());
                                        calendar.set(12, 0);
                                        calendar.set(13, 0);
                                        calendar.set(14, 0);
                                        calendar.set(11, 0);
                                        i = v04;
                                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                        calendar.setTimeInMillis(j2);
                                        if (timeInMillis >= 0) {
                                            ujVar.setValue(calendar.get(12));
                                            sjVar.setValue(calendar.get(11));
                                            vv7Var.setValue(timeInMillis);
                                        }
                                    }
                                    g(null, null, 0L, 0L, 0, vv7Var, sjVar, ujVar);
                                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    acVar.setGravity(17);
                                    acVar.setTextColor(v03);
                                    acVar.setTextSize(1, 14.0f);
                                    acVar.setTypeface(pm.o());
                                    int M = pm.M(8.0f);
                                    acVar.setBackgroundDrawable(ave.h0(M, M, M, M, i, v05, v05));
                                    acVar.setText(str2);
                                    njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    acVar.setOnClickListener(new qh(vv7Var, sjVar, ujVar, calendar, qkVar, jt2Var, (byte) 0));
                                    sy0 sy0Var = (sy0) obj;
                                    sy0Var.Q = njVar;
                                    sy0Var.show();
                                    sy0Var.o0(v02);
                                    sy0Var.E(v02);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                                
                                    if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:154:0x06b2  */
                                /* JADX WARN: Removed duplicated region for block: B:157:0x06fe  */
                                /* JADX WARN: Removed duplicated region for block: B:160:0x07d6  */
                                /* JADX WARN: Removed duplicated region for block: B:171:0x087b  */
                                /* JADX WARN: Removed duplicated region for block: B:175:0x0947  */
                                /* JADX WARN: Removed duplicated region for block: B:178:0x0955  */
                                /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:181:0x08b7  */
                                /* JADX WARN: Removed duplicated region for block: B:194:0x0816  */
                                /* JADX WARN: Removed duplicated region for block: B:222:0x0716  */
                                /* JADX WARN: Removed duplicated region for block: B:258:0x06d9  */
                                /* JADX WARN: Type inference failed for: r8v31 */
                                /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, te, wue] */
                                /* JADX WARN: Type inference failed for: r8v34 */
                                /* JADX WARN: Type inference failed for: r8v57 */
                                /* JADX WARN: Type inference failed for: r8v58 */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public static void y(final e eVar, final s8d s8dVar, final iqb iqbVar, final TLRPC.EncryptedChat encryptedChat, final lqb lqbVar, final long j, final z77 z77Var, final SparseArray[] sparseArrayArr, final u77 u77Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final om1 om1Var, final wue wueVar) {
                                    Activity parentActivity;
                                    boolean z;
                                    long j2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    int i3;
                                    int i4;
                                    boolean z5;
                                    boolean z6;
                                    boolean z7;
                                    boolean z8;
                                    int i5;
                                    byte b;
                                    bf bfVar;
                                    int i6;
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    bh2 bh2Var;
                                    String str;
                                    int i7;
                                    int i8;
                                    gac gacVar;
                                    final boolean z12;
                                    bf bfVar2;
                                    String str2;
                                    boolean z13;
                                    String str3;
                                    ?? r8;
                                    AlertDialog$Builder alertDialog$Builder;
                                    TextView textView;
                                    TextView textView2;
                                    int i9;
                                    int i10;
                                    boolean z14;
                                    gac gacVar2;
                                    int i11;
                                    int i12;
                                    final int i13;
                                    fac facVar;
                                    int i14;
                                    z77 z77Var2 = z77Var;
                                    boolean z15 = i2 == 1;
                                    boolean z16 = i2 == 3;
                                    if (eVar == null) {
                                        return;
                                    }
                                    if ((s8dVar == null && iqbVar == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                        return;
                                    }
                                    final int currentAccount = eVar.getCurrentAccount();
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wueVar, parentActivity);
                                    float f = om1Var != null ? 0.5f : 0.6f;
                                    bf bfVar3 = alertDialog$Builder2.a;
                                    bfVar3.R0 = f;
                                    int size = u77Var != null ? u77Var.d.size() : z77Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                    if (encryptedChat != null) {
                                        z = z16;
                                        j2 = nth.E(encryptedChat.id);
                                    } else {
                                        z = z16;
                                        j2 = s8dVar != null ? s8dVar.id : -iqbVar.id;
                                    }
                                    if (z15) {
                                        if (z77Var2 == null || (facVar = z77Var2.k) == null || (i14 = facVar.schedule_repeat_period) <= 0) {
                                            if (u77Var != null) {
                                                ArrayList arrayList = u77Var.d;
                                                if (!arrayList.isEmpty() && arrayList.get(0) != null && ((z77) arrayList.get(0)).k != null && ((z77) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                    int i15 = ((z77) arrayList.get(0)).k.date;
                                                    i13 = ((z77) arrayList.get(0)).k.schedule_repeat_period;
                                                    i12 = i15;
                                                }
                                            }
                                            i12 = 0;
                                            i13 = 0;
                                        } else {
                                            i12 = facVar.date;
                                            i13 = i14;
                                        }
                                        if (i12 > 0 && i13 > 0) {
                                            String a0 = rf6.a0(null, null, 2131748123, Integer.valueOf(i13));
                                            if (i13 == 31536000) {
                                                a0 = rf6.M0(2131748119, null);
                                            } else if (i13 >= 2592000) {
                                                a0 = rf6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                            } else if (i13 >= 604800) {
                                                a0 = rf6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                            } else if (i13 >= 86400) {
                                                a0 = rf6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                            }
                                            String str4 = a0;
                                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wueVar, parentActivity);
                                            String M0 = rf6.M0(2131748117, null);
                                            bf bfVar4 = alertDialog$Builder3.a;
                                            bfVar4.V = M0;
                                            bfVar4.X = rf6.M0(2131748118, null);
                                            final int i16 = i12;
                                            alertDialog$Builder3.g(str4, new te() { // from class: lf
                                                @Override // te
                                                public final void q(bf bfVar5, int i17) {
                                                    u77 u77Var2 = u77.this;
                                                    int i18 = currentAccount;
                                                    e eVar2 = eVar;
                                                    int i19 = i16;
                                                    int i20 = i13;
                                                    if (u77Var2 != null) {
                                                        ArrayList arrayList2 = u77Var2.d;
                                                        if (!arrayList2.isEmpty()) {
                                                            hba.B(i18).t((z77) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                            return;
                                                        }
                                                    }
                                                    hba.B(i18).t(z77Var, eVar2, i19 + i20, i20);
                                                }
                                            });
                                            final long j3 = j2;
                                            final boolean z17 = z;
                                            alertDialog$Builder3.h(rf6.M0(2131748130, null), new te() { // from class: pf
                                                @Override // te
                                                public final void q(bf bfVar5, int i17) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList2;
                                                    int i18;
                                                    long j4;
                                                    ArrayList arrayList3;
                                                    bnc bncVar;
                                                    int i19;
                                                    long j5;
                                                    ArrayList arrayList4;
                                                    boolean z18 = z17;
                                                    int i20 = currentAccount;
                                                    long e = z18 ? zhf.h(i20).e() : j3;
                                                    z77 z77Var3 = z77Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j6 = j;
                                                    int i21 = i;
                                                    int i22 = i2;
                                                    ArrayList arrayList5 = null;
                                                    if (z77Var3 != null) {
                                                        ArrayList arrayList6 = new ArrayList();
                                                        u77 u77Var2 = u77Var;
                                                        if (u77Var2 != null) {
                                                            ArrayList arrayList7 = u77Var2.d;
                                                            int i23 = 0;
                                                            while (i23 < arrayList7.size()) {
                                                                z77 z77Var4 = (z77) arrayList7.get(i23);
                                                                arrayList6.add(Integer.valueOf(z77Var4.j1()));
                                                                if (encryptedChat2 != null) {
                                                                    arrayList4 = arrayList6;
                                                                    if (z77Var4.k.random_id == 0 || z77Var4.D == 10) {
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                    } else {
                                                                        if (arrayList5 == null) {
                                                                            arrayList5 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList8 = arrayList5;
                                                                        i19 = i20;
                                                                        j5 = e;
                                                                        arrayList8.add(Long.valueOf(z77Var4.k.random_id));
                                                                        arrayList5 = arrayList8;
                                                                    }
                                                                } else {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList4 = arrayList6;
                                                                }
                                                                i23++;
                                                                arrayList6 = arrayList4;
                                                                i20 = i19;
                                                                e = j5;
                                                            }
                                                            i18 = i20;
                                                            j4 = e;
                                                        } else {
                                                            i18 = i20;
                                                            j4 = e;
                                                            arrayList6.add(Integer.valueOf(z77Var3.j1()));
                                                            if (encryptedChat2 != null && z77Var3.k.random_id != 0 && z77Var3.D != 10) {
                                                                ArrayList arrayList9 = new ArrayList();
                                                                arrayList9.add(Long.valueOf(z77Var3.k.random_id));
                                                                arrayList3 = arrayList9;
                                                                gg7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (bncVar = z77Var3.k.peer_id) != null && bncVar.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                            }
                                                        }
                                                        arrayList3 = arrayList5;
                                                        gg7.w1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (bncVar = z77Var3.k.peer_id) != null && bncVar.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                    } else {
                                                        long j7 = e;
                                                        int i24 = 1;
                                                        while (i24 >= 0) {
                                                            ArrayList arrayList10 = new ArrayList();
                                                            int i25 = 0;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i25 >= sparseArrayArr2[i24].size()) {
                                                                    break;
                                                                }
                                                                arrayList10.add(Integer.valueOf(sparseArrayArr2[i24].keyAt(i25)));
                                                                i25++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                ArrayList arrayList11 = new ArrayList();
                                                                for (int i26 = 0; i26 < sparseArrayArr2[i24].size(); i26++) {
                                                                    z77 z77Var5 = (z77) sparseArrayArr2[i24].valueAt(i26);
                                                                    long j8 = z77Var5.k.random_id;
                                                                    if (j8 != 0 && z77Var5.D != 10) {
                                                                        arrayList11.add(Long.valueOf(j8));
                                                                    }
                                                                }
                                                                arrayList2 = arrayList11;
                                                            } else {
                                                                arrayList2 = null;
                                                            }
                                                            gg7.w1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                            sparseArrayArr2[i24].clear();
                                                            i24--;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            });
                                            alertDialog$Builder3.j(rf6.M0(2131752532, null), null);
                                            alertDialog$Builder3.c(-2);
                                            alertDialog$Builder3.c(-3);
                                            final byte b2 = 2;
                                            bfVar4.R = new DialogInterface.OnDismissListener() { // from class: mf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b3 = b2;
                                                    om1 om1Var2 = om1Var;
                                                    switch (b3) {
                                                        case 0:
                                                            om1Var2.run();
                                                            break;
                                                        case 1:
                                                            if (om1Var2 != null) {
                                                                om1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (om1Var2 != null) {
                                                                om1Var2.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            alertDialog$Builder3.o();
                                            return;
                                        }
                                        z77Var2 = z77Var;
                                    }
                                    final om1 om1Var2 = om1Var;
                                    final int i17 = currentAccount;
                                    int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                    gg7.w1(i17).r4.h.g(TimeUnit.SECONDS);
                                    if (z77Var2 != null) {
                                        z3 = !z77Var2.h3() || Math.abs(currentTime - z77Var2.k.date) > 86400;
                                        if (z77Var2.d4()) {
                                            fac facVar2 = z77Var2.k;
                                            z4 = facVar2.paid_suggested_post_stars;
                                            z2 = facVar2.paid_suggested_post_ton;
                                        } else {
                                            z4 = false;
                                            z2 = false;
                                        }
                                    } else {
                                        int i18 = 0;
                                        z2 = false;
                                        boolean z18 = false;
                                        boolean z19 = false;
                                        while (i18 < 2) {
                                            int i19 = 0;
                                            while (true) {
                                                i3 = i18;
                                                if (i19 < sparseArrayArr[i18].size()) {
                                                    z77 z77Var3 = (z77) sparseArrayArr[i3].valueAt(i19);
                                                    if (z77Var3.h3()) {
                                                        i4 = i19;
                                                    } else {
                                                        i4 = i19;
                                                    }
                                                    z18 = true;
                                                    if (z77Var3.d4()) {
                                                        fac facVar3 = z77Var3.k;
                                                        z19 |= facVar3.paid_suggested_post_stars;
                                                        z2 |= facVar3.paid_suggested_post_ton;
                                                    }
                                                    i19 = i4 + 1;
                                                    i18 = i3;
                                                }
                                            }
                                            i18 = i3 + 1;
                                        }
                                        z3 = z18;
                                        z4 = z19;
                                    }
                                    if (u77Var != null) {
                                        ArrayList arrayList2 = u77Var.d;
                                        z6 = z4;
                                        z5 = z3;
                                        int i20 = 0;
                                        while (i20 < arrayList2.size()) {
                                            z77 z77Var4 = (z77) arrayList2.get(i20);
                                            if (z77Var4.d4()) {
                                                fac facVar4 = z77Var4.k;
                                                i11 = i20;
                                                z6 |= facVar4.paid_suggested_post_stars;
                                                z2 |= facVar4.paid_suggested_post_ton;
                                            } else {
                                                i11 = i20;
                                            }
                                            i20 = i11 + 1;
                                        }
                                    } else {
                                        z5 = z3;
                                        z6 = z4;
                                    }
                                    final boolean[] zArr = new boolean[1];
                                    boolean z20 = s8dVar != null && gg7.w1(i17).a3;
                                    int i21 = s8dVar != null ? gg7.w1(i17).Z2 : gg7.w1(i17).Y2;
                                    if (encryptedChat == null && s8dVar != null && z20) {
                                        z7 = z20;
                                        if (i21 == Integer.MAX_VALUE) {
                                            z8 = true;
                                            if (iqbVar != null || !iqbVar.megagroup || z15 || z) {
                                                i5 = i17;
                                                if (!z15 || z || gd2.T(iqbVar) || encryptedChat != null) {
                                                    b = 1;
                                                    bfVar = bfVar3;
                                                    i6 = 0;
                                                    z9 = false;
                                                } else {
                                                    if ((s8dVar == null || s8dVar.id == zhf.h(i5).e() || (s8dVar.bot && !s8dVar.support)) && iqbVar == null) {
                                                        i6 = 0;
                                                        z11 = false;
                                                    } else if (z77Var2 != null) {
                                                        i6 = (z77Var2.A4() || !((gacVar = z77Var2.k.action) == null || (gacVar instanceof jbc) || (gacVar instanceof rcc) || (gacVar instanceof scc) || (gacVar instanceof lbc) || (gacVar instanceof adc)) || (!(z77Var2.b4() || z7 || gd2.N(iqbVar)) || currentTime - z77Var2.k.date > i21)) ? 0 : 1;
                                                        z11 = !z77Var2.b4();
                                                    } else {
                                                        int i22 = 1;
                                                        z11 = false;
                                                        int i23 = 0;
                                                        while (i22 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                i8 = i22;
                                                                if (i24 < sparseArrayArr[i22].size()) {
                                                                    z77 z77Var5 = (z77) sparseArrayArr[i8].valueAt(i24);
                                                                    int i25 = i24;
                                                                    gac gacVar3 = z77Var5.k.action;
                                                                    boolean z21 = z11;
                                                                    if ((gacVar3 == null || (gacVar3 instanceof jbc) || (gacVar3 instanceof rcc) || (gacVar3 instanceof scc) || (gacVar3 instanceof lbc)) && ((z77Var5.b4() || z7 || (iqbVar != null && gd2.w(2, iqbVar))) && currentTime - z77Var5.k.date <= i21)) {
                                                                        i23++;
                                                                        if (!z21 && !z77Var5.b4()) {
                                                                            z11 = true;
                                                                            i24 = i25 + 1;
                                                                            i22 = i8;
                                                                        }
                                                                    }
                                                                    z11 = z21;
                                                                    i24 = i25 + 1;
                                                                    i22 = i8;
                                                                }
                                                            }
                                                            i22 = i8 - 1;
                                                        }
                                                        i6 = i23;
                                                    }
                                                    if (i6 <= 0 || !z5 || (s8dVar != null && iif.z(s8dVar))) {
                                                        b = 1;
                                                        bfVar = bfVar3;
                                                        z9 = z11;
                                                    } else {
                                                        FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                        bh2 bh2Var2 = new bh2(1, wueVar, parentActivity);
                                                        bh2Var2.setBackgroundDrawable(ave.L0(false));
                                                        if (z8) {
                                                            bh2Var = bh2Var2;
                                                            bh2Var.e(rf6.a0("DeleteMessagesOptionAlso", null, 2131751448, iif.k(s8dVar, true)), "", false, false, false);
                                                        } else {
                                                            bh2Var = bh2Var2;
                                                            if (iqbVar == null) {
                                                                str = null;
                                                                i7 = 2131751449;
                                                            } else if (z11 || i6 == size) {
                                                                bh2Var.e(rf6.M0(2131751463, null), "", false, false, false);
                                                            } else {
                                                                i7 = 2131751449;
                                                                str = null;
                                                            }
                                                            bh2Var.e(rf6.M0(i7, str), "", false, false, false);
                                                        }
                                                        bh2 bh2Var3 = bh2Var;
                                                        bh2Var3.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                                        frameLayout.addView(bh2Var3, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                        b = 1;
                                                        bh2Var3.setOnClickListener(new nf(zArr, b));
                                                        alertDialog$Builder2.n(frameLayout);
                                                        bfVar3.K = (byte) 9;
                                                        bfVar = bfVar3;
                                                        z10 = true;
                                                        z9 = z11;
                                                    }
                                                }
                                                z10 = false;
                                            } else {
                                                ArrayList arrayList3 = new ArrayList();
                                                if (z77Var2 != null) {
                                                    gac gacVar4 = z77Var2.k.action;
                                                    if (gacVar4 == null || (gacVar4 instanceof jbc) || (gacVar4 instanceof wac) || (gacVar4 instanceof abc) || (gacVar4 instanceof rac)) {
                                                        if (u77Var != null) {
                                                            arrayList3.addAll(u77Var.d);
                                                        } else {
                                                            arrayList3.add(z77Var2);
                                                        }
                                                    }
                                                    i9 = (!z77Var2.A4() && z77.E0(z77Var2.k) == j && ((gacVar2 = z77Var2.k.action) == null || (gacVar2 instanceof jbc)) && z77Var2.b4() && currentTime - z77Var2.k.date <= i21) ? 1 : 0;
                                                } else {
                                                    int i26 = 1;
                                                    int i27 = 0;
                                                    while (i26 >= 0) {
                                                        int i28 = i27;
                                                        int i29 = 0;
                                                        while (i29 < sparseArrayArr[i26].size()) {
                                                            z77 z77Var6 = (z77) sparseArrayArr[i26].valueAt(i29);
                                                            int i30 = i29;
                                                            if (i26 == 1 && z77Var6.b4()) {
                                                                fac facVar5 = z77Var6.k;
                                                                i10 = i26;
                                                                if (facVar5.action == null && currentTime - facVar5.date <= i21) {
                                                                    i28++;
                                                                }
                                                            } else {
                                                                i10 = i26;
                                                            }
                                                            arrayList3.add(z77Var6);
                                                            i29 = i30 + 1;
                                                            i26 = i10;
                                                        }
                                                        i26--;
                                                        i27 = i28;
                                                    }
                                                    i9 = i27;
                                                }
                                                int i31 = i9;
                                                byte b3 = 0;
                                                ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new rf(b3)).mapToLong(new sf(b3)).distinct().mapToObj(new LongFunction() { // from class: tf
                                                    @Override // java.util.function.LongFunction
                                                    public final Object apply(long j4) {
                                                        int i32 = i17;
                                                        return j4 > 0 ? gg7.w1(i32).b2(Long.valueOf(j4)) : gg7.w1(i32).O0(Long.valueOf(-j4));
                                                    }
                                                }).filter(new rf((byte) 1)).filter(new uf((byte) 0, zhf.h(i17).e())).collect(Collectors.toCollection(new sm1((byte) 0)));
                                                if (!arrayList4.isEmpty()) {
                                                    if (channelParticipantArr != null) {
                                                        gg3 gg3Var = new gg3(eVar, iqbVar, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                        if (om1Var2 != null) {
                                                            final byte b4 = 0;
                                                            gg3Var.J0 = new DialogInterface.OnDismissListener() { // from class: mf
                                                                @Override // android.content.DialogInterface.OnDismissListener
                                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                                    byte b32 = b4;
                                                                    om1 om1Var22 = om1Var2;
                                                                    switch (b32) {
                                                                        case 0:
                                                                            om1Var22.run();
                                                                            break;
                                                                        case 1:
                                                                            if (om1Var22 != null) {
                                                                                om1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            if (om1Var22 != null) {
                                                                                om1Var22.run();
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            };
                                                        }
                                                        gg3Var.show();
                                                        return;
                                                    }
                                                    final bf[] bfVarArr = {new bf(3, null, parentActivity)};
                                                    final int size2 = arrayList4.size();
                                                    final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                    int[] iArr = new int[size2];
                                                    int[] iArr2 = new int[1];
                                                    final int i32 = 0;
                                                    while (i32 < size2) {
                                                        v2e v2eVar = new v2e();
                                                        v2eVar.channel = gg7.k1(iqbVar);
                                                        v2eVar.participant = gg7.r1((TLObject) arrayList4.get(i32));
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                        ArrayList arrayList5 = arrayList4;
                                                        final int[] iArr3 = iArr2;
                                                        final int[] iArr4 = iArr;
                                                        final om1 om1Var3 = om1Var2;
                                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: vf
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(final TLObject tLObject, jxb jxbVar) {
                                                                final int[] iArr5 = iArr3;
                                                                final int[] iArr6 = iArr4;
                                                                final int i33 = i32;
                                                                final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                                final int i34 = size2;
                                                                final bf[] bfVarArr2 = bfVarArr;
                                                                final e eVar2 = eVar;
                                                                final s8d s8dVar2 = s8dVar;
                                                                final iqb iqbVar2 = iqbVar;
                                                                final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                                final lqb lqbVar2 = lqbVar;
                                                                final long j4 = j;
                                                                final z77 z77Var7 = z77Var;
                                                                final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                                final u77 u77Var2 = u77Var;
                                                                final int i35 = i;
                                                                final int i36 = i2;
                                                                final Runnable runnable2 = runnable;
                                                                final om1 om1Var4 = om1Var3;
                                                                final wue wueVar2 = wueVar;
                                                                pm.h3(new Runnable() { // from class: yg
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        bf[] bfVarArr3 = bfVarArr2;
                                                                        int[] iArr7 = iArr5;
                                                                        iArr7[0] = iArr7[0] + 1;
                                                                        int[] iArr8 = iArr6;
                                                                        int i37 = i33;
                                                                        iArr8[i37] = 0;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                        if (tLObject2 != null) {
                                                                            channelParticipantArr4[i37] = ((ghd) tLObject2).participant;
                                                                        }
                                                                        if (iArr7[0] == i34) {
                                                                            try {
                                                                                bfVarArr3[0].dismiss();
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            bfVarArr3[0] = null;
                                                                            sk.y(eVar2, s8dVar2, iqbVar2, encryptedChat2, lqbVar2, j4, z77Var7, sparseArrayArr2, u77Var2, i35, i36, channelParticipantArr4, runnable2, om1Var4, wueVar2);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        };
                                                        int i33 = i32;
                                                        iArr4[i33] = connectionsManager.sendRequest(v2eVar, requestDelegate);
                                                        om1Var2 = om1Var;
                                                        size2 = size2;
                                                        iArr = iArr4;
                                                        iArr2 = iArr3;
                                                        i32 = i33 + 1;
                                                        i17 = i17;
                                                        arrayList4 = arrayList5;
                                                    }
                                                    pm.i3(new ua7((Object) bfVarArr, (Object) iArr, i17, (Object) om1Var, (Object) eVar, (byte) 1), 1000L);
                                                    return;
                                                }
                                                i5 = i17;
                                                if (i31 <= 0 || !z5) {
                                                    z14 = false;
                                                } else {
                                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                    bh2 bh2Var4 = new bh2(1, wueVar, parentActivity);
                                                    bh2Var4.setBackgroundDrawable(ave.L0(false));
                                                    bh2Var4.e(rf6.M0(2131751449, null), "", false, false, false);
                                                    byte b5 = 0;
                                                    bh2Var4.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                                    frameLayout2.addView(bh2Var4, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    bh2Var4.setOnClickListener(new nf(zArr, b5));
                                                    alertDialog$Builder2.n(frameLayout2);
                                                    bfVar3.K = (byte) 9;
                                                    z14 = true;
                                                }
                                                bfVar = bfVar3;
                                                z10 = z14;
                                                i6 = i31;
                                                b = 1;
                                                z9 = false;
                                            }
                                            bf bfVar5 = bfVar;
                                            int i34 = i6;
                                            final long j4 = j2;
                                            int i35 = size;
                                            boolean z22 = z2;
                                            final int i36 = i5;
                                            final int i37 = b;
                                            z12 = z;
                                            te teVar = new te() { // from class: of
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
                                                public final void q(bf bfVar6, int i38) {
                                                    SparseArray[] sparseArrayArr2;
                                                    ArrayList arrayList6;
                                                    int i39;
                                                    long j5;
                                                    char c;
                                                    ArrayList arrayList7;
                                                    ?? r3;
                                                    ArrayList arrayList8;
                                                    long j6;
                                                    int i40;
                                                    int size3;
                                                    int i41;
                                                    long j7;
                                                    bnc bncVar;
                                                    long j8;
                                                    boolean z23 = z12;
                                                    int i42 = i36;
                                                    long e = z23 ? zhf.h(i42).e() : j4;
                                                    z77 z77Var7 = z77Var;
                                                    TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                    long j9 = j;
                                                    int i43 = i;
                                                    boolean[] zArr2 = zArr;
                                                    int i44 = i2;
                                                    ArrayList arrayList9 = null;
                                                    if (z77Var7 != null) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        ArrayList arrayList11 = new ArrayList();
                                                        u77 u77Var2 = u77Var;
                                                        if (u77Var2 != null) {
                                                            ArrayList arrayList12 = u77Var2.d;
                                                            c = 0;
                                                            int i45 = 0;
                                                            while (i45 < arrayList12.size()) {
                                                                z77 z77Var8 = (z77) arrayList12.get(i45);
                                                                int i46 = i42;
                                                                if (z77.q3(z77Var8.k)) {
                                                                    arrayList10.add(z77Var8);
                                                                } else {
                                                                    arrayList11.add(Integer.valueOf(z77Var8.j1()));
                                                                    if (encryptedChat2 != null) {
                                                                        j8 = e;
                                                                        if (z77Var8.k.random_id != 0 && z77Var8.D != 10) {
                                                                            if (arrayList9 == null) {
                                                                                arrayList9 = new ArrayList();
                                                                            }
                                                                            ArrayList arrayList13 = arrayList9;
                                                                            arrayList13.add(Long.valueOf(z77Var8.k.random_id));
                                                                            arrayList9 = arrayList13;
                                                                        }
                                                                        i45++;
                                                                        e = j8;
                                                                        i42 = i46;
                                                                    }
                                                                }
                                                                j8 = e;
                                                                i45++;
                                                                e = j8;
                                                                i42 = i46;
                                                            }
                                                            i39 = i42;
                                                            j5 = e;
                                                        } else {
                                                            i39 = i42;
                                                            j5 = e;
                                                            c = 0;
                                                            if (z77.q3(z77Var7.k)) {
                                                                arrayList10.add(z77Var7);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(z77Var7.j1()));
                                                                if (encryptedChat2 != null && z77Var7.k.random_id != 0 && z77Var7.D != 10) {
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    arrayList14.add(Long.valueOf(z77Var7.k.random_id));
                                                                    arrayList7 = arrayList14;
                                                                    long j10 = (j9 == 0 && (bncVar = z77Var7.k.peer_id) != null && bncVar.chat_id == (-j9)) ? j9 : j5;
                                                                    if (arrayList11.isEmpty()) {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i40 = 1;
                                                                        gg7.w1(i39).X(arrayList11, arrayList7, encryptedChat2, j6, i43, zArr2[c], i44);
                                                                    } else {
                                                                        r3 = c;
                                                                        arrayList8 = arrayList10;
                                                                        j6 = j10;
                                                                        i40 = 1;
                                                                    }
                                                                    size3 = arrayList8.size();
                                                                    i41 = r3;
                                                                    while (i41 < size3) {
                                                                        Object obj = arrayList8.get(i41);
                                                                        i41++;
                                                                        z77 z77Var9 = (z77) obj;
                                                                        gg7 w1 = gg7.w1(i39);
                                                                        ArrayList arrayList15 = new ArrayList();
                                                                        arrayList15.add(Integer.valueOf(z77Var9.j1()));
                                                                        if (j6 == 0 || !nth.y(j6)) {
                                                                            j7 = 0;
                                                                        } else {
                                                                            iqb O0 = w1.O0(Long.valueOf(-j6));
                                                                            j7 = gd2.T(O0) ? O0.id : 0L;
                                                                        }
                                                                        w1.w3(arrayList15, j6);
                                                                        wi7 messagesStorage = w1.getMessagesStorage();
                                                                        int T0 = z77Var9.T0();
                                                                        messagesStorage.getClass();
                                                                        bm6 bm6Var = new bm6(i40);
                                                                        ArrayList arrayList16 = new ArrayList(i40);
                                                                        arrayList16.add(Integer.valueOf(T0));
                                                                        bm6Var.k(j6, arrayList16);
                                                                        messagesStorage.L(new kd7((Object) messagesStorage, (Object) bm6Var, (boolean) r3, (byte) 2));
                                                                        w1.getMessagesStorage().U0(j6, arrayList15, true, true, z77.r5(z77Var9.k) ? 9 : r3, i43);
                                                                        w1.getMessagesStorage().Y1(j6, j7, arrayList15, null);
                                                                        ws7 notificationCenter = w1.getNotificationCenter();
                                                                        Long valueOf = Long.valueOf(j7);
                                                                        Integer valueOf2 = Integer.valueOf((int) r3);
                                                                        Object[] objArr = new Object[6];
                                                                        objArr[r3] = arrayList15;
                                                                        objArr[i40] = valueOf;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        objArr[2] = bool;
                                                                        objArr[3] = bool;
                                                                        objArr[4] = bool;
                                                                        objArr[5] = valueOf2;
                                                                        notificationCenter.k(ws7.v, objArr);
                                                                        if (!z77.r5(z77Var9.k) || z77Var9.p5()) {
                                                                            t5e t5eVar = new t5e();
                                                                            t5eVar.peer = w1.n1(z77.E0(z77Var9.k));
                                                                            fac facVar6 = z77Var9.k;
                                                                            t5eVar.receiver_id = w1.s1(facVar6 != null ? facVar6.ephemeralReceiverBotId : 0L);
                                                                            t5eVar.id = z77Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(t5eVar, new dr0(r3));
                                                                        } else {
                                                                            u5e u5eVar = new u5e();
                                                                            u5eVar.peer = w1.n1(z77.E0(z77Var9.k));
                                                                            u5eVar.id = z77Var9.T0();
                                                                            w1.getConnectionsManager().sendRequestTyped(u5eVar, new dr0(r3));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        arrayList7 = arrayList9;
                                                        if (j9 == 0) {
                                                        }
                                                        if (arrayList11.isEmpty()) {
                                                        }
                                                        size3 = arrayList8.size();
                                                        i41 = r3;
                                                        while (i41 < size3) {
                                                        }
                                                    } else {
                                                        long j11 = e;
                                                        int i47 = 0;
                                                        int i48 = 1;
                                                        while (i48 >= 0) {
                                                            ArrayList arrayList17 = new ArrayList();
                                                            int i49 = i47;
                                                            while (true) {
                                                                sparseArrayArr2 = sparseArrayArr;
                                                                if (i49 >= sparseArrayArr2[i48].size()) {
                                                                    break;
                                                                }
                                                                arrayList17.add(Integer.valueOf(sparseArrayArr2[i48].keyAt(i49)));
                                                                i49++;
                                                            }
                                                            if (encryptedChat2 != null) {
                                                                arrayList6 = new ArrayList();
                                                                int i50 = i47;
                                                                while (i50 < sparseArrayArr2[i48].size()) {
                                                                    z77 z77Var10 = (z77) sparseArrayArr2[i48].valueAt(i50);
                                                                    int i51 = i47;
                                                                    long j12 = z77Var10.k.random_id;
                                                                    if (j12 != 0 && z77Var10.D != 10) {
                                                                        arrayList6.add(Long.valueOf(j12));
                                                                    }
                                                                    i50++;
                                                                    i47 = i51;
                                                                }
                                                            } else {
                                                                arrayList6 = null;
                                                            }
                                                            int i52 = i47;
                                                            gg7.w1(i42).X(arrayList17, arrayList6, encryptedChat2, (i48 != 1 || j9 == 0) ? j11 : j9, i43, zArr2[i52], i44);
                                                            sparseArrayArr2[i48].clear();
                                                            i48--;
                                                            i47 = i52;
                                                        }
                                                    }
                                                    runnable.run();
                                                }
                                            };
                                            if (z12) {
                                                bfVar2 = bfVar5;
                                                str2 = null;
                                                if (i35 == i37) {
                                                    bfVar2.V = rf6.M0(2131751419, null);
                                                } else {
                                                    Object[] objArr = new Object[i37];
                                                    objArr[0] = rf6.G(i35, "messages", new Object[0]);
                                                    bfVar2.V = rf6.a0(null, null, 2131751442, objArr);
                                                }
                                            } else if (i35 == i37) {
                                                str2 = null;
                                                bfVar2 = bfVar5;
                                                bfVar2.V = rf6.M0(2131743249, null);
                                            } else {
                                                bfVar2 = bfVar5;
                                                str2 = null;
                                                Object[] objArr2 = new Object[i37];
                                                objArr2[0] = rf6.G(i35, "messages", new Object[0]);
                                                bfVar2.V = rf6.a0(null, null, 2131743250, objArr2);
                                            }
                                            if (z12) {
                                                if (iqbVar == null || !z9) {
                                                    if (!z10 || z8 || i34 == i35) {
                                                        if (iqbVar == null || !iqbVar.megagroup || z15) {
                                                            if (i35 == i37) {
                                                                bfVar2.X = rf6.M0(2131754046, null);
                                                            } else {
                                                                bfVar2.X = rf6.M0(2131754054, null);
                                                            }
                                                        } else if (i35 == i37) {
                                                            bfVar2.X = rf6.M0((z77Var == null || !z77.q3(z77Var.k)) ? 2131754045 : 2131754046, null);
                                                        } else {
                                                            bfVar2.X = rf6.M0(2131754053, null);
                                                        }
                                                    } else if (iqbVar != null) {
                                                        Object[] objArr3 = new Object[i37];
                                                        objArr3[0] = rf6.G(i34, "messages", new Object[0]);
                                                        bfVar2.X = rf6.a0("DeleteMessagesTextGroup", null, 2131751444, objArr3);
                                                    } else {
                                                        String G = rf6.G(i34, "messages", new Object[0]);
                                                        String k = iif.k(s8dVar, i37);
                                                        Object[] objArr4 = new Object[2];
                                                        objArr4[0] = G;
                                                        objArr4[i37] = k;
                                                        bfVar2.X = pm.X2(rf6.a0("DeleteMessagesText", null, 2131751445, objArr4));
                                                    }
                                                } else if (z10 && i34 != i35) {
                                                    Object[] objArr5 = new Object[i37];
                                                    objArr5[0] = rf6.G(i34, "messages", new Object[0]);
                                                    bfVar2.X = rf6.a0(null, null, 2131751443, objArr5);
                                                } else if (i35 == i37) {
                                                    bfVar2.X = rf6.M0(2131754046, null);
                                                } else {
                                                    bfVar2.X = rf6.M0(2131754054, null);
                                                }
                                            } else if (i35 == i37) {
                                                bfVar2.X = rf6.M0(2131754016, str2);
                                            } else {
                                                bfVar2.X = rf6.M0(2131754017, str2);
                                            }
                                            if (z77Var == null) {
                                                z13 = (!z77Var.I3() || z77.z3(z77Var.k)) ? false : i37;
                                                if (z13) {
                                                    long j5 = ((agc) z77Var.k.media).until_date * 1000;
                                                    str3 = rf6.D0().t0().format(new Date(j5));
                                                    z13 = System.currentTimeMillis() < j5 ? i37 : false;
                                                }
                                                str3 = null;
                                            } else if (i35 == i37) {
                                                boolean z23 = false;
                                                str3 = null;
                                                for (int i38 = i37; i38 >= 0; i38--) {
                                                    for (int i39 = 0; i39 < sparseArrayArr[i38].size(); i39++) {
                                                        z77 z77Var7 = (z77) sparseArrayArr[i38].valueAt(i39);
                                                        boolean z24 = (!z77Var7.I3() || z77.z3(z77Var7.k)) ? false : i37;
                                                        if (z24) {
                                                            long j6 = ((agc) z77Var7.k.media).until_date * 1000;
                                                            str3 = rf6.D0().t0().format(new Date(j6));
                                                            z23 = System.currentTimeMillis() < j6 ? i37 : false;
                                                        } else {
                                                            z23 = z24;
                                                        }
                                                    }
                                                }
                                                z13 = z23;
                                            } else {
                                                z13 = false;
                                                str3 = null;
                                            }
                                            TimeUnit timeUnit = TimeUnit.HOURS;
                                            if (z6) {
                                                AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                                r8 = 0;
                                                r8 = 0;
                                                r8 = 0;
                                                if (z22) {
                                                    int g = (int) gg7.w1(i36).r4.h.g(timeUnit);
                                                    bfVar2.V = rf6.M0(2131743747, null);
                                                    Object[] objArr6 = new Object[i37];
                                                    objArr6[0] = Integer.valueOf(g);
                                                    bfVar2.X = pm.X2(rf6.a0(null, null, 2131743746, objArr6));
                                                    alertDialog$Builder4.j(rf6.M0(2131743749, null), teVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else if (!z13 || z12) {
                                                    alertDialog$Builder4.j(rf6.M0(z12 ? 2131745852 : 2131751521, null), teVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                } else {
                                                    bfVar2.V = rf6.M0(2131753434, null);
                                                    Object[] objArr7 = new Object[i37];
                                                    objArr7[0] = str3;
                                                    bfVar2.X = pm.X2(rf6.a0(null, null, 2131753435, objArr7));
                                                    alertDialog$Builder4.h(rf6.M0(2131751521, null), teVar);
                                                    alertDialog$Builder = alertDialog$Builder4;
                                                }
                                            } else {
                                                int g2 = (int) gg7.w1(i36).r4.h.g(timeUnit);
                                                r8 = 0;
                                                bfVar2.V = rf6.M0(2131743750, null);
                                                Object[] objArr8 = new Object[i37];
                                                objArr8[0] = Integer.valueOf(g2);
                                                bfVar2.X = pm.X2(rf6.a0(null, null, 2131743748, objArr8));
                                                AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                                alertDialog$Builder5.j(rf6.M0(2131743749, null), teVar);
                                                alertDialog$Builder = alertDialog$Builder5;
                                            }
                                            alertDialog$Builder.g(rf6.M0(2131752532, r8), r8);
                                            bfVar2.R = new DialogInterface.OnDismissListener() { // from class: mf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b32 = i37;
                                                    om1 om1Var22 = om1Var;
                                                    switch (b32) {
                                                        case 0:
                                                            om1Var22.run();
                                                            break;
                                                        case 1:
                                                            if (om1Var22 != null) {
                                                                om1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (om1Var22 != null) {
                                                                om1Var22.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            eVar.showDialog(bfVar2);
                                            textView = (TextView) bfVar2.d(-1);
                                            if (textView != null) {
                                                bwe.X(textView, ave.k7, r8);
                                            }
                                            textView2 = (TextView) bfVar2.d(-3);
                                            if (textView2 == null) {
                                                bfVar2.x0.setPadding(pm.M(12.0f), pm.M(0.0f), pm.M(8.0f), pm.M(12.0f));
                                                ((ViewGroup.MarginLayoutParams) bfVar2.x0.getLayoutParams()).topMargin = pm.M(-8.0f);
                                                bwe.X(textView2, ave.k7, null);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        z7 = z20;
                                    }
                                    z8 = false;
                                    if (iqbVar != null) {
                                    }
                                    i5 = i17;
                                    if (z15) {
                                    }
                                    b = 1;
                                    bfVar = bfVar3;
                                    i6 = 0;
                                    z9 = false;
                                    z10 = false;
                                    bf bfVar52 = bfVar;
                                    int i342 = i6;
                                    final long j42 = j2;
                                    int i352 = size;
                                    boolean z222 = z2;
                                    final int i362 = i5;
                                    final byte i372 = b;
                                    z12 = z;
                                    te teVar2 = new te() { // from class: of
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
                                        public final void q(bf bfVar6, int i382) {
                                            SparseArray[] sparseArrayArr2;
                                            ArrayList arrayList6;
                                            int i392;
                                            long j52;
                                            char c;
                                            ArrayList arrayList7;
                                            ?? r3;
                                            ArrayList arrayList8;
                                            long j62;
                                            int i40;
                                            int size3;
                                            int i41;
                                            long j7;
                                            bnc bncVar;
                                            long j8;
                                            boolean z232 = z12;
                                            int i42 = i362;
                                            long e = z232 ? zhf.h(i42).e() : j42;
                                            z77 z77Var72 = z77Var;
                                            TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                            long j9 = j;
                                            int i43 = i;
                                            boolean[] zArr2 = zArr;
                                            int i44 = i2;
                                            ArrayList arrayList9 = null;
                                            if (z77Var72 != null) {
                                                ArrayList arrayList10 = new ArrayList();
                                                ArrayList arrayList11 = new ArrayList();
                                                u77 u77Var2 = u77Var;
                                                if (u77Var2 != null) {
                                                    ArrayList arrayList12 = u77Var2.d;
                                                    c = 0;
                                                    int i45 = 0;
                                                    while (i45 < arrayList12.size()) {
                                                        z77 z77Var8 = (z77) arrayList12.get(i45);
                                                        int i46 = i42;
                                                        if (z77.q3(z77Var8.k)) {
                                                            arrayList10.add(z77Var8);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(z77Var8.j1()));
                                                            if (encryptedChat2 != null) {
                                                                j8 = e;
                                                                if (z77Var8.k.random_id != 0 && z77Var8.D != 10) {
                                                                    if (arrayList9 == null) {
                                                                        arrayList9 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList13 = arrayList9;
                                                                    arrayList13.add(Long.valueOf(z77Var8.k.random_id));
                                                                    arrayList9 = arrayList13;
                                                                }
                                                                i45++;
                                                                e = j8;
                                                                i42 = i46;
                                                            }
                                                        }
                                                        j8 = e;
                                                        i45++;
                                                        e = j8;
                                                        i42 = i46;
                                                    }
                                                    i392 = i42;
                                                    j52 = e;
                                                } else {
                                                    i392 = i42;
                                                    j52 = e;
                                                    c = 0;
                                                    if (z77.q3(z77Var72.k)) {
                                                        arrayList10.add(z77Var72);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(z77Var72.j1()));
                                                        if (encryptedChat2 != null && z77Var72.k.random_id != 0 && z77Var72.D != 10) {
                                                            ArrayList arrayList14 = new ArrayList();
                                                            arrayList14.add(Long.valueOf(z77Var72.k.random_id));
                                                            arrayList7 = arrayList14;
                                                            long j10 = (j9 == 0 && (bncVar = z77Var72.k.peer_id) != null && bncVar.chat_id == (-j9)) ? j9 : j52;
                                                            if (arrayList11.isEmpty()) {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i40 = 1;
                                                                gg7.w1(i392).X(arrayList11, arrayList7, encryptedChat2, j62, i43, zArr2[c], i44);
                                                            } else {
                                                                r3 = c;
                                                                arrayList8 = arrayList10;
                                                                j62 = j10;
                                                                i40 = 1;
                                                            }
                                                            size3 = arrayList8.size();
                                                            i41 = r3;
                                                            while (i41 < size3) {
                                                                Object obj = arrayList8.get(i41);
                                                                i41++;
                                                                z77 z77Var9 = (z77) obj;
                                                                gg7 w1 = gg7.w1(i392);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                arrayList15.add(Integer.valueOf(z77Var9.j1()));
                                                                if (j62 == 0 || !nth.y(j62)) {
                                                                    j7 = 0;
                                                                } else {
                                                                    iqb O0 = w1.O0(Long.valueOf(-j62));
                                                                    j7 = gd2.T(O0) ? O0.id : 0L;
                                                                }
                                                                w1.w3(arrayList15, j62);
                                                                wi7 messagesStorage = w1.getMessagesStorage();
                                                                int T0 = z77Var9.T0();
                                                                messagesStorage.getClass();
                                                                bm6 bm6Var = new bm6(i40);
                                                                ArrayList arrayList16 = new ArrayList(i40);
                                                                arrayList16.add(Integer.valueOf(T0));
                                                                bm6Var.k(j62, arrayList16);
                                                                messagesStorage.L(new kd7((Object) messagesStorage, (Object) bm6Var, (boolean) r3, (byte) 2));
                                                                w1.getMessagesStorage().U0(j62, arrayList15, true, true, z77.r5(z77Var9.k) ? 9 : r3, i43);
                                                                w1.getMessagesStorage().Y1(j62, j7, arrayList15, null);
                                                                ws7 notificationCenter = w1.getNotificationCenter();
                                                                Long valueOf = Long.valueOf(j7);
                                                                Integer valueOf2 = Integer.valueOf((int) r3);
                                                                Object[] objArr9 = new Object[6];
                                                                objArr9[r3] = arrayList15;
                                                                objArr9[i40] = valueOf;
                                                                Boolean bool = Boolean.FALSE;
                                                                objArr9[2] = bool;
                                                                objArr9[3] = bool;
                                                                objArr9[4] = bool;
                                                                objArr9[5] = valueOf2;
                                                                notificationCenter.k(ws7.v, objArr9);
                                                                if (!z77.r5(z77Var9.k) || z77Var9.p5()) {
                                                                    t5e t5eVar = new t5e();
                                                                    t5eVar.peer = w1.n1(z77.E0(z77Var9.k));
                                                                    fac facVar6 = z77Var9.k;
                                                                    t5eVar.receiver_id = w1.s1(facVar6 != null ? facVar6.ephemeralReceiverBotId : 0L);
                                                                    t5eVar.id = z77Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(t5eVar, new dr0(r3));
                                                                } else {
                                                                    u5e u5eVar = new u5e();
                                                                    u5eVar.peer = w1.n1(z77.E0(z77Var9.k));
                                                                    u5eVar.id = z77Var9.T0();
                                                                    w1.getConnectionsManager().sendRequestTyped(u5eVar, new dr0(r3));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList9;
                                                if (j9 == 0) {
                                                }
                                                if (arrayList11.isEmpty()) {
                                                }
                                                size3 = arrayList8.size();
                                                i41 = r3;
                                                while (i41 < size3) {
                                                }
                                            } else {
                                                long j11 = e;
                                                int i47 = 0;
                                                int i48 = 1;
                                                while (i48 >= 0) {
                                                    ArrayList arrayList17 = new ArrayList();
                                                    int i49 = i47;
                                                    while (true) {
                                                        sparseArrayArr2 = sparseArrayArr;
                                                        if (i49 >= sparseArrayArr2[i48].size()) {
                                                            break;
                                                        }
                                                        arrayList17.add(Integer.valueOf(sparseArrayArr2[i48].keyAt(i49)));
                                                        i49++;
                                                    }
                                                    if (encryptedChat2 != null) {
                                                        arrayList6 = new ArrayList();
                                                        int i50 = i47;
                                                        while (i50 < sparseArrayArr2[i48].size()) {
                                                            z77 z77Var10 = (z77) sparseArrayArr2[i48].valueAt(i50);
                                                            int i51 = i47;
                                                            long j12 = z77Var10.k.random_id;
                                                            if (j12 != 0 && z77Var10.D != 10) {
                                                                arrayList6.add(Long.valueOf(j12));
                                                            }
                                                            i50++;
                                                            i47 = i51;
                                                        }
                                                    } else {
                                                        arrayList6 = null;
                                                    }
                                                    int i52 = i47;
                                                    gg7.w1(i42).X(arrayList17, arrayList6, encryptedChat2, (i48 != 1 || j9 == 0) ? j11 : j9, i43, zArr2[i52], i44);
                                                    sparseArrayArr2[i48].clear();
                                                    i48--;
                                                    i47 = i52;
                                                }
                                            }
                                            runnable.run();
                                        }
                                    };
                                    if (z12) {
                                    }
                                    if (z12) {
                                    }
                                    if (z77Var == null) {
                                    }
                                    TimeUnit timeUnit2 = TimeUnit.HOURS;
                                    if (z6) {
                                    }
                                    alertDialog$Builder.g(rf6.M0(2131752532, r8), r8);
                                    bfVar2.R = new DialogInterface.OnDismissListener() { // from class: mf
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b32 = i372;
                                            om1 om1Var22 = om1Var;
                                            switch (b32) {
                                                case 0:
                                                    om1Var22.run();
                                                    break;
                                                case 1:
                                                    if (om1Var22 != null) {
                                                        om1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (om1Var22 != null) {
                                                        om1Var22.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    eVar.showDialog(bfVar2);
                                    textView = (TextView) bfVar2.d(-1);
                                    if (textView != null) {
                                    }
                                    textView2 = (TextView) bfVar2.d(-3);
                                    if (textView2 == null) {
                                    }
                                }

                                public static bf z(LaunchActivity launchActivity) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                    String M0 = rf6.M0(2131748323, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131748324, null);
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(rf6.M0(2131748326, null), new jf(launchActivity, (byte) 1));
                                    return bfVar;
                                }
                            }
