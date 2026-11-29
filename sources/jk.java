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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ie A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder S2 = hm.S2(nd6.M0(2131746999, null));
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        int i = brb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, brb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(nd6.M0(2131746995, null), new pf(activity, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        return ieVar;
    }

    public static ie B(Activity activity, boolean z, TLRPC.User user, hh7 hh7Var, wqb wqbVar) {
        int[] iArr = new int[1];
        String[] strArr = {nd6.M0(2131745313, null), nd6.M0(2131745312, null), nd6.M0(2131745311, null), nd6.M0(2131745310, null)};
        LinearLayout m = ht2.m(activity, 1);
        m.setPadding(0, 0, 0, hm.L(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(nd6.M0(2131748566, null));
        } else if (user != null) {
            textView.setText(nd6.a0(null, null, 2131748563, nec.k(user, true)));
        } else {
            textView.setText(nd6.M0(2131748564, null));
        }
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((nd6.a0 ? 5 : 3) | 48);
        m.addView(textView, dve.t(-2, -2, (nd6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.d = (byte) 42;
            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            y49Var.setTag(Integer.valueOf(i));
            a(y49Var, brb.g7, brb.E5, wqbVar);
            y49Var.b(strArr[i], iArr[0] == i);
            m.addView(y49Var);
            y49Var.setOnClickListener(new ng(iArr, m));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        ie ieVar = alertDialog$Builder.a;
        if (z) {
            ieVar.S = nd6.M0(2131748565, null);
        } else {
            int i2 = brb.L5;
            int f = wqbVar != null ? wqbVar.f(i2) : brb.w0(null, i2, false);
            ieVar.c0 = new iha(activity, 0);
            ieVar.d0 = f;
            ieVar.e0 = -1;
            if (wqbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131745155, null), new o(iArr, hh7Var, (byte) 7));
        alertDialog$Builder.h(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static my0 C(final long j, final long j2, final wqb wqbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        my0 i = um8.i(eVar.getParentActivity(), false, 1, wqbVar);
        i.P = nd6.M0(2131747619, null);
        i.Q = true;
        CharSequence[] charSequenceArr = {nd6.a0("MuteFor", null, 2131748034, nd6.G(1, "Hours", new Object[0])), nd6.a0("MuteFor", null, 2131748034, nd6.G(8, "Hours", new Object[0])), nd6.a0("MuteFor", null, 2131748034, nd6.G(2, "Days", new Object[0])), nd6.M0(2131748035, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: th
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
                nr7.n(aec.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (d41.a(eVar2)) {
                    d41.z(eVar2, i3, 0, wqbVar).j();
                }
            }
        };
        i.M = charSequenceArr;
        i.L = onClickListener;
        return i;
    }

    public static void D(Context context, wqb wqbVar, hk hkVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = brb.j5;
        if (wqbVar != null) {
            w0 = wqbVar.f(i);
            w02 = wqbVar.f(brb.h5);
            wqbVar.f(brb.Aj);
            wqbVar.f(brb.Ej);
            wqbVar.f(brb.E8);
            wqbVar.f(brb.G8);
            wqbVar.f(brb.i6);
            w03 = wqbVar.f(brb.Ji);
            w04 = wqbVar.f(brb.Fi);
            w05 = wqbVar.f(brb.Hi);
        } else {
            w0 = brb.w0(null, i, false);
            w02 = brb.w0(null, brb.h5, false);
            brb.w0(null, brb.Aj, false);
            brb.w0(null, brb.Ej, false);
            brb.w0(null, brb.E8, false);
            brb.w0(null, brb.G8, false);
            brb.w0(null, brb.i6, false);
            w03 = brb.w0(null, brb.Ji, false);
            w04 = brb.w0(null, brb.Fi, false);
            w05 = brb.w0(null, brb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        int[] iArr = {30, 60, op7.E1, op7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        wj wjVar = new wj(context, wqbVar, iArr);
        wjVar.setMinValue(0);
        wjVar.setMaxValue(20);
        wjVar.setTextColor(w0);
        wjVar.setValue(0);
        byte b = 1;
        wjVar.setFormatter(new ph(iArr, b));
        rj rjVar = new rj(context, wjVar, b);
        rjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        rjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131748032, null));
        textView.setTextColor(w0);
        ht2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        rjVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(wjVar, dve.l(1.0f, 0, op7.s4));
        wjVar.setOnValueChangedListener(new bh((byte) 18));
        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        int L = hm.L(8.0f);
        xbVar.setBackgroundDrawable(brb.i0(L, L, L, L, i2, i3, i3));
        xbVar.setText(nd6.M0(2131753827, null));
        rjVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new ch((Object) iArr, (Object) wjVar, (Object) hkVar, (Object) jcdVar, (byte) 2));
        my0 my0Var = (my0) obj;
        my0Var.O = rjVar;
        my0Var.show();
        my0Var.t0(w02);
        my0Var.K(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        HashMap hashMap = new HashMap();
        int i = brb.L5;
        hashMap.put("info1", Integer.valueOf(brb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(brb.w0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, brb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        ieVar.X = true;
        alertDialog$Builder.j(nd6.M0(2131751974, null), null);
        ieVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ie F(Activity activity, long j, final long j2, int i, final Runnable runnable, wqb wqbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ye7.t1(aec.t0).X3;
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
            charSequenceArr = new String[]{nd6.M0(2131747575, null), nd6.M0(2131747577, null), nd6.M0(2131747576, null), nd6.M0(2131747578, null), nd6.M0(2131747574, null)};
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
                charSequenceArr2[0] = nd6.M0(2131747577, null);
                charSequenceArr2[1] = nd6.M0(2131747576, null);
                charSequenceArr2[c] = nd6.M0(2131747578, null);
                charSequenceArr2[3] = nd6.M0(2131747574, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = nd6.M0(2131747577, null);
            charSequenceArr22[1] = nd6.M0(2131747576, null);
            charSequenceArr22[c] = nd6.M0(2131747578, null);
            charSequenceArr22[3] = nd6.M0(2131747574, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = ht2.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, wqbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.setPadding(hm.L(4.0f), i7, hm.L(4.0f), i7);
            y49Var.setTag(Integer.valueOf(i8));
            a(y49Var, brb.g7, brb.E5, wqbVar);
            y49Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            m.addView(y49Var);
            y49Var.setOnClickListener(new View.OnClickListener() { // from class: yg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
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
                        nr7.n(aec.t0).f(j4, j2);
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
                        nr7.n(aec.t0).g(i13);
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
        String M0 = nd6.M0(2131747601, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static void G(int i, long j, f73 f73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            nh nhVar = new nh(i, j, f73Var, context, photo);
            my0 my0Var = new my0(1, (wqb) f73Var, context, true);
            my0Var.J();
            my0Var.P = nd6.M0(2131745907, null);
            my0Var.Q = true;
            CharSequence[] charSequenceArr = {nd6.M0(2131745916, null), nd6.M0(2131745922, null), nd6.M0(2131745915, null), nd6.M0(2131745924, null), nd6.M0(2131745921, null), nd6.M0(2131745919, null), nd6.M0(2131745918, null), nd6.M0(2131745920, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            oh ohVar = new oh(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, f73Var, nhVar, (byte) 0);
            my0Var.M = charSequenceArr;
            my0Var.N = iArr;
            my0Var.L = ohVar;
            my0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [aj, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
    public static jcd H(final Context context, final long j, long j2, int i, boolean z, final hk hkVar, Runnable runnable, gk gkVar, wqb wqbVar) {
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
        r7 r7Var;
        Calendar calendar;
        int[] iArr;
        String[] strArr;
        rb7 rb7Var;
        int[] iArr2;
        final dj djVar;
        r7 r7Var2;
        int i2;
        t49 t49Var;
        int i3;
        String[] strArr2;
        q49 q49Var;
        rb7 rb7Var2;
        ?? r4;
        int i4;
        final my0 my0Var;
        TLRPC.User Y1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = aec.h(aec.t0).e();
        final jcd jcdVar = new jcd(context, wqbVar);
        Object obj2 = jcdVar.b;
        ((my0) obj2).w0 = false;
        final ns7 ns7Var = new ns7(context, wqbVar);
        int i5 = gkVar.a;
        int i6 = gkVar.c;
        int i7 = gkVar.b;
        ns7Var.setTextColor(i5);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        final dj djVar2 = new dj(context, wqbVar);
        djVar2.setWrapSelectorWheel(true);
        djVar2.setAllItemsCount(24);
        djVar2.setItemCount(5);
        djVar2.setTextColor(i5);
        djVar2.setTextOffset(-hm.L(10.0f));
        final ej ejVar = new ej(context, wqbVar);
        ejVar.setWrapSelectorWheel(true);
        ejVar.setAllItemsCount(60);
        ejVar.setItemCount(5);
        ejVar.setTextColor(i5);
        ejVar.setTextOffset(-hm.L(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        ?? ajVar = new aj(context, ns7Var, djVar2, ejVar, (byte) 1);
        ajVar.setClipToPadding(false);
        ajVar.setClipChildren(false);
        ajVar.setOrientation(1);
        frameLayout2.addView(ajVar, dve.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        ajVar.addView(frameLayout4, dve.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView.setText(nd6.M0(2131745210, null));
        } else {
            r22 = 0;
            textView.setText(nd6.M0(2131745555, null));
        }
        textView.setTextColor(i5);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        frameLayout4.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr2 = new boolean[1];
        zArr2[r22] = true;
        if (!fh3.D(j) || j == e || (Y1 = ye7.t1(aec.t0).Y1(Long.valueOf(j))) == null || Y1.bot || (userStatus = Y1.status) == null || userStatus.expires <= 0) {
            context2 = context;
            viewGroup = frameLayout2;
            obj = obj2;
            j3 = e;
            frameLayout = frameLayout3;
            c = 2;
            r8 = ajVar;
            viewGroup2 = frameLayout4;
            zArr = zArr2;
            r7Var = null;
        } else {
            String k = nec.k(Y1, true);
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
            r8 = ajVar;
            c = 2;
            zArr = zArr2;
            j3 = e;
            viewGroup2 = frameLayout4;
            r7Var = new r7(context, null, 0, gkVar.a, false, wqbVar);
            context2 = context;
            r7Var.setLongClickEnabled(z2);
            r7Var.setSubMenuOpenSide(2);
            r7Var.setIcon(R.drawable.ic_ab_other);
            r7Var.setBackground(brb.f0(i6, 1, -1));
            viewGroup2.addView(r7Var, dve.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var.g(1, nd6.a0(null, null, 2131745546, str));
            r7Var.setContentDescription(nd6.M0(2131754834, null));
        }
        byte b = 13;
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, gkVar, b));
            r7Var.setDelegate(new jf((Object) hkVar, (Object) zArr, (Object) jcdVar, (byte) 0));
        }
        t49 t49Var2 = new t49(context2);
        q49 q49Var2 = new q49(R.raw.notify_toggle, hm.L(24.0f), hm.L(24.0f), true, null);
        q49Var2.E(true);
        q49Var2.h = true;
        q49Var2.start();
        q49Var2.H(40);
        q49Var2.K(40);
        t49Var2.setScaleType(ImageView.ScaleType.CENTER);
        t49Var2.setAnimation(q49Var2);
        t49Var2.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
        t49Var2.setBackground(brb.f0(i6, 1, -1));
        viewGroup2.addView(t49Var2, dve.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        r8.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        char c2 = c;
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(365);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new e((byte) 18));
        Object obj3 = obj;
        final boolean[] zArr3 = zArr;
        final long j4 = j3;
        ls7 ls7Var = new ls7() { // from class: yf
            @Override // ls7
            public final void e(ns7 ns7Var2, int i8) {
                jk.g(xb.this, null, 0L, 0L, j4 == j ? 1 : 0, ns7Var, djVar2, ejVar);
            }
        };
        ns7Var.setOnValueChangedListener(ls7Var);
        djVar2.setMinValue(0);
        djVar2.setMaxValue(23);
        r7 r7Var3 = r7Var;
        linearLayout.addView(djVar2, dve.l(0.2f, 0, op7.s4));
        djVar2.setFormatter(new e((byte) 20));
        djVar2.setOnValueChangedListener(ls7Var);
        ejVar.setMinValue(0);
        ejVar.setMaxValue(59);
        ejVar.setValue(0);
        ejVar.setFormatter(new e((byte) 21));
        linearLayout.addView(ejVar, dve.l(0.3f, 0, op7.s4));
        ejVar.setOnValueChangedListener(ls7Var);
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
                ejVar.setValue(calendar.get(12));
                djVar2.setValue(calendar.get(11));
                ns7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr4 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, ns7Var, djVar2, ejVar);
        if (ConnectionsManager.getInstance(aec.t0).isTestBackend()) {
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
            strArr[0] = nd6.M0(2131748222, null);
            strArr[1] = "Every minute";
            strArr[c2] = "Every 5 minutes";
            strArr[3] = nd6.M0(2131748224, null);
            strArr[4] = nd6.M0(2131748221, null);
            strArr[5] = nd6.M0(2131748225, null);
            strArr[6] = nd6.M0(2131748223, null);
            strArr[7] = nd6.M0(2131748227, null);
            strArr[8] = nd6.M0(2131748226, null);
            strArr[9] = nd6.M0(2131748220, null);
            rb7Var = null;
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
            rb7Var = null;
            strArr[0] = nd6.M0(2131748222, null);
            strArr[1] = nd6.M0(2131748224, null);
            strArr[c2] = nd6.M0(2131748221, null);
            strArr[3] = nd6.M0(2131748225, null);
            strArr[4] = nd6.M0(2131748223, null);
            strArr[5] = nd6.M0(2131748227, null);
            strArr[6] = nd6.M0(2131748226, null);
            strArr[7] = nd6.M0(2131748220, null);
        }
        String[] strArr3 = strArr;
        if (z) {
            iArr2 = iArr;
            djVar = djVar2;
            r7Var2 = r7Var3;
            i2 = i7;
            t49Var = t49Var2;
            i3 = 0;
            strArr2 = strArr3;
            q49Var = q49Var2;
            rb7Var2 = rb7Var;
            r4 = rb7Var2;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            i2 = i7;
            int v = brb.v(i2, brb.p1(0.075f, i5));
            int[] iArr4 = iArr;
            int p1 = brb.p1(0.1f, i5);
            ?? textView2 = new TextView(context2);
            strArr2 = strArr3;
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i5);
            textView2.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
            int L = hm.L(14.0f);
            int v2 = brb.v(v, p1);
            textView2.setBackground(brb.i0(L, L, L, L, v, v2, v2));
            textView2.setGravity(17);
            djVar = djVar2;
            i3 = 0;
            r7Var2 = r7Var3;
            t49Var = t49Var2;
            q49Var = q49Var2;
            rb7Var2 = new rb7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            rb7Var2.run();
            frameLayout5.addView(textView2, dve.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            r8.addView(frameLayout5, dve.o(-1, -2));
            rb7Var = textView2;
            r4 = frameLayout5;
        }
        xbVar.setPadding(hm.L(34.0f), i3, hm.L(34.0f), i3);
        xbVar.setGravity(17);
        xbVar.setTextColor(gkVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        int i8 = gkVar.h;
        float[] fArr = new float[1];
        fArr[i3] = 24.0f;
        xbVar.setBackground(sqb.e(i8, fArr));
        r8.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
        final Calendar calendar3 = calendar;
        int i9 = i2;
        xbVar.setOnClickListener(new View.OnClickListener() { // from class: tg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr4[0] = false;
                int i10 = j4 == j ? 1 : 0;
                ns7 ns7Var2 = ns7Var;
                dj djVar3 = djVar;
                ej ejVar2 = ejVar;
                boolean g = jk.g(null, null, 0L, 0L, i10, ns7Var2, djVar3, ejVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ns7Var2.getValue());
                calendar4.set(11, djVar3.getValue());
                calendar4.set(12, ejVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                hkVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr3[0]);
                ((my0) jcdVar.b).y0.run();
            }
        });
        my0 my0Var2 = (my0) obj3;
        my0Var2.O = viewGroup;
        my0Var2.show();
        my0Var2.setOnDismissListener(new wg(runnable, zArr4));
        my0Var2.t0(i9);
        my0Var2.K(i9);
        if (rb7Var != null) {
            i4 = 1;
            my0Var = my0Var2;
            rb7Var.setOnClickListener(new yh(frameLayout, wqbVar, my0Var2, (FrameLayout) r4, iArr2, strArr2, iArr3, rb7Var2));
        } else {
            i4 = 1;
            my0Var = my0Var2;
        }
        final ei5[] ei5VarArr = new ei5[i4];
        final r7 r7Var4 = r7Var2;
        final q49 q49Var3 = q49Var;
        t49Var.setOnClickListener(new View.OnClickListener() { // from class: we
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr5 = zArr3;
                byte b2 = 0;
                boolean z3 = zArr5[0];
                zArr5[0] = !z3;
                q49 q49Var4 = q49Var3;
                int i10 = q49Var4.b0;
                if (z3) {
                    if (i10 < 40) {
                        q49Var4.H(40);
                    }
                    q49Var4.K(80);
                    q49Var4.start();
                } else {
                    if (i10 >= 40) {
                        q49Var4.H(0);
                    }
                    q49Var4.K(40);
                    q49Var4.start();
                }
                ei5[] ei5VarArr2 = ei5VarArr;
                ei5 ei5Var = ei5VarArr2[0];
                if (ei5Var != null) {
                    ei5Var.f(true);
                    ei5VarArr2[0] = null;
                }
                ye7 t1 = ye7.t1(aec.t0);
                long j6 = j;
                TLRPC.User Y12 = t1.Y1(Long.valueOf(j6));
                TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-j6));
                ei5 ei5Var2 = new ei5(context, 3);
                ei5VarArr2[0] = ei5Var2;
                ei5Var2.s();
                ei5Var2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                ei5Var2.r(20.0f);
                ei5Var2.t(hm.L(12.0f), hm.L(4.0f), brb.p1(0.25f, -16777216));
                if (de2.V(N0)) {
                    M0 = nd6.M0(zArr5[0] ? 2131745550 : 2131745554, null);
                } else if (N0 != null || Y12 == null) {
                    M0 = nd6.M0(zArr5[0] ? 2131745548 : 2131745552, null);
                } else if (j6 == j4) {
                    M0 = nd6.M0(zArr5[0] ? 2131745547 : 2131745551, null);
                } else {
                    M0 = nd6.a0(null, null, zArr5[0] ? 2131745549 : 2131745553, nec.l(Y12));
                }
                ei5Var2.u(M0);
                ei5Var2.d = 5000L;
                ei5Var2.o(1.0f, -((r7Var4 != null ? 42 : -8) + 20));
                ei5Var2.r0 = new uh(ei5Var2, b2);
                my0 my0Var3 = my0Var;
                my0Var3.b.setClipToPadding(false);
                my0Var3.b.setClipChildren(false);
                my0Var3.b.addView(ei5Var2, dve.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                ei5Var2.w();
            }
        });
        return jcdVar;
    }

    public static void I(Context context, long j, hk hkVar) {
        H(context, j, -1L, 0, false, hkVar, null, new gk(null), null);
    }

    public static void J(Context context, long j, hk hkVar, wqb wqbVar) {
        H(context, j, -1L, 0, false, hkVar, null, new gk(wqbVar), wqbVar);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, wqb wqbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        if (str == null) {
            str = nd6.M0(R.string.AppName, null);
        }
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        ieVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(str3, new te(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ie M(Context context, wqb wqbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        ieVar.U = charSequence;
        alertDialog$Builder.j(str2, new te(runnable, (byte) 4));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        return ieVar;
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, wqb wqbVar, lh7 lh7Var) {
        Activity W = hm.W(context);
        View currentFocus = W != null ? W.getCurrentFocus() : null;
        ie[] ieVarArr = new ie[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = str;
        ieVar.U = str2;
        ik ikVar = new ik(context);
        ikVar.setTextSize(1, 16.0f);
        int i2 = brb.j5;
        asb.X(ikVar, i2, wqbVar);
        asb.D(ikVar, brb.Oi, wqbVar);
        ikVar.setHint(str3);
        ikVar.setFocusable(true);
        ikVar.setInputType(147457);
        ikVar.setImeOptions(6);
        ikVar.setMaxLines(10);
        ikVar.setPadding(hm.L(16.0f), hm.L(11.0f), hm.L(16.0f), hm.L(11.0f));
        ikVar.setCursorWidth(1.5f);
        ikVar.A(brb.q6, wqbVar);
        if (str4 != null) {
            ikVar.setText(str4);
        }
        ikVar.setOnEditorActionListener(new bg(ikVar, i, lh7Var, ieVarArr, currentFocus, (byte) 0));
        ikVar.addTextChangedListener(new gj(i, ikVar));
        ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i2, wqbVar)));
        wrb K = asb.K(0.06f, i2);
        ikVar.setBackground(b0);
        asb.j(ikVar, b0, K, null, wqbVar);
        LinearLayout j = mk9.j(context, 1);
        j.addView(ikVar, dve.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new cg(ikVar, i, lh7Var, b));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new e((byte) 19));
        ieVarArr[0] = ieVar;
        if (eVar != null) {
            hm.U2(W, eVar.getClassGuid());
        }
        ie ieVar2 = ieVarArr[0];
        ieVar2.k0 = false;
        ieVar2.setOnDismissListener(new dg(ikVar, eVar, W, b));
        ieVarArr[0].setOnShowListener(new eg(ikVar, b));
        ieVarArr[0].show();
        ikVar.setSelection(ikVar.getText().length());
    }

    public static void P(Context context, e eVar, wqb wqbVar, lh7 lh7Var) {
        O(context, eVar, nd6.M0(2131744424, null), nd6.M0(2131744431, null), nd6.M0(2131744405, null), null, 12, nd6.M0(2131751686, null), wqbVar, lh7Var);
    }

    public static jcd Q(Context context, long j, final hk hkVar, wqb wqbVar, int i) {
        int i2;
        int i3;
        int w0 = brb.w0(null, brb.j5, false);
        int w02 = brb.w0(null, brb.h5, false);
        brb.w0(null, brb.Aj, false);
        brb.w0(null, brb.Ej, false);
        brb.w0(null, brb.E8, false);
        brb.w0(null, brb.G8, false);
        int i4 = brb.i6;
        brb.w0(null, i4, false);
        int w03 = brb.w0(null, brb.Ji, false);
        int w04 = brb.w0(null, brb.Fi, false);
        brb.w0(null, brb.Hi, false);
        if (context == null) {
            return null;
        }
        final jcd jcdVar = new jcd(context, wqbVar);
        Object obj = jcdVar.b;
        ((my0) obj).w0 = false;
        final ns7 ns7Var = new ns7(context, wqbVar);
        ns7Var.setTextColor(w0);
        ns7Var.setTextOffset(hm.L(10.0f));
        ns7Var.setItemCount(5);
        final bk bkVar = new bk(context, wqbVar);
        bkVar.setWrapSelectorWheel(true);
        bkVar.setAllItemsCount(24);
        bkVar.setItemCount(5);
        bkVar.setTextColor(w0);
        bkVar.setTextOffset(-hm.L(10.0f));
        final ck ckVar = new ck(context, wqbVar);
        ckVar.setWrapSelectorWheel(true);
        ckVar.setAllItemsCount(60);
        ckVar.setItemCount(5);
        ckVar.setTextColor(w0);
        ckVar.setTextOffset(-hm.L(34.0f));
        aj ajVar = new aj(context, ns7Var, bkVar, ckVar, (byte) 7);
        ajVar.setOrientation(1);
        LinearLayout j2 = mk9.j(context, 1);
        ajVar.addView(j2, dve.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(i == 1 ? 2131743995 : 2131746790, null));
        textView.setTextColor(w0);
        ht2.t(textView, 1, 20.0f);
        j2.addView(textView, dve.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        asb.X(textView2, brb.z6, wqbVar);
        ht2.r(14.0f, 1, 2131746789, textView2, null);
        j2.addView(textView2, dve.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ut2 ut2Var = ye7.t1(aec.t0).m4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ut2Var.g(timeUnit) << 1;
        final long g2 = ye7.t1(aec.t0).m4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(365);
        ns7Var.setWrapSelectorWheel(false);
        ns7Var.setFormatter(new ye(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        ls7 ls7Var = new ls7() { // from class: ug
            @Override // ls7
            public final void e(ns7 ns7Var2, int i7) {
                jk.g(xb.this, null, g, g2, i6, ns7Var, bkVar, ckVar);
            }
        };
        ns7Var.setOnValueChangedListener(ls7Var);
        bkVar.setMinValue(0);
        bkVar.setMaxValue(23);
        linearLayout.addView(bkVar, dve.l(0.2f, 0, op7.s4));
        bkVar.setFormatter(new e((byte) 23));
        bkVar.setOnValueChangedListener(ls7Var);
        ckVar.setMinValue(0);
        ckVar.setMaxValue(59);
        ckVar.setValue(0);
        ckVar.setFormatter(new e((byte) 24));
        linearLayout.addView(ckVar, dve.l(0.3f, 0, op7.s4));
        ckVar.setOnValueChangedListener(ls7Var);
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
                ckVar.setValue(calendar.get(12));
                bkVar.setValue(calendar.get(11));
                ns7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i6, ns7Var, bkVar, ckVar);
        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(hm.o());
        xbVar.setBackground(sqb.e(w04, 8.0f));
        ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        xbVar.setOnClickListener(new View.OnClickListener() { // from class: vg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                ns7 ns7Var2 = ns7Var;
                bk bkVar2 = bkVar;
                ck ckVar2 = ckVar;
                boolean g3 = jk.g(null, null, j4, j5, b, ns7Var2, bkVar2, ckVar2);
                long epochMilli = LocalDate.now().plusDays(ns7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, bkVar2.getValue());
                calendar2.set(12, ckVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                hkVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((my0) jcdVar.b).y0.run();
            }
        });
        s1f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        xbVar2.setGravity(17);
        xbVar2.setText(nd6.M0(i == 1 ? 2131748193 : 2131746787, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int L = hm.L(8.0f);
        int i8 = brb.d6;
        int w05 = brb.w0(null, i8, false);
        int w06 = brb.w0(null, i3, false);
        hg0 i0 = brb.i0(L, L, L, L, w05, w06, w06);
        wrb M = asb.M(i8);
        wrb M2 = asb.M(i3);
        xbVar2.setBackground(i0);
        asb.j(xbVar2, i0, M, M2, null);
        ajVar.addView(xbVar2, dve.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, hkVar, jcdVar, (byte) 3));
        s1f.b(xbVar2, 0.02f, 1.2f);
        my0 my0Var = (my0) obj;
        my0Var.O = ajVar;
        my0Var.show();
        my0Var.setOnDismissListener(new h5(zArr));
        my0Var.t0(i2);
        my0Var.K(i2);
        return jcdVar;
    }

    public static ie R(e eVar, wqb wqbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        n86 n86Var = new n86(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(nd6.M0(2131753946, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new vj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        n86Var.setText(spannableString);
        n86Var.setTextSize(1, 16.0f);
        asb.G(n86Var, brb.k5, wqbVar);
        asb.C(n86Var, brb.l5, wqbVar);
        n86Var.setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
        n86Var.setMovementMethod(new dm(b));
        asb.X(n86Var, brb.j5, wqbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, eVar.getParentActivity());
        alertDialog$Builder.n(n86Var);
        String M0 = nd6.M0(2131753947, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131753945, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, wqb wqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        alertDialog$Builder.a.S = nd6.M0(2131748309, null);
        ns7 ns7Var = new ns7(context, null);
        ns7Var.setMinValue(0);
        ns7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ns7Var.setValue(i);
        } else if (i == 30) {
            ns7Var.setValue(16);
        } else if (i == 60) {
            ns7Var.setValue(17);
        } else if (i == 3600) {
            ns7Var.setValue(18);
        } else if (i == 86400) {
            ns7Var.setValue(19);
        } else if (i == 604800) {
            ns7Var.setValue(20);
        } else if (i == 0) {
            ns7Var.setValue(0);
        }
        ns7Var.setFormatter(new bh((byte) 8));
        alertDialog$Builder.n(ns7Var);
        alertDialog$Builder.g(nd6.M0(2131751287, null), new o(encryptedChat, ns7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, arb arbVar, zqb zqbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ik ikVar = new ik(parentActivity);
        String str2 = null;
        ikVar.setBackground(null);
        asb.F(ikVar, brb.u5, brb.v5, brb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = nd6.M0(2131747980, null);
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131751686, null), new ou9((byte) 22));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(hm.S2(nd6.M0(2131751047, null)));
        } else {
            textView.setText(nd6.M0(2131751048, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(hm.L(23.0f), hm.L(12.0f), hm.L(23.0f), hm.L(6.0f));
        int i3 = brb.j5;
        asb.X(textView, i3, null);
        linearLayout.addView(textView, dve.o(-1, -2));
        ikVar.setTextSize(1, 16.0f);
        asb.X(ikVar, i3, null);
        ikVar.setMaxLines(1);
        ikVar.setLines(1);
        ikVar.setInputType(16385);
        ikVar.setGravity(51);
        ikVar.setSingleLine(true);
        ikVar.setImeOptions(6);
        ikVar.A(brb.G6, null);
        ikVar.setCursorSize(hm.L(20.0f));
        ikVar.setCursorWidth(1.5f);
        ikVar.setPadding(0, hm.L(4.0f), 0, 0);
        linearLayout.addView(ikVar, dve.t(-1, 36, 51, 24, 6, 24, 0));
        ikVar.setOnEditorActionListener(new mi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        b10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        b10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        b10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        b10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        b10.r(16711680, hashMap, "Red", 16711807, "Rose");
        b10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        b10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        b10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        b10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        b10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        b10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        b10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        b10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        b10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        b10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        b10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        b10.r(65280, hashMap, "Green", 43115, "Jade");
        b10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        b10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        b10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        b10.r(op7.d4, hashMap, "Blue", 18347, "Cobalt");
        b10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        b10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        b10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        b10.r(7788522, hashMap, "Sky", 32896, "Teal");
        b10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        b10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        b10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        b10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        b10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        b10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        b10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        b10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        b10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        b10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        b10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        b10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        b10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        b10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        b10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        b10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        b10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        b10.r(16777215, hashMap, "White", 8421504, "Gray");
        b10.r(0, hashMap, "Black", 15266260, "Chrome");
        b10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        b10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        b10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        b10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        b10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        zqb i4 = zqbVar == null ? brb.B0().i(false) : zqbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = hm.q(brb.r0())[0];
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
            str = ow6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        ikVar.setText(str);
        ikVar.setSelection(ikVar.length());
        eg egVar = new eg(ikVar, b);
        ie ieVar = alertDialog$Builder.a;
        ieVar.setOnShowListener(egVar);
        eVar.showDialog(ieVar);
        ikVar.requestFocus();
        ieVar.c(-1).setOnClickListener(new ni(eVar, ikVar, zqbVar, arbVar, ieVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, rfc rfcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int w0 = brb.w0(null, brb.j5, false);
        int w02 = brb.w0(null, brb.h5, false);
        brb.w0(null, brb.Aj, false);
        brb.w0(null, brb.Ej, false);
        brb.w0(null, brb.E8, false);
        brb.w0(null, brb.G8, false);
        brb.w0(null, brb.i6, false);
        brb.w0(null, brb.Ji, false);
        brb.w0(null, brb.Fi, false);
        brb.w0(null, brb.Hi, false);
        final byte b2 = 1;
        my0 i4 = um8.i(activity, false, 1, null);
        i4.w0 = false;
        zi ziVar = new zi(activity, null);
        aj ajVar = new aj(activity, ziVar);
        ajVar.setOrientation(0);
        ajVar.setWeightSum(1.0f);
        ziVar.setAllItemsCount(24);
        ziVar.setItemCount(5);
        ziVar.setTextColor(w0);
        ziVar.setGravity(5);
        ziVar.setTextOffset(-hm.L(12.0f));
        bj bjVar = new bj(activity, null);
        bjVar.setWrapSelectorWheel(true);
        bjVar.setAllItemsCount(60);
        bjVar.setItemCount(5);
        bjVar.setTextColor(w0);
        bjVar.setGravity(3);
        bjVar.setTextOffset(hm.L(12.0f));
        final jh jhVar = new jh(i2, i3, ziVar, bjVar, i, ajVar);
        ajVar.addView(ziVar, dve.l(0.5f, 0, op7.s4));
        ziVar.setFormatter(new bh((byte) 9));
        ziVar.setOnValueChangedListener(new ls7() { // from class: kh
            @Override // ls7
            public final void e(ns7 ns7Var, int i5) {
                byte b3 = b;
                jh jhVar2 = jhVar;
                switch (b3) {
                    case 0:
                        jhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        jhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        ajVar.addView(bjVar, dve.l(0.5f, 0, op7.s4));
        bjVar.setFormatter(new bh((byte) 10));
        bjVar.setOnValueChangedListener(new ls7() { // from class: kh
            @Override // ls7
            public final void e(ns7 ns7Var, int i5) {
                byte b3 = b2;
                jh jhVar2 = jhVar;
                switch (b3) {
                    case 0:
                        jhVar2.a(Boolean.TRUE);
                        break;
                    default:
                        jhVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        jhVar.a(Boolean.FALSE);
        cj cjVar = new cj(activity, ziVar, bjVar);
        cjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        cjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
        cjVar.addView(ajVar, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        c61 c61Var = new c61(null, activity, true);
        c61Var.setRoundRadius(24);
        c61Var.i(nd6.M0(2131745368, null), false, true);
        c61Var.setOnClickListener(new g5(r1, b2));
        cjVar.addView(c61Var, dve.t(-1, 48, 0, 16, 12, 16, 12));
        i4.O = cjVar;
        i4.show();
        i4.setOnDismissListener(new dg(rfcVar, ziVar, bjVar, b2));
        i4.t0(w02);
        i4.K(w02);
        my0[] my0VarArr = {i4};
    }

    public static ie V(Activity activity, final long j, final long j2, String str, final Runnable runnable, wqb wqbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = ye7.t1(aec.t0).X3;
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
            strArr = new String[]{nd6.M0(2131743236, null), nd6.M0(2131745062, null), nd6.M0(2131748445, null), nd6.M0(2131743235, null)};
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
            strArr = new String[]{nd6.M0(2131743235, null), nd6.M0(2131743236, null), nd6.M0(2131745062, null), nd6.M0(2131748445, null), nd6.M0(2131747516, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = ht2.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            y49 y49Var = new y49(activity, wqbVar);
            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            y49Var.setTag(Integer.valueOf(i3));
            a(y49Var, brb.g7, brb.E5, wqbVar);
            y49Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            m.addView(y49Var);
            y49Var.setOnClickListener(new View.OnClickListener() { // from class: pg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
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
                        nr7.n(aec.t0).f(j3, j2);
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
                            nr7.n(aec.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            nr7.n(aec.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = aec.t0;
                            if (equals) {
                                nr7.n(i6).g(4);
                            } else {
                                nr7.n(i6).g(1);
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
        String M0 = nd6.M0(2131743237, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
        return ieVar;
    }

    public static ie W(Context context, wqb wqbVar, String[] strArr, int i, String str, String str2, uu2 uu2Var) {
        wqb wqbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    wqbVar2 = wqbVar;
                    z = true;
                    break;
                }
            }
        }
        wqbVar2 = wqbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, context);
        int i2 = brb.L5;
        alertDialog$Builder.l(i, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder S2 = hm.S2(str);
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        alertDialog$Builder.j(nd6.M0(z ? 2131746995 : 2131752858, null), new ah(z, (Object) context, (Object) atomicBoolean, (Object) uu2Var, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752853, null), new o(atomicBoolean, uu2Var, (byte) 6));
        ieVar.setOnDismissListener(new hg(atomicBoolean, uu2Var, b));
        return ieVar;
    }

    public static void X(int i, long j, int i2, rfc rfcVar) {
        Y(i, j, i2, rfcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, rfc rfcVar, long j2) {
        wqb f73Var;
        wqb wqbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long N1 = ye7.t1(i).N1(j);
        if (N1 <= 0 && j > 0) {
            N1 = fh3.j(ye7.t1(i).Q2(j));
        }
        long j3 = i2 * N1;
        e0b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            rfcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = N1;
        final cf cfVar = new cf(i, j3, j, rfcVar, j4, (byte) 1);
        if (j4 <= ye7.t1(i).Y3.getLong(um8.n(j, "ask_paid_message_", "_price"), 0L)) {
            cfVar.run();
            return true;
        }
        Activity u0 = hm.u0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                wqbVar = null;
                String r = fh3.r(i, j);
                if (de2.o0(i, j)) {
                }
                c = 0;
                activity = u0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, nd6.M0(2131748276, null), spannableStringBuilder, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new rfc() { // from class: nf
                    @Override // rfc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ye7.t1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(um8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            e0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        hm.c3(cfVar);
                    }
                }, wqbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                f73Var = S.getResourceProvider();
                wqbVar = f73Var;
                String r2 = fh3.r(i, j);
                if (de2.o0(i, j)) {
                    r2 = up4.i(i, j);
                } else if (S instanceof zv1) {
                    zv1 zv1Var = (zv1) S;
                    if (zv1Var.v4 && zv1Var.a() == j && (chat = zv1Var.u4) != null) {
                        c = 0;
                        activity = u0;
                        r2 = fh3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, nd6.M0(2131748276, null), spannableStringBuilder2, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new rfc() { // from class: nf
                            @Override // rfc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = ye7.t1(i4).Y3.edit();
                                    long j5 = j;
                                    edit.putLong(um8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    e0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                hm.c3(cfVar);
                            }
                        }, wqbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = u0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, nd6.M0(2131748276, null), spannableStringBuilder22, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new rfc() { // from class: nf
                    @Override // rfc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = ye7.t1(i4).Y3.edit();
                            long j5 = j;
                            edit.putLong(um8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            e0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        hm.c3(cfVar);
                    }
                }, wqbVar, true);
                return true;
            }
        }
        f73Var = new f73();
        wqbVar = f73Var;
        String r22 = fh3.r(i, j);
        if (de2.o0(i, j)) {
        }
        c = 0;
        activity = u0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, nd6.M0(2131748276, null), spannableStringBuilder222, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new rfc() { // from class: nf
            @Override // rfc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = ye7.t1(i4).Y3.edit();
                    long j5 = j;
                    edit.putLong(um8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    e0b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                hm.c3(cfVar);
            }
        }, wqbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, rfc rfcVar) {
        wqb f73Var;
        wqb wqbVar;
        if (arrayList.isEmpty()) {
            rfcVar.a(new HashMap());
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
            long N1 = ye7.t1(i).N1(longValue);
            if (N1 <= j && longValue > j) {
                N1 = fh3.j(ye7.t1(i).Q2(longValue));
            }
            hashMap.put(l, Long.valueOf(N1));
            j2 += N1;
            long j3 = j;
            e0b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (N1 > j3) {
                i5++;
            }
            if (N1 > j3 && z && ye7.t1(i).Y3.getLong(um8.n(longValue, "ask_paid_message_", "_price"), j3) < N1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            rfcVar.a(hashMap);
            return false;
        }
        Activity u0 = hm.u0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                wqbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', nd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(u0, nd6.M0(2131748276, null), spannableStringBuilder, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mf(i, max, wqbVar, rfcVar, u0, arrayList, hashMap), wqbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                f73Var = S.getResourceProvider();
                wqbVar = f73Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', nd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(u0, nd6.M0(2131748276, null), spannableStringBuilder2, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mf(i, max, wqbVar, rfcVar, u0, arrayList, hashMap), wqbVar, true);
                return true;
            }
        }
        f73Var = new f73();
        wqbVar = f73Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) hm.S2(nd6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) hm.S2(nd6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', nd6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(u0, nd6.M0(2131748276, null), spannableStringBuilder22, nd6.M0(2131748289, null), nd6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mf(i, max, wqbVar, rfcVar, u0, arrayList, hashMap), wqbVar, true);
        return true;
    }

    public static void a(y49 y49Var, int i, int i2, wqb wqbVar) {
        for (int i3 = 0; i3 < y49Var.getChildCount(); i3++) {
            View childAt = y49Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                asb.O((RadioButton) childAt, i, i2, wqbVar);
                return;
            }
        }
        y49Var.a(brb.v0(i, wqbVar), brb.v0(i2, wqbVar));
    }

    public static boolean a0(int i, long j) {
        long N1 = ye7.t1(i).N1(j);
        if (N1 <= 0 && j > 0) {
            N1 = fh3.j(ye7.t1(i).Q2(j));
        }
        return N1 > 0 && N1 > ye7.t1(i).Y3.getLong(um8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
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
        ns7Var3.setMaxValue(i5);
        ns7Var3.setMinValue(i2);
        int value = ns7Var3.getValue();
        ns7Var2.setMaxValue(value == i5 ? i6 : 11);
        ns7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = ns7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        ns7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        ns7Var.setMinValue(i);
    }

    public static void b0(ik ikVar, ie ieVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            hm.t1(ikVar);
            String obj = ikVar.getText().toString();
            int i = brb.a;
            arb arbVar = new arb();
            arbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            arbVar.a = obj;
            brb.g0 = brb.Z0(brb.I.j0);
            arbVar.F = aec.t0;
            brb.v1(arbVar, true, true, false);
            op7.e().k(op7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), arbVar);
            ieVar.dismiss();
            SharedPreferences f1 = ye7.f1();
            if (f1.getBoolean("themehint", false)) {
                return;
            }
            f1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), nd6.M0(2131751643, null), 1).show();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public static long c(c61 c61Var, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, ns7 ns7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ns7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ns7Var2.getValue() - 120) % 12);
        ns7Var.setMinValue(1);
        ns7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ns7Var.getValue();
        int value3 = ns7Var3.getValue();
        int value4 = ns7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (c61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            c61Var.setText(nd6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ie c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = e0b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = fh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = fh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = fh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = fh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = fh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        e0b.v(i, false).n(new Runnable() { // from class: sh
                            @Override // java.lang.Runnable
                            public final void run() {
                                wqb f73Var;
                                Activity u0 = hm.u0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        f73Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        f73Var = S.getResourceProvider();
                                    }
                                    wqb wqbVar = f73Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new x1b(u0, wqbVar, l, 13, fh3.r(i2, j2), new kd((byte) 10), j2).show();
                                }
                                f73Var = new f73();
                                wqb wqbVar2 = f73Var;
                                int i22 = i;
                                long j22 = j;
                                new x1b(u0, wqbVar2, l, 13, fh3.r(i22, j22), new kd((byte) 10), j22).show();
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
                    r0(eVar, nd6.M0(2131749088, null), nd6.M0(2131749089, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = fh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = nec.k(ye7.t1(i).Y1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-m2));
                        str2 = N0 != null ? N0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, nd6.M0(2131748261, null), nd6.a0(null, null, 2131748262, str2), null);
                    ye7.t1(i).l2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748974, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748966, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748980, null), null);
                            return null;
                        }
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748981, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748977, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748979, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748976, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748978, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, nd6.M0(2131748975, null), nd6.M0(2131748973, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, nd6.M0(2131748975, null), nd6.M0(2131751038, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, nd6.M0(2131748901, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, nd6.M0(2131750615, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), nd6.M0(2131743443, null), true);
                            return null;
                        }
                        r0(Q2, null, nd6.M0(2131751038, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = op7.M0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new j66(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new b0c(0));
                                return null;
                            }
                            eVar.presentFragment(new b0c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            op7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new j66(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new b0c(2));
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
                                    Q4.showDialog(new j66(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new b0c(2));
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
                                    r0(eVar, null, nd6.M0(2131751204, null), null);
                                    return null;
                                }
                                t0(nd6.M0(2131751204, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? fh3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? fh3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? fh3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? fh3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? fh3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? fh3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? fh3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            op7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            op7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(nd6.M0(2131748251, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat N02 = m3 < 0 ? ye7.t1(i).N0(Long.valueOf(-m3)) : null;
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
                                throw new UnsupportedOperationException("Method not decompiled: jk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):ie");
                            }

                            public static void d(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                ns7Var3.setMinValue(i2);
                                int value = ns7Var3.getValue();
                                ns7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = ns7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                ns7Var.setMinValue(i);
                            }

                            public static void d0(Context context, wqb wqbVar, String str, TLRPC.WebPage webPage, final rfc rfcVar, h72 h72Var) {
                                Activity W = hm.W(context);
                                final View currentFocus = W != null ? W.getCurrentFocus() : null;
                                final ie[] ieVarArr = new ie[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                                String M0 = nd6.M0(2131746848, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131746849, null);
                                final nj njVar = new nj(context);
                                njVar.setTextSize(1, 16.0f);
                                int i = brb.j5;
                                asb.X(njVar, i, wqbVar);
                                asb.D(njVar, brb.Oi, wqbVar);
                                njVar.setHint(nd6.M0(2131746847, null));
                                njVar.setInputType(17);
                                njVar.setImeOptions(6);
                                njVar.setMaxLines(10);
                                njVar.setSingleLine(false);
                                njVar.setPadding(hm.L(16.0f), hm.L(13.0f), hm.L(16.0f), hm.L(13.0f));
                                njVar.setCursorWidth(1.5f);
                                njVar.A(brb.q6, wqbVar);
                                if (str != null) {
                                    njVar.setText(str);
                                    njVar.setSelection(str.length());
                                }
                                njVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hh
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        nj njVar2 = nj.this;
                                        String trim = njVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : jk.a.matcher(trim.trim()).matches())) {
                                            hm.z3(njVar2);
                                            return true;
                                        }
                                        rfcVar.a(trim);
                                        ie ieVar2 = ieVarArr[0];
                                        if (ieVar2 != null) {
                                            ieVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i, wqbVar)));
                                wrb K = asb.K(0.06f, i);
                                njVar.setBackground(b0);
                                asb.j(njVar, b0, K, null, wqbVar);
                                LinearLayout j = mk9.j(context, 1);
                                j.addView(njVar, dve.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i2 = g1d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    g1d g1dVar = new g1d(context, wqbVar);
                                    g1dVar.setWebPage(webPage);
                                    j.addView(g1dVar, dve.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(j);
                                ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
                                alertDialog$Builder.j(nd6.M0(2131751287, null), new o(njVar, rfcVar, (byte) 8));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), new bh((byte) 7));
                                if (h72Var != null) {
                                    alertDialog$Builder.h(nd6.M0(2131751531, null), new m0(h72Var, (byte) 16));
                                }
                                ieVarArr[0] = ieVar;
                                ieVar.k0 = false;
                                ieVar.setOnDismissListener(new o1(njVar, (byte) 2));
                                ieVarArr[0].setOnShowListener(new ih(njVar, b));
                                ieVarArr[0].show();
                                TextView textView = (TextView) ieVarArr[0].c(-3);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                }
                            }

                            public static void e(TextView textView, ns7 ns7Var, lj ljVar, mj mjVar) {
                                int value = ns7Var.getValue();
                                int value2 = ljVar.getValue();
                                int value3 = mjVar.getValue();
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
                                textView.setText(nd6.a0(null, null, 2131746869, nd6.a0(null, null, 2131746868, i > 0 ? nd6.G(i, "Days", new Object[0]) : "", i2 > 0 ? nd6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? nd6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                ie ieVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = nd6.M0(R.string.AppName, null);
                                ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 2;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        ieVar.U = nd6.M0(2131748480, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        ieVar.U = nd6.M0(2131746287, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        ieVar.U = nd6.M0(2131751681, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            ieVar.U = nd6.M0(2131749111, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131752204, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        ieVar.U = nd6.M0(2131743351, null);
                                        break;
                                    case "PEER_FLOOD":
                                        ieVar.U = nd6.M0(2131747825, null);
                                        alertDialog$Builder.g(nd6.M0(2131748053, null), new h6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            ieVar.U = nd6.M0(2131749109, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131752202, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            ieVar.U = nd6.M0(2131754470, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        ieVar.U = nd6.M0(2131742441, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        ieVar.U = nd6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            ieVar.U = nd6.M0(2131749112, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131752205, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            ieVar.U = nd6.M0(2131749110, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131752203, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        ieVar.S = nd6.M0(2131752216, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            ieVar.U = nd6.M0(2131752217, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131752218, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        ieVar.S = nd6.M0(2131752216, null);
                                        ieVar.U = nd6.M0(2131743380, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            ieVar.U = nd6.M0(2131749108, null);
                                            break;
                                        } else {
                                            ieVar.U = nd6.M0(2131752201, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        ieVar.U = nd6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                ieVar.U = nd6.M0(2131748831, null);
                                                break;
                                            } else {
                                                ieVar.U = nd6.M0(2131748834, null);
                                                break;
                                            }
                                        } else {
                                            ieVar.U = nd6.M0(2131748833, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        ieVar.S = nd6.M0(2131742926, null);
                                        ieVar.U = nd6.M0(2131742996, null);
                                        break;
                                    default:
                                        ieVar.U = nd6.M0(2131751038, null) + "\n" + tL_error.text;
                                        break;
                                }
                                b10.u(null, 2131747526, alertDialog$Builder, null);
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
                                        user = ye7.t1(i).Y1(Long.valueOf(tL_missingInvitee2.user_id));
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
                                hm.d3(new o97(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static ie f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, rfc rfcVar, wqb wqbVar, boolean z) {
                                if (activity == null) {
                                    rfcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
                                byte b2 = 1;
                                ai2[] ai2VarArr = new ai2[1];
                                boolean[] zArr = {false};
                                xb xbVar = new xb(activity, (byte) 10);
                                op7.i(xbVar);
                                asb.X(xbVar, brb.j5, wqbVar);
                                xbVar.setTextSize(1, 16.0f);
                                xbVar.setGravity((nd6.a0 ? 5 : 3) | 48);
                                xbVar.setText(charSequence);
                                si siVar = new si(activity, ai2VarArr, b2);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.H = (byte) 6;
                                alertDialog$Builder.n(siVar);
                                TextView textView = new TextView(activity);
                                te4.w(textView, brb.E8, wqbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                siVar.addView(textView, dve.d(-1, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                siVar.addView(xbVar, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    ai2 ai2Var = new ai2(1, wqbVar, activity);
                                    ai2VarArr[0] = ai2Var;
                                    int i = brb.i6;
                                    hg0 f0 = brb.f0(brb.v0(i, wqbVar), 7, hm.L(12.0f));
                                    wrb M = asb.M(i);
                                    ai2Var.setBackground(f0);
                                    asb.j(ai2Var, f0, null, M, wqbVar);
                                    ai2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (nd6.a0 ? 5 : 3) | 16;
                                    ai2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    ai2VarArr[0].e(charSequence2, "", false, false, false);
                                    ai2VarArr[0].setPadding(nd6.a0 ? hm.L(4.0f) : 0, hm.L(12.0f), nd6.a0 ? 0 : hm.L(4.0f), hm.L(12.0f));
                                    siVar.addView(ai2VarArr[0], dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    ai2VarArr[0].setOnClickListener(new df(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new ef(b, rfcVar, zArr));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                if (z) {
                                    ieVar.Y0 = true;
                                }
                                ieVar.show();
                                return ieVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = ns7Var.getValue();
                                int value2 = ns7Var2.getValue();
                                int value3 = ns7Var3.getValue();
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
                                ns7Var.setMinValue(0);
                                if (j6 > 0) {
                                    ns7Var.setMaxValue(i3);
                                }
                                int value4 = ns7Var.getValue();
                                ns7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    ns7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = ns7Var2.getValue();
                                ns7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    ns7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = ns7Var3.getValue();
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
                                    textView.setText(nd6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = nd6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? nd6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? nd6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : nd6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(nd6.a0("VoipChannelScheduleInfo", null, 2131743083, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(nd6.a0("VoipGroupScheduleInfo", null, 2131742962, objArr2));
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
                            /* JADX WARN: Type inference failed for: r14v6, types: [fe, java.lang.String, wqb] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [ai2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [ai2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [ai2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final hh7 hh7Var, wqb wqbVar) {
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
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = ye7.t1(eVar.getCurrentAccount()).X3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!ow6.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        ie ieVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            ieVar.S = nd6.a0("BlockUserTitle", null, 2131753646, nec.k(user, true));
                                            ieVar.U = hm.S2(nd6.a0("BlockUserAlert", null, 2131753652, nec.k(user, true)));
                                            String M02 = nd6.M0(2131753654, null);
                                            int i2 = 2;
                                            r9 = new ai2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    ai2 ai2Var = new ai2(i, wqbVar, eVar.getParentActivity());
                                                    r9[i4] = ai2Var;
                                                    ai2Var.setBackgroundDrawable(brb.L0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(nd6.M0(2131751435, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(nd6.a0("DeleteThisChat", null, 2131751415, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                                    linearLayout.addView(r9[i4], dve.o(-1, -2));
                                                    r9[i4].setOnClickListener(new kf(r9, b));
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
                                                ieVar.S = nd6.M0(2131745895, null);
                                                if (!de2.T(chat) || chat.megagroup) {
                                                    ieVar.U = nd6.M0(2131745899, null);
                                                } else {
                                                    ieVar.U = nd6.M0(2131745900, null);
                                                }
                                            } else {
                                                ieVar.S = nd6.M0(2131745884, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        ieVar.U = hm.S2(nd6.a0("ReportUnrelatedGroupText", null, 2131745883, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                ieVar.U = nd6.M0(2131745882, null);
                                            }
                                            M0 = nd6.M0(2131745925, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final ai2[] ai2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new fe() { // from class: lf
                                            @Override // fe
                                            public final void v(ie ieVar2, int i5) {
                                                ai2 ai2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    ye7.t1(k5Var.a).u(user2.id);
                                                }
                                                ai2[] ai2VarArr2 = ai2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (ai2VarArr2 == null || ((ai2Var2 = ai2VarArr2[0]) != null && ai2Var2.b())) {
                                                    ye7.t1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                hh7 hh7Var2 = hh7Var;
                                                if (ai2VarArr2 != null && !ai2VarArr2[1].b()) {
                                                    hh7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    ye7.t1(k5Var.a).V(0, j4, false);
                                                } else if (de2.r0(chat2)) {
                                                    ye7.t1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    ye7.t1(i6).d0(-j4, ye7.t1(i6).Y1(Long.valueOf(aec.h(i6).e())));
                                                }
                                                hh7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(nd6.M0(2131752538, r14), r14);
                                        eVar.showDialog(ieVar);
                                        textView = (TextView) ieVar.c(-1);
                                        if (textView == null) {
                                            asb.X(textView, brb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                ie ieVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final ai2[] ai2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new fe() { // from class: lf
                                    @Override // fe
                                    public final void v(ie ieVar22, int i5) {
                                        ai2 ai2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            ye7.t1(k5Var.a).u(user2.id);
                                        }
                                        ai2[] ai2VarArr22 = ai2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (ai2VarArr22 == null || ((ai2Var2 = ai2VarArr22[0]) != null && ai2Var2.b())) {
                                            ye7.t1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        hh7 hh7Var2 = hh7Var;
                                        if (ai2VarArr22 != null && !ai2VarArr22[1].b()) {
                                            hh7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            ye7.t1(k5Var.a).V(0, j4, false);
                                        } else if (de2.r0(chat2)) {
                                            ye7.t1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            ye7.t1(i6).d0(-j4, ye7.t1(i6).Y1(Long.valueOf(aec.h(i6).e())));
                                        }
                                        hh7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(nd6.M0(2131752538, r14), r14);
                                eVar.showDialog(ieVar2);
                                textView = (TextView) ieVar2.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat N0;
                                if (!fh3.y(j) || (N0 = ye7.t1(i).N0(Long.valueOf(-j))) == null || !N0.slowmode_enabled || de2.N(N0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull O0 = ye7.t1(i).O0(N0.id);
                                    if (O0 == null) {
                                        O0 = nh7.a0(i).F0(N0.id, de2.T(N0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (O0 != null && O0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, N0.title, nd6.M0(2131744998, null)).o();
                                return true;
                            }

                            public static void h0(zv1 zv1Var, s67 s67Var, long j, wqb wqbVar, hn1 hn1Var) {
                                if (zv1Var.getParentActivity() == null || s67Var == null) {
                                    return;
                                }
                                k5 accountInstance = zv1Var.getAccountInstance();
                                TLRPC.User Y1 = j > 0 ? ye7.t1(accountInstance.a).Y1(Long.valueOf(j)) : null;
                                TLRPC.Chat N0 = j < 0 ? ye7.t1(accountInstance.a).N0(Long.valueOf(-j)) : null;
                                if (Y1 == null && N0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, zv1Var.getParentActivity());
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.Q0 = false;
                                ieVar.O = new o1(hn1Var, (byte) 3);
                                ieVar.S = nd6.M0(2131753653, null);
                                byte b = 1;
                                if (Y1 != null) {
                                    ieVar.U = hm.S2(nd6.a0("BlockUserReplyAlert", null, 2131753647, nec.k(Y1, true)));
                                } else {
                                    ieVar.U = hm.S2(nd6.a0("BlockUserReplyAlert", null, 2131753647, N0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(zv1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                ai2[] ai2VarArr = {new ai2(1, wqbVar, zv1Var.getParentActivity())};
                                ai2VarArr[0].setBackgroundDrawable(brb.L0(false));
                                ai2VarArr[0].setTag(0);
                                ai2VarArr[0].e(nd6.M0(2131751435, null), "", true, false, false);
                                ai2VarArr[0].setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                linearLayout.addView(ai2VarArr[0], dve.o(-1, -2));
                                ai2VarArr[0].setOnClickListener(new kf(ai2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(nd6.M0(2131753656, null), new ki(Y1, accountInstance, zv1Var, N0, s67Var, ai2VarArr, wqbVar));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                zv1Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                }
                            }

                            public static ie i(Activity activity, fk fkVar) {
                                if (aec.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                ie ieVar = alertDialog$Builder.a;
                                ud udVar = ieVar.M0;
                                ie[] ieVarArr = new ie[1];
                                LinearLayout m = ht2.m(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        ieVar.S = nd6.M0(2131745367, null);
                                        alertDialog$Builder.n(m);
                                        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
                                        ieVarArr[0] = ieVar;
                                        return ieVar;
                                    }
                                    if (aec.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = aec.h(i).f();
                                        rc0 rc0Var = l5Var.e;
                                        rc0Var.q(f);
                                        l5Var.a.l(rw2.m(0, f.first_name, f.last_name), false);
                                        df0 df0Var = l5Var.c;
                                        df0Var.getImageReceiver().d = i;
                                        df0Var.g(f, rc0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
                                        l5Var.setBackgroundDrawable(brb.L0(false));
                                        m.addView(l5Var, dve.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(ieVarArr, udVar, fkVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                my0 h = mk9.h(1, null, context, false);
                                LinearLayout j2 = mk9.j(context, 1);
                                j2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                j2.addView(frameLayout, dve.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, dve.e(-1, -1, 17));
                                int L = hm.L(80.0f);
                                int i2 = brb.Fi;
                                ShapeDrawable K = brb.K(L, brb.w0(null, i2, false));
                                wrb M = asb.M(i2);
                                frameLayout2.setBackground(K);
                                asb.j(frameLayout2, K, M, null, null);
                                frameLayout.addView(frameLayout2, dve.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i3 = brb.G6;
                                te4.w(textView, i3, null, 1, 20.0f);
                                textView.setText(nd6.M0(2131752573, null));
                                textView.setGravity(17);
                                TextView m = um8.m(j2, textView, dve.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                asb.X(m, i3, null);
                                m.setTextSize(1, 14.0f);
                                mk9.r(null, null, 2131752574, new Object[]{fh3.k(i, j)}, m);
                                m.setGravity(17);
                                j2.addView(m, dve.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                c61 c61Var = new c61(null, context, true);
                                c61Var.i(nd6.M0(2131752575, null), false, true);
                                j2.addView(c61Var, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                h.O = j2;
                                c61Var.setOnClickListener(new ji(i, c61Var, h, j));
                                h.J();
                                h.show();
                            }

                            public static ie j(Context context, wqb wqbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                                String M0 = nd6.M0(2131754204, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.U = M0;
                                int i = brb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, brb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(nd6.M0(2131746995, null), new qh(context, (byte) 0));
                                alertDialog$Builder.g(nd6.M0(2131751705, null), null);
                                return ieVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = nd6.M0(R.string.AppName, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.a0("FloodWaitTime", null, 2131750614, G);
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                eVar.showDialog(ieVar, true, null);
                            }

                            public static void k(Context context, wqb wqbVar, hk hkVar) {
                                int w0;
                                int w02;
                                int w03;
                                int w04;
                                int w05;
                                if (context == null) {
                                    return;
                                }
                                int i = brb.j5;
                                if (wqbVar != null) {
                                    w0 = wqbVar.f(i);
                                    w02 = wqbVar.f(brb.h5);
                                    wqbVar.f(brb.Aj);
                                    wqbVar.f(brb.Ej);
                                    wqbVar.f(brb.E8);
                                    wqbVar.f(brb.G8);
                                    wqbVar.f(brb.i6);
                                    w03 = wqbVar.f(brb.Ji);
                                    w04 = wqbVar.f(brb.Fi);
                                    w05 = wqbVar.f(brb.Hi);
                                } else {
                                    w0 = brb.w0(null, i, false);
                                    w02 = brb.w0(null, brb.h5, false);
                                    brb.w0(null, brb.Aj, false);
                                    brb.w0(null, brb.Ej, false);
                                    brb.w0(null, brb.E8, false);
                                    brb.w0(null, brb.G8, false);
                                    brb.w0(null, brb.i6, false);
                                    w03 = brb.w0(null, brb.Ji, false);
                                    w04 = brb.w0(null, brb.Fi, false);
                                    w05 = brb.w0(null, brb.Hi, false);
                                }
                                int i2 = w04;
                                int i3 = w05;
                                int i4 = w02;
                                int i5 = w03;
                                jcd jcdVar = new jcd(context, wqbVar);
                                Object obj = jcdVar.b;
                                ((my0) obj).w0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                qj qjVar = new qj(context, wqbVar, iArr);
                                qjVar.setMinValue(0);
                                qjVar.setMaxValue(16);
                                qjVar.setTextColor(w0);
                                qjVar.setValue(0);
                                byte b = 0;
                                qjVar.setFormatter(new ph(iArr, b));
                                rj rjVar = new rj(context, qjVar, b);
                                boolean z = true;
                                rjVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                rjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(nd6.M0(2131753838, null));
                                textView.setTextColor(w0);
                                ht2.t(textView, 1, 20.0f);
                                frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                rjVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                sj sjVar = new sj(context, z, z, false, (byte) 0);
                                linearLayout.addView(qjVar, dve.l(1.0f, 0, op7.s4));
                                sjVar.setPadding(0, 0, 0, 0);
                                sjVar.setGravity(17);
                                sjVar.setTextColor(i5);
                                sjVar.setTextSize(hm.L(14.0f));
                                sjVar.setTypeface(hm.o());
                                int L = hm.L(8.0f);
                                sjVar.setBackgroundDrawable(brb.i0(L, L, L, L, i2, i3, i3));
                                rjVar.addView(sjVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                sjVar.setText(nd6.M0(2131751367, null));
                                qjVar.setOnValueChangedListener(new m0(sjVar, (byte) 17));
                                sjVar.setOnClickListener(new ch((Object) iArr, (Object) qjVar, (Object) hkVar, (Object) jcdVar, (byte) 1));
                                my0 my0Var = (my0) obj;
                                my0Var.O = rjVar;
                                my0Var.show();
                                my0Var.t0(i4);
                                my0Var.K(i4);
                            }

                            public static void k0(Context context, wqb wqbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject c2 = ye7.t1(i).c2(j);
                                LinearLayout j2 = mk9.j(context, 1);
                                j2.addView(new swa(context, starGift, c2), dve.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                asb.X(textView, brb.j5, wqbVar);
                                textView.setTextSize(1, 16.0f);
                                mk9.r(null, null, 2131749333, new Object[]{fh3.G(null, null, c2)}, textView);
                                j2.addView(textView, dve.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                                alertDialog$Builder.n(j2);
                                alertDialog$Builder.j(nd6.M0(2131749334, null), new te(runnable, (byte) 1));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.o();
                            }

                            public static jcd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, rfc rfcVar, Runnable runnable, boolean z, boolean z2, wqb wqbVar) {
                                if (context == null) {
                                    return null;
                                }
                                jcd jcdVar = new jcd(context, wqbVar);
                                Object obj = jcdVar.b;
                                byte b = 0;
                                ((my0) obj).w0 = false;
                                ns7 ns7Var = new ns7(context, wqbVar);
                                ns7Var.setTextOffset(hm.L(10.0f));
                                ns7Var.setItemCount(5);
                                ns7 ns7Var2 = new ns7(context, wqbVar);
                                ns7Var2.setItemCount(5);
                                ns7Var2.setTextOffset(-hm.L(10.0f));
                                ns7 ns7Var3 = new ns7(context, wqbVar);
                                ns7Var3.setItemCount(5);
                                ns7Var3.setTextOffset(-hm.L(24.0f));
                                ij ijVar = new ij(context, ns7Var, ns7Var2, ns7Var3);
                                ijVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ijVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
                                frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ijVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                xe xeVar = new xe(ns7Var3, i5, ns7Var, ns7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                jj jjVar = new jj(context);
                                linearLayout.addView(ns7Var, dve.l(0.25f, 0, op7.s4));
                                ns7Var.setMinValue(1);
                                ns7Var.setMaxValue(31);
                                ns7Var.setWrapSelectorWheel(false);
                                ns7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(xeVar, (byte) 11);
                                ns7Var.setOnScrollListener(m0Var);
                                ns7Var2.setMinValue(0);
                                ns7Var2.setMaxValue(11);
                                ns7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ns7Var2, dve.l(0.5f, 0, op7.s4));
                                ns7Var2.setFormatter(new e((byte) 17));
                                ns7Var2.setOnScrollListener(m0Var);
                                ns7Var3.setMinValue(i);
                                ns7Var3.setMaxValue(i5);
                                ns7Var3.setWrapSelectorWheel(false);
                                ns7Var3.setFormatter(new ye(i5, b));
                                linearLayout.addView(ns7Var3, dve.l(0.25f, 0, op7.s4));
                                ns7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    ns7Var.setValue(tL_birthday.day);
                                    ns7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        ns7Var3.setValue(tL_birthday.year);
                                    } else {
                                        ns7Var3.setValue(i5);
                                    }
                                } else {
                                    ns7Var.setValue(calendar.get(5));
                                    ns7Var2.setValue(calendar.get(2));
                                    ns7Var3.setValue(i5);
                                }
                                xeVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    n86 n86Var = new n86(context, null);
                                    n86Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                                    n86Var.setTextSize(1, 13.0f);
                                    asb.X(n86Var, brb.q5, wqbVar);
                                    asb.G(n86Var, brb.Xc, wqbVar);
                                    n86Var.setGravity(17);
                                    frameLayout2.addView(n86Var, dve.e(-2, -2, 17));
                                    ijVar.addView(frameLayout2, dve.o(-1, -2));
                                    int i6 = aec.t0;
                                    ze zeVar = new ze(i6, n86Var, b);
                                    zeVar.run();
                                    op7.f(i6).h(frameLayout2, op7.k0, new zf2(zeVar, (byte) 3));
                                    rw2.r(i6).D(false);
                                }
                                if (z) {
                                    c61 c61Var = new c61(wqbVar, context, false);
                                    c61Var.i(nd6.M0(2131751603, null), false, true);
                                    c61Var.setOnClickListener(new af(ns7Var3, i5, xeVar, b));
                                    ijVar.addView(c61Var, dve.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                jjVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                jjVar.setGravity(17);
                                asb.X(jjVar, brb.Ji, wqbVar);
                                jjVar.setTextSize(1, 14.0f);
                                jjVar.setTypeface(hm.o());
                                jjVar.setText(str2);
                                int L = hm.L(24.0f);
                                int i7 = brb.Fi;
                                int v0 = brb.v0(i7, wqbVar);
                                int i8 = brb.Hi;
                                int v02 = brb.v0(i8, wqbVar);
                                hg0 i0 = brb.i0(L, L, L, L, v0, v02, v02);
                                wrb M = asb.M(i7);
                                wrb M2 = asb.M(i8);
                                jjVar.setBackground(i0);
                                asb.j(jjVar, i0, M, M2, wqbVar);
                                s1f.b(jjVar, 0.02f, 1.2f);
                                ijVar.addView(jjVar, dve.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                jjVar.setOnClickListener(new bf(ns7Var, ns7Var2, ns7Var3, i5, jcdVar, rfcVar));
                                if (z2) {
                                    c61 c61Var2 = new c61(wqbVar, context, false);
                                    c61Var2.i(nd6.M0(2131753676, null), false, true);
                                    c61Var2.f();
                                    c61Var2.setOnClickListener(new t(jcdVar, rfcVar, (byte) 12));
                                    ijVar.addView(c61Var2, dve.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((my0) obj).O = ijVar;
                                return jcdVar;
                            }

                            public static void l0(Context context, wqb wqbVar, String str, boolean z, final kfc kfcVar) {
                                if (hm.C1(context)) {
                                    final byte b = 1;
                                    final ie[] ieVarArr = new ie[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                                    String M0 = nd6.M0(2131747474, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = brb.j5;
                                    asb.X(textView, i, wqbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(hm.L(14.0f), hm.L(12.0f), hm.L(14.0f), hm.L(12.0f));
                                    ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i, wqbVar)));
                                    wrb K = asb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    asb.j(textView, b0, K, null, wqbVar);
                                    final ai2 ai2Var = new ai2(1, wqbVar, context);
                                    ai2Var.setMultiline(true);
                                    ai2Var.getTextView().getLayoutParams().width = -1;
                                    ai2Var.getTextView().setSingleLine(false);
                                    ai2Var.getTextView().setMaxLines(3);
                                    ai2Var.getTextView().setTextSize(1, 16.0f);
                                    ai2Var.e(nd6.M0(z ? 2131752826 : 2131752825, null), "", false, false, false);
                                    ai2Var.setOnClickListener(new qe(ai2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, dve.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(ai2Var, dve.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
                                    alertDialog$Builder.j(nd6.M0(2131747512, null), new fe() { // from class: re
                                        @Override // fe
                                        public final void v(ie ieVar2, int i2) {
                                            byte b3 = b2;
                                            ie[] ieVarArr2 = ieVarArr;
                                            ai2 ai2Var2 = ai2Var;
                                            kfc kfcVar2 = kfcVar;
                                            switch (b3) {
                                                case 0:
                                                    kfcVar2.a(Boolean.TRUE, Boolean.valueOf(ai2Var2.b()));
                                                    ie ieVar3 = ieVarArr2[0];
                                                    if (ieVar3 != null) {
                                                        ieVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kfcVar2.a(Boolean.FALSE, Boolean.valueOf(ai2Var2.b()));
                                                    ie ieVar4 = ieVarArr2[0];
                                                    if (ieVar4 != null) {
                                                        ieVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), new fe() { // from class: re
                                        @Override // fe
                                        public final void v(ie ieVar2, int i2) {
                                            byte b3 = b;
                                            ie[] ieVarArr2 = ieVarArr;
                                            ai2 ai2Var2 = ai2Var;
                                            kfc kfcVar2 = kfcVar;
                                            switch (b3) {
                                                case 0:
                                                    kfcVar2.a(Boolean.TRUE, Boolean.valueOf(ai2Var2.b()));
                                                    ie ieVar3 = ieVarArr2[0];
                                                    if (ieVar3 != null) {
                                                        ieVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kfcVar2.a(Boolean.FALSE, Boolean.valueOf(ai2Var2.b()));
                                                    ie ieVar4 = ieVarArr2[0];
                                                    if (ieVar4 != null) {
                                                        ieVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    ieVarArr[0] = alertDialog$Builder.o();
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
                            /* JADX WARN: Type inference failed for: r8v8, types: [fe, java.lang.String, wqb] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                ai2[] ai2VarArr;
                                ai2 ai2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                ai2[] ai2VarArr2 = new ai2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                dk dkVar = new dk(context, null);
                                op7.i(dkVar);
                                asb.X(dkVar, brb.j5, null);
                                asb.G(dkVar, brb.Xc, null);
                                dkVar.setTextSize(1, 16.0f);
                                dkVar.setGravity((nd6.a0 ? 5 : 3) | 48);
                                ek ekVar = new ek(context, ai2VarArr2);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.H = (byte) 6;
                                alertDialog$Builder.n(ekVar);
                                rc0 rc0Var = new rc0((wqb) null);
                                rc0Var.s(hm.L(18.0f));
                                df0 df0Var = new df0(context);
                                df0Var.setRoundRadius(hm.L(20.0f));
                                ekVar.addView(df0Var, dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                yoa yoaVar = new yoa(context);
                                asb.W(yoaVar, brb.E8, null);
                                yoaVar.setTextSize(20);
                                yoaVar.setTypeface(hm.o());
                                yoaVar.setGravity((nd6.a0 ? 5 : 3) | 16);
                                yoaVar.setEllipsizeByGradient(true);
                                yoaVar.l(user.first_name, false);
                                if (user.scam) {
                                    yoaVar.i(brb.f1);
                                } else if (user.fake) {
                                    yoaVar.i(brb.g1);
                                } else if (user.verified) {
                                    Drawable e = b10.e(context, R.drawable.verified_area);
                                    int i = brb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    asb.x(yoaVar, e, i, null, mode);
                                    Drawable e2 = b10.e(context, R.drawable.verified_check);
                                    ai2VarArr = ai2VarArr2;
                                    asb.x(yoaVar, e2, brb.A9, null, mode);
                                    yoaVar.i(new go2(e, e2));
                                    TextView textView = new TextView(context);
                                    asb.X(textView, brb.m5, null);
                                    byte b = 1;
                                    um8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!nd6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new se(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(nd6.M0(2131748057, null).concat("  "));
                                    do2 do2Var = new do2(R.drawable.attach_arrow_right, 0);
                                    do2Var.n = 1;
                                    do2Var.c(hm.L(10.0f));
                                    valueOf.setSpan(do2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = nd6.a0;
                                    ekVar.addView(yoaVar, dve.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = nd6.a0;
                                    ekVar.addView(textView, dve.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    ekVar.addView(dkVar, dve.d(-2, -2.0f, (!nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    ai2Var = new ai2(1, eVar.getResourceProvider(), context);
                                    ai2VarArr[0] = ai2Var;
                                    if (!ai2Var.I) {
                                        tf1 tf1Var = ai2Var.c;
                                        tf1Var.setLines(3);
                                        tf1Var.setMaxLines(3);
                                        tf1Var.setSingleLine(false);
                                    }
                                    ai2VarArr[0].setBackgroundDrawable(brb.L0(false));
                                    ai2VarArr[0].e(hm.S2(nd6.a0(null, null, 2131747475, nec.r(user))), "", true, false, false);
                                    ai2VarArr[0].setPadding(!nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, !nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                    ai2VarArr[0].c(true, false);
                                    ekVar.addView(ai2VarArr[0], dve.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    ai2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                    if (nec.B(user)) {
                                        r8 = 0;
                                        rc0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        rc0Var.q(user);
                                        df0Var.g(user, rc0Var);
                                    } else {
                                        rc0Var.p = 0.8f;
                                        rc0Var.f(12);
                                        r8 = 0;
                                        df0Var.n(null, null, rc0Var, user);
                                    }
                                    alertDialog$Builder.j(nd6.M0(2131744540, r8), new te(runnable, (byte) 2));
                                    alertDialog$Builder.g(nd6.M0(2131752538, r8), r8);
                                    eVar.showDialog(ieVar);
                                    dkVar.setText(hm.N2(nd6.M0(2131752845, r8), -1, 0, new ve(ieVar, context, (byte) 1), r8));
                                }
                                ai2VarArr = ai2VarArr2;
                                TextView textView2 = new TextView(context);
                                asb.X(textView2, brb.m5, null);
                                byte b2 = 1;
                                um8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!nd6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new se(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(nd6.M0(2131748057, null).concat("  "));
                                do2 do2Var2 = new do2(R.drawable.attach_arrow_right, 0);
                                do2Var2.n = 1;
                                do2Var2.c(hm.L(10.0f));
                                valueOf2.setSpan(do2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = nd6.a0;
                                ekVar.addView(yoaVar, dve.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = nd6.a0;
                                ekVar.addView(textView2, dve.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                ekVar.addView(dkVar, dve.d(-2, -2.0f, (!nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                ai2Var = new ai2(1, eVar.getResourceProvider(), context);
                                ai2VarArr[0] = ai2Var;
                                if (!ai2Var.I) {
                                }
                                ai2VarArr[0].setBackgroundDrawable(brb.L0(false));
                                ai2VarArr[0].e(hm.S2(nd6.a0(null, null, 2131747475, nec.r(user))), "", true, false, false);
                                ai2VarArr[0].setPadding(!nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, !nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                ai2VarArr[0].c(true, false);
                                ekVar.addView(ai2VarArr[0], dve.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                ai2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 9));
                                if (nec.B(user)) {
                                }
                                alertDialog$Builder.j(nd6.M0(2131744540, r8), new te(runnable, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, r8), r8);
                                eVar.showDialog(ieVar);
                                dkVar.setText(hm.N2(nd6.M0(2131752845, r8), -1, 0, new ve(ieVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, l11 l11Var, TLRPC.WebPage webPage, wqb wqbVar) {
                                if (hm.C1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (m11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        m11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), l11Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = m11.d(str, z);
                                    xf2 xf2Var = new xf2(context, str, j, z2, l11Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                                    String M0 = nd6.M0(2131747474, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = brb.j5;
                                    asb.X(textView, i, wqbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(hm.L(14.0f), hm.L(12.0f), hm.L(14.0f), hm.L(12.0f));
                                    ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i, wqbVar)));
                                    wrb K = asb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    asb.j(textView, b0, K, null, wqbVar);
                                    LinearLayout j2 = mk9.j(context, 1);
                                    j2.addView(textView, dve.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i2 = g1d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        g1d g1dVar = new g1d(context, wqbVar);
                                        g1dVar.setWebPage(webPage);
                                        j2.addView(g1dVar, dve.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(j2);
                                    ieVar.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
                                    alertDialog$Builder.j(nd6.M0(2131747512, null), new m0(xf2Var, (byte) 18));
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [fe, java.lang.String, wqb] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                zj zjVar = new zj(context, null);
                                op7.i(zjVar);
                                asb.X(zjVar, brb.j5, null);
                                asb.G(zjVar, brb.Xc, null);
                                zjVar.setTextSize(1, 16.0f);
                                zjVar.setGravity((nd6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                rc0 rc0Var = new rc0((wqb) null);
                                rc0Var.s(hm.L(18.0f));
                                df0 df0Var = new df0(context);
                                df0Var.setRoundRadius(hm.L(20.0f));
                                frameLayout.addView(df0Var, dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                yoa yoaVar = new yoa(context);
                                asb.W(yoaVar, brb.E8, null);
                                yoaVar.setTextSize(20);
                                yoaVar.setTypeface(hm.o());
                                yoaVar.setGravity((nd6.a0 ? 5 : 3) | 16);
                                yoaVar.setEllipsizeByGradient(true);
                                yoaVar.l(user.first_name, false);
                                if (user.scam) {
                                    yoaVar.i(brb.f1);
                                } else if (user.fake) {
                                    yoaVar.i(brb.g1);
                                } else if (user.verified) {
                                    Drawable e = b10.e(context, R.drawable.verified_area);
                                    int i = brb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    asb.x(yoaVar, e, i, null, mode);
                                    Drawable e2 = b10.e(context, R.drawable.verified_check);
                                    asb.x(yoaVar, e2, brb.A9, null, mode);
                                    yoaVar.i(new go2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                asb.X(textView, brb.m5, null);
                                um8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new se(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(nd6.M0(2131748057, null).concat("  "));
                                do2 do2Var = new do2(R.drawable.attach_arrow_right, 0);
                                do2Var.n = 1;
                                do2Var.c(hm.L(10.0f));
                                valueOf.setSpan(do2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = nd6.a0;
                                frameLayout.addView(yoaVar, dve.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = nd6.a0;
                                frameLayout.addView(textView, dve.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(zjVar, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (nec.B(user)) {
                                    rc0Var.p = 0.8f;
                                    rc0Var.f(12);
                                    r5 = 0;
                                    df0Var.n(null, null, rc0Var, user);
                                } else {
                                    r5 = 0;
                                    rc0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    rc0Var.q(user);
                                    df0Var.g(user, rc0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(nd6.M0(2131744540, r5), new te(runnable, b));
                                alertDialog$Builder.g(nd6.M0(2131752538, r5), r5);
                                eVar.showDialog(ieVar, false, new ue(runnable2, b));
                                zjVar.setText(hm.N2(nd6.M0(2131752845, r5), -1, 0, new ve(ieVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static jcd o(Activity activity, hh7 hh7Var, wqb wqbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                jcd jcdVar = new jcd(activity, wqbVar);
                                Object obj = jcdVar.b;
                                ((my0) obj).w0 = false;
                                ns7 ns7Var = new ns7(activity, wqbVar);
                                ns7Var.setTextOffset(hm.L(10.0f));
                                ns7Var.setItemCount(5);
                                ns7 ns7Var2 = new ns7(activity, wqbVar);
                                ns7Var2.setItemCount(5);
                                ns7Var2.setTextOffset(-hm.L(10.0f));
                                ns7 ns7Var3 = new ns7(activity, wqbVar);
                                ns7Var3.setItemCount(5);
                                ns7Var3.setTextOffset(-hm.L(24.0f));
                                aj ajVar = new aj(activity, ns7Var, ns7Var2, ns7Var3, (byte) 6);
                                ajVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                ajVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(nd6.M0(2131752065, null));
                                te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
                                frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                xb xbVar = new xb(activity, (byte) 7);
                                linearLayout.addView(ns7Var, dve.l(0.25f, 0, op7.s4));
                                ns7Var.setMinValue(1);
                                ns7Var.setMaxValue(31);
                                ns7Var.setWrapSelectorWheel(false);
                                ns7Var.setFormatter(new bh((byte) 11));
                                rg rgVar = new rg(ns7Var, ns7Var2, ns7Var3, (byte) 2);
                                ns7Var.setOnValueChangedListener(rgVar);
                                ns7Var2.setMinValue(0);
                                ns7Var2.setMaxValue(11);
                                ns7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ns7Var2, dve.l(0.5f, 0, op7.s4));
                                ns7Var2.setFormatter(new bh((byte) 12));
                                ns7Var2.setOnValueChangedListener(rgVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                ns7Var3.setMinValue(i);
                                ns7Var3.setMaxValue(i2);
                                ns7Var3.setWrapSelectorWheel(false);
                                ns7Var3.setFormatter(new bh((byte) 13));
                                linearLayout.addView(ns7Var3, dve.l(0.25f, 0, op7.s4));
                                ns7Var3.setOnValueChangedListener(rgVar);
                                ns7Var.setValue(31);
                                ns7Var2.setValue(12);
                                ns7Var3.setValue(i2);
                                b(ns7Var, ns7Var2, ns7Var3);
                                xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                xbVar.setGravity(17);
                                asb.X(xbVar, brb.Ji, wqbVar);
                                xbVar.setTextSize(1, 14.0f);
                                xbVar.setTypeface(hm.o());
                                xbVar.setText(nd6.M0(2131748787, null));
                                int L = hm.L(8.0f);
                                int i3 = brb.Fi;
                                int v0 = brb.v0(i3, wqbVar);
                                int i4 = brb.Hi;
                                int v02 = brb.v0(i4, wqbVar);
                                hg0 i0 = brb.i0(L, L, L, L, v0, v02, v02);
                                wrb M = asb.M(i3);
                                wrb M2 = asb.M(i4);
                                xbVar.setBackground(i0);
                                asb.j(xbVar, i0, M, M2, wqbVar);
                                ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                xbVar.setOnClickListener(new xg(ns7Var, ns7Var2, ns7Var3, calendar, hh7Var, jcdVar, (byte) 2));
                                ((my0) obj).O = ajVar;
                                return jcdVar;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, l11 l11Var, TLRPC.WebPage webPage, wqb wqbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof zv1 ? ((zv1) eVar).x8 : 0L, l11Var, webPage, wqbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || nec.z(user) || aec.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = nd6.M0(2131743232, null);
                                    a0 = nd6.a0("VideoCallAlert", null, 2131743233, nec.r(user));
                                } else {
                                    M0 = nd6.M0(2131752580, null);
                                    a0 = nd6.a0("CallAlert", null, 2131752581, nec.r(user));
                                }
                                vi viVar = new vi(parentActivity);
                                op7.i(viVar);
                                asb.X(viVar, brb.j5, null);
                                viVar.setTextSize(1, 16.0f);
                                viVar.setGravity((nd6.a0 ? 5 : 3) | 48);
                                viVar.setText(hm.S2(a0));
                                rc0 rc0Var = new rc0((wqb) null);
                                rc0Var.s(hm.L(12.0f));
                                rc0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                rc0Var.q(user);
                                df0 df0Var = new df0(parentActivity);
                                df0Var.setRoundRadius(hm.L(20.0f));
                                df0Var.g(user, rc0Var);
                                frameLayout.addView(df0Var, dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                te4.w(textView, brb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = nd6.a0;
                                frameLayout.addView(textView, dve.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(viVar, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(nd6.M0(2131752583, null), new bi(eVar, user, z, b));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, wqb wqbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = ye7.t1(i).g3;
                                if ((i2 & 1) != 0) {
                                    b10.s(null, 2131748408, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    b10.s(null, 2131748410, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    b10.s(null, 2131748406, arrayList, 3, arrayList2);
                                }
                                arrayList.add(nd6.M0(2131748409, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
                                alertDialog$Builder.a.S = nd6.M0(2131748407, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    y49 y49Var = new y49(activity, wqbVar);
                                    y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                                    y49Var.setTag(Integer.valueOf(i3));
                                    a(y49Var, brb.g7, brb.E5, null);
                                    y49Var.b((CharSequence) arrayList.get(i3), rha.l0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = brb.i6;
                                    hg0 f0 = brb.f0(brb.w0(null, i4, false), 2, -1);
                                    wrb M = asb.M(i4);
                                    y49Var.setBackground(f0);
                                    asb.j(y49Var, f0, null, M, null);
                                    linearLayout.addView(y49Var);
                                    y49Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                }
                                ie o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (de2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new ai2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(brb.L0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(nd6.M0(2131751457, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (nd6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = hm.L(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (nd6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = hm.L(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], dve.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new df(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = hm.L(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = hm.L(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(nd6.a0("DeleteMessagesOptionAlso", null, 2131751458, nec.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (de2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, fh7 fh7Var, wqb wqbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, parentActivity);
                                long e = aec.h(currentAccount).e();
                                ai2[] ai2VarArr = new ai2[1];
                                ti tiVar = new ti(parentActivity);
                                op7.i(tiVar);
                                asb.X(tiVar, brb.j5, null);
                                tiVar.setTextSize(1, 16.0f);
                                tiVar.setGravity((nd6.a0 ? 5 : 3) | 48);
                                ui uiVar = new ui(parentActivity, ai2VarArr);
                                alertDialog$Builder.n(uiVar);
                                TextView textView = new TextView(parentActivity);
                                te4.w(textView, brb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                uiVar.addView(textView, dve.d(-1, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                uiVar.addView(tiVar, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(nd6.a0("ClearHistory", null, 2131752022, new Object[0]));
                                    if (user != null) {
                                        tiVar.setText(hm.S2(nd6.a0("AreYouSureClearHistoryWithUser", null, 2131754068, nec.r(user))));
                                    } else if (z) {
                                        if (de2.V(chat)) {
                                            tiVar.setText(hm.S2(nd6.a0("AreYouSureClearHistoryWithChannel", null, 2131754071, chat.title)));
                                            z2 = false;
                                        } else {
                                            tiVar.setText(hm.S2(nd6.a0("AreYouSureClearHistoryWithChat", null, 2131754070, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        tiVar.setText(nd6.M0(2131754073, null));
                                    } else {
                                        tiVar.setText(nd6.M0(2131754075, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(nd6.G(i, "DeleteDays", new Object[0]));
                                    tiVar.setText(nd6.M0(2131751468, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && de2.t0(chat)) {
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
                                        if (!de2.t0(chat)) {
                                            if (!de2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = nd6.M0(2131751531, null);
                                if (chat != null && z && de2.t0(chat) && !de2.V(chat)) {
                                    M0 = nd6.M0(2131752024, null);
                                }
                                alertDialog$Builder.j(M0, new o(fh7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                ie ieVar = alertDialog$Builder.a;
                                eVar.showDialog(ieVar);
                                TextView textView2 = (TextView) ieVar.c(-1);
                                if (textView2 != null) {
                                    asb.X(textView2, brb.q7, null);
                                }
                            }

                            public static void q0(int i, wqb wqbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, eVar.getParentActivity());
                                String M0 = nd6.M0(2131743539, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                if (i == 1) {
                                    ieVar.U = nd6.M0(2131751020, null);
                                } else if (i == 2) {
                                    ieVar.U = nd6.M0(2131751032, null);
                                } else if (i == 3) {
                                    ieVar.U = nd6.M0(2131751026, null);
                                } else if (i == 4) {
                                    ieVar.U = nd6.M0(2131751019, null);
                                } else if (i == 5) {
                                    ieVar.U = nd6.M0(2131751031, null);
                                } else if (i == 6) {
                                    ieVar.U = nd6.M0(2131751025, null);
                                } else if (i == 7) {
                                    ieVar.U = nd6.M0(2131751023, null);
                                } else if (i == 8) {
                                    ieVar.U = nd6.M0(2131751024, null);
                                } else if (i == 9) {
                                    ieVar.U = nd6.M0(2131751015, null);
                                } else if (i == 10) {
                                    ieVar.U = nd6.M0(2131751027, null);
                                } else if (i == 11) {
                                    ieVar.U = nd6.M0(2131751016, null);
                                } else if (i == 12) {
                                    ieVar.U = nd6.M0(2131751028, null);
                                } else if (i == 13) {
                                    ieVar.U = nd6.M0(2131751013, null);
                                } else if (i == 14) {
                                    ieVar.U = nd6.M0(2131751014, null);
                                } else if (i == 15) {
                                    ieVar.U = nd6.M0(2131751021, null);
                                } else if (i == 16) {
                                    ieVar.U = nd6.M0(2131751022, null);
                                } else if (i == 17) {
                                    ieVar.U = nd6.M0(2131751033, null);
                                } else if (i == 18) {
                                    ieVar.U = nd6.M0(2131751034, null);
                                } else if (i == 19) {
                                    ieVar.U = nd6.M0(2131751029, null);
                                } else if (i == 20) {
                                    ieVar.U = nd6.M0(2131751030, null);
                                } else if (i == 21) {
                                    ieVar.U = nd6.M0(2131751017, null);
                                } else if (i == 22) {
                                    ieVar.U = nd6.M0(2131751018, null);
                                }
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                eVar.showDialog(ieVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, fh7 fh7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, fh7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static ie r0(e eVar, String str, String str2, wqb wqbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                ie ieVar = L(eVar.getParentActivity(), str, str2, null, null, wqbVar).a;
                                eVar.showDialog(ieVar);
                                return ieVar;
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
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final fh7 fh7Var, final wqb wqbVar) {
                                long j;
                                boolean z7;
                                rc0 rc0Var;
                                TLRPC.Chat chat2;
                                ai2[] ai2VarArr;
                                pi piVar;
                                ArrayList arrayList;
                                ie ieVar;
                                rc0 rc0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                rc0 rc0Var3;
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
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, parentActivity);
                                long e = aec.h(currentAccount).e();
                                ai2[] ai2VarArr2 = new ai2[1];
                                pi piVar2 = new pi(parentActivity);
                                op7.i(piVar2);
                                asb.X(piVar2, brb.j5, null);
                                piVar2.setTextSize(1, 16.0f);
                                piVar2.setGravity((nd6.a0 ? 5 : 3) | 48);
                                if (!z6 && de2.T(chat) && de2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                qi qiVar = new qi(parentActivity, ai2VarArr2);
                                ie ieVar2 = alertDialog$Builder.a;
                                ieVar2.H = (byte) 6;
                                alertDialog$Builder.n(qiVar);
                                rc0 rc0Var4 = new rc0((wqb) null);
                                rc0Var4.s(hm.L(18.0f));
                                df0 df0Var = new df0(parentActivity);
                                df0Var.setRoundRadius(hm.L(15.0f));
                                qiVar.addView(df0Var, dve.d(30, 30.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                jo joVar = new jo(parentActivity, false, false, false);
                                asb.U(joVar, brb.E8, null);
                                joVar.setTextSize(hm.L(20.0f));
                                joVar.setTypeface(hm.o());
                                joVar.setGravity((nd6.a0 ? 5 : 3) | 16);
                                joVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        joVar.setText(nd6.M0(2131752021, null));
                                    } else {
                                        joVar.setText(nd6.M0(2131752022, null));
                                    }
                                } else if (chat == null) {
                                    joVar.setText(nd6.M0(2131751486, null));
                                } else if (de2.Y(chat)) {
                                    joVar.setText(nd6.M0(2131751867, null));
                                } else if (!de2.T(chat)) {
                                    joVar.setText(nd6.M0(2131748713, null));
                                } else if (chat.monoforum) {
                                    joVar.setText(nd6.M0(2131748717, null));
                                } else if (chat.megagroup) {
                                    joVar.setText(nd6.M0(2131748713, null));
                                } else {
                                    joVar.setText(nd6.M0(2131748726, null));
                                }
                                boolean z12 = nd6.a0;
                                qiVar.addView(joVar, dve.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                qiVar.addView(piVar2, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (de2.p0(chat)) {
                                    rc0Var = rc0Var4;
                                    chat2 = eVar.getMessagesController().v1(chat.id);
                                } else {
                                    rc0Var = rc0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && ye7.t1(currentAccount).V2) && (user != null ? ye7.t1(currentAccount).U2 : ye7.t1(currentAccount).T2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    ai2VarArr = ai2VarArr2;
                                    piVar = piVar2;
                                    arrayList = (ArrayList) ye7.t1(currentAccount).S.f(user.id);
                                } else {
                                    ai2VarArr = ai2VarArr2;
                                    piVar = piVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((s67) arrayList.get(0)).k == null || (!(((s67) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((s67) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        rc0Var2 = rc0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            ai2 ai2Var = new ai2(1, wqbVar, parentActivity);
                                            ai2VarArr[0] = ai2Var;
                                            ai2Var.setBackground(brb.L0(false));
                                            ai2VarArr[0].e(nd6.M0(2131753655, null), "", false, false, false);
                                            ieVar = ieVar2;
                                            ai2VarArr[0].setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), hm.L(10.0f), nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), hm.L(10.0f));
                                            ai2 ai2Var2 = ai2VarArr[0];
                                            zArr[0] = true;
                                            ai2Var2.c(true, false);
                                            ai2VarArr[0].setMultiline(true);
                                            qiVar.addView(ai2VarArr[0], dve.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ai2VarArr[0].setOnClickListener(new df(zArr, (byte) 1));
                                            rc0Var3 = rc0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                rc0 rc0Var5 = rc0Var3;
                                                if (nec.B(user)) {
                                                    rc0Var5.p = 0.6f;
                                                    rc0Var5.f(12);
                                                    df0Var.n(null, null, rc0Var5, user);
                                                } else if (user.id == j) {
                                                    rc0Var5.p = 0.6f;
                                                    rc0Var5.f(1);
                                                    df0Var.n(null, null, rc0Var5, user);
                                                } else {
                                                    rc0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    rc0Var5.q(user);
                                                    df0Var.g(user, rc0Var5);
                                                }
                                            } else {
                                                rc0 rc0Var6 = rc0Var3;
                                                eVar.getCurrentAccount();
                                                rc0Var6.p(chat2 != null ? chat2 : chat);
                                                df0Var.g(chat2 != null ? chat2 : chat, rc0Var6);
                                            }
                                            if (z2) {
                                                pi piVar3 = piVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            piVar3.setText(hm.S2(nd6.a0(null, null, 2131754048, nec.r(user))));
                                                        } else if (user.id == j) {
                                                            piVar3.setText(hm.S2(nd6.M0(2131754051, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            piVar3.setText(hm.S2(nd6.a0(null, null, 2131754047, nec.r(user))));
                                                        } else {
                                                            str = null;
                                                            piVar3.setText(hm.S2(nd6.a0(null, null, 2131754049, nec.r(user))));
                                                        }
                                                    } else if (de2.T(chat)) {
                                                        String a0 = chat2 != null ? nd6.a0(null, null, 2131748068, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            piVar3.setText(hm.S2(nd6.a0(null, null, 2131748365, a0)));
                                                        } else {
                                                            piVar3.setText(hm.S2(nd6.a0(null, null, 2131752329, a0)));
                                                        }
                                                    } else {
                                                        piVar3.setText(hm.S2(nd6.a0(null, null, 2131754065, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? nd6.a0(null, null, 2131748068, chat2.title) : chat.title;
                                                    if (!de2.T(chat) || (chat.megagroup && !de2.t0(chat))) {
                                                        str = null;
                                                        piVar3.setText(hm.S2(nd6.a0(null, null, 2131754070, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        piVar3.setText(nd6.M0(2131754073, null));
                                                    } else {
                                                        str = null;
                                                        piVar3.setText(nd6.M0(2131754075, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    piVar3.setText(hm.S2(nd6.a0(null, null, 2131754069, nec.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        piVar3.setText(hm.S2(nd6.M0(2131754072, null)));
                                                    } else {
                                                        piVar3.setText(hm.S2(nd6.a0(null, null, 2131754068, nec.r(user))));
                                                    }
                                                }
                                            } else if (nec.D(user)) {
                                                str = null;
                                                piVar.setText(hm.S2(nd6.M0(2131751514, null)));
                                            } else {
                                                pi piVar4 = piVar;
                                                str = null;
                                                if (chat == null || !de2.V(chat)) {
                                                    piVar4.setText(hm.S2(nd6.M0(2131751518, null)));
                                                    str = null;
                                                } else {
                                                    piVar4.setText(hm.S2(nd6.M0(2131751517, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = nd6.M0(2131751523, str);
                                            } else if (z) {
                                                M0 = z11 ? nd6.M0(2131752021, str) : nd6.M0(2131752023, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = nd6.M0(de2.V(chat) ? 2131752364 : 2131751463, str);
                                            } else {
                                                M0 = de2.T(chat) ? chat.monoforum ? nd6.M0(2131748717, str) : chat.megagroup ? nd6.M0(2131748712, str) : nd6.M0(2131748724, str) : nd6.M0(2131751486, str);
                                            }
                                            ie ieVar3 = ieVar;
                                            alertDialog$Builder.j(M0, new fe() { // from class: mh
                                                @Override // fe
                                                public final void v(ie ieVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final fh7 fh7Var2 = fh7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = nec.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final wqb wqbVar2 = wqbVar;
                                                        if (D) {
                                                            jk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fh7Var2, wqbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            nh7 a03 = nh7.a0(eVar2.getCurrentAccount());
                                                            a03.a.c(new og7(a03, user2.id, new hh7() { // from class: ff
                                                                @Override // hh7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    fh7 fh7Var3 = fh7Var2;
                                                                    if (i2 < 50) {
                                                                        fh7Var3.A(zArr3[0]);
                                                                    } else {
                                                                        jk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fh7Var3, wqbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (de2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final l11 g = alertDialog$Builder.a.g(-1, true, true);
                                                            g.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = ye7.j1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            lc lcVar = new lc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, lcVar, new kfc() { // from class: gf
                                                                @Override // kfc
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    l11.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    fh7 fh7Var3 = fh7Var2;
                                                                    if (user4 == null) {
                                                                        fh7Var3.A(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    uf ufVar = new uf(activity2, chat4, user4, i2, fh7Var3, wqbVar2, (byte) 0);
                                                                    vf vfVar = new vf(fh7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = aec.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = de2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    df0 df0Var2 = new df0(context);
                                                                    rc0 rc0Var7 = new rc0((wqb) null);
                                                                    rc0Var7.q(f3);
                                                                    df0Var2.setRoundRadius(hm.L(30.0f));
                                                                    df0Var2.g(f3, rc0Var7);
                                                                    frameLayout.addView(df0Var2, dve.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    asb.s(imageView, brb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, dve.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    ri riVar = new ri(context);
                                                                    rc0 rc0Var8 = new rc0((wqb) null);
                                                                    rc0Var8.q(user4);
                                                                    riVar.setRoundRadius(hm.L(30.0f));
                                                                    riVar.g(user4, rc0Var8);
                                                                    frameLayout.addView(riVar, dve.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    df0 df0Var3 = new df0(context);
                                                                    rc0 rc0Var9 = new rc0((wqb) null);
                                                                    rc0Var9.p(chat4);
                                                                    df0Var3.setRoundRadius(hm.L(12.0f));
                                                                    df0Var3.g(chat4, rc0Var9);
                                                                    frameLayout.addView(df0Var3, dve.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    ie ieVar5 = alertDialog$Builder2.a;
                                                                    ieVar5.P0 = -1.0f;
                                                                    ieVar5.W = frameLayout;
                                                                    ieVar5.S = nd6.M0(V ? 2131748722 : 2131748714, null);
                                                                    ieVar5.U = hm.S2(nd6.a0(null, null, V ? 2131748723 : 2131748715, nec.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(nd6.M0(2131754171, null), new m0(ufVar, (byte) 13));
                                                                    alertDialog$Builder2.h(nd6.M0(2131752538, null), null);
                                                                    alertDialog$Builder2.j(nd6.M0(V ? 2131748726 : 2131748712, null), new m0(vfVar, (byte) 14));
                                                                    ieVar5.show();
                                                                    View c = ieVar5.c(-1);
                                                                    if (c instanceof TextView) {
                                                                        asb.X((TextView) c, brb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        fh7Var2 = fh7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    fh7Var2.A(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                            eVar.showDialog(ieVar3);
                                            textView = (TextView) ieVar3.c(-1);
                                            if (textView == null) {
                                                asb.X(textView, brb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        ieVar = ieVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || nec.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                rc0Var3 = rc0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                ie ieVar32 = ieVar;
                                                alertDialog$Builder.j(M0, new fe() { // from class: mh
                                                    @Override // fe
                                                    public final void v(ie ieVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final fh7 fh7Var2 = fh7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = nec.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final wqb wqbVar2 = wqbVar;
                                                            if (D) {
                                                                jk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fh7Var2, wqbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                nh7 a03 = nh7.a0(eVar2.getCurrentAccount());
                                                                a03.a.c(new og7(a03, user2.id, new hh7() { // from class: ff
                                                                    @Override // hh7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        fh7 fh7Var3 = fh7Var2;
                                                                        if (i2 < 50) {
                                                                            fh7Var3.A(zArr3[0]);
                                                                        } else {
                                                                            jk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fh7Var3, wqbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (de2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final l11 g = alertDialog$Builder.a.g(-1, true, true);
                                                                g.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = ye7.j1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                lc lcVar = new lc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, lcVar, new kfc() { // from class: gf
                                                                    @Override // kfc
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        l11.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        fh7 fh7Var3 = fh7Var2;
                                                                        if (user4 == null) {
                                                                            fh7Var3.A(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        uf ufVar = new uf(activity2, chat4, user4, i2, fh7Var3, wqbVar2, (byte) 0);
                                                                        vf vfVar = new vf(fh7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = aec.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = de2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        df0 df0Var2 = new df0(context);
                                                                        rc0 rc0Var7 = new rc0((wqb) null);
                                                                        rc0Var7.q(f3);
                                                                        df0Var2.setRoundRadius(hm.L(30.0f));
                                                                        df0Var2.g(f3, rc0Var7);
                                                                        frameLayout.addView(df0Var2, dve.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        asb.s(imageView, brb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, dve.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        ri riVar = new ri(context);
                                                                        rc0 rc0Var8 = new rc0((wqb) null);
                                                                        rc0Var8.q(user4);
                                                                        riVar.setRoundRadius(hm.L(30.0f));
                                                                        riVar.g(user4, rc0Var8);
                                                                        frameLayout.addView(riVar, dve.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        df0 df0Var3 = new df0(context);
                                                                        rc0 rc0Var9 = new rc0((wqb) null);
                                                                        rc0Var9.p(chat4);
                                                                        df0Var3.setRoundRadius(hm.L(12.0f));
                                                                        df0Var3.g(chat4, rc0Var9);
                                                                        frameLayout.addView(df0Var3, dve.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        ie ieVar5 = alertDialog$Builder2.a;
                                                                        ieVar5.P0 = -1.0f;
                                                                        ieVar5.W = frameLayout;
                                                                        ieVar5.S = nd6.M0(V ? 2131748722 : 2131748714, null);
                                                                        ieVar5.U = hm.S2(nd6.a0(null, null, V ? 2131748723 : 2131748715, nec.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(nd6.M0(2131754171, null), new m0(ufVar, (byte) 13));
                                                                        alertDialog$Builder2.h(nd6.M0(2131752538, null), null);
                                                                        alertDialog$Builder2.j(nd6.M0(V ? 2131748726 : 2131748712, null), new m0(vfVar, (byte) 14));
                                                                        ieVar5.show();
                                                                        View c = ieVar5.c(-1);
                                                                        if (c instanceof TextView) {
                                                                            asb.X((TextView) c, brb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            fh7Var2 = fh7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        fh7Var2.A(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                                eVar.showDialog(ieVar32);
                                                textView = (TextView) ieVar32.c(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        ai2 ai2Var3 = new ai2(1, wqbVar, parentActivity);
                                        ai2VarArr[0] = ai2Var3;
                                        ai2Var3.setBackground(brb.L0(false));
                                        if (!z8) {
                                            if (!de2.T(chat) || chat.megagroup) {
                                                ai2VarArr[0].e(nd6.M0(2131751469, null), "", false, false, false);
                                            } else {
                                                ai2VarArr[0].e(nd6.M0(2131751490, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            ai2VarArr[0].e(nd6.a0(null, null, 2131752013, nec.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            ai2VarArr[0].e(nd6.a0(null, null, 2131751458, nec.k(user, true)), "", false, false, false);
                                        }
                                        ai2VarArr[0].setMultiline(z10);
                                        rc0Var3 = rc0Var2;
                                        ai2VarArr[0].setPadding(!nd6.a0 ? hm.L(16.0f) : hm.L(f2), hm.L(f), !nd6.a0 ? hm.L(f2) : hm.L(16.0f), hm.L(f));
                                        qiVar.addView(ai2VarArr[0], dve.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        lh lhVar = new lh(z8, chat, alertDialog$Builder, zArr);
                                        ai2VarArr[0].setOnClickListener(new t(zArr, lhVar, (byte) 15));
                                        if (z5) {
                                            ai2 ai2Var4 = ai2VarArr[0];
                                            zArr[0] = true;
                                            ai2Var4.c(true, false);
                                            lhVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        ie ieVar322 = ieVar;
                                        alertDialog$Builder.j(M0, new fe() { // from class: mh
                                            @Override // fe
                                            public final void v(ie ieVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final fh7 fh7Var2 = fh7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = nec.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final wqb wqbVar2 = wqbVar;
                                                    if (D) {
                                                        jk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fh7Var2, wqbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        nh7 a03 = nh7.a0(eVar2.getCurrentAccount());
                                                        a03.a.c(new og7(a03, user2.id, new hh7() { // from class: ff
                                                            @Override // hh7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                fh7 fh7Var3 = fh7Var2;
                                                                if (i2 < 50) {
                                                                    fh7Var3.A(zArr3[0]);
                                                                } else {
                                                                    jk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fh7Var3, wqbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (de2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final l11 g = alertDialog$Builder.a.g(-1, true, true);
                                                        g.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = ye7.j1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        lc lcVar = new lc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, lcVar, new kfc() { // from class: gf
                                                            @Override // kfc
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                l11.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                fh7 fh7Var3 = fh7Var2;
                                                                if (user4 == null) {
                                                                    fh7Var3.A(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                uf ufVar = new uf(activity2, chat4, user4, i2, fh7Var3, wqbVar2, (byte) 0);
                                                                vf vfVar = new vf(fh7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = aec.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = de2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                df0 df0Var2 = new df0(context);
                                                                rc0 rc0Var7 = new rc0((wqb) null);
                                                                rc0Var7.q(f3);
                                                                df0Var2.setRoundRadius(hm.L(30.0f));
                                                                df0Var2.g(f3, rc0Var7);
                                                                frameLayout.addView(df0Var2, dve.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                asb.s(imageView, brb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, dve.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                ri riVar = new ri(context);
                                                                rc0 rc0Var8 = new rc0((wqb) null);
                                                                rc0Var8.q(user4);
                                                                riVar.setRoundRadius(hm.L(30.0f));
                                                                riVar.g(user4, rc0Var8);
                                                                frameLayout.addView(riVar, dve.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                df0 df0Var3 = new df0(context);
                                                                rc0 rc0Var9 = new rc0((wqb) null);
                                                                rc0Var9.p(chat4);
                                                                df0Var3.setRoundRadius(hm.L(12.0f));
                                                                df0Var3.g(chat4, rc0Var9);
                                                                frameLayout.addView(df0Var3, dve.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                ie ieVar5 = alertDialog$Builder2.a;
                                                                ieVar5.P0 = -1.0f;
                                                                ieVar5.W = frameLayout;
                                                                ieVar5.S = nd6.M0(V ? 2131748722 : 2131748714, null);
                                                                ieVar5.U = hm.S2(nd6.a0(null, null, V ? 2131748723 : 2131748715, nec.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(nd6.M0(2131754171, null), new m0(ufVar, (byte) 13));
                                                                alertDialog$Builder2.h(nd6.M0(2131752538, null), null);
                                                                alertDialog$Builder2.j(nd6.M0(V ? 2131748726 : 2131748712, null), new m0(vfVar, (byte) 14));
                                                                ieVar5.show();
                                                                View c = ieVar5.c(-1);
                                                                if (c instanceof TextView) {
                                                                    asb.X((TextView) c, brb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    fh7Var2 = fh7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                fh7Var2.A(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                        eVar.showDialog(ieVar322);
                                        textView = (TextView) ieVar322.c(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        ieVar = ieVar2;
                                        rc0Var2 = rc0Var;
                                    }
                                } else {
                                    ieVar = ieVar2;
                                    rc0Var2 = rc0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                ai2 ai2Var32 = new ai2(1, wqbVar, parentActivity);
                                ai2VarArr[0] = ai2Var32;
                                ai2Var32.setBackground(brb.L0(false));
                                if (!z8) {
                                }
                                ai2VarArr[0].setMultiline(z10);
                                rc0Var3 = rc0Var2;
                                ai2VarArr[0].setPadding(!nd6.a0 ? hm.L(16.0f) : hm.L(f2), hm.L(f), !nd6.a0 ? hm.L(f2) : hm.L(16.0f), hm.L(f));
                                qiVar.addView(ai2VarArr[0], dve.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                lh lhVar2 = new lh(z8, chat, alertDialog$Builder, zArr);
                                ai2VarArr[0].setOnClickListener(new t(zArr, lhVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                ie ieVar3222 = ieVar;
                                alertDialog$Builder.j(M0, new fe() { // from class: mh
                                    @Override // fe
                                    public final void v(ie ieVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final fh7 fh7Var2 = fh7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = nec.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final wqb wqbVar2 = wqbVar;
                                            if (D) {
                                                jk.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, fh7Var2, wqbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                nh7 a03 = nh7.a0(eVar2.getCurrentAccount());
                                                a03.a.c(new og7(a03, user2.id, new hh7() { // from class: ff
                                                    @Override // hh7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        fh7 fh7Var3 = fh7Var2;
                                                        if (i2 < 50) {
                                                            fh7Var3.A(zArr3[0]);
                                                        } else {
                                                            jk.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, fh7Var3, wqbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (de2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final l11 g = alertDialog$Builder.a.g(-1, true, true);
                                                g.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = ye7.j1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                lc lcVar = new lc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, lcVar, new kfc() { // from class: gf
                                                    @Override // kfc
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        l11.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        fh7 fh7Var3 = fh7Var2;
                                                        if (user4 == null) {
                                                            fh7Var3.A(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        uf ufVar = new uf(activity2, chat4, user4, i2, fh7Var3, wqbVar2, (byte) 0);
                                                        vf vfVar = new vf(fh7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = aec.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = de2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        df0 df0Var2 = new df0(context);
                                                        rc0 rc0Var7 = new rc0((wqb) null);
                                                        rc0Var7.q(f3);
                                                        df0Var2.setRoundRadius(hm.L(30.0f));
                                                        df0Var2.g(f3, rc0Var7);
                                                        frameLayout.addView(df0Var2, dve.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        asb.s(imageView, brb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, dve.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        ri riVar = new ri(context);
                                                        rc0 rc0Var8 = new rc0((wqb) null);
                                                        rc0Var8.q(user4);
                                                        riVar.setRoundRadius(hm.L(30.0f));
                                                        riVar.g(user4, rc0Var8);
                                                        frameLayout.addView(riVar, dve.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        df0 df0Var3 = new df0(context);
                                                        rc0 rc0Var9 = new rc0((wqb) null);
                                                        rc0Var9.p(chat4);
                                                        df0Var3.setRoundRadius(hm.L(12.0f));
                                                        df0Var3.g(chat4, rc0Var9);
                                                        frameLayout.addView(df0Var3, dve.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        ie ieVar5 = alertDialog$Builder2.a;
                                                        ieVar5.P0 = -1.0f;
                                                        ieVar5.W = frameLayout;
                                                        ieVar5.S = nd6.M0(V ? 2131748722 : 2131748714, null);
                                                        ieVar5.U = hm.S2(nd6.a0(null, null, V ? 2131748723 : 2131748715, nec.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(nd6.M0(2131754171, null), new m0(ufVar, (byte) 13));
                                                        alertDialog$Builder2.h(nd6.M0(2131752538, null), null);
                                                        alertDialog$Builder2.j(nd6.M0(V ? 2131748726 : 2131748712, null), new m0(vfVar, (byte) 14));
                                                        ieVar5.show();
                                                        View c = ieVar5.c(-1);
                                                        if (c instanceof TextView) {
                                                            asb.X((TextView) c, brb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            fh7Var2 = fh7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        fh7Var2.A(z17);
                                    }
                                });
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                eVar.showDialog(ieVar3222);
                                textView = (TextView) ieVar3222.c(-1);
                                if (textView == null) {
                                }
                            }

                            public static ie s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                ie M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.c(-1)) != null) {
                                    asb.X(textView, brb.q7, null);
                                }
                                return M;
                            }

                            public static ie t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, wqb wqbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = ye7.t1(aec.t0).X3;
                                final String p = nr7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? ow6.g("color_", p, sharedPreferences, -16776961) : fh3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout m = ht2.m(activity, 1);
                                String[] strArr = {nd6.M0(2131751945, null), nd6.M0(2131751950, null), nd6.M0(2131751939, null), nd6.M0(2131751951, null), nd6.M0(2131751952, null), nd6.M0(2131751953, null), nd6.M0(2131751941, null), nd6.M0(2131751946, null), nd6.M0(2131751940, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    y49 y49Var = new y49(activity, wqbVar);
                                    y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                                    y49Var.setTag(Integer.valueOf(i3));
                                    int i4 = znb.e[i3];
                                    y49Var.a(i4, i4);
                                    y49Var.b(strArr[i3], i2 == znb.f[i3]);
                                    m.addView(y49Var);
                                    y49Var.setOnClickListener(new ng(m, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
                                String M0 = nd6.M0(2131748711, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                alertDialog$Builder.n(m);
                                alertDialog$Builder.j(nd6.M0(2131745246, null), new fe() { // from class: og
                                    @Override // fe
                                    public final void v(ie ieVar2, int i5) {
                                        SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(b10.i("color_", p), iArr2[0]);
                                            nr7.n(aec.t0).f(j3, j2);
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
                                            nr7.n(aec.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(nd6.M0(2131748710, null), new lg(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(nd6.M0(2131751533, null), new o(p, runnable, (byte) 5));
                                }
                                return ieVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = nd6.M0(2131751721, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.a0("ContactNotRegistered", null, 2131751722, rw2.m(0, str, str2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131748896, null), new ag((byte) 0, str3, eVar));
                                eVar.showDialog(ieVar);
                            }

                            public static ie u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = nd6.M0(R.string.AppName, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = str;
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                if (z) {
                                    alertDialog$Builder.g(nd6.M0(2131743444, null), new qh(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final hh7 hh7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = brb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, brb.w0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = hm.S2(nd6.M0(2131751707, null));
                                alertDialog$Builder.j(nd6.M0(2131751706, null), new fe() { // from class: vh
                                    @Override // fe
                                    public final void v(ie ieVar, int i2) {
                                        byte b2 = b;
                                        hh7 hh7Var2 = hh7Var;
                                        switch (b2) {
                                            case 0:
                                                hh7Var2.a(1);
                                                break;
                                            default:
                                                hh7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(nd6.M0(2131751705, null), new fe() { // from class: vh
                                    @Override // fe
                                    public final void v(ie ieVar, int i2) {
                                        byte b22 = b2;
                                        hh7 hh7Var2 = hh7Var;
                                        switch (b22) {
                                            case 0:
                                                hh7Var2.a(1);
                                                break;
                                            default:
                                                hh7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, ns7Var2.getValue());
                                calendar.set(1, ns7Var3.getValue());
                                ns7Var.setMinValue(1);
                                ns7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, cg cgVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final ns7 ns7Var = new ns7(context, null);
                                final ns7 ns7Var2 = new ns7(context, null);
                                final ns7 ns7Var3 = new ns7(context, null);
                                linearLayout.addView(ns7Var2, dve.l(0.3f, 0, -2));
                                final byte b = 0;
                                ns7Var2.setOnScrollListener(new ks7() { // from class: qg
                                    @Override // ks7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        ns7 ns7Var4 = ns7Var3;
                                        ns7 ns7Var5 = ns7Var;
                                        ns7 ns7Var6 = ns7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ns7Var.setMinValue(0);
                                ns7Var.setMaxValue(11);
                                linearLayout.addView(ns7Var, dve.l(0.3f, 0, -2));
                                ns7Var.setFormatter(new e((byte) 22));
                                ns7Var.setOnValueChangedListener(new rg(ns7Var2, ns7Var, ns7Var3, (byte) 0));
                                final byte b2 = 1;
                                ns7Var.setOnScrollListener(new ks7() { // from class: qg
                                    @Override // ks7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        ns7 ns7Var4 = ns7Var3;
                                        ns7 ns7Var5 = ns7Var;
                                        ns7 ns7Var6 = ns7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                ns7Var3.setMinValue(i + i7);
                                ns7Var3.setMaxValue(i2 + i7);
                                ns7Var3.setValue(i7 + i3);
                                linearLayout.addView(ns7Var3, dve.l(0.4f, 0, -2));
                                ns7Var3.setOnValueChangedListener(new rg(ns7Var2, ns7Var, ns7Var3, (byte) 1));
                                final byte b3 = 2;
                                ns7Var3.setOnScrollListener(new ks7() { // from class: qg
                                    @Override // ks7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        ns7 ns7Var4 = ns7Var3;
                                        ns7 ns7Var5 = ns7Var;
                                        ns7 ns7Var6 = ns7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    jk.d(ns7Var6, ns7Var5, ns7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(ns7Var2, ns7Var, ns7Var3);
                                if (z) {
                                    d(ns7Var2, ns7Var, ns7Var3);
                                }
                                if (i4 != -1) {
                                    ns7Var2.setValue(i4);
                                    ns7Var.setValue(i5);
                                    ns7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(nd6.M0(2131745246, null), new sg(z, ns7Var2, ns7Var, ns7Var3, cgVar));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, hk hkVar) {
                                Object obj;
                                int i;
                                if (context == null) {
                                    return;
                                }
                                int w0 = brb.w0(null, brb.j5, false);
                                int w02 = brb.w0(null, brb.h5, false);
                                brb.w0(null, brb.Aj, false);
                                brb.w0(null, brb.Ej, false);
                                brb.w0(null, brb.E8, false);
                                brb.w0(null, brb.G8, false);
                                brb.w0(null, brb.i6, false);
                                int w03 = brb.w0(null, brb.Ji, false);
                                int w04 = brb.w0(null, brb.Fi, false);
                                int w05 = brb.w0(null, brb.Hi, false);
                                jcd jcdVar = new jcd(context, (wqb) null);
                                Object obj2 = jcdVar.b;
                                ((my0) obj2).w0 = false;
                                ns7 ns7Var = new ns7(context, null);
                                ns7Var.setTextColor(w0);
                                ns7Var.setTextOffset(hm.L(10.0f));
                                ns7Var.setItemCount(5);
                                fj fjVar = new fj(context, null);
                                fjVar.setItemCount(5);
                                fjVar.setTextColor(w0);
                                fjVar.setTextOffset(-hm.L(10.0f));
                                hj hjVar = new hj(context, null);
                                hjVar.setItemCount(5);
                                hjVar.setTextColor(w0);
                                hjVar.setTextOffset(-hm.L(34.0f));
                                aj ajVar = new aj(context, ns7Var, fjVar, hjVar, (byte) 2);
                                ajVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                ajVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(w0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(hm.o());
                                frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new p8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                xb xbVar = new xb(context, (byte) 2);
                                linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                                ns7Var.setMinValue(0);
                                ns7Var.setMaxValue(365);
                                ns7Var.setWrapSelectorWheel(false);
                                ns7Var.setFormatter(new e((byte) 25));
                                jf jfVar = new jf((Object) ns7Var, (Object) fjVar, (Object) hjVar, (byte) 1);
                                ns7Var.setOnValueChangedListener(jfVar);
                                fjVar.setMinValue(0);
                                fjVar.setMaxValue(23);
                                linearLayout.addView(fjVar, dve.l(0.2f, 0, op7.s4));
                                fjVar.setFormatter(new e((byte) 26));
                                fjVar.setOnValueChangedListener(jfVar);
                                hjVar.setMinValue(0);
                                hjVar.setMaxValue(59);
                                hjVar.setValue(0);
                                hjVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(hjVar, dve.l(0.3f, 0, op7.s4));
                                hjVar.setOnValueChangedListener(jfVar);
                                if (j <= 0 || j == 2147483646) {
                                    obj = obj2;
                                    i = w04;
                                } else {
                                    long j2 = 1000 * j;
                                    obj = obj2;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.set(12, 0);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    calendar.set(11, 0);
                                    i = w04;
                                    int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                    calendar.setTimeInMillis(j2);
                                    if (timeInMillis >= 0) {
                                        hjVar.setValue(calendar.get(12));
                                        fjVar.setValue(calendar.get(11));
                                        ns7Var.setValue(timeInMillis);
                                    }
                                }
                                g(null, null, 0L, 0L, 0, ns7Var, fjVar, hjVar);
                                xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                                xbVar.setGravity(17);
                                xbVar.setTextColor(w03);
                                xbVar.setTextSize(1, 14.0f);
                                xbVar.setTypeface(hm.o());
                                int L = hm.L(8.0f);
                                xbVar.setBackgroundDrawable(brb.i0(L, L, L, L, i, w05, w05));
                                xbVar.setText(str2);
                                ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
                                xbVar.setOnClickListener(new xg(ns7Var, fjVar, hjVar, calendar, hkVar, jcdVar, (byte) 0));
                                my0 my0Var = (my0) obj;
                                my0Var.O = ajVar;
                                my0Var.show();
                                my0Var.t0(w02);
                                my0Var.K(w02);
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
                            /* JADX WARN: Type inference failed for: r8v32, types: [fe, java.lang.String, wqb] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final s67 s67Var, final SparseArray[] sparseArrayArr, final n67 n67Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final hn1 hn1Var, final wqb wqbVar) {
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
                                ie ieVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                ai2 ai2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                ie ieVar2;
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
                                s67 s67Var2 = s67Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wqbVar, parentActivity);
                                float f = hn1Var != null ? 0.5f : 0.6f;
                                ie ieVar3 = alertDialog$Builder2.a;
                                ieVar3.R0 = f;
                                int size = n67Var != null ? n67Var.d.size() : s67Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = fh3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (s67Var2 == null || (message = s67Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (n67Var != null) {
                                            ArrayList arrayList = n67Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((s67) arrayList.get(0)).k != null && ((s67) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((s67) arrayList.get(0)).k.date;
                                                i13 = ((s67) arrayList.get(0)).k.schedule_repeat_period;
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
                                        String a0 = nd6.a0(null, null, 2131748239, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = nd6.M0(2131748235, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = nd6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = nd6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = nd6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wqbVar, parentActivity);
                                        String M0 = nd6.M0(2131748233, null);
                                        ie ieVar4 = alertDialog$Builder3.a;
                                        ieVar4.S = M0;
                                        ieVar4.U = nd6.M0(2131748234, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new fe() { // from class: zh
                                            @Override // fe
                                            public final void v(ie ieVar5, int i17) {
                                                n67 n67Var2 = n67.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (n67Var2 != null) {
                                                    ArrayList arrayList2 = n67Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        jaa.B(i18).t((s67) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                jaa.B(i18).t(s67Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(nd6.M0(2131748246, null), new fe() { // from class: di
                                            @Override // fe
                                            public final void v(ie ieVar5, int i17) {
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
                                                long e = z18 ? aec.h(i20).e() : j3;
                                                s67 s67Var3 = s67Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (s67Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    n67 n67Var2 = n67Var;
                                                    if (n67Var2 != null) {
                                                        ArrayList arrayList7 = n67Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            s67 s67Var4 = (s67) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(s67Var4.e1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (s67Var4.k.random_id == 0 || s67Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(s67Var4.k.random_id));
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
                                                        arrayList6.add(Integer.valueOf(s67Var3.e1()));
                                                        if (encryptedChat2 != null && s67Var3.k.random_id != 0 && s67Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(s67Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            ye7.t1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = s67Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    ye7.t1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = s67Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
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
                                                                s67 s67Var5 = (s67) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = s67Var5.k.random_id;
                                                                if (j8 != 0 && s67Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        ye7.t1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(nd6.M0(2131752538, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        ieVar4.O = new DialogInterface.OnDismissListener() { // from class: ai
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                hn1 hn1Var2 = hn1Var;
                                                switch (b2) {
                                                    case 0:
                                                        hn1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (hn1Var2 != null) {
                                                            hn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (hn1Var2 != null) {
                                                            hn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    s67Var2 = s67Var;
                                }
                                final hn1 hn1Var2 = hn1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                ye7.t1(i17).m4.h.g(TimeUnit.SECONDS);
                                if (s67Var2 != null) {
                                    z3 = !s67Var2.T2() || Math.abs(currentTime - s67Var2.k.date) > 86400;
                                    if (s67Var2.P3()) {
                                        TLRPC.Message message2 = s67Var2.k;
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
                                                s67 s67Var3 = (s67) sparseArrayArr[i3].valueAt(i19);
                                                if (s67Var3.T2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (s67Var3.P3()) {
                                                    TLRPC.Message message3 = s67Var3.k;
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
                                if (n67Var != null) {
                                    ArrayList arrayList2 = n67Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        s67 s67Var4 = (s67) arrayList2.get(i20);
                                        if (s67Var4.P3()) {
                                            TLRPC.Message message4 = s67Var4.k;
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
                                boolean z20 = user != null && ye7.t1(i17).V2;
                                int i21 = user != null ? ye7.t1(i17).U2 : ye7.t1(i17).T2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || de2.T(chat) || encryptedChat != null) {
                                                ieVar = ieVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == aec.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (s67Var2 != null) {
                                                    i6 = (s67Var2.m4() || !((messageAction = s67Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(s67Var2.N3() || z7 || de2.N(chat)) || currentTime - s67Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !s67Var2.N3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                s67 s67Var5 = (s67) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = s67Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((s67Var5.N3() || z7 || (chat != null && de2.w(2, chat))) && currentTime - s67Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !s67Var5.N3()) {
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
                                                if (i6 <= 0 || !z5 || (user != null && nec.z(user))) {
                                                    ieVar = ieVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    ai2 ai2Var2 = new ai2(1, wqbVar, parentActivity);
                                                    ai2Var2.setBackgroundDrawable(brb.L0(false));
                                                    if (z8) {
                                                        ai2Var = ai2Var2;
                                                        ai2Var.e(nd6.a0("DeleteMessagesOptionAlso", null, 2131751458, nec.k(user, true)), "", false, false, false);
                                                    } else {
                                                        ai2Var = ai2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751459;
                                                        } else if (z11 || i6 == size) {
                                                            ai2Var.e(nd6.M0(2131751473, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751459;
                                                            str = null;
                                                        }
                                                        ai2Var.e(nd6.M0(i7, str), "", false, false, false);
                                                    }
                                                    ai2 ai2Var3 = ai2Var;
                                                    ai2Var3.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                                    frameLayout.addView(ai2Var3, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    ai2Var3.setOnClickListener(new df(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    ieVar3.H = (byte) 9;
                                                    ieVar = ieVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (s67Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = s67Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (n67Var != null) {
                                                        arrayList3.addAll(n67Var.d);
                                                    } else {
                                                        arrayList3.add(s67Var2);
                                                    }
                                                }
                                                i9 = (!s67Var2.m4() && s67.B0(s67Var2.k) == j && ((messageAction2 = s67Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && s67Var2.N3() && currentTime - s67Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        s67 s67Var6 = (s67) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && s67Var6.N3()) {
                                                            TLRPC.Message message5 = s67Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(s67Var6);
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
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new ei(b2)).mapToLong(new fi(b2)).distinct().mapToObj(new LongFunction() { // from class: gi
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? ye7.t1(i32).Y1(Long.valueOf(j4)) : ye7.t1(i32).N0(Long.valueOf(-j4));
                                                }
                                            }).filter(new ei((byte) 1)).filter(new hi((byte) 0, aec.h(i17).e())).collect(Collectors.toCollection(new zm1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    vf3 vf3Var = new vf3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (hn1Var2 != null) {
                                                        final byte b3 = 0;
                                                        vf3Var.I0 = new DialogInterface.OnDismissListener() { // from class: ai
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                hn1 hn1Var22 = hn1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        hn1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (hn1Var22 != null) {
                                                                            hn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (hn1Var22 != null) {
                                                                            hn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    vf3Var.show();
                                                    return;
                                                }
                                                final ie[] ieVarArr = {new ie(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = ye7.j1(chat);
                                                    tL_channels_getParticipant.participant = ye7.l1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final hn1 hn1Var3 = hn1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: ii
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final ie[] ieVarArr2 = ieVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final s67 s67Var7 = s67Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final n67 n67Var2 = n67Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final hn1 hn1Var4 = hn1Var3;
                                                            final wqb wqbVar2 = wqbVar;
                                                            hm.c3(new Runnable() { // from class: qf
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    ie[] ieVarArr3 = ieVarArr2;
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
                                                                            ieVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        ieVarArr3[0] = null;
                                                                        jk.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, s67Var7, sparseArrayArr2, n67Var2, i35, i36, channelParticipantArr4, runnable2, hn1Var4, wqbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    hn1Var2 = hn1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                hm.d3(new o97((Object) ieVarArr, (Object) iArr, i17, (Object) hn1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                ai2 ai2Var4 = new ai2(1, wqbVar, parentActivity);
                                                ai2Var4.setBackgroundDrawable(brb.L0(false));
                                                ai2Var4.e(nd6.M0(2131751459, null), "", false, false, false);
                                                ai2Var4.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                                                frameLayout2.addView(ai2Var4, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                ai2Var4.setOnClickListener(new df(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                ieVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            ieVar = ieVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        ie ieVar5 = ieVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        fe feVar = new fe() { // from class: ci
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // fe
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void v(ie ieVar6, int i37) {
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
                                                long e = z23 ? aec.h(i41).e() : j4;
                                                s67 s67Var7 = s67Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (s67Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    n67 n67Var2 = n67Var;
                                                    if (n67Var2 != null) {
                                                        ArrayList arrayList12 = n67Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            s67 s67Var8 = (s67) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (s67.c3(s67Var8.k)) {
                                                                arrayList10.add(s67Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(s67Var8.e1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (s67Var8.k.random_id != 0 && s67Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(s67Var8.k.random_id));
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
                                                        if (s67.c3(s67Var7.k)) {
                                                            arrayList10.add(s67Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(s67Var7.e1()));
                                                            if (encryptedChat2 != null && s67Var7.k.random_id != 0 && s67Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(s67Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = s67Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    ye7.t1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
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
                                                                    s67 s67Var9 = (s67) obj;
                                                                    ye7 t1 = ye7.t1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(s67Var9.e1()));
                                                                    if (j6 == 0 || !fh3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j6));
                                                                        j7 = de2.T(N0) ? N0.id : 0L;
                                                                    }
                                                                    t1.u3(arrayList15, j6);
                                                                    nh7 messagesStorage = t1.getMessagesStorage();
                                                                    int P0 = s67Var9.P0();
                                                                    messagesStorage.getClass();
                                                                    zj6 zj6Var = new zj6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(P0));
                                                                    zj6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new ec7((Object) messagesStorage, (Object) zj6Var, (boolean) r3, (byte) 2));
                                                                    t1.getMessagesStorage().P0(j6, arrayList15, true, true, s67.c5(s67Var9.k) ? 9 : r3, i42);
                                                                    t1.getMessagesStorage().T1(j6, j7, arrayList15, null);
                                                                    op7 notificationCenter = t1.getNotificationCenter();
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
                                                                    notificationCenter.k(op7.v, objArr);
                                                                    if (!s67.c5(s67Var9.k) || s67Var9.a5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = t1.k1(s67.B0(s67Var9.k));
                                                                        TLRPC.Message message6 = s67Var9.k;
                                                                        tL_deleteMessage.receiver_id = t1.p1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = s67Var9.P0();
                                                                        t1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new pq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = t1.k1(s67.B0(s67Var9.k));
                                                                        tL_deleteWelcomeMessage.id = s67Var9.P0();
                                                                        t1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new pq0(r3));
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
                                                                s67 s67Var10 = (s67) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = s67Var10.k.random_id;
                                                                if (j12 != 0 && s67Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        ye7.t1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            ieVar2 = ieVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                ieVar2.S = nd6.M0(2131751429, null);
                                            } else {
                                                ieVar2.S = nd6.a0(null, null, 2131751452, nd6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            ieVar2 = ieVar5;
                                            ieVar2.S = nd6.M0(2131743459, null);
                                        } else {
                                            ieVar2 = ieVar5;
                                            str2 = null;
                                            ieVar2.S = nd6.a0(null, null, 2131743460, nd6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            ieVar2.U = nd6.M0(2131754054, null);
                                                        } else {
                                                            ieVar2.U = nd6.M0(2131754062, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        ieVar2.U = nd6.M0((s67Var == null || !s67.c3(s67Var.k)) ? 2131754053 : 2131754054, null);
                                                    } else {
                                                        ieVar2.U = nd6.M0(2131754061, null);
                                                    }
                                                } else if (chat != null) {
                                                    ieVar2.U = nd6.a0("DeleteMessagesTextGroup", null, 2131751454, nd6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    ieVar2.U = hm.S2(nd6.a0("DeleteMessagesText", null, 2131751455, nd6.G(i34, "messages", new Object[0]), nec.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                ieVar2.U = nd6.a0(null, null, 2131751453, nd6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                ieVar2.U = nd6.M0(2131754054, null);
                                            } else {
                                                ieVar2.U = nd6.M0(2131754062, null);
                                            }
                                        } else if (i35 == 1) {
                                            ieVar2.U = nd6.M0(2131754024, str2);
                                        } else {
                                            ieVar2.U = nd6.M0(2131754025, str2);
                                        }
                                        if (s67Var == null) {
                                            z13 = s67Var.u3() && !s67.l3(s67Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) s67Var.k.media).until_date * 1000;
                                                str3 = nd6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    s67 s67Var7 = (s67) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = s67Var7.u3() && !s67.l3(s67Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) s67Var7.k.media).until_date * 1000;
                                                        str3 = nd6.D0().t0().format(new Date(j6));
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
                                                int g = (int) ye7.t1(i36).m4.h.g(timeUnit);
                                                ieVar2.S = nd6.M0(2131743955, null);
                                                ieVar2.U = hm.S2(nd6.a0(null, null, 2131743954, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(nd6.M0(2131743957, null), feVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(nd6.M0(z12 ? 2131746016 : 2131751531, null), feVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                ieVar2.S = nd6.M0(2131753440, null);
                                                ieVar2.U = hm.S2(nd6.a0(null, null, 2131753441, str3));
                                                alertDialog$Builder4.h(nd6.M0(2131751531, null), feVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) ye7.t1(i36).m4.h.g(timeUnit);
                                            r8 = 0;
                                            ieVar2.S = nd6.M0(2131743958, null);
                                            ieVar2.U = hm.S2(nd6.a0(null, null, 2131743956, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(nd6.M0(2131743957, null), feVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(nd6.M0(2131752538, r8), r8);
                                        ieVar2.O = new DialogInterface.OnDismissListener() { // from class: ai
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                hn1 hn1Var22 = hn1Var;
                                                switch (b22) {
                                                    case 0:
                                                        hn1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (hn1Var22 != null) {
                                                            hn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (hn1Var22 != null) {
                                                            hn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(ieVar2);
                                        textView = (TextView) ieVar2.c(-1);
                                        if (textView != null) {
                                            asb.X(textView, brb.q7, r8);
                                        }
                                        textView2 = (TextView) ieVar2.c(-3);
                                        if (textView2 == null) {
                                            ieVar2.u0.setPadding(hm.L(12.0f), hm.L(0.0f), hm.L(8.0f), hm.L(12.0f));
                                            ((ViewGroup.MarginLayoutParams) ieVar2.u0.getLayoutParams()).topMargin = hm.L(-8.0f);
                                            asb.X(textView2, brb.q7, null);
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
                                ieVar = ieVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                ie ieVar52 = ieVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                fe feVar2 = new fe() { // from class: ci
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // fe
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void v(ie ieVar6, int i372) {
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
                                        long e = z232 ? aec.h(i41).e() : j42;
                                        s67 s67Var72 = s67Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (s67Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            n67 n67Var2 = n67Var;
                                            if (n67Var2 != null) {
                                                ArrayList arrayList12 = n67Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    s67 s67Var8 = (s67) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (s67.c3(s67Var8.k)) {
                                                        arrayList10.add(s67Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(s67Var8.e1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (s67Var8.k.random_id != 0 && s67Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(s67Var8.k.random_id));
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
                                                if (s67.c3(s67Var72.k)) {
                                                    arrayList10.add(s67Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(s67Var72.e1()));
                                                    if (encryptedChat2 != null && s67Var72.k.random_id != 0 && s67Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(s67Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = s67Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            ye7.t1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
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
                                                            s67 s67Var9 = (s67) obj;
                                                            ye7 t1 = ye7.t1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(s67Var9.e1()));
                                                            if (j62 == 0 || !fh3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat N0 = t1.N0(Long.valueOf(-j62));
                                                                j7 = de2.T(N0) ? N0.id : 0L;
                                                            }
                                                            t1.u3(arrayList15, j62);
                                                            nh7 messagesStorage = t1.getMessagesStorage();
                                                            int P0 = s67Var9.P0();
                                                            messagesStorage.getClass();
                                                            zj6 zj6Var = new zj6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(P0));
                                                            zj6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new ec7((Object) messagesStorage, (Object) zj6Var, (boolean) r3, (byte) 2));
                                                            t1.getMessagesStorage().P0(j62, arrayList15, true, true, s67.c5(s67Var9.k) ? 9 : r3, i42);
                                                            t1.getMessagesStorage().T1(j62, j7, arrayList15, null);
                                                            op7 notificationCenter = t1.getNotificationCenter();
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
                                                            notificationCenter.k(op7.v, objArr);
                                                            if (!s67.c5(s67Var9.k) || s67Var9.a5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = t1.k1(s67.B0(s67Var9.k));
                                                                TLRPC.Message message6 = s67Var9.k;
                                                                tL_deleteMessage.receiver_id = t1.p1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = s67Var9.P0();
                                                                t1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new pq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = t1.k1(s67.B0(s67Var9.k));
                                                                tL_deleteWelcomeMessage.id = s67Var9.P0();
                                                                t1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new pq0(r3));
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
                                                        s67 s67Var10 = (s67) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = s67Var10.k.random_id;
                                                        if (j12 != 0 && s67Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                ye7.t1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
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
                                if (s67Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(nd6.M0(2131752538, r8), r8);
                                ieVar2.O = new DialogInterface.OnDismissListener() { // from class: ai
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        hn1 hn1Var22 = hn1Var;
                                        switch (b22) {
                                            case 0:
                                                hn1Var22.run();
                                                break;
                                            case 1:
                                                if (hn1Var22 != null) {
                                                    hn1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (hn1Var22 != null) {
                                                    hn1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(ieVar2);
                                textView = (TextView) ieVar2.c(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) ieVar2.c(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static ie z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = nd6.M0(2131748439, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131748440, null);
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131748442, null), new pe(launchActivity, (byte) 2));
                                return ieVar;
                            }
                        }
