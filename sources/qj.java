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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class qj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static pd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder T2 = ol.T2(of6.M0(2131747018, null));
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = T2;
        int i = wtb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, wtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(of6.M0(2131747014, null), new ve(activity, (byte) 0));
        alertDialog$Builder.g(of6.M0(2131751729, null), null);
        return pdVar;
    }

    public static pd B(Activity activity, boolean z, TLRPC.User user, hj7 hj7Var, rtb rtbVar) {
        int[] iArr = new int[1];
        String[] strArr = {of6.M0(2131745332, null), of6.M0(2131745331, null), of6.M0(2131745330, null), of6.M0(2131745329, null)};
        LinearLayout m = wt2.m(activity, 1);
        m.setPadding(0, 0, 0, ol.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(of6.M0(2131748587, null));
        } else if (user != null) {
            textView.setText(of6.a0(null, null, 2131748584, lhc.k(user, true)));
        } else {
            textView.setText(of6.M0(2131748585, null));
        }
        uub.X(textView, wtb.j5, rtbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((of6.a0 ? 5 : 3) | 48);
        m.addView(textView, sye.t(-2, -2, (of6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            s79 s79Var = new s79(activity, rtbVar);
            s79Var.d = (byte) 42;
            s79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            s79Var.setTag(Integer.valueOf(i));
            a(s79Var, wtb.g7, wtb.E5, rtbVar);
            s79Var.b(strArr[i], iArr[0] == i);
            m.addView(s79Var);
            s79Var.setOnClickListener(new uf(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
        pd pdVar = alertDialog$Builder.a;
        if (z) {
            pdVar.S = of6.M0(2131748586, null);
        } else {
            int i2 = wtb.L5;
            int g = rtbVar != null ? rtbVar.g(i2) : wtb.w0(null, i2, false);
            pdVar.c0 = new cka(activity, 0);
            pdVar.d0 = g;
            pdVar.e0 = -1;
            if (rtbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(of6.M0(2131745174, null), new o(iArr, hj7Var, (byte) 7));
        alertDialog$Builder.h(of6.M0(2131752562, null), null);
        return pdVar;
    }

    public static ky0 C(final long j, final long j2, final rtb rtbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        ky0 i = np8.i(eVar.getParentActivity(), false, 1, rtbVar);
        i.O = of6.M0(2131747638, null);
        i.P = true;
        CharSequence[] charSequenceArr = {of6.a0("MuteFor", null, 2131748055, of6.G(1, "Hours", new Object[0])), of6.a0("MuteFor", null, 2131748055, of6.G(8, "Hours", new Object[0])), of6.a0("MuteFor", null, 2131748055, of6.G(2, "Days", new Object[0])), of6.M0(2131748056, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ah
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
                eu7.n(xgc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (b41.a(eVar2)) {
                    b41.z(eVar2, i3, 0, rtbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, rtb rtbVar, oj ojVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = wtb.j5;
        if (rtbVar != null) {
            w0 = rtbVar.g(i);
            w02 = rtbVar.g(wtb.h5);
            rtbVar.g(wtb.Aj);
            rtbVar.g(wtb.Ej);
            rtbVar.g(wtb.E8);
            rtbVar.g(wtb.G8);
            rtbVar.g(wtb.i6);
            w03 = rtbVar.g(wtb.Ji);
            w04 = rtbVar.g(wtb.Fi);
            w05 = rtbVar.g(wtb.Hi);
        } else {
            w0 = wtb.w0(null, i, false);
            w02 = wtb.w0(null, wtb.h5, false);
            wtb.w0(null, wtb.Aj, false);
            wtb.w0(null, wtb.Ej, false);
            wtb.w0(null, wtb.E8, false);
            wtb.w0(null, wtb.G8, false);
            wtb.w0(null, wtb.i6, false);
            w03 = wtb.w0(null, wtb.Ji, false);
            w04 = wtb.w0(null, wtb.Fi, false);
            w05 = wtb.w0(null, wtb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        rfd rfdVar = new rfd(context, rtbVar);
        ((ky0) rfdVar.a).u0 = false;
        int[] iArr = {30, 60, ds7.E1, ds7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        dj djVar = new dj(context, rtbVar, iArr);
        djVar.setMinValue(0);
        djVar.setMaxValue(20);
        djVar.setTextColor(w0);
        djVar.setValue(0);
        byte b = 1;
        djVar.setFormatter(new wg(iArr, b));
        yi yiVar = new yi(context, djVar, b);
        yiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131748053, null));
        textView.setTextColor(w0);
        wt2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        yiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(djVar, sye.l(1.0f, 0, ds7.s4));
        djVar.setOnValueChangedListener(new ig((byte) 18));
        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        int M = ol.M(8.0f);
        xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i2, i3, i3));
        xbVar.setText(of6.M0(2131753851, null));
        yiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new jg((Object) iArr, (Object) djVar, (Object) ojVar, (Object) rfdVar, (byte) 2));
        ky0 ky0Var = (ky0) rfdVar.a;
        ky0Var.N = yiVar;
        ky0Var.show();
        ky0Var.o0(w02);
        ky0Var.H(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = wtb.L5;
        hashMap.put("info1", Integer.valueOf(wtb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(wtb.w0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, wtb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        pdVar.X = true;
        alertDialog$Builder.j(of6.M0(2131751998, null), null);
        pdVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pd F(Activity activity, long j, final long j2, int i, final Runnable runnable, rtb rtbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = yg7.s1(xgc.t0).X3;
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
            charSequenceArr = new String[]{of6.M0(2131747594, null), of6.M0(2131747596, null), of6.M0(2131747595, null), of6.M0(2131747597, null), of6.M0(2131747593, null)};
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
                charSequenceArr2[0] = of6.M0(2131747596, null);
                charSequenceArr2[1] = of6.M0(2131747595, null);
                charSequenceArr2[c] = of6.M0(2131747597, null);
                charSequenceArr2[3] = of6.M0(2131747593, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = of6.M0(2131747596, null);
            charSequenceArr22[1] = of6.M0(2131747595, null);
            charSequenceArr22[c] = of6.M0(2131747597, null);
            charSequenceArr22[3] = of6.M0(2131747593, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = wt2.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, rtbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            s79 s79Var = new s79(activity, rtbVar);
            s79Var.setPadding(ol.M(4.0f), i7, ol.M(4.0f), i7);
            s79Var.setTag(Integer.valueOf(i8));
            a(s79Var, wtb.g7, wtb.E5, rtbVar);
            s79Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(s79Var);
            s79Var.setOnClickListener(new View.OnClickListener() { // from class: fg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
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
                        eu7.n(xgc.t0).f(j4, j2);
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
                        eu7.n(xgc.t0).g(i13);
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
        String M0 = of6.M0(2131747620, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(of6.M0(2131752562, null), null);
        return pdVar;
    }

    public static void G(int i, long j, w73 w73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            ug ugVar = new ug(i, j, w73Var, context, photo);
            ky0 ky0Var = new ky0(1, (rtb) w73Var, context, true);
            ky0Var.F();
            ky0Var.O = of6.M0(2131745926, null);
            ky0Var.P = true;
            CharSequence[] charSequenceArr = {of6.M0(2131745935, null), of6.M0(2131745941, null), of6.M0(2131745934, null), of6.M0(2131745943, null), of6.M0(2131745940, null), of6.M0(2131745938, null), of6.M0(2131745937, null), of6.M0(2131745939, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            vg vgVar = new vg(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, w73Var, ugVar, (byte) 0);
            ky0Var.L = charSequenceArr;
            ky0Var.M = iArr;
            ky0Var.K = vgVar;
            ky0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v45, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [qd7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static rfd H(final Context context, final long j, long j2, int i, boolean z, final oj ojVar, Runnable runnable, nj njVar, rtb rtbVar) {
        ?? r22;
        hi hiVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        ev7 ev7Var;
        long j3;
        int i2;
        r7 r7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i3;
        int i4;
        hi hiVar2;
        String[] strArr2;
        int[] iArr2;
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        ky0 ky0Var;
        final r7 r7Var3;
        int i5;
        n79 n79Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = xgc.h(xgc.t0).e();
        final rfd rfdVar = new rfd(context, rtbVar);
        ((ky0) rfdVar.a).u0 = false;
        ev7 ev7Var2 = new ev7(context, rtbVar);
        int i6 = njVar.a;
        int i7 = njVar.c;
        int i8 = njVar.b;
        ev7Var2.setTextColor(i6);
        ev7Var2.setTextOffset(ol.M(10.0f));
        ev7Var2.setItemCount(5);
        final ki kiVar = new ki(context, rtbVar);
        kiVar.setWrapSelectorWheel(true);
        kiVar.setAllItemsCount(24);
        kiVar.setItemCount(5);
        kiVar.setTextColor(i6);
        kiVar.setTextOffset(-ol.M(10.0f));
        final li liVar = new li(context, rtbVar);
        liVar.setWrapSelectorWheel(true);
        liVar.setAllItemsCount(60);
        liVar.setItemCount(5);
        liVar.setTextColor(i6);
        liVar.setTextOffset(-ol.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        hi hiVar3 = new hi(context, ev7Var2, kiVar, liVar, (byte) 1);
        hiVar3.setClipToPadding(false);
        hiVar3.setClipChildren(false);
        hiVar3.setOrientation(1);
        frameLayout2.addView(hiVar3, sye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        hiVar3.addView(frameLayout4, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView4.setText(of6.M0(2131745229, null));
        } else {
            r22 = 0;
            textView4.setText(of6.M0(2131745574, null));
        }
        textView4.setTextColor(i6);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ol.o());
        frameLayout4.addView(textView4, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!uh3.D(j) || j == e || (X1 = yg7.s1(xgc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            hiVar = hiVar3;
            context2 = context;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            zArr = zArr4;
            ev7Var = ev7Var2;
            j3 = e;
            i2 = -1;
            r7Var = null;
        } else {
            String k = lhc.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout3;
            zArr = zArr4;
            hiVar = hiVar3;
            ev7Var = ev7Var2;
            j3 = e;
            i2 = -1;
            r7 r7Var4 = new r7(context, null, 0, njVar.a, false, rtbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(z2);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(R.drawable.ic_ab_other);
            r7Var4.setBackground(wtb.f0(i7, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(r7Var4, sye.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, of6.a0(null, null, 2131745565, str));
            r7Var4.setContentDescription(of6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        byte b = 13;
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, njVar, b));
            zArr2 = zArr;
            r7Var.setDelegate(new pe((Object) ojVar, (Object) zArr2, (Object) rfdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        n79 n79Var2 = new n79(context2);
        final k79 k79Var = new k79(R.raw.notify_toggle, ol.M(24.0f), ol.M(24.0f), true, null);
        k79Var.F(true);
        k79Var.h = true;
        k79Var.start();
        k79Var.I(40);
        k79Var.L(40);
        n79Var2.setScaleType(ImageView.ScaleType.CENTER);
        n79Var2.setAnimation(k79Var);
        n79Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        n79Var2.setBackground(wtb.f0(i7, 1, i2));
        viewGroup.addView(n79Var2, sye.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hi hiVar4 = hiVar;
        hiVar4.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
        ev7Var.setMinValue(0);
        ev7Var.setMaxValue(365);
        ev7Var.setWrapSelectorWheel(false);
        ev7Var.setFormatter(new e((byte) 18));
        final ev7 ev7Var3 = ev7Var;
        final long j4 = j3;
        cv7 cv7Var = new cv7() { // from class: ef
            @Override // cv7
            public final void e(ev7 ev7Var4, int i9) {
                qj.g(xb.this, null, 0L, 0L, j4 == j ? 1 : 0, ev7Var3, kiVar, liVar);
            }
        };
        ev7Var3.setOnValueChangedListener(cv7Var);
        kiVar.setMinValue(0);
        kiVar.setMaxValue(23);
        linearLayout.addView(kiVar, sye.l(0.2f, 0, ds7.s4));
        kiVar.setFormatter(new e((byte) 20));
        kiVar.setOnValueChangedListener(cv7Var);
        liVar.setMinValue(0);
        liVar.setMaxValue(59);
        liVar.setValue(0);
        liVar.setFormatter(new e((byte) 21));
        linearLayout.addView(liVar, sye.l(0.3f, 0, ds7.s4));
        liVar.setOnValueChangedListener(cv7Var);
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
                liVar.setValue(calendar2.get(12));
                kiVar.setValue(calendar2.get(11));
                ev7Var3 = ev7Var3;
                ev7Var3.setValue(timeInMillis);
            } else {
                ev7Var3 = ev7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, ev7Var3, kiVar, liVar);
        if (ConnectionsManager.getInstance(xgc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, ds7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{of6.M0(2131748243, null), "Every minute", "Every 5 minutes", of6.M0(2131748245, null), of6.M0(2131748242, null), of6.M0(2131748246, null), of6.M0(2131748244, null), of6.M0(2131748248, null), of6.M0(2131748247, null), of6.M0(2131748241, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{of6.M0(2131748243, null), of6.M0(2131748245, null), of6.M0(2131748242, null), of6.M0(2131748246, null), of6.M0(2131748244, null), of6.M0(2131748248, null), of6.M0(2131748247, null), of6.M0(2131748241, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i3 = i8;
            i4 = 0;
            hiVar2 = hiVar4;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int v = wtb.v(i8, wtb.p1(0.075f, i6));
            String[] strArr3 = strArr;
            int p1 = wtb.p1(0.1f, i6);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i6);
            i4 = 0;
            textView3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            int M = ol.M(14.0f);
            int v2 = wtb.v(v, p1);
            textView3.setBackground(wtb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i3 = i8;
            strArr2 = strArr3;
            qd7 qd7Var = new qd7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            qd7Var.run();
            frameLayout5.addView(textView3, sye.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = hiVar4;
            r2.addView(frameLayout5, sye.o(-1, -2));
            r7Var2 = r7Var;
            r8 = qd7Var;
            textView2 = frameLayout5;
            hiVar2 = r2;
        }
        xbVar.setPadding(ol.M(34.0f), i4, ol.M(34.0f), i4);
        xbVar.setGravity(17);
        xbVar.setTextColor(njVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        int i9 = njVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        xbVar.setBackground(ntb.e(i9, fArr));
        hiVar2.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        xbVar.setOnClickListener(new View.OnClickListener() { // from class: ag
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j4 == j ? 1 : 0;
                ev7 ev7Var4 = ev7Var3;
                ki kiVar2 = kiVar;
                li liVar2 = liVar;
                boolean g = qj.g(null, null, 0L, 0L, i11, ev7Var4, kiVar2, liVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ev7Var4.getValue());
                calendar4.set(11, kiVar2.getValue());
                calendar4.set(12, liVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                ojVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((ky0) rfdVar.a).w0.run();
            }
        });
        ky0 ky0Var2 = (ky0) rfdVar.a;
        ky0Var2.N = frameLayout2;
        ky0Var2.show();
        ky0Var2.setOnDismissListener(new dg(runnable, zArr5));
        ky0Var2.o0(i10);
        ky0Var2.H(i10);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i5 = 1;
            n79Var = n79Var2;
            ky0Var = ky0Var2;
            textView3.setOnClickListener(new fh(frameLayout, rtbVar, ky0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (qd7) r8));
        } else {
            ky0Var = ky0Var2;
            r7Var3 = r7Var2;
            i5 = 1;
            n79Var = n79Var2;
        }
        final ek5[] ek5VarArr = new ek5[i5];
        final ky0 ky0Var3 = ky0Var;
        final boolean[] zArr7 = zArr3;
        n79Var.setOnClickListener(new View.OnClickListener() { // from class: de
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b2 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                k79 k79Var2 = k79Var;
                int i11 = k79Var2.b0;
                if (z3) {
                    if (i11 < 40) {
                        k79Var2.I(40);
                    }
                    k79Var2.L(80);
                    k79Var2.start();
                } else {
                    if (i11 >= 40) {
                        k79Var2.I(0);
                    }
                    k79Var2.L(40);
                    k79Var2.start();
                }
                ek5[] ek5VarArr2 = ek5VarArr;
                ek5 ek5Var = ek5VarArr2[0];
                if (ek5Var != null) {
                    ek5Var.f(true);
                    ek5VarArr2[0] = null;
                }
                yg7 s1 = yg7.s1(xgc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = yg7.s1(xgc.t0).M0(Long.valueOf(-j6));
                ek5 ek5Var2 = new ek5(context, 3);
                ek5VarArr2[0] = ek5Var2;
                ek5Var2.s();
                ek5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                ek5Var2.r(20.0f);
                ek5Var2.t(ol.M(12.0f), ol.M(4.0f), wtb.p1(0.25f, -16777216));
                if (ne2.V(M02)) {
                    M0 = of6.M0(zArr8[0] ? 2131745569 : 2131745573, null);
                } else if (M02 != null || X12 == null) {
                    M0 = of6.M0(zArr8[0] ? 2131745567 : 2131745571, null);
                } else if (j6 == j4) {
                    M0 = of6.M0(zArr8[0] ? 2131745566 : 2131745570, null);
                } else {
                    M0 = of6.a0(null, null, zArr8[0] ? 2131745568 : 2131745572, lhc.l(X12));
                }
                ek5Var2.u(M0);
                ek5Var2.d = 5000L;
                ek5Var2.o(1.0f, -((r7Var3 != null ? 42 : -8) + 20));
                ek5Var2.r0 = new bh(ek5Var2, b2);
                ky0 ky0Var4 = ky0Var3;
                ky0Var4.b.setClipToPadding(false);
                ky0Var4.b.setClipChildren(false);
                ky0Var4.b.addView(ek5Var2, sye.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ek5Var2.w();
            }
        });
        return rfdVar;
    }

    public static rfd I(Context context, long j, oj ojVar, rtb rtbVar) {
        return H(context, j, -1L, 0, false, ojVar, null, new nj(rtbVar), rtbVar);
    }

    public static void J(Context context, long j, oj ojVar) {
        H(context, j, -1L, 0, false, ojVar, null, new nj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, rtb rtbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        if (str == null) {
            str = of6.M0(R.string.AppName, null);
        }
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(of6.M0(2131747545, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new ae(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static pd M(Context context, rtb rtbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = charSequence;
        alertDialog$Builder.j(str2, new ae(runnable, (byte) 4));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        return pdVar;
    }

    public static m8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        m8Var.e = true;
        m8Var.c = (short) 220;
        m8Var.setOutsideTouchable(true);
        m8Var.setClippingEnabled(true);
        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
        m8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
        m8Var.setInputMethodMode(2);
        m8Var.getContentView().setFocusableInTouchMode(true);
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
        m8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        m8Var.b();
        return m8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, rtb rtbVar, mj7 mj7Var) {
        Activity X = ol.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        pd[] pdVarArr = new pd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = str2;
        pj pjVar = new pj(context);
        pjVar.setTextSize(1, 16.0f);
        int i2 = wtb.j5;
        uub.X(pjVar, i2, rtbVar);
        uub.D(pjVar, wtb.Oi, rtbVar);
        pjVar.setHint(str3);
        pjVar.setFocusable(true);
        pjVar.setInputType(147457);
        pjVar.setImeOptions(6);
        pjVar.setMaxLines(10);
        pjVar.setPadding(ol.M(16.0f), ol.M(11.0f), ol.M(16.0f), ol.M(11.0f));
        pjVar.setCursorWidth(1.5f);
        pjVar.B(wtb.q6, rtbVar);
        if (str4 != null) {
            pjVar.setText(str4);
        }
        pjVar.setOnEditorActionListener(new hf(pjVar, i, mj7Var, pdVarArr, currentFocus, (byte) 0));
        pjVar.addTextChangedListener(new ni(i, pjVar));
        ShapeDrawable b0 = wtb.b0(ol.M(22.0f), wtb.p1(0.06f, wtb.v0(i2, rtbVar)));
        qub K = uub.K(0.06f, i2);
        pjVar.setBackground(b0);
        uub.j(pjVar, b0, K, null, rtbVar);
        LinearLayout j = cn9.j(context, 1);
        j.addView(pjVar, sye.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new jf(pjVar, i, mj7Var, b));
        alertDialog$Builder.g(of6.M0(2131752562, null), new e((byte) 19));
        pdVarArr[0] = pdVar;
        if (eVar != null) {
            ol.V2(X, eVar.getClassGuid());
        }
        pd pdVar2 = pdVarArr[0];
        pdVar2.k0 = false;
        pdVar2.setOnDismissListener(new kf(pjVar, eVar, X, b));
        pdVarArr[0].setOnShowListener(new lf(pjVar, b));
        pdVarArr[0].show();
        pjVar.setSelection(pjVar.getText().length());
    }

    public static void P(Context context, e eVar, rtb rtbVar, mj7 mj7Var) {
        O(context, eVar, of6.M0(2131744442, null), of6.M0(2131744449, null), of6.M0(2131744423, null), null, 12, of6.M0(2131751710, null), rtbVar, mj7Var);
    }

    public static rfd Q(Context context, long j, final oj ojVar, rtb rtbVar, int i) {
        int i2;
        int i3;
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        int i4 = wtb.i6;
        wtb.w0(null, i4, false);
        int w03 = wtb.w0(null, wtb.Ji, false);
        int w04 = wtb.w0(null, wtb.Fi, false);
        wtb.w0(null, wtb.Hi, false);
        if (context == null) {
            return null;
        }
        final rfd rfdVar = new rfd(context, rtbVar);
        ((ky0) rfdVar.a).u0 = false;
        final ev7 ev7Var = new ev7(context, rtbVar);
        ev7Var.setTextColor(w0);
        ev7Var.setTextOffset(ol.M(10.0f));
        ev7Var.setItemCount(5);
        final ij ijVar = new ij(context, rtbVar);
        ijVar.setWrapSelectorWheel(true);
        ijVar.setAllItemsCount(24);
        ijVar.setItemCount(5);
        ijVar.setTextColor(w0);
        ijVar.setTextOffset(-ol.M(10.0f));
        final jj jjVar = new jj(context, rtbVar);
        jjVar.setWrapSelectorWheel(true);
        jjVar.setAllItemsCount(60);
        jjVar.setItemCount(5);
        jjVar.setTextColor(w0);
        jjVar.setTextOffset(-ol.M(34.0f));
        hi hiVar = new hi(context, ev7Var, ijVar, jjVar, (byte) 7);
        hiVar.setOrientation(1);
        LinearLayout j2 = cn9.j(context, 1);
        hiVar.addView(j2, sye.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(i == 1 ? 2131744013 : 2131746809, null));
        textView.setTextColor(w0);
        wt2.t(textView, 1, 20.0f);
        j2.addView(textView, sye.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        uub.X(textView2, wtb.z6, rtbVar);
        wt2.r(14.0f, 1, 2131746808, textView2, null);
        j2.addView(textView2, sye.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        hiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ju2 ju2Var = yg7.s1(xgc.t0).l4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ju2Var.g(timeUnit) << 1;
        final long g2 = yg7.s1(xgc.t0).l4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
        ev7Var.setMinValue(0);
        ev7Var.setMaxValue(365);
        ev7Var.setWrapSelectorWheel(false);
        ev7Var.setFormatter(new fe(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        cv7 cv7Var = new cv7() { // from class: bg
            @Override // cv7
            public final void e(ev7 ev7Var2, int i7) {
                qj.g(xb.this, null, g, g2, i6, ev7Var, ijVar, jjVar);
            }
        };
        ev7Var.setOnValueChangedListener(cv7Var);
        ijVar.setMinValue(0);
        ijVar.setMaxValue(23);
        linearLayout.addView(ijVar, sye.l(0.2f, 0, ds7.s4));
        ijVar.setFormatter(new e((byte) 23));
        ijVar.setOnValueChangedListener(cv7Var);
        jjVar.setMinValue(0);
        jjVar.setMaxValue(59);
        jjVar.setValue(0);
        jjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(jjVar, sye.l(0.3f, 0, ds7.s4));
        jjVar.setOnValueChangedListener(cv7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = w02;
            i3 = i4;
        } else {
            long j3 = 1000 * j;
            i2 = w02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                jjVar.setValue(calendar.get(12));
                ijVar.setValue(calendar.get(11));
                ev7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i6, ev7Var, ijVar, jjVar);
        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(ol.o());
        xbVar.setBackground(ntb.e(w04, 8.0f));
        hiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        xbVar.setOnClickListener(new View.OnClickListener() { // from class: cg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                ev7 ev7Var2 = ev7Var;
                ij ijVar2 = ijVar;
                jj jjVar2 = jjVar;
                boolean g3 = qj.g(null, null, j4, j5, b, ev7Var2, ijVar2, jjVar2);
                long epochMilli = LocalDate.now().plusDays(ev7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ijVar2.getValue());
                calendar2.set(12, jjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                ojVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((ky0) rfdVar.a).w0.run();
            }
        });
        d5f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        xbVar2.setGravity(17);
        xbVar2.setText(of6.M0(i == 1 ? 2131748214 : 2131746806, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int M = ol.M(8.0f);
        int i8 = wtb.d6;
        int w05 = wtb.w0(null, i8, false);
        int w06 = wtb.w0(null, i3, false);
        eg0 i0 = wtb.i0(M, M, M, M, w05, w06, w06);
        qub M2 = uub.M(i8);
        qub M3 = uub.M(i3);
        xbVar2.setBackground(i0);
        uub.j(xbVar2, i0, M2, M3, null);
        hiVar.addView(xbVar2, sye.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, ojVar, rfdVar, (byte) 3));
        d5f.b(xbVar2, 0.02f, 1.2f);
        ky0 ky0Var = (ky0) rfdVar.a;
        ky0Var.N = hiVar;
        ky0Var.show();
        ky0Var.setOnDismissListener(new h5(zArr));
        ky0Var.o0(i2);
        ky0Var.H(i2);
        return rfdVar;
    }

    public static pd R(e eVar, rtb rtbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        ma6 ma6Var = new ma6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(of6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new cj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        ma6Var.setText(spannableString);
        ma6Var.setTextSize(1, 16.0f);
        uub.G(ma6Var, wtb.k5, rtbVar);
        uub.C(ma6Var, wtb.l5, rtbVar);
        ma6Var.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
        ma6Var.setMovementMethod(new kl(b));
        uub.X(ma6Var, wtb.j5, rtbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, eVar.getParentActivity());
        alertDialog$Builder.n(ma6Var);
        String M0 = of6.M0(2131753971, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(of6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        return pdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, rtb rtbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        alertDialog$Builder.a.S = of6.M0(2131748330, null);
        ev7 ev7Var = new ev7(context, null);
        ev7Var.setMinValue(0);
        ev7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ev7Var.setValue(i);
        } else if (i == 30) {
            ev7Var.setValue(16);
        } else if (i == 60) {
            ev7Var.setValue(17);
        } else if (i == 3600) {
            ev7Var.setValue(18);
        } else if (i == 86400) {
            ev7Var.setValue(19);
        } else if (i == 604800) {
            ev7Var.setValue(20);
        } else if (i == 0) {
            ev7Var.setValue(0);
        }
        ev7Var.setFormatter(new ig((byte) 8));
        alertDialog$Builder.n(ev7Var);
        alertDialog$Builder.g(of6.M0(2131751311, null), new o(encryptedChat, ev7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, vtb vtbVar, utb utbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        pj pjVar = new pj(parentActivity);
        String str2 = null;
        pjVar.setBackground(null);
        uub.F(pjVar, wtb.u5, wtb.v5, wtb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = of6.M0(2131748001, null);
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131751710, null), new cx9((byte) 26));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(ol.T2(of6.M0(2131751071, null)));
        } else {
            textView.setText(of6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(ol.M(23.0f), ol.M(12.0f), ol.M(23.0f), ol.M(6.0f));
        int i3 = wtb.j5;
        uub.X(textView, i3, null);
        linearLayout.addView(textView, sye.o(-1, -2));
        pjVar.setTextSize(1, 16.0f);
        uub.X(pjVar, i3, null);
        pjVar.setMaxLines(1);
        pjVar.setLines(1);
        pjVar.setInputType(16385);
        pjVar.setGravity(51);
        pjVar.setSingleLine(true);
        pjVar.setImeOptions(6);
        pjVar.B(wtb.G6, null);
        pjVar.setCursorSize(ol.M(20.0f));
        pjVar.setCursorWidth(1.5f);
        pjVar.setPadding(0, ol.M(4.0f), 0, 0);
        linearLayout.addView(pjVar, sye.t(-1, 36, 51, 24, 6, 24, 0));
        pjVar.setOnEditorActionListener(new th((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        z00.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        z00.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        z00.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        z00.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        z00.r(16711680, hashMap, "Red", 16711807, "Rose");
        z00.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        z00.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        z00.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        z00.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        z00.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        z00.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        z00.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        z00.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        z00.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        z00.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        z00.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        z00.r(65280, hashMap, "Green", 43115, "Jade");
        z00.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        z00.r(776785, hashMap, "Malachite", 10026904, "Mint");
        z00.r(11394989, hashMap, "Moss", 3234721, "Azure");
        z00.r(ds7.d4, hashMap, "Blue", 18347, "Cobalt");
        z00.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        z00.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        z00.r(128, hashMap, "Navy", 3101086, "Sapphire");
        z00.r(7788522, hashMap, "Sky", 32896, "Teal");
        z00.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        z00.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        z00.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        z00.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        z00.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        z00.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        z00.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        z00.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        z00.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        z00.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        z00.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        z00.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        z00.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        z00.r(15653316, hashMap, "Almond", 16776656, "Cream");
        z00.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        z00.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        z00.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        z00.r(16777215, hashMap, "White", 8421504, "Gray");
        z00.r(0, hashMap, "Black", 15266260, "Chrome");
        z00.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        z00.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        z00.r(2499381, hashMap, "Steel", 5220413, "Apple");
        z00.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        z00.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        utb i4 = utbVar == null ? wtb.B0().i(false) : utbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = ol.q(wtb.r0())[0];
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
            str = my6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        pjVar.setText(str);
        pjVar.setSelection(pjVar.length());
        lf lfVar = new lf(pjVar, b);
        pd pdVar = alertDialog$Builder.a;
        pdVar.setOnShowListener(lfVar);
        eVar.showDialog(pdVar);
        pjVar.requestFocus();
        pdVar.c(-1).setOnClickListener(new uh(eVar, pjVar, utbVar, vtbVar, pdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, pic picVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        wtb.w0(null, wtb.i6, false);
        wtb.w0(null, wtb.Ji, false);
        wtb.w0(null, wtb.Fi, false);
        wtb.w0(null, wtb.Hi, false);
        final byte b2 = 1;
        ky0 i4 = np8.i(activity, false, 1, null);
        i4.u0 = false;
        gi giVar = new gi(activity, null);
        hi hiVar = new hi(activity, giVar);
        hiVar.setOrientation(0);
        hiVar.setWeightSum(1.0f);
        giVar.setAllItemsCount(24);
        giVar.setItemCount(5);
        giVar.setTextColor(w0);
        giVar.setGravity(5);
        giVar.setTextOffset(-ol.M(12.0f));
        ii iiVar = new ii(activity, null);
        iiVar.setWrapSelectorWheel(true);
        iiVar.setAllItemsCount(60);
        iiVar.setItemCount(5);
        iiVar.setTextColor(w0);
        iiVar.setGravity(3);
        iiVar.setTextOffset(ol.M(12.0f));
        final qg qgVar = new qg(i2, i3, giVar, iiVar, i, hiVar);
        hiVar.addView(giVar, sye.l(0.5f, 0, ds7.s4));
        giVar.setFormatter(new ig((byte) 9));
        giVar.setOnValueChangedListener(new cv7() { // from class: rg
            @Override // cv7
            public final void e(ev7 ev7Var, int i5) {
                byte b3 = b;
                qg qgVar2 = qgVar;
                switch (b3) {
                    case 0:
                        qgVar2.a(Boolean.TRUE);
                        break;
                    default:
                        qgVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        hiVar.addView(iiVar, sye.l(0.5f, 0, ds7.s4));
        iiVar.setFormatter(new ig((byte) 10));
        iiVar.setOnValueChangedListener(new cv7() { // from class: rg
            @Override // cv7
            public final void e(ev7 ev7Var, int i5) {
                byte b3 = b2;
                qg qgVar2 = qgVar;
                switch (b3) {
                    case 0:
                        qgVar2.a(Boolean.TRUE);
                        break;
                    default:
                        qgVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        qgVar.a(Boolean.FALSE);
        ji jiVar = new ji(activity, giVar, iiVar);
        jiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        jiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        jiVar.addView(hiVar, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        a61 a61Var = new a61(null, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(of6.M0(2131745387, null), false, true);
        a61Var.setOnClickListener(new g5(r1, b2));
        jiVar.addView(a61Var, sye.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = jiVar;
        i4.show();
        i4.setOnDismissListener(new kf(picVar, giVar, iiVar, b2));
        i4.o0(w02);
        i4.H(w02);
        ky0[] ky0VarArr = {i4};
    }

    public static pd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, rtb rtbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = yg7.s1(xgc.t0).X3;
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
            strArr = new String[]{of6.M0(2131743254, null), of6.M0(2131745081, null), of6.M0(2131748466, null), of6.M0(2131743253, null)};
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
            strArr = new String[]{of6.M0(2131743253, null), of6.M0(2131743254, null), of6.M0(2131745081, null), of6.M0(2131748466, null), of6.M0(2131747535, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = wt2.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            s79 s79Var = new s79(activity, rtbVar);
            s79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            s79Var.setTag(Integer.valueOf(i3));
            a(s79Var, wtb.g7, wtb.E5, rtbVar);
            s79Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(s79Var);
            s79Var.setOnClickListener(new View.OnClickListener() { // from class: wf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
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
                        eu7.n(xgc.t0).f(j3, j2);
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
                            eu7.n(xgc.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            eu7.n(xgc.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = xgc.t0;
                            if (equals) {
                                eu7.n(i6).g(4);
                            } else {
                                eu7.n(i6).g(1);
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
        String M0 = of6.M0(2131743255, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(of6.M0(2131752562, null), null);
        return pdVar;
    }

    public static pd W(Context context, rtb rtbVar, String[] strArr, int i, String str, String str2, lv2 lv2Var) {
        rtb rtbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    rtbVar2 = rtbVar;
                    z = true;
                    break;
                }
            }
        }
        rtbVar2 = rtbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, context);
        int i2 = wtb.L5;
        alertDialog$Builder.l(i, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder T2 = ol.T2(str);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = T2;
        alertDialog$Builder.j(of6.M0(z ? 2131747014 : 2131752882, null), new hg(z, (Object) context, (Object) atomicBoolean, (Object) lv2Var, (byte) 0));
        alertDialog$Builder.g(of6.M0(2131752877, null), new o(atomicBoolean, lv2Var, (byte) 6));
        pdVar.setOnDismissListener(new of(atomicBoolean, lv2Var, b));
        return pdVar;
    }

    public static void X(int i, long j, int i2, pic picVar) {
        Y(i, j, i2, picVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, pic picVar, long j2) {
        rtb w73Var;
        rtb rtbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = yg7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = uh3.j(yg7.s1(i).O2(j));
        }
        long j3 = i2 * M1;
        b3b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            picVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final je jeVar = new je(i, j3, j, picVar, j4, (byte) 1);
        if (j4 <= yg7.s1(i).Y3.getLong(np8.n(j, "ask_paid_message_", "_price"), 0L)) {
            jeVar.run();
            return true;
        }
        Activity v0 = ol.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                rtbVar = null;
                String r = uh3.r(i, j);
                if (ne2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, of6.M0(2131748297, null), spannableStringBuilder, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new pic() { // from class: te
                    @Override // pic
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = yg7.s1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(np8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            b3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        ol.d3(jeVar);
                    }
                }, rtbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                w73Var = S.getResourceProvider();
                rtbVar = w73Var;
                String r2 = uh3.r(i, j);
                if (ne2.o0(i, j)) {
                    r2 = jr4.i(i, j);
                } else if (S instanceof bw1) {
                    bw1 bw1Var = (bw1) S;
                    if (bw1Var.v4 && bw1Var.a() == j && (chat = bw1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = uh3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) ol.T2(of6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) ol.T2(of6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) ol.T2(of6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, of6.M0(2131748297, null), spannableStringBuilder2, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new pic() { // from class: te
                            @Override // pic
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = yg7.s1(i4).Y3.edit();
                                    long j5 = j;
                                    edit.putLong(np8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    b3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                ol.d3(jeVar);
                            }
                        }, rtbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, of6.M0(2131748297, null), spannableStringBuilder22, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new pic() { // from class: te
                    @Override // pic
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = yg7.s1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(np8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            b3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        ol.d3(jeVar);
                    }
                }, rtbVar, true);
                return true;
            }
        }
        w73Var = new w73();
        rtbVar = w73Var;
        String r22 = uh3.r(i, j);
        if (ne2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, of6.M0(2131748297, null), spannableStringBuilder222, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new pic() { // from class: te
            @Override // pic
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = yg7.s1(i4).Y3.edit();
                    long j5 = j;
                    edit.putLong(np8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    b3b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                ol.d3(jeVar);
            }
        }, rtbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, pic picVar) {
        rtb w73Var;
        rtb rtbVar;
        if (arrayList.isEmpty()) {
            picVar.a(new HashMap());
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
            long M1 = yg7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = uh3.j(yg7.s1(i).O2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            b3b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && yg7.s1(i).Y3.getLong(np8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            picVar.a(hashMap);
            return false;
        }
        Activity v0 = ol.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                rtbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ol.T2(of6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', of6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, of6.M0(2131748297, null), spannableStringBuilder, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new se(i, max, rtbVar, picVar, v0, arrayList, hashMap), rtbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                w73Var = S.getResourceProvider();
                rtbVar = w73Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) ol.T2(of6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', of6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, of6.M0(2131748297, null), spannableStringBuilder2, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new se(i, max, rtbVar, picVar, v0, arrayList, hashMap), rtbVar, true);
                return true;
            }
        }
        w73Var = new w73();
        rtbVar = w73Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) ol.T2(of6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) ol.T2(of6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', of6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, of6.M0(2131748297, null), spannableStringBuilder22, of6.M0(2131748310, null), of6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new se(i, max, rtbVar, picVar, v0, arrayList, hashMap), rtbVar, true);
        return true;
    }

    public static void a(s79 s79Var, int i, int i2, rtb rtbVar) {
        for (int i3 = 0; i3 < s79Var.getChildCount(); i3++) {
            View childAt = s79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                uub.O((RadioButton) childAt, i, i2, rtbVar);
                return;
            }
        }
        s79Var.a(wtb.v0(i, rtbVar), wtb.v0(i2, rtbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = yg7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = uh3.j(yg7.s1(i).O2(j));
        }
        return M1 > 0 && M1 > yg7.s1(i).Y3.getLong(np8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3) {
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
        ev7Var3.setMaxValue(i5);
        ev7Var3.setMinValue(i2);
        int value = ev7Var3.getValue();
        ev7Var2.setMaxValue(value == i5 ? i6 : 11);
        ev7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = ev7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        ev7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        ev7Var.setMinValue(i);
    }

    public static void b0(pj pjVar, pd pdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            ol.u1(pjVar);
            String obj = pjVar.getText().toString();
            int i = wtb.a;
            vtb vtbVar = new vtb();
            vtbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            vtbVar.a = obj;
            wtb.g0 = wtb.Z0(wtb.I.j0);
            vtbVar.F = xgc.t0;
            wtb.v1(vtbVar, true, true, false);
            ds7.e().k(ds7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), vtbVar);
            pdVar.dismiss();
            SharedPreferences e1 = yg7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), of6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    public static long c(a61 a61Var, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3, ev7 ev7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ev7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ev7Var2.getValue() - 120) % 12);
        ev7Var.setMinValue(1);
        ev7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ev7Var.getValue();
        int value3 = ev7Var3.getValue();
        int value4 = ev7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (a61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            a61Var.setText(of6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pd c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = b3b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = uh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = uh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = uh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = uh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = uh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        b3b.v(i, false).n(new Runnable() { // from class: zg
                            @Override // java.lang.Runnable
                            public final void run() {
                                rtb w73Var;
                                Activity v0 = ol.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        w73Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        w73Var = S.getResourceProvider();
                                    }
                                    rtb rtbVar = w73Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new u4b(v0, rtbVar, l, 13, uh3.r(i2, j2), new rc((byte) 10), j2).show();
                                }
                                w73Var = new w73();
                                rtb rtbVar2 = w73Var;
                                int i22 = i;
                                long j22 = j;
                                new u4b(v0, rtbVar2, l, 13, uh3.r(i22, j22), new rc((byte) 10), j22).show();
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
                    r0(eVar, of6.M0(2131749112, null), of6.M0(2131749113, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = uh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = lhc.k(yg7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, of6.M0(2131748282, null), of6.a0(null, null, 2131748283, str2), null);
                    yg7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131748998, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131748990, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, of6.M0(2131748999, null), of6.M0(2131749004, null), null);
                            return null;
                        }
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131749005, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131749001, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131749003, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131749000, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131749002, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, of6.M0(2131748999, null), of6.M0(2131748997, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, of6.M0(2131748999, null), of6.M0(2131751062, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, of6.M0(2131748925, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, of6.M0(2131750639, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), of6.M0(2131743461, null), true);
                            return null;
                        }
                        r0(Q2, null, of6.M0(2131751062, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = ds7.M0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new i86(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new z2c(0));
                                return null;
                            }
                            eVar.presentFragment(new z2c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            ds7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new i86(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new z2c(2));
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
                                    Q4.showDialog(new i86(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new z2c(2));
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
                                    r0(eVar, null, of6.M0(2131751228, null), null);
                                    return null;
                                }
                                t0(of6.M0(2131751228, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? uh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? uh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? uh3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? uh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? uh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? uh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? uh3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            ds7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            ds7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(of6.M0(2131748272, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? yg7.s1(i).M0(Long.valueOf(-m3)) : null;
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
                                throw new UnsupportedOperationException("Method not decompiled: qj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):pd");
                            }

                            public static void d(ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                ev7Var3.setMinValue(i2);
                                int value = ev7Var3.getValue();
                                ev7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = ev7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                ev7Var.setMinValue(i);
                            }

                            public static void d0(Context context, rtb rtbVar, String str, TLRPC.WebPage webPage, final pic picVar, s72 s72Var) {
                                Activity X = ol.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final pd[] pdVarArr = new pd[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                                String M0 = of6.M0(2131746867, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131746868, null);
                                final ui uiVar = new ui(context);
                                uiVar.setTextSize(1, 16.0f);
                                int i = wtb.j5;
                                uub.X(uiVar, i, rtbVar);
                                uub.D(uiVar, wtb.Oi, rtbVar);
                                uiVar.setHint(of6.M0(2131746866, null));
                                uiVar.setInputType(17);
                                uiVar.setImeOptions(6);
                                uiVar.setMaxLines(10);
                                uiVar.setSingleLine(false);
                                uiVar.setPadding(ol.M(16.0f), ol.M(13.0f), ol.M(16.0f), ol.M(13.0f));
                                uiVar.setCursorWidth(1.5f);
                                uiVar.B(wtb.q6, rtbVar);
                                if (str != null) {
                                    uiVar.setText(str);
                                    uiVar.setSelection(str.length());
                                }
                                uiVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: og
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        ui uiVar2 = ui.this;
                                        String trim = uiVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : qj.a.matcher(trim.trim()).matches())) {
                                            ol.A3(uiVar2);
                                            return true;
                                        }
                                        picVar.a(trim);
                                        pd pdVar2 = pdVarArr[0];
                                        if (pdVar2 != null) {
                                            pdVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = wtb.b0(ol.M(22.0f), wtb.p1(0.06f, wtb.v0(i, rtbVar)));
                                qub K = uub.K(0.06f, i);
                                uiVar.setBackground(b0);
                                uub.j(uiVar, b0, K, null, rtbVar);
                                LinearLayout j = cn9.j(context, 1);
                                j.addView(uiVar, sye.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i2 = p4d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    p4d p4dVar = new p4d(context, rtbVar);
                                    p4dVar.setWebPage(webPage);
                                    j.addView(p4dVar, sye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(j);
                                pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
                                alertDialog$Builder.j(of6.M0(2131751311, null), new o(uiVar, picVar, (byte) 8));
                                alertDialog$Builder.g(of6.M0(2131752562, null), new ig((byte) 7));
                                if (s72Var != null) {
                                    alertDialog$Builder.h(of6.M0(2131751555, null), new m0(s72Var, (byte) 14));
                                }
                                pdVarArr[0] = pdVar;
                                pdVar.k0 = false;
                                pdVar.setOnDismissListener(new o1(uiVar, (byte) 2));
                                pdVarArr[0].setOnShowListener(new pg(uiVar, b));
                                pdVarArr[0].show();
                                TextView textView = (TextView) pdVarArr[0].c(-3);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                }
                            }

                            public static void e(TextView textView, ev7 ev7Var, si siVar, ti tiVar) {
                                int value = ev7Var.getValue();
                                int value2 = siVar.getValue();
                                int value3 = tiVar.getValue();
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
                                textView.setText(of6.a0(null, null, 2131746888, of6.a0(null, null, 2131746887, i > 0 ? of6.G(i, "Days", new Object[0]) : "", i2 > 0 ? of6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? of6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                pd pdVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = of6.M0(R.string.AppName, null);
                                pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 2;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        pdVar.U = of6.M0(2131748501, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        pdVar.U = of6.M0(2131746306, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        pdVar.U = of6.M0(2131751705, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            pdVar.U = of6.M0(2131749135, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131752228, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        pdVar.U = of6.M0(2131743369, null);
                                        break;
                                    case "PEER_FLOOD":
                                        pdVar.U = of6.M0(2131747844, null);
                                        alertDialog$Builder.g(of6.M0(2131748074, null), new h6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            pdVar.U = of6.M0(2131749133, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131752226, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            pdVar.U = of6.M0(2131754470, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        pdVar.U = of6.M0(2131742386, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        pdVar.U = of6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            pdVar.U = of6.M0(2131749136, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131752229, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            pdVar.U = of6.M0(2131749134, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131752227, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        pdVar.S = of6.M0(2131752240, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            pdVar.U = of6.M0(2131752241, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131752242, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        pdVar.S = of6.M0(2131752240, null);
                                        pdVar.U = of6.M0(2131743398, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            pdVar.U = of6.M0(2131749132, null);
                                            break;
                                        } else {
                                            pdVar.U = of6.M0(2131752225, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        pdVar.U = of6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                pdVar.U = of6.M0(2131748855, null);
                                                break;
                                            } else {
                                                pdVar.U = of6.M0(2131748858, null);
                                                break;
                                            }
                                        } else {
                                            pdVar.U = of6.M0(2131748857, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        pdVar.S = of6.M0(2131742944, null);
                                        pdVar.U = of6.M0(2131743014, null);
                                        break;
                                    default:
                                        pdVar.U = of6.M0(2131751062, null) + "\n" + tL_error.text;
                                        break;
                                }
                                z00.u(null, 2131747545, alertDialog$Builder, null);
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
                                        user = yg7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                                ol.e3(new nb7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static pd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, pic picVar, rtb rtbVar, boolean z) {
                                if (activity == null) {
                                    picVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
                                byte b2 = 1;
                                ii2[] ii2VarArr = new ii2[1];
                                boolean[] zArr = {false};
                                xb xbVar = new xb(activity, (byte) 10);
                                ds7.i(xbVar);
                                uub.X(xbVar, wtb.j5, rtbVar);
                                xbVar.setTextSize(1, 16.0f);
                                xbVar.setGravity((of6.a0 ? 5 : 3) | 48);
                                xbVar.setText(charSequence);
                                zh zhVar = new zh(activity, ii2VarArr, b2);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.H = (byte) 6;
                                alertDialog$Builder.n(zhVar);
                                TextView textView = new TextView(activity);
                                ig4.w(textView, wtb.E8, rtbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((of6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                zhVar.addView(textView, sye.d(-1, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                zhVar.addView(xbVar, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    ii2 ii2Var = new ii2(1, rtbVar, activity);
                                    ii2VarArr[0] = ii2Var;
                                    int i = wtb.i6;
                                    eg0 f0 = wtb.f0(wtb.v0(i, rtbVar), 7, ol.M(12.0f));
                                    qub M = uub.M(i);
                                    ii2Var.setBackground(f0);
                                    uub.j(ii2Var, f0, null, M, rtbVar);
                                    ii2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (of6.a0 ? 5 : 3) | 16;
                                    ii2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    ii2VarArr[0].e(charSequence2, "", false, false, false);
                                    ii2VarArr[0].setPadding(of6.a0 ? ol.M(4.0f) : 0, ol.M(12.0f), of6.a0 ? 0 : ol.M(4.0f), ol.M(12.0f));
                                    zhVar.addView(ii2VarArr[0], sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    ii2VarArr[0].setOnClickListener(new ke(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new le(b, picVar, zArr));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                if (z) {
                                    pdVar.Y0 = true;
                                }
                                pdVar.show();
                                return pdVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = ev7Var.getValue();
                                int value2 = ev7Var2.getValue();
                                int value3 = ev7Var3.getValue();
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
                                ev7Var.setMinValue(0);
                                if (j6 > 0) {
                                    ev7Var.setMaxValue(i3);
                                }
                                int value4 = ev7Var.getValue();
                                ev7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    ev7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = ev7Var2.getValue();
                                ev7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    ev7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = ev7Var3.getValue();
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
                                    textView.setText(of6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = of6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? of6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? of6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : of6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(of6.a0("VoipChannelScheduleInfo", null, 2131743101, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(of6.a0("VoipGroupScheduleInfo", null, 2131742980, objArr2));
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
                            /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, md, rtb] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [ii2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [ii2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [ii2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final hj7 hj7Var, rtb rtbVar) {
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
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = yg7.s1(eVar.getCurrentAccount()).X3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!my6.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        pd pdVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            pdVar.S = of6.a0("BlockUserTitle", null, 2131753670, lhc.k(user, true));
                                            pdVar.U = ol.T2(of6.a0("BlockUserAlert", null, 2131753676, lhc.k(user, true)));
                                            String M02 = of6.M0(2131753678, null);
                                            int i2 = 2;
                                            r9 = new ii2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    ii2 ii2Var = new ii2(i, rtbVar, eVar.getParentActivity());
                                                    r9[i4] = ii2Var;
                                                    ii2Var.setBackgroundDrawable(wtb.L0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(of6.M0(2131751459, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(of6.a0("DeleteThisChat", null, 2131751439, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], sye.o(-1, -2));
                                                    r9[i4].setOnClickListener(new qe(r9, b));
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
                                                pdVar.S = of6.M0(2131745914, null);
                                                if (!ne2.T(chat) || chat.megagroup) {
                                                    pdVar.U = of6.M0(2131745918, null);
                                                } else {
                                                    pdVar.U = of6.M0(2131745919, null);
                                                }
                                            } else {
                                                pdVar.S = of6.M0(2131745903, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        pdVar.U = ol.T2(of6.a0("ReportUnrelatedGroupText", null, 2131745902, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                pdVar.U = of6.M0(2131745901, null);
                                            }
                                            M0 = of6.M0(2131745944, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final ii2[] ii2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new md() { // from class: re
                                            @Override // md
                                            public final void n(pd pdVar2, int i5) {
                                                ii2 ii2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    yg7.s1(k5Var.a).u(user2.id);
                                                }
                                                ii2[] ii2VarArr2 = ii2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (ii2VarArr2 == null || ((ii2Var2 = ii2VarArr2[0]) != null && ii2Var2.b())) {
                                                    yg7.s1(k5Var.a).y4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                hj7 hj7Var2 = hj7Var;
                                                if (ii2VarArr2 != null && !ii2VarArr2[1].b()) {
                                                    hj7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    yg7.s1(k5Var.a).V(0, j4, false);
                                                } else if (ne2.r0(chat2)) {
                                                    yg7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    yg7.s1(i6).d0(-j4, yg7.s1(i6).X1(Long.valueOf(xgc.h(i6).e())));
                                                }
                                                hj7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(of6.M0(2131752562, r14), r14);
                                        eVar.showDialog(pdVar);
                                        textView = (TextView) pdVar.c(-1);
                                        if (textView == null) {
                                            uub.X(textView, wtb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                pd pdVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final ii2[] ii2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new md() { // from class: re
                                    @Override // md
                                    public final void n(pd pdVar22, int i5) {
                                        ii2 ii2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            yg7.s1(k5Var.a).u(user2.id);
                                        }
                                        ii2[] ii2VarArr22 = ii2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (ii2VarArr22 == null || ((ii2Var2 = ii2VarArr22[0]) != null && ii2Var2.b())) {
                                            yg7.s1(k5Var.a).y4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        hj7 hj7Var2 = hj7Var;
                                        if (ii2VarArr22 != null && !ii2VarArr22[1].b()) {
                                            hj7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            yg7.s1(k5Var.a).V(0, j4, false);
                                        } else if (ne2.r0(chat2)) {
                                            yg7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            yg7.s1(i6).d0(-j4, yg7.s1(i6).X1(Long.valueOf(xgc.h(i6).e())));
                                        }
                                        hj7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(of6.M0(2131752562, r14), r14);
                                eVar.showDialog(pdVar2);
                                textView = (TextView) pdVar2.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!uh3.y(j) || (M0 = yg7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || ne2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = yg7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = oj7.a0(i).F0(M0.id, ne2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, of6.M0(2131745017, null)).o();
                                return true;
                            }

                            public static void h0(bw1 bw1Var, s87 s87Var, long j, rtb rtbVar, in1 in1Var) {
                                if (bw1Var.getParentActivity() == null || s87Var == null) {
                                    return;
                                }
                                k5 accountInstance = bw1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? yg7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? yg7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, bw1Var.getParentActivity());
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.Q0 = false;
                                pdVar.O = new o1(in1Var, (byte) 3);
                                pdVar.S = of6.M0(2131753677, null);
                                byte b = 1;
                                if (X1 != null) {
                                    pdVar.U = ol.T2(of6.a0("BlockUserReplyAlert", null, 2131753671, lhc.k(X1, true)));
                                } else {
                                    pdVar.U = ol.T2(of6.a0("BlockUserReplyAlert", null, 2131753671, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(bw1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                ii2[] ii2VarArr = {new ii2(1, rtbVar, bw1Var.getParentActivity())};
                                ii2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                                ii2VarArr[0].setTag(0);
                                ii2VarArr[0].e(of6.M0(2131751459, null), "", true, false, false);
                                ii2VarArr[0].setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                linearLayout.addView(ii2VarArr[0], sye.o(-1, -2));
                                ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(of6.M0(2131753680, null), new rh(X1, accountInstance, bw1Var, M0, s87Var, ii2VarArr, rtbVar));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                bw1Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                }
                            }

                            public static pd i(Activity activity, mj mjVar) {
                                if (xgc.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                pd pdVar = alertDialog$Builder.a;
                                bd bdVar = pdVar.M0;
                                pd[] pdVarArr = new pd[1];
                                LinearLayout m = wt2.m(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        pdVar.S = of6.M0(2131745386, null);
                                        alertDialog$Builder.n(m);
                                        alertDialog$Builder.j(of6.M0(2131752562, null), null);
                                        pdVarArr[0] = pdVar;
                                        return pdVar;
                                    }
                                    if (xgc.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = xgc.h(i).f();
                                        oc0 oc0Var = l5Var.e;
                                        oc0Var.q(f);
                                        l5Var.a.l(ix2.m(0, f.first_name, f.last_name), false);
                                        af0 af0Var = l5Var.c;
                                        af0Var.getImageReceiver().d = i;
                                        af0Var.g(f, oc0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(wtb.L0(false));
                                        m.addView(l5Var, sye.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(pdVarArr, bdVar, mjVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                ky0 h = cn9.h(1, null, context, false);
                                LinearLayout j2 = cn9.j(context, 1);
                                j2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                j2.addView(frameLayout, sye.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, sye.e(-1, -1, 17));
                                int M = ol.M(80.0f);
                                int i2 = wtb.Fi;
                                ShapeDrawable K = wtb.K(M, wtb.w0(null, i2, false));
                                qub M2 = uub.M(i2);
                                frameLayout2.setBackground(K);
                                uub.j(frameLayout2, K, M2, null, null);
                                frameLayout.addView(frameLayout2, sye.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i3 = wtb.G6;
                                ig4.w(textView, i3, null, 1, 20.0f);
                                textView.setText(of6.M0(2131752597, null));
                                textView.setGravity(17);
                                TextView m = np8.m(j2, textView, sye.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                uub.X(m, i3, null);
                                m.setTextSize(1, 14.0f);
                                cn9.r(null, null, 2131752598, new Object[]{uh3.k(i, j)}, m);
                                m.setGravity(17);
                                j2.addView(m, sye.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                a61 a61Var = new a61(null, context, true);
                                a61Var.i(of6.M0(2131752599, null), false, true);
                                j2.addView(a61Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                h.N = j2;
                                a61Var.setOnClickListener(new qh(i, a61Var, h, j));
                                h.F();
                                h.show();
                            }

                            public static pd j(Context context, rtb rtbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                                String M0 = of6.M0(2131754228, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = M0;
                                int i = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, wtb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(of6.M0(2131747014, null), new xg(context, (byte) 0));
                                alertDialog$Builder.g(of6.M0(2131751729, null), null);
                                return pdVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? of6.G(intValue, "Seconds", new Object[0]) : of6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = of6.M0(R.string.AppName, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.a0("FloodWaitTime", null, 2131750638, G);
                                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                eVar.showDialog(pdVar, true, null);
                            }

                            public static void k(Context context, rtb rtbVar, oj ojVar) {
                                int w0;
                                int w02;
                                int w03;
                                int w04;
                                int w05;
                                if (context == null) {
                                    return;
                                }
                                boolean z = false;
                                int i = wtb.j5;
                                if (rtbVar != null) {
                                    w0 = rtbVar.g(i);
                                    w02 = rtbVar.g(wtb.h5);
                                    rtbVar.g(wtb.Aj);
                                    rtbVar.g(wtb.Ej);
                                    rtbVar.g(wtb.E8);
                                    rtbVar.g(wtb.G8);
                                    rtbVar.g(wtb.i6);
                                    w03 = rtbVar.g(wtb.Ji);
                                    w04 = rtbVar.g(wtb.Fi);
                                    w05 = rtbVar.g(wtb.Hi);
                                } else {
                                    w0 = wtb.w0(null, i, false);
                                    w02 = wtb.w0(null, wtb.h5, false);
                                    wtb.w0(null, wtb.Aj, false);
                                    wtb.w0(null, wtb.Ej, false);
                                    wtb.w0(null, wtb.E8, false);
                                    wtb.w0(null, wtb.G8, false);
                                    wtb.w0(null, wtb.i6, false);
                                    w03 = wtb.w0(null, wtb.Ji, false);
                                    w04 = wtb.w0(null, wtb.Fi, false);
                                    w05 = wtb.w0(null, wtb.Hi, false);
                                }
                                int i2 = w04;
                                int i3 = w05;
                                int i4 = w02;
                                int i5 = w03;
                                rfd rfdVar = new rfd(context, rtbVar);
                                ((ky0) rfdVar.a).u0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                xi xiVar = new xi(context, rtbVar, iArr);
                                xiVar.setMinValue(0);
                                xiVar.setMaxValue(16);
                                xiVar.setTextColor(w0);
                                xiVar.setValue(0);
                                byte b = 0;
                                xiVar.setFormatter(new wg(iArr, b));
                                yi yiVar = new yi(context, xiVar, b);
                                boolean z2 = true;
                                yiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                yiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(of6.M0(2131753862, null));
                                textView.setTextColor(w0);
                                wt2.t(textView, 1, 20.0f);
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                yiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                zi ziVar = new zi(context, z2, z2, z, (byte) 0);
                                linearLayout.addView(xiVar, sye.l(1.0f, 0, ds7.s4));
                                ziVar.setPadding(0, 0, 0, 0);
                                ziVar.setGravity(17);
                                ziVar.setTextColor(i5);
                                ziVar.setTextSize(ol.M(14.0f));
                                ziVar.setTypeface(ol.o());
                                int M = ol.M(8.0f);
                                ziVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i2, i3, i3));
                                yiVar.addView(ziVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                ziVar.setText(of6.M0(2131751391, null));
                                xiVar.setOnValueChangedListener(new m0(ziVar, (byte) 15));
                                ziVar.setOnClickListener(new jg((Object) iArr, (Object) xiVar, (Object) ojVar, (Object) rfdVar, (byte) 1));
                                ky0 ky0Var = (ky0) rfdVar.a;
                                ky0Var.N = yiVar;
                                ky0Var.show();
                                ky0Var.o0(i4);
                                ky0Var.H(i4);
                            }

                            public static void k0(Context context, rtb rtbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = yg7.s1(i).b2(j);
                                LinearLayout j2 = cn9.j(context, 1);
                                j2.addView(new pza(context, starGift, b2), sye.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                uub.X(textView, wtb.j5, rtbVar);
                                textView.setTextSize(1, 16.0f);
                                cn9.r(null, null, 2131749357, new Object[]{uh3.G(null, null, b2)}, textView);
                                j2.addView(textView, sye.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                                alertDialog$Builder.n(j2);
                                alertDialog$Builder.j(of6.M0(2131749358, null), new ae(runnable, (byte) 1));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.o();
                            }

                            public static rfd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, pic picVar, Runnable runnable, boolean z, boolean z2, rtb rtbVar) {
                                if (context == null) {
                                    return null;
                                }
                                rfd rfdVar = new rfd(context, rtbVar);
                                byte b = 0;
                                ((ky0) rfdVar.a).u0 = false;
                                ev7 ev7Var = new ev7(context, rtbVar);
                                ev7Var.setTextOffset(ol.M(10.0f));
                                ev7Var.setItemCount(5);
                                ev7 ev7Var2 = new ev7(context, rtbVar);
                                ev7Var2.setItemCount(5);
                                ev7Var2.setTextOffset(-ol.M(10.0f));
                                ev7 ev7Var3 = new ev7(context, rtbVar);
                                ev7Var3.setItemCount(5);
                                ev7Var3.setTextOffset(-ol.M(24.0f));
                                pi piVar = new pi(context, ev7Var, ev7Var2, ev7Var3);
                                piVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                piVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                piVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                ee eeVar = new ee(ev7Var3, i5, ev7Var, ev7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                qi qiVar = new qi(context);
                                linearLayout.addView(ev7Var, sye.l(0.25f, 0, ds7.s4));
                                ev7Var.setMinValue(1);
                                ev7Var.setMaxValue(31);
                                ev7Var.setWrapSelectorWheel(false);
                                ev7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(eeVar, (byte) 9);
                                ev7Var.setOnScrollListener(m0Var);
                                ev7Var2.setMinValue(0);
                                ev7Var2.setMaxValue(11);
                                ev7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                ev7Var2.setFormatter(new e((byte) 17));
                                ev7Var2.setOnScrollListener(m0Var);
                                ev7Var3.setMinValue(i);
                                ev7Var3.setMaxValue(i5);
                                ev7Var3.setWrapSelectorWheel(false);
                                ev7Var3.setFormatter(new fe(i5, b));
                                linearLayout.addView(ev7Var3, sye.l(0.25f, 0, ds7.s4));
                                ev7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    ev7Var.setValue(tL_birthday.day);
                                    ev7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        ev7Var3.setValue(tL_birthday.year);
                                    } else {
                                        ev7Var3.setValue(i5);
                                    }
                                } else {
                                    ev7Var.setValue(calendar.get(5));
                                    ev7Var2.setValue(calendar.get(2));
                                    ev7Var3.setValue(i5);
                                }
                                eeVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    ma6 ma6Var = new ma6(context, null);
                                    ma6Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                                    ma6Var.setTextSize(1, 13.0f);
                                    uub.X(ma6Var, wtb.q5, rtbVar);
                                    uub.G(ma6Var, wtb.Xc, rtbVar);
                                    ma6Var.setGravity(17);
                                    frameLayout2.addView(ma6Var, sye.e(-2, -2, 17));
                                    piVar.addView(frameLayout2, sye.o(-1, -2));
                                    int i6 = xgc.t0;
                                    ge geVar = new ge(i6, ma6Var, b);
                                    geVar.run();
                                    ds7.f(i6).h(frameLayout2, ds7.k0, new jg2(geVar, (byte) 3));
                                    ix2.r(i6).D(false);
                                }
                                if (z) {
                                    a61 a61Var = new a61(rtbVar, context, false);
                                    a61Var.i(of6.M0(2131751627, null), false, true);
                                    a61Var.setOnClickListener(new he(ev7Var3, i5, eeVar, b));
                                    piVar.addView(a61Var, sye.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                qiVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                qiVar.setGravity(17);
                                uub.X(qiVar, wtb.Ji, rtbVar);
                                qiVar.setTextSize(1, 14.0f);
                                qiVar.setTypeface(ol.o());
                                qiVar.setText(str2);
                                int M = ol.M(24.0f);
                                int i7 = wtb.Fi;
                                int v0 = wtb.v0(i7, rtbVar);
                                int i8 = wtb.Hi;
                                int v02 = wtb.v0(i8, rtbVar);
                                eg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
                                qub M2 = uub.M(i7);
                                qub M3 = uub.M(i8);
                                qiVar.setBackground(i0);
                                uub.j(qiVar, i0, M2, M3, rtbVar);
                                d5f.b(qiVar, 0.02f, 1.2f);
                                piVar.addView(qiVar, sye.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                qiVar.setOnClickListener(new ie(ev7Var, ev7Var2, ev7Var3, i5, rfdVar, picVar));
                                if (z2) {
                                    a61 a61Var2 = new a61(rtbVar, context, false);
                                    a61Var2.i(of6.M0(2131753700, null), false, true);
                                    a61Var2.f();
                                    a61Var2.setOnClickListener(new t(rfdVar, picVar, (byte) 12));
                                    piVar.addView(a61Var2, sye.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((ky0) rfdVar.a).N = piVar;
                                return rfdVar;
                            }

                            public static void l0(Context context, rtb rtbVar, String str, boolean z, final iic iicVar) {
                                if (ol.D1(context)) {
                                    final byte b = 1;
                                    final pd[] pdVarArr = new pd[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                                    String M0 = of6.M0(2131747493, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = wtb.j5;
                                    uub.X(textView, i, rtbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(ol.M(14.0f), ol.M(12.0f), ol.M(14.0f), ol.M(12.0f));
                                    ShapeDrawable b0 = wtb.b0(ol.M(22.0f), wtb.p1(0.06f, wtb.v0(i, rtbVar)));
                                    qub K = uub.K(0.06f, i);
                                    textView.setBackground(b0);
                                    uub.j(textView, b0, K, null, rtbVar);
                                    final ii2 ii2Var = new ii2(1, rtbVar, context);
                                    ii2Var.setMultiline(true);
                                    ii2Var.getTextView().getLayoutParams().width = -1;
                                    ii2Var.getTextView().setSingleLine(false);
                                    ii2Var.getTextView().setMaxLines(3);
                                    ii2Var.getTextView().setTextSize(1, 16.0f);
                                    ii2Var.e(of6.M0(z ? 2131752850 : 2131752849, null), "", false, false, false);
                                    ii2Var.setOnClickListener(new xd(ii2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, sye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(ii2Var, sye.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
                                    alertDialog$Builder.j(of6.M0(2131747531, null), new md() { // from class: yd
                                        @Override // md
                                        public final void n(pd pdVar2, int i2) {
                                            byte b3 = b2;
                                            pd[] pdVarArr2 = pdVarArr;
                                            ii2 ii2Var2 = ii2Var;
                                            iic iicVar2 = iicVar;
                                            switch (b3) {
                                                case 0:
                                                    iicVar2.a(Boolean.TRUE, Boolean.valueOf(ii2Var2.b()));
                                                    pd pdVar3 = pdVarArr2[0];
                                                    if (pdVar3 != null) {
                                                        pdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    iicVar2.a(Boolean.FALSE, Boolean.valueOf(ii2Var2.b()));
                                                    pd pdVar4 = pdVarArr2[0];
                                                    if (pdVar4 != null) {
                                                        pdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(of6.M0(2131752562, null), new md() { // from class: yd
                                        @Override // md
                                        public final void n(pd pdVar2, int i2) {
                                            byte b3 = b;
                                            pd[] pdVarArr2 = pdVarArr;
                                            ii2 ii2Var2 = ii2Var;
                                            iic iicVar2 = iicVar;
                                            switch (b3) {
                                                case 0:
                                                    iicVar2.a(Boolean.TRUE, Boolean.valueOf(ii2Var2.b()));
                                                    pd pdVar3 = pdVarArr2[0];
                                                    if (pdVar3 != null) {
                                                        pdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    iicVar2.a(Boolean.FALSE, Boolean.valueOf(ii2Var2.b()));
                                                    pd pdVar4 = pdVarArr2[0];
                                                    if (pdVar4 != null) {
                                                        pdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    pdVarArr[0] = alertDialog$Builder.o();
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
                            /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, md, rtb] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                ii2[] ii2VarArr;
                                ii2 ii2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                ii2[] ii2VarArr2 = new ii2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                kj kjVar = new kj(context, null);
                                ds7.i(kjVar);
                                uub.X(kjVar, wtb.j5, null);
                                uub.G(kjVar, wtb.Xc, null);
                                kjVar.setTextSize(1, 16.0f);
                                kjVar.setGravity((of6.a0 ? 5 : 3) | 48);
                                lj ljVar = new lj(context, ii2VarArr2);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.H = (byte) 6;
                                alertDialog$Builder.n(ljVar);
                                oc0 oc0Var = new oc0((rtb) null);
                                oc0Var.s(ol.M(18.0f));
                                af0 af0Var = new af0(context);
                                af0Var.setRoundRadius(ol.M(20.0f));
                                ljVar.addView(af0Var, sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                tra traVar = new tra(context);
                                uub.W(traVar, wtb.E8, null);
                                traVar.setTextSize(20);
                                traVar.setTypeface(ol.o());
                                traVar.setGravity((of6.a0 ? 5 : 3) | 16);
                                traVar.setEllipsizeByGradient(true);
                                traVar.l(user.first_name, false);
                                if (user.scam) {
                                    traVar.i(wtb.f1);
                                } else if (user.fake) {
                                    traVar.i(wtb.g1);
                                } else if (user.verified) {
                                    Drawable e = z00.e(context, R.drawable.verified_area);
                                    int i = wtb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    uub.x(traVar, e, i, null, mode);
                                    Drawable e2 = z00.e(context, R.drawable.verified_check);
                                    ii2VarArr = ii2VarArr2;
                                    uub.x(traVar, e2, wtb.A9, null, mode);
                                    traVar.i(new po2(e, e2));
                                    TextView textView = new TextView(context);
                                    uub.X(textView, wtb.m5, null);
                                    byte b = 1;
                                    np8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!of6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new zd(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(of6.M0(2131748078, null).concat("  "));
                                    mo2 mo2Var = new mo2(R.drawable.attach_arrow_right, 0);
                                    mo2Var.n = 1;
                                    mo2Var.c(ol.M(10.0f));
                                    valueOf.setSpan(mo2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = of6.a0;
                                    ljVar.addView(traVar, sye.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = of6.a0;
                                    ljVar.addView(textView, sye.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    ljVar.addView(kjVar, sye.d(-2, -2.0f, (!of6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    ii2Var = new ii2(1, eVar.getResourceProvider(), context);
                                    ii2VarArr[0] = ii2Var;
                                    if (!ii2Var.I) {
                                        uf1 uf1Var = ii2Var.c;
                                        uf1Var.setLines(3);
                                        uf1Var.setMaxLines(3);
                                        uf1Var.setSingleLine(false);
                                    }
                                    ii2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                                    ii2VarArr[0].e(ol.T2(of6.a0(null, null, 2131747494, lhc.r(user))), "", true, false, false);
                                    ii2VarArr[0].setPadding(!of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, !of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                    ii2VarArr[0].c(true, false);
                                    ljVar.addView(ii2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    ii2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                    if (lhc.B(user)) {
                                        r8 = 0;
                                        oc0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        oc0Var.q(user);
                                        af0Var.g(user, oc0Var);
                                    } else {
                                        oc0Var.p = 0.8f;
                                        oc0Var.f(12);
                                        r8 = 0;
                                        af0Var.n(null, null, oc0Var, user);
                                    }
                                    alertDialog$Builder.j(of6.M0(2131744558, r8), new ae(runnable, (byte) 2));
                                    alertDialog$Builder.g(of6.M0(2131752562, r8), r8);
                                    eVar.showDialog(pdVar);
                                    kjVar.setText(ol.O2(of6.M0(2131752869, r8), -1, 0, new ce(pdVar, context, (byte) 1), r8));
                                }
                                ii2VarArr = ii2VarArr2;
                                TextView textView2 = new TextView(context);
                                uub.X(textView2, wtb.m5, null);
                                byte b2 = 1;
                                np8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!of6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new zd(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(of6.M0(2131748078, null).concat("  "));
                                mo2 mo2Var2 = new mo2(R.drawable.attach_arrow_right, 0);
                                mo2Var2.n = 1;
                                mo2Var2.c(ol.M(10.0f));
                                valueOf2.setSpan(mo2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = of6.a0;
                                ljVar.addView(traVar, sye.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = of6.a0;
                                ljVar.addView(textView2, sye.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                ljVar.addView(kjVar, sye.d(-2, -2.0f, (!of6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                ii2Var = new ii2(1, eVar.getResourceProvider(), context);
                                ii2VarArr[0] = ii2Var;
                                if (!ii2Var.I) {
                                }
                                ii2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                                ii2VarArr[0].e(ol.T2(of6.a0(null, null, 2131747494, lhc.r(user))), "", true, false, false);
                                ii2VarArr[0].setPadding(!of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, !of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                ii2VarArr[0].c(true, false);
                                ljVar.addView(ii2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                ii2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                if (lhc.B(user)) {
                                }
                                alertDialog$Builder.j(of6.M0(2131744558, r8), new ae(runnable, (byte) 2));
                                alertDialog$Builder.g(of6.M0(2131752562, r8), r8);
                                eVar.showDialog(pdVar);
                                kjVar.setText(ol.O2(of6.M0(2131752869, r8), -1, 0, new ce(pdVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, j11 j11Var, TLRPC.WebPage webPage, rtb rtbVar) {
                                if (ol.D1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (k11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        k11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), j11Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = k11.d(str, z);
                                    hg2 hg2Var = new hg2(context, str, j, z2, j11Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                                    String M0 = of6.M0(2131747493, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = wtb.j5;
                                    uub.X(textView, i, rtbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(ol.M(14.0f), ol.M(12.0f), ol.M(14.0f), ol.M(12.0f));
                                    ShapeDrawable b0 = wtb.b0(ol.M(22.0f), wtb.p1(0.06f, wtb.v0(i, rtbVar)));
                                    qub K = uub.K(0.06f, i);
                                    textView.setBackground(b0);
                                    uub.j(textView, b0, K, null, rtbVar);
                                    LinearLayout j2 = cn9.j(context, 1);
                                    j2.addView(textView, sye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i2 = p4d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        p4d p4dVar = new p4d(context, rtbVar);
                                        p4dVar.setWebPage(webPage);
                                        j2.addView(p4dVar, sye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(j2);
                                    pdVar.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
                                    alertDialog$Builder.j(of6.M0(2131747531, null), new m0(hg2Var, (byte) 16));
                                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, md, rtb] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                gj gjVar = new gj(context, null);
                                ds7.i(gjVar);
                                uub.X(gjVar, wtb.j5, null);
                                uub.G(gjVar, wtb.Xc, null);
                                gjVar.setTextSize(1, 16.0f);
                                gjVar.setGravity((of6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                oc0 oc0Var = new oc0((rtb) null);
                                oc0Var.s(ol.M(18.0f));
                                af0 af0Var = new af0(context);
                                af0Var.setRoundRadius(ol.M(20.0f));
                                frameLayout.addView(af0Var, sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                tra traVar = new tra(context);
                                uub.W(traVar, wtb.E8, null);
                                traVar.setTextSize(20);
                                traVar.setTypeface(ol.o());
                                traVar.setGravity((of6.a0 ? 5 : 3) | 16);
                                traVar.setEllipsizeByGradient(true);
                                traVar.l(user.first_name, false);
                                if (user.scam) {
                                    traVar.i(wtb.f1);
                                } else if (user.fake) {
                                    traVar.i(wtb.g1);
                                } else if (user.verified) {
                                    Drawable e = z00.e(context, R.drawable.verified_area);
                                    int i = wtb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    uub.x(traVar, e, i, null, mode);
                                    Drawable e2 = z00.e(context, R.drawable.verified_check);
                                    uub.x(traVar, e2, wtb.A9, null, mode);
                                    traVar.i(new po2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                uub.X(textView, wtb.m5, null);
                                np8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((of6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new zd(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(of6.M0(2131748078, null).concat("  "));
                                mo2 mo2Var = new mo2(R.drawable.attach_arrow_right, 0);
                                mo2Var.n = 1;
                                mo2Var.c(ol.M(10.0f));
                                valueOf.setSpan(mo2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = of6.a0;
                                frameLayout.addView(traVar, sye.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = of6.a0;
                                frameLayout.addView(textView, sye.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(gjVar, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (lhc.B(user)) {
                                    oc0Var.p = 0.8f;
                                    oc0Var.f(12);
                                    r5 = 0;
                                    af0Var.n(null, null, oc0Var, user);
                                } else {
                                    r5 = 0;
                                    oc0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    oc0Var.q(user);
                                    af0Var.g(user, oc0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(of6.M0(2131744558, r5), new ae(runnable, b));
                                alertDialog$Builder.g(of6.M0(2131752562, r5), r5);
                                eVar.showDialog(pdVar, false, new be(runnable2, b));
                                gjVar.setText(ol.O2(of6.M0(2131752869, r5), -1, 0, new ce(pdVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static rfd o(Activity activity, hj7 hj7Var, rtb rtbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                rfd rfdVar = new rfd(activity, rtbVar);
                                ((ky0) rfdVar.a).u0 = false;
                                ev7 ev7Var = new ev7(activity, rtbVar);
                                ev7Var.setTextOffset(ol.M(10.0f));
                                ev7Var.setItemCount(5);
                                ev7 ev7Var2 = new ev7(activity, rtbVar);
                                ev7Var2.setItemCount(5);
                                ev7Var2.setTextOffset(-ol.M(10.0f));
                                ev7 ev7Var3 = new ev7(activity, rtbVar);
                                ev7Var3.setItemCount(5);
                                ev7Var3.setTextOffset(-ol.M(24.0f));
                                hi hiVar = new hi(activity, ev7Var, ev7Var2, ev7Var3, (byte) 6);
                                hiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                hiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(of6.M0(2131752089, null));
                                ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                hiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                xb xbVar = new xb(activity, (byte) 7);
                                linearLayout.addView(ev7Var, sye.l(0.25f, 0, ds7.s4));
                                ev7Var.setMinValue(1);
                                ev7Var.setMaxValue(31);
                                ev7Var.setWrapSelectorWheel(false);
                                ev7Var.setFormatter(new ig((byte) 11));
                                yf yfVar = new yf(ev7Var, ev7Var2, ev7Var3, (byte) 2);
                                ev7Var.setOnValueChangedListener(yfVar);
                                ev7Var2.setMinValue(0);
                                ev7Var2.setMaxValue(11);
                                ev7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                ev7Var2.setFormatter(new ig((byte) 12));
                                ev7Var2.setOnValueChangedListener(yfVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                ev7Var3.setMinValue(i);
                                ev7Var3.setMaxValue(i2);
                                ev7Var3.setWrapSelectorWheel(false);
                                ev7Var3.setFormatter(new ig((byte) 13));
                                linearLayout.addView(ev7Var3, sye.l(0.25f, 0, ds7.s4));
                                ev7Var3.setOnValueChangedListener(yfVar);
                                ev7Var.setValue(31);
                                ev7Var2.setValue(12);
                                ev7Var3.setValue(i2);
                                b(ev7Var, ev7Var2, ev7Var3);
                                xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                xbVar.setGravity(17);
                                uub.X(xbVar, wtb.Ji, rtbVar);
                                xbVar.setTextSize(1, 14.0f);
                                xbVar.setTypeface(ol.o());
                                xbVar.setText(of6.M0(2131748811, null));
                                int M = ol.M(8.0f);
                                int i3 = wtb.Fi;
                                int v0 = wtb.v0(i3, rtbVar);
                                int i4 = wtb.Hi;
                                int v02 = wtb.v0(i4, rtbVar);
                                eg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
                                qub M2 = uub.M(i3);
                                qub M3 = uub.M(i4);
                                xbVar.setBackground(i0);
                                uub.j(xbVar, i0, M2, M3, rtbVar);
                                hiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                xbVar.setOnClickListener(new eg(ev7Var, ev7Var2, ev7Var3, calendar, hj7Var, rfdVar, (byte) 2));
                                ((ky0) rfdVar.a).N = hiVar;
                                return rfdVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, j11 j11Var, TLRPC.WebPage webPage, rtb rtbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof bw1 ? ((bw1) eVar).y8 : 0L, j11Var, webPage, rtbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || lhc.z(user) || xgc.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = of6.M0(2131743250, null);
                                    a0 = of6.a0("VideoCallAlert", null, 2131743251, lhc.r(user));
                                } else {
                                    M0 = of6.M0(2131752604, null);
                                    a0 = of6.a0("CallAlert", null, 2131752605, lhc.r(user));
                                }
                                ci ciVar = new ci(parentActivity);
                                ds7.i(ciVar);
                                uub.X(ciVar, wtb.j5, null);
                                ciVar.setTextSize(1, 16.0f);
                                ciVar.setGravity((of6.a0 ? 5 : 3) | 48);
                                ciVar.setText(ol.T2(a0));
                                oc0 oc0Var = new oc0((rtb) null);
                                oc0Var.s(ol.M(12.0f));
                                oc0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                oc0Var.q(user);
                                af0 af0Var = new af0(parentActivity);
                                af0Var.setRoundRadius(ol.M(20.0f));
                                af0Var.g(user, oc0Var);
                                frameLayout.addView(af0Var, sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                ig4.w(textView, wtb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((of6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = of6.a0;
                                frameLayout.addView(textView, sye.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(ciVar, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(of6.M0(2131752607, null), new ih(eVar, user, z, b));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, rtb rtbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = yg7.s1(i).g3;
                                if ((i2 & 1) != 0) {
                                    z00.s(null, 2131748429, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    z00.s(null, 2131748431, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    z00.s(null, 2131748427, arrayList, 3, arrayList2);
                                }
                                arrayList.add(of6.M0(2131748430, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
                                alertDialog$Builder.a.S = of6.M0(2131748428, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    s79 s79Var = new s79(activity, rtbVar);
                                    s79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                                    s79Var.setTag(Integer.valueOf(i3));
                                    a(s79Var, wtb.g7, wtb.E5, null);
                                    s79Var.b((CharSequence) arrayList.get(i3), lka.k0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = wtb.i6;
                                    eg0 f0 = wtb.f0(wtb.w0(null, i4, false), 2, -1);
                                    qub M = uub.M(i4);
                                    s79Var.setBackground(f0);
                                    uub.j(s79Var, f0, null, M, null);
                                    linearLayout.addView(s79Var);
                                    s79Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                }
                                pd o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (ne2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new ii2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(wtb.L0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(of6.M0(2131751481, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (of6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = ol.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (of6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = ol.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new ke(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = ol.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = ol.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(of6.a0("DeleteMessagesOptionAlso", null, 2131751482, lhc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (ne2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, fj7 fj7Var, rtb rtbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, parentActivity);
                                long e = xgc.h(currentAccount).e();
                                ii2[] ii2VarArr = new ii2[1];
                                ai aiVar = new ai(parentActivity);
                                ds7.i(aiVar);
                                uub.X(aiVar, wtb.j5, null);
                                aiVar.setTextSize(1, 16.0f);
                                aiVar.setGravity((of6.a0 ? 5 : 3) | 48);
                                bi biVar = new bi(parentActivity, ii2VarArr);
                                alertDialog$Builder.n(biVar);
                                TextView textView = new TextView(parentActivity);
                                ig4.w(textView, wtb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((of6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                biVar.addView(textView, sye.d(-1, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                biVar.addView(aiVar, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(of6.a0("ClearHistory", null, 2131752046, new Object[0]));
                                    if (user != null) {
                                        aiVar.setText(ol.T2(of6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, lhc.r(user))));
                                    } else if (z) {
                                        if (ne2.V(chat)) {
                                            aiVar.setText(ol.T2(of6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            aiVar.setText(ol.T2(of6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        aiVar.setText(of6.M0(2131754097, null));
                                    } else {
                                        aiVar.setText(of6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(of6.G(i, "DeleteDays", new Object[0]));
                                    aiVar.setText(of6.M0(2131751492, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && ne2.t0(chat)) {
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
                                        if (!ne2.t0(chat)) {
                                            if (!ne2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = of6.M0(2131751555, null);
                                if (chat != null && z && ne2.t0(chat) && !ne2.V(chat)) {
                                    M0 = of6.M0(2131752048, null);
                                }
                                alertDialog$Builder.j(M0, new o(fj7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                pd pdVar = alertDialog$Builder.a;
                                eVar.showDialog(pdVar);
                                TextView textView2 = (TextView) pdVar.c(-1);
                                if (textView2 != null) {
                                    uub.X(textView2, wtb.q7, null);
                                }
                            }

                            public static void q0(int i, rtb rtbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, eVar.getParentActivity());
                                String M0 = of6.M0(2131743557, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                if (i == 1) {
                                    pdVar.U = of6.M0(2131751044, null);
                                } else if (i == 2) {
                                    pdVar.U = of6.M0(2131751056, null);
                                } else if (i == 3) {
                                    pdVar.U = of6.M0(2131751050, null);
                                } else if (i == 4) {
                                    pdVar.U = of6.M0(2131751043, null);
                                } else if (i == 5) {
                                    pdVar.U = of6.M0(2131751055, null);
                                } else if (i == 6) {
                                    pdVar.U = of6.M0(2131751049, null);
                                } else if (i == 7) {
                                    pdVar.U = of6.M0(2131751047, null);
                                } else if (i == 8) {
                                    pdVar.U = of6.M0(2131751048, null);
                                } else if (i == 9) {
                                    pdVar.U = of6.M0(2131751039, null);
                                } else if (i == 10) {
                                    pdVar.U = of6.M0(2131751051, null);
                                } else if (i == 11) {
                                    pdVar.U = of6.M0(2131751040, null);
                                } else if (i == 12) {
                                    pdVar.U = of6.M0(2131751052, null);
                                } else if (i == 13) {
                                    pdVar.U = of6.M0(2131751037, null);
                                } else if (i == 14) {
                                    pdVar.U = of6.M0(2131751038, null);
                                } else if (i == 15) {
                                    pdVar.U = of6.M0(2131751045, null);
                                } else if (i == 16) {
                                    pdVar.U = of6.M0(2131751046, null);
                                } else if (i == 17) {
                                    pdVar.U = of6.M0(2131751057, null);
                                } else if (i == 18) {
                                    pdVar.U = of6.M0(2131751058, null);
                                } else if (i == 19) {
                                    pdVar.U = of6.M0(2131751053, null);
                                } else if (i == 20) {
                                    pdVar.U = of6.M0(2131751054, null);
                                } else if (i == 21) {
                                    pdVar.U = of6.M0(2131751041, null);
                                } else if (i == 22) {
                                    pdVar.U = of6.M0(2131751042, null);
                                }
                                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                eVar.showDialog(pdVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, fj7 fj7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, fj7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static pd r0(e eVar, String str, String str2, rtb rtbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                pd pdVar = L(eVar.getParentActivity(), str, str2, null, null, rtbVar).a;
                                eVar.showDialog(pdVar);
                                return pdVar;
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
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final fj7 fj7Var, final rtb rtbVar) {
                                long j;
                                boolean z7;
                                oc0 oc0Var;
                                TLRPC.Chat chat2;
                                ii2[] ii2VarArr;
                                wh whVar;
                                ArrayList arrayList;
                                pd pdVar;
                                oc0 oc0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                oc0 oc0Var3;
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
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, parentActivity);
                                long e = xgc.h(currentAccount).e();
                                ii2[] ii2VarArr2 = new ii2[1];
                                wh whVar2 = new wh(parentActivity);
                                ds7.i(whVar2);
                                uub.X(whVar2, wtb.j5, null);
                                whVar2.setTextSize(1, 16.0f);
                                whVar2.setGravity((of6.a0 ? 5 : 3) | 48);
                                if (!z6 && ne2.T(chat) && ne2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                xh xhVar = new xh(parentActivity, ii2VarArr2);
                                pd pdVar2 = alertDialog$Builder.a;
                                pdVar2.H = (byte) 6;
                                alertDialog$Builder.n(xhVar);
                                oc0 oc0Var4 = new oc0((rtb) null);
                                oc0Var4.s(ol.M(18.0f));
                                af0 af0Var = new af0(parentActivity);
                                af0Var.setRoundRadius(ol.M(15.0f));
                                xhVar.addView(af0Var, sye.d(30, 30.0f, (of6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                un unVar = new un(parentActivity, false, false, false);
                                uub.U(unVar, wtb.E8, null);
                                unVar.setTextSize(ol.M(20.0f));
                                unVar.setTypeface(ol.o());
                                unVar.setGravity((of6.a0 ? 5 : 3) | 16);
                                unVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        unVar.setText(of6.M0(2131752045, null));
                                    } else {
                                        unVar.setText(of6.M0(2131752046, null));
                                    }
                                } else if (chat == null) {
                                    unVar.setText(of6.M0(2131751510, null));
                                } else if (ne2.Y(chat)) {
                                    unVar.setText(of6.M0(2131751891, null));
                                } else if (!ne2.T(chat)) {
                                    unVar.setText(of6.M0(2131748734, null));
                                } else if (chat.monoforum) {
                                    unVar.setText(of6.M0(2131748738, null));
                                } else if (chat.megagroup) {
                                    unVar.setText(of6.M0(2131748734, null));
                                } else {
                                    unVar.setText(of6.M0(2131748747, null));
                                }
                                boolean z12 = of6.a0;
                                xhVar.addView(unVar, sye.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                xhVar.addView(whVar2, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (ne2.p0(chat)) {
                                    oc0Var = oc0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    oc0Var = oc0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && yg7.s1(currentAccount).V2) && (user != null ? yg7.s1(currentAccount).U2 : yg7.s1(currentAccount).T2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    ii2VarArr = ii2VarArr2;
                                    whVar = whVar2;
                                    arrayList = (ArrayList) yg7.s1(currentAccount).S.f(user.id);
                                } else {
                                    ii2VarArr = ii2VarArr2;
                                    whVar = whVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((s87) arrayList.get(0)).k == null || (!(((s87) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((s87) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        oc0Var2 = oc0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            ii2 ii2Var = new ii2(1, rtbVar, parentActivity);
                                            ii2VarArr[0] = ii2Var;
                                            ii2Var.setBackground(wtb.L0(false));
                                            ii2VarArr[0].e(of6.M0(2131753679, null), "", false, false, false);
                                            pdVar = pdVar2;
                                            ii2VarArr[0].setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), ol.M(10.0f), of6.a0 ? ol.M(8.0f) : ol.M(16.0f), ol.M(10.0f));
                                            ii2 ii2Var2 = ii2VarArr[0];
                                            zArr[0] = true;
                                            ii2Var2.c(true, false);
                                            ii2VarArr[0].setMultiline(true);
                                            xhVar.addView(ii2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ii2VarArr[0].setOnClickListener(new ke(zArr, (byte) 1));
                                            oc0Var3 = oc0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                oc0 oc0Var5 = oc0Var3;
                                                if (lhc.B(user)) {
                                                    oc0Var5.p = 0.6f;
                                                    oc0Var5.f(12);
                                                    af0Var.n(null, null, oc0Var5, user);
                                                } else if (user.id == j) {
                                                    oc0Var5.p = 0.6f;
                                                    oc0Var5.f(1);
                                                    af0Var.n(null, null, oc0Var5, user);
                                                } else {
                                                    oc0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    oc0Var5.q(user);
                                                    af0Var.g(user, oc0Var5);
                                                }
                                            } else {
                                                oc0 oc0Var6 = oc0Var3;
                                                eVar.getCurrentAccount();
                                                oc0Var6.p(chat2 != null ? chat2 : chat);
                                                af0Var.g(chat2 != null ? chat2 : chat, oc0Var6);
                                            }
                                            if (z2) {
                                                wh whVar3 = whVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            whVar3.setText(ol.T2(of6.a0(null, null, 2131754072, lhc.r(user))));
                                                        } else if (user.id == j) {
                                                            whVar3.setText(ol.T2(of6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            whVar3.setText(ol.T2(of6.a0(null, null, 2131754071, lhc.r(user))));
                                                        } else {
                                                            str = null;
                                                            whVar3.setText(ol.T2(of6.a0(null, null, 2131754073, lhc.r(user))));
                                                        }
                                                    } else if (ne2.T(chat)) {
                                                        String a0 = chat2 != null ? of6.a0(null, null, 2131748089, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            whVar3.setText(ol.T2(of6.a0(null, null, 2131748386, a0)));
                                                        } else {
                                                            whVar3.setText(ol.T2(of6.a0(null, null, 2131752353, a0)));
                                                        }
                                                    } else {
                                                        whVar3.setText(ol.T2(of6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? of6.a0(null, null, 2131748089, chat2.title) : chat.title;
                                                    if (!ne2.T(chat) || (chat.megagroup && !ne2.t0(chat))) {
                                                        str = null;
                                                        whVar3.setText(ol.T2(of6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        whVar3.setText(of6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        whVar3.setText(of6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    whVar3.setText(ol.T2(of6.a0(null, null, 2131754093, lhc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        whVar3.setText(ol.T2(of6.M0(2131754096, null)));
                                                    } else {
                                                        whVar3.setText(ol.T2(of6.a0(null, null, 2131754092, lhc.r(user))));
                                                    }
                                                }
                                            } else if (lhc.D(user)) {
                                                str = null;
                                                whVar.setText(ol.T2(of6.M0(2131751538, null)));
                                            } else {
                                                wh whVar4 = whVar;
                                                str = null;
                                                if (chat == null || !ne2.V(chat)) {
                                                    whVar4.setText(ol.T2(of6.M0(2131751542, null)));
                                                    str = null;
                                                } else {
                                                    whVar4.setText(ol.T2(of6.M0(2131751541, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = of6.M0(2131751547, str);
                                            } else if (z) {
                                                M0 = z11 ? of6.M0(2131752045, str) : of6.M0(2131752047, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = of6.M0(ne2.V(chat) ? 2131752388 : 2131751487, str);
                                            } else {
                                                M0 = ne2.T(chat) ? chat.monoforum ? of6.M0(2131748738, str) : chat.megagroup ? of6.M0(2131748733, str) : of6.M0(2131748745, str) : of6.M0(2131751510, str);
                                            }
                                            pd pdVar3 = pdVar;
                                            alertDialog$Builder.j(M0, new md() { // from class: tg
                                                @Override // md
                                                public final void n(pd pdVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final fj7 fj7Var2 = fj7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = lhc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final rtb rtbVar2 = rtbVar;
                                                        if (D) {
                                                            qj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fj7Var2, rtbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            oj7 a03 = oj7.a0(eVar2.getCurrentAccount());
                                                            a03.a.c(new pi7(a03, user2.id, new hj7() { // from class: me
                                                                @Override // hj7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    fj7 fj7Var3 = fj7Var2;
                                                                    if (i2 < 50) {
                                                                        fj7Var3.i(zArr3[0]);
                                                                    } else {
                                                                        qj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fj7Var3, rtbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (ne2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final j11 g = alertDialog$Builder.a.g(-1, true, true);
                                                            g.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = yg7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            pc pcVar = new pc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, pcVar, new iic() { // from class: ne
                                                                @Override // iic
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    j11.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    fj7 fj7Var3 = fj7Var2;
                                                                    if (user4 == null) {
                                                                        fj7Var3.i(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    af afVar = new af(activity2, chat4, user4, i2, fj7Var3, rtbVar2, (byte) 0);
                                                                    bf bfVar = new bf(fj7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = xgc.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = ne2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    af0 af0Var2 = new af0(context);
                                                                    oc0 oc0Var7 = new oc0((rtb) null);
                                                                    oc0Var7.q(f3);
                                                                    af0Var2.setRoundRadius(ol.M(30.0f));
                                                                    af0Var2.g(f3, oc0Var7);
                                                                    frameLayout.addView(af0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    yh yhVar = new yh(context);
                                                                    oc0 oc0Var8 = new oc0((rtb) null);
                                                                    oc0Var8.q(user4);
                                                                    yhVar.setRoundRadius(ol.M(30.0f));
                                                                    yhVar.g(user4, oc0Var8);
                                                                    frameLayout.addView(yhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    af0 af0Var3 = new af0(context);
                                                                    oc0 oc0Var9 = new oc0((rtb) null);
                                                                    oc0Var9.p(chat4);
                                                                    af0Var3.setRoundRadius(ol.M(12.0f));
                                                                    af0Var3.g(chat4, oc0Var9);
                                                                    frameLayout.addView(af0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    pd pdVar5 = alertDialog$Builder2.a;
                                                                    pdVar5.P0 = -1.0f;
                                                                    pdVar5.W = frameLayout;
                                                                    pdVar5.S = of6.M0(V ? 2131748743 : 2131748735, null);
                                                                    pdVar5.U = ol.T2(of6.a0(null, null, V ? 2131748744 : 2131748736, lhc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(of6.M0(2131754195, null), new m0(afVar, (byte) 11));
                                                                    alertDialog$Builder2.h(of6.M0(2131752562, null), null);
                                                                    alertDialog$Builder2.j(of6.M0(V ? 2131748747 : 2131748733, null), new m0(bfVar, (byte) 12));
                                                                    pdVar5.show();
                                                                    View c = pdVar5.c(-1);
                                                                    if (c instanceof TextView) {
                                                                        uub.X((TextView) c, wtb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        fj7Var2 = fj7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    fj7Var2.i(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                            eVar.showDialog(pdVar3);
                                            textView = (TextView) pdVar3.c(-1);
                                            if (textView == null) {
                                                uub.X(textView, wtb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        pdVar = pdVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || lhc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                oc0Var3 = oc0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                pd pdVar32 = pdVar;
                                                alertDialog$Builder.j(M0, new md() { // from class: tg
                                                    @Override // md
                                                    public final void n(pd pdVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final fj7 fj7Var2 = fj7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = lhc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final rtb rtbVar2 = rtbVar;
                                                            if (D) {
                                                                qj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fj7Var2, rtbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                oj7 a03 = oj7.a0(eVar2.getCurrentAccount());
                                                                a03.a.c(new pi7(a03, user2.id, new hj7() { // from class: me
                                                                    @Override // hj7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        fj7 fj7Var3 = fj7Var2;
                                                                        if (i2 < 50) {
                                                                            fj7Var3.i(zArr3[0]);
                                                                        } else {
                                                                            qj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fj7Var3, rtbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (ne2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final j11 g = alertDialog$Builder.a.g(-1, true, true);
                                                                g.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = yg7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                pc pcVar = new pc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, pcVar, new iic() { // from class: ne
                                                                    @Override // iic
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        j11.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        fj7 fj7Var3 = fj7Var2;
                                                                        if (user4 == null) {
                                                                            fj7Var3.i(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        af afVar = new af(activity2, chat4, user4, i2, fj7Var3, rtbVar2, (byte) 0);
                                                                        bf bfVar = new bf(fj7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = xgc.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = ne2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        af0 af0Var2 = new af0(context);
                                                                        oc0 oc0Var7 = new oc0((rtb) null);
                                                                        oc0Var7.q(f3);
                                                                        af0Var2.setRoundRadius(ol.M(30.0f));
                                                                        af0Var2.g(f3, oc0Var7);
                                                                        frameLayout.addView(af0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        yh yhVar = new yh(context);
                                                                        oc0 oc0Var8 = new oc0((rtb) null);
                                                                        oc0Var8.q(user4);
                                                                        yhVar.setRoundRadius(ol.M(30.0f));
                                                                        yhVar.g(user4, oc0Var8);
                                                                        frameLayout.addView(yhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        af0 af0Var3 = new af0(context);
                                                                        oc0 oc0Var9 = new oc0((rtb) null);
                                                                        oc0Var9.p(chat4);
                                                                        af0Var3.setRoundRadius(ol.M(12.0f));
                                                                        af0Var3.g(chat4, oc0Var9);
                                                                        frameLayout.addView(af0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        pd pdVar5 = alertDialog$Builder2.a;
                                                                        pdVar5.P0 = -1.0f;
                                                                        pdVar5.W = frameLayout;
                                                                        pdVar5.S = of6.M0(V ? 2131748743 : 2131748735, null);
                                                                        pdVar5.U = ol.T2(of6.a0(null, null, V ? 2131748744 : 2131748736, lhc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(of6.M0(2131754195, null), new m0(afVar, (byte) 11));
                                                                        alertDialog$Builder2.h(of6.M0(2131752562, null), null);
                                                                        alertDialog$Builder2.j(of6.M0(V ? 2131748747 : 2131748733, null), new m0(bfVar, (byte) 12));
                                                                        pdVar5.show();
                                                                        View c = pdVar5.c(-1);
                                                                        if (c instanceof TextView) {
                                                                            uub.X((TextView) c, wtb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            fj7Var2 = fj7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        fj7Var2.i(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                                eVar.showDialog(pdVar32);
                                                textView = (TextView) pdVar32.c(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        ii2 ii2Var3 = new ii2(1, rtbVar, parentActivity);
                                        ii2VarArr[0] = ii2Var3;
                                        ii2Var3.setBackground(wtb.L0(false));
                                        if (!z8) {
                                            if (!ne2.T(chat) || chat.megagroup) {
                                                ii2VarArr[0].e(of6.M0(2131751493, null), "", false, false, false);
                                            } else {
                                                ii2VarArr[0].e(of6.M0(2131751514, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            ii2VarArr[0].e(of6.a0(null, null, 2131752037, lhc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            ii2VarArr[0].e(of6.a0(null, null, 2131751482, lhc.k(user, true)), "", false, false, false);
                                        }
                                        ii2VarArr[0].setMultiline(z10);
                                        oc0Var3 = oc0Var2;
                                        ii2VarArr[0].setPadding(!of6.a0 ? ol.M(16.0f) : ol.M(f2), ol.M(f), !of6.a0 ? ol.M(f2) : ol.M(16.0f), ol.M(f));
                                        xhVar.addView(ii2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        sg sgVar = new sg(z8, chat, alertDialog$Builder, zArr);
                                        ii2VarArr[0].setOnClickListener(new t(zArr, sgVar, (byte) 15));
                                        if (z5) {
                                            ii2 ii2Var4 = ii2VarArr[0];
                                            zArr[0] = true;
                                            ii2Var4.c(true, false);
                                            sgVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        pd pdVar322 = pdVar;
                                        alertDialog$Builder.j(M0, new md() { // from class: tg
                                            @Override // md
                                            public final void n(pd pdVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final fj7 fj7Var2 = fj7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = lhc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final rtb rtbVar2 = rtbVar;
                                                    if (D) {
                                                        qj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fj7Var2, rtbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        oj7 a03 = oj7.a0(eVar2.getCurrentAccount());
                                                        a03.a.c(new pi7(a03, user2.id, new hj7() { // from class: me
                                                            @Override // hj7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                fj7 fj7Var3 = fj7Var2;
                                                                if (i2 < 50) {
                                                                    fj7Var3.i(zArr3[0]);
                                                                } else {
                                                                    qj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fj7Var3, rtbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (ne2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final j11 g = alertDialog$Builder.a.g(-1, true, true);
                                                        g.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = yg7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        pc pcVar = new pc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, pcVar, new iic() { // from class: ne
                                                            @Override // iic
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                j11.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                fj7 fj7Var3 = fj7Var2;
                                                                if (user4 == null) {
                                                                    fj7Var3.i(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                af afVar = new af(activity2, chat4, user4, i2, fj7Var3, rtbVar2, (byte) 0);
                                                                bf bfVar = new bf(fj7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = xgc.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = ne2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                af0 af0Var2 = new af0(context);
                                                                oc0 oc0Var7 = new oc0((rtb) null);
                                                                oc0Var7.q(f3);
                                                                af0Var2.setRoundRadius(ol.M(30.0f));
                                                                af0Var2.g(f3, oc0Var7);
                                                                frameLayout.addView(af0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                yh yhVar = new yh(context);
                                                                oc0 oc0Var8 = new oc0((rtb) null);
                                                                oc0Var8.q(user4);
                                                                yhVar.setRoundRadius(ol.M(30.0f));
                                                                yhVar.g(user4, oc0Var8);
                                                                frameLayout.addView(yhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                af0 af0Var3 = new af0(context);
                                                                oc0 oc0Var9 = new oc0((rtb) null);
                                                                oc0Var9.p(chat4);
                                                                af0Var3.setRoundRadius(ol.M(12.0f));
                                                                af0Var3.g(chat4, oc0Var9);
                                                                frameLayout.addView(af0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                pd pdVar5 = alertDialog$Builder2.a;
                                                                pdVar5.P0 = -1.0f;
                                                                pdVar5.W = frameLayout;
                                                                pdVar5.S = of6.M0(V ? 2131748743 : 2131748735, null);
                                                                pdVar5.U = ol.T2(of6.a0(null, null, V ? 2131748744 : 2131748736, lhc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(of6.M0(2131754195, null), new m0(afVar, (byte) 11));
                                                                alertDialog$Builder2.h(of6.M0(2131752562, null), null);
                                                                alertDialog$Builder2.j(of6.M0(V ? 2131748747 : 2131748733, null), new m0(bfVar, (byte) 12));
                                                                pdVar5.show();
                                                                View c = pdVar5.c(-1);
                                                                if (c instanceof TextView) {
                                                                    uub.X((TextView) c, wtb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    fj7Var2 = fj7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                fj7Var2.i(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                        eVar.showDialog(pdVar322);
                                        textView = (TextView) pdVar322.c(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        pdVar = pdVar2;
                                        oc0Var2 = oc0Var;
                                    }
                                } else {
                                    pdVar = pdVar2;
                                    oc0Var2 = oc0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                ii2 ii2Var32 = new ii2(1, rtbVar, parentActivity);
                                ii2VarArr[0] = ii2Var32;
                                ii2Var32.setBackground(wtb.L0(false));
                                if (!z8) {
                                }
                                ii2VarArr[0].setMultiline(z10);
                                oc0Var3 = oc0Var2;
                                ii2VarArr[0].setPadding(!of6.a0 ? ol.M(16.0f) : ol.M(f2), ol.M(f), !of6.a0 ? ol.M(f2) : ol.M(16.0f), ol.M(f));
                                xhVar.addView(ii2VarArr[0], sye.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                sg sgVar2 = new sg(z8, chat, alertDialog$Builder, zArr);
                                ii2VarArr[0].setOnClickListener(new t(zArr, sgVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                pd pdVar3222 = pdVar;
                                alertDialog$Builder.j(M0, new md() { // from class: tg
                                    @Override // md
                                    public final void n(pd pdVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final fj7 fj7Var2 = fj7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = lhc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final rtb rtbVar2 = rtbVar;
                                            if (D) {
                                                qj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fj7Var2, rtbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                oj7 a03 = oj7.a0(eVar2.getCurrentAccount());
                                                a03.a.c(new pi7(a03, user2.id, new hj7() { // from class: me
                                                    @Override // hj7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        fj7 fj7Var3 = fj7Var2;
                                                        if (i2 < 50) {
                                                            fj7Var3.i(zArr3[0]);
                                                        } else {
                                                            qj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fj7Var3, rtbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (ne2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final j11 g = alertDialog$Builder.a.g(-1, true, true);
                                                g.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = yg7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                pc pcVar = new pc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, pcVar, new iic() { // from class: ne
                                                    @Override // iic
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        j11.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        fj7 fj7Var3 = fj7Var2;
                                                        if (user4 == null) {
                                                            fj7Var3.i(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        af afVar = new af(activity2, chat4, user4, i2, fj7Var3, rtbVar2, (byte) 0);
                                                        bf bfVar = new bf(fj7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = xgc.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = ne2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        af0 af0Var2 = new af0(context);
                                                        oc0 oc0Var7 = new oc0((rtb) null);
                                                        oc0Var7.q(f3);
                                                        af0Var2.setRoundRadius(ol.M(30.0f));
                                                        af0Var2.g(f3, oc0Var7);
                                                        frameLayout.addView(af0Var2, sye.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        uub.s(imageView, wtb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, sye.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        yh yhVar = new yh(context);
                                                        oc0 oc0Var8 = new oc0((rtb) null);
                                                        oc0Var8.q(user4);
                                                        yhVar.setRoundRadius(ol.M(30.0f));
                                                        yhVar.g(user4, oc0Var8);
                                                        frameLayout.addView(yhVar, sye.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        af0 af0Var3 = new af0(context);
                                                        oc0 oc0Var9 = new oc0((rtb) null);
                                                        oc0Var9.p(chat4);
                                                        af0Var3.setRoundRadius(ol.M(12.0f));
                                                        af0Var3.g(chat4, oc0Var9);
                                                        frameLayout.addView(af0Var3, sye.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        pd pdVar5 = alertDialog$Builder2.a;
                                                        pdVar5.P0 = -1.0f;
                                                        pdVar5.W = frameLayout;
                                                        pdVar5.S = of6.M0(V ? 2131748743 : 2131748735, null);
                                                        pdVar5.U = ol.T2(of6.a0(null, null, V ? 2131748744 : 2131748736, lhc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(of6.M0(2131754195, null), new m0(afVar, (byte) 11));
                                                        alertDialog$Builder2.h(of6.M0(2131752562, null), null);
                                                        alertDialog$Builder2.j(of6.M0(V ? 2131748747 : 2131748733, null), new m0(bfVar, (byte) 12));
                                                        pdVar5.show();
                                                        View c = pdVar5.c(-1);
                                                        if (c instanceof TextView) {
                                                            uub.X((TextView) c, wtb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            fj7Var2 = fj7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        fj7Var2.i(z17);
                                    }
                                });
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                eVar.showDialog(pdVar3222);
                                textView = (TextView) pdVar3222.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static pd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                pd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.c(-1)) != null) {
                                    uub.X(textView, wtb.q7, null);
                                }
                                return M;
                            }

                            public static pd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, rtb rtbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = yg7.s1(xgc.t0).X3;
                                final String p = eu7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? my6.g("color_", p, sharedPreferences, -16776961) : uh3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout m = wt2.m(activity, 1);
                                String[] strArr = {of6.M0(2131751969, null), of6.M0(2131751974, null), of6.M0(2131751963, null), of6.M0(2131751975, null), of6.M0(2131751976, null), of6.M0(2131751977, null), of6.M0(2131751965, null), of6.M0(2131751970, null), of6.M0(2131751964, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    s79 s79Var = new s79(activity, rtbVar);
                                    s79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                                    s79Var.setTag(Integer.valueOf(i3));
                                    int i4 = vqb.e[i3];
                                    s79Var.a(i4, i4);
                                    s79Var.b(strArr[i3], i2 == vqb.f[i3]);
                                    m.addView(s79Var);
                                    s79Var.setOnClickListener(new uf(m, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
                                String M0 = of6.M0(2131748732, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                alertDialog$Builder.n(m);
                                alertDialog$Builder.j(of6.M0(2131745265, null), new md() { // from class: vf
                                    @Override // md
                                    public final void n(pd pdVar2, int i5) {
                                        SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(z00.i("color_", p), iArr2[0]);
                                            eu7.n(xgc.t0).f(j3, j2);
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
                                            eu7.n(xgc.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(of6.M0(2131748731, null), new sf(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(of6.M0(2131751557, null), new o(p, runnable, (byte) 5));
                                }
                                return pdVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = of6.M0(2131751745, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.a0("ContactNotRegistered", null, 2131751746, ix2.m(0, str, str2));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.j(of6.M0(2131748920, null), new gf((byte) 0, str3, eVar));
                                eVar.showDialog(pdVar);
                            }

                            public static pd u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = of6.M0(R.string.AppName, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = str;
                                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                                if (z) {
                                    alertDialog$Builder.g(of6.M0(2131743462, null), new xg(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final hj7 hj7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = wtb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, wtb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = ol.T2(of6.M0(2131751731, null));
                                alertDialog$Builder.j(of6.M0(2131751730, null), new md() { // from class: ch
                                    @Override // md
                                    public final void n(pd pdVar, int i2) {
                                        byte b2 = b;
                                        hj7 hj7Var2 = hj7Var;
                                        switch (b2) {
                                            case 0:
                                                hj7Var2.a(1);
                                                break;
                                            default:
                                                hj7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(of6.M0(2131751729, null), new md() { // from class: ch
                                    @Override // md
                                    public final void n(pd pdVar, int i2) {
                                        byte b22 = b2;
                                        hj7 hj7Var2 = hj7Var;
                                        switch (b22) {
                                            case 0:
                                                hj7Var2.a(1);
                                                break;
                                            default:
                                                hj7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, ev7Var2.getValue());
                                calendar.set(1, ev7Var3.getValue());
                                ev7Var.setMinValue(1);
                                ev7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, jf jfVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final ev7 ev7Var = new ev7(context, null);
                                final ev7 ev7Var2 = new ev7(context, null);
                                final ev7 ev7Var3 = new ev7(context, null);
                                linearLayout.addView(ev7Var2, sye.l(0.3f, 0, -2));
                                final byte b = 0;
                                ev7Var2.setOnScrollListener(new bv7() { // from class: xf
                                    @Override // bv7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        ev7 ev7Var4 = ev7Var3;
                                        ev7 ev7Var5 = ev7Var;
                                        ev7 ev7Var6 = ev7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ev7Var.setMinValue(0);
                                ev7Var.setMaxValue(11);
                                linearLayout.addView(ev7Var, sye.l(0.3f, 0, -2));
                                ev7Var.setFormatter(new e((byte) 22));
                                ev7Var.setOnValueChangedListener(new yf(ev7Var2, ev7Var, ev7Var3, (byte) 0));
                                final byte b2 = 1;
                                ev7Var.setOnScrollListener(new bv7() { // from class: xf
                                    @Override // bv7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        ev7 ev7Var4 = ev7Var3;
                                        ev7 ev7Var5 = ev7Var;
                                        ev7 ev7Var6 = ev7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                ev7Var3.setMinValue(i + i7);
                                ev7Var3.setMaxValue(i2 + i7);
                                ev7Var3.setValue(i7 + i3);
                                linearLayout.addView(ev7Var3, sye.l(0.4f, 0, -2));
                                ev7Var3.setOnValueChangedListener(new yf(ev7Var2, ev7Var, ev7Var3, (byte) 1));
                                final byte b3 = 2;
                                ev7Var3.setOnScrollListener(new bv7() { // from class: xf
                                    @Override // bv7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        ev7 ev7Var4 = ev7Var3;
                                        ev7 ev7Var5 = ev7Var;
                                        ev7 ev7Var6 = ev7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    qj.d(ev7Var6, ev7Var5, ev7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(ev7Var2, ev7Var, ev7Var3);
                                if (z) {
                                    d(ev7Var2, ev7Var, ev7Var3);
                                }
                                if (i4 != -1) {
                                    ev7Var2.setValue(i4);
                                    ev7Var.setValue(i5);
                                    ev7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(of6.M0(2131745265, null), new zf(z, ev7Var2, ev7Var, ev7Var3, jfVar));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, oj ojVar) {
                                if (context == null) {
                                    return;
                                }
                                int w0 = wtb.w0(null, wtb.j5, false);
                                int w02 = wtb.w0(null, wtb.h5, false);
                                wtb.w0(null, wtb.Aj, false);
                                wtb.w0(null, wtb.Ej, false);
                                wtb.w0(null, wtb.E8, false);
                                wtb.w0(null, wtb.G8, false);
                                wtb.w0(null, wtb.i6, false);
                                int w03 = wtb.w0(null, wtb.Ji, false);
                                int w04 = wtb.w0(null, wtb.Fi, false);
                                int w05 = wtb.w0(null, wtb.Hi, false);
                                rfd rfdVar = new rfd(context, null);
                                ((ky0) rfdVar.a).u0 = false;
                                ev7 ev7Var = new ev7(context, null);
                                ev7Var.setTextColor(w0);
                                ev7Var.setTextOffset(ol.M(10.0f));
                                ev7Var.setItemCount(5);
                                mi miVar = new mi(context, null);
                                miVar.setItemCount(5);
                                miVar.setTextColor(w0);
                                miVar.setTextOffset(-ol.M(10.0f));
                                oi oiVar = new oi(context, null);
                                oiVar.setItemCount(5);
                                oiVar.setTextColor(w0);
                                oiVar.setTextOffset(-ol.M(34.0f));
                                ev7 ev7Var2 = ev7Var;
                                hi hiVar = new hi(context, ev7Var2, miVar, oiVar, (byte) 2);
                                hiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                hiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(w0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(ol.o());
                                frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                hiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                xb xbVar = new xb(context, (byte) 2);
                                linearLayout.addView(ev7Var2, sye.l(0.5f, 0, ds7.s4));
                                ev7Var2.setMinValue(0);
                                ev7Var2.setMaxValue(365);
                                ev7Var2.setWrapSelectorWheel(false);
                                ev7Var2.setFormatter(new e((byte) 25));
                                pe peVar = new pe((Object) ev7Var2, (Object) miVar, (Object) oiVar, (byte) 1);
                                ev7Var2.setOnValueChangedListener(peVar);
                                miVar.setMinValue(0);
                                miVar.setMaxValue(23);
                                linearLayout.addView(miVar, sye.l(0.2f, 0, ds7.s4));
                                miVar.setFormatter(new e((byte) 26));
                                miVar.setOnValueChangedListener(peVar);
                                oiVar.setMinValue(0);
                                oiVar.setMaxValue(59);
                                oiVar.setValue(0);
                                oiVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(oiVar, sye.l(0.3f, 0, ds7.s4));
                                oiVar.setOnValueChangedListener(peVar);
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
                                        oiVar.setValue(calendar.get(12));
                                        miVar.setValue(calendar.get(11));
                                        ev7Var2 = ev7Var2;
                                        ev7Var2.setValue(timeInMillis);
                                    } else {
                                        ev7Var2 = ev7Var2;
                                    }
                                }
                                g(null, null, 0L, 0L, 0, ev7Var2, miVar, oiVar);
                                xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                xbVar.setGravity(17);
                                xbVar.setTextColor(w03);
                                xbVar.setTextSize(1, 14.0f);
                                xbVar.setTypeface(ol.o());
                                int M = ol.M(8.0f);
                                xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, w04, w05, w05));
                                xbVar.setText(str2);
                                hiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                xbVar.setOnClickListener(new eg(ev7Var2, miVar, oiVar, calendar, ojVar, rfdVar, (byte) 0));
                                ky0 ky0Var = (ky0) rfdVar.a;
                                ky0Var.N = hiVar;
                                ky0Var.show();
                                ky0Var.o0(w02);
                                ky0Var.H(w02);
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
                            /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, md, rtb] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final s87 s87Var, final SparseArray[] sparseArrayArr, final n87 n87Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final in1 in1Var, final rtb rtbVar) {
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
                                pd pdVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                ii2 ii2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                pd pdVar2;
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
                                s87 s87Var2 = s87Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rtbVar, parentActivity);
                                float f = in1Var != null ? 0.5f : 0.6f;
                                pd pdVar3 = alertDialog$Builder2.a;
                                pdVar3.R0 = f;
                                int size = n87Var != null ? n87Var.d.size() : s87Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = uh3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (s87Var2 == null || (message = s87Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (n87Var != null) {
                                            ArrayList arrayList = n87Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((s87) arrayList.get(0)).k != null && ((s87) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((s87) arrayList.get(0)).k.date;
                                                i13 = ((s87) arrayList.get(0)).k.schedule_repeat_period;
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
                                        String a0 = of6.a0(null, null, 2131748260, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = of6.M0(2131748256, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = of6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = of6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = of6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, rtbVar, parentActivity);
                                        String M0 = of6.M0(2131748254, null);
                                        pd pdVar4 = alertDialog$Builder3.a;
                                        pdVar4.S = M0;
                                        pdVar4.U = of6.M0(2131748255, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new md() { // from class: gh
                                            @Override // md
                                            public final void n(pd pdVar5, int i17) {
                                                n87 n87Var2 = n87.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (n87Var2 != null) {
                                                    ArrayList arrayList2 = n87Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        cda.B(i18).t((s87) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                cda.B(i18).t(s87Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(of6.M0(2131748267, null), new md() { // from class: kh
                                            @Override // md
                                            public final void n(pd pdVar5, int i17) {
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
                                                long e = z18 ? xgc.h(i20).e() : j3;
                                                s87 s87Var3 = s87Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (s87Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    n87 n87Var2 = n87Var;
                                                    if (n87Var2 != null) {
                                                        ArrayList arrayList7 = n87Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            s87 s87Var4 = (s87) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(s87Var4.e1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (s87Var4.k.random_id == 0 || s87Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(s87Var4.k.random_id));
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
                                                        arrayList6.add(Integer.valueOf(s87Var3.e1()));
                                                        if (encryptedChat2 != null && s87Var3.k.random_id != 0 && s87Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(s87Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            yg7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = s87Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    yg7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = s87Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                s87 s87Var5 = (s87) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = s87Var5.k.random_id;
                                                                if (j8 != 0 && s87Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        yg7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(of6.M0(2131752562, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        pdVar4.O = new DialogInterface.OnDismissListener() { // from class: hh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                in1 in1Var2 = in1Var;
                                                switch (b2) {
                                                    case 0:
                                                        in1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (in1Var2 != null) {
                                                            in1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (in1Var2 != null) {
                                                            in1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    s87Var2 = s87Var;
                                }
                                final in1 in1Var2 = in1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                yg7.s1(i17).l4.h.g(TimeUnit.SECONDS);
                                if (s87Var2 != null) {
                                    z3 = !s87Var2.T2() || Math.abs(currentTime - s87Var2.k.date) > 86400;
                                    if (s87Var2.P3()) {
                                        TLRPC.Message message2 = s87Var2.k;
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
                                                s87 s87Var3 = (s87) sparseArrayArr[i3].valueAt(i19);
                                                if (s87Var3.T2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (s87Var3.P3()) {
                                                    TLRPC.Message message3 = s87Var3.k;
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
                                if (n87Var != null) {
                                    ArrayList arrayList2 = n87Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        s87 s87Var4 = (s87) arrayList2.get(i20);
                                        if (s87Var4.P3()) {
                                            TLRPC.Message message4 = s87Var4.k;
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
                                boolean z20 = user != null && yg7.s1(i17).V2;
                                int i21 = user != null ? yg7.s1(i17).U2 : yg7.s1(i17).T2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || ne2.T(chat) || encryptedChat != null) {
                                                pdVar = pdVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == xgc.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (s87Var2 != null) {
                                                    i6 = (s87Var2.m4() || !((messageAction = s87Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(s87Var2.N3() || z7 || ne2.N(chat)) || currentTime - s87Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !s87Var2.N3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                s87 s87Var5 = (s87) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = s87Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((s87Var5.N3() || z7 || (chat != null && ne2.w(2, chat))) && currentTime - s87Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !s87Var5.N3()) {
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
                                                if (i6 <= 0 || !z5 || (user != null && lhc.z(user))) {
                                                    pdVar = pdVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    ii2 ii2Var2 = new ii2(1, rtbVar, parentActivity);
                                                    ii2Var2.setBackgroundDrawable(wtb.L0(false));
                                                    if (z8) {
                                                        ii2Var = ii2Var2;
                                                        ii2Var.e(of6.a0("DeleteMessagesOptionAlso", null, 2131751482, lhc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        ii2Var = ii2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751483;
                                                        } else if (z11 || i6 == size) {
                                                            ii2Var.e(of6.M0(2131751497, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751483;
                                                            str = null;
                                                        }
                                                        ii2Var.e(of6.M0(i7, str), "", false, false, false);
                                                    }
                                                    ii2 ii2Var3 = ii2Var;
                                                    ii2Var3.setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                                    frameLayout.addView(ii2Var3, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    ii2Var3.setOnClickListener(new ke(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    pdVar3.H = (byte) 9;
                                                    pdVar = pdVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (s87Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = s87Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (n87Var != null) {
                                                        arrayList3.addAll(n87Var.d);
                                                    } else {
                                                        arrayList3.add(s87Var2);
                                                    }
                                                }
                                                i9 = (!s87Var2.m4() && s87.B0(s87Var2.k) == j && ((messageAction2 = s87Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && s87Var2.N3() && currentTime - s87Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        s87 s87Var6 = (s87) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && s87Var6.N3()) {
                                                            TLRPC.Message message5 = s87Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(s87Var6);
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
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new lh(b2)).mapToLong(new mh(b2)).distinct().mapToObj(new LongFunction() { // from class: nh
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? yg7.s1(i32).X1(Long.valueOf(j4)) : yg7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new lh((byte) 1)).filter(new oh((byte) 0, xgc.h(i17).e())).collect(Collectors.toCollection(new an1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    lg3 lg3Var = new lg3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (in1Var2 != null) {
                                                        final byte b3 = 0;
                                                        lg3Var.G0 = new DialogInterface.OnDismissListener() { // from class: hh
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                in1 in1Var22 = in1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        in1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (in1Var22 != null) {
                                                                            in1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (in1Var22 != null) {
                                                                            in1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    lg3Var.show();
                                                    return;
                                                }
                                                final pd[] pdVarArr = {new pd(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = yg7.i1(chat);
                                                    tL_channels_getParticipant.participant = yg7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final in1 in1Var3 = in1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: ph
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final pd[] pdVarArr2 = pdVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final s87 s87Var7 = s87Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final n87 n87Var2 = n87Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final in1 in1Var4 = in1Var3;
                                                            final rtb rtbVar2 = rtbVar;
                                                            ol.d3(new Runnable() { // from class: we
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    pd[] pdVarArr3 = pdVarArr2;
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
                                                                            pdVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        pdVarArr3[0] = null;
                                                                        qj.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, s87Var7, sparseArrayArr2, n87Var2, i35, i36, channelParticipantArr4, runnable2, in1Var4, rtbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    in1Var2 = in1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                ol.e3(new nb7((Object) pdVarArr, (Object) iArr, i17, (Object) in1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                ii2 ii2Var4 = new ii2(1, rtbVar, parentActivity);
                                                ii2Var4.setBackgroundDrawable(wtb.L0(false));
                                                ii2Var4.e(of6.M0(2131751483, null), "", false, false, false);
                                                ii2Var4.setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                                frameLayout2.addView(ii2Var4, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                ii2Var4.setOnClickListener(new ke(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                pdVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            pdVar = pdVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        pd pdVar5 = pdVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        md mdVar = new md() { // from class: jh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // md
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void n(pd pdVar6, int i37) {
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
                                                long e = z23 ? xgc.h(i41).e() : j4;
                                                s87 s87Var7 = s87Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (s87Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    n87 n87Var2 = n87Var;
                                                    if (n87Var2 != null) {
                                                        ArrayList arrayList12 = n87Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            s87 s87Var8 = (s87) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (s87.c3(s87Var8.k)) {
                                                                arrayList10.add(s87Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(s87Var8.e1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (s87Var8.k.random_id != 0 && s87Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(s87Var8.k.random_id));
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
                                                        if (s87.c3(s87Var7.k)) {
                                                            arrayList10.add(s87Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(s87Var7.e1()));
                                                            if (encryptedChat2 != null && s87Var7.k.random_id != 0 && s87Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(s87Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = s87Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    yg7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                    s87 s87Var9 = (s87) obj;
                                                                    yg7 s1 = yg7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(s87Var9.e1()));
                                                                    if (j6 == 0 || !uh3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = ne2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.s3(arrayList15, j6);
                                                                    oj7 messagesStorage = s1.getMessagesStorage();
                                                                    int P0 = s87Var9.P0();
                                                                    messagesStorage.getClass();
                                                                    zl6 zl6Var = new zl6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(P0));
                                                                    zl6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new ce7((Object) messagesStorage, (Object) zl6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().P0(j6, arrayList15, true, true, s87.c5(s87Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().T1(j6, j7, arrayList15, null);
                                                                    ds7 notificationCenter = s1.getNotificationCenter();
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
                                                                    notificationCenter.k(ds7.v, objArr);
                                                                    if (!s87.c5(s87Var9.k) || s87Var9.a5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(s87.B0(s87Var9.k));
                                                                        TLRPC.Message message6 = s87Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = s87Var9.P0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new mq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(s87.B0(s87Var9.k));
                                                                        tL_deleteWelcomeMessage.id = s87Var9.P0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new mq0(r3));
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
                                                                s87 s87Var10 = (s87) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = s87Var10.k.random_id;
                                                                if (j12 != 0 && s87Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        yg7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            pdVar2 = pdVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                pdVar2.S = of6.M0(2131751453, null);
                                            } else {
                                                pdVar2.S = of6.a0(null, null, 2131751476, of6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            pdVar2 = pdVar5;
                                            pdVar2.S = of6.M0(2131743477, null);
                                        } else {
                                            pdVar2 = pdVar5;
                                            str2 = null;
                                            pdVar2.S = of6.a0(null, null, 2131743478, of6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            pdVar2.U = of6.M0(2131754078, null);
                                                        } else {
                                                            pdVar2.U = of6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        pdVar2.U = of6.M0((s87Var == null || !s87.c3(s87Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        pdVar2.U = of6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    pdVar2.U = of6.a0("DeleteMessagesTextGroup", null, 2131751478, of6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    pdVar2.U = ol.T2(of6.a0("DeleteMessagesText", null, 2131751479, of6.G(i34, "messages", new Object[0]), lhc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                pdVar2.U = of6.a0(null, null, 2131751477, of6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                pdVar2.U = of6.M0(2131754078, null);
                                            } else {
                                                pdVar2.U = of6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            pdVar2.U = of6.M0(2131754048, str2);
                                        } else {
                                            pdVar2.U = of6.M0(2131754049, str2);
                                        }
                                        if (s87Var == null) {
                                            z13 = s87Var.u3() && !s87.l3(s87Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) s87Var.k.media).until_date * 1000;
                                                str3 = of6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    s87 s87Var7 = (s87) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = s87Var7.u3() && !s87.l3(s87Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) s87Var7.k.media).until_date * 1000;
                                                        str3 = of6.D0().t0().format(new Date(j6));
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
                                                int g = (int) yg7.s1(i36).l4.h.g(timeUnit);
                                                pdVar2.S = of6.M0(2131743973, null);
                                                pdVar2.U = ol.T2(of6.a0(null, null, 2131743972, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(of6.M0(2131743975, null), mdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(of6.M0(z12 ? 2131746035 : 2131751555, null), mdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                pdVar2.S = of6.M0(2131753464, null);
                                                pdVar2.U = ol.T2(of6.a0(null, null, 2131753465, str3));
                                                alertDialog$Builder4.h(of6.M0(2131751555, null), mdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) yg7.s1(i36).l4.h.g(timeUnit);
                                            r8 = 0;
                                            pdVar2.S = of6.M0(2131743976, null);
                                            pdVar2.U = ol.T2(of6.a0(null, null, 2131743974, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(of6.M0(2131743975, null), mdVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(of6.M0(2131752562, r8), r8);
                                        pdVar2.O = new DialogInterface.OnDismissListener() { // from class: hh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                in1 in1Var22 = in1Var;
                                                switch (b22) {
                                                    case 0:
                                                        in1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (in1Var22 != null) {
                                                            in1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (in1Var22 != null) {
                                                            in1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(pdVar2);
                                        textView = (TextView) pdVar2.c(-1);
                                        if (textView != null) {
                                            uub.X(textView, wtb.q7, r8);
                                        }
                                        textView2 = (TextView) pdVar2.c(-3);
                                        if (textView2 == null) {
                                            pdVar2.u0.setPadding(ol.M(12.0f), ol.M(0.0f), ol.M(8.0f), ol.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) pdVar2.u0.getLayoutParams()).topMargin = ol.M(-8.0f);
                                            uub.X(textView2, wtb.q7, null);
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
                                pdVar = pdVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                pd pdVar52 = pdVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                md mdVar2 = new md() { // from class: jh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // md
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void n(pd pdVar6, int i372) {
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
                                        long e = z232 ? xgc.h(i41).e() : j42;
                                        s87 s87Var72 = s87Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (s87Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            n87 n87Var2 = n87Var;
                                            if (n87Var2 != null) {
                                                ArrayList arrayList12 = n87Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    s87 s87Var8 = (s87) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (s87.c3(s87Var8.k)) {
                                                        arrayList10.add(s87Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(s87Var8.e1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (s87Var8.k.random_id != 0 && s87Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(s87Var8.k.random_id));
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
                                                if (s87.c3(s87Var72.k)) {
                                                    arrayList10.add(s87Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(s87Var72.e1()));
                                                    if (encryptedChat2 != null && s87Var72.k.random_id != 0 && s87Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(s87Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = s87Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            yg7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                            s87 s87Var9 = (s87) obj;
                                                            yg7 s1 = yg7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(s87Var9.e1()));
                                                            if (j62 == 0 || !uh3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = ne2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.s3(arrayList15, j62);
                                                            oj7 messagesStorage = s1.getMessagesStorage();
                                                            int P0 = s87Var9.P0();
                                                            messagesStorage.getClass();
                                                            zl6 zl6Var = new zl6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(P0));
                                                            zl6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new ce7((Object) messagesStorage, (Object) zl6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().P0(j62, arrayList15, true, true, s87.c5(s87Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().T1(j62, j7, arrayList15, null);
                                                            ds7 notificationCenter = s1.getNotificationCenter();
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
                                                            notificationCenter.k(ds7.v, objArr);
                                                            if (!s87.c5(s87Var9.k) || s87Var9.a5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(s87.B0(s87Var9.k));
                                                                TLRPC.Message message6 = s87Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = s87Var9.P0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new mq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(s87.B0(s87Var9.k));
                                                                tL_deleteWelcomeMessage.id = s87Var9.P0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new mq0(r3));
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
                                                        s87 s87Var10 = (s87) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = s87Var10.k.random_id;
                                                        if (j12 != 0 && s87Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                yg7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                if (s87Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(of6.M0(2131752562, r8), r8);
                                pdVar2.O = new DialogInterface.OnDismissListener() { // from class: hh
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        in1 in1Var22 = in1Var;
                                        switch (b22) {
                                            case 0:
                                                in1Var22.run();
                                                break;
                                            case 1:
                                                if (in1Var22 != null) {
                                                    in1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (in1Var22 != null) {
                                                    in1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(pdVar2);
                                textView = (TextView) pdVar2.c(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) pdVar2.c(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static pd z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = of6.M0(2131748460, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131748461, null);
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.j(of6.M0(2131748463, null), new wd(launchActivity, (byte) 2));
                                return pdVar;
                            }
                        }
