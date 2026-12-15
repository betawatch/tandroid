// default package

import android.app.Activity;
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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class dk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static de A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746946, null));
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        int i = vxb.F5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, vxb.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fi6.M0(2131746942, null), new jf(activity, (byte) 0));
        alertDialog$Builder.g(fi6.M0(2131751731, null), null);
        return deVar;
    }

    public static de B(Activity activity, boolean z, TLRPC.User user, pl7 pl7Var, rxb rxbVar) {
        int[] iArr = new int[1];
        String[] strArr = {fi6.M0(2131745251, null), fi6.M0(2131745250, null), fi6.M0(2131745249, null), fi6.M0(2131745248, null)};
        LinearLayout k = zu2.k(activity, 1);
        k.setPadding(0, 0, 0, bm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(fi6.M0(2131748562, null));
        } else if (user != null) {
            textView.setText(fi6.a0(null, null, 2131748559, klc.k(user, true)));
        } else {
            textView.setText(fi6.M0(2131748560, null));
        }
        xyb.X(textView, vxb.d5, rxbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fi6.a0 ? 5 : 3) | 48);
        k.addView(textView, x2f.t(-2, -2, (fi6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            ib9 ib9Var = new ib9(activity, rxbVar);
            ib9Var.d = (byte) 42;
            ib9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            ib9Var.setTag(Integer.valueOf(i));
            a(ib9Var, vxb.a7, vxb.y5, rxbVar);
            ib9Var.b(strArr[i], iArr[0] == i);
            k.addView(ib9Var);
            ib9Var.setOnClickListener(new hg(iArr, k));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = fi6.M0(2131748561, null);
        } else {
            int i2 = vxb.F5;
            int f = rxbVar != null ? rxbVar.f(i2) : vxb.v0(null, i2, false);
            deVar.c0 = new una(activity, 0);
            deVar.d0 = f;
            deVar.e0 = -1;
            if (rxbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(fi6.M0(2131745093, null), new o(iArr, pl7Var, (byte) 7));
        alertDialog$Builder.h(fi6.M0(2131752564, null), null);
        return deVar;
    }

    public static vy0 C(final long j, final long j2, final rxb rxbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        vy0 i = zs8.i(eVar.getParentActivity(), false, 1, rxbVar);
        i.O = fi6.M0(2131747566, null);
        i.P = true;
        CharSequence[] charSequenceArr = {fi6.a0("MuteFor", null, 2131748023, fi6.G(1, "Hours", new Object[0])), fi6.a0("MuteFor", null, 2131748023, fi6.G(8, "Hours", new Object[0])), fi6.a0("MuteFor", null, 2131748023, fi6.G(2, "Days", new Object[0])), fi6.M0(2131748024, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: nh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                mx7.n(wkc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (m41.a(eVar2)) {
                    m41.z(eVar2, i3, 0, rxbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, rxb rxbVar, bk bkVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = vxb.d5;
        if (rxbVar != null) {
            v0 = rxbVar.f(i);
            v02 = rxbVar.f(vxb.b5);
            rxbVar.f(vxb.sj);
            rxbVar.f(vxb.wj);
            rxbVar.f(vxb.y8);
            rxbVar.f(vxb.A8);
            rxbVar.f(vxb.c6);
            v03 = rxbVar.f(vxb.Bi);
            v04 = rxbVar.f(vxb.xi);
            v05 = rxbVar.f(vxb.zi);
        } else {
            v0 = vxb.v0(null, i, false);
            v02 = vxb.v0(null, vxb.b5, false);
            vxb.v0(null, vxb.sj, false);
            vxb.v0(null, vxb.wj, false);
            vxb.v0(null, vxb.y8, false);
            vxb.v0(null, vxb.A8, false);
            vxb.v0(null, vxb.c6, false);
            v03 = vxb.v0(null, vxb.Bi, false);
            v04 = vxb.v0(null, vxb.xi, false);
            v05 = vxb.v0(null, vxb.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        rjd rjdVar = new rjd(context, rxbVar);
        Object obj = rjdVar.a;
        ((vy0) obj).u0 = false;
        int[] iArr = {30, 60, ov7.E1, ov7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qj qjVar = new qj(context, rxbVar, iArr);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(20);
        qjVar.setTextColor(v0);
        qjVar.setValue(0);
        byte b = 1;
        qjVar.setFormatter(new jh(iArr, b));
        lj ljVar = new lj(context, qjVar, b);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131748021, null));
        textView.setTextColor(v0);
        zu2.r(textView, 1, 20.0f);
        frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(qjVar, x2f.l(1.0f, 0, ov7.s4));
        qjVar.setOnValueChangedListener(new vg((byte) 18));
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        acVar.setBackgroundDrawable(vxb.g0(M, M, M, M, i2, i3, i3));
        acVar.setText(fi6.M0(2131753852, null));
        ljVar.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new wg((Object) iArr, (Object) qjVar, (Object) bkVar, (Object) rjdVar, (byte) 2));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = ljVar;
        vy0Var.show();
        vy0Var.o0(v02);
        vy0Var.H(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        HashMap hashMap = new HashMap();
        int i = vxb.F5;
        hashMap.put("info1", Integer.valueOf(vxb.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(vxb.v0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, vxb.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        deVar.X = true;
        alertDialog$Builder.j(fi6.M0(2131752000, null), null);
        deVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static de F(Activity activity, long j, final long j2, int i, final Runnable runnable, rxb rxbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ij7.s1(wkc.t0).Z3;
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
            charSequenceArr = new String[]{fi6.M0(2131747522, null), fi6.M0(2131747524, null), fi6.M0(2131747523, null), fi6.M0(2131747525, null), fi6.M0(2131747521, null)};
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
                charSequenceArr2[0] = fi6.M0(2131747524, null);
                charSequenceArr2[1] = fi6.M0(2131747523, null);
                charSequenceArr2[c] = fi6.M0(2131747525, null);
                charSequenceArr2[3] = fi6.M0(2131747521, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = fi6.M0(2131747524, null);
            charSequenceArr22[1] = fi6.M0(2131747523, null);
            charSequenceArr22[c] = fi6.M0(2131747525, null);
            charSequenceArr22[3] = fi6.M0(2131747521, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout k = zu2.k(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, rxbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            ib9 ib9Var = new ib9(activity, rxbVar);
            ib9Var.setPadding(bm.M(4.0f), i7, bm.M(4.0f), i7);
            ib9Var.setTag(Integer.valueOf(i8));
            a(ib9Var, vxb.a7, vxb.y5, rxbVar);
            ib9Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            k.addView(ib9Var);
            ib9Var.setOnClickListener(new View.OnClickListener() { // from class: sg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ij7.s1(wkc.t0).Z3.edit();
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
                        mx7.n(wkc.t0).f(j4, j2);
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
                        mx7.n(wkc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = fi6.M0(2131747548, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(fi6.M0(2131752564, null), null);
        return deVar;
    }

    public static void G(int i, long j, s83 s83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            hh hhVar = new hh(i, j, s83Var, context, photo);
            vy0 vy0Var = new vy0(1, (rxb) s83Var, context, true);
            vy0Var.G();
            vy0Var.O = fi6.M0(2131745852, null);
            vy0Var.P = true;
            CharSequence[] charSequenceArr = {fi6.M0(2131745861, null), fi6.M0(2131745867, null), fi6.M0(2131745860, null), fi6.M0(2131745869, null), fi6.M0(2131745866, null), fi6.M0(2131745864, null), fi6.M0(2131745863, null), fi6.M0(2131745865, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ih ihVar = new ih(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, s83Var, hhVar, (byte) 0);
            vy0Var.L = charSequenceArr;
            vy0Var.M = iArr;
            vy0Var.K = ihVar;
            vy0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ui] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v9 */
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
    public static rjd H(final Context context, final long j, long j2, int i, boolean z, final bk bkVar, Runnable runnable, ak akVar, rxb rxbVar) {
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
        yf7 yf7Var;
        int[] iArr2;
        final xi xiVar;
        t7 t7Var2;
        int i2;
        db9 db9Var;
        int i3;
        String[] strArr2;
        ab9 ab9Var;
        yf7 yf7Var2;
        ?? r4;
        int i4;
        final vy0 vy0Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = wkc.h(wkc.t0).e();
        final rjd rjdVar = new rjd(context, rxbVar);
        Object obj2 = rjdVar.a;
        ((vy0) obj2).u0 = false;
        final ly7 ly7Var = new ly7(context, rxbVar);
        int i5 = akVar.a;
        int i6 = akVar.c;
        int i7 = akVar.b;
        ly7Var.setTextColor(i5);
        ly7Var.setTextOffset(bm.M(10.0f));
        ly7Var.setItemCount(5);
        final xi xiVar2 = new xi(context, rxbVar);
        xiVar2.setWrapSelectorWheel(true);
        xiVar2.setAllItemsCount(24);
        xiVar2.setItemCount(5);
        xiVar2.setTextColor(i5);
        xiVar2.setTextOffset(-bm.M(10.0f));
        final yi yiVar = new yi(context, rxbVar);
        yiVar.setWrapSelectorWheel(true);
        yiVar.setAllItemsCount(60);
        yiVar.setItemCount(5);
        yiVar.setTextColor(i5);
        yiVar.setTextOffset(-bm.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? uiVar = new ui(context, ly7Var, xiVar2, yiVar, (byte) 1);
        uiVar.setClipToPadding(false);
        uiVar.setClipChildren(false);
        uiVar.setOrientation(1);
        frameLayout2.addView(uiVar, x2f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        uiVar.addView(frameLayout4, x2f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(fi6.M0(2131745148, null));
        } else {
            r22 = 0;
            textView.setText(fi6.M0(2131745499, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout4.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!ri3.D(j) || j == e || (X1 = ij7.s1(wkc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = uiVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            t7Var = null;
        } else {
            String k = klc.k(X1, true);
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
            r8 = uiVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            t7Var = new t7(context, null, 0, akVar.a, false, rxbVar);
            context2 = context;
            t7Var.setLongClickEnabled(z2);
            t7Var.setSubMenuOpenSide(2);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setBackground(vxb.c0(i6, 1, -1));
            viewGroup2.addView(t7Var, x2f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var.g(1, fi6.a0(null, null, 2131745490, str));
            t7Var.setContentDescription(fi6.M0(2131754834, null));
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, akVar, b));
            t7Var.setDelegate(new cf((Object) bkVar, (Object) zArr, (Object) rjdVar, (byte) 0));
        }
        db9 db9Var2 = new db9(context2);
        ab9 ab9Var2 = new ab9(R.raw.notify_toggle, bm.M(24.0f), bm.M(24.0f), true, null);
        ab9Var2.F(true);
        ab9Var2.h = true;
        ab9Var2.start();
        ab9Var2.I(40);
        ab9Var2.L(40);
        db9Var2.setScaleType(ImageView.ScaleType.CENTER);
        db9Var2.setAnimation(ab9Var2);
        db9Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        db9Var2.setBackground(vxb.c0(i6, 1, -1));
        viewGroup2.addView(db9Var2, x2f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
        ly7Var.setMinValue(0);
        ly7Var.setMaxValue(365);
        ly7Var.setWrapSelectorWheel(false);
        ly7Var.setFormatter(new e((byte) 18));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        jy7 jy7Var = new jy7() { // from class: sf
            @Override // jy7
            public final void k(ly7 ly7Var2, int i8) {
                dk.g(ac.this, null, 0L, 0L, j4 == j ? 1 : 0, ly7Var, xiVar2, yiVar);
            }
        };
        ly7Var.setOnValueChangedListener(jy7Var);
        xiVar2.setMinValue(0);
        xiVar2.setMaxValue(23);
        t7 t7Var3 = t7Var;
        linearLayout.addView(xiVar2, x2f.l(0.2f, 0, ov7.s4));
        xiVar2.setFormatter(new e((byte) 20));
        xiVar2.setOnValueChangedListener(jy7Var);
        yiVar.setMinValue(0);
        yiVar.setMaxValue(59);
        yiVar.setValue(0);
        yiVar.setFormatter(new e((byte) 21));
        linearLayout.addView(yiVar, x2f.l(0.3f, 0, ov7.s4));
        yiVar.setOnValueChangedListener(jy7Var);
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
                yiVar.setValue(calendar.get(12));
                xiVar2.setValue(calendar.get(11));
                ly7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, ly7Var, xiVar2, yiVar);
        if (ConnectionsManager.getInstance(wkc.t0).isTestBackend()) {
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
            strArr[0] = fi6.M0(2131748218, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = fi6.M0(2131748220, null);
            strArr[4] = fi6.M0(2131748217, null);
            strArr[5] = fi6.M0(2131748221, null);
            strArr[6] = fi6.M0(2131748219, null);
            strArr[7] = fi6.M0(2131748223, null);
            strArr[8] = fi6.M0(2131748222, null);
            strArr[9] = fi6.M0(2131748216, null);
            yf7Var = null;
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
            yf7Var = null;
            strArr[0] = fi6.M0(2131748218, null);
            strArr[1] = fi6.M0(2131748220, null);
            strArr[c2] = fi6.M0(2131748217, null);
            strArr[3] = fi6.M0(2131748221, null);
            strArr[4] = fi6.M0(2131748219, null);
            strArr[5] = fi6.M0(2131748223, null);
            strArr[6] = fi6.M0(2131748222, null);
            strArr[7] = fi6.M0(2131748216, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            xiVar = xiVar2;
            t7Var2 = t7Var3;
            i2 = i7;
            db9Var = db9Var2;
            i3 = 0;
            strArr2 = strArr3;
            ab9Var = ab9Var2;
            yf7Var2 = yf7Var;
            r4 = yf7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int s = vxb.s(i2, vxb.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = vxb.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            int M = bm.M(14.0f);
            int s2 = vxb.s(s, p1);
            textView2.setBackground(vxb.g0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            xiVar = xiVar2;
            i3 = 0;
            t7Var2 = t7Var3;
            db9Var = db9Var2;
            ab9Var = ab9Var2;
            yf7Var2 = new yf7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            yf7Var2.run();
            frameLayout5.addView(textView2, x2f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, x2f.o(-1, -2));
            yf7Var = textView2;
            r4 = frameLayout5;
        }
        acVar.setPadding(bm.M(34.0f), i3, bm.M(34.0f), i3);
        acVar.setGravity(17);
        acVar.setTextColor(akVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int i8 = akVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        acVar.setBackground(nxb.e(i8, fArr));
        r8.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: ng
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                ly7 ly7Var2 = ly7Var;
                xi xiVar3 = xiVar;
                yi yiVar2 = yiVar;
                boolean g = dk.g(null, null, 0L, 0L, i10, ly7Var2, xiVar3, yiVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ly7Var2.getValue());
                calendar4.set(11, xiVar3.getValue());
                calendar4.set(12, yiVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                bkVar.H((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((vy0) rjdVar.a).w0.run();
            }
        });
        vy0 vy0Var2 = (vy0) obj3;
        vy0Var2.N = viewGroup;
        vy0Var2.show();
        vy0Var2.setOnDismissListener(new qg(runnable, zArr4));
        vy0Var2.o0(i9);
        vy0Var2.H(i9);
        if (yf7Var != null) {
            i4 = 1;
            vy0Var = vy0Var2;
            yf7Var.setOnClickListener(new sh(frameLayout, rxbVar, vy0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, yf7Var2));
        } else {
            i4 = 1;
            vy0Var = vy0Var2;
        }
        final sm5[] sm5VarArr = new sm5[i4];
        final t7 t7Var4 = t7Var2;
        final ab9 ab9Var3 = ab9Var;
        db9Var.setOnClickListener(new View.OnClickListener() { // from class: re
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b2 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                ab9 ab9Var4 = ab9Var3;
                int i10 = ab9Var4.b0;
                if (z3) {
                    if (i10 < 40) {
                        ab9Var4.I(40);
                    }
                    ab9Var4.L(80);
                    ab9Var4.start();
                } else {
                    if (i10 >= 40) {
                        ab9Var4.I(0);
                    }
                    ab9Var4.L(40);
                    ab9Var4.start();
                }
                sm5[] sm5VarArr2 = sm5VarArr;
                sm5 sm5Var = sm5VarArr2[0];
                if (sm5Var != null) {
                    sm5Var.f(true);
                    sm5VarArr2[0] = null;
                }
                ij7 s1 = ij7.s1(wkc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ij7.s1(wkc.t0).M0(Long.valueOf(-j6));
                sm5 sm5Var2 = new sm5(context, 3);
                sm5VarArr2[0] = sm5Var2;
                sm5Var2.s();
                sm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                sm5Var2.r(20.0f);
                sm5Var2.t(bm.M(12.0f), bm.M(4.0f), vxb.p1(0.25f, -16777216));
                if (bf2.V(M02)) {
                    M0 = fi6.M0(zArr5[0] ? 2131745494 : 2131745498, null);
                } else if (M02 != null || X12 == null) {
                    M0 = fi6.M0(zArr5[0] ? 2131745492 : 2131745496, null);
                } else if (j6 == j4) {
                    M0 = fi6.M0(zArr5[0] ? 2131745491 : 2131745495, null);
                } else {
                    M0 = fi6.a0(null, null, zArr5[0] ? 2131745493 : 2131745497, klc.l(X12));
                }
                sm5Var2.u(M0);
                sm5Var2.d = 5000L;
                sm5Var2.o(1.0f, -((t7Var4 != null ? 42 : -8) + 20));
                sm5Var2.r0 = new oh(sm5Var2, b2);
                vy0 vy0Var3 = vy0Var;
                vy0Var3.b.setClipToPadding(false);
                vy0Var3.b.setClipChildren(false);
                vy0Var3.b.addView(sm5Var2, x2f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                sm5Var2.w();
            }
        });
        return rjdVar;
    }

    public static rjd I(Context context, long j, bk bkVar, rxb rxbVar) {
        return H(context, j, -1L, 0, false, bkVar, null, new ak(rxbVar), rxbVar);
    }

    public static void J(Context context, long j, bk bkVar) {
        H(context, j, -1L, 0, false, bkVar, null, new ak(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, rxb rxbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        if (str == null) {
            str = fi6.M0(R.string.AppName, null);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new oe(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static de M(Context context, rxb rxbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = charSequence;
        alertDialog$Builder.j(str2, new oe(runnable, (byte) 4));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        return deVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, rxb rxbVar, ul7 ul7Var) {
        rxb a1 = vxb.a1(rxbVar);
        Activity X = bm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        ck ckVar = new ck(context);
        ckVar.setTextSize(1, 16.0f);
        int i2 = vxb.d5;
        xyb.X(ckVar, i2, a1);
        xyb.D(ckVar, vxb.Gi, a1);
        ckVar.setHint(str3);
        ckVar.setFocusable(true);
        ckVar.setInputType(147457);
        ckVar.setImeOptions(6);
        ckVar.setMaxLines(10);
        ckVar.setPadding(bm.M(16.0f), bm.M(11.0f), bm.M(16.0f), bm.M(11.0f));
        ckVar.setCursorWidth(1.5f);
        ckVar.B(vxb.k6, a1);
        if (str4 != null) {
            ckVar.setText(str4);
        }
        ckVar.setOnEditorActionListener(new vf(ckVar, i, ul7Var, deVarArr, currentFocus, (byte) 0));
        ckVar.addTextChangedListener(new aj(i, ckVar));
        ShapeDrawable Y = vxb.Y(bm.M(22.0f), vxb.p1(0.06f, vxb.u0(i2, a1)));
        tyb K = xyb.K(0.06f, i2);
        ckVar.setBackground(Y);
        xyb.j(ckVar, Y, K, null, a1);
        LinearLayout i3 = ms9.i(context, 1);
        i3.addView(ckVar, x2f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new wf(ckVar, i, ul7Var, b));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new e((byte) 19));
        deVarArr[0] = deVar;
        if (eVar != null) {
            bm.X2(X, eVar.getClassGuid());
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        deVar2.setOnDismissListener(new xf(ckVar, eVar, X, b));
        deVarArr[0].setOnShowListener(new yf(ckVar, b));
        deVarArr[0].show();
        ckVar.setSelection(ckVar.getText().length());
    }

    public static void P(Context context, e eVar, rxb rxbVar, ul7 ul7Var) {
        O(context, eVar, fi6.M0(2131744359, null), fi6.M0(2131744366, null), fi6.M0(2131744340, null), null, 12, fi6.M0(2131751712, null), rxbVar, ul7Var);
    }

    public static rjd Q(Context context, long j, final bk bkVar, rxb rxbVar, int i) {
        int i2;
        int i3;
        int v0 = vxb.v0(null, vxb.d5, false);
        int v02 = vxb.v0(null, vxb.b5, false);
        vxb.v0(null, vxb.sj, false);
        vxb.v0(null, vxb.wj, false);
        vxb.v0(null, vxb.y8, false);
        vxb.v0(null, vxb.A8, false);
        int i4 = vxb.c6;
        vxb.v0(null, i4, false);
        int v03 = vxb.v0(null, vxb.Bi, false);
        int v04 = vxb.v0(null, vxb.xi, false);
        vxb.v0(null, vxb.zi, false);
        if (context == null) {
            return null;
        }
        final rjd rjdVar = new rjd(context, rxbVar);
        Object obj = rjdVar.a;
        ((vy0) obj).u0 = false;
        final ly7 ly7Var = new ly7(context, rxbVar);
        ly7Var.setTextColor(v0);
        ly7Var.setTextOffset(bm.M(10.0f));
        ly7Var.setItemCount(5);
        final vj vjVar = new vj(context, rxbVar);
        vjVar.setWrapSelectorWheel(true);
        vjVar.setAllItemsCount(24);
        vjVar.setItemCount(5);
        vjVar.setTextColor(v0);
        vjVar.setTextOffset(-bm.M(10.0f));
        final wj wjVar = new wj(context, rxbVar);
        wjVar.setWrapSelectorWheel(true);
        wjVar.setAllItemsCount(60);
        wjVar.setItemCount(5);
        wjVar.setTextColor(v0);
        wjVar.setTextOffset(-bm.M(34.0f));
        ui uiVar = new ui(context, ly7Var, vjVar, wjVar, (byte) 7);
        uiVar.setOrientation(1);
        LinearLayout i5 = ms9.i(context, 1);
        uiVar.addView(i5, x2f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(i == 1 ? 2131743930 : 2131746737, null));
        textView.setTextColor(v0);
        zu2.r(textView, 1, 20.0f);
        i5.addView(textView, x2f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new s8((byte) 2));
        TextView textView2 = new TextView(context);
        xyb.X(textView2, vxb.t6, rxbVar);
        zu2.p(14.0f, 1, 2131746736, textView2, null);
        i5.addView(textView2, x2f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new s8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(1);
        ev2 ev2Var = ij7.s1(wkc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ev2Var.g(timeUnit) << 1;
        final long g2 = ij7.s1(wkc.t0).n4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
        ly7Var.setMinValue(0);
        ly7Var.setMaxValue(365);
        ly7Var.setWrapSelectorWheel(false);
        ly7Var.setFormatter(new te(i6, (byte) 1));
        final int i7 = i == 1 ? 5 : 3;
        jy7 jy7Var = new jy7() { // from class: og
            @Override // jy7
            public final void k(ly7 ly7Var2, int i8) {
                dk.g(ac.this, null, g, g2, i7, ly7Var, vjVar, wjVar);
            }
        };
        ly7Var.setOnValueChangedListener(jy7Var);
        vjVar.setMinValue(0);
        vjVar.setMaxValue(23);
        linearLayout.addView(vjVar, x2f.l(0.2f, 0, ov7.s4));
        vjVar.setFormatter(new e((byte) 23));
        vjVar.setOnValueChangedListener(jy7Var);
        wjVar.setMinValue(0);
        wjVar.setMaxValue(59);
        wjVar.setValue(0);
        wjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(wjVar, x2f.l(0.3f, 0, ov7.s4));
        wjVar.setOnValueChangedListener(jy7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = v02;
            i3 = i4;
        } else {
            long j2 = 1000 * j;
            i2 = v02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                wjVar.setValue(calendar.get(12));
                vjVar.setValue(calendar.get(11));
                ly7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i7, ly7Var, vjVar, wjVar);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(v03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        acVar.setBackground(nxb.e(v04, 8.0f));
        uiVar.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i8 = i7;
        acVar.setOnClickListener(new View.OnClickListener() { // from class: pg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i8;
                ly7 ly7Var2 = ly7Var;
                vj vjVar2 = vjVar;
                wj wjVar2 = wjVar;
                boolean g3 = dk.g(null, null, j3, j4, b, ly7Var2, vjVar2, wjVar2);
                long epochMilli = LocalDate.now().plusDays(ly7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, vjVar2.getValue());
                calendar2.set(12, wjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                bkVar.H((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((vy0) rjdVar.a).w0.run();
            }
        });
        h9f.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar2.setGravity(17);
        acVar2.setText(fi6.M0(i == 1 ? 2131748182 : 2131746734, null));
        acVar2.setTextColor(v04);
        acVar2.setTextSize(1, 14.0f);
        int M = bm.M(8.0f);
        int i9 = vxb.X5;
        int v05 = vxb.v0(null, i9, false);
        int v06 = vxb.v0(null, i3, false);
        tv9 g0 = vxb.g0(M, M, M, M, v05, v06, v06);
        tyb M2 = xyb.M(i9);
        tyb M3 = xyb.M(i3);
        acVar2.setBackground(g0);
        xyb.j(acVar2, g0, M2, M3, null);
        uiVar.addView(acVar2, x2f.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new c0(zArr, bkVar, rjdVar, (byte) 3));
        h9f.b(acVar2, 0.02f, 1.2f);
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = uiVar;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(zArr));
        vy0Var.o0(i2);
        vy0Var.H(i2);
        return rjdVar;
    }

    public static de R(e eVar, rxb rxbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        dd6 dd6Var = new dd6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(fi6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new pj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        dd6Var.setText(spannableString);
        dd6Var.setTextSize(1, 16.0f);
        xyb.G(dd6Var, vxb.e5, rxbVar);
        xyb.C(dd6Var, vxb.f5, rxbVar);
        dd6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        dd6Var.setMovementMethod(new xl(b));
        xyb.X(dd6Var, vxb.d5, rxbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, eVar.getParentActivity());
        alertDialog$Builder.n(dd6Var);
        String M0 = fi6.M0(2131753971, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(fi6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        return deVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, rxb rxbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        alertDialog$Builder.a.S = fi6.M0(2131748305, null);
        ly7 ly7Var = new ly7(context, null);
        ly7Var.setMinValue(0);
        ly7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ly7Var.setValue(i);
        } else if (i == 30) {
            ly7Var.setValue(16);
        } else if (i == 60) {
            ly7Var.setValue(17);
        } else if (i == 3600) {
            ly7Var.setValue(18);
        } else if (i == 86400) {
            ly7Var.setValue(19);
        } else if (i == 604800) {
            ly7Var.setValue(20);
        } else if (i == 0) {
            ly7Var.setValue(0);
        }
        ly7Var.setFormatter(new vg((byte) 8));
        alertDialog$Builder.n(ly7Var);
        alertDialog$Builder.g(fi6.M0(2131751313, null), new o(encryptedChat, ly7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, uxb uxbVar, txb txbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ck ckVar = new ck(parentActivity);
        String str2 = null;
        ckVar.setBackground(null);
        xyb.F(ckVar, vxb.o5, vxb.p5, vxb.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = fi6.M0(2131747969, null);
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(fi6.M0(2131751712, null), new gja((byte) 3));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(bm.V2(fi6.M0(2131751073, null)));
        } else {
            textView.setText(fi6.M0(2131751074, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
        int i3 = vxb.d5;
        xyb.X(textView, i3, null);
        linearLayout.addView(textView, x2f.o(-1, -2));
        ckVar.setTextSize(1, 16.0f);
        xyb.X(ckVar, i3, null);
        ckVar.setMaxLines(1);
        ckVar.setLines(1);
        ckVar.setInputType(16385);
        ckVar.setGravity(51);
        ckVar.setSingleLine(true);
        ckVar.setImeOptions(6);
        ckVar.B(vxb.A6, null);
        ckVar.setCursorSize(bm.M(20.0f));
        ckVar.setCursorWidth(1.5f);
        ckVar.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView(ckVar, x2f.t(-1, 36, 51, 24, 6, 24, 0));
        ckVar.setOnEditorActionListener(new gi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        o40.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        o40.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        o40.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        o40.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        o40.s(16711680, hashMap, "Red", 16711807, "Rose");
        o40.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        o40.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        o40.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        o40.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        o40.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        o40.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        o40.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        o40.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        o40.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        o40.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        o40.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        o40.s(65280, hashMap, "Green", 43115, "Jade");
        o40.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        o40.s(776785, hashMap, "Malachite", 10026904, "Mint");
        o40.s(11394989, hashMap, "Moss", 3234721, "Azure");
        o40.s(ov7.d4, hashMap, "Blue", 18347, "Cobalt");
        o40.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        o40.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        o40.s(128, hashMap, "Navy", 3101086, "Sapphire");
        o40.s(7788522, hashMap, "Sky", 32896, "Teal");
        o40.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        o40.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        o40.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        o40.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        o40.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        o40.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        o40.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        o40.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        o40.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        o40.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        o40.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        o40.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        o40.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        o40.s(15653316, hashMap, "Almond", 16776656, "Cream");
        o40.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        o40.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        o40.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        o40.s(16777215, hashMap, "White", 8421504, "Gray");
        o40.s(0, hashMap, "Black", 15266260, "Chrome");
        o40.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        o40.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        o40.s(2499381, hashMap, "Steel", 5220413, "Apple");
        o40.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        o40.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        txb i4 = txbVar == null ? vxb.A0().i(false) : txbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = bm.q(vxb.p0())[0];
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
            str = a37.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        ckVar.setText(str);
        ckVar.setSelection(ckVar.length());
        yf yfVar = new yf(ckVar, b);
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(yfVar);
        eVar.showDialog(deVar);
        ckVar.requestFocus();
        deVar.d(-1).setOnClickListener(new hi(eVar, ckVar, txbVar, uxbVar, deVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, qmc qmcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int v0 = vxb.v0(null, vxb.d5, false);
        int v02 = vxb.v0(null, vxb.b5, false);
        vxb.v0(null, vxb.sj, false);
        vxb.v0(null, vxb.wj, false);
        vxb.v0(null, vxb.y8, false);
        vxb.v0(null, vxb.A8, false);
        vxb.v0(null, vxb.c6, false);
        vxb.v0(null, vxb.Bi, false);
        vxb.v0(null, vxb.xi, false);
        vxb.v0(null, vxb.zi, false);
        final byte b2 = 1;
        vy0 i4 = zs8.i(activity, false, 1, null);
        i4.u0 = false;
        ti tiVar = new ti(activity, null);
        ui uiVar = new ui(activity, tiVar);
        uiVar.setOrientation(0);
        uiVar.setWeightSum(1.0f);
        tiVar.setAllItemsCount(24);
        tiVar.setItemCount(5);
        tiVar.setTextColor(v0);
        tiVar.setGravity(5);
        tiVar.setTextOffset(-bm.M(12.0f));
        vi viVar = new vi(activity, null);
        viVar.setWrapSelectorWheel(true);
        viVar.setAllItemsCount(60);
        viVar.setItemCount(5);
        viVar.setTextColor(v0);
        viVar.setGravity(3);
        viVar.setTextOffset(bm.M(12.0f));
        final dh dhVar = new dh(i2, i3, tiVar, viVar, i, uiVar);
        uiVar.addView(tiVar, x2f.l(0.5f, 0, ov7.s4));
        tiVar.setFormatter(new vg((byte) 9));
        tiVar.setOnValueChangedListener(new jy7() { // from class: eh
            @Override // jy7
            public final void k(ly7 ly7Var, int i5) {
                byte b3 = b;
                dh dhVar2 = dhVar;
                switch (b3) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        uiVar.addView(viVar, x2f.l(0.5f, 0, ov7.s4));
        viVar.setFormatter(new vg((byte) 10));
        viVar.setOnValueChangedListener(new jy7() { // from class: eh
            @Override // jy7
            public final void k(ly7 ly7Var, int i5) {
                byte b3 = b2;
                dh dhVar2 = dhVar;
                switch (b3) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        dhVar.a(Boolean.FALSE);
        wi wiVar = new wi(activity, tiVar, viVar);
        wiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 8));
        wiVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
        wiVar.addView(uiVar, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o61 o61Var = new o61(null, activity, true);
        o61Var.setRoundRadius(24);
        o61Var.i(fi6.M0(2131745306, null), false, true);
        o61Var.setOnClickListener(new g5(r1, b2));
        wiVar.addView(o61Var, x2f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = wiVar;
        i4.show();
        i4.setOnDismissListener(new xf(qmcVar, tiVar, viVar, b2));
        i4.o0(v02);
        i4.H(v02);
        vy0[] vy0VarArr = {i4};
    }

    public static de V(Activity activity, final long j, final long j2, String str, final Runnable runnable, rxb rxbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = ij7.s1(wkc.t0).Z3;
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
            strArr = new String[]{fi6.M0(2131743171, null), fi6.M0(2131745000, null), fi6.M0(2131748441, null), fi6.M0(2131743170, null)};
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
            strArr = new String[]{fi6.M0(2131743170, null), fi6.M0(2131743171, null), fi6.M0(2131745000, null), fi6.M0(2131748441, null), fi6.M0(2131747463, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout k = zu2.k(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            ib9 ib9Var = new ib9(activity, rxbVar);
            ib9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            ib9Var.setTag(Integer.valueOf(i3));
            a(ib9Var, vxb.a7, vxb.y5, rxbVar);
            ib9Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            k.addView(ib9Var);
            ib9Var.setOnClickListener(new View.OnClickListener() { // from class: jg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ij7.s1(wkc.t0).Z3.edit();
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
                        mx7.n(wkc.t0).f(j3, j2);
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
                            mx7.n(wkc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            mx7.n(wkc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = wkc.t0;
                            if (equals) {
                                mx7.n(i6).g(4);
                            } else {
                                mx7.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = fi6.M0(2131743172, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(fi6.M0(2131752564, null), null);
        return deVar;
    }

    public static de W(Context context, rxb rxbVar, String[] strArr, int i, String str, String str2, fw2 fw2Var) {
        rxb rxbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    rxbVar2 = rxbVar;
                    z = true;
                    break;
                }
            }
        }
        rxbVar2 = rxbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, context);
        int i2 = vxb.F5;
        alertDialog$Builder.l(i, 72, vxb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        alertDialog$Builder.j(fi6.M0(z ? 2131746942 : 2131752884, null), new ug(z, (Object) context, (Object) atomicBoolean, (Object) fw2Var, (byte) 0));
        alertDialog$Builder.g(fi6.M0(2131752879, null), new o(atomicBoolean, fw2Var, (byte) 6));
        deVar.setOnDismissListener(new bg(atomicBoolean, fw2Var, b));
        return deVar;
    }

    public static void X(int i, long j, int i2, qmc qmcVar) {
        Y(i, j, i2, qmcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, qmc qmcVar, long j2) {
        rxb s83Var;
        rxb rxbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = ij7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = ri3.j(ij7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        a7b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            qmcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final we weVar = new we(i, j3, j, qmcVar, j4, (byte) 1);
        if (j4 <= ij7.s1(i).a4.getLong(zs8.n(j, "ask_paid_message_", "_price"), 0L)) {
            weVar.run();
            return true;
        }
        Activity v0 = bm.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                rxbVar = null;
                String r = ri3.r(i, j);
                if (bf2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, fi6.M0(2131748272, null), spannableStringBuilder, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qmc() { // from class: gf
                    @Override // qmc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ij7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(zs8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            a7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        bm.f3(weVar);
                    }
                }, rxbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                s83Var = S.getResourceProvider();
                rxbVar = s83Var;
                String r2 = ri3.r(i, j);
                if (bf2.o0(i, j)) {
                    r2 = ms4.h(i, j);
                } else if (S instanceof gw1) {
                    gw1 gw1Var = (gw1) S;
                    if (gw1Var.v4 && gw1Var.a() == j && (chat = gw1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = ri3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) bm.V2(fi6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) bm.V2(fi6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) bm.V2(fi6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, fi6.M0(2131748272, null), spannableStringBuilder2, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qmc() { // from class: gf
                            @Override // qmc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = ij7.s1(i4).a4.edit();
                                    long j5 = j;
                                    edit.putLong(zs8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    a7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                bm.f3(weVar);
                            }
                        }, rxbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, fi6.M0(2131748272, null), spannableStringBuilder22, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qmc() { // from class: gf
                    @Override // qmc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ij7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(zs8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            a7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        bm.f3(weVar);
                    }
                }, rxbVar, true);
                return true;
            }
        }
        s83Var = new s83();
        rxbVar = s83Var;
        String r22 = ri3.r(i, j);
        if (bf2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, fi6.M0(2131748272, null), spannableStringBuilder222, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new qmc() { // from class: gf
            @Override // qmc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = ij7.s1(i4).a4.edit();
                    long j5 = j;
                    edit.putLong(zs8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    a7b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                bm.f3(weVar);
            }
        }, rxbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, qmc qmcVar) {
        rxb s83Var;
        rxb rxbVar;
        if (arrayList.isEmpty()) {
            qmcVar.a(new HashMap());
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
            long M1 = ij7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = ri3.j(ij7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            a7b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && ij7.s1(i).a4.getLong(zs8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            qmcVar.a(hashMap);
            return false;
        }
        Activity v0 = bm.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                rxbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fi6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, fi6.M0(2131748272, null), spannableStringBuilder, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, rxbVar, qmcVar, v0, arrayList, hashMap), rxbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                s83Var = S.getResourceProvider();
                rxbVar = s83Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) bm.V2(fi6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fi6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, fi6.M0(2131748272, null), spannableStringBuilder2, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, rxbVar, qmcVar, v0, arrayList, hashMap), rxbVar, true);
                return true;
            }
        }
        s83Var = new s83();
        rxbVar = s83Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) bm.V2(fi6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) bm.V2(fi6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fi6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, fi6.M0(2131748272, null), spannableStringBuilder22, fi6.M0(2131748285, null), fi6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, rxbVar, qmcVar, v0, arrayList, hashMap), rxbVar, true);
        return true;
    }

    public static void a(ib9 ib9Var, int i, int i2, rxb rxbVar) {
        for (int i3 = 0; i3 < ib9Var.getChildCount(); i3++) {
            View childAt = ib9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                xyb.O((RadioButton) childAt, i, i2, rxbVar);
                return;
            }
        }
        ib9Var.a(vxb.u0(i, rxbVar), vxb.u0(i2, rxbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ij7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = ri3.j(ij7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > ij7.s1(i).a4.getLong(zs8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3) {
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
        ly7Var3.setMaxValue(i5);
        ly7Var3.setMinValue(i2);
        int value = ly7Var3.getValue();
        ly7Var2.setMaxValue(value == i5 ? i6 : 11);
        ly7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = ly7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        ly7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        ly7Var.setMinValue(i);
    }

    public static void b0(ck ckVar, de deVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            bm.w1(ckVar);
            String obj = ckVar.getText().toString();
            int i = vxb.a;
            uxb uxbVar = new uxb();
            uxbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            uxbVar.a = obj;
            vxb.e0 = vxb.Z0(vxb.I.j0);
            uxbVar.F = wkc.t0;
            vxb.v1(uxbVar, true, true, false);
            ov7.e().k(ov7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), uxbVar);
            deVar.dismiss();
            SharedPreferences e1 = ij7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), fi6.M0(2131751669, null), 1).show();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public static long c(o61 o61Var, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, ly7 ly7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ly7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ly7Var2.getValue() - 120) % 12);
        ly7Var.setMinValue(1);
        ly7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ly7Var.getValue();
        int value3 = ly7Var3.getValue();
        int value4 = ly7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (o61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            o61Var.setText(fi6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static de c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = a7b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = ri3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = ri3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = ri3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = ri3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = ri3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        a7b.v(i, false).n(new Runnable() { // from class: mh
                            @Override // java.lang.Runnable
                            public final void run() {
                                rxb s83Var;
                                Activity v0 = bm.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        s83Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        s83Var = S.getResourceProvider();
                                    }
                                    rxb rxbVar = s83Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new v8b(v0, rxbVar, l, 13, ri3.r(i2, j2), new vc((byte) 10), j2).show();
                                }
                                s83Var = new s83();
                                rxb rxbVar2 = s83Var;
                                int i22 = i;
                                long j22 = j;
                                new v8b(v0, rxbVar2, l, 13, ri3.r(i22, j22), new vc((byte) 10), j22).show();
                            }
                        }, true, true);
                        return null;
                    }
                }
                j = m;
                if (l > 0) {
                }
            } else {
                if (tL_error.text.equals("JOIN_GUARD_TIMEOUT")) {
                    r0(eVar, fi6.M0(2131749087, null), fi6.M0(2131749088, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = ri3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = klc.k(ij7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, fi6.M0(2131748257, null), fi6.a0(null, null, 2131748258, str2), null);
                    ij7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748973, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748965, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748979, null), null);
                            return null;
                        }
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748980, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748976, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748978, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748975, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748977, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, fi6.M0(2131748974, null), fi6.M0(2131748972, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, fi6.M0(2131748974, null), fi6.M0(2131751064, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, fi6.M0(2131748900, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, fi6.M0(2131750641, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), fi6.M0(2131743378, null), true);
                            return null;
                        }
                        r0(Q2, null, fi6.M0(2131751064, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = ov7.O0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new za6(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new c7c(0));
                                return null;
                            }
                            eVar.presentFragment(new c7c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            ov7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new za6(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new c7c(2));
                                return null;
                            }
                            e eVar2 = Q3;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar2);
                                return null;
                            }
                            e0(tL_error, eVar2, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                            e Q4 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q4.getParentActivity() != null) {
                                    Q4.showDialog(new za6(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new c7c(2));
                                return null;
                            }
                            e eVar3 = Q4;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar3);
                                return null;
                            }
                            e0(tL_error, eVar3, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_messages_editMessage) {
                            if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                if (eVar != null) {
                                    r0(eVar, null, fi6.M0(2131751230, null), null);
                                    return null;
                                }
                                t0(fi6.M0(2131751230, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? ri3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? ri3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? ri3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? ri3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? ri3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? ri3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? ri3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            ov7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            ov7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(fi6.M0(2131748247, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? ij7.s1(i).M0(Long.valueOf(-m3)) : null;
                                String str7 = tL_error.text;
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
                                    Method dump skipped, instructions count: 2628
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: dk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):de");
                            }

                            public static void d(ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                ly7Var3.setMinValue(i2);
                                int value = ly7Var3.getValue();
                                ly7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = ly7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                ly7Var.setMinValue(i);
                            }

                            public static void d0(Context context, rxb rxbVar, String str, TLRPC.WebPage webPage, final qmc qmcVar, y72 y72Var) {
                                Activity X = bm.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final de[] deVarArr = new de[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                                String M0 = fi6.M0(2131746795, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = fi6.M0(2131746796, null);
                                final hj hjVar = new hj(context);
                                hjVar.setTextSize(1, 16.0f);
                                int i = vxb.d5;
                                xyb.X(hjVar, i, rxbVar);
                                xyb.D(hjVar, vxb.Gi, rxbVar);
                                hjVar.setHint(fi6.M0(2131746794, null));
                                hjVar.setInputType(17);
                                hjVar.setImeOptions(6);
                                hjVar.setMaxLines(10);
                                hjVar.setSingleLine(false);
                                hjVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
                                hjVar.setCursorWidth(1.5f);
                                hjVar.B(vxb.k6, rxbVar);
                                if (str != null) {
                                    hjVar.setText(str);
                                    hjVar.setSelection(str.length());
                                }
                                hjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: bh
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        hj hjVar2 = hj.this;
                                        String trim = hjVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : dk.a.matcher(trim.trim()).matches())) {
                                            bm.C3(hjVar2);
                                            return true;
                                        }
                                        qmcVar.a(trim);
                                        de deVar2 = deVarArr[0];
                                        if (deVar2 != null) {
                                            deVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable Y = vxb.Y(bm.M(22.0f), vxb.p1(0.06f, vxb.u0(i, rxbVar)));
                                tyb K = xyb.K(0.06f, i);
                                hjVar.setBackground(Y);
                                xyb.j(hjVar, Y, K, null, rxbVar);
                                LinearLayout i2 = ms9.i(context, 1);
                                i2.addView(hjVar, x2f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i3 = s8d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    s8d s8dVar = new s8d(context, rxbVar);
                                    s8dVar.setWebPage(webPage);
                                    i2.addView(s8dVar, x2f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(i2);
                                deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                                alertDialog$Builder.j(fi6.M0(2131751313, null), new o(hjVar, qmcVar, (byte) 8));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), new vg((byte) 7));
                                if (y72Var != null) {
                                    alertDialog$Builder.h(fi6.M0(2131751557, null), new m0(y72Var, (byte) 14));
                                }
                                deVarArr[0] = deVar;
                                deVar.k0 = false;
                                deVar.setOnDismissListener(new o1(hjVar, (byte) 2));
                                deVarArr[0].setOnShowListener(new ch(hjVar, b));
                                deVarArr[0].show();
                                TextView textView = (TextView) deVarArr[0].d(-3);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                }
                            }

                            public static void e(TextView textView, ly7 ly7Var, fj fjVar, gj gjVar) {
                                int value = ly7Var.getValue();
                                int value2 = fjVar.getValue();
                                int value3 = gjVar.getValue();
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
                                textView.setText(fi6.a0(null, null, 2131746816, fi6.a0(null, null, 2131746815, i > 0 ? fi6.G(i, "Days", new Object[0]) : "", i2 > 0 ? fi6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? fi6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                de deVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = fi6.M0(R.string.AppName, null);
                                deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 1;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        deVar.U = fi6.M0(2131748476, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        deVar.U = fi6.M0(2131746234, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        deVar.U = fi6.M0(2131751707, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            deVar.U = fi6.M0(2131749110, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131752230, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        deVar.U = fi6.M0(2131743286, null);
                                        break;
                                    case "PEER_FLOOD":
                                        deVar.U = fi6.M0(2131747772, null);
                                        alertDialog$Builder.g(fi6.M0(2131748042, null), new i6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            deVar.U = fi6.M0(2131749108, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            deVar.U = fi6.M0(2131754470, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        deVar.U = fi6.M0(2131742299, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        deVar.U = fi6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            deVar.U = fi6.M0(2131749111, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131752231, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            deVar.U = fi6.M0(2131749109, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131752229, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        deVar.S = fi6.M0(2131752242, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            deVar.U = fi6.M0(2131752243, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131752244, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        deVar.S = fi6.M0(2131752242, null);
                                        deVar.U = fi6.M0(2131743315, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            deVar.U = fi6.M0(2131749107, null);
                                            break;
                                        } else {
                                            deVar.U = fi6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        deVar.U = fi6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                deVar.U = fi6.M0(2131748830, null);
                                                break;
                                            } else {
                                                deVar.U = fi6.M0(2131748833, null);
                                                break;
                                            }
                                        } else {
                                            deVar.U = fi6.M0(2131748832, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        deVar.S = fi6.M0(2131742860, null);
                                        deVar.U = fi6.M0(2131742930, null);
                                        break;
                                    default:
                                        deVar.U = fi6.M0(2131751064, null) + "\n" + tL_error.text;
                                        break;
                                }
                                o40.v(null, 2131747473, alertDialog$Builder, null);
                            }

                            public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
                                TLRPC.User user;
                                if (tL_messages_invitedUsers == null || tL_messages_invitedUsers.missing_invitees.isEmpty() || chat == null) {
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
                                int size = arrayList4.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                                    i2++;
                                    TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                                    if (tL_messages_invitedUsers.updates != null) {
                                        for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                                            user = tL_messages_invitedUsers.updates.users.get(i3);
                                            if (user.id == tL_missingInvitee2.user_id) {
                                                break;
                                            }
                                        }
                                    }
                                    user = null;
                                    if (user == null) {
                                        user = ij7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                                    }
                                    if (user != null) {
                                        arrayList.add(user);
                                        if (tL_missingInvitee2.premium_required_for_pm) {
                                            arrayList2.add(Long.valueOf(user.id));
                                        }
                                        if (tL_missingInvitee2.premium_would_allow_invite) {
                                            arrayList3.add(Long.valueOf(user.id));
                                        }
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    return;
                                }
                                bm.g3(new xd7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static de f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, qmc qmcVar, rxb rxbVar, boolean z) {
                                if (activity == null) {
                                    qmcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
                                byte b2 = 1;
                                dj2[] dj2VarArr = new dj2[1];
                                boolean[] zArr = {false};
                                ac acVar = new ac(activity, (byte) 10);
                                ov7.i(acVar);
                                xyb.X(acVar, vxb.d5, rxbVar);
                                acVar.setTextSize(1, 16.0f);
                                acVar.setGravity((fi6.a0 ? 5 : 3) | 48);
                                acVar.setText(charSequence);
                                mi miVar = new mi(activity, dj2VarArr, b2);
                                de deVar = alertDialog$Builder.a;
                                deVar.H = (byte) 6;
                                alertDialog$Builder.n(miVar);
                                TextView textView = new TextView(activity);
                                zu2.s(textView, vxb.y8, rxbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                miVar.addView(textView, x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                miVar.addView(acVar, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    dj2 dj2Var = new dj2(1, rxbVar, activity);
                                    dj2VarArr[0] = dj2Var;
                                    int i = vxb.c6;
                                    tv9 c0 = vxb.c0(vxb.u0(i, rxbVar), 7, bm.M(12.0f));
                                    tyb M = xyb.M(i);
                                    dj2Var.setBackground(c0);
                                    xyb.j(dj2Var, c0, null, M, rxbVar);
                                    dj2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (fi6.a0 ? 5 : 3) | 16;
                                    dj2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    dj2VarArr[0].e(charSequence2, "", false, false, false);
                                    dj2VarArr[0].setPadding(fi6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), fi6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                                    miVar.addView(dj2VarArr[0], x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    dj2VarArr[0].setOnClickListener(new xe(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new ye(b, qmcVar, zArr));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                if (z) {
                                    deVar.V0 = true;
                                }
                                deVar.show();
                                return deVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = ly7Var.getValue();
                                int value2 = ly7Var2.getValue();
                                int value3 = ly7Var3.getValue();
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
                                ly7Var.setMinValue(0);
                                if (j6 > 0) {
                                    ly7Var.setMaxValue(i3);
                                }
                                int value4 = ly7Var.getValue();
                                ly7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    ly7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = ly7Var2.getValue();
                                ly7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    ly7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = ly7Var3.getValue();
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
                                    textView.setText(fi6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = fi6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? fi6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? fi6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : fi6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(fi6.a0("VoipChannelScheduleInfo", null, 2131743017, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(fi6.a0("VoipGroupScheduleInfo", null, 2131742896, objArr2));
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
                            /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, rxb, vd] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [dj2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [dj2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [dj2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final pl7 pl7Var, rxb rxbVar) {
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
                                final k5 accountInstance = eVar.getAccountInstance();
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = ij7.s1(eVar.getCurrentAccount()).Z3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!a37.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        de deVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            deVar.S = fi6.a0("BlockUserTitle", null, 2131753671, klc.k(user, true));
                                            deVar.U = bm.V2(fi6.a0("BlockUserAlert", null, 2131753677, klc.k(user, true)));
                                            String M02 = fi6.M0(2131753679, null);
                                            int i2 = 2;
                                            r9 = new dj2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    dj2 dj2Var = new dj2(i, rxbVar, eVar.getParentActivity());
                                                    r9[i4] = dj2Var;
                                                    dj2Var.setBackgroundDrawable(vxb.K0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(fi6.M0(2131751461, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(fi6.a0("DeleteThisChat", null, 2131751441, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], x2f.o(-1, -2));
                                                    r9[i4].setOnClickListener(new df(r9, b));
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
                                            if (chat == null || !z) {
                                                str = null;
                                                str = null;
                                                deVar.S = fi6.M0(2131745840, null);
                                                if (!bf2.T(chat) || chat.megagroup) {
                                                    deVar.U = fi6.M0(2131745844, null);
                                                } else {
                                                    deVar.U = fi6.M0(2131745845, null);
                                                }
                                            } else {
                                                deVar.S = fi6.M0(2131745829, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        deVar.U = bm.V2(fi6.a0("ReportUnrelatedGroupText", null, 2131745828, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                deVar.U = fi6.M0(2131745827, null);
                                            }
                                            M0 = fi6.M0(2131745870, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final dj2[] dj2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new vd() { // from class: ef
                                            @Override // vd
                                            public final void o(de deVar2, int i5) {
                                                dj2 dj2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    ij7.s1(k5Var.a).u(user2.id);
                                                }
                                                dj2[] dj2VarArr2 = dj2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (dj2VarArr2 == null || ((dj2Var2 = dj2VarArr2[0]) != null && dj2Var2.b())) {
                                                    ij7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                pl7 pl7Var2 = pl7Var;
                                                if (dj2VarArr2 != null && !dj2VarArr2[1].b()) {
                                                    pl7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    ij7.s1(k5Var.a).V(0, j4, false);
                                                } else if (bf2.r0(chat2)) {
                                                    ij7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    ij7.s1(i6).d0(-j4, ij7.s1(i6).X1(Long.valueOf(wkc.h(i6).e())));
                                                }
                                                pl7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(fi6.M0(2131752564, r14), r14);
                                        eVar.showDialog(deVar);
                                        textView = (TextView) deVar.d(-1);
                                        if (textView == null) {
                                            xyb.X(textView, vxb.k7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                de deVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final dj2[] dj2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new vd() { // from class: ef
                                    @Override // vd
                                    public final void o(de deVar22, int i5) {
                                        dj2 dj2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            ij7.s1(k5Var.a).u(user2.id);
                                        }
                                        dj2[] dj2VarArr22 = dj2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (dj2VarArr22 == null || ((dj2Var2 = dj2VarArr22[0]) != null && dj2Var2.b())) {
                                            ij7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        pl7 pl7Var2 = pl7Var;
                                        if (dj2VarArr22 != null && !dj2VarArr22[1].b()) {
                                            pl7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            ij7.s1(k5Var.a).V(0, j4, false);
                                        } else if (bf2.r0(chat2)) {
                                            ij7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            ij7.s1(i6).d0(-j4, ij7.s1(i6).X1(Long.valueOf(wkc.h(i6).e())));
                                        }
                                        pl7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(fi6.M0(2131752564, r14), r14);
                                eVar.showDialog(deVar2);
                                textView = (TextView) deVar2.d(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!ri3.y(j) || (M0 = ij7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || bf2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = ij7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = wl7.a0(i).G0(M0.id, bf2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, fi6.M0(2131744936, null)).o();
                                return true;
                            }

                            public static void h0(gw1 gw1Var, xa7 xa7Var, long j, rxb rxbVar, on1 on1Var) {
                                if (gw1Var.getParentActivity() == null || xa7Var == null) {
                                    return;
                                }
                                k5 accountInstance = gw1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? ij7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? ij7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, gw1Var.getParentActivity());
                                de deVar = alertDialog$Builder.a;
                                deVar.N0 = false;
                                deVar.O = new o1(on1Var, (byte) 3);
                                deVar.S = fi6.M0(2131753678, null);
                                byte b = 1;
                                if (X1 != null) {
                                    deVar.U = bm.V2(fi6.a0("BlockUserReplyAlert", null, 2131753672, klc.k(X1, true)));
                                } else {
                                    deVar.U = bm.V2(fi6.a0("BlockUserReplyAlert", null, 2131753672, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                dj2[] dj2VarArr = {new dj2(1, rxbVar, gw1Var.getParentActivity())};
                                dj2VarArr[0].setBackgroundDrawable(vxb.K0(false));
                                dj2VarArr[0].setTag(0);
                                dj2VarArr[0].e(fi6.M0(2131751461, null), "", true, false, false);
                                dj2VarArr[0].setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                linearLayout.addView(dj2VarArr[0], x2f.o(-1, -2));
                                dj2VarArr[0].setOnClickListener(new df(dj2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(fi6.M0(2131753681, null), new ei(X1, accountInstance, gw1Var, M0, xa7Var, dj2VarArr, rxbVar));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                gw1Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                }
                            }

                            public static de i(Activity activity, zj zjVar) {
                                if (wkc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                de deVar = alertDialog$Builder.a;
                                fd fdVar = deVar.J0;
                                de[] deVarArr = new de[1];
                                LinearLayout k = zu2.k(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        deVar.S = fi6.M0(2131745305, null);
                                        alertDialog$Builder.n(k);
                                        alertDialog$Builder.j(fi6.M0(2131752564, null), null);
                                        deVarArr[0] = deVar;
                                        return deVar;
                                    }
                                    if (wkc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = wkc.h(i).f();
                                        ad0 ad0Var = l5Var.e;
                                        ad0Var.q(f);
                                        l5Var.a.l(by2.m(0, f.first_name, f.last_name), false);
                                        mf0 mf0Var = l5Var.c;
                                        mf0Var.getImageReceiver().d = i;
                                        mf0Var.g(f, ad0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(vxb.K0(false));
                                        k.addView(l5Var, x2f.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(deVarArr, fdVar, zjVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                vy0 g = ms9.g(1, null, context, false);
                                LinearLayout i2 = ms9.i(context, 1);
                                i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                i2.addView(frameLayout, x2f.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, x2f.e(-1, -1, 17));
                                int M = bm.M(80.0f);
                                int i3 = vxb.xi;
                                ShapeDrawable H = vxb.H(M, vxb.v0(null, i3, false));
                                tyb M2 = xyb.M(i3);
                                frameLayout2.setBackground(H);
                                xyb.j(frameLayout2, H, M2, null, null);
                                frameLayout.addView(frameLayout2, x2f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i4 = vxb.A6;
                                zu2.s(textView, i4, null, 1, 20.0f);
                                textView.setText(fi6.M0(2131752599, null));
                                textView.setGravity(17);
                                TextView m = zs8.m(i2, textView, x2f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                xyb.X(m, i4, null);
                                m.setTextSize(1, 14.0f);
                                ms9.q(null, null, 2131752600, new Object[]{ri3.k(i, j)}, m);
                                m.setGravity(17);
                                i2.addView(m, x2f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                o61 o61Var = new o61(null, context, true);
                                o61Var.i(fi6.M0(2131752601, null), false, true);
                                i2.addView(o61Var, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                g.N = i2;
                                o61Var.setOnClickListener(new di(i, o61Var, g, j));
                                g.G();
                                g.show();
                            }

                            public static de j(Context context, rxb rxbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                                String M0 = fi6.M0(2131754228, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.U = M0;
                                int i = vxb.F5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, vxb.v0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(fi6.M0(2131746942, null), new kh(context, (byte) 0));
                                alertDialog$Builder.g(fi6.M0(2131751731, null), null);
                                return deVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = fi6.M0(R.string.AppName, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = fi6.a0("FloodWaitTime", null, 2131750640, G);
                                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                eVar.showDialog(deVar, true, null);
                            }

                            public static void k(Context context, rxb rxbVar, bk bkVar) {
                                int v0;
                                int v02;
                                int v03;
                                int v04;
                                int v05;
                                if (context == null) {
                                    return;
                                }
                                int i = vxb.d5;
                                if (rxbVar != null) {
                                    v0 = rxbVar.f(i);
                                    v02 = rxbVar.f(vxb.b5);
                                    rxbVar.f(vxb.sj);
                                    rxbVar.f(vxb.wj);
                                    rxbVar.f(vxb.y8);
                                    rxbVar.f(vxb.A8);
                                    rxbVar.f(vxb.c6);
                                    v03 = rxbVar.f(vxb.Bi);
                                    v04 = rxbVar.f(vxb.xi);
                                    v05 = rxbVar.f(vxb.zi);
                                } else {
                                    v0 = vxb.v0(null, i, false);
                                    v02 = vxb.v0(null, vxb.b5, false);
                                    vxb.v0(null, vxb.sj, false);
                                    vxb.v0(null, vxb.wj, false);
                                    vxb.v0(null, vxb.y8, false);
                                    vxb.v0(null, vxb.A8, false);
                                    vxb.v0(null, vxb.c6, false);
                                    v03 = vxb.v0(null, vxb.Bi, false);
                                    v04 = vxb.v0(null, vxb.xi, false);
                                    v05 = vxb.v0(null, vxb.zi, false);
                                }
                                int i2 = v04;
                                int i3 = v05;
                                int i4 = v02;
                                int i5 = v03;
                                rjd rjdVar = new rjd(context, rxbVar);
                                Object obj = rjdVar.a;
                                ((vy0) obj).u0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                kj kjVar = new kj(context, rxbVar, iArr);
                                kjVar.setMinValue(0);
                                kjVar.setMaxValue(16);
                                kjVar.setTextColor(v0);
                                kjVar.setValue(0);
                                byte b = 0;
                                kjVar.setFormatter(new jh(iArr, b));
                                lj ljVar = new lj(context, kjVar, b);
                                boolean z = true;
                                ljVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ljVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(fi6.M0(2131753863, null));
                                textView.setTextColor(v0);
                                zu2.r(textView, 1, 20.0f);
                                frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ljVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                mj mjVar = new mj(context, z, z, false, (byte) 0);
                                linearLayout.addView(kjVar, x2f.l(1.0f, 0, ov7.s4));
                                mjVar.setPadding(0, 0, 0, 0);
                                mjVar.setGravity(17);
                                mjVar.setTextColor(i5);
                                mjVar.setTextSize(bm.M(14.0f));
                                mjVar.setTypeface(bm.o());
                                int M = bm.M(8.0f);
                                mjVar.setBackgroundDrawable(vxb.g0(M, M, M, M, i2, i3, i3));
                                ljVar.addView(mjVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                mjVar.setText(fi6.M0(2131751393, null));
                                kjVar.setOnValueChangedListener(new m0(mjVar, (byte) 15));
                                mjVar.setOnClickListener(new wg((Object) iArr, (Object) kjVar, (Object) bkVar, (Object) rjdVar, (byte) 1));
                                vy0 vy0Var = (vy0) obj;
                                vy0Var.N = ljVar;
                                vy0Var.show();
                                vy0Var.o0(i4);
                                vy0Var.H(i4);
                            }

                            public static void k0(Context context, rxb rxbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = ij7.s1(i).b2(j);
                                LinearLayout i2 = ms9.i(context, 1);
                                i2.addView(new o3b(context, starGift, b2), x2f.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                xyb.X(textView, vxb.d5, rxbVar);
                                textView.setTextSize(1, 16.0f);
                                ms9.q(null, null, 2131749332, new Object[]{ri3.G(null, null, b2)}, textView);
                                i2.addView(textView, x2f.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                                alertDialog$Builder.n(i2);
                                alertDialog$Builder.j(fi6.M0(2131749333, null), new oe(runnable, (byte) 1));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                alertDialog$Builder.o();
                            }

                            public static rjd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, qmc qmcVar, Runnable runnable, boolean z, boolean z2, rxb rxbVar) {
                                if (context == null) {
                                    return null;
                                }
                                rjd rjdVar = new rjd(context, rxbVar);
                                Object obj = rjdVar.a;
                                byte b = 0;
                                ((vy0) obj).u0 = false;
                                ly7 ly7Var = new ly7(context, rxbVar);
                                ly7Var.setTextOffset(bm.M(10.0f));
                                ly7Var.setItemCount(5);
                                ly7 ly7Var2 = new ly7(context, rxbVar);
                                ly7Var2.setItemCount(5);
                                ly7Var2.setTextOffset(-bm.M(10.0f));
                                ly7 ly7Var3 = new ly7(context, rxbVar);
                                ly7Var3.setItemCount(5);
                                ly7Var3.setTextOffset(-bm.M(24.0f));
                                cj cjVar = new cj(context, ly7Var, ly7Var2, ly7Var3);
                                cjVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                cjVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                zu2.s(textView, vxb.d5, rxbVar, 1, 20.0f);
                                frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                cjVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                se seVar = new se(ly7Var3, i5, ly7Var, ly7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                dj djVar = new dj(context);
                                linearLayout.addView(ly7Var, x2f.l(0.25f, 0, ov7.s4));
                                ly7Var.setMinValue(1);
                                ly7Var.setMaxValue(31);
                                ly7Var.setWrapSelectorWheel(false);
                                ly7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(seVar, (byte) 9);
                                ly7Var.setOnScrollListener(m0Var);
                                ly7Var2.setMinValue(0);
                                ly7Var2.setMaxValue(11);
                                ly7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ly7Var2, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var2.setFormatter(new e((byte) 17));
                                ly7Var2.setOnScrollListener(m0Var);
                                ly7Var3.setMinValue(i);
                                ly7Var3.setMaxValue(i5);
                                ly7Var3.setWrapSelectorWheel(false);
                                ly7Var3.setFormatter(new te(i5, b));
                                linearLayout.addView(ly7Var3, x2f.l(0.25f, 0, ov7.s4));
                                ly7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    ly7Var.setValue(tL_birthday.day);
                                    ly7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        ly7Var3.setValue(tL_birthday.year);
                                    } else {
                                        ly7Var3.setValue(i5);
                                    }
                                } else {
                                    ly7Var.setValue(calendar.get(5));
                                    ly7Var2.setValue(calendar.get(2));
                                    ly7Var3.setValue(i5);
                                }
                                seVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    dd6 dd6Var = new dd6(context, null);
                                    dd6Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                    dd6Var.setTextSize(1, 13.0f);
                                    xyb.X(dd6Var, vxb.k5, rxbVar);
                                    xyb.G(dd6Var, vxb.Rc, rxbVar);
                                    dd6Var.setGravity(17);
                                    frameLayout2.addView(dd6Var, x2f.e(-2, -2, 17));
                                    cjVar.addView(frameLayout2, x2f.o(-1, -2));
                                    int i6 = wkc.t0;
                                    be beVar = new be(i6, (Object) dd6Var, (byte) 1);
                                    beVar.run();
                                    ov7.f(i6).h(frameLayout2, ov7.m0, new ah2(beVar, (byte) 3));
                                    by2.r(i6).D(false);
                                }
                                if (z) {
                                    o61 o61Var = new o61(rxbVar, context, false);
                                    o61Var.i(fi6.M0(2131751629, null), false, true);
                                    o61Var.setOnClickListener(new ue(ly7Var3, i5, seVar, b));
                                    cjVar.addView(o61Var, x2f.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                djVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                djVar.setGravity(17);
                                xyb.X(djVar, vxb.Bi, rxbVar);
                                djVar.setTextSize(1, 14.0f);
                                djVar.setTypeface(bm.o());
                                djVar.setText(str2);
                                int M = bm.M(24.0f);
                                int i7 = vxb.xi;
                                int u0 = vxb.u0(i7, rxbVar);
                                int i8 = vxb.zi;
                                int u02 = vxb.u0(i8, rxbVar);
                                tv9 g0 = vxb.g0(M, M, M, M, u0, u02, u02);
                                tyb M2 = xyb.M(i7);
                                tyb M3 = xyb.M(i8);
                                djVar.setBackground(g0);
                                xyb.j(djVar, g0, M2, M3, rxbVar);
                                h9f.b(djVar, 0.02f, 1.2f);
                                cjVar.addView(djVar, x2f.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                djVar.setOnClickListener(new ve(ly7Var, ly7Var2, ly7Var3, i5, rjdVar, qmcVar));
                                if (z2) {
                                    o61 o61Var2 = new o61(rxbVar, context, false);
                                    o61Var2.i(fi6.M0(2131753701, null), false, true);
                                    o61Var2.f();
                                    o61Var2.setOnClickListener(new t(rjdVar, qmcVar, (byte) 12));
                                    cjVar.addView(o61Var2, x2f.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((vy0) obj).N = cjVar;
                                return rjdVar;
                            }

                            public static void l0(Context context, rxb rxbVar, String str, boolean z, final jmc jmcVar) {
                                if (bm.F1(context)) {
                                    final byte b = 1;
                                    final de[] deVarArr = new de[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                                    String M0 = fi6.M0(2131747421, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = vxb.d5;
                                    xyb.X(textView, i, rxbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
                                    ShapeDrawable Y = vxb.Y(bm.M(22.0f), vxb.p1(0.06f, vxb.u0(i, rxbVar)));
                                    tyb K = xyb.K(0.06f, i);
                                    textView.setBackground(Y);
                                    xyb.j(textView, Y, K, null, rxbVar);
                                    final dj2 dj2Var = new dj2(1, rxbVar, context);
                                    dj2Var.setMultiline(true);
                                    dj2Var.getTextView().getLayoutParams().width = -1;
                                    dj2Var.getTextView().setSingleLine(false);
                                    dj2Var.getTextView().setMaxLines(3);
                                    dj2Var.getTextView().setTextSize(1, 16.0f);
                                    dj2Var.e(fi6.M0(z ? 2131752852 : 2131752851, null), "", false, false, false);
                                    dj2Var.setOnClickListener(new le(dj2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, x2f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(dj2Var, x2f.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                                    alertDialog$Builder.j(fi6.M0(2131747459, null), new vd() { // from class: me
                                        @Override // vd
                                        public final void o(de deVar2, int i2) {
                                            byte b3 = b2;
                                            de[] deVarArr2 = deVarArr;
                                            dj2 dj2Var2 = dj2Var;
                                            jmc jmcVar2 = jmcVar;
                                            switch (b3) {
                                                case 0:
                                                    jmcVar2.a(Boolean.TRUE, Boolean.valueOf(dj2Var2.b()));
                                                    de deVar3 = deVarArr2[0];
                                                    if (deVar3 != null) {
                                                        deVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    jmcVar2.a(Boolean.FALSE, Boolean.valueOf(dj2Var2.b()));
                                                    de deVar4 = deVarArr2[0];
                                                    if (deVar4 != null) {
                                                        deVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), new vd() { // from class: me
                                        @Override // vd
                                        public final void o(de deVar2, int i2) {
                                            byte b3 = b;
                                            de[] deVarArr2 = deVarArr;
                                            dj2 dj2Var2 = dj2Var;
                                            jmc jmcVar2 = jmcVar;
                                            switch (b3) {
                                                case 0:
                                                    jmcVar2.a(Boolean.TRUE, Boolean.valueOf(dj2Var2.b()));
                                                    de deVar3 = deVarArr2[0];
                                                    if (deVar3 != null) {
                                                        deVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    jmcVar2.a(Boolean.FALSE, Boolean.valueOf(dj2Var2.b()));
                                                    de deVar4 = deVarArr2[0];
                                                    if (deVar4 != null) {
                                                        deVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    deVarArr[0] = alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0100  */
                            /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x0160  */
                            /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
                            /* JADX WARN: Removed duplicated region for block: B:35:0x0182  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
                            /* JADX WARN: Removed duplicated region for block: B:44:0x01cd  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x020c  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
                            /* JADX WARN: Removed duplicated region for block: B:57:0x0265  */
                            /* JADX WARN: Removed duplicated region for block: B:58:0x021f  */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x0211  */
                            /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
                            /* JADX WARN: Removed duplicated region for block: B:64:0x015c  */
                            /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
                            /* JADX WARN: Type inference failed for: r8v7 */
                            /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, rxb, vd] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                dj2[] dj2VarArr;
                                dj2 dj2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                dj2[] dj2VarArr2 = new dj2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                xj xjVar = new xj(context, null);
                                ov7.i(xjVar);
                                xyb.X(xjVar, vxb.d5, null);
                                xyb.G(xjVar, vxb.Rc, null);
                                xjVar.setTextSize(1, 16.0f);
                                xjVar.setGravity((fi6.a0 ? 5 : 3) | 48);
                                yj yjVar = new yj(context, dj2VarArr2);
                                de deVar = alertDialog$Builder.a;
                                deVar.H = (byte) 6;
                                alertDialog$Builder.n(yjVar);
                                ad0 ad0Var = new ad0((rxb) null);
                                ad0Var.s(bm.M(18.0f));
                                mf0 mf0Var = new mf0(context);
                                mf0Var.setRoundRadius(bm.M(20.0f));
                                yjVar.addView(mf0Var, x2f.d(40, 40.0f, (fi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                sva svaVar = new sva(context);
                                xyb.W(svaVar, vxb.y8, null);
                                svaVar.setTextSize(20);
                                svaVar.setTypeface(bm.o());
                                svaVar.setGravity((fi6.a0 ? 5 : 3) | 16);
                                svaVar.setEllipsizeByGradient(true);
                                svaVar.l(user.first_name, false);
                                if (user.scam) {
                                    svaVar.i(vxb.d1);
                                } else if (user.fake) {
                                    svaVar.i(vxb.e1);
                                } else if (user.verified) {
                                    Drawable e = o40.e(context, R.drawable.verified_area);
                                    int i = vxb.t9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    xyb.x(svaVar, e, i, null, mode);
                                    Drawable e2 = o40.e(context, R.drawable.verified_check);
                                    dj2VarArr = dj2VarArr2;
                                    xyb.x(svaVar, e2, vxb.u9, null, mode);
                                    svaVar.i(new lp2(e, e2));
                                    TextView textView = new TextView(context);
                                    xyb.X(textView, vxb.g5, null);
                                    byte b = 1;
                                    zs8.x(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!fi6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new ne(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(fi6.M0(2131748046, null).concat("  "));
                                    ip2 ip2Var = new ip2(R.drawable.attach_arrow_right, 0);
                                    ip2Var.n = 1;
                                    ip2Var.c(bm.M(10.0f));
                                    valueOf.setSpan(ip2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = fi6.a0;
                                    yjVar.addView(svaVar, x2f.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = fi6.a0;
                                    yjVar.addView(textView, x2f.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    yjVar.addView(xjVar, x2f.d(-2, -2.0f, (!fi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    dj2Var = new dj2(1, eVar.getResourceProvider(), context);
                                    dj2VarArr[0] = dj2Var;
                                    if (!dj2Var.I) {
                                        gg1 gg1Var = dj2Var.c;
                                        gg1Var.setLines(3);
                                        gg1Var.setMaxLines(3);
                                        gg1Var.setSingleLine(false);
                                    }
                                    dj2VarArr[0].setBackgroundDrawable(vxb.K0(false));
                                    dj2VarArr[0].e(bm.V2(fi6.a0(null, null, 2131747422, klc.r(user))), "", true, false, false);
                                    dj2VarArr[0].setPadding(!fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, !fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                    dj2VarArr[0].c(true, false);
                                    yjVar.addView(dj2VarArr[0], x2f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    dj2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                    if (klc.B(user)) {
                                        r8 = 0;
                                        ad0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        ad0Var.q(user);
                                        mf0Var.g(user, ad0Var);
                                    } else {
                                        ad0Var.p = 0.8f;
                                        ad0Var.f(12);
                                        r8 = 0;
                                        mf0Var.n(null, null, ad0Var, user);
                                    }
                                    alertDialog$Builder.j(fi6.M0(2131744475, r8), new oe(runnable, (byte) 2));
                                    alertDialog$Builder.g(fi6.M0(2131752564, r8), r8);
                                    eVar.showDialog(deVar);
                                    xjVar.setText(bm.Q2(fi6.M0(2131752871, r8), -1, 0, new qe(deVar, context, (byte) 1), r8));
                                }
                                dj2VarArr = dj2VarArr2;
                                TextView textView2 = new TextView(context);
                                xyb.X(textView2, vxb.g5, null);
                                byte b2 = 1;
                                zs8.x(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!fi6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new ne(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(fi6.M0(2131748046, null).concat("  "));
                                ip2 ip2Var2 = new ip2(R.drawable.attach_arrow_right, 0);
                                ip2Var2.n = 1;
                                ip2Var2.c(bm.M(10.0f));
                                valueOf2.setSpan(ip2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = fi6.a0;
                                yjVar.addView(svaVar, x2f.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = fi6.a0;
                                yjVar.addView(textView2, x2f.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                yjVar.addView(xjVar, x2f.d(-2, -2.0f, (!fi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                dj2Var = new dj2(1, eVar.getResourceProvider(), context);
                                dj2VarArr[0] = dj2Var;
                                if (!dj2Var.I) {
                                }
                                dj2VarArr[0].setBackgroundDrawable(vxb.K0(false));
                                dj2VarArr[0].e(bm.V2(fi6.a0(null, null, 2131747422, klc.r(user))), "", true, false, false);
                                dj2VarArr[0].setPadding(!fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, !fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                dj2VarArr[0].c(true, false);
                                yjVar.addView(dj2VarArr[0], x2f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                dj2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                if (klc.B(user)) {
                                }
                                alertDialog$Builder.j(fi6.M0(2131744475, r8), new oe(runnable, (byte) 2));
                                alertDialog$Builder.g(fi6.M0(2131752564, r8), r8);
                                eVar.showDialog(deVar);
                                xjVar.setText(bm.Q2(fi6.M0(2131752871, r8), -1, 0, new qe(deVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, u11 u11Var, TLRPC.WebPage webPage, rxb rxbVar) {
                                if (bm.F1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (v11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        v11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), u11Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = v11.d(str, z);
                                    yg2 yg2Var = new yg2(context, str, j, z2, u11Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                                    String M0 = fi6.M0(2131747421, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = vxb.d5;
                                    xyb.X(textView, i, rxbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
                                    ShapeDrawable Y = vxb.Y(bm.M(22.0f), vxb.p1(0.06f, vxb.u0(i, rxbVar)));
                                    tyb K = xyb.K(0.06f, i);
                                    textView.setBackground(Y);
                                    xyb.j(textView, Y, K, null, rxbVar);
                                    LinearLayout i2 = ms9.i(context, 1);
                                    i2.addView(textView, x2f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i3 = s8d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        s8d s8dVar = new s8d(context, rxbVar);
                                        s8dVar.setWebPage(webPage);
                                        i2.addView(s8dVar, x2f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(i2);
                                    deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                                    alertDialog$Builder.j(fi6.M0(2131747459, null), new m0(yg2Var, (byte) 16));
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, rxb, vd] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                tj tjVar = new tj(context, null);
                                ov7.i(tjVar);
                                xyb.X(tjVar, vxb.d5, null);
                                xyb.G(tjVar, vxb.Rc, null);
                                tjVar.setTextSize(1, 16.0f);
                                tjVar.setGravity((fi6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                de deVar = alertDialog$Builder.a;
                                deVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                ad0 ad0Var = new ad0((rxb) null);
                                ad0Var.s(bm.M(18.0f));
                                mf0 mf0Var = new mf0(context);
                                mf0Var.setRoundRadius(bm.M(20.0f));
                                frameLayout.addView(mf0Var, x2f.d(40, 40.0f, (fi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                sva svaVar = new sva(context);
                                xyb.W(svaVar, vxb.y8, null);
                                svaVar.setTextSize(20);
                                svaVar.setTypeface(bm.o());
                                svaVar.setGravity((fi6.a0 ? 5 : 3) | 16);
                                svaVar.setEllipsizeByGradient(true);
                                svaVar.l(user.first_name, false);
                                if (user.scam) {
                                    svaVar.i(vxb.d1);
                                } else if (user.fake) {
                                    svaVar.i(vxb.e1);
                                } else if (user.verified) {
                                    Drawable e = o40.e(context, R.drawable.verified_area);
                                    int i = vxb.t9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    xyb.x(svaVar, e, i, null, mode);
                                    Drawable e2 = o40.e(context, R.drawable.verified_check);
                                    xyb.x(svaVar, e2, vxb.u9, null, mode);
                                    svaVar.i(new lp2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                xyb.X(textView, vxb.g5, null);
                                zs8.x(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new ne(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(fi6.M0(2131748046, null).concat("  "));
                                ip2 ip2Var = new ip2(R.drawable.attach_arrow_right, 0);
                                ip2Var.n = 1;
                                ip2Var.c(bm.M(10.0f));
                                valueOf.setSpan(ip2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = fi6.a0;
                                frameLayout.addView(svaVar, x2f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = fi6.a0;
                                frameLayout.addView(textView, x2f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(tjVar, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (klc.B(user)) {
                                    ad0Var.p = 0.8f;
                                    ad0Var.f(12);
                                    r5 = 0;
                                    mf0Var.n(null, null, ad0Var, user);
                                } else {
                                    r5 = 0;
                                    ad0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    ad0Var.q(user);
                                    mf0Var.g(user, ad0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(fi6.M0(2131744475, r5), new oe(runnable, b));
                                alertDialog$Builder.g(fi6.M0(2131752564, r5), r5);
                                eVar.showDialog(deVar, false, new pe(runnable2, b));
                                tjVar.setText(bm.Q2(fi6.M0(2131752871, r5), -1, 0, new qe(deVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static rjd o(Activity activity, pl7 pl7Var, rxb rxbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                rjd rjdVar = new rjd(activity, rxbVar);
                                Object obj = rjdVar.a;
                                ((vy0) obj).u0 = false;
                                ly7 ly7Var = new ly7(activity, rxbVar);
                                ly7Var.setTextOffset(bm.M(10.0f));
                                ly7Var.setItemCount(5);
                                ly7 ly7Var2 = new ly7(activity, rxbVar);
                                ly7Var2.setItemCount(5);
                                ly7Var2.setTextOffset(-bm.M(10.0f));
                                ly7 ly7Var3 = new ly7(activity, rxbVar);
                                ly7Var3.setItemCount(5);
                                ly7Var3.setTextOffset(-bm.M(24.0f));
                                ui uiVar = new ui(activity, ly7Var, ly7Var2, ly7Var3, (byte) 6);
                                uiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                uiVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(fi6.M0(2131752091, null));
                                zu2.s(textView, vxb.d5, rxbVar, 1, 20.0f);
                                frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                uiVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                ac acVar = new ac(activity, (byte) 7);
                                linearLayout.addView(ly7Var, x2f.l(0.25f, 0, ov7.s4));
                                ly7Var.setMinValue(1);
                                ly7Var.setMaxValue(31);
                                ly7Var.setWrapSelectorWheel(false);
                                ly7Var.setFormatter(new vg((byte) 11));
                                lg lgVar = new lg(ly7Var, ly7Var2, ly7Var3, (byte) 2);
                                ly7Var.setOnValueChangedListener(lgVar);
                                ly7Var2.setMinValue(0);
                                ly7Var2.setMaxValue(11);
                                ly7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ly7Var2, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var2.setFormatter(new vg((byte) 12));
                                ly7Var2.setOnValueChangedListener(lgVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                ly7Var3.setMinValue(i);
                                ly7Var3.setMaxValue(i2);
                                ly7Var3.setWrapSelectorWheel(false);
                                ly7Var3.setFormatter(new vg((byte) 13));
                                linearLayout.addView(ly7Var3, x2f.l(0.25f, 0, ov7.s4));
                                ly7Var3.setOnValueChangedListener(lgVar);
                                ly7Var.setValue(31);
                                ly7Var2.setValue(12);
                                ly7Var3.setValue(i2);
                                b(ly7Var, ly7Var2, ly7Var3);
                                acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                acVar.setGravity(17);
                                xyb.X(acVar, vxb.Bi, rxbVar);
                                acVar.setTextSize(1, 14.0f);
                                acVar.setTypeface(bm.o());
                                acVar.setText(fi6.M0(2131748786, null));
                                int M = bm.M(8.0f);
                                int i3 = vxb.xi;
                                int u0 = vxb.u0(i3, rxbVar);
                                int i4 = vxb.zi;
                                int u02 = vxb.u0(i4, rxbVar);
                                tv9 g0 = vxb.g0(M, M, M, M, u0, u02, u02);
                                tyb M2 = xyb.M(i3);
                                tyb M3 = xyb.M(i4);
                                acVar.setBackground(g0);
                                xyb.j(acVar, g0, M2, M3, rxbVar);
                                uiVar.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                acVar.setOnClickListener(new rg(ly7Var, ly7Var2, ly7Var3, calendar, pl7Var, rjdVar, (byte) 2));
                                ((vy0) obj).N = uiVar;
                                return rjdVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, u11 u11Var, TLRPC.WebPage webPage, rxb rxbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof gw1 ? ((gw1) eVar).y8 : 0L, u11Var, webPage, rxbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || klc.z(user) || wkc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = fi6.M0(2131743167, null);
                                    a0 = fi6.a0("VideoCallAlert", null, 2131743168, klc.r(user));
                                } else {
                                    M0 = fi6.M0(2131752606, null);
                                    a0 = fi6.a0("CallAlert", null, 2131752607, klc.r(user));
                                }
                                pi piVar = new pi(parentActivity);
                                ov7.i(piVar);
                                xyb.X(piVar, vxb.d5, null);
                                piVar.setTextSize(1, 16.0f);
                                piVar.setGravity((fi6.a0 ? 5 : 3) | 48);
                                piVar.setText(bm.V2(a0));
                                ad0 ad0Var = new ad0((rxb) null);
                                ad0Var.s(bm.M(12.0f));
                                ad0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                ad0Var.q(user);
                                mf0 mf0Var = new mf0(parentActivity);
                                mf0Var.setRoundRadius(bm.M(20.0f));
                                mf0Var.g(user, ad0Var);
                                frameLayout.addView(mf0Var, x2f.d(40, 40.0f, (fi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                zu2.s(textView, vxb.y8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = fi6.a0;
                                frameLayout.addView(textView, x2f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(piVar, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(fi6.M0(2131752609, null), new vh(eVar, user, z, b));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, rxb rxbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = ij7.s1(i).i3;
                                if ((i2 & 1) != 0) {
                                    o40.t(null, 2131748404, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    o40.t(null, 2131748406, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    o40.t(null, 2131748402, arrayList, 3, arrayList2);
                                }
                                arrayList.add(fi6.M0(2131748405, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
                                alertDialog$Builder.a.S = fi6.M0(2131748403, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    ib9 ib9Var = new ib9(activity, rxbVar);
                                    ib9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                                    ib9Var.setTag(Integer.valueOf(i3));
                                    a(ib9Var, vxb.a7, vxb.y5, null);
                                    ib9Var.b((CharSequence) arrayList.get(i3), doa.k0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = vxb.c6;
                                    tv9 c0 = vxb.c0(vxb.v0(null, i4, false), 2, -1);
                                    tyb M = xyb.M(i4);
                                    ib9Var.setBackground(c0);
                                    xyb.j(ib9Var, c0, null, M, null);
                                    linearLayout.addView(ib9Var);
                                    ib9Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                }
                                de o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (bf2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new dj2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(vxb.K0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(fi6.M0(2131751483, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (fi6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = bm.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (fi6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = bm.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], x2f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new xe(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = bm.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = bm.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(fi6.a0("DeleteMessagesOptionAlso", null, 2131751484, klc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (bf2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, nl7 nl7Var, rxb rxbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, parentActivity);
                                long e = wkc.h(currentAccount).e();
                                dj2[] dj2VarArr = new dj2[1];
                                ni niVar = new ni(parentActivity);
                                ov7.i(niVar);
                                xyb.X(niVar, vxb.d5, null);
                                niVar.setTextSize(1, 16.0f);
                                niVar.setGravity((fi6.a0 ? 5 : 3) | 48);
                                oi oiVar = new oi(parentActivity, dj2VarArr);
                                alertDialog$Builder.n(oiVar);
                                TextView textView = new TextView(parentActivity);
                                zu2.s(textView, vxb.y8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                oiVar.addView(textView, x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                oiVar.addView(niVar, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(fi6.a0("ClearHistory", null, 2131752048, new Object[0]));
                                    if (user != null) {
                                        niVar.setText(bm.V2(fi6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, klc.r(user))));
                                    } else if (z) {
                                        if (bf2.V(chat)) {
                                            niVar.setText(bm.V2(fi6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            niVar.setText(bm.V2(fi6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        niVar.setText(fi6.M0(2131754097, null));
                                    } else {
                                        niVar.setText(fi6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(fi6.G(i, "DeleteDays", new Object[0]));
                                    niVar.setText(fi6.M0(2131751494, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && bf2.t0(chat)) {
                                    zArr[z2 ? 1 : 0] = true;
                                }
                                if (user != null) {
                                    long j = user.id;
                                    if (j != e) {
                                        if (j != 489000) {
                                        }
                                    }
                                }
                                if (chat != null) {
                                    if (z) {
                                        if (!bf2.t0(chat)) {
                                            if (!bf2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = fi6.M0(2131751557, null);
                                if (chat != null && z && bf2.t0(chat) && !bf2.V(chat)) {
                                    M0 = fi6.M0(2131752050, null);
                                }
                                alertDialog$Builder.j(M0, new o(nl7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                de deVar = alertDialog$Builder.a;
                                eVar.showDialog(deVar);
                                TextView textView2 = (TextView) deVar.d(-1);
                                if (textView2 != null) {
                                    xyb.X(textView2, vxb.k7, null);
                                }
                            }

                            public static void q0(int i, rxb rxbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, eVar.getParentActivity());
                                String M0 = fi6.M0(2131743474, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                if (i == 1) {
                                    deVar.U = fi6.M0(2131751046, null);
                                } else if (i == 2) {
                                    deVar.U = fi6.M0(2131751058, null);
                                } else if (i == 3) {
                                    deVar.U = fi6.M0(2131751052, null);
                                } else if (i == 4) {
                                    deVar.U = fi6.M0(2131751045, null);
                                } else if (i == 5) {
                                    deVar.U = fi6.M0(2131751057, null);
                                } else if (i == 6) {
                                    deVar.U = fi6.M0(2131751051, null);
                                } else if (i == 7) {
                                    deVar.U = fi6.M0(2131751049, null);
                                } else if (i == 8) {
                                    deVar.U = fi6.M0(2131751050, null);
                                } else if (i == 9) {
                                    deVar.U = fi6.M0(2131751041, null);
                                } else if (i == 10) {
                                    deVar.U = fi6.M0(2131751053, null);
                                } else if (i == 11) {
                                    deVar.U = fi6.M0(2131751042, null);
                                } else if (i == 12) {
                                    deVar.U = fi6.M0(2131751054, null);
                                } else if (i == 13) {
                                    deVar.U = fi6.M0(2131751039, null);
                                } else if (i == 14) {
                                    deVar.U = fi6.M0(2131751040, null);
                                } else if (i == 15) {
                                    deVar.U = fi6.M0(2131751047, null);
                                } else if (i == 16) {
                                    deVar.U = fi6.M0(2131751048, null);
                                } else if (i == 17) {
                                    deVar.U = fi6.M0(2131751059, null);
                                } else if (i == 18) {
                                    deVar.U = fi6.M0(2131751060, null);
                                } else if (i == 19) {
                                    deVar.U = fi6.M0(2131751055, null);
                                } else if (i == 20) {
                                    deVar.U = fi6.M0(2131751056, null);
                                } else if (i == 21) {
                                    deVar.U = fi6.M0(2131751043, null);
                                } else if (i == 22) {
                                    deVar.U = fi6.M0(2131751044, null);
                                }
                                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                eVar.showDialog(deVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, nl7 nl7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, nl7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static de r0(e eVar, String str, String str2, rxb rxbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                de deVar = L(eVar.getParentActivity(), str, str2, null, null, rxbVar).a;
                                eVar.showDialog(deVar);
                                return deVar;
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
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final nl7 nl7Var, final rxb rxbVar) {
                                long j;
                                boolean z7;
                                ad0 ad0Var;
                                TLRPC.Chat chat2;
                                dj2[] dj2VarArr;
                                ji jiVar;
                                ArrayList arrayList;
                                de deVar;
                                ad0 ad0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                ad0 ad0Var3;
                                boolean z9;
                                boolean z10;
                                String str;
                                CharSequence M0;
                                TextView textView;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (chat == null && user == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                final Activity parentActivity = eVar.getParentActivity();
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, parentActivity);
                                long e = wkc.h(currentAccount).e();
                                dj2[] dj2VarArr2 = new dj2[1];
                                ji jiVar2 = new ji(parentActivity);
                                ov7.i(jiVar2);
                                xyb.X(jiVar2, vxb.d5, null);
                                jiVar2.setTextSize(1, 16.0f);
                                jiVar2.setGravity((fi6.a0 ? 5 : 3) | 48);
                                if (!z6 && bf2.T(chat) && bf2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                ki kiVar = new ki(parentActivity, dj2VarArr2);
                                de deVar2 = alertDialog$Builder.a;
                                deVar2.H = (byte) 6;
                                alertDialog$Builder.n(kiVar);
                                ad0 ad0Var4 = new ad0((rxb) null);
                                ad0Var4.s(bm.M(18.0f));
                                mf0 mf0Var = new mf0(parentActivity);
                                mf0Var.setRoundRadius(bm.M(15.0f));
                                kiVar.addView(mf0Var, x2f.d(30, 30.0f, (fi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                jo joVar = new jo(parentActivity, false, false, false);
                                xyb.U(joVar, vxb.y8, null);
                                joVar.setTextSize(bm.M(20.0f));
                                joVar.setTypeface(bm.o());
                                joVar.setGravity((fi6.a0 ? 5 : 3) | 16);
                                joVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        joVar.setText(fi6.M0(2131752047, null));
                                    } else {
                                        joVar.setText(fi6.M0(2131752048, null));
                                    }
                                } else if (chat == null) {
                                    joVar.setText(fi6.M0(2131751512, null));
                                } else if (bf2.Y(chat)) {
                                    joVar.setText(fi6.M0(2131751893, null));
                                } else if (!bf2.T(chat)) {
                                    joVar.setText(fi6.M0(2131748709, null));
                                } else if (chat.monoforum) {
                                    joVar.setText(fi6.M0(2131748713, null));
                                } else if (chat.megagroup) {
                                    joVar.setText(fi6.M0(2131748709, null));
                                } else {
                                    joVar.setText(fi6.M0(2131748722, null));
                                }
                                boolean z12 = fi6.a0;
                                kiVar.addView(joVar, x2f.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                kiVar.addView(jiVar2, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (bf2.p0(chat)) {
                                    ad0Var = ad0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    ad0Var = ad0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && ij7.s1(currentAccount).X2) && (user != null ? ij7.s1(currentAccount).W2 : ij7.s1(currentAccount).V2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    dj2VarArr = dj2VarArr2;
                                    jiVar = jiVar2;
                                    arrayList = (ArrayList) ij7.s1(currentAccount).U.f(user.id);
                                } else {
                                    dj2VarArr = dj2VarArr2;
                                    jiVar = jiVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((xa7) arrayList.get(0)).k == null || (!(((xa7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((xa7) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        ad0Var2 = ad0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            dj2 dj2Var = new dj2(1, rxbVar, parentActivity);
                                            dj2VarArr[0] = dj2Var;
                                            dj2Var.setBackground(vxb.K0(false));
                                            dj2VarArr[0].e(fi6.M0(2131753680, null), "", false, false, false);
                                            deVar = deVar2;
                                            dj2VarArr[0].setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), bm.M(10.0f), fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), bm.M(10.0f));
                                            dj2 dj2Var2 = dj2VarArr[0];
                                            zArr[0] = true;
                                            dj2Var2.c(true, false);
                                            dj2VarArr[0].setMultiline(true);
                                            kiVar.addView(dj2VarArr[0], x2f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            dj2VarArr[0].setOnClickListener(new xe(zArr, (byte) 1));
                                            ad0Var3 = ad0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                ad0 ad0Var5 = ad0Var3;
                                                if (klc.B(user)) {
                                                    ad0Var5.p = 0.6f;
                                                    ad0Var5.f(12);
                                                    mf0Var.n(null, null, ad0Var5, user);
                                                } else if (user.id == j) {
                                                    ad0Var5.p = 0.6f;
                                                    ad0Var5.f(1);
                                                    mf0Var.n(null, null, ad0Var5, user);
                                                } else {
                                                    ad0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    ad0Var5.q(user);
                                                    mf0Var.g(user, ad0Var5);
                                                }
                                            } else {
                                                ad0 ad0Var6 = ad0Var3;
                                                eVar.getCurrentAccount();
                                                ad0Var6.p(chat2 != null ? chat2 : chat);
                                                mf0Var.g(chat2 != null ? chat2 : chat, ad0Var6);
                                            }
                                            if (z2) {
                                                ji jiVar3 = jiVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754072, klc.r(user))));
                                                        } else if (user.id == j) {
                                                            jiVar3.setText(bm.V2(fi6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754071, klc.r(user))));
                                                        } else {
                                                            str = null;
                                                            jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754073, klc.r(user))));
                                                        }
                                                    } else if (bf2.T(chat)) {
                                                        String a0 = chat2 != null ? fi6.a0(null, null, 2131748057, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            jiVar3.setText(bm.V2(fi6.a0(null, null, 2131748361, a0)));
                                                        } else {
                                                            jiVar3.setText(bm.V2(fi6.a0(null, null, 2131752355, a0)));
                                                        }
                                                    } else {
                                                        jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? fi6.a0(null, null, 2131748057, chat2.title) : chat.title;
                                                    if (!bf2.T(chat) || (chat.megagroup && !bf2.t0(chat))) {
                                                        str = null;
                                                        jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        jiVar3.setText(fi6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        jiVar3.setText(fi6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754093, klc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        jiVar3.setText(bm.V2(fi6.M0(2131754096, null)));
                                                    } else {
                                                        jiVar3.setText(bm.V2(fi6.a0(null, null, 2131754092, klc.r(user))));
                                                    }
                                                }
                                            } else if (klc.D(user)) {
                                                str = null;
                                                jiVar.setText(bm.V2(fi6.M0(2131751540, null)));
                                            } else {
                                                ji jiVar4 = jiVar;
                                                str = null;
                                                if (chat == null || !bf2.V(chat)) {
                                                    jiVar4.setText(bm.V2(fi6.M0(2131751544, null)));
                                                    str = null;
                                                } else {
                                                    jiVar4.setText(bm.V2(fi6.M0(2131751543, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = fi6.M0(2131751549, str);
                                            } else if (z) {
                                                M0 = z11 ? fi6.M0(2131752047, str) : fi6.M0(2131752049, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = fi6.M0(bf2.V(chat) ? 2131752390 : 2131751489, str);
                                            } else {
                                                M0 = bf2.T(chat) ? chat.monoforum ? fi6.M0(2131748713, str) : chat.megagroup ? fi6.M0(2131748708, str) : fi6.M0(2131748720, str) : fi6.M0(2131751512, str);
                                            }
                                            de deVar3 = deVar;
                                            alertDialog$Builder.j(M0, new vd() { // from class: gh
                                                @Override // vd
                                                public final void o(de deVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final nl7 nl7Var2 = nl7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = klc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final rxb rxbVar2 = rxbVar;
                                                        if (D) {
                                                            dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, nl7Var2, rxbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            wl7 a03 = wl7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new wk7(a03, user2.id, new pl7() { // from class: ze
                                                                @Override // pl7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    nl7 nl7Var3 = nl7Var2;
                                                                    if (i2 < 50) {
                                                                        nl7Var3.n(zArr3[0]);
                                                                    } else {
                                                                        dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, nl7Var3, rxbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                            h.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = ij7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            tc tcVar = new tc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new jmc() { // from class: af
                                                                @Override // jmc
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    u11.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    nl7 nl7Var3 = nl7Var2;
                                                                    if (user4 == null) {
                                                                        nl7Var3.n(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    of ofVar = new of(activity2, chat4, user4, i2, nl7Var3, rxbVar2, (byte) 0);
                                                                    pf pfVar = new pf(nl7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = wkc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = bf2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    mf0 mf0Var2 = new mf0(context);
                                                                    ad0 ad0Var7 = new ad0((rxb) null);
                                                                    ad0Var7.q(f3);
                                                                    mf0Var2.setRoundRadius(bm.M(30.0f));
                                                                    mf0Var2.g(f3, ad0Var7);
                                                                    frameLayout.addView(mf0Var2, x2f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    xyb.s(imageView, vxb.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, x2f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    li liVar = new li(context);
                                                                    ad0 ad0Var8 = new ad0((rxb) null);
                                                                    ad0Var8.q(user4);
                                                                    liVar.setRoundRadius(bm.M(30.0f));
                                                                    liVar.g(user4, ad0Var8);
                                                                    frameLayout.addView(liVar, x2f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    mf0 mf0Var3 = new mf0(context);
                                                                    ad0 ad0Var9 = new ad0((rxb) null);
                                                                    ad0Var9.p(chat4);
                                                                    mf0Var3.setRoundRadius(bm.M(12.0f));
                                                                    mf0Var3.g(chat4, ad0Var9);
                                                                    frameLayout.addView(mf0Var3, x2f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    de deVar5 = alertDialog$Builder2.a;
                                                                    deVar5.M0 = -1.0f;
                                                                    deVar5.W = frameLayout;
                                                                    deVar5.S = fi6.M0(V ? 2131748718 : 2131748710, null);
                                                                    deVar5.U = bm.V2(fi6.a0(null, null, V ? 2131748719 : 2131748711, klc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(fi6.M0(2131754195, null), new m0(ofVar, (byte) 11));
                                                                    alertDialog$Builder2.h(fi6.M0(2131752564, null), null);
                                                                    alertDialog$Builder2.j(fi6.M0(V ? 2131748722 : 2131748708, null), new m0(pfVar, (byte) 12));
                                                                    deVar5.show();
                                                                    View d = deVar5.d(-1);
                                                                    if (d instanceof TextView) {
                                                                        xyb.X((TextView) d, vxb.k7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        nl7Var2 = nl7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    nl7Var2.n(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                            eVar.showDialog(deVar3);
                                            textView = (TextView) deVar3.d(-1);
                                            if (textView == null) {
                                                xyb.X(textView, vxb.k7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        deVar = deVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || klc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                ad0Var3 = ad0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                de deVar32 = deVar;
                                                alertDialog$Builder.j(M0, new vd() { // from class: gh
                                                    @Override // vd
                                                    public final void o(de deVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final nl7 nl7Var2 = nl7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = klc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final rxb rxbVar2 = rxbVar;
                                                            if (D) {
                                                                dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, nl7Var2, rxbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                wl7 a03 = wl7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new wk7(a03, user2.id, new pl7() { // from class: ze
                                                                    @Override // pl7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        nl7 nl7Var3 = nl7Var2;
                                                                        if (i2 < 50) {
                                                                            nl7Var3.n(zArr3[0]);
                                                                        } else {
                                                                            dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, nl7Var3, rxbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                                h.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = ij7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                tc tcVar = new tc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new jmc() { // from class: af
                                                                    @Override // jmc
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        u11.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        nl7 nl7Var3 = nl7Var2;
                                                                        if (user4 == null) {
                                                                            nl7Var3.n(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        of ofVar = new of(activity2, chat4, user4, i2, nl7Var3, rxbVar2, (byte) 0);
                                                                        pf pfVar = new pf(nl7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = wkc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = bf2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        mf0 mf0Var2 = new mf0(context);
                                                                        ad0 ad0Var7 = new ad0((rxb) null);
                                                                        ad0Var7.q(f3);
                                                                        mf0Var2.setRoundRadius(bm.M(30.0f));
                                                                        mf0Var2.g(f3, ad0Var7);
                                                                        frameLayout.addView(mf0Var2, x2f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        xyb.s(imageView, vxb.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, x2f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        li liVar = new li(context);
                                                                        ad0 ad0Var8 = new ad0((rxb) null);
                                                                        ad0Var8.q(user4);
                                                                        liVar.setRoundRadius(bm.M(30.0f));
                                                                        liVar.g(user4, ad0Var8);
                                                                        frameLayout.addView(liVar, x2f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        mf0 mf0Var3 = new mf0(context);
                                                                        ad0 ad0Var9 = new ad0((rxb) null);
                                                                        ad0Var9.p(chat4);
                                                                        mf0Var3.setRoundRadius(bm.M(12.0f));
                                                                        mf0Var3.g(chat4, ad0Var9);
                                                                        frameLayout.addView(mf0Var3, x2f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        de deVar5 = alertDialog$Builder2.a;
                                                                        deVar5.M0 = -1.0f;
                                                                        deVar5.W = frameLayout;
                                                                        deVar5.S = fi6.M0(V ? 2131748718 : 2131748710, null);
                                                                        deVar5.U = bm.V2(fi6.a0(null, null, V ? 2131748719 : 2131748711, klc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(fi6.M0(2131754195, null), new m0(ofVar, (byte) 11));
                                                                        alertDialog$Builder2.h(fi6.M0(2131752564, null), null);
                                                                        alertDialog$Builder2.j(fi6.M0(V ? 2131748722 : 2131748708, null), new m0(pfVar, (byte) 12));
                                                                        deVar5.show();
                                                                        View d = deVar5.d(-1);
                                                                        if (d instanceof TextView) {
                                                                            xyb.X((TextView) d, vxb.k7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            nl7Var2 = nl7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        nl7Var2.n(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                                eVar.showDialog(deVar32);
                                                textView = (TextView) deVar32.d(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        dj2 dj2Var3 = new dj2(1, rxbVar, parentActivity);
                                        dj2VarArr[0] = dj2Var3;
                                        dj2Var3.setBackground(vxb.K0(false));
                                        if (!z8) {
                                            if (!bf2.T(chat) || chat.megagroup) {
                                                dj2VarArr[0].e(fi6.M0(2131751495, null), "", false, false, false);
                                            } else {
                                                dj2VarArr[0].e(fi6.M0(2131751516, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            dj2VarArr[0].e(fi6.a0(null, null, 2131752039, klc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            dj2VarArr[0].e(fi6.a0(null, null, 2131751484, klc.k(user, true)), "", false, false, false);
                                        }
                                        dj2VarArr[0].setMultiline(z10);
                                        ad0Var3 = ad0Var2;
                                        dj2VarArr[0].setPadding(!fi6.a0 ? bm.M(16.0f) : bm.M(f2), bm.M(f), !fi6.a0 ? bm.M(f2) : bm.M(16.0f), bm.M(f));
                                        kiVar.addView(dj2VarArr[0], x2f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        fh fhVar = new fh(z8, chat, alertDialog$Builder, zArr);
                                        dj2VarArr[0].setOnClickListener(new t(zArr, fhVar, (byte) 15));
                                        if (z5) {
                                            dj2 dj2Var4 = dj2VarArr[0];
                                            zArr[0] = true;
                                            dj2Var4.c(true, false);
                                            fhVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        de deVar322 = deVar;
                                        alertDialog$Builder.j(M0, new vd() { // from class: gh
                                            @Override // vd
                                            public final void o(de deVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final nl7 nl7Var2 = nl7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = klc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final rxb rxbVar2 = rxbVar;
                                                    if (D) {
                                                        dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, nl7Var2, rxbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        wl7 a03 = wl7.a0(eVar2.getCurrentAccount());
                                                        a03.a.b(new wk7(a03, user2.id, new pl7() { // from class: ze
                                                            @Override // pl7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                nl7 nl7Var3 = nl7Var2;
                                                                if (i2 < 50) {
                                                                    nl7Var3.n(zArr3[0]);
                                                                } else {
                                                                    dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, nl7Var3, rxbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                        h.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = ij7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        tc tcVar = new tc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new jmc() { // from class: af
                                                            @Override // jmc
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                u11.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                nl7 nl7Var3 = nl7Var2;
                                                                if (user4 == null) {
                                                                    nl7Var3.n(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                of ofVar = new of(activity2, chat4, user4, i2, nl7Var3, rxbVar2, (byte) 0);
                                                                pf pfVar = new pf(nl7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = wkc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = bf2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                mf0 mf0Var2 = new mf0(context);
                                                                ad0 ad0Var7 = new ad0((rxb) null);
                                                                ad0Var7.q(f3);
                                                                mf0Var2.setRoundRadius(bm.M(30.0f));
                                                                mf0Var2.g(f3, ad0Var7);
                                                                frameLayout.addView(mf0Var2, x2f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                xyb.s(imageView, vxb.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, x2f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                li liVar = new li(context);
                                                                ad0 ad0Var8 = new ad0((rxb) null);
                                                                ad0Var8.q(user4);
                                                                liVar.setRoundRadius(bm.M(30.0f));
                                                                liVar.g(user4, ad0Var8);
                                                                frameLayout.addView(liVar, x2f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                mf0 mf0Var3 = new mf0(context);
                                                                ad0 ad0Var9 = new ad0((rxb) null);
                                                                ad0Var9.p(chat4);
                                                                mf0Var3.setRoundRadius(bm.M(12.0f));
                                                                mf0Var3.g(chat4, ad0Var9);
                                                                frameLayout.addView(mf0Var3, x2f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                de deVar5 = alertDialog$Builder2.a;
                                                                deVar5.M0 = -1.0f;
                                                                deVar5.W = frameLayout;
                                                                deVar5.S = fi6.M0(V ? 2131748718 : 2131748710, null);
                                                                deVar5.U = bm.V2(fi6.a0(null, null, V ? 2131748719 : 2131748711, klc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(fi6.M0(2131754195, null), new m0(ofVar, (byte) 11));
                                                                alertDialog$Builder2.h(fi6.M0(2131752564, null), null);
                                                                alertDialog$Builder2.j(fi6.M0(V ? 2131748722 : 2131748708, null), new m0(pfVar, (byte) 12));
                                                                deVar5.show();
                                                                View d = deVar5.d(-1);
                                                                if (d instanceof TextView) {
                                                                    xyb.X((TextView) d, vxb.k7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    nl7Var2 = nl7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                nl7Var2.n(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                        eVar.showDialog(deVar322);
                                        textView = (TextView) deVar322.d(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        deVar = deVar2;
                                        ad0Var2 = ad0Var;
                                    }
                                } else {
                                    deVar = deVar2;
                                    ad0Var2 = ad0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                dj2 dj2Var32 = new dj2(1, rxbVar, parentActivity);
                                dj2VarArr[0] = dj2Var32;
                                dj2Var32.setBackground(vxb.K0(false));
                                if (!z8) {
                                }
                                dj2VarArr[0].setMultiline(z10);
                                ad0Var3 = ad0Var2;
                                dj2VarArr[0].setPadding(!fi6.a0 ? bm.M(16.0f) : bm.M(f2), bm.M(f), !fi6.a0 ? bm.M(f2) : bm.M(16.0f), bm.M(f));
                                kiVar.addView(dj2VarArr[0], x2f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                fh fhVar2 = new fh(z8, chat, alertDialog$Builder, zArr);
                                dj2VarArr[0].setOnClickListener(new t(zArr, fhVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                de deVar3222 = deVar;
                                alertDialog$Builder.j(M0, new vd() { // from class: gh
                                    @Override // vd
                                    public final void o(de deVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final nl7 nl7Var2 = nl7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = klc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final rxb rxbVar2 = rxbVar;
                                            if (D) {
                                                dk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, nl7Var2, rxbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                wl7 a03 = wl7.a0(eVar2.getCurrentAccount());
                                                a03.a.b(new wk7(a03, user2.id, new pl7() { // from class: ze
                                                    @Override // pl7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        nl7 nl7Var3 = nl7Var2;
                                                        if (i2 < 50) {
                                                            nl7Var3.n(zArr3[0]);
                                                        } else {
                                                            dk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, nl7Var3, rxbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (bf2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final u11 h = alertDialog$Builder.a.h(-1, true, true);
                                                h.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = ij7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                tc tcVar = new tc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, tcVar, new jmc() { // from class: af
                                                    @Override // jmc
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        u11.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        nl7 nl7Var3 = nl7Var2;
                                                        if (user4 == null) {
                                                            nl7Var3.n(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        of ofVar = new of(activity2, chat4, user4, i2, nl7Var3, rxbVar2, (byte) 0);
                                                        pf pfVar = new pf(nl7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = wkc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = bf2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        mf0 mf0Var2 = new mf0(context);
                                                        ad0 ad0Var7 = new ad0((rxb) null);
                                                        ad0Var7.q(f3);
                                                        mf0Var2.setRoundRadius(bm.M(30.0f));
                                                        mf0Var2.g(f3, ad0Var7);
                                                        frameLayout.addView(mf0Var2, x2f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        xyb.s(imageView, vxb.X6, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, x2f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        li liVar = new li(context);
                                                        ad0 ad0Var8 = new ad0((rxb) null);
                                                        ad0Var8.q(user4);
                                                        liVar.setRoundRadius(bm.M(30.0f));
                                                        liVar.g(user4, ad0Var8);
                                                        frameLayout.addView(liVar, x2f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        mf0 mf0Var3 = new mf0(context);
                                                        ad0 ad0Var9 = new ad0((rxb) null);
                                                        ad0Var9.p(chat4);
                                                        mf0Var3.setRoundRadius(bm.M(12.0f));
                                                        mf0Var3.g(chat4, ad0Var9);
                                                        frameLayout.addView(mf0Var3, x2f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        de deVar5 = alertDialog$Builder2.a;
                                                        deVar5.M0 = -1.0f;
                                                        deVar5.W = frameLayout;
                                                        deVar5.S = fi6.M0(V ? 2131748718 : 2131748710, null);
                                                        deVar5.U = bm.V2(fi6.a0(null, null, V ? 2131748719 : 2131748711, klc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(fi6.M0(2131754195, null), new m0(ofVar, (byte) 11));
                                                        alertDialog$Builder2.h(fi6.M0(2131752564, null), null);
                                                        alertDialog$Builder2.j(fi6.M0(V ? 2131748722 : 2131748708, null), new m0(pfVar, (byte) 12));
                                                        deVar5.show();
                                                        View d = deVar5.d(-1);
                                                        if (d instanceof TextView) {
                                                            xyb.X((TextView) d, vxb.k7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            nl7Var2 = nl7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        nl7Var2.n(z17);
                                    }
                                });
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                eVar.showDialog(deVar3222);
                                textView = (TextView) deVar3222.d(-1);
                                if (textView == null) {
                                }
                            }

                            public static de s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                de M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.d(-1)) != null) {
                                    xyb.X(textView, vxb.k7, null);
                                }
                                return M;
                            }

                            public static de t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, rxb rxbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = ij7.s1(wkc.t0).Z3;
                                final String p = mx7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? a37.g("color_", p, sharedPreferences, -16776961) : ri3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout k = zu2.k(activity, 1);
                                String[] strArr = {fi6.M0(2131751971, null), fi6.M0(2131751976, null), fi6.M0(2131751965, null), fi6.M0(2131751977, null), fi6.M0(2131751978, null), fi6.M0(2131751979, null), fi6.M0(2131751967, null), fi6.M0(2131751972, null), fi6.M0(2131751966, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    ib9 ib9Var = new ib9(activity, rxbVar);
                                    ib9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                                    ib9Var.setTag(Integer.valueOf(i3));
                                    int i4 = vub.e[i3];
                                    ib9Var.a(i4, i4);
                                    ib9Var.b(strArr[i3], i2 == vub.f[i3]);
                                    k.addView(ib9Var);
                                    ib9Var.setOnClickListener(new hg(k, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
                                String M0 = fi6.M0(2131748707, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                alertDialog$Builder.n(k);
                                alertDialog$Builder.j(fi6.M0(2131745184, null), new vd() { // from class: ig
                                    @Override // vd
                                    public final void o(de deVar2, int i5) {
                                        SharedPreferences.Editor edit = ij7.s1(wkc.t0).Z3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(o40.j("color_", p), iArr2[0]);
                                            mx7.n(wkc.t0).f(j3, j2);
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
                                            mx7.n(wkc.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(fi6.M0(2131748706, null), new fg(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(fi6.M0(2131751559, null), new o(p, runnable, (byte) 5));
                                }
                                return deVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = fi6.M0(2131751747, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = fi6.a0("ContactNotRegistered", null, 2131751748, by2.m(0, str, str2));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(fi6.M0(2131748895, null), new uf((byte) 0, str3, eVar));
                                eVar.showDialog(deVar);
                            }

                            public static de u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = fi6.M0(R.string.AppName, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = str;
                                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                                if (z) {
                                    alertDialog$Builder.g(fi6.M0(2131743379, null), new kh(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final pl7 pl7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = vxb.F5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, vxb.v0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = bm.V2(fi6.M0(2131751733, null));
                                alertDialog$Builder.j(fi6.M0(2131751732, null), new vd() { // from class: ph
                                    @Override // vd
                                    public final void o(de deVar, int i2) {
                                        byte b2 = b;
                                        pl7 pl7Var2 = pl7Var;
                                        switch (b2) {
                                            case 0:
                                                pl7Var2.a(1);
                                                break;
                                            default:
                                                pl7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(fi6.M0(2131751731, null), new vd() { // from class: ph
                                    @Override // vd
                                    public final void o(de deVar, int i2) {
                                        byte b22 = b2;
                                        pl7 pl7Var2 = pl7Var;
                                        switch (b22) {
                                            case 0:
                                                pl7Var2.a(1);
                                                break;
                                            default:
                                                pl7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, ly7Var2.getValue());
                                calendar.set(1, ly7Var3.getValue());
                                ly7Var.setMinValue(1);
                                ly7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, wf wfVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final ly7 ly7Var = new ly7(context, null);
                                final ly7 ly7Var2 = new ly7(context, null);
                                final ly7 ly7Var3 = new ly7(context, null);
                                linearLayout.addView(ly7Var2, x2f.l(0.3f, 0, -2));
                                final byte b = 0;
                                ly7Var2.setOnScrollListener(new iy7() { // from class: kg
                                    @Override // iy7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        ly7 ly7Var4 = ly7Var3;
                                        ly7 ly7Var5 = ly7Var;
                                        ly7 ly7Var6 = ly7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ly7Var.setMinValue(0);
                                ly7Var.setMaxValue(11);
                                linearLayout.addView(ly7Var, x2f.l(0.3f, 0, -2));
                                ly7Var.setFormatter(new e((byte) 22));
                                ly7Var.setOnValueChangedListener(new lg(ly7Var2, ly7Var, ly7Var3, (byte) 0));
                                final byte b2 = 1;
                                ly7Var.setOnScrollListener(new iy7() { // from class: kg
                                    @Override // iy7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        ly7 ly7Var4 = ly7Var3;
                                        ly7 ly7Var5 = ly7Var;
                                        ly7 ly7Var6 = ly7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                ly7Var3.setMinValue(i + i7);
                                ly7Var3.setMaxValue(i2 + i7);
                                ly7Var3.setValue(i7 + i3);
                                linearLayout.addView(ly7Var3, x2f.l(0.4f, 0, -2));
                                ly7Var3.setOnValueChangedListener(new lg(ly7Var2, ly7Var, ly7Var3, (byte) 1));
                                final byte b3 = 2;
                                ly7Var3.setOnScrollListener(new iy7() { // from class: kg
                                    @Override // iy7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        ly7 ly7Var4 = ly7Var3;
                                        ly7 ly7Var5 = ly7Var;
                                        ly7 ly7Var6 = ly7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    dk.d(ly7Var6, ly7Var5, ly7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(ly7Var2, ly7Var, ly7Var3);
                                if (z) {
                                    d(ly7Var2, ly7Var, ly7Var3);
                                }
                                if (i4 != -1) {
                                    ly7Var2.setValue(i4);
                                    ly7Var.setValue(i5);
                                    ly7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(fi6.M0(2131745184, null), new mg(z, ly7Var2, ly7Var, ly7Var3, wfVar));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, bk bkVar) {
                                Object obj;
                                int i;
                                if (context == null) {
                                    return;
                                }
                                int v0 = vxb.v0(null, vxb.d5, false);
                                int v02 = vxb.v0(null, vxb.b5, false);
                                vxb.v0(null, vxb.sj, false);
                                vxb.v0(null, vxb.wj, false);
                                vxb.v0(null, vxb.y8, false);
                                vxb.v0(null, vxb.A8, false);
                                vxb.v0(null, vxb.c6, false);
                                int v03 = vxb.v0(null, vxb.Bi, false);
                                int v04 = vxb.v0(null, vxb.xi, false);
                                int v05 = vxb.v0(null, vxb.zi, false);
                                rjd rjdVar = new rjd(context, (rxb) null);
                                Object obj2 = rjdVar.a;
                                ((vy0) obj2).u0 = false;
                                ly7 ly7Var = new ly7(context, null);
                                ly7Var.setTextColor(v0);
                                ly7Var.setTextOffset(bm.M(10.0f));
                                ly7Var.setItemCount(5);
                                zi ziVar = new zi(context, null);
                                ziVar.setItemCount(5);
                                ziVar.setTextColor(v0);
                                ziVar.setTextOffset(-bm.M(10.0f));
                                bj bjVar = new bj(context, null);
                                bjVar.setItemCount(5);
                                bjVar.setTextColor(v0);
                                bjVar.setTextOffset(-bm.M(34.0f));
                                ui uiVar = new ui(context, ly7Var, ziVar, bjVar, (byte) 2);
                                uiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                uiVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(v0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(bm.o());
                                frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new s8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                uiVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                ac acVar = new ac(context, (byte) 2);
                                linearLayout.addView(ly7Var, x2f.l(0.5f, 0, ov7.s4));
                                ly7Var.setMinValue(0);
                                ly7Var.setMaxValue(365);
                                ly7Var.setWrapSelectorWheel(false);
                                ly7Var.setFormatter(new e((byte) 25));
                                cf cfVar = new cf((Object) ly7Var, (Object) ziVar, (Object) bjVar, (byte) 1);
                                ly7Var.setOnValueChangedListener(cfVar);
                                ziVar.setMinValue(0);
                                ziVar.setMaxValue(23);
                                linearLayout.addView(ziVar, x2f.l(0.2f, 0, ov7.s4));
                                ziVar.setFormatter(new e((byte) 26));
                                ziVar.setOnValueChangedListener(cfVar);
                                bjVar.setMinValue(0);
                                bjVar.setMaxValue(59);
                                bjVar.setValue(0);
                                bjVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(bjVar, x2f.l(0.3f, 0, ov7.s4));
                                bjVar.setOnValueChangedListener(cfVar);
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
                                        bjVar.setValue(calendar.get(12));
                                        ziVar.setValue(calendar.get(11));
                                        ly7Var.setValue(timeInMillis);
                                    }
                                }
                                g(null, null, 0L, 0L, 0, ly7Var, ziVar, bjVar);
                                acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                                acVar.setGravity(17);
                                acVar.setTextColor(v03);
                                acVar.setTextSize(1, 14.0f);
                                acVar.setTypeface(bm.o());
                                int M = bm.M(8.0f);
                                acVar.setBackgroundDrawable(vxb.g0(M, M, M, M, i, v05, v05));
                                acVar.setText(str2);
                                uiVar.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                                acVar.setOnClickListener(new rg(ly7Var, ziVar, bjVar, calendar, bkVar, rjdVar, (byte) 0));
                                vy0 vy0Var = (vy0) obj;
                                vy0Var.N = uiVar;
                                vy0Var.show();
                                vy0Var.o0(v02);
                                vy0Var.H(v02);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                            
                                if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:154:0x06b0  */
                            /* JADX WARN: Removed duplicated region for block: B:157:0x06fc  */
                            /* JADX WARN: Removed duplicated region for block: B:160:0x07d4  */
                            /* JADX WARN: Removed duplicated region for block: B:171:0x0879  */
                            /* JADX WARN: Removed duplicated region for block: B:175:0x0945  */
                            /* JADX WARN: Removed duplicated region for block: B:178:0x0953  */
                            /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
                            /* JADX WARN: Removed duplicated region for block: B:194:0x0814  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x0714  */
                            /* JADX WARN: Removed duplicated region for block: B:258:0x06d7  */
                            /* JADX WARN: Type inference failed for: r8v31 */
                            /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, rxb, vd] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final xa7 xa7Var, final SparseArray[] sparseArrayArr, final sa7 sa7Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final on1 on1Var, final rxb rxbVar) {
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
                                de deVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                dj2 dj2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                de deVar2;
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
                                TLRPC.MessageAction messageAction2;
                                int i11;
                                int i12;
                                final int i13;
                                TLRPC.Message message;
                                int i14;
                                xa7 xa7Var2 = xa7Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rxbVar, parentActivity);
                                float f = on1Var != null ? 0.5f : 0.6f;
                                de deVar3 = alertDialog$Builder2.a;
                                deVar3.O0 = f;
                                int size = sa7Var != null ? sa7Var.d.size() : xa7Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = ri3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (xa7Var2 == null || (message = xa7Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (sa7Var != null) {
                                            ArrayList arrayList = sa7Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((xa7) arrayList.get(0)).k != null && ((xa7) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((xa7) arrayList.get(0)).k.date;
                                                i13 = ((xa7) arrayList.get(0)).k.schedule_repeat_period;
                                                i12 = i15;
                                            }
                                        }
                                        i12 = 0;
                                        i13 = 0;
                                    } else {
                                        i12 = message.date;
                                        i13 = i14;
                                    }
                                    if (i12 > 0 && i13 > 0) {
                                        String a0 = fi6.a0(null, null, 2131748235, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = fi6.M0(2131748231, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = fi6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = fi6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = fi6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, rxbVar, parentActivity);
                                        String M0 = fi6.M0(2131748229, null);
                                        de deVar4 = alertDialog$Builder3.a;
                                        deVar4.S = M0;
                                        deVar4.U = fi6.M0(2131748230, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new vd() { // from class: th
                                            @Override // vd
                                            public final void o(de deVar5, int i17) {
                                                sa7 sa7Var2 = sa7.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (sa7Var2 != null) {
                                                    ArrayList arrayList2 = sa7Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        nga.B(i18).t((xa7) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                nga.B(i18).t(xa7Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(fi6.M0(2131748242, null), new vd() { // from class: xh
                                            @Override // vd
                                            public final void o(de deVar5, int i17) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList2;
                                                int i18;
                                                long j4;
                                                ArrayList arrayList3;
                                                TLRPC.Peer peer;
                                                int i19;
                                                long j5;
                                                ArrayList arrayList4;
                                                boolean z18 = z17;
                                                int i20 = currentAccount;
                                                long e = z18 ? wkc.h(i20).e() : j3;
                                                xa7 xa7Var3 = xa7Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (xa7Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    sa7 sa7Var2 = sa7Var;
                                                    if (sa7Var2 != null) {
                                                        ArrayList arrayList7 = sa7Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            xa7 xa7Var4 = (xa7) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(xa7Var4.f1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (xa7Var4.k.random_id == 0 || xa7Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(xa7Var4.k.random_id));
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
                                                        arrayList6.add(Integer.valueOf(xa7Var3.f1()));
                                                        if (encryptedChat2 != null && xa7Var3.k.random_id != 0 && xa7Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(xa7Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            ij7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = xa7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    ij7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = xa7Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                xa7 xa7Var5 = (xa7) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = xa7Var5.k.random_id;
                                                                if (j8 != 0 && xa7Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        ij7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(fi6.M0(2131752564, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        deVar4.O = new DialogInterface.OnDismissListener() { // from class: uh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                on1 on1Var2 = on1Var;
                                                switch (b2) {
                                                    case 0:
                                                        on1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (on1Var2 != null) {
                                                            on1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (on1Var2 != null) {
                                                            on1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    xa7Var2 = xa7Var;
                                }
                                final on1 on1Var2 = on1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                ij7.s1(i17).n4.h.g(TimeUnit.SECONDS);
                                if (xa7Var2 != null) {
                                    z3 = !xa7Var2.V2() || Math.abs(currentTime - xa7Var2.k.date) > 86400;
                                    if (xa7Var2.R3()) {
                                        TLRPC.Message message2 = xa7Var2.k;
                                        z4 = message2.paid_suggested_post_stars;
                                        z2 = message2.paid_suggested_post_ton;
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
                                                xa7 xa7Var3 = (xa7) sparseArrayArr[i3].valueAt(i19);
                                                if (xa7Var3.V2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (xa7Var3.R3()) {
                                                    TLRPC.Message message3 = xa7Var3.k;
                                                    z19 |= message3.paid_suggested_post_stars;
                                                    z2 |= message3.paid_suggested_post_ton;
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
                                if (sa7Var != null) {
                                    ArrayList arrayList2 = sa7Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        xa7 xa7Var4 = (xa7) arrayList2.get(i20);
                                        if (xa7Var4.R3()) {
                                            TLRPC.Message message4 = xa7Var4.k;
                                            i11 = i20;
                                            z6 |= message4.paid_suggested_post_stars;
                                            z2 |= message4.paid_suggested_post_ton;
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
                                boolean z20 = user != null && ij7.s1(i17).X2;
                                int i21 = user != null ? ij7.s1(i17).W2 : ij7.s1(i17).V2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || bf2.T(chat) || encryptedChat != null) {
                                                deVar = deVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == wkc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (xa7Var2 != null) {
                                                    i6 = (xa7Var2.o4() || !((messageAction = xa7Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(xa7Var2.P3() || z7 || bf2.N(chat)) || currentTime - xa7Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !xa7Var2.P3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                xa7 xa7Var5 = (xa7) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = xa7Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((xa7Var5.P3() || z7 || (chat != null && bf2.w(2, chat))) && currentTime - xa7Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !xa7Var5.P3()) {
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
                                                if (i6 <= 0 || !z5 || (user != null && klc.z(user))) {
                                                    deVar = deVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    dj2 dj2Var2 = new dj2(1, rxbVar, parentActivity);
                                                    dj2Var2.setBackgroundDrawable(vxb.K0(false));
                                                    if (z8) {
                                                        dj2Var = dj2Var2;
                                                        dj2Var.e(fi6.a0("DeleteMessagesOptionAlso", null, 2131751484, klc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        dj2Var = dj2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751485;
                                                        } else if (z11 || i6 == size) {
                                                            dj2Var.e(fi6.M0(2131751499, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751485;
                                                            str = null;
                                                        }
                                                        dj2Var.e(fi6.M0(i7, str), "", false, false, false);
                                                    }
                                                    dj2 dj2Var3 = dj2Var;
                                                    dj2Var3.setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                                    frameLayout.addView(dj2Var3, x2f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    dj2Var3.setOnClickListener(new xe(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    deVar3.H = (byte) 9;
                                                    deVar = deVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (xa7Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = xa7Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (sa7Var != null) {
                                                        arrayList3.addAll(sa7Var.d);
                                                    } else {
                                                        arrayList3.add(xa7Var2);
                                                    }
                                                }
                                                i9 = (!xa7Var2.o4() && xa7.B0(xa7Var2.k) == j && ((messageAction2 = xa7Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && xa7Var2.P3() && currentTime - xa7Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        xa7 xa7Var6 = (xa7) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && xa7Var6.P3()) {
                                                            TLRPC.Message message5 = xa7Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(xa7Var6);
                                                        i29 = i30 + 1;
                                                        i26 = i10;
                                                    }
                                                    i26--;
                                                    i27 = i28;
                                                }
                                                i9 = i27;
                                            }
                                            int i31 = i9;
                                            byte b2 = 0;
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new yh(b2)).mapToLong(new zh(b2)).distinct().mapToObj(new LongFunction() { // from class: ai
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? ij7.s1(i32).X1(Long.valueOf(j4)) : ij7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new yh((byte) 1)).filter(new bi((byte) 0, wkc.h(i17).e())).collect(Collectors.toCollection(new hn1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    hh3 hh3Var = new hh3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (on1Var2 != null) {
                                                        final byte b3 = 0;
                                                        hh3Var.G0 = new DialogInterface.OnDismissListener() { // from class: uh
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                on1 on1Var22 = on1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        on1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (on1Var22 != null) {
                                                                            on1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (on1Var22 != null) {
                                                                            on1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    hh3Var.show();
                                                    return;
                                                }
                                                final de[] deVarArr = {new de(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = ij7.i1(chat);
                                                    tL_channels_getParticipant.participant = ij7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final on1 on1Var3 = on1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: ci
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final de[] deVarArr2 = deVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final xa7 xa7Var7 = xa7Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final sa7 sa7Var2 = sa7Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final on1 on1Var4 = on1Var3;
                                                            final rxb rxbVar2 = rxbVar;
                                                            bm.f3(new Runnable() { // from class: kf
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    de[] deVarArr3 = deVarArr2;
                                                                    int[] iArr7 = iArr5;
                                                                    iArr7[0] = iArr7[0] + 1;
                                                                    int[] iArr8 = iArr6;
                                                                    int i37 = i33;
                                                                    iArr8[i37] = 0;
                                                                    TLObject tLObject2 = tLObject;
                                                                    TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                    if (tLObject2 != null) {
                                                                        channelParticipantArr4[i37] = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                                    }
                                                                    if (iArr7[0] == i34) {
                                                                        try {
                                                                            deVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        deVarArr3[0] = null;
                                                                        dk.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, xa7Var7, sparseArrayArr2, sa7Var2, i35, i36, channelParticipantArr4, runnable2, on1Var4, rxbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    on1Var2 = on1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                bm.g3(new xd7((Object) deVarArr, (Object) iArr, i17, (Object) on1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                dj2 dj2Var4 = new dj2(1, rxbVar, parentActivity);
                                                dj2Var4.setBackgroundDrawable(vxb.K0(false));
                                                dj2Var4.e(fi6.M0(2131751485, null), "", false, false, false);
                                                dj2Var4.setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                                                frameLayout2.addView(dj2Var4, x2f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                dj2Var4.setOnClickListener(new xe(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                deVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            deVar = deVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        de deVar5 = deVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        vd vdVar = new vd() { // from class: wh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // vd
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void o(de deVar6, int i37) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList6;
                                                int i38;
                                                long j5;
                                                char c;
                                                ArrayList arrayList7;
                                                ?? r3;
                                                ArrayList arrayList8;
                                                long j6;
                                                int i39;
                                                int size3;
                                                int i40;
                                                long j7;
                                                TLRPC.Peer peer;
                                                long j8;
                                                boolean z23 = z12;
                                                int i41 = i36;
                                                long e = z23 ? wkc.h(i41).e() : j4;
                                                xa7 xa7Var7 = xa7Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (xa7Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    sa7 sa7Var2 = sa7Var;
                                                    if (sa7Var2 != null) {
                                                        ArrayList arrayList12 = sa7Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            xa7 xa7Var8 = (xa7) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (xa7.e3(xa7Var8.k)) {
                                                                arrayList10.add(xa7Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(xa7Var8.f1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (xa7Var8.k.random_id != 0 && xa7Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(xa7Var8.k.random_id));
                                                                        arrayList9 = arrayList13;
                                                                    }
                                                                    i44++;
                                                                    e = j8;
                                                                    i41 = i45;
                                                                }
                                                            }
                                                            j8 = e;
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                        i38 = i41;
                                                        j5 = e;
                                                    } else {
                                                        i38 = i41;
                                                        j5 = e;
                                                        c = 0;
                                                        if (xa7.e3(xa7Var7.k)) {
                                                            arrayList10.add(xa7Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(xa7Var7.f1()));
                                                            if (encryptedChat2 != null && xa7Var7.k.random_id != 0 && xa7Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(xa7Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = xa7Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    ij7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
                                                                } else {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                }
                                                                size3 = arrayList8.size();
                                                                i40 = r3;
                                                                while (i40 < size3) {
                                                                    Object obj = arrayList8.get(i40);
                                                                    i40++;
                                                                    xa7 xa7Var9 = (xa7) obj;
                                                                    ij7 s1 = ij7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(xa7Var9.f1()));
                                                                    if (j6 == 0 || !ri3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = bf2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    wl7 messagesStorage = s1.getMessagesStorage();
                                                                    int Q0 = xa7Var9.Q0();
                                                                    messagesStorage.getClass();
                                                                    ro6 ro6Var = new ro6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(Q0));
                                                                    ro6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new mg7((Object) messagesStorage, (Object) ro6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().R0(j6, arrayList15, true, true, xa7.f5(xa7Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().V1(j6, j7, arrayList15, null);
                                                                    ov7 notificationCenter = s1.getNotificationCenter();
                                                                    Long valueOf = Long.valueOf(j7);
                                                                    Integer valueOf2 = Integer.valueOf((int) r3);
                                                                    Object[] objArr = new Object[6];
                                                                    objArr[r3] = arrayList15;
                                                                    objArr[i39] = valueOf;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    objArr[2] = bool;
                                                                    objArr[3] = bool;
                                                                    objArr[4] = bool;
                                                                    objArr[5] = valueOf2;
                                                                    notificationCenter.k(ov7.v, objArr);
                                                                    if (!xa7.f5(xa7Var9.k) || xa7Var9.d5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(xa7.B0(xa7Var9.k));
                                                                        TLRPC.Message message6 = xa7Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = xa7Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new yq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(xa7.B0(xa7Var9.k));
                                                                        tL_deleteWelcomeMessage.id = xa7Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new yq0(r3));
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
                                                    i40 = r3;
                                                    while (i40 < size3) {
                                                    }
                                                } else {
                                                    long j11 = e;
                                                    int i46 = 0;
                                                    int i47 = 1;
                                                    while (i47 >= 0) {
                                                        ArrayList arrayList17 = new ArrayList();
                                                        int i48 = i46;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i48 >= sparseArrayArr2[i47].size()) {
                                                                break;
                                                            }
                                                            arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                            i48++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            arrayList6 = new ArrayList();
                                                            int i49 = i46;
                                                            while (i49 < sparseArrayArr2[i47].size()) {
                                                                xa7 xa7Var10 = (xa7) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = xa7Var10.k.random_id;
                                                                if (j12 != 0 && xa7Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        ij7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            deVar2 = deVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                deVar2.S = fi6.M0(2131751455, null);
                                            } else {
                                                deVar2.S = fi6.a0(null, null, 2131751478, fi6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            deVar2 = deVar5;
                                            deVar2.S = fi6.M0(2131743394, null);
                                        } else {
                                            deVar2 = deVar5;
                                            str2 = null;
                                            deVar2.S = fi6.a0(null, null, 2131743395, fi6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            deVar2.U = fi6.M0(2131754078, null);
                                                        } else {
                                                            deVar2.U = fi6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        deVar2.U = fi6.M0((xa7Var == null || !xa7.e3(xa7Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        deVar2.U = fi6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    deVar2.U = fi6.a0("DeleteMessagesTextGroup", null, 2131751480, fi6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    deVar2.U = bm.V2(fi6.a0("DeleteMessagesText", null, 2131751481, fi6.G(i34, "messages", new Object[0]), klc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                deVar2.U = fi6.a0(null, null, 2131751479, fi6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                deVar2.U = fi6.M0(2131754078, null);
                                            } else {
                                                deVar2.U = fi6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            deVar2.U = fi6.M0(2131754048, str2);
                                        } else {
                                            deVar2.U = fi6.M0(2131754049, str2);
                                        }
                                        if (xa7Var == null) {
                                            z13 = xa7Var.w3() && !xa7.n3(xa7Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) xa7Var.k.media).until_date * 1000;
                                                str3 = fi6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    xa7 xa7Var7 = (xa7) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = xa7Var7.w3() && !xa7.n3(xa7Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) xa7Var7.k.media).until_date * 1000;
                                                        str3 = fi6.D0().t0().format(new Date(j6));
                                                        z23 = System.currentTimeMillis() < j6;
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
                                                int g = (int) ij7.s1(i36).n4.h.g(timeUnit);
                                                deVar2.S = fi6.M0(2131743890, null);
                                                deVar2.U = bm.V2(fi6.a0(null, null, 2131743889, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(fi6.M0(2131743892, null), vdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(fi6.M0(z12 ? 2131745963 : 2131751557, null), vdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                deVar2.S = fi6.M0(2131753466, null);
                                                deVar2.U = bm.V2(fi6.a0(null, null, 2131753467, str3));
                                                alertDialog$Builder4.h(fi6.M0(2131751557, null), vdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) ij7.s1(i36).n4.h.g(timeUnit);
                                            r8 = 0;
                                            deVar2.S = fi6.M0(2131743893, null);
                                            deVar2.U = bm.V2(fi6.a0(null, null, 2131743891, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(fi6.M0(2131743892, null), vdVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(fi6.M0(2131752564, r8), r8);
                                        deVar2.O = new DialogInterface.OnDismissListener() { // from class: uh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                on1 on1Var22 = on1Var;
                                                switch (b22) {
                                                    case 0:
                                                        on1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (on1Var22 != null) {
                                                            on1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (on1Var22 != null) {
                                                            on1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(deVar2);
                                        textView = (TextView) deVar2.d(-1);
                                        if (textView != null) {
                                            xyb.X(textView, vxb.k7, r8);
                                        }
                                        textView2 = (TextView) deVar2.d(-3);
                                        if (textView2 == null) {
                                            deVar2.u0.setPadding(bm.M(12.0f), bm.M(0.0f), bm.M(8.0f), bm.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) deVar2.u0.getLayoutParams()).topMargin = bm.M(-8.0f);
                                            xyb.X(textView2, vxb.k7, null);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    z7 = z20;
                                }
                                z8 = false;
                                if (chat != null) {
                                }
                                i5 = i17;
                                if (z15) {
                                }
                                deVar = deVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                de deVar52 = deVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                vd vdVar2 = new vd() { // from class: wh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // vd
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void o(de deVar6, int i372) {
                                        SparseArray[] sparseArrayArr2;
                                        ArrayList arrayList6;
                                        int i382;
                                        long j52;
                                        char c;
                                        ArrayList arrayList7;
                                        ?? r3;
                                        ArrayList arrayList8;
                                        long j62;
                                        int i39;
                                        int size3;
                                        int i40;
                                        long j7;
                                        TLRPC.Peer peer;
                                        long j8;
                                        boolean z232 = z12;
                                        int i41 = i362;
                                        long e = z232 ? wkc.h(i41).e() : j42;
                                        xa7 xa7Var72 = xa7Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (xa7Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            sa7 sa7Var2 = sa7Var;
                                            if (sa7Var2 != null) {
                                                ArrayList arrayList12 = sa7Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    xa7 xa7Var8 = (xa7) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (xa7.e3(xa7Var8.k)) {
                                                        arrayList10.add(xa7Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(xa7Var8.f1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (xa7Var8.k.random_id != 0 && xa7Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(xa7Var8.k.random_id));
                                                                arrayList9 = arrayList13;
                                                            }
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                    }
                                                    j8 = e;
                                                    i44++;
                                                    e = j8;
                                                    i41 = i45;
                                                }
                                                i382 = i41;
                                                j52 = e;
                                            } else {
                                                i382 = i41;
                                                j52 = e;
                                                c = 0;
                                                if (xa7.e3(xa7Var72.k)) {
                                                    arrayList10.add(xa7Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(xa7Var72.f1()));
                                                    if (encryptedChat2 != null && xa7Var72.k.random_id != 0 && xa7Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(xa7Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = xa7Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            ij7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
                                                        } else {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                        }
                                                        size3 = arrayList8.size();
                                                        i40 = r3;
                                                        while (i40 < size3) {
                                                            Object obj = arrayList8.get(i40);
                                                            i40++;
                                                            xa7 xa7Var9 = (xa7) obj;
                                                            ij7 s1 = ij7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(xa7Var9.f1()));
                                                            if (j62 == 0 || !ri3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = bf2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            wl7 messagesStorage = s1.getMessagesStorage();
                                                            int Q0 = xa7Var9.Q0();
                                                            messagesStorage.getClass();
                                                            ro6 ro6Var = new ro6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(Q0));
                                                            ro6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new mg7((Object) messagesStorage, (Object) ro6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().R0(j62, arrayList15, true, true, xa7.f5(xa7Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().V1(j62, j7, arrayList15, null);
                                                            ov7 notificationCenter = s1.getNotificationCenter();
                                                            Long valueOf = Long.valueOf(j7);
                                                            Integer valueOf2 = Integer.valueOf((int) r3);
                                                            Object[] objArr = new Object[6];
                                                            objArr[r3] = arrayList15;
                                                            objArr[i39] = valueOf;
                                                            Boolean bool = Boolean.FALSE;
                                                            objArr[2] = bool;
                                                            objArr[3] = bool;
                                                            objArr[4] = bool;
                                                            objArr[5] = valueOf2;
                                                            notificationCenter.k(ov7.v, objArr);
                                                            if (!xa7.f5(xa7Var9.k) || xa7Var9.d5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(xa7.B0(xa7Var9.k));
                                                                TLRPC.Message message6 = xa7Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = xa7Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new yq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(xa7.B0(xa7Var9.k));
                                                                tL_deleteWelcomeMessage.id = xa7Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new yq0(r3));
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
                                            i40 = r3;
                                            while (i40 < size3) {
                                            }
                                        } else {
                                            long j11 = e;
                                            int i46 = 0;
                                            int i47 = 1;
                                            while (i47 >= 0) {
                                                ArrayList arrayList17 = new ArrayList();
                                                int i48 = i46;
                                                while (true) {
                                                    sparseArrayArr2 = sparseArrayArr;
                                                    if (i48 >= sparseArrayArr2[i47].size()) {
                                                        break;
                                                    }
                                                    arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                    i48++;
                                                }
                                                if (encryptedChat2 != null) {
                                                    arrayList6 = new ArrayList();
                                                    int i49 = i46;
                                                    while (i49 < sparseArrayArr2[i47].size()) {
                                                        xa7 xa7Var10 = (xa7) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = xa7Var10.k.random_id;
                                                        if (j12 != 0 && xa7Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                ij7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                sparseArrayArr2[i47].clear();
                                                i47--;
                                                i46 = i51;
                                            }
                                        }
                                        runnable.run();
                                    }
                                };
                                if (z12) {
                                }
                                if (z12) {
                                }
                                if (xa7Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(fi6.M0(2131752564, r8), r8);
                                deVar2.O = new DialogInterface.OnDismissListener() { // from class: uh
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        on1 on1Var22 = on1Var;
                                        switch (b22) {
                                            case 0:
                                                on1Var22.run();
                                                break;
                                            case 1:
                                                if (on1Var22 != null) {
                                                    on1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (on1Var22 != null) {
                                                    on1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(deVar2);
                                textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) deVar2.d(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static de z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = fi6.M0(2131748435, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = fi6.M0(2131748436, null);
                                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(fi6.M0(2131748438, null), new ke(launchActivity, (byte) 2));
                                return deVar;
                            }
                        }
