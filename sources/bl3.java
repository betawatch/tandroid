// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class bl3 extends e implements kp7, im4, v94, el6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final hh3 G4 = new hh3((byte) 1);
    public static float H4;
    public ok3 A0;
    public db2 A1;
    public boolean A2;
    public float A3;
    public final RectF A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public int C4;
    public hk3 D0;
    public ij3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public rla E0;
    public kj3 E1;
    public vk3 E2;
    public Drawable E3;
    public boolean F;
    public pj3 F0;
    public r7 F1;
    public ArrayList F2;
    public um F3;
    public boolean G;
    public cl3 G0;
    public final TextPaint G1;
    public String G2;
    public zn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public gj3 H1;
    public CharSequence H2;
    public sj3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public mha I2;
    public final hj3 I3;
    public ValueAnimator J;
    public float J0;
    public gj3 J1;
    public ye3 J2;
    public final hj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public a54 K3;
    public boolean L;
    public tb L0;
    public el3 L1;
    public boolean L2;
    public nba L3;
    public boolean M;
    public bw5 M0;
    public dl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public uj3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public am3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public zbc P1;
    public int P2;
    public final nba P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final ki3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public qp2 S1;
    public int S2;
    public boolean S3;
    public v31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final ki3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public ie V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public yw7 X0;
    public boolean X1;
    public boolean X2;
    public la3 X3;
    public nk3 Y;
    public xg3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public lz9 Z;
    public xg3 Z0;
    public TLObject Z1;
    public bl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public wy9 a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final fn0 b;
    public wlc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final fn0 c;
    public xi4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final fn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public df0 d3;
    public float d4;
    public final fn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public rc0 e3;
    public boolean e4;
    public final fn0 f;
    public al3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public ge0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final fn0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public up5 h4;
    public vr3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public r7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public v31 k4;
    public r7 l0;
    public r7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public r7 m0;
    public r7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final fn0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public rz8 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ei5 q0;
    public a8 q1;
    public String q2;
    public v31 q3;
    public final as3 q4;
    public final fn0 r;
    public ei5 r0;
    public a8 r1;
    public final mh7 r2;
    public final qo r3;
    public final k15 r4;
    public final fn0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final k15 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final h15 t4;
    public br4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final lm0 u4;
    public br4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final lm0 v4;
    public final d6d w;
    public c61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final lm0 w4;
    public boolean x;
    public i02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final lm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public si3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public bl3(Bundle bundle) {
        super(bundle);
        lm0 lm0Var;
        lm0 lm0Var2;
        lm0 lm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        r53 r53Var = r53.h;
        this.b = new fn0(1, this, r53Var, 350L, false);
        this.c = new fn0(2, this, r53Var, 350L, false);
        this.d = new fn0(3, this, r53Var, 350L, false);
        this.e = new fn0(4, this, r53Var, 350L, false);
        this.f = new fn0(5, this, r53Var, 350L, false);
        this.h = new fn0(6, this, r53Var, 350L, false);
        this.n = new fn0(7, this, r53Var, 350L, false);
        this.r = new fn0(8, this, r53Var, 350L, false);
        this.s = new fn0(9, this, r53Var, 350L, false);
        this.w = new d6d(new ki3(this, (byte) 7));
        this.y = -1;
        this.G = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.R = true;
        this.d0 = 1.0f;
        this.z0 = new UndoView[2];
        this.c1 = new ArrayList();
        this.h1 = new Paint();
        this.k1 = new ArrayList();
        new Paint(1);
        this.G1 = new TextPaint(1);
        this.W1 = true;
        this.e2 = true;
        this.k2 = true;
        this.r2 = new mh7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new qo((int[]) null);
        this.I3 = new hj3(this, (byte) 0);
        this.J3 = new hj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = hb4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        et3 et3Var = new et3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        ye yeVar = new ye(i2, (byte) 5);
        nba nbaVar = new nba();
        nbaVar.d = new LinkedHashMap();
        nbaVar.a = et3Var;
        nbaVar.b = hashSet;
        nbaVar.c = yeVar;
        this.P3 = nbaVar;
        this.Q3 = new ki3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new ki3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.z4 = arrayList;
        RectF rectF = new RectF();
        this.A4 = rectF;
        RectF rectF2 = new RectF();
        this.B4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        h15 d = this.glassEngine.d(new gi3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            as3 as3Var = new as3(false);
            this.q4 = as3Var;
            k15 k15Var = new k15(d);
            this.s4 = k15Var;
            k15Var.f = d;
            k15Var.d = as3Var;
            k15Var.e = -2;
            k15 k15Var2 = new k15(null);
            this.r4 = k15Var2;
            k15Var2.f = d;
            k15Var2.d = as3Var;
            k15Var2.e = -3;
            lm0Var2 = new lm0(k15Var, k15Var, k15Var);
            this.w4 = lm0Var2;
            lm0Var2.k = true;
            int L = ga6.e(262144) ? hm.L(8.0f) : hm.L(48.0f);
            lm0Var2.d = L;
            lm0Var2.e = L;
            lm0Var = new lm0(k15Var2, k15Var2, k15Var2);
            this.u4 = lm0Var;
            lm0Var.k = true;
            int L2 = hm.L(48.0f);
            lm0Var.d = L2;
            lm0Var.e = L2;
            lm0Var3 = new lm0(k15Var2, k15Var2, k15Var2);
            this.v4 = lm0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            lm0Var = new lm0(d, d, d);
            this.u4 = lm0Var;
            lm0Var2 = new lm0(d, d, d);
            this.w4 = lm0Var2;
            lm0Var3 = new lm0(d, d, d);
            this.v4 = lm0Var3;
        }
        lm0 lm0Var4 = new lm0(d, d, d);
        this.x4 = lm0Var4;
        o05 o05Var = this.glassEngine;
        lm0Var2.j = o05Var;
        lm0Var.j = o05Var;
        lm0Var3.j = o05Var;
        lm0Var4.j = o05Var;
    }

    public static void C3(zv1 zv1Var, s67 s67Var) {
        if (s67Var == null || !s67Var.r2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(s67Var.z) ? s67Var.z : s67Var.v;
            CharSequence v1 = hm.v1(charSequence, s67Var.a2, null);
            if (v1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) v1;
                kp4[] kp4VarArr = (kp4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kp4.class);
                if (kp4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(kp4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(kp4VarArr[0]);
                    for (int i = 1; i < kp4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(kp4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(kp4VarArr[i]);
                        if (spanStart2 != spanEnd) {
                            if (spanStart2 > spanEnd) {
                                for (int i2 = spanEnd; i2 <= spanStart2; i2++) {
                                    if (Character.isWhitespace(spannableStringBuilder.charAt(i2))) {
                                    }
                                }
                            }
                        }
                        spanEnd = spanStart3;
                    }
                    zv1Var.Lb(s67Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public static xg3 n3(al3 al3Var) {
        xk3 xk3Var = al3Var.a;
        for (int i = 0; i < xk3Var.getChildCount(); i++) {
            View childAt = xk3Var.getChildAt(i);
            if (childAt instanceof xg3) {
                xg3 xg3Var = (xg3) childAt;
                if (xg3Var.Y()) {
                    return xg3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (zArr[i]) {
            return;
        }
        ye7 t1 = ye7.t1(i);
        byte b = 3;
        byte b2 = 1;
        if (t1.k2 == 0 && !t1.getUserConfig().T) {
            SharedPreferences sharedPreferences = ye7.t1(t1.currentAccount).X3;
            if (sharedPreferences.contains("EnableGroup")) {
                boolean z = sharedPreferences.getBoolean("EnableGroup", true);
                editor = sharedPreferences.edit();
                if (!z) {
                    editor.putInt("EnableGroup2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                    editor.putInt("EnableChannel2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableGroup").commit();
            } else {
                editor = null;
            }
            if (sharedPreferences.contains("EnableAll")) {
                boolean z2 = sharedPreferences.getBoolean("EnableAll", true);
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                if (!z2) {
                    editor.putInt("EnableAll2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableAll").commit();
            }
            if (editor != null) {
                editor.commit();
            }
            t1.k2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                t1.getConnectionsManager().sendRequest(getnotifysettings, new ea7(t1, i2, b2));
            }
            t1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new k97(t1, (byte) 7));
        }
        if (!t1.getUserConfig().U && !t1.l2) {
            t1.l2 = true;
            t1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new k97(t1, (byte) 13));
        }
        t1.e3(0, 0, 100, true, null);
        if (t1.s.isEmpty() && !TextUtils.isEmpty(t1.u3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = t1.u3;
            t1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new k97(t1, (byte) 5));
        }
        t1.p3(0, aec.h(i).f(), false);
        rw2.r(i).f();
        iu6.d0(i).w(false);
        hm.d3(new ke3(k5Var, b), 200L);
        Iterator it = t1.z3.iterator();
        while (it.hasNext()) {
            iu6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().w2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xg3) {
                ((xg3) view).e0(false, true);
            } else if (view instanceof rx8) {
                ((rx8) view).y(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xg3) {
            ((xg3) view).e0(true, true);
        } else if (view instanceof rx8) {
            ((rx8) view).y(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.y();
        this.K2.clear();
        ge0 ge0Var = this.g1;
        if (ge0Var != null) {
            ge0Var.c(true, 0.0f);
        }
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            ok3Var.c(brb.K8, brb.I8, brb.J8, brb.L8, brb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-q3());
        byte b = 0;
        int i = 0;
        while (true) {
            al3[] al3VarArr = this.f0;
            if (i >= al3VarArr.length) {
                break;
            }
            al3 al3Var = al3VarArr[i];
            if (al3Var != null) {
                al3Var.a.K0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, hm.L((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new oi3(this, max, (byte) 1));
        this.x3.addListener(new bk3(this, max, b));
        this.x3.setInterpolator(r53.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                ee7 ee7Var = (ee7) arrayList.get(i2);
                rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, ee7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().y4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        p5(true);
        if (this.f0 != null) {
            int i3 = z2;
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i3 >= al3VarArr2.length) {
                    break;
                }
                al3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = ye7.t5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || nec.B(user) || nec.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void A5(boolean z) {
        boolean z2;
        if (this.m0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().H;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z2 = false;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            s67 s67Var = (s67) obj;
            if (s67Var.F0() != null && s67Var.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().I;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            s67 s67Var2 = (s67) obj2;
            if (s67Var2.F0() != null && s67Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            nk3 nk3Var = this.Y;
            fn0 fn0Var = this.b;
            nk3Var.setBlurredBackgroundVisibility(fn0Var.e);
            float a = eoe.a(fn0Var.e);
            df0 df0Var = this.d3;
            if (df0Var != null) {
                df0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float R1 = hm.R1(0.9f, 1.0f, a);
                this.w0.setScaleX(R1);
                this.w0.setScaleY(R1);
                this.w0.setAlpha(a);
                this.w0.setVisibility(a > 0.0f ? 0 : 8);
                this.x0.setAlpha(a);
                this.x0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            Y2();
            a3();
            return;
        }
        if (i == 3) {
            W2();
            return;
        }
        if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (i == 5) {
            V2();
            return;
        }
        if (i == 6) {
            Y2();
            a3();
        } else {
            if (i == 7) {
                R2();
                return;
            }
            if (i == 8) {
                Q2();
                b3();
            } else if (i == 9) {
                b3();
            }
        }
    }

    public final void B2(vi4 vi4Var) {
        hk3 hk3Var;
        if (!this.s3 || (hk3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = hk3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (vi4Var.b((vi4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(vi4Var);
        nk3 nk3Var = this.Y;
        nk3Var.H.add(vi4Var);
        nk3Var.K = r1.size() - 1;
        nk3Var.f();
        this.Y.r.getText().clear();
        t5(true, null, null, false, true);
    }

    public final void B3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        v5(true);
        if (z) {
            ei5 ei5Var = this.q0;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            ei5 ei5Var2 = this.r0;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        my0 i = um8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, rha.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? nd6.M0(2131748404, null) : null, nd6.M0(rha.m1 ? 2131746941 : 2131749046, null)};
        r30 r30Var = new r30(this, b);
        i.M = charSequenceArr;
        i.N = iArr;
        i.L = r30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        um umVar;
        pj3 pj3Var = this.F0;
        um umVar2 = null;
        if (pj3Var != null && (umVar = pj3Var.b0) != null && pj3Var.r0 != null) {
            Long i = nec.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                umVar.j(i.longValue(), z);
                umVar.m(z2, z);
            } else {
                if (user != null) {
                    ye7.t1(pj3Var.f);
                    if (ye7.G2(user)) {
                        if (pj3Var.O0 == null) {
                            pj3Var.O0 = pj3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            pj3Var.O0 = new rh3(hm.L(18.0f), hm.L(18.0f), pj3Var.O0);
                        }
                        Drawable drawable = pj3Var.O0;
                        int i2 = brb.qi;
                        bl3 bl3Var = pj3Var.f0;
                        asb.x(pj3Var, drawable, i2, bl3Var != null ? bl3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        umVar.g(pj3Var.O0, z);
                        umVar.m(false, z);
                    }
                }
                umVar.g(null, z);
                umVar.m(false, z);
            }
            umVar.k(Integer.valueOf(pj3Var.f(brb.qi)));
            pj3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = nec.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new fi3(this, (byte) 1));
            g4a.s(this.currentAccount);
        } else {
            if (user != null) {
                ye7.t1(this.currentAccount);
                if (ye7.G2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new fk3(hm.L(18.0f), hm.L(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(brb.qi);
                    this.D4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new fi3(this, (byte) 2));
                    g4a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        um umVar3 = this.F3;
        int i4 = brb.qi;
        umVar3.k(Integer.valueOf(getThemedColor(i4)));
        zn znVar = this.G3;
        if (znVar != null) {
            znVar.setColor(getThemedColor(i4));
        }
        uj3 uj3Var = this.N0;
        if (uj3Var == null || !(uj3Var.getContentView() instanceof g4a)) {
            return;
        }
        yoa titleTextView = this.actionBar.getTitleTextView();
        g4a g4aVar = (g4a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            um umVar4 = this.F3;
            if (rightDrawable == umVar4) {
                umVar2 = umVar4;
            }
        }
        g4aVar.y(umVar2, titleTextView);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && xq7.F0(parentActivity)) {
                if (z) {
                    showDialog(new xq7(parentActivity, !wye.a(), new li3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ie ieVar = jk.v(parentActivity, new zh3(this, b)).a;
                    this.V1 = ieVar;
                    showDialog(ieVar);
                    return;
                } else {
                    arrayList.add("android.permission.READ_CONTACTS");
                    arrayList.add("android.permission.WRITE_CONTACTS");
                    arrayList.add("android.permission.GET_ACCOUNTS");
                }
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if ((i <= 28 || f21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.B0) {
                this.B0 = false;
                e5();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:321:0x00c6, code lost:
    
        if (r2.megagroup == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x00d5, code lost:
    
        if (r1 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x00d7, code lost:
    
        r14 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4(View view, int i, t99 t99Var) {
        t99 t99Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        s67 s67Var;
        long j2;
        long j3;
        a0a a0aVar;
        sj3 sj3Var;
        s67 s67Var2;
        long j4;
        int i5;
        long E;
        long j5;
        long j6;
        TLRPC.Chat N0;
        boolean z2;
        int i6;
        boolean z3;
        hk3 hk3Var;
        Object J;
        int indexOf;
        long j7;
        int i7;
        if (getParentActivity() != null) {
            boolean z4 = t99Var instanceof ml3;
            if (z4) {
                ml3 ml3Var = (ml3) t99Var;
                int i8 = ml3Var.h;
                if (i8 == 7 || i8 == 8) {
                    ee7 ee7Var = getMessagesController().N[i8 == 7 ? (char) 0 : (char) 1];
                    if (ee7Var != null) {
                        i4 = ee7Var.a;
                        J = ml3Var.J(i);
                        if (this.E2 == null && ml3Var.n && t99Var.d(i) == 21) {
                            this.E2.s(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j7 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i7 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.A(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new bl3(bundle));
                                    return;
                                }
                                j3 = dialog.id;
                                if (this.actionBar.A(null)) {
                                    h5(j3, view);
                                    return;
                                }
                                t99Var2 = t99Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                s67Var = null;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof TLRPC.TL_recentMeUrlChat) {
                                j7 = ((TLRPC.TL_recentMeUrlChat) J).chat_id;
                            } else if (J instanceof TLRPC.TL_recentMeUrlUser) {
                                j3 = ((TLRPC.TL_recentMeUrlUser) J).user_id;
                            } else {
                                if (!(J instanceof TLRPC.TL_recentMeUrlChatInvite)) {
                                    if (J instanceof TLRPC.TL_recentMeUrlStickerSet) {
                                        TLRPC.StickerSet stickerSet = ((TLRPC.TL_recentMeUrlStickerSet) J).set.set;
                                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                                        tL_inputStickerSetID.id = stickerSet.id;
                                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                                        showDialog(new p7b(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                t99Var2 = t99Var;
                                TLRPC.ChatInvite chatInvite = tL_recentMeUrlChatInvite.chat_invite;
                                TLRPC.Chat chat = chatInvite.chat;
                                if (chat == null) {
                                    if (chatInvite.channel) {
                                    }
                                    String str = tL_recentMeUrlChatInvite.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new fy5(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (de2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new fy5(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                s67Var = null;
                                j2 = 0;
                                j = 0;
                            }
                            j3 = -j7;
                        } else {
                            j3 = ((TLRPC.User) J).id;
                        }
                        t99Var2 = t99Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        s67Var = null;
                        j2 = 0;
                        j = 0;
                    }
                }
                i4 = 0;
                J = ml3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                t99Var2 = t99Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                s67Var = null;
                j2 = 0;
                j = 0;
            } else {
                t99Var2 = t99Var;
                hk3 hk3Var2 = this.D0;
                if (hk3Var2 == null || t99Var2 != (a0aVar = hk3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    s67Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = a0aVar.I(i);
                    z = this.D0.e0.N(i);
                    if (I instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) I;
                        E = user.id;
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = user;
                        }
                    } else if (I instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) I;
                        E = -chat2.id;
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = chat2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = fh3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof s67) {
                            s67Var2 = (s67) I;
                            long B0 = s67.B0(s67Var2.k);
                            int e1 = s67Var2.e1();
                            j = 0;
                            j4 = de2.c0(getMessagesController().N0(Long.valueOf(-B0))) ? s67.b2(s67Var2.K1, s67Var2.k, true, false) : 0L;
                            hk3 hk3Var3 = this.D0;
                            if (hk3Var3 != null) {
                                a0a a0aVar2 = hk3Var3.e0;
                                a0aVar2.k0.a(a0aVar2.a0);
                            }
                            i5 = e1;
                            j3 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                hk3 hk3Var4 = this.D0;
                                if (hk3Var4 != null && !hk3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    xn7 xn7Var = new xn7(this, getParentActivity());
                                    xn7Var.I0(str3, true);
                                    xn7Var.show();
                                }
                            } else if (I instanceof ow2) {
                                ow2 ow2Var = (ow2) I;
                                jk.u(this, ow2Var.i, ow2Var.j, (String) ow2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (sj3Var = this.H3) != null && (sj3Var.getFragment() instanceof u2c)) {
                                long j8 = -((u2c) this.H3.getFragment()).a;
                                long j9 = ((TLRPC.TL_forumTopic) I).id;
                                j3 = j8;
                                s67Var2 = null;
                                j4 = j9;
                                i5 = 0;
                            }
                            i5 = 0;
                            s67Var2 = null;
                            j4 = 0;
                            j3 = 0;
                        }
                        if (j3 == j && this.actionBar.z()) {
                            if (this.actionBar.A("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j3, view);
                                return;
                            }
                            return;
                        }
                        i3 = i5;
                        j2 = j4;
                        s67Var = s67Var2;
                        i2 = 0;
                        i4 = 0;
                    }
                    i5 = 0;
                    s67Var2 = null;
                    j3 = E;
                    j4 = 0;
                    j = 0;
                    if (j3 == j) {
                    }
                    i3 = i5;
                    j2 = j4;
                    s67Var = s67Var2;
                    i2 = 0;
                    i4 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().w2(j3) && !getMessagesController().o2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || K2(j3)) {
                                    boolean A2 = A2(j3, view);
                                    hk3 hk3Var5 = this.D0;
                                    if (hk3Var5 != null && t99Var2 == hk3Var5.e0) {
                                        this.actionBar.p(true);
                                        m3(j3, A2);
                                    }
                                    y5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.o2 && getMessagesController().o2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            bl3 bl3Var = new bl3(bundle2);
                            bl3Var.Z2 = this;
                            bl3Var.E2 = this.E2;
                            presentFragment(bl3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().w2(j3) || G3(j3)) && !getMessagesController().D2(j3))) {
                            k3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.T0 == 1);
                        bundle3.putBoolean("quote", this.P0);
                        bundle3.putBoolean("reply_to", this.O0);
                        u2c u2cVar = new u2c(bundle3);
                        u2cVar.M0 = this;
                        presentFragment(u2cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (fh3.B(j3)) {
                    j5 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j5 = j2;
                    if (fh3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (N0 = getMessagesController().N0(Long.valueOf(-j3))) == null || N0.migrated_to == null) {
                            j6 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j6 = -N0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j6);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.Z1;
                    if (tLObject != null) {
                        hk3 hk3Var6 = this.D0;
                        if (hk3Var6 != null) {
                            hk3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    f3();
                }
                boolean z5 = (nd6.a0 || this.l2 || (hm.O1() && i2 != 0) || !ga6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (hm.O1() && ((!getMessagesController().w2(j3) || !z5) && this.r2.a == j3 && ((hk3Var = this.D0) == null || t99Var2 != hk3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (bq1.m(1, fragmentStack) instanceof zv1)) {
                            ((zv1) bq1.m(1, fragmentStack)).ka();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.r0.j(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.r0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                hk3 hk3Var7 = this.D0;
                if (hk3Var7 != null && hk3Var7.B0) {
                    hk3Var7.S(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().Q3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", aec.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    rla rlaVar = this.E0;
                    if (rlaVar == null) {
                        rlaVar = new rla(this);
                        this.E0 = rlaVar;
                    }
                    presentFragment(new co6(bundle5, rlaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(op7.s, new Object[0]);
                        zv1 zv1Var = new zv1(bundle4);
                        C3(zv1Var, s67Var);
                        presentFragment(zv1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(-j3));
                    TLRPC.Dialog T0 = getMessagesController().T0(j3);
                    boolean V = de2.V(N02);
                    boolean z6 = T0 != null && T0.view_forum_as_messages;
                    if (this.a3 == j || N02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = mq2.b(this.currentAccount, -N02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new fy5(getParentActivity(), N02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        ht2.v(null, V ? 2131751863 : 2131751860, d41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (N02 == null || !(((z3 = N02.monoforum) || N02.forum) && j5 == j)) {
                        if (de2.Y(N02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", N02.id);
                            presentFragment(new bl3(bundle6));
                            return;
                        }
                        zv1 zv1Var2 = new zv1(bundle4);
                        if (j5 != j) {
                            up4.a(zv1Var2, mh7.a(j3, j5));
                        }
                        if (z4 && fh3.D(j3) && getMessagesController().R.f(j3) == null) {
                            iu6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                zv1Var2.Z9 = document;
                                zv1Var2.aa = true;
                            }
                        }
                        if (hm.O1()) {
                            sj3 sj3Var2 = this.H3;
                            if (sj3Var2.a != null) {
                                sj3Var2.a();
                            }
                        }
                        C3(zv1Var2, s67Var);
                        presentFragment(zv1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !de2.A(this.currentAccount, N02, 24));
                        zv1 zv1Var3 = new zv1(bundle4);
                        C3(zv1Var3, s67Var);
                        presentFragment(zv1Var3);
                        return;
                    }
                    if (de2.a(N02)) {
                        zv1 zv1Var4 = new zv1(bundle4);
                        up4.a(zv1Var4, mh7.a(-N02.id, getMessagesController().Y3.getLong(ow6.n(N02.id, "forumlasttopic"), 1L)));
                        presentFragment(zv1Var4);
                        return;
                    }
                    if (!ga6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new u2c(bundle4));
                            return;
                        }
                        zv1 zv1Var5 = new zv1(bundle4);
                        C3(zv1Var5, s67Var);
                        presentFragment(zv1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new u2c(bundle4));
                            return;
                        }
                        zv1 zv1Var6 = new zv1(bundle4);
                        C3(zv1Var6, s67Var);
                        presentFragment(zv1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        zv1 zv1Var7 = new zv1(bundle4);
                        C3(zv1Var7, s67Var);
                        presentFragment(zv1Var7);
                        return;
                    }
                    sj3 sj3Var3 = this.H3;
                    zj3 zj3Var = sj3Var3.a;
                    if (zj3Var == null || (-zj3Var.a) != j3) {
                        xk3 xk3Var = this.f0[0].a;
                        xk3Var.w3 = 0.0f;
                        xk3Var.x3 = xk3Var.v3;
                        xk3Var.y3 = xk3Var.p3 != 0.0f;
                        zj3 zj3Var2 = new zj3(bundle4);
                        zj3Var2.N0 = this;
                        final sj3 sj3Var4 = this.H3;
                        qm5 parentLayout = getParentLayout();
                        qo qoVar = sj3Var4.n;
                        if (!sj3Var4.r) {
                            sj3Var4.x = parentLayout;
                            zj3Var2.onFragmentCreate();
                            zj3Var2.setInPreviewMode(true);
                            zj3Var2.setParentLayout(parentLayout);
                            View performCreateView = zj3Var2.performCreateView(sj3Var4.getContext());
                            zj3Var2.onResume();
                            sj3Var4.b = performCreateView;
                            sj3Var4.addView(performCreateView);
                            final zj3 zj3Var3 = sj3Var4.a;
                            ebb ebbVar = zj3Var2.e;
                            sj3Var4.c = ebbVar;
                            sj3Var4.addView(ebbVar);
                            sj3Var4.a = zj3Var2;
                            jp9.R = j;
                            jp9.R = -zj3Var2.a;
                            if (zj3Var2.getActionBar() != null) {
                                a actionBar = zj3Var2.getActionBar();
                                sj3Var4.d = actionBar;
                                sj3Var4.addView(actionBar);
                                sj3Var4.d.f1 = new j89(sj3Var4, (byte) 17);
                            }
                            if (zj3Var3 != null) {
                                final zj3 zj3Var4 = sj3Var4.a;
                                if (rha.c()) {
                                    qsa qsaVar = sj3Var4.y;
                                    if (qsaVar != null) {
                                        qsaVar.d();
                                    }
                                    zj3Var4.onTransitionAnimationStart(true, false);
                                    sj3Var4.F = zj3Var3;
                                    sj3Var4.w = true;
                                    qoVar.d();
                                    qsa qsaVar2 = new qsa(new bm4(0.0f));
                                    sj3Var4.y = qsaVar2;
                                    qsaVar2.m = bq1.j(1000.0f, 400.0f, 1.0f);
                                    jp9.f(zj3Var3, zj3Var4, 0.0f);
                                    sj3Var4.y.b(new h20(sj3Var4, (byte) 14));
                                    sj3Var4.y.a(new yt3() { // from class: hp9
                                        @Override // yt3
                                        public final void a(qsa qsaVar3, boolean z7, float f, float f2) {
                                            sj3 sj3Var5 = sj3.this;
                                            if (sj3Var5.y == null) {
                                                return;
                                            }
                                            sj3Var5.y = null;
                                            zj3 zj3Var5 = zj3Var4;
                                            zj3Var5.onTransitionAnimationEnd(true, false);
                                            zj3 zj3Var6 = zj3Var3;
                                            jp9.f(zj3Var6, zj3Var5, 1.0f);
                                            sj3Var5.w = false;
                                            sj3Var5.F = null;
                                            zj3Var6.onPause();
                                            zj3Var6.onFragmentDestroy();
                                            sj3Var5.removeView(zj3Var6.getFragmentView());
                                            sj3Var5.removeView(zj3Var6.getActionBar());
                                            sj3Var5.n.e();
                                        }
                                    });
                                    sj3Var4.y.h();
                                } else {
                                    zj3Var4.onTransitionAnimationStart(true, false);
                                    zj3Var4.onTransitionAnimationEnd(true, false);
                                    jp9.f(zj3Var3, zj3Var4, 1.0f);
                                    sj3Var4.w = false;
                                    sj3Var4.F = null;
                                    zj3Var3.onPause();
                                    zj3Var3.onFragmentDestroy();
                                    sj3Var4.removeView(zj3Var3.getFragmentView());
                                    sj3Var4.removeView(zj3Var3.getActionBar());
                                    qoVar.e();
                                }
                            } else if (!sj3Var4.f) {
                                sj3Var4.f = true;
                                if (rha.c()) {
                                    qoVar.d();
                                    sj3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    sj3Var4.e = 0.0f;
                                    sj3Var4.e(true);
                                    sj3Var4.g();
                                    zj3Var2.onTransitionAnimationStart(true, false);
                                    sj3Var4.h.addUpdateListener(new o69(sj3Var4, (byte) 7));
                                    sj3Var4.h.addListener(new gg8((Object) sj3Var4, (Object) zj3Var2, (byte) 11));
                                    sj3Var4.h.setDuration(250L);
                                    sj3Var4.h.setInterpolator(r53.f);
                                    sj3Var4.h.setStartDelay(rha.o() >= 2 ? 50L : 150L);
                                    sj3Var4.h.start();
                                } else {
                                    sj3Var4.e(true);
                                    zj3Var2.onTransitionAnimationStart(true, false);
                                    zj3Var2.onTransitionAnimationEnd(true, false);
                                    sj3Var4.e = 1.0f;
                                    sj3Var4.g();
                                    sj3Var4.d(false);
                                }
                            }
                            zj3Var2.setPreviewDelegate(new y89((Object) sj3Var4, (byte) 13));
                            WeakHashMap weakHashMap = lkc.a;
                            bkc.c(sj3Var4);
                        }
                    } else {
                        sj3Var3.a();
                    }
                    hk3 hk3Var8 = this.D0;
                    if (hk3Var8 != null) {
                        hk3Var8.T();
                    }
                }
            }
        }
    }

    public final void C5() {
        ei5 ei5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (ei5Var = this.q0) != null) {
                ei5Var.w();
            }
            this.R3 = l5;
        }
        br4 br4Var = this.u0;
        if (br4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            br4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(nd6.M0(2131751287, null));
        } else {
            br4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(nd6.M0(2131747992, null));
        }
    }

    @Override // im4
    public final List D() {
        return Arrays.asList(new hm4(nd6.M0(2131751581, null)), new hm4(nd6.M0(2131752009, null), new ai3(this, (byte) 28)), new hm4(nd6.M0(2131751582, null), new ai3(this, (byte) 29)));
    }

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                mha mhaVar = new mha(getParentActivity(), getResourceProvider());
                this.I2 = mhaVar;
                byte b = 11;
                mhaVar.setLayoutClickListener(new fi3(this, b));
                this.I2.setOnModeChangeListener(new gi3(this, b));
                ij3 ij3Var = this.D1;
                mha mhaVar2 = this.I2;
                if (mhaVar2 == null) {
                    ij3Var.getClass();
                } else {
                    ij3Var.v2 = mhaVar2;
                    ij3Var.addView(mhaVar2, 0, dve.e(-1, 48, 51));
                    ij3Var.V3 = false;
                    ij3Var.S();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (z3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    mha mhaVar3 = this.I2;
                    mhaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        mhaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        mha mhaVar4 = this.I2;
                        mhaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            mhaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(nd6.M0(z3() ? 2131754447 : 2131745158, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.p2(false, false);
            }
            z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.q4) == null) {
            return;
        }
        if (nwd.a(i, 4)) {
            int L = hm.L(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - hm.L(8.0f);
            int L2 = measuredHeight - hm.L(56.0f);
            int L3 = hm.L(this.L ? 81.0f : 0.0f) + hm.L(48.0f) + this.actionBar.getMeasuredHeight();
            ok3 ok3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = L3 + ((ok3Var == null || ok3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            el3 el3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((el3Var == null || el3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.A4.set(0.0f, -L, this.fragmentView.getMeasuredWidth(), hm.U1(this.b.e, sumHeightOfAllVisibleChild, hm.L(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + L);
            boolean z2 = this.X;
            RectF rectF = this.B4;
            if (z2) {
                rectF.set(0.0f, L2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, ga6.e(262144) ? 0.0f : -hm.L(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, ga6.e(262144) ? 0.0f : -hm.L(48.0f));
                }
                as3Var.g(z ? 2 : 1, this.z4);
            }
            z = true;
            as3Var.g(z ? 2 : 1, this.z4);
        }
        as3Var.e(this.y4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean D4(View view, int i, float f, t99 t99Var) {
        a0a a0aVar;
        a0a a0aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof am3) && t99Var.d(i) != 21) {
            if (!this.actionBar.z() && !hm.O1() && !this.n2 && (view instanceof xg3)) {
                xg3 xg3Var = (xg3) view;
                if (!getMessagesController().w2(xg3Var.getDialogId()) && !this.H3.c() && xg3Var.b0(f)) {
                    return c5(xg3Var);
                }
            }
            sj3 sj3Var = this.H3;
            if (sj3Var == null || !sj3Var.c()) {
                hk3 hk3Var = this.D0;
                char c = 1;
                if (hk3Var != null && t99Var == (a0aVar2 = hk3Var.e0)) {
                    Object I = a0aVar2.I(i);
                    hk3 hk3Var2 = this.D0;
                    if (!hk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = nd6.M0(2131751987, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                ieVar.U = nd6.a0("ClearSearchSingleChatAlertText", null, 2131751986, up4.j(this.currentAccount, chat, false));
                            } else {
                                ieVar.U = nd6.a0("ClearSearchSingleChatAlertText", null, 2131751986, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                ieVar.U = nd6.a0("ClearSearchSingleChatAlertText", null, 2131751986, nd6.M0(2131745597, null));
                            } else {
                                ieVar.U = nd6.a0("ClearSearchSingleUserAlertText", null, 2131751984, rw2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            ieVar.U = nd6.a0("ClearSearchSingleUserAlertText", null, 2131751984, rw2.m(0, Y1.first_name, Y1.last_name));
                            E = fh3.E(r14.id);
                        }
                        alertDialog$Builder.j(nd6.M0(2131751988, null), new h12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        showDialog(ieVar);
                        TextView textView = (TextView) ieVar.c(-1);
                        if (textView != null) {
                            asb.X(textView, brb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    hk3Var = hk3Var2;
                }
                if (hk3Var == null || t99Var != (a0aVar = hk3Var.e0)) {
                    Object J = ((ml3) t99Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !e3() || !this.o2 || !getMessagesController().w2(dialog.id)) {
                                    A2(dialog.id, view);
                                    y5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.T0 == 1);
                                bundle.putBoolean("quote", this.P0);
                                bundle.putBoolean("reply_to", this.O0);
                                u2c u2cVar = new u2c(bundle);
                                u2cVar.M0 = this;
                                presentFragment(u2cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                B4(view);
                                return false;
                            }
                            if (!this.actionBar.z() || !H3(dialog)) {
                                h5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        C4(view, i, t99Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof rx8) || a0aVar.N(i)) ? 0L : ((rx8) view).getDialogId();
                    if (dialogId != 0) {
                        h5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        pj3 pj3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        pj3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / hm.L(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - hm.L(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-hm.L(81.0f)) - hm.L(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-hm.L(81.0f))) - hm.L(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                pj3 pj3Var2 = this.F0;
                pj3Var2.setClipTop((int) (hm.m - pj3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.w3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(hm.m);
        this.actionBar.getTitlesContainer().setPivotX(hm.L(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-hm.L(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return nd6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == getUserConfig().e()) {
                sb.append(nd6.M0(2131745597, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? fh3.k(i2, longValue) : fh3.r(i2, longValue));
            }
        }
        return nd6.a0(null, null, 2131745135, sb.toString());
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().m2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (aec.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new k13((byte) 12));
        bw5 I = bw5.I(this, view);
        if (arrayList.size() > 0) {
            if (I.y() > 0) {
                I.j();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = brb.i6;
                Drawable Y = brb.Y(getThemedColor(i3), 0, 0);
                wrb M = asb.M(i3);
                wqb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                asb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = aec.h(intValue).f();
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.q(f);
                mk3 mk3Var = new mk3(this, getParentActivity(), z);
                linearLayout.addView(mk3Var, dve.t(34, 34, 16, 12, 0, 0, 0));
                df0 df0Var = new df0(getParentActivity());
                if (z) {
                    df0Var.setScaleX(0.833f);
                    df0Var.setScaleY(0.833f);
                }
                df0Var.setRoundRadius(hm.L(16.0f));
                df0Var.getImageReceiver().d = intValue;
                df0Var.g(f, rc0Var);
                mk3Var.addView(df0Var, dve.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                asb.X(textView, brb.j5, getResourceProvider());
                textView.setText(nec.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, dve.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new af((Object) this, intValue, (Object) I, (byte) 7));
                I.q(linearLayout, dve.o(op7.F3, 48));
            }
        }
        ShapeDrawable b0 = brb.b0(hm.L(24.0f), getThemedColor(brb.d6));
        b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
        I.z.set(-hm.L(4.0f), -hm.L(4.0f), -hm.L(4.0f), -hm.L(4.0f));
        I.X(b0);
        I.b0(0.0f, -hm.L(4.0f));
        I.W(5);
        I.a0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        z8b v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        sj3 sj3Var = this.H3;
        if ((sj3Var != null && sj3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.z() || this.n2) {
            return;
        }
        seb sebVar = seb.H2;
        int i = 0;
        if ((sebVar != null && sebVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !F3() && v3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (F3()) {
            z2 = !v3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (v3 = v3()).g) != null && arrayList.size() > 0) || v3.I());
            z3 = v3().H();
        }
        this.M = z3;
        boolean z4 = this.H0;
        boolean z5 = z3 || z2;
        this.H0 = z5;
        if (z2 || z5) {
            this.F0.p(z, z5 != z4);
        }
        boolean z6 = this.H0;
        byte b = 2;
        int i2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.H0 && !isInPreviewMode()) {
                    this.F0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I0, this.H0 ? 1.0f : 0.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new cf0(this, (byte) 4));
                this.K.addListener(new wh2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(r53.f);
                this.K.start();
            } else {
                this.F0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.I0 = this.H0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.N) {
            this.N = z2;
            if (z2) {
                this.F0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.F0.setVisibility(0);
                float f = -this.O;
                float q3 = z2 ? 0.0f : q3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat2;
                ofFloat2.addUpdateListener(new gk3(this, f, z2, q3));
                this.J.addListener(new yj3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(r53.f);
                this.J.start();
                return;
            }
            this.L = z2;
            pj3 pj3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            pj3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -hm.L(81.0f);
                W4(-q3());
            } else {
                W4(0.0f);
            }
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i >= al3VarArr.length) {
                    break;
                }
                al3 al3Var = al3VarArr[i];
                if (al3Var != null) {
                    al3Var.a.requestLayout();
                }
                i++;
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                view2.requestLayout();
                this.fragmentView.invalidate();
            }
        }
    }

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + hm.L(9.0f) + hm.L(7.0f) + hm.L(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? hm.L(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((q49) ((rc0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            up5 up5Var = new up5(0, true, true);
            this.h4 = up5Var;
            up5Var.I = true;
            up5Var.a = this;
            up5Var.b = new lk3(this);
            getMediaDataController().z();
            getMessagesController().m3();
            getMessagesController().p3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(aec.h(this.currentAccount).e()));
        if (Y1 == null) {
            Y1 = aec.h(this.currentAccount).f();
        }
        if (Y1 == null) {
            return;
        }
        o22 o22Var = this.h4.c;
        if (o22Var != null) {
            o22Var.I0();
        }
        up5 up5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
        up5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ai3(this, (byte) 5), new ci3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        ee7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().U0().size() > 1 && getMessagesController().v2(x3);
        ok3 ok3Var = this.A0;
        if (z && ok3Var.getVisibility() == 0) {
            z2 = true;
        }
        ok3Var.m(z3, z2);
    }

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (N0 != null && !de2.l(N0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
        if (!nec.w(Y1)) {
            return false;
        }
        ArrayList l = ye7.t1(this.currentAccount).h4.l(-Y1.id);
        return (l == null || l.isEmpty()) && ye7.t1(this.currentAccount).h4.e(-Y1.id);
    }

    public final void G4() {
        if (this.R3) {
            ei5 ei5Var = this.q0;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            xy n = ye7.t1(this.currentAccount).P1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new j66(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                seb D = seb.D(getParentActivity(), this.currentAccount);
                D.y = new jj3(this);
                D.R(null);
                return;
            }
        }
        ei5 ei5Var2 = this.r0;
        if (ei5Var2 != null) {
            if (ei5Var2.W) {
                return;
            } else {
                hm.B2(ei5Var2);
            }
        }
        SpannableStringBuilder N2 = hm.N2(nd6.N0("StoriesPremiumHint2").replace('\n', ' '), brb.xj, 0, new ki3(this, (byte) 16), null);
        ei5 ei5Var3 = new ei5(getParentActivity(), 2);
        ei5Var3.r(8.0f);
        ei5Var3.d = 8000L;
        ei5Var3.j(true);
        ei5Var3.q(true);
        ei5Var3.h = hm.q.x - hm.L(148.0f);
        ei5Var3.u(N2);
        ei5Var3.o(1.0f, -40.0f);
        ei5Var3.i(getThemedColor(brb.wj));
        this.r0 = ei5Var3;
        ei5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, dve.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.r0.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.U1) {
            int i5 = ye7.t5;
            if ((i & 131072) == 0) {
                return;
            }
        }
        if (this.isPaused) {
            return;
        }
        int i6 = 0;
        while (i6 < 3) {
            if (i6 == 2) {
                hk3 hk3Var = this.D0;
                recyclerView = hk3Var != null ? hk3Var.b0 : null;
            } else {
                al3[] al3VarArr = this.f0;
                if (al3VarArr != null) {
                    xk3 xk3Var = i6 < al3VarArr.length ? al3VarArr[i6].a : null;
                    if (xk3Var != null) {
                        r6 = al3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = xk3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = ye7.t5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof xg3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            xg3 xg3Var = (xg3) childAt;
                            int i9 = ye7.t5;
                            if ((i & i4) != 0) {
                                xg3Var.c0(this.actionBar.z(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                xg3Var.e0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (xg3Var.k0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && hm.O1()) {
                                    i2 = i6;
                                    xg3Var.setDialogSelected(xg3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    xg3Var.e0(arrayList.contains(Long.valueOf(xg3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof xdc)) {
                                    ((xdc) childAt).i(i);
                                } else if (childAt instanceof rx8) {
                                    rx8 rx8Var = (rx8) childAt;
                                    rx8Var.C(i);
                                    if (arrayList != null) {
                                        rx8Var.y(arrayList.contains(Long.valueOf(rx8Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof u99)) {
                                    u99 u99Var = (u99) childAt;
                                    childCount = u99Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = u99Var.getChildAt(i3);
                                        if (childAt2 instanceof yh5) {
                                            ((yh5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof xdc)) {
                        }
                        if (!this.U1) {
                            u99 u99Var2 = (u99) childAt;
                            childCount = u99Var2.getChildCount();
                            while (i3 < childCount) {
                            }
                        }
                        i8++;
                        i6 = i2;
                        i4 = 131072;
                    }
                }
            }
            i2 = i6;
            i6 = i2 + 1;
            i4 = 131072;
        }
    }

    public final void H2() {
        int themedColor;
        yl8 yl8Var;
        ej3 ej3Var;
        a0a a0aVar;
        srb srbVar;
        hk3 hk3Var = this.D0;
        if (hk3Var != null && (a0aVar = hk3Var.e0) != null && (srbVar = a0aVar.l0) != null) {
            int childCount = srbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = srbVar.getChildAt(i);
                if (childAt instanceof yh5) {
                    yh5 yh5Var = (yh5) childAt;
                    rc0 rc0Var = yh5Var.c;
                    boolean D = fh3.D(yh5Var.f);
                    int i2 = yh5Var.h;
                    if (D) {
                        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(yh5Var.f));
                        yh5Var.e = Y1;
                        rc0Var.q(Y1);
                    } else {
                        rc0Var.p(ye7.t1(i2).N0(Long.valueOf(-yh5Var.f)));
                        yh5Var.e = null;
                    }
                    yh5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i3 >= al3VarArr.length) {
                    break;
                }
                al3 al3Var = al3VarArr[i3];
                if (al3Var != null && (ej3Var = al3Var.n) != null) {
                    ej3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.J(getThemedColor(brb.G8), true);
            this.actionBar.K(getThemedColor(brb.E8), false, true);
            this.actionBar.K(getThemedColor(brb.F8), true, true);
            this.actionBar.L(getThemedColor(brb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(brb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            um umVar = this.F3;
            if (umVar != null) {
                umVar.k(Integer.valueOf(themedColor2));
            }
            zn znVar = this.G3;
            if (znVar != null) {
                znVar.setColor(themedColor2);
            }
        }
        am3 am3Var = this.O1;
        if (am3Var != null) {
            brb.F1(am3Var.getBackground(), brb.w0(null, brb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(brb.v8));
        }
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.updateColors();
        }
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            jm0 jm0Var = ok3Var.G0;
            if (jm0Var != null) {
                jm0Var.updateColors();
            }
            jp0 jp0Var = ok3Var.A0;
            if (jp0Var != null) {
                jp0Var.e();
            }
            ok3Var.invalidate();
        }
        xi4 xi4Var = this.c0;
        if (xi4Var != null) {
            xi4Var.updateColors();
        }
        hk3 hk3Var2 = this.D0;
        if (hk3Var2 != null && (yl8Var = hk3Var2.s0) != null) {
            yl8Var.c();
        }
        wlc wlcVar = this.b0;
        if (wlcVar != null) {
            wlcVar.updateColors();
        }
        wy9 wy9Var = this.a0;
        if (wy9Var != null) {
            wy9Var.updateColors();
        }
        if (this.L0 != null) {
            int p = co2.p(getThemedColor(brb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (!z) {
                tbVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) tbVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.L0.getForeground()).setColor(p);
            }
        }
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.updateColors();
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.updateColors();
        }
        int i4 = brb.d6;
        this.t4.a(getThemedColor(i4));
        el3 el3Var = this.L1;
        if (el3Var != null) {
            el3Var.updateColors();
        }
        dl3 dl3Var = this.M1;
        if (dl3Var != null) {
            dl3Var.setColor(brb.w0(null, i4, false));
        }
        gj3 gj3Var = this.J1;
        if (gj3Var != null) {
            gj3Var.updateColors();
        }
        gj3 gj3Var2 = this.H1;
        if (gj3Var2 != null) {
            gj3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            pj3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(brb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        nk3 nk3Var = this.Y;
        if (nk3Var != null) {
            nk3Var.updateColors();
        }
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            ee7 ee7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.z() || this.actionBar.A(null))) {
                ee7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (ee7Var == null) {
                return dialog.pinned;
            }
            if (ee7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(al3 al3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat b1;
        if (al3Var != null && dialog != null) {
            if (!getMessagesController().q4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(al3Var)) {
                    return true;
                }
                ee7 s3 = s3(al3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = ye7.t5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (fh3.B(j) && (b1 = ye7.t1(i3).b1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = b1.user_id;
                        }
                        if (!s3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean H5(long j) {
        TLRPC.Chat N0;
        ij3 ij3Var;
        if ((this.U0 <= 1 && ((ij3Var = this.D1) == null || ij3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !fh3.y(j) || (N0 = getMessagesController().N0(Long.valueOf(-j))) == null || de2.N(N0) || !N0.slowmode_enabled) {
            return true;
        }
        jk.r0(this, nd6.M0(2131745006, null), nd6.M0(2131744998, null), null);
        return false;
    }

    public final void I2() {
        hm.d3(new ai3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().v2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(al3 al3Var) {
        if (al3Var == null) {
            return false;
        }
        if (K3(al3Var)) {
            return true;
        }
        ee7 s3 = s3(al3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = ye7.t5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(al3 al3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int q3 = q3();
        int r3 = r3();
        if (i == 0 || i == q3 || i == r3 || !al3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (r3 >= i || i >= q3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / hm.L(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            kq kqVar = al3Var.b;
            if (i2 < f) {
                kqVar.z(-i);
                return true;
            }
            kqVar.z(r3 - i);
            return true;
        }
        int L = hm.L(48.0f);
        int i3 = i - r3;
        int i4 = L / 2;
        kq kqVar2 = al3Var.b;
        if (i3 < i4) {
            kqVar2.z(-i3);
            return true;
        }
        kqVar2.z(L - i3);
        return true;
    }

    public final boolean J3() {
        return this.E2 == null && this.p2 == null;
    }

    public final void J4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (de2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().Y1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (hm.O1()) {
            getNotificationCenter().k(op7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!fh3.y(j)) {
            if (!fh3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131745292, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                ieVar.U = nd6.M0(2131743711, null);
            } else if (i3 != 0) {
                ieVar.U = nd6.M0(2131746871, null);
            } else {
                ieVar.U = nd6.M0(2131748826, null);
            }
            alertDialog$Builder.g(nd6.M0(2131747526, null), null);
            showDialog(ieVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
        if (!de2.T(N0) || N0.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat N02 = ye7.t1(this.currentAccount).N0(Long.valueOf(j2));
            if ((de2.n(N02) || N02.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = nd6.M0(2131745292, null);
        ie ieVar2 = alertDialog$Builder2.a;
        ieVar2.S = M02;
        int i4 = this.V0;
        if (i4 == 3) {
            ieVar2.U = nd6.M0(2131743712, null);
        } else if (i4 == 2) {
            ieVar2.U = nd6.M0(2131746282, null);
        } else {
            ieVar2.U = nd6.M0(2131752382, null);
        }
        alertDialog$Builder2.g(nd6.M0(2131747526, null), null);
        showDialog(ieVar2);
        return false;
    }

    public final boolean K3(al3 al3Var) {
        return al3Var != null && I3(al3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void K4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        /*
            Method dump skipped, instructions count: 2673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(boolean z) {
        qp2 qp2Var;
        TLRPC.ChatFull chatFull;
        el3 el3Var = this.L1;
        if (el3Var == null || (qp2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        el3Var.j(qp2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(nd6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void L3() {
        c31 c31Var = new c31(getParentActivity(), this.resourceProvider);
        c31Var.h(R.raw.email_check_inbox, new String[0]);
        c31Var.b.setText(nd6.M0(2131742410, null));
        v31.g(this, c31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, ee7 ee7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (ee7Var != null) {
            int i5 = ee7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            U4(true, true);
            I2();
            if (this.T1 != null) {
                for (int i7 = 0; i7 < this.T1.size(); i7++) {
                    if (((TLRPC.Dialog) this.T1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (ee7Var != null) {
            LongSparseIntArray longSparseIntArray = ee7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(ee7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
            if (z3) {
                if (this.T0 != 10) {
                    B3(false);
                }
                R4(true, false);
            } else {
                ArrayList o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= o3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) o3.get(i8)).id == j) {
                        i6 = i8;
                        break;
                    }
                    i8++;
                }
            }
        }
        if (z3) {
            return;
        }
        if (i2 >= 0) {
            ArrayList arrayList = this.T1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i2));
                this.f0[0].y.D();
                this.f0[0].b(true);
                al3 al3Var = this.f0[0];
                bj3 bj3Var = al3Var.c;
                if (al3Var.s == 0 && y3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                bj3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                hm.d3(new ai3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (getMessagesController().U1.get(r14.Y2) != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0113 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(al3 al3Var) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int K0 = al3Var.c.K0();
        int M0 = al3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        ok3 ok3Var = this.A0;
        if (ok3Var != null && ok3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            xa9 L = al3Var.a.L(M0);
            boolean z5 = L != null && L.f == 11;
            this.d2 = z5;
            if (z5) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i2 = al3Var.s;
        if (i2 == 7 || i2 == 8) {
            ArrayList U0 = getMessagesController().U0();
            int i3 = al3Var.h;
            if (i3 >= 0 && i3 < U0.size()) {
                int i4 = ((ee7) U0.get(al3Var.h)).g;
                int i5 = ye7.t5;
                if ((i4 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, al3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().U1.get(1)))) {
                    boolean z6 = getMessagesController().U1.get(1);
                    boolean z7 = !z6;
                    z = (z6 && getMessagesController().V1.get(1)) ? false : true;
                    z2 = z7;
                    if (abs > 0 || M0 < o3(this.currentAccount, al3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = al3Var.s) == 7 || i == 8 || K3(al3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z) {
                            hm.c3(new Runnable() { // from class: pi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bl3 bl3Var = bl3.this;
                                    if (z3) {
                                        bl3Var.getMessagesController().e3(bl3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        bl3Var.getMessagesController().e3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z8 = getMessagesController().U1.get(this.Y2);
                    boolean z9 = !z8;
                    if (z8) {
                        if (getMessagesController().V1.get(this.Y2)) {
                            z4 = z9;
                            z3 = false;
                            if (z3) {
                            }
                            hm.c3(new Runnable() { // from class: pi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bl3 bl3Var = bl3.this;
                                    if (z3) {
                                        bl3Var.getMessagesController().e3(bl3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        bl3Var.getMessagesController().e3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                    }
                    z4 = z9;
                    z3 = true;
                    if (z3) {
                    }
                    hm.c3(new Runnable() { // from class: pi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            bl3 bl3Var = bl3.this;
                            if (z3) {
                                bl3Var.getMessagesController().e3(bl3Var.Y2, -1, 100, z4, null);
                            }
                            if (z) {
                                bl3Var.getMessagesController().e3(1, -1, 100, z2, null);
                            }
                        }
                    });
                }
            }
        }
        z = false;
        z2 = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        hm.c3(new Runnable() { // from class: pi3
            @Override // java.lang.Runnable
            public final void run() {
                bl3 bl3Var = bl3.this;
                if (z3) {
                    bl3Var.getMessagesController().e3(bl3Var.Y2, -1, 100, z4, null);
                }
                if (z) {
                    bl3Var.getMessagesController().e3(1, -1, 100, z2, null);
                }
            }
        });
    }

    public final void M3(int i) {
        ebc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = rs0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.S2(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof s67) {
            s67 s67Var = (s67) obj;
            Bundle bundle = new Bundle();
            long B0 = s67.B0(s67Var.k);
            TLRPC.Message message = s67Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", s67.B0(message));
            } else {
                bundle.putLong("chat_id", -s67.B0(message));
            }
            bundle.putInt("message_id", s67Var.e1());
            zv1 zv1Var = new zv1(bundle);
            C3(zv1Var, s67Var);
            presentFragment(zv1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(brb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / op7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        X2();
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        Object obj;
        vz9 vz9Var = this.D0.r0;
        if (i < vz9Var.a0 || i >= vz9Var.b0) {
            obj = Boolean.FALSE;
        } else {
            ebc G = vz9Var.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = nd6.M0(2131754141, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.a0(null, null, 2131754140, "\"" + nec.r(user) + "\"");
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.j(nd6.M0(2131746016, null), new t82((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        al3[] al3VarArr = this.f0;
        if (al3VarArr != null && !this.U1) {
            for (al3 al3Var : al3VarArr) {
                if (al3Var.getVisibility() == 0) {
                    if (z) {
                        zi3 zi3Var = al3Var.y;
                        zi3Var.D();
                        zi3Var.A = true;
                    }
                    al3Var.b(z);
                    M2(al3Var);
                }
            }
        }
        ok3 ok3Var = this.A0;
        if (ok3Var == null || ok3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void O2() {
        if (this.f0 == null) {
            return;
        }
        int F2 = F2();
        int i = 0;
        while (true) {
            al3[] al3VarArr = this.f0;
            if (i >= al3VarArr.length) {
                return;
            }
            al3 al3Var = al3VarArr[i];
            if (al3Var != null) {
                xk3 xk3Var = al3Var.a;
                xk3Var.setPadding(0, xk3Var.g3, 0, F2);
            }
            i++;
        }
    }

    public final void O3(al3 al3Var, View view, int i) {
        int i2;
        if (view instanceof h75) {
            return;
        }
        boolean z = view instanceof xg3;
        if (z) {
            xg3 xg3Var = (xg3) view;
            if (xg3Var.o2) {
                i5(xg3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            D4(view, i, 0.0f, al3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof tnb)) {
            al3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = ht2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            re5 re5Var = new re5(l);
            re5Var.Z = new cj3(this);
            presentFragment(re5Var);
            return;
        }
        if ((view instanceof am3) && ((i2 = al3Var.s) == 7 || i2 == 8)) {
            kl3 kl3Var = (kl3) al3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (kl3Var == null || kl3Var.a != 17) ? null : kl3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                ee7 ee7Var = getMessagesController().N[al3Var.s - 7];
                if (ee7Var != null) {
                    int i5 = ee7Var.a;
                    so4 so4Var = new so4(this, false);
                    so4Var.T1 = -1;
                    so4Var.X1 = "";
                    so4Var.Y1 = new ArrayList();
                    so4Var.a2 = "";
                    so4Var.c2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    so4Var.d2 = arrayList;
                    so4Var.u2 = -1;
                    so4Var.x2 = -5;
                    so4Var.T1 = i5;
                    so4Var.V1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    so4Var.b2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((ee7) arrayList2.get(i4)).a == i5) {
                                so4Var.X1 = ((ee7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    so4Var.b1();
                    showDialog(so4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.z() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((xg3) view).Z1;
            hm.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, al3Var.d);
    }

    public final void O4(al3 al3Var) {
        int i;
        if (al3Var.getVisibility() != 0) {
            return;
        }
        int i2 = al3Var.d.w;
        if (al3Var.s == 0 && y3() && al3Var.a.getChildCount() == 0 && al3Var.w == 2) {
            ((v66) al3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        al3Var.d.getClass();
        al3Var.d.Q();
        int b = al3Var.d.b();
        if (b == 1 && i2 == 1 && al3Var.d.d(0) == 5) {
            al3Var.b(true);
        } else {
            al3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                al3Var.E.b(i2);
            }
        }
        try {
            al3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? al3Var.x : null);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        M2(al3Var);
    }

    public final void P2() {
        db2 db2Var = this.A1;
        if (db2Var != null) {
            db2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + hm.L(9.0f) + hm.L(7.0f));
        }
    }

    public final void P3() {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (ye7.t1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(ht2.l("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.E2 != null) {
            ArrayList arrayList = this.K2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(mh7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void P4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -r3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(r53.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Q2() {
        al3 al3Var;
        float p3 = p3(true);
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            boolean z = ok3Var.getAlpha() != p3;
            float R1 = hm.R1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(R1);
            this.A0.setScaleY(R1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (al3Var = this.f0[0]) != null) {
                al3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        ye7.t1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        gh4 gh4Var;
        ok3 ok3Var = this.A0;
        if (ok3Var == null) {
            s5(true, true);
            ok3Var = this.A0;
            if (ok3Var == null) {
                return;
            }
        }
        int tabsCount = ok3Var.getTabsCount() - 1;
        ArrayList U0 = getMessagesController().U0();
        int i2 = 0;
        while (true) {
            if (i2 >= U0.size()) {
                break;
            }
            if (((ee7) U0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        ok3 ok3Var2 = this.A0;
        if (tabsCount < 0) {
            ok3Var2.getClass();
        } else if (tabsCount < ok3Var2.getTabsCount()) {
            gh4Var = (gh4) ok3Var2.h.get(tabsCount);
            if (gh4Var != null) {
                ok3 ok3Var3 = this.A0;
                ArrayList arrayList = ok3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                ok3Var3.i((gh4) b10.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            al3[] al3VarArr = this.f0;
            if (al3VarArr == null || al3VarArr.length <= 0 || al3VarArr[0].h != gh4Var.a) {
                this.A0.i(gh4Var, tabsCount);
                return;
            }
            return;
        }
        gh4Var = null;
        if (gh4Var != null) {
        }
    }

    public final void R2() {
        float f = this.n.e;
        float R1 = hm.R1(0.2f, 1.0f, f);
        kj3 kj3Var = this.E1;
        if (kj3Var != null) {
            kj3Var.setScaleX(R1);
            this.E1.setScaleY(R1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        db2 db2Var = this.A1;
        if (db2Var != null) {
            db2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void R3(ie[] ieVarArr) {
        mq2.e(ieVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        sj3 sj3Var = this.H3;
        if (sj3Var == null || !sj3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -hm.L(81.0f);
            al3[] al3VarArr = this.f0;
            if (!z) {
                al3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                ey6 ey6Var = al3VarArr[0].r;
                ey6Var.b = 1;
                ey6Var.m(i, i2, false, false);
                P4();
            }
        }
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float t3 = 1.0f - t3();
        br4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final void S3(ie ieVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (tLObject == null) {
            jk.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(op7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        ju juVar = new ju((Object) this, j, (byte) 14);
        Pattern pattern = jk.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = aec.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            asb.X(textView, brb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((nd6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.s(hm.L(12.0f));
            df0 df0Var = new df0(parentActivity);
            df0Var.setRoundRadius(hm.L(20.0f));
            frameLayout.addView(df0Var, dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            te4.w(textView2, brb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((nd6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(nd6.M0(2131748967, null));
            boolean z = nd6.a0;
            frameLayout.addView(textView2, dve.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                rc0Var.p(chat);
                df0Var.g(chat, rc0Var);
            } else if (nec.B(user)) {
                rc0Var.p = 0.8f;
                rc0Var.f(12);
                df0Var.n(null, null, rc0Var, user);
            } else if (user.id == e2) {
                rc0Var.p = 0.8f;
                rc0Var.f(1);
                df0Var.n(null, null, rc0Var, user);
            } else {
                rc0Var.p = 1.0f;
                rc0Var.q(user);
                df0Var.g(user, rc0Var);
            }
            textView.setText(hm.S2(str));
            alertDialog$Builder.j(nd6.M0(2131748987, null), new m0(juVar, (byte) 12));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        lz9 lz9Var = this.Z;
        if (lz9Var != null) {
            lz9Var.b(true);
        }
        nk3 nk3Var = this.Y;
        if (nk3Var != null) {
            nk3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        br4.d(this.h0, yqb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void T3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        a3();
        S2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void T4(float f) {
        this.d0 = f;
        for (al3 al3Var : this.f0) {
            xk3 xk3Var = al3Var.a;
            for (int i = 0; i < xk3Var.getChildCount(); i++) {
                View childAt = xk3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= al3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        br4.d(this.g0, yqb.C(rha.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void U3() {
        if (this.f0 == null) {
            return;
        }
        if (this.U1 || this.isPaused) {
            this.S3 = true;
            return;
        }
        this.S3 = false;
        getMessagesController().i5(null);
        N4(false);
    }

    public final void U4(boolean z, boolean z2) {
        if (this.f0 == null || this.U1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.T1 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
        } else {
            this.T1 = null;
        }
        this.U1 = z;
        al3 al3Var = this.f0[0];
        al3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = al3Var.a.e0();
        al3[] al3VarArr = this.f0;
        if (e0) {
            al3VarArr[0].a.post(new ai3(this, b));
        } else {
            al3VarArr[0].d.f();
        }
    }

    public final void V2() {
        br4.d(this.k0, yqb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            pj3Var.invalidate();
        }
    }

    public final void V3(int i, bw5 bw5Var) {
        if (this.currentAccount != i) {
            bw5Var.u();
            if (getParentActivity() == null) {
                return;
            }
            vk3 vk3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            ij3 ij3Var = this.D1;
            CharSequence fieldText = ij3Var != null ? ij3Var.getFieldText() : null;
            launchActivity.N0(i);
            bl3 bl3Var = new bl3(this.arguments);
            bl3Var.E2 = vk3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    bl3Var.Y4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        bl3Var.H2 = null;
                    } else {
                        bl3Var.H2 = charSequence;
                        bl3Var.G2 = null;
                        bl3Var.F2 = null;
                        if (bl3Var.D1 != null) {
                            bl3Var.D2(fieldText);
                        } else {
                            bl3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                bl3Var.F2 = null;
            } else {
                bl3Var.F2 = arrayList;
                bl3Var.G2 = null;
                bl3Var.O2 = false;
                if (bl3Var.D1 != null) {
                    bl3Var.D2(fieldText);
                } else {
                    bl3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(bl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        al3 al3Var;
        if (rha.o() <= 1 || !ga6.e(32768)) {
            return;
        }
        al3[] al3VarArr = this.f0;
        if (z) {
            if (al3VarArr != null && (al3Var = al3VarArr[0]) != null) {
                al3Var.setLayerType(2, null);
                this.f0[0].setClipChildren(false);
                this.f0[0].setClipToPadding(false);
                this.f0[0].a.setClipChildren(false);
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setLayerType(2, null);
            }
            View view = this.fragmentView;
            if (view != null) {
                ((ViewGroup) view).setClipChildren(false);
                this.fragmentView.requestLayout();
                return;
            }
            return;
        }
        if (al3VarArr != null) {
            int i = 0;
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i >= al3VarArr2.length) {
                    break;
                }
                al3 al3Var2 = al3VarArr2[i];
                if (al3Var2 != null) {
                    al3Var2.setLayerType(0, null);
                    al3Var2.setClipChildren(true);
                    al3Var2.setClipToPadding(true);
                    al3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            pj3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, el6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        sj3 sj3Var;
        tb tbVar;
        ok3 ok3Var;
        if (!this.s3 && (((sj3Var = this.H3) == null || !sj3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((ok3Var = this.A0) == null || !ok3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                ok3 ok3Var2 = this.A0;
                boolean z2 = ok3Var2 == null || ok3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                ok3 ok3Var3 = this.A0;
                boolean z3 = ok3Var3 == null || ok3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                rha.m(this.currentAccount);
                if (!z) {
                    return z2;
                }
                if (!z3 || z2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void W2() {
        br4.d(this.m0, yqb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void W3() {
        ye7.t1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        al3[] al3VarArr = this.f0;
        if (al3VarArr != null) {
            int paddingTop = al3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i >= al3VarArr2.length) {
                    break;
                }
                al3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        v31 v31Var = this.q3;
        if (v31Var != null) {
            v31Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            zn znVar = this.G3;
            float f2 = (int) f;
            float f3 = znVar.f;
            znVar.h = f2;
            znVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(owe.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    @Override // v94
    public final void X(float f, int i) {
        r7 r7Var;
        if (i != 3 || (r7Var = this.m0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (rha.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = iu6.d0(this.currentAccount).E;
            String p0 = PremiumPreviewFragment.p0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(p0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    ad4.G(this.currentAccount).X(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void X2() {
        tb tbVar;
        boolean z = !this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        a54 a54Var = this.K3;
        if (a54Var != null) {
            ((fl6) a54Var.b).E.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            ye7.t1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            q5();
        }
    }

    public final void X4(float f) {
        this.z1 = f;
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (rha.o() != 0) {
            ga6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        br4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            K4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().j0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        ye7 messagesController = getMessagesController();
        messagesController.j0 = false;
        messagesController.getNotificationCenter().k(op7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || o3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
            return;
        }
        this.f0[0].a.setEmptyView(null);
        this.f0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void Y4(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.G2 = null;
            this.H2 = null;
            return;
        }
        this.G2 = str;
        this.H2 = null;
        this.F2 = null;
        if (this.D1 != null) {
            D2(charSequence);
        } else {
            this.b4 = charSequence;
        }
    }

    public final void Z2() {
        String M0 = nd6.M0(t3() > 0.5f ? 2131745402 : 2131745509, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        A3(false);
        if (i == 103 && de2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || de2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.Y2) != 0 && o3(this.currentAccount, this.f0[0].s, i4, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            U4(true, true);
            if (this.T1 != null) {
                i3 = 0;
                while (i3 < this.T1.size()) {
                    if (((TLRPC.Dialog) this.T1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            I2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView w3 = w3();
        if (w3 != null) {
            w3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: ni3
                @Override // java.lang.Runnable
                public final void run() {
                    bl3.this.J4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((TLRPC.Dialog) arrayList2.get(i6)).id == j) {
                i5 = i6;
                break;
            }
            i6++;
        }
        if (i == 102) {
            if (i2 < 0 || i5 >= 0 || (arrayList = this.T1) == null) {
                U4(false, true);
                return;
            }
            arrayList.remove(i2);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void Z4(float f) {
        if (rha.o() <= 0) {
            boolean z = f21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (rha.o() > 1 && ga6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-hm.L(40.0f));
                pj3 pj3Var = this.F0;
                if (pj3Var != null) {
                    pj3Var.setTranslationX(f2);
                }
                nk3 nk3Var = this.Y;
                if (nk3Var != null) {
                    nk3Var.setTranslationX(f2);
                }
                sj3 sj3Var = this.H3;
                if (sj3Var == null || sj3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -hm.L(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            pj3 pj3Var2 = this.F0;
            if (pj3Var2 != null) {
                pj3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            nk3 nk3Var2 = this.Y;
            if (nk3Var2 != null) {
                nk3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            sj3 sj3Var2 = this.H3;
            if (sj3Var2 == null || sj3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.E) {
                this.H3.getFragmentView().setScaleX(f6);
                this.H3.getFragmentView().setScaleY(f6);
                this.H3.getFragmentView().setTranslationX(f5);
            }
            this.H3.getFragmentView().setPivotX(0.0f);
            this.H3.getFragmentView().setPivotY(0.0f);
        }
    }

    public final void a3() {
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - owe.a(((-this.O) - r3()) / hm.L(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - t3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", aec.h(this.currentAccount).e());
        presentFragment(new zv1(bundle));
    }

    public final void a5(al3 al3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            al3Var.a.setViewsOffset(f);
            al3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= hm.L(90.0f) || this.V) {
                return;
            }
            pj3 pj3Var = this.F0;
            ValueAnimator valueAnimator = pj3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                pj3Var.i(pj3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().u(new ki3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Zk));
        hashSet.add(Integer.valueOf(brb.Yk));
        hashSet.add(Integer.valueOf(brb.dl));
        hashSet.add(Integer.valueOf(brb.cl));
        hashSet.add(Integer.valueOf(brb.bl));
        hashSet.add(Integer.valueOf(brb.al));
        hashSet.add(Integer.valueOf(brb.Ti));
        hashSet.add(Integer.valueOf(brb.g8));
        hashSet.add(Integer.valueOf(brb.Ne));
        hashSet.add(Integer.valueOf(brb.Jj));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Me));
        hashSet.add(Integer.valueOf(brb.Le));
        hashSet.add(Integer.valueOf(brb.Ke));
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.T8));
        hashSet.add(Integer.valueOf(brb.f9));
        hashSet.add(Integer.valueOf(brb.W8));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.U8));
        hashSet.add(Integer.valueOf(brb.S9));
        hashSet.add(Integer.valueOf(brb.R9));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.e9));
        hashSet.add(Integer.valueOf(brb.d9));
        hashSet.add(Integer.valueOf(brb.c9));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.M7));
        hashSet.add(Integer.valueOf(brb.N7));
        hashSet.add(Integer.valueOf(brb.h9));
        hashSet.add(Integer.valueOf(brb.n9));
        hashSet.add(Integer.valueOf(brb.l9));
        hashSet.add(Integer.valueOf(brb.Y8));
        hashSet.add(Integer.valueOf(brb.o9));
        hashSet.add(Integer.valueOf(brb.j9));
        hashSet.add(Integer.valueOf(brb.k9));
        hashSet.add(Integer.valueOf(brb.L7));
        hashSet.add(Integer.valueOf(brb.b8));
        hashSet.add(Integer.valueOf(brb.a8));
        hashSet.add(Integer.valueOf(brb.Z7));
        hashSet.add(Integer.valueOf(brb.Y7));
        hashSet.add(Integer.valueOf(brb.X7));
        hashSet.add(Integer.valueOf(brb.W7));
        hashSet.add(Integer.valueOf(brb.V7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.K7));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.p6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.qk));
        hashSet.add(Integer.valueOf(brb.Z5));
        hashSet.add(Integer.valueOf(brb.B9));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.y9));
        hashSet.add(Integer.valueOf(brb.x9));
        hashSet.add(Integer.valueOf(brb.w9));
        hashSet.add(Integer.valueOf(brb.v9));
        hashSet.add(Integer.valueOf(brb.u9));
        hashSet.add(Integer.valueOf(brb.t9));
        hashSet.add(Integer.valueOf(brb.s9));
        hashSet.add(Integer.valueOf(brb.r9));
        hashSet.add(Integer.valueOf(brb.q9));
        hashSet.add(Integer.valueOf(brb.p9));
        hashSet.add(Integer.valueOf(brb.i9));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.b9));
        hashSet.add(Integer.valueOf(brb.a9));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.U9));
        hashSet.add(Integer.valueOf(brb.T9));
        hashSet.add(Integer.valueOf(brb.yi));
        hashSet.add(Integer.valueOf(brb.I5));
        hashSet.add(Integer.valueOf(brb.E8));
        hashSet.add(Integer.valueOf(brb.G8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float R1 = hm.R1(0.98f, 1.0f, f);
            this.a0.setScaleX(R1);
            this.a0.setScaleY(R1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        wlc wlcVar = this.b0;
        fn0 fn0Var = this.s;
        if (wlcVar != null) {
            float f2 = 1.0f - fn0Var.e;
            wlcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        xi4 xi4Var = this.c0;
        if (xi4Var != null) {
            float f3 = fn0Var.e;
            xi4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        iu6 d0 = iu6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new u97((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ys ysVar = new ys(getParentActivity(), this.currentAccount, getResourceProvider(), new ye3(this, r1, (byte) 3), new ke3(r1, (byte) 2));
        my0 i = um8.i(getParentActivity(), false, 1, getResourceProvider());
        i.O = ysVar;
        i.U0 = (byte) 49;
        i.show();
        my0[] my0VarArr = {i};
        i.L(brb.h5);
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = hm.n;
        int measuredHeight = this.actionBar.getMeasuredHeight() + hm.L(this.a) + (this.b0 != null ? hm.L(50.0f) : 0);
        el3 el3Var = this.L1;
        int c = measuredHeight + (el3Var != null ? (int) el3Var.c(hm.L(7.0f)) : 0);
        hk3 hk3Var = this.D0;
        SparseArray sparseArray = hk3Var.h;
        hk3Var.X0 = c;
        hk3Var.Y0 = i;
        az9 az9Var = hk3Var.b0;
        if (z) {
            az9Var.s1(0, c, 0, i);
        } else {
            az9Var.setPadding(0, c, 0, i);
        }
        hk3Var.P0.j(hk3Var.X0, hk3Var.Y0, z);
        uz9 uz9Var = hk3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uz9Var.getLayoutParams();
        int i2 = marginLayoutParams.topMargin;
        int i3 = hk3Var.X0;
        if (i2 != i3 || marginLayoutParams.bottomMargin != hk3Var.Y0) {
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = hk3Var.Y0;
            uz9Var.requestLayout();
        }
        h0a.R(hk3Var.i0, hk3Var.l0, hk3Var.X0, hk3Var.Y0, z);
        h0a.R(hk3Var.n0, hk3Var.q0, hk3Var.X0, hk3Var.Y0, z);
        h0a.R(hk3Var.u0, hk3Var.x0, hk3Var.X0, hk3Var.Y0, z);
        yl8 yl8Var = hk3Var.s0;
        int i4 = hk3Var.X0;
        int i5 = hk3Var.Y0;
        yl8Var.setClipToPadding(false);
        scc sccVar = yl8Var.c;
        yl8Var.K = z;
        yl8Var.setPadding(0, i4, 0, i5);
        if (z) {
            sccVar.s1(0, i4, 0, i5);
        } else {
            sccVar.setPadding(0, i4, 0, i5);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sccVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i4;
        marginLayoutParams2.bottomMargin = -i5;
        yl8Var.K = false;
        sy9 sy9Var = hk3Var.J0;
        if (sy9Var != null) {
            sy9Var.b(hk3Var.X0, hk3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) sparseArray.valueAt(i6);
            if (view instanceof fi4) {
                ((fi4) view).j(hk3Var.X0, hk3Var.Y0, z);
            }
        }
        for (int i7 = 0; i7 < hk3Var.getChildCount(); i7++) {
            if (hk3Var.getChildAt(i7) instanceof fi4) {
                ((fi4) hk3Var.getChildAt(i7)).j(hk3Var.X0, hk3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ye7.t1(this.currentAccount).p1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new fo0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c5(xg3 xg3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        bl3 bl3Var;
        char c;
        long j3;
        ee7 ee7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        bl3 bl3Var2;
        long j4;
        boolean z3;
        int i2;
        boolean z4;
        Object[] objArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        final long j5;
        int i7;
        boolean z5;
        int i8;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
        ArrayList arrayList2;
        ak3 ak3Var;
        a8 a8Var;
        boolean z6;
        final bl3 bl3Var3 = this;
        int i9 = op7.s;
        boolean Y = de2.Y(xg3Var.h2);
        byte b2 = 0;
        if (!xg3Var.W()) {
            long dialogId = xg3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = xg3Var.getMessageId();
            if (!fh3.B(dialogId)) {
                if (fh3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (bl3Var3.a3 == 0 || ((b = mq2.b(bl3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat N0 = bl3Var3.getMessagesController().N0(Long.valueOf(-dialogId));
                        if (messageId == 0 || N0 == null || N0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -N0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = bl3Var3.a3 == j && bl3Var3.getMessagesController().m4.P0.f && bl3Var3.getMessagesController().L0 && bl3Var3.getMessagesController().G0 != null && bl3Var3.getMessagesController().G0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(bl3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    ak3 ak3Var2 = new ak3(bl3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(bl3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    ak3Var2.addView(linearLayout3);
                    int size = bl3Var3.getMessagesController().G0.size();
                    int i10 = 0;
                    a8 a8Var2 = null;
                    while (i10 < size) {
                        final ee7 ee7Var2 = (ee7) bl3Var3.getMessagesController().G0.get(i10);
                        if (ee7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = ee7Var2.a(k5.a(bl3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList E0 = gi4.E0(bl3Var3, ee7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, bl3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = ee7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable A5 = s67.A5(uw3.m(str, paint.getFontMetricsInt(), false, null, 0), ee7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(ee7Var2.n ? 26 : 0);
                            a8Var3.j(A5, 0, new to4(bl3Var3.getParentActivity(), R.drawable.msg_folders, ee7Var2.m));
                            a8Var3.getTextView().setEmojiColor(bl3Var3.getThemedColor(brb.Fi));
                            a8Var3.setMinimumWidth(op7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            ak3Var = ak3Var2;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: ti3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    ee7 ee7Var3 = ee7Var2;
                                    LongSparseIntArray longSparseIntArray = ee7Var3.j;
                                    bl3 bl3Var4 = bl3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = E0;
                                    long j7 = j5;
                                    if (z8) {
                                        ee7Var3.h.remove(Long.valueOf(j7));
                                        ee7Var3.i.add(Long.valueOf(j7));
                                        rg4.z0(ee7Var3, ee7Var3.g, ee7Var3.b, ee7Var3.c, ee7Var3.n, ee7Var3.m, ee7Var3.h, ee7Var3.i, longSparseIntArray, false, false, true, true, false, bl3Var4, null);
                                        bl3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), ee7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                ee7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            ee7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            rg4.z0(ee7Var3, ee7Var3.g, ee7Var3.b, ee7Var3.c, ee7Var3.n, ee7Var3.m, ee7Var3.h, ee7Var3.i, longSparseIntArray, false, false, true, true, false, bl3Var4, null);
                                            ee7Var3 = ee7Var3;
                                        }
                                        bl3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), ee7Var3, null, null);
                                    }
                                    bl3Var4.A3(true);
                                    bl3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            bl3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            ak3Var2 = ak3Var;
                            a8Var2 = a8Var;
                            Y = z5;
                            z7 = z6;
                            size = i7;
                            i10 = i8 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i7 = size;
                        z5 = Y;
                        i8 = i10;
                        a8Var = a8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        ak3Var = ak3Var2;
                        z6 = z7;
                        dialogId = j5;
                        bl3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        ak3Var2 = ak3Var;
                        a8Var2 = a8Var;
                        Y = z5;
                        z7 = z6;
                        size = i7;
                        i10 = i8 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr6 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    z = Y;
                    z2 = z7;
                    a8 a8Var4 = a8Var2;
                    i = 8;
                    ak3 ak3Var3 = ak3Var2;
                    if (a8Var4 != null) {
                        a8Var4.m(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(brb.H8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.j(nd6.M0(2131753717, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(op7.p2);
                        a8Var5.setOnClickListener(new jg3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 1));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, dve.o(-1, 8));
                        linearLayout2.addView(ak3Var3);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    z = Y;
                    z2 = z7;
                    i = 8;
                    linearLayout = null;
                }
                Object[] objArr3 = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? 3 : 2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    a8 a8Var6 = new a8(getParentActivity(), true, false);
                    a8Var6.j(nd6.M0(2131750745, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(op7.p2);
                    a8Var6.setOnClickListener(new sf3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new uh2(objArr3, (byte) 27));
                }
                if (z) {
                    bl3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (xg3Var.getHasUnread()) {
                        a8Var7.j(nd6.M0(2131748403, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.j(nd6.M0(2131748402, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(op7.p2);
                    bl3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new dh(bl3Var, xg3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
                int i11 = bl3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!bl3Var.actionBar.z() || bl3Var.actionBar.A(null));
                if (z8) {
                    j3 = dialogId;
                    ee7Var = bl3Var.getMessagesController().N[bl3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    ee7Var = null;
                }
                if (bl3Var.H3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList X0 = bl3Var.getMessagesController().X0(bl3Var.Y2);
                    int size2 = X0.size();
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    while (true) {
                        if (i12 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                            objArr2 = objArr3;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) X0.get(i12);
                        zArr = zArr2;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            z4 = z8;
                            if (!bl3Var.H3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!bl3Var.getMessagesController().H2(dialog2.id, false)) {
                                    break;
                                }
                                i12++;
                                z8 = z4;
                                size2 = i6;
                                zArr2 = zArr;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                                objArr3 = objArr2;
                            } else {
                                i6 = size2;
                                if (fh3.B(dialog2.id)) {
                                    i14++;
                                } else {
                                    i13++;
                                }
                            }
                        } else {
                            z4 = z8;
                            i6 = size2;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                        objArr2 = objArr3;
                        i12++;
                        z8 = z4;
                        size2 = i6;
                        zArr2 = zArr;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        objArr3 = objArr2;
                    }
                    if (dialog == null || bl3Var.H3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = fh3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (ee7Var == null || !ee7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || ee7Var == null) ? (bl3Var.Y2 == 0 && ee7Var == null) ? bl3Var.getUserConfig().p() ? bl3Var.getMessagesController().m4.g1.f() : bl3Var.getMessagesController().m4.f1.f() : bl3Var.getUserConfig().p() ? bl3Var.getMessagesController().e3 : bl3Var.getMessagesController().d3 : 100 - ee7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(bl3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (bl3Var.H3(dialog)) {
                        a8Var8.j(nd6.M0(2131743467, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.j(nd6.M0(2131746940, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(op7.p2);
                    long j7 = j3;
                    yo0 yo0Var = new yo0(bl3Var, ee7Var, dialog, j7, (byte) 2);
                    bl3Var2 = bl3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(yo0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var8);
                } else {
                    bl3Var2 = bl3Var;
                    j4 = j3;
                }
                if (fh3.D(j4) && nec.D(bl3Var2.getMessagesController().Y1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    a8 a8Var9 = new a8(bl3Var2.getParentActivity(), false, false);
                    if (bl3Var2.getMessagesController().q2(j4, 0L, null)) {
                        a8Var9.j(nd6.M0(2131743472, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.j(nd6.M0(2131748036, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(op7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new lz(bl3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var9);
                }
                if (z) {
                    if (bl3Var2.p2 != null) {
                        bl3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    bl3Var2.M4();
                    bl3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    bl3 bl3Var4 = new bl3(bundle2);
                    Point point = hm.q;
                    if (point.x > point.y) {
                        objArr[0] = bl3Var4;
                        bl3Var2.presentFragmentAsPreview(bl3Var4);
                        return false;
                    }
                    objArr[0] = bl3Var4;
                    bl3Var2.presentFragmentAsPreviewWithMenu(bl3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                a8 a8Var10 = new a8(bl3Var2.getParentActivity(), i2, z3);
                a8Var10.setIconColor(bl3Var2.getThemedColor(brb.p7));
                int i16 = brb.q7;
                a8Var10.setTextColor(bl3Var2.getThemedColor(i16));
                a8Var10.h(0.12f, i16);
                a8Var10.j(nd6.M0(2131751531, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(op7.p2);
                a8Var10.setOnClickListener(new sf3(bl3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var10);
                if (!bl3Var2.getMessagesController().C(bundle, bl3Var2, null, null)) {
                    return false;
                }
                if (bl3Var2.p2 != null) {
                    bl3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                bl3Var2.M4();
                bl3Var2.parentLayout.setHighlightActionButtons(true);
                zv1 zv1Var = new zv1(bundle);
                Point point2 = hm.q;
                if (point2.x > point2.y) {
                    objArr[0] = zv1Var;
                    bl3Var2.presentFragmentAsPreview(zv1Var);
                    return true;
                }
                objArr[0] = zv1Var;
                bl3Var2.presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                zv1Var.ha = true;
                try {
                    zv1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (xg3Var.getCurrentDialogFolderId() == 1) {
            B4(xg3Var);
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        ok3 ok3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (ok3Var = this.A0) == null || ok3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        hk3 hk3Var = this.D0;
        if (hk3Var == null) {
            return true;
        }
        hk3Var.T();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        x20 x20Var = new x20(this, context, this.resourceProvider, (byte) 2);
        x20Var.setAllowOverlayTitle(true);
        x20Var.H0 = true;
        if (x20Var.G0 == null) {
            b6 b6Var = new b6(x20Var.getContext(), (byte) 0);
            x20Var.G0 = b6Var;
            x20Var.addView(b6Var);
        }
        asb.l(x20Var, 3, brb.t8, getResourceProvider());
        asb.a(x20Var, brb.z8, getResourceProvider(), true);
        asb.l(x20Var, 1, brb.v8, getResourceProvider());
        asb.b(x20Var, brb.y8, getResourceProvider(), true);
        if (x20Var.z1 == null) {
            c6 c6Var = new c6(x20Var, x20Var.getContext(), x20Var.K0, x20Var.P0);
            x20Var.z1 = c6Var;
            c6Var.setClipChildren(false);
            x20Var.addView(x20Var.z1);
        }
        x20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(hm.L(4.0f));
        x20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-hm.L(3.0f));
        if (!this.inPreviewMode && (!hm.O1() || this.Y2 == 0 || F3())) {
            return x20Var;
        }
        x20Var.setOccupyStatusBar(false);
        return x20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bda  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c2d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c56  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c98  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0cae  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d90  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0dee  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e27  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0daa  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c5e  */
    /* JADX WARN: Type inference failed for: r0v101, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r0v179, types: [u99, xk3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [db2] */
    /* JADX WARN: Type inference failed for: r10v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r12v7, types: [u99, xk3] */
    /* JADX WARN: Type inference failed for: r12v8, types: [u99, xk3] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.recyclerview.widget.RecyclerView, xk3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v269, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r9v28, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        int i;
        byte b;
        float f2;
        float f3;
        zv1 zv1Var;
        ok3 ok3Var;
        nk3 nk3Var;
        nk3 nk3Var2;
        el3 el3Var;
        vk3 vk3Var;
        int i2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.l2 = false;
        this.m2 = false;
        this.W = false;
        this.X0 = null;
        this.A0 = null;
        ArrayList arrayList = this.K2;
        arrayList.clear();
        this.n3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        hm.c3(new xg1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 u = this.actionBar.u();
        u.setTranslationX(-hm.L(5.0f));
        r7 a = u.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new fi3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (F3() && o3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i3 = brb.t8;
            int themedColor = getThemedColor(i3);
            int i4 = brb.v8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i4));
            this.n0 = r7Var;
            r7Var.setText(nd6.L0(2131751287).toUpperCase());
            if (this.n0.getTextView() != null) {
                asb.X(this.n0.getTextView(), i4, getResourceProvider());
            }
            r7 r7Var2 = this.n0;
            asb.R(r7Var2, r7Var2.getBackground(), null, asb.M(i3), getResourceProvider());
            this.actionBar.addView(this.n0, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new fi3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new rz8(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.p0 = a8Var;
            a8Var.setItemHeight(56);
            this.p0.j(nd6.L0(2131748327), 0, this.o0);
            this.p0.setContentDescription(nd6.L0(2131746296));
            r7 a2 = u.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(nd6.L0(2131754808));
            ?? d = u.d(3, new ColorDrawable(0));
            this.h0 = d;
            vr3 vr3Var = new vr3(context2, this.currentAccount);
            this.i0 = vr3Var;
            d.addView(vr3Var);
            this.h0.setContentDescription(nd6.L0(2131751276));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        nk3 nk3Var3 = new nk3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = nk3Var3;
        nk3Var3.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            r7 a3 = u.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            hm.B2(a3);
            this.m0.setOnClickListener(new fi3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new ki3(this, b6));
        this.Y.r.setOnFocusChangeListener(new ut0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        lz9 lz9Var = new lz9(r3, new q20(this, b7));
        this.Z = lz9Var;
        r3.addTextChangedListener(lz9Var);
        this.Y.setSearchFiltersListener(new ek3(this));
        this.Z.a();
        if (this.T0 == 0) {
            r7 a4 = u.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(nd6.L0(2131754834));
            this.l0.setOnClickListener(new fi3(this, (byte) 9));
            this.l0.setOnLongClickListener(new ji3(this, b5));
        }
        this.k0.setSearchFieldHint(nd6.L0(2131745532));
        this.k0.setContentDescription(nd6.L0(2131745532));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i5 = this.T0;
            if (i5 == 16) {
                this.actionBar.setTitle(nd6.L0(2131753061));
            } else if (this.O0) {
                this.actionBar.setTitle(nd6.L0(2131745947));
            } else if (this.P0) {
                this.actionBar.setTitle(nd6.L0(2131746124));
            } else if (i5 == 3 && this.h2 == null) {
                this.actionBar.setTitle(nd6.L0(2131750503));
            } else if (i5 == 10) {
                this.actionBar.setTitle(nd6.L0(2131745364));
            } else if (i5 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(nd6.L0(2131752058));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(nd6.L0(2131745365));
                        } else {
                            this.actionBar.setTitle(nd6.L0(2131752068));
                        }
                    } else {
                        this.actionBar.setTitle(nd6.L0(2131752043));
                    }
                } else {
                    this.actionBar.setTitle(nd6.L0(2131752070));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(nd6.L0(2131752070));
                        } else {
                            aVar.setTitle(nd6.L0(2131752043));
                        }
                    } else {
                        this.actionBar.setTitle(nd6.L0(2131752043));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(nd6.L0(2131752068));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(nd6.L0(2131752058));
                    } else {
                        aVar2.setTitle(nd6.L0(2131745365));
                    }
                }
            }
            asb.h(brb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                ge0 ge0Var = new ge0(false);
                this.g1 = ge0Var;
                r4.setBackButtonDrawable(ge0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(nd6.L0(2131754097));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(fh3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(hm.L(28.0f));
                this.e3 = new rc0(this.b3);
                df0 df0Var = new df0(getContext());
                this.d3 = df0Var;
                df0Var.setRoundRadius(hm.L(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, dve.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                um umVar = new um(hm.L(26.0f), null);
                this.F3 = umVar;
                umVar.a = true;
                Drawable e = b10.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, hm.L(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + hm.L(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(brb.Xl);
                this.C4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.N(spannableStringBuilder, this.F3);
                B5(aec.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new ki3(this, (byte) 6));
        int i6 = this.T0;
        if (((i6 == 0 && !this.n2) || i6 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            ok3 ok3Var2 = new ok3(this, context2, this.resourceProvider);
            this.A0 = ok3Var2;
            ok3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new rk3(this, context2));
        }
        int i7 = 17;
        if (this.t2 && aec.c() > 1) {
            this.F1 = u.g(11, 0, hm.L(56.0f));
            rc0 rc0Var = new rc0();
            rc0Var.s(hm.L(12.0f));
            df0 df0Var2 = new df0(context2);
            df0Var2.setRoundRadius(hm.L(18.0f));
            this.F1.addView(df0Var2, dve.e(36, 36, 17));
            this.F1.setOnClickListener(new fi3(this, b7));
            this.F1.setOnLongClickListener(new ji3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            rc0Var.q(f4);
            ImageReceiver imageReceiver = df0Var2.getImageReceiver();
            int i8 = this.currentAccount;
            imageReceiver.d = i8;
            df0Var2.k(ep5.m(i8, 1, f4), "50_50", ep5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? rc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 13));
        uk3 uk3Var = new uk3(this, context2);
        this.fragmentView = uk3Var;
        this.y4 = new si3(this, uk3Var, new PointF(), r112 == true ? 1 : 0);
        int i9 = (this.Y2 == 0 && this.a3 == 0 && (((i2 = this.T0) == 0 && !this.n2) || i2 == 3)) ? 2 : 1;
        this.f0 = new al3[i9];
        int i10 = 0;
        while (true) {
            byte b8 = 12;
            byte b9 = 24;
            if (i10 >= i9) {
                break;
            }
            al3 al3Var = new al3(this, context2);
            uk3Var.addView(al3Var, dve.c(-1.0f, -1));
            al3Var.s = this.T0;
            this.f0[i10] = al3Var;
            xl4 xl4Var = new xl4(context2);
            al3Var.x = xl4Var;
            xl4Var.setViewType(7);
            al3Var.x.setVisibility(b3);
            al3Var.addView(al3Var.x, dve.e(-2, -2, i7));
            xk3 xk3Var = new xk3(this, context2, al3Var);
            al3Var.a = xk3Var;
            this.glassEngine.b(xk3Var);
            xk3 xk3Var2 = al3Var.a;
            al3Var.b = new kq(xk3Var2);
            xk3Var2.setAllowStopHeaveOperations(true);
            al3Var.a.setAccessibilityEnabled(r11);
            al3Var.a.r1(r11, true);
            al3Var.a.setClipToPadding(r11);
            al3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                asb.h(brb.a7, getResourceProvider(), al3Var.a);
            }
            al3Var.y = new zi3(al3Var.a, al3Var);
            al3Var.a.setVerticalScrollBarEnabled(true);
            al3Var.a.setInstantClick(true);
            bj3 bj3Var = new bj3(this, al3Var);
            al3Var.c = bj3Var;
            bj3Var.i1(1);
            al3Var.a.setLayoutManager(al3Var.c);
            al3Var.a.setVerticalScrollbarPosition(nd6.a0 ? 1 : 2);
            al3Var.addView(al3Var.a, dve.c(-1.0f, -1));
            al3Var.a.setOnItemClickListener(new t82((Object) this, (Object) al3Var, (byte) 25));
            al3Var.a.setOnItemLongClickListener(new si2(this, al3Var, r11, b9));
            al3Var.f = new zk3(this, al3Var);
            al3Var.E = new x89(al3Var.a, r11);
            hw5 hw5Var = new hw5(al3Var.f);
            al3Var.e = hw5Var;
            hw5Var.h(al3Var.a);
            al3Var.a.setOnScrollListener(new dj3(this, al3Var, uk3Var));
            al3Var.w = rha.m1 ? (byte) 2 : r11;
            if (al3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                al3Var.n = new ej3(nd6.L0(2131754715), nd6.L0(2131754717), al3Var);
                boolean y3 = y3();
                ej3 ej3Var = al3Var.n;
                if (y3) {
                    ej3Var.g();
                } else {
                    ej3Var.b();
                }
                al3Var.n.X = al3Var.w != 0 ? true : r11;
            }
            uk3 uk3Var2 = uk3Var;
            int i11 = i10;
            int i12 = i9;
            fj3 fj3Var = new fj3(this, this, context, al3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, al3Var);
            context2 = context;
            al3Var.d = fj3Var;
            fj3Var.L = al3Var.a;
            fj3Var.R = this.v2;
            if (al3Var.s == 3) {
                fj3Var.n = getMessagesController().l5() && (vk3Var = this.E2) != null && vk3Var.E();
            }
            if (hm.O1()) {
                long j = this.r2.a;
                if (j != 0) {
                    al3Var.d.s = j;
                }
            }
            fj3 fj3Var2 = al3Var.d;
            fj3Var2.M = al3Var.n;
            al3Var.a.setAdapter(fj3Var2);
            al3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? al3Var.x : null);
            ey6 ey6Var = new ey6(al3Var.a, al3Var.c);
            al3Var.r = ey6Var;
            ey6Var.c = true;
            ey6Var.d = true;
            ey6Var.n = new gi3(this, b8);
            if (i11 != 0) {
                this.f0[i11].setVisibility(8);
            }
            i10 = i11 + 1;
            uk3Var = uk3Var2;
            i9 = i12;
            i7 = 17;
            r11 = 0;
            b3 = 8;
        }
        uk3 uk3Var3 = uk3Var;
        byte b10 = 3;
        dl3 dl3Var = new dl3(context2);
        this.M1 = dl3Var;
        int i13 = brb.d6;
        dl3Var.setColor(brb.u0(i13));
        uk3Var3.addView(this.M1, dve.e(-1, 100, 48));
        this.C0 = uk3Var3.getChildCount();
        wy9 wy9Var = new wy9((Activity) getContext());
        this.a0 = wy9Var;
        uk3Var3.addView(wy9Var, dve.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        wy9 wy9Var2 = this.a0;
        om0 n = swd.n(this.resourceProvider);
        ?? r10 = this.w4;
        jm0 b11 = r10.b(wy9Var2, n);
        um8.r(b11, hm.L(18.0f), 6.666f);
        this.a0.setPadding(0, hm.L(7.0f), 0, hm.L(7.0f));
        this.a0.setBlurredBackground(b11);
        xi4 xi4Var = new xi4(getParentActivity(), null);
        this.c0 = xi4Var;
        xi4Var.setPadding(0, hm.L(3.0f), 0, hm.L(3.0f));
        xi4 xi4Var2 = this.c0;
        xi4Var2.i3 = false;
        xi4Var2.setOnItemClickListener(new hi3(this, b2));
        this.a0.addView(this.c0, dve.e(-1, -1, 48));
        br4 br4Var = new br4(this.resourceProvider, context2, true);
        this.v0 = br4Var;
        br4Var.setContentDescription(nd6.L0(2131744180));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new fi3(this, (byte) 20));
        uk3Var3.addView(this.v0, br4.c());
        br4 br4Var2 = new br4(context2, this.resourceProvider);
        this.u0 = br4Var2;
        uk3Var3.addView(br4Var2, br4.b());
        this.u0.setOnClickListener(new fi3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && ye7.t1(this.currentAccount).Y3.getBoolean("storyhint", true)) {
            ei5 ei5Var = new ei5(context2, 2);
            ei5Var.r(8.0f);
            ei5Var.d = 8000L;
            ei5Var.j(true);
            ei5Var.h = hm.L(165.0f);
            ei5Var.q(true);
            f = 8.0f;
            ei5Var.u(hm.G2(nd6.L0(2131744337), seb.l(context2), "%s"));
            ei5Var.o(1.0f, -40.0f);
            ei5Var.i(getThemedColor(brb.wj));
            ei5Var.r0 = new ki3(this, (byte) 13);
            this.q0 = ei5Var;
            uk3Var3.addView(ei5Var, dve.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        C5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            i = i13;
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || e3()) {
                db2 db2Var = new db2(context2);
                this.A1 = db2Var;
                db2Var.setClipChildren(false);
                ?? r0 = this.A1;
                d6d d6dVar = this.w;
                r0.setWindowInsetsProvider(d6dVar);
                db2 db2Var2 = this.A1;
                db2Var2.setInputIslandBubbleDrawable(r10.b(db2Var2, swd.n(this.resourceProvider)));
                db2 db2Var3 = this.A1;
                db2Var3.setUnderKeyboardBackgroundDrawable(this.u4.b(db2Var3, swd.n(this.resourceProvider)));
                rm0 rm0Var = new rm0(this.x4.b(this.A1, null));
                if (!rha.f() || ga6.e(262144)) {
                    rm0Var.b(hm.L(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(rm0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                ij3 ij3Var = this.D1;
                if (ij3Var != null) {
                    ij3Var.i1();
                }
                ij3 ij3Var2 = new ij3(this, getParentActivity(), uk3Var3);
                this.D1 = ij3Var2;
                ij3Var2.setInAppInsetsController(d6dVar);
                this.D1.i6 = false;
                uk3Var3.setClipChildren(false);
                uk3Var3.setClipToPadding(false);
                ij3 ij3Var3 = this.D1;
                ij3Var3.h6 = false;
                ij3Var3.X2 = !hm.E && ((zv1Var = ij3Var3.E3) == null || !zv1Var.isInBubbleMode());
                this.D1.I1(false, false, false);
                this.D1.T1(true, false);
                this.D1.o2.setPadding(0, hm.L(1.0f), hm.L(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, dve.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                uk3Var3.addView(this.A1.getFadeView(), dve.c(-1.0f, -1));
                uk3Var3.addView(this.A1, dve.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new jj3(this));
                kj3 kj3Var = new kj3(this, context2, this.resourceProvider);
                this.E1 = kj3Var;
                int L = hm.L(52.0f);
                int L2 = hm.L(38.0f);
                kj3Var.L = L;
                kj3Var.M = L2;
                kj3 kj3Var2 = this.E1;
                float L3 = hm.L(7.0f);
                float L4 = hm.L(f);
                kj3Var2.P = L3;
                kj3Var2.Q = L4;
                kj3 kj3Var3 = this.E1;
                kj3Var3.t0 = true;
                uk3Var3.addView(kj3Var3, dve.e(op7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i));
                this.E1.setOnClickListener(new fi3(this, b));
                this.E1.setOnLongClickListener(new ji3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                mk9.p(this.G1, hm.L(12.0f));
                ok3Var = this.A0;
                if (ok3Var != null) {
                    jm0 b12 = r10.b(ok3Var, swd.r(this.resourceProvider));
                    um8.r(b12, hm.L(18.0f), 6.666f);
                    this.A0.setPadding(0, hm.L(7.0f), 0, hm.L(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new ki3(this, (byte) 2), new ki3(this, b));
                    uk3Var3.addView(this.A0, dve.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                nk3Var = this.Y;
                if (nk3Var != null) {
                    nk3Var.setupBlurredBackground(r10.b(nk3Var, swd.n(this.resourceProvider)));
                }
                pj3 pj3Var = new pj3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = pj3Var;
                pj3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? hm.L(68.0f) : hm.N(16.66f));
                pj3 pj3Var2 = this.F0;
                pj3Var2.m0 = false;
                pj3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    ye7.t1(this.currentAccount).J1();
                }
                uk3Var3.addView(this.actionBar, dve.c(-2.0f, -1));
                if (!this.n2) {
                    zn znVar = new zn(context2);
                    this.G3 = znVar;
                    uk3Var3.addView(znVar, dve.e(20, 20, 51));
                }
                nk3Var2 = this.Y;
                if (nk3Var2 != null) {
                    uk3Var3.addView(nk3Var2, dve.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = uk3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(hm.L(4.0f));
                    asb.d(this.actionBar, brb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i));
                    asb.b(this.actionBar, brb.O8, getResourceProvider(), false);
                    asb.a(this.actionBar, brb.N8, getResourceProvider(), false);
                    this.actionBar.M(getThemedColor(brb.Q8), false);
                    this.actionBar.M(getThemedColor(brb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    tb tbVar = new tb((byte) 12, context2, this);
                    this.L0 = tbVar;
                    tbVar.setForeground(new ColorDrawable(co2.p(getThemedColor(i), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new fi3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    uk3Var3.addView(this.L0, dve.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i));
                this.s3 = false;
                if (this.p2 == null) {
                    k5(true, false, false, false);
                    this.Y.r.setText(this.p2);
                    this.Y.r.setSelection(this.p2.length());
                } else if (this.q2 != null) {
                    k5(true, false, false, true);
                    this.Z.b(true);
                    this.Y.r.setText(this.q2);
                    this.Y.r.setSelection(this.q2.length());
                    this.q2 = null;
                    nk3 nk3Var4 = this.Y;
                    if (nk3Var4 != null) {
                        nk3Var4.setTranslationY(u3() + (-hm.L(36.0f)));
                    }
                } else {
                    k5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                this.actionBar.setDrawBlurBackground(uk3Var3);
                this.H3 = new sj3(this, context2, uk3Var3, context2);
                s5(true, false);
                this.H3.setOpenProgress(f3);
                uk3Var3.addView(this.F0, dve.c(81.0f, -1));
                uk3Var3.addView(this.H3, dve.c(-1.0f, -1));
                this.G0 = new cl3(context2);
                el3Var = this.L1;
                if (el3Var != null) {
                    uk3Var3.addView(el3Var, dve.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && de2.c(this.b3)) {
                    do2 do2Var = new do2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) nd6.L0(2131751922));
                    spannableStringBuilder2.setSpan(do2Var, 0, 1, 33);
                    c61 c61Var = new c61(context2, this.resourceProvider);
                    this.w0 = c61Var;
                    c61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new sf3(this, new ie[1], b10));
                    i02 i02Var = new i02(getContext());
                    this.x0 = i02Var;
                    i02Var.setupColorKey(brb.a7);
                    this.x0.setFadeZoneBottom(hm.L(f2) + hm.n);
                    this.x0.setFadeHeightBottom(hm.L(24.0f));
                    uk3Var3.addView(this.x0, dve.g());
                    uk3Var3.addView(this.w0, dve.f(48.0f, -1, 80, hm.L(12.0f), 0, hm.L(12.0f), hm.L(12.0f) + hm.n));
                }
                E5(false);
                v5(false);
                b3();
                Y2();
                a3();
                Z2();
                X2();
                R2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                o05 o05Var = this.glassEngine;
                o05Var.a = new gi3(this, (byte) 6);
                o05Var.d = new z05(hm.L(48.0f));
                View view = this.fragmentView;
                gi3 gi3Var = new gi3(this, (byte) 7);
                WeakHashMap weakHashMap = lkc.a;
                dkc.i(view, gi3Var);
                return this.fragmentView;
            }
        } else {
            el3 el3Var2 = new el3(context2);
            this.L1 = el3Var2;
            byte b13 = 17;
            el3Var2.setOnAnimatedHeightChangedListener(new ki3(this, b13));
            jm0 a5 = r10.a(this.L1);
            a5.q(swd.n(this.resourceProvider));
            a5.r(hm.L(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(hm.L(11.0f), hm.L(21.0f), hm.L(11.0f), hm.L(21.0f));
            this.L1.setBlurredBackground(a5);
            i = i13;
            this.L1.setDefaultRadiusDp(this.a3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.I1 = frameLayout;
            this.L1.addView(frameLayout);
            this.L1.i(5, this.I1);
            this.L1.h(this.I1);
            this.L1.j(this.I1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.K1 = frameLayout2;
            this.L1.addView(frameLayout2);
            b = 4;
            this.L1.i(4, this.K1);
            this.L1.h(this.K1);
            this.L1.j(this.K1, true, false);
            gj3 gj3Var = new gj3(this, context2, this, (byte) 0);
            this.H1 = gj3Var;
            this.I1.addView(gj3Var);
            gj3 gj3Var2 = new gj3(this, context2, this, (byte) 1);
            this.J1 = gj3Var2;
            this.K1.addView(gj3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            am3 am3Var = new am3(context2);
            this.O1 = am3Var;
            am3Var.setBackground(brb.L0(false));
            q5();
            z71.d0(new bi3(this, (byte) 0));
            z71.m0(new q92(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                qp2 qp2Var = new qp2(this.resourceProvider, context2, true);
                this.S1 = qp2Var;
                qp2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, nd6.L0(2131751828), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(brb.L0(false));
                this.S1.setOnClickListener(new fi3(this, b10));
                this.L1.addView(this.S1);
                L2(false);
            }
        }
        f3 = 0.0f;
        ok3Var = this.A0;
        if (ok3Var != null) {
        }
        nk3Var = this.Y;
        if (nk3Var != null) {
        }
        pj3 pj3Var3 = new pj3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
        this.F0 = pj3Var3;
        pj3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!F3() ? hm.L(68.0f) : hm.N(16.66f));
        pj3 pj3Var22 = this.F0;
        pj3Var22.m0 = false;
        pj3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            ye7.t1(this.currentAccount).J1();
        }
        uk3Var3.addView(this.actionBar, dve.c(-2.0f, -1));
        if (!this.n2) {
        }
        nk3Var2 = this.Y;
        if (nk3Var2 != null) {
        }
        this.y0 = uk3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i));
        asb.b(this.actionBar, brb.O8, getResourceProvider(), false);
        asb.a(this.actionBar, brb.N8, getResourceProvider(), false);
        this.actionBar.M(getThemedColor(brb.Q8), false);
        this.actionBar.M(getThemedColor(brb.R8), true);
        if (!this.n2) {
            tb tbVar2 = new tb((byte) 12, context2, this);
            this.L0 = tbVar2;
            tbVar2.setForeground(new ColorDrawable(co2.p(getThemedColor(i), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new fi3(this, (byte) 6));
            this.L0.setVisibility(8);
            uk3Var3.addView(this.L0, dve.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        this.actionBar.setDrawBlurBackground(uk3Var3);
        this.H3 = new sj3(this, context2, uk3Var3, context2);
        s5(true, false);
        this.H3.setOpenProgress(f3);
        uk3Var3.addView(this.F0, dve.c(81.0f, -1));
        uk3Var3.addView(this.H3, dve.c(-1.0f, -1));
        this.G0 = new cl3(context2);
        el3Var = this.L1;
        if (el3Var != null) {
        }
        if (this.a3 != 0) {
            do2 do2Var2 = new do2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) nd6.L0(2131751922));
            spannableStringBuilder22.setSpan(do2Var2, 0, 1, 33);
            c61 c61Var2 = new c61(context2, this.resourceProvider);
            this.w0 = c61Var2;
            c61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new sf3(this, new ie[1], b10));
            i02 i02Var2 = new i02(getContext());
            this.x0 = i02Var2;
            i02Var2.setupColorKey(brb.a7);
            this.x0.setFadeZoneBottom(hm.L(f2) + hm.n);
            this.x0.setFadeHeightBottom(hm.L(24.0f));
            uk3Var3.addView(this.x0, dve.g());
            uk3Var3.addView(this.w0, dve.f(48.0f, -1, 80, hm.L(12.0f), 0, hm.L(12.0f), hm.L(12.0f) + hm.n));
        }
        E5(false);
        v5(false);
        b3();
        Y2();
        a3();
        Z2();
        X2();
        R2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        o05 o05Var2 = this.glassEngine;
        o05Var2.a = new gi3(this, (byte) 6);
        o05Var2.d = new z05(hm.L(48.0f));
        View view2 = this.fragmentView;
        gi3 gi3Var2 = new gi3(this, (byte) 7);
        WeakHashMap weakHashMap2 = lkc.a;
        dkc.i(view2, gi3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float R1 = hm.R1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(R1);
            this.L1.setScaleY(R1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            m0d.a(getParentActivity(), new gu(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        } else {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void d5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.n0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.V3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.V3 = animatorSet2;
        animatorSet2.setDuration(180L);
        r7 r7Var = this.n0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<r7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new yj3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058c, code lost:
    
        if (de2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // kp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ee7 ee7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        a0a a0aVar;
        a0a a0aVar2;
        int i5;
        boolean z2;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == op7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i9 >= al3VarArr.length) {
                    break;
                }
                al3 al3Var = al3VarArr[i9];
                boolean I4 = I4(al3Var);
                if (this.B3 && I4) {
                    hm.d3(new iw2(this, al3Var, objArr, (byte) 5), 160L);
                } else {
                    int length = objArr.length;
                    O4(al3Var);
                }
                i9++;
            }
            ok3 ok3Var = this.A0;
            if (ok3Var != null && ok3Var.getVisibility() == 0) {
                this.A0.d();
            }
            F5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == op7.t5) {
            G5(0, true);
            al3[] al3VarArr2 = this.f0;
            if (al3VarArr2 != null) {
                for (al3 al3Var2 : al3VarArr2) {
                    if (al3Var2.getVisibility() == 0 && I4(al3Var2)) {
                        ki3 ki3Var = this.T3;
                        hm.r(ki3Var);
                        hm.d3(ki3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a3 != chatFull.id) {
                return;
            }
            this.c3 = chatFull;
            L2(false);
            if (this.f0 == null || this.U1) {
                return;
            }
            while (true) {
                al3[] al3VarArr3 = this.f0;
                if (i6 >= al3VarArr3.length) {
                    return;
                }
                O4(al3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == op7.d2) {
                ok3 ok3Var2 = this.A0;
                if (ok3Var2 == null || ok3Var2.getVisibility() != 0) {
                    return;
                }
                ok3 ok3Var3 = this.A0;
                int defaultTabId = ok3Var3.getDefaultTabId();
                fv fvVar = ok3Var3.G;
                ArrayList arrayList2 = ok3Var3.h;
                int i10 = ok3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                gh4 gh4Var = (gh4) arrayList2.get(i10);
                if (gh4Var.d == ok3Var3.K.m(gh4Var.a) || ok3Var3.K.m(gh4Var.a) < 0) {
                    return;
                }
                fvVar.j1();
                if (ok3Var3.o0.get(i10) != gh4Var.a(true) || ok3Var3.j0) {
                    ok3Var3.j0 = true;
                    ok3Var3.requestLayout();
                    fvVar.setItemAnimator(ok3Var3.u0);
                    s30 s30Var = ok3Var3.J;
                    if (s30Var != null) {
                        s30Var.f();
                    }
                    ok3Var3.N = 0;
                    gh4 e = ok3Var3.e();
                    if (e != null) {
                        e.b(nd6.M0(2131750740, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ok3Var3.N = mk9.w(24.0f, ((gh4) arrayList2.get(i11)).a(true), ok3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == op7.c5) {
                G5(0, true);
                return;
            }
            if (i == op7.b5) {
                G5(0, true);
                return;
            }
            if (i == op7.l4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        al3[] al3VarArr4 = this.f0;
                        if (i12 >= al3VarArr4.length) {
                            break;
                        }
                        xk3 xk3Var = al3VarArr4[i12].a;
                        if (xk3Var != null) {
                            for (int i13 = 0; i13 < xk3Var.getChildCount(); i13++) {
                                View childAt = xk3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                ok3 ok3Var4 = this.A0;
                if (ok3Var4 != null) {
                    ok3Var4.getTabsContainer().j1();
                    return;
                }
                return;
            }
            if (i == op7.L4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.p(true);
                    return;
                }
                return;
            }
            if (i == op7.D4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                ok3 ok3Var5 = this.A0;
                if (ok3Var5 != null && ok3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = ye7.t5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = ye7.t5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.a3));
                        this.b3 = N0;
                        this.actionBar.setTitle(fh3.l(N0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = ye7.t5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(aec.h(i2).f(), true);
                return;
            }
            int i18 = op7.H2;
            boolean[] zArr = F4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == op7.Y) {
                G5(0, true);
                return;
            }
            if (i == op7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                br4 br4Var = this.u0;
                if (br4Var != null) {
                    z2 = br4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (al3 al3Var3 : this.f0) {
                    al3Var3.d.e = false;
                }
                if (z2) {
                    T4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(r53.f);
                    this.e0.addUpdateListener(new di3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    al3[] al3VarArr5 = this.f0;
                    if (i19 >= al3VarArr5.length) {
                        break;
                    }
                    if (!al3VarArr5[i19].a() || getMessagesController().E0() > 10) {
                        z4 = true;
                    } else {
                        this.f0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    G5(0, true);
                    return;
                }
                return;
            }
            if (i != op7.h0) {
                if (i == op7.f0) {
                    G5(0, true);
                    return;
                }
                if (i == op7.I || i == op7.J || i == op7.L) {
                    int i20 = ye7.t5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == op7.n0) {
                    U2();
                    return;
                }
                byte b = 15;
                if (i == op7.P0) {
                    hk3 hk3Var = this.D0;
                    if (hk3Var == null || (a0aVar2 = hk3Var.e0) == null || (i5 = a0aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = a0aVar2.t0;
                    nh7.a0(i21).a.c(new bu(i21, i5, (Object) new sm3(a0aVar2), (byte) 6));
                    return;
                }
                if (i == op7.s0) {
                    int i22 = ye7.t5;
                    G5(32768, true);
                    return;
                }
                if (i == op7.S0) {
                    hk3 hk3Var2 = this.D0;
                    if (hk3Var2 == null || (a0aVar = hk3Var2.e0) == null) {
                        return;
                    }
                    a0aVar.f();
                    return;
                }
                if (i == op7.T1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == op7.e5) {
                    w5(true, false);
                    hk3 hk3Var3 = this.D0;
                    if (hk3Var3 != null) {
                        int currentPosition = hk3Var3.getCurrentPosition();
                        bo0 bo0Var = hk3Var3.W;
                        A5(bo0Var != null && bo0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == op7.J2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        TLRPC.User user = (TLRPC.User) objArr[1];
                        TLRPC.Chat chat = (TLRPC.Chat) objArr[2];
                        if (user == null || !user.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        Runnable ui3Var = new ui3(this, chat, longValue, booleanValue, user, z);
                        j3();
                        if (this.z0[0] == null) {
                            ui3Var.run();
                            return;
                        }
                        if (de2.c0(chat)) {
                            ui3Var.run();
                            return;
                        }
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(booleanValue ? 1 : 95, longValue, ui3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == op7.d0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.Y2;
                    if (i23 != intValue4 || i23 == 0) {
                        return;
                    }
                    if (isLastFragment()) {
                        finishFragment();
                        return;
                    } else {
                        removeSelfFromStack();
                        return;
                    }
                }
                if (i == op7.N2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == op7.O2) {
                    z3 = true;
                } else if (i != op7.P2) {
                    if (i == op7.Q2) {
                        e5();
                        return;
                    }
                    if (i == op7.s1) {
                        g5();
                        q5();
                        ye7 messagesController = getMessagesController();
                        if (!messagesController.l5 && messagesController.C4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.v3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                rj6 rj6Var = new rj6();
                                ki3 ki3Var2 = new ki3(this, (byte) 14);
                                ki3 ki3Var3 = new ki3(this, b);
                                boolean z5 = c == 2;
                                rj6Var.G = (byte) 3;
                                rj6Var.a = 12;
                                rj6Var.e0 = ki3Var2;
                                rj6Var.f0 = ki3Var3;
                                rj6Var.h0 = z5;
                                rj6Var.i0 = true;
                                presentFragment(rj6Var);
                                getMessagesController().l5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == op7.M) {
                            br4 br4Var2 = this.u0;
                            if (br4Var2 != null) {
                                br4Var2.f(true, true);
                            }
                            al3[] al3VarArr6 = this.f0;
                            if (al3VarArr6 != null) {
                                for (al3 al3Var4 : al3VarArr6) {
                                    fj3 fj3Var = al3Var4.d;
                                    fj3Var.R = false;
                                    fj3Var.e = true;
                                    fj3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == op7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            hk3 hk3Var4 = this.D0;
                            HashMap hashMap = hk3Var4.C0;
                            SparseArray sparseArray = hk3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof fi4) {
                                    ((fi4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < hk3Var4.getChildCount(); i25++) {
                                if (hk3Var4.getChildAt(i25) instanceof fi4) {
                                    ((fi4) hk3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            hk3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                wh4 wh4Var = (wh4) arrayList4.get(i26);
                                s67 s67Var = (s67) hashMap.get(wh4Var);
                                if (s67Var != null) {
                                    long B0 = s67.B0(s67Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (s67Var.e1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(wh4Var);
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i28 = 0; i28 < size3; i28++) {
                                    hashMap.remove(arrayList.get(i28));
                                }
                                hk3Var4.A0.a(hashMap.size(), true);
                                r7 r7Var = hk3Var4.F0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == op7.O4) {
                            if (this.f0 != null) {
                                while (true) {
                                    al3[] al3VarArr7 = this.f0;
                                    if (i7 >= al3VarArr7.length) {
                                        break;
                                    }
                                    jl3 jl3Var = al3VarArr7[i7].d.Q;
                                    if (jl3Var != null) {
                                        jl3Var.a.clear();
                                        jl3Var.b.clear();
                                        jl3Var.c.clear();
                                        jl3Var.d.clear();
                                        hm.r(jl3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = uz4.l1;
                            return;
                        }
                        if (i == op7.W5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            qm5 qm5Var = this.parentLayout;
                            if (qm5Var == null || qm5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == op7.V5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == op7.V4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                la3 la3Var = this.X3;
                                if (!booleanValue3) {
                                    if (la3Var == null || la3Var.getTag() == null) {
                                        return;
                                    }
                                    la3 la3Var2 = this.X3;
                                    la3Var2.animate().setListener(null).cancel();
                                    la3Var2.animate().setListener(new v5(this, la3Var2, (byte) 18)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (la3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    la3 la3Var3 = new la3(context);
                                    LinearLayout j = mk9.j(context, 1);
                                    t49 t49Var = new t49(context);
                                    t49Var.f(R.raw.db_migration_placeholder, op7.f2, op7.f2, null);
                                    t49Var.getAnimatedDrawable().F(1);
                                    t49Var.d();
                                    j.addView(t49Var, dve.r(op7.f2, op7.f2, 1));
                                    TextView textView = new TextView(context);
                                    ht2.r(24.0f, 1, 2131747473, textView, null);
                                    int i30 = brb.G6;
                                    asb.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView m = um8.m(j, textView, dve.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(hm.L(2.0f), 1.0f);
                                    ht2.r(14.0f, 1, 2131747472, m, null);
                                    asb.X(m, i30, null);
                                    m.setGravity(1);
                                    TextView m2 = um8.m(j, m, dve.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    ht2.r(14.0f, 1, 2131747471, m2, null);
                                    asb.X(m2, i30, null);
                                    m2.setGravity(1);
                                    j.addView(m2, dve.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    la3Var3.addView(j, dve.e(-1, -2, 16));
                                    asb.h(brb.d6, null, la3Var3);
                                    la3Var3.setOnTouchListener(new ka3());
                                    this.X3 = la3Var3;
                                    la3Var3.setAlpha(0.0f);
                                    ((uk3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == op7.d5) {
                            N2();
                            return;
                        }
                        if (i == op7.p5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == op7.i5) {
                            B5(aec.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == op7.w5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().k3(this.Y2);
                            return;
                        }
                        if (i == op7.C5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                al3[] al3VarArr8 = this.f0;
                                if (i8 >= al3VarArr8.length) {
                                    return;
                                }
                                al3 al3Var5 = al3VarArr8[i8];
                                if (al3Var5 != null && (((i3 = al3Var5.s) == 7 || i3 == 8) && (ee7Var = getMessagesController().N[al3Var5.s - 7]) != null && intValue5 == ee7Var.a)) {
                                    al3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != op7.P1) {
                                if (i == op7.y5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == op7.a3) {
                                    C5();
                                    return;
                                }
                                if (i == op7.e3) {
                                    q5();
                                    return;
                                }
                                if (i == op7.j5) {
                                    q5();
                                    return;
                                }
                                if (i == op7.z3 || i == op7.B3) {
                                    q5();
                                    return;
                                } else if (i == op7.R3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == op7.S3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                al3[] al3VarArr9 = this.f0;
                                if (i31 >= al3VarArr9.length) {
                                    return;
                                }
                                al3 al3Var6 = al3VarArr9[i31];
                                if (al3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < al3Var6.a.getChildCount()) {
                                            View childAt2 = al3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof xg3) {
                                                xg3 xg3Var = (xg3) childAt2;
                                                if (longValue4 == xg3Var.getDialogId()) {
                                                    xg3Var.z();
                                                    break;
                                                }
                                            }
                                            i32++;
                                        }
                                    }
                                }
                                i31++;
                            }
                        }
                    }
                }
                N4(z3);
                F5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                al3[] al3VarArr10 = this.f0;
                if (i33 >= al3VarArr10.length) {
                    int i34 = ye7.t5;
                    G5(512, true);
                    return;
                }
                if (al3VarArr10[i33].a() && hm.O1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    mh7 mh7Var = this.r2;
                    if (booleanValue4) {
                        long j2 = mh7Var.a;
                        if (longValue5 == j2 && longValue6 == mh7Var.b) {
                            mh7Var.a = 0L;
                            mh7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        mh7Var.a = longValue5;
                        mh7Var.b = longValue6;
                    }
                    this.f0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof wx0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        return this.T0 == 10;
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        wx0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().L0 || !getMessagesController().n3 || this.A0 == null || !getMessagesController().U0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences f1 = ye7.f1();
        if (f1.getBoolean("filterhint", false)) {
            return;
        }
        f1.edit().putBoolean("filterhint", true).apply();
        hm.d3(new ai3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        if (!hm.O1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.p(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            hk3 hk3Var = this.D0;
            if (hk3Var != null) {
                hk3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
    }

    public final /* synthetic */ void f4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.w3 = floatValue;
        this.f0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        a3();
        S2();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        ei3 ei3Var;
        ye3 ye3Var;
        int i3;
        a8 a8Var;
        wqb wqbVar;
        int intValue;
        Integer num;
        int i4;
        bw5 I = bw5.I(this, this.l0);
        int i5 = brb.A8;
        I.T(getThemedColor(i5), getThemedColor(i5));
        byte b2 = 8;
        I.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (de2.N(this.b3)) {
                I.b(R.drawable.msg_customize, nd6.M0(2131751846, null), new ai3(this, b2), false);
                I.j();
            }
            I.h(new ai3(this, (byte) 11), nd6.M0(2131751845, null), this.b3.collapsed_in_dialogs);
            I.h(new ai3(this, (byte) 12), nd6.M0(2131751844, null), !this.b3.collapsed_in_dialogs);
            I.a0();
            I.Y(-hm.L(64.0f));
            return;
        }
        if (F3()) {
            I.b(R.drawable.msg_customize, nd6.M0(2131754104, null), new ai3(this, (byte) 13), false);
            I.b(R.drawable.msg_help, nd6.M0(2131748998, null), new ai3(this, (byte) 14), false);
            I.a0();
            I.Y(-hm.L(64.0f));
            return;
        }
        wqb wqbVar2 = this.resourceProvider;
        if (wqbVar2 != null ? wqbVar2.a() : brb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743921;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743920;
        }
        I.b(i, nd6.M0(i2, null), new ai3(this, (byte) 15), false);
        I.j();
        byte b4 = 16;
        I.b(R.drawable.msg_contacts, nd6.M0(2131751713, null), new ai3(this, b4), false);
        I.b(R.drawable.msg_calls, nd6.M0(2131752545, null), new ai3(this, (byte) 17), false);
        I.j();
        I.b(R.drawable.outline_groups_24, nd6.M0(2131747995, null), new ai3(this, (byte) 18), false);
        I.b(R.drawable.outline_saved_24, nd6.M0(2131745597, null), new ai3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        byte b5 = 2;
        if (getMessagesController().m4.v0.f) {
            I.b(R.drawable.ic_gram, nd6.M0(2131742813, null), new ai3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = iu6.d0(aec.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i6);
                    i6++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        ei3 ei3Var2 = new ei3(this, tL_attachMenuBot2, launchActivity2, b3);
                        ye3 ye3Var2 = new ye3(this, tL_attachMenuBot2, b5);
                        wqb wqbVar3 = I.d;
                        if (I.e != null) {
                            int i7 = brb.F8;
                            b = b4;
                            int i8 = brb.E8;
                            f = f2;
                            a8 a8Var2 = new a8(0, I.d, I.e, false, false);
                            a8Var2.setPadding(hm.L(18.0f), b3, hm.L(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = tnb.b(str);
                            }
                            Pattern pattern = iu6.U1;
                            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList4 = tL_attachMenuBot2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    launchActivity = launchActivity2;
                                    tL_attachMenuBotIcon = null;
                                    break;
                                }
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList4.get(i9);
                                int i10 = i9 + 1;
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon3 = tL_attachMenuBotIcon2;
                                launchActivity = launchActivity2;
                                if (tL_attachMenuBotIcon3.name.equals("android_side_menu_static")) {
                                    tL_attachMenuBotIcon = tL_attachMenuBotIcon3;
                                    break;
                                } else {
                                    i9 = i10;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (tL_attachMenuBotIcon != null) {
                                gjb f3 = sq3.f(tL_attachMenuBotIcon.icon, brb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = I.q0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : brb.v0(i7, wqbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                ep5 b6 = ep5.b(tL_attachMenuBotIcon.icon);
                                i3 = i7;
                                wqbVar = wqbVar3;
                                ei3Var = ei3Var2;
                                a8Var = a8Var2;
                                ye3Var = ye3Var2;
                                a8Var.k(charSequence, b6, "24_24", f3, tL_attachMenuBot2);
                                df0 df0Var = a8Var.h;
                                if (df0Var != null) {
                                    df0Var.setLayoutParams(dve.e(24, 24, (nd6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                ei3Var = ei3Var2;
                                ye3Var = ye3Var2;
                                i3 = i7;
                                a8Var = a8Var2;
                                wqbVar = wqbVar3;
                                a8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = I.p0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (I.q0 == null) {
                                a8Var.c(i8, i3);
                                Integer num4 = I.q0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : brb.v0(i3, wqbVar));
                                num = I.r0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.h(0.12f, i8);
                                }
                                a8Var.setOnClickListener(new sf3(I, ei3Var, (byte) 28));
                                a8Var.setOnLongClickListener(new v0(I, ye3Var, (byte) 2));
                                i4 = I.Y;
                                if (i4 <= 0) {
                                    a8Var.setMinimumWidth(hm.L(i4));
                                    I.q(a8Var, dve.o(I.Y, -2));
                                } else {
                                    I.q(a8Var, dve.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                f2 = f;
                                b5 = 2;
                                b3 = 0;
                            } else {
                                intValue = brb.v0(i8, wqbVar);
                            }
                            Integer num5 = I.q0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : brb.v0(i3, wqbVar));
                            Integer num42 = I.q0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : brb.v0(i3, wqbVar));
                            num = I.r0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new sf3(I, ei3Var, (byte) 28));
                            a8Var.setOnLongClickListener(new v0(I, ye3Var, (byte) 2));
                            i4 = I.Y;
                            if (i4 <= 0) {
                            }
                            b4 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            f2 = f;
                            b5 = 2;
                            b3 = 0;
                        }
                    }
                    arrayList2 = arrayList3;
                    launchActivity = launchActivity2;
                    b = b4;
                    f = f2;
                    b4 = b;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    f2 = f;
                    b5 = 2;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            I.b(R.drawable.msg_settings_old, nd6.M0(2131745191, null), new ai3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.p0;
        if (a8Var3 != null) {
            asb.X(a8Var3.b, brb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new sf3(this, I, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().l3 && !rha.v1.isEmpty())) {
                I.j();
                I.c(this.p0);
            }
        }
        I.a0();
        I.Y(-hm.L(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        bw5 bw5Var = this.M0;
        if (bw5Var != null) {
            bw5Var.u();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.p(true);
        this.s3 = false;
        s5(true, true);
    }

    public final /* synthetic */ void g4() {
        presentFragment(new PrivacySettingsActivity());
        hm.f3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = nd6.M0(2131749041, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = hm.S2(nd6.M0(2131749042, null));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.j(nd6.M0(2131749272, null), new gi3(this, (byte) 5));
                    showDialog(ieVar, new ci3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lm5 getBackButtonState() {
        return (F3() || this.H3.f) ? lm5.a : lm5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? op7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new di3(this, (byte) 1));
        this.g4.setInterpolator(r53.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0246 A[SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList getThemeDescriptions() {
        int i;
        View view;
        View view2;
        ArrayList arrayList = new ArrayList();
        r7 r7Var = this.n0;
        if (r7Var != null) {
            arrayList.add(new csb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.t8));
        }
        int i2 = this.Y2;
        hk3 hk3Var = this.D0;
        if (i2 == 0) {
            if (hk3Var != null) {
                arrayList.add(new csb(hk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
            }
            arrayList.add(new csb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{brb.s1}, (bsb) null, !this.X ? brb.A8 : brb.Xl));
            arrayList.add(new csb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C8));
            arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D8));
        } else {
            if (hk3Var != null) {
                arrayList.add(new csb(hk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
            }
            arrayList.add(new csb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{brb.s1}, (bsb) null, !this.X ? brb.P8 : brb.Xl));
            arrayList.add(new csb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Q8));
            arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.R8));
        }
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = brb.y8;
        arrayList.add(new csb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.z()) {
                arrayList.add(new csb(this.A0, 0, new Class[]{kh4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bsb) null, brb.K8));
                arrayList.add(new csb(this.A0.getTabsContainer(), 262148, new Class[]{ih4.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.I8));
                arrayList.add(new csb(this.A0.getTabsContainer(), 262148, new Class[]{ih4.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.J8));
                arrayList.add(new csb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.L8));
            } else {
                arrayList.add(new csb(this.A0, 0, new Class[]{kh4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bsb) null, brb.xi));
                arrayList.add(new csb(this.A0.getTabsContainer(), 262148, new Class[]{ih4.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.wi));
                arrayList.add(new csb(this.A0.getTabsContainer(), 262148, new Class[]{ih4.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.vi));
            }
        }
        byte b = 6;
        arrayList.addAll(j2f.a(new t10(this, b), brb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                hk3 hk3Var2 = this.D0;
                if (hk3Var2 != null) {
                    view = hk3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new csb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i6));
                        arrayList.add(new csb(view2, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
                        int i5 = h75.h;
                        arrayList.add(new csb(view2, 4, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                al3[] al3VarArr = this.f0;
                if (al3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < al3VarArr.length ? al3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.f0 != null) {
            int i6 = 0;
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i6 >= al3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    xk3 xk3Var = al3VarArr2[i6].a;
                    int i7 = brb.d6;
                    arrayList.add(new csb(xk3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
                    i = i7;
                } else {
                    xk3 xk3Var2 = al3VarArr2[i6].a;
                    int i8 = brb.d6;
                    arrayList.add(new csb(xk3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i8));
                    i = i8;
                }
                boolean z = rha.a;
                int i9 = brb.q6;
                arrayList.add(new csb(this.f0[i6].a, 0, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i9));
                arrayList.add(new csb(this.f0[i6].a, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i9));
                arrayList.add(new csb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new csb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new csb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.wj));
            i10++;
        }
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.o5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.q7));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.p5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.q5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.r5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.J5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.t5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.u5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.v5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.w5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.x5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.z5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.H5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.I5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.A5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.B5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.K5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.M5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.N5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.O5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.P5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Q5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.R5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.S5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.U5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.V5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.zj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Aj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ej));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Fj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Gj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Hj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ij));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Jj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Kj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Lj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Mj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Oj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Kh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Lh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Mh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Oh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ph));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Qh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Sh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Th));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Uh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ai));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.bi));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Xh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Yh));
        xi4 xi4Var = this.c0;
        if (xi4Var != null) {
            arrayList.addAll(xi4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        vr3 vr3Var = this.i0;
        if (vr3Var != null) {
            vr3Var.updateColors();
            this.i0.invalidate();
        }
        hk3 hk3Var3 = this.D0;
        if (hk3Var3 != null) {
            uz9 uz9Var = hk3Var3.c0;
            SparseArray sparseArray = hk3Var3.h;
            az9 az9Var = hk3Var3.b0;
            for (int i11 = 0; i11 < az9Var.getChildCount(); i11++) {
                View childAt = az9Var.getChildAt(i11);
                if ((childAt instanceof rx8) || (childAt instanceof xg3) || (childAt instanceof qg5)) {
                    arrayList.add(new csb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
                }
            }
            for (int i12 = 0; i12 < hk3Var3.getChildCount(); i12++) {
                if (hk3Var3.getChildAt(i12) instanceof fi4) {
                    arrayList.addAll(((fi4) hk3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof fi4) {
                    arrayList.addAll(((fi4) view3).getThemeDescriptions());
                }
            }
            fi4 fi4Var = hk3Var3.P0;
            if (fi4Var != null) {
                arrayList.addAll(fi4Var.getThemeDescriptions());
            }
            arrayList.add(new csb(uz9Var.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
            arrayList.add(new csb(uz9Var.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y6));
            arrayList.addAll(j2f.a(new t10(hk3Var3, (byte) 17), brb.y8));
        }
        am3 am3Var = this.O1;
        byte b2 = 18;
        if (am3Var != null) {
            arrayList.addAll(j2f.a(new t10(new ke3(am3Var, (byte) 4), b2), brb.d6, brb.G6, brb.y6));
        }
        zbc zbcVar = this.P1;
        if (zbcVar != null) {
            arrayList.addAll(j2f.a(new t10(new ke3(zbcVar, (byte) 5), b2), brb.d6, brb.G6, brb.y6, brb.I6, brb.q7));
        }
        l9 l9Var = this.N1;
        if (l9Var != null) {
            arrayList.addAll(j2f.a(new t10(new ke3(l9Var, b), b2), brb.d6, brb.G6, brb.y6, brb.I6, brb.q7));
        }
        return arrayList;
    }

    public final void h3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 r = this.actionBar.r(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new ge0(true));
            asb.s(this.i1, brb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = brb.z8;
            asb.R(imageView2, brb.f0(getThemedColor(i), 1, -1), null, asb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new fi3(this, b));
            r.addView(this.i1, dve.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(r.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(hm.o());
        this.j1.setTextColor(getThemedColor(brb.y8));
        r.addView(this.j1, dve.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new a12((byte) 5));
        this.m1 = r.g(100, R.drawable.msg_pin, hm.L(48.0f));
        this.n1 = r.g(op7.o1, R.drawable.msg_mute, hm.L(48.0f));
        this.o1 = r.g(op7.r1, R.drawable.msg_archive, hm.L(48.0f));
        this.l1 = r.h(op7.m1, R.drawable.msg_delete, hm.L(48.0f), nd6.M0(2131751531, null));
        r7 h = r.h(0, R.drawable.ic_ab_other, hm.L(48.0f), nd6.M0(2131754834, null));
        r.addView(new View(getParentActivity()), dve.o(5, -1));
        this.s1 = h.e(op7.p1, R.drawable.msg_archive, nd6.M0(2131754133, null));
        this.p1 = h.e(op7.s1, R.drawable.msg_pin, nd6.M0(2131751386, null));
        this.q1 = h.e(op7.t1, R.drawable.msg_addfolder, nd6.M0(2131750745, null));
        this.r1 = h.e(op7.u1, R.drawable.msg_removefolder, nd6.M0(2131750643, null));
        this.u1 = h.e(101, R.drawable.msg_markread, nd6.M0(2131748403, null));
        this.t1 = h.e(op7.n1, R.drawable.msg_clear, nd6.M0(2131752022, null));
        this.v1 = h.e(op7.q1, R.drawable.msg_block, nd6.M0(2131753653, null));
        this.n1.setOnLongClickListener(new ji3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final void h4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[EDGE_INSN: B:63:0x01b5->B:64:0x01b5 BREAK  A[LOOP:3: B:55:0x01a4->B:61:0x01b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h5(long j, View view) {
        ArrayList o3;
        int i;
        TLRPC.EncryptedChat b1;
        ValueAnimator valueAnimator;
        int i2;
        al3[] al3VarArr;
        float max;
        ok3 ok3Var;
        ge0 ge0Var;
        A2(j, view);
        boolean z = this.actionBar.z();
        ArrayList arrayList = this.K2;
        boolean z2 = true;
        char c = 1;
        if (!z) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof f47)) {
                    this.actionBar.setBackButtonDrawable(new ge0(false));
                }
            } else {
                h3(null);
            }
            hm.t1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(brb.d6));
            this.actionBar.S(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.z() && !this.actionBar.A(null))) {
                o3 = getMessagesController().X0(this.Y2);
            } else if (K3(this.f0[0])) {
                ee7 s3 = s3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && s3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (fh3.B(j2) && (b1 = getMessagesController().b1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = b1.user_id;
                        }
                        if (s3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.f0 != null) {
                        int i5 = 0;
                        while (true) {
                            al3[] al3VarArr2 = this.f0;
                            if (i5 >= al3VarArr2.length) {
                                break;
                            }
                            al3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = ye7.t5;
                    G5(131072, true);
                }
                if (!this.s3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.k1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(a.getCurrentActionBarHeight() / 2);
                        hm.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.x3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.x3 = ValueAnimator.ofFloat(this.w3, 1.0f);
                i2 = 0;
                while (true) {
                    al3VarArr = this.f0;
                    if (i2 < al3VarArr.length) {
                        break;
                    }
                    al3 al3Var = al3VarArr[i2];
                    if (al3Var != null) {
                        al3Var.a.K0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, hm.L((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new oi3(this, max, (byte) 0));
                this.x3.addListener(new bk3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(r53.f);
                this.x3.setDuration(200L);
                this.x3.start();
                ok3Var = this.A0;
                if (ok3Var != null) {
                    ok3Var.c(brb.xi, brb.wi, brb.vi, brb.yi, brb.w8);
                }
                ge0Var = this.g1;
                if (ge0Var != null) {
                    ge0Var.c(true, 1.0f);
                }
                z2 = false;
            } else {
                o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = o3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!H3(dialog2)) {
                        if (!getMessagesController().H2(dialog2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.s3) {
            }
            valueAnimator = this.x3;
            if (valueAnimator != null) {
            }
            this.x3 = ValueAnimator.ofFloat(this.w3, 1.0f);
            i2 = 0;
            while (true) {
                al3VarArr = this.f0;
                if (i2 < al3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, hm.L((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new oi3(this, max, (byte) 0));
            this.x3.addListener(new bk3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(r53.f);
            this.x3.setDuration(200L);
            this.x3.start();
            ok3Var = this.A0;
            if (ok3Var != null) {
            }
            ge0Var = this.g1;
            if (ge0Var != null) {
            }
            z2 = false;
        } else if (arrayList.isEmpty()) {
            A3(true);
            return;
        }
        p5(false);
        this.j1.a(arrayList.size(), z2);
    }

    public final void i3() {
        hk3 hk3Var = this.D0;
        if ((hk3Var != null && hk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        hk3 hk3Var2 = new hk3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new jcd((Object) this, (byte) 29));
        this.D0 = hk3Var2;
        this.glassEngine.c(hk3Var2);
        ((uk3) this.fragmentView).addView(this.D0, this.C0);
        hk3 hk3Var3 = this.D0;
        hk3Var3.e0.V = new jk3(this);
        hk3Var3.l0.setOnItemClickListener(new gi3(this, b3));
        this.D0.q0.setOnItemClickListener(new gi3(this, b));
        this.D0.x0.setOnItemClickListener(new hi3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new gi3(this, b2));
        this.D0.b0.setOnItemClickListener(new gi3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new cj3(this));
        this.D0.setFilteredSearchViewDelegate(new gi3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        hm.A3(i, view, null);
        xx0.E.a();
        String r = j >= 0 ? nec.r(ye7.t1(this.currentAccount).Y1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? d41.b0(this).Q(R.raw.star_premium_2, 36, hm.S2(nd6.a0(null, null, 2131743383, r))) : d41.b0(this).K(R.raw.star_premium_2, hm.S2(nd6.a0(null, null, 2131743383, r)), nd6.M0(2131743382, null), new ki3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        sj3 sj3Var;
        return (this.l2 || (sj3Var = this.H3) == null || sj3Var.getFragment() == null) ? co2.h(getThemedColor(brb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // el6
    public final k15 j() {
        return this.r4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new ck3(this, parentActivity);
            FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            uk3 uk3Var = (uk3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            uk3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void j4() {
        ye7.t1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            al3[] al3VarArr = this.f0;
            if (i >= al3VarArr.length) {
                return;
            }
            if (z) {
                al3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void k3(final long j, final long j2, boolean z, final u2c u2cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (K2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (fh3.D(j)) {
                    TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
                    if (!Y1.mutual_contact) {
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = Y1;
                    chat = null;
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                    if (!de2.N(N0) || !de2.w(1, N0)) {
                        UndoView w32 = w3();
                        if (w32 != null) {
                            w32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = N0;
                    user = null;
                }
                ie ieVar = new ie(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().k1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new xi3(this, ieVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    ieVar.q(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.h2 == null || this.i2 == null) && this.j2 == null)) {
                if (i != 15) {
                    if (this.E2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mh7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, u2cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable ag2Var = new ag2((Object) this, j, (Object) new n40((Object) this, j, j2, (Object) u2cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().N0(Long.valueOf(-j)), ag2Var, null);
                    return;
                }
                TLRPC.User Y12 = getMessagesController().Y1(Long.valueOf(j));
                TLRPC.User Y13 = getMessagesController().Y1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = nd6.a0(null, null, 2131754035, nec.k(Y12, true), nec.k(Y13, true));
                ie ieVar2 = alertDialog$Builder.a;
                ieVar2.S = a0;
                ieVar2.U = TextUtils.concat(hm.S2(nd6.a0(null, null, 2131754036, nec.k(Y12, true), nec.k(Y13, true))));
                alertDialog$Builder.j(nd6.a0("Send", null, 2131745336, new Object[0]), new uh2(ag2Var, (byte) 25));
                alertDialog$Builder.g(nd6.a0("Cancel", null, 2131752538, new Object[0]), new ou9((byte) 22));
                showDialog(ieVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (fh3.B(j)) {
                    TLRPC.User Y14 = getMessagesController().Y1(Long.valueOf(getMessagesController().b1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (Y14 == null) {
                        return;
                    }
                    M0 = nd6.M0(2131745292, null);
                    b0 = nd6.b0(this.h2, nec.r(Y14));
                    M02 = nd6.M0(2131745336, null);
                } else if (!fh3.D(j)) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(-j));
                    if (N02 == null) {
                        return;
                    }
                    String str = N02.title;
                    if (j2 != 0 && (f = getMessagesController().h4.f(N02.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = nd6.M0(2131754359, null);
                        b0 = nd6.b0(this.j2, str);
                        M02 = nd6.M0(2131754479, null);
                    } else {
                        M0 = nd6.M0(2131745292, null);
                        b0 = nd6.b0(this.i2, str);
                        M02 = nd6.M0(2131745336, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = nd6.M0(2131745292, null);
                    b0 = nd6.b0(this.i2, nd6.M0(2131745597, null));
                    M02 = nd6.M0(2131745336, null);
                } else {
                    TLRPC.User Y15 = getMessagesController().Y1(Long.valueOf(j));
                    if (Y15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = nd6.M0(2131745292, null);
                    b0 = nd6.b0(this.h2, nec.r(Y15));
                    M02 = nd6.M0(2131745336, null);
                }
                ie ieVar3 = alertDialog$Builder2.a;
                ieVar3.S = M0;
                ieVar3.U = hm.S2(b0);
                alertDialog$Builder2.j(M02, new fe() { // from class: yi3
                    @Override // fe
                    public final void v(ie ieVar4, int i2) {
                        bl3.this.k3(j, j2, false, u2cVar);
                    }
                });
                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                if (showDialog(ieVar3) == null) {
                    ieVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        ye7.t1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        hk3 hk3Var;
        boolean z6;
        wlc wlcVar;
        TLRPC.Chat chat;
        sj3 sj3Var;
        hk3 hk3Var2;
        hk3 hk3Var3;
        float f;
        pj3 pj3Var;
        hk3 hk3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            i3();
        } else {
            A5(false);
        }
        int i = this.T0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y1 = null;
        }
        this.s3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.v3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.n2 || (size <= 10 && !this.L)) {
                    z5 = true;
                    hk3Var = this.D0;
                    if (hk3Var != null) {
                        hk3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    wlcVar = this.b0;
                    if (wlcVar != null && hk3Var != null && !z5 && this.a3 == 0) {
                        wlc l = hk3Var.l(-2, false);
                        this.b0 = l;
                        this.a0.addView(l, 0, dve.e(-1, -1, op7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        hm.B2(wlcVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        c3(false);
                        this.D0.setKeyboardHeight(((uk3) this.fragmentView).getKeyboardHeight());
                        hk3 hk3Var5 = this.D0;
                        hk3Var5.D0.clear();
                        hk3Var5.M();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        vi4 vi4Var = new vi4(R.drawable.search_users_filled, 4, fh3.t(chat));
                        vi4Var.f = this.b3;
                        B2(vi4Var);
                    } else if (this.Y2 != 0 && ((sj3Var = this.H3) == null || !sj3Var.c())) {
                        B2(new vi4(R.drawable.chats_archive, 2131754111, null, 7));
                    }
                }
            }
            z5 = false;
            hk3Var = this.D0;
            if (hk3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            wlcVar = this.b0;
            if (wlcVar != null) {
            }
            if (this.a0 != null) {
                hm.B2(wlcVar);
                this.b0 = null;
            }
            if (this.D0 != null) {
            }
            chat = this.b3;
            if (chat == null) {
            }
        } else {
            s5(false, z7);
        }
        if (z7 && (hk3Var4 = this.D0) != null && hk3Var4.e0.M()) {
            hm.g3(getParentActivity(), this.classGuid);
        } else {
            hm.V2(getParentActivity(), this.classGuid);
        }
        if (!z && (pj3Var = this.F0) != null && this.H0) {
            pj3Var.setVisibility(0);
        }
        Object[] objArr = rha.o() == 0 || !ga6.e(32768);
        if (z7) {
            if (z) {
                hk3 hk3Var6 = this.D0;
                if (hk3Var6 != null) {
                    hk3Var6.setVisibility(0);
                    hk3 hk3Var7 = this.D0;
                    hk3Var7.setPosition(0);
                    if (hk3Var7.e0.b() > 0) {
                        hk3Var7.f0.g1(0, 0);
                    }
                    v66 v66Var = hk3Var7.k0;
                    if (v66Var != null) {
                        v66Var.g1(0, 0);
                    }
                    v66 v66Var2 = hk3Var7.p0;
                    if (v66Var2 != null) {
                        v66Var2.g1(0, 0);
                    }
                    v66 v66Var3 = hk3Var7.w0;
                    if (v66Var3 != null) {
                        v66Var3.g1(0, 0);
                    }
                    hk3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                wlc wlcVar2 = this.b0;
                if (wlcVar2 != null) {
                    wlcVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            hk3 hk3Var8 = this.D0;
            if (hk3Var8 != null) {
                asb.h(brb.d6, getResourceProvider(), hk3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            al3 al3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(al3Var, (Property<al3, Float>) property, z ? 0.0f : 1.0f));
            al3[] al3VarArr = this.f0;
            if (objArr == true) {
                al3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(al3VarArr[0], (Property<al3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<al3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            sj3 sj3Var2 = this.H3;
            if (sj3Var2 != null) {
                sj3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<sj3, Float>) property, z ? 0.0f : 1.0f));
            }
            hk3 hk3Var9 = this.D0;
            if (hk3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(hk3Var9, (Property<hk3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float L = hm.L(81.0f) + this.O + hm.L(48.0f);
                    hk3 hk3Var10 = this.D0;
                    if (z) {
                        f = L;
                        L = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(hk3Var10, this.J3, f, L));
                }
                hk3 hk3Var11 = this.D0;
                if (objArr == true) {
                    hk3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(hk3Var11, (Property<hk3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<hk3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                w5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new di3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(r53.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new yj3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            U4(false, true);
            al3[] al3VarArr2 = this.f0;
            if (z) {
                al3VarArr2[0].a.f1();
            } else {
                xk3 xk3Var = al3VarArr2[0].a;
                if (xk3Var.h1) {
                    xk3Var.h1 = false;
                    xk3Var.M0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            al3[] al3VarArr3 = this.f0;
            if (objArr == true) {
                al3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                al3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            hk3 hk3Var12 = this.D0;
            if (hk3Var12 != null) {
                hk3Var12.setAlpha(z ? 1.0f : 0.0f);
                hk3 hk3Var13 = this.D0;
                if (objArr == true) {
                    hk3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    hk3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            nk3 nk3Var = this.Y;
            if (nk3Var != null) {
                nk3Var.setTranslationY(u3() + (z ? -hm.L(36.0f) : 0));
            }
            if (this.F0 != null) {
                if (!this.H0 || isInPreviewMode() || z) {
                    this.F0.setVisibility(8);
                } else {
                    this.F0.setVisibility(0);
                }
            }
            X4(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (hk3Var3 = this.D0) != null) {
            hk3Var3.setPosition(hk3Var3.O(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (hk3Var2 = this.D0) != null) {
            hk3Var2.setPosition((hk3Var2.t0 ? 1 : 0) + 5);
            A5(true);
        }
        b3();
        q5();
    }

    public final void l3(Canvas canvas, int i) {
        qm5 qm5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, t3());
        float f = 1.0f;
        float f2 = 1.0f - this.z1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (qm5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) qm5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ye7.t1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || rha.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            w3a[] w3aVarArr = new w3a[1];
            TLRPC.User f = aec.h(aec.t0).f();
            yoa titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = hm.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int L = (-(this.actionBar.getHeight() - rect.centerY())) - hm.L(16.0f);
                i = hm.L(4.0f) + (rect.centerX() - hm.L(16.0f));
                zn znVar = this.G3;
                if (znVar != null) {
                    znVar.b(rect.centerX(), rect.centerY());
                }
                i2 = L;
            }
            tj3 tj3Var = new tj3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), w3aVarArr);
            if (f != null && fh3.g(f.emoji_status) > 0) {
                tj3Var.setExpireDateHint(fh3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                tj3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                tj3Var.setSelected(drawable2 instanceof wm ? Long.valueOf(((wm) drawable2).h()) : null);
            }
            tj3Var.setSaveState(1);
            tj3Var.y(this.F3, titleTextView);
            uj3 uj3Var = new uj3(this, tj3Var);
            this.N0 = uj3Var;
            w3aVarArr[0] = uj3Var;
            uj3Var.showAsDropDown(this.actionBar, hm.L(16.0f), i2, 48);
            w3aVarArr[0].a();
        }
    }

    public final void m3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            al3[] al3VarArr = this.f0;
            if (i >= al3VarArr.length) {
                return;
            }
            int childCount = al3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof xg3) {
                        xg3 xg3Var = (xg3) childAt;
                        if (xg3Var.getDialogId() == j) {
                            xg3Var.e0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void m4() {
        ye7.t1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.H.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [bl3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
        boolean V = de2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = nd6.a0(null, null, 2131754035, chat.title, nec.k(Y1, true));
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = a02;
        SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, 2131754036, chat.title, nec.k(Y1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().A2(chat, Y1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = nd6.a0(null, null, 2131754038, nec.k(Y1, true), chat.title);
        } else {
            String k = nec.k(Y1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = re9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                ow6.q(1, V ? nd6.M0(2131751257, null) : nd6.M0(2131751256, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                ow6.q(1, nd6.M0(2131751245, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                ow6.q(1, nd6.M0(2131751252, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                ow6.q(1, nd6.M0(V ? 2131751254 : 2131751249, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                ow6.q(1, nd6.M0(2131751261, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                ow6.q(1, nd6.M0(2131751263, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                ow6.q(1, nd6.M0(2131751246, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                ow6.q(1, nd6.M0(2131751264, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                ow6.q(1, nd6.M0(2131751236, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                ow6.q(1, nd6.M0(2131744526, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                ow6.q(1, nd6.M0(2131748414, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((se9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((se9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = nd6.a0(null, null, 2131754037, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", hm.S2(a0));
        ieVar.U = TextUtils.concat(S2, charSequence);
        alertDialog$Builder.j(nd6.a0("Send", null, 2131745336, new Object[0]), new te(runnable, (byte) 7));
        alertDialog$Builder.g(nd6.a0("Cancel", null, 2131752538, new Object[0]), new te(runnable2, (byte) 8));
        showDialog(ieVar);
    }

    public final void n4(nk0 nk0Var) {
        ArrayList arrayList = nk0Var.c;
        if (arrayList.size() != 1) {
            uy4.g1(false, nk0Var);
            return;
        }
        rz4 rz4Var = new rz4(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        rz4Var.b1(true);
        showDialog(rz4Var);
    }

    public final void n5(boolean z) {
        al3[] al3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            al3VarArr = this.f0;
            if (i2 >= al3VarArr.length) {
                break;
            }
            al3VarArr[i2].a.E0();
            i2++;
        }
        char c = (!z || al3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = al3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().U0().size()) {
            return;
        }
        ee7 ee7Var = (ee7) getMessagesController().U0().get(this.f0[c].h);
        boolean d = ee7Var.d();
        al3[] al3VarArr2 = this.f0;
        if (d) {
            al3 al3Var = al3VarArr2[c];
            al3Var.s = this.T0;
            xk3 xk3Var = al3Var.a;
            int i4 = xk3.C3;
            xk3Var.F1();
        } else {
            if (al3VarArr2[c ^ 1].s == 7) {
                al3VarArr2[c].s = 8;
            } else {
                al3VarArr2[c].s = 7;
            }
            al3VarArr2[c].a.setScrollEnabled(true);
            ye7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            ee7[] ee7VarArr = messagesController.N;
            ee7 ee7Var2 = ee7VarArr[c2];
            if (ee7Var2 != ee7Var) {
                ee7VarArr[c2] = ee7Var;
                int i5 = c2 ^ 1;
                if (ee7VarArr[i5] == ee7Var) {
                    ee7VarArr[i5] = null;
                }
                if (ee7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (ee7Var2 != null) {
                    ee7Var2.k.clear();
                    ee7Var2.l.clear();
                }
            }
        }
        al3[] al3VarArr3 = this.f0;
        if (al3VarArr3.length > 1) {
            al3VarArr3[1].F = ee7Var.p;
        }
        al3 al3Var2 = al3VarArr3[c];
        fj3 fj3Var = al3Var2.d;
        fj3Var.h = al3Var2.s;
        fj3Var.f();
        al3 al3Var3 = this.f0[c];
        bj3 bj3Var = al3Var3.c;
        if (al3Var3.s == 0 && y3() && this.f0[c].w == 2) {
            i = 1;
        }
        bj3Var.g1(i, (int) this.O);
        M2(this.f0[c]);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList o3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.T1) != null) {
            return arrayList;
        }
        ye7 t1 = ye7.t1(k5.a(i).a);
        zj6 zj6Var = t1.R;
        ArrayList arrayList2 = t1.K;
        ArrayList arrayList3 = t1.J;
        ArrayList arrayList4 = t1.I;
        ArrayList arrayList5 = t1.H;
        ArrayList arrayList6 = t1.M;
        ArrayList arrayList7 = t1.G;
        if (i2 == 0) {
            return (i3 == 0 && E3()) ? t1.r4 : t1.X0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return t1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new wk3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new wk3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && de2.U(i, -dialog.id)) || (this.x2 && (de2.m0(i, -dialog.id) || !de2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new wk3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return t1.E;
        }
        if (i2 == 4 || i2 == 12) {
            return arrayList2;
        }
        if (i2 == 5) {
            return arrayList3;
        }
        if (i2 == 6 || i2 == 11) {
            return arrayList6;
        }
        if (i2 == 7 || i2 == 8) {
            ee7 ee7Var = t1.N[i2 != 7 ? 1 : 0];
            return ee7Var == null ? t1.X0(i3) : this.T0 == 3 ? ee7Var.l : ee7Var.k;
        }
        if (i2 == 9) {
            return t1.L;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User Y1 = t1.Y1(Long.valueOf(this.I));
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = t1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (A4(getMessagesController().Y1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !zj6Var.d(user.id) && A4(user)) {
                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_dialog.peer = tL_peerUser;
                        long j2 = user.id;
                        tL_peerUser.user_id = j2;
                        tL_dialog.id = j2;
                        arrayList9.add(tL_dialog);
                    }
                }
            } else {
                boolean z3 = requestPeerType instanceof TLRPC.TL_requestPeerTypeChat;
                if (z3 || (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
                    ConcurrentHashMap concurrentHashMap2 = t1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (z4(getMessagesController().N0(Long.valueOf(-dialog3.id)), Y1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !zj6Var.d(-chat.id) && z4(chat, Y1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (de2.T(chat)) {
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_dialog2.peer = tL_peerChannel;
                                j = chat.id;
                                tL_peerChannel.channel_id = j;
                            } else {
                                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                                tL_dialog2.peer = tL_peerChat;
                                j = chat.id;
                                tL_peerChat.chat_id = j;
                            }
                            tL_dialog2.id = -j;
                            arrayList9.add(tL_dialog2);
                        }
                    }
                }
            }
            return arrayList9;
        }
        ArrayList arrayList10 = this.Z3;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.Z3 = new ArrayList();
        r9 = i2 == 16;
        if (this.B2 || this.C2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj3;
                TLRPC.User Y12 = t1.Y1(Long.valueOf(dialog4.id));
                if (Y12 != null && !nec.z(Y12)) {
                    if (!r9) {
                        if (Y12.bot) {
                            if (this.C2) {
                                if (nec.D(Y12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (nec.D(Y12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!nec.C(Y12.id) && !ye7.L2(Y12)) {
                        this.Z3.add(dialog4);
                    }
                }
            }
        }
        if (this.x2 || (((z2 = this.z2) && this.y2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj4;
                TLRPC.Chat N0 = t1.N0(Long.valueOf(-dialog5.id));
                if (N0 != null && !de2.V(N0)) {
                    if (r9) {
                        if (de2.n0(N0)) {
                            this.Z3.add(dialog5);
                        }
                    } else if (t1.x(dialog5)) {
                        this.Z3.add(dialog5);
                    }
                }
            }
        } else if (z2 || this.y2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                TLRPC.Dialog dialog6 = (TLRPC.Dialog) obj5;
                TLRPC.Chat N02 = t1.N0(Long.valueOf(-dialog6.id));
                if (N02 != null && !de2.V(N02)) {
                    if (r9) {
                        if (de2.n0(N02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (t1.x(dialog6)) {
                        if (this.z2) {
                            if (!de2.n0(N02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && de2.n0(N02)) {
                            this.Z3.add(dialog6);
                        }
                    }
                }
            }
        }
        if (this.A2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                TLRPC.Dialog dialog7 = (TLRPC.Dialog) obj6;
                TLRPC.Chat N03 = t1.N0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (N03 instanceof TLRPC.TL_channel) {
                        this.Z3.add(dialog7);
                    }
                } else if (t1.x(dialog7)) {
                    this.Z3.add(dialog7);
                }
            }
        }
        ye7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.u4);
        }
        return this.Z3;
    }

    public final void o4() {
        pk0 a = pk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        nk0 nk0Var = a.c;
        if (nk0Var != null && !set.contains(nk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ye7.t1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            op7.f(i).k(op7.j5, new Object[0]);
        }
        ye7.t1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        v31 G = d41.b0(this).G(R.raw.gift, 4, nd6.M0(2131753291, null));
        G.j = 5000;
        G.j();
    }

    public final void o5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        wy9 wy9Var = this.a0;
        float measuredHeight = (wy9Var == null || wy9Var.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float L = this.L ? hm.L(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + te4.A(1.0f, f9, L, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        nk3 nk3Var = this.Y;
        float L2 = hm.L(4.0f) * ((nk3Var == null || nk3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        ok3 ok3Var = this.A0;
        if (ok3Var != null) {
            ok3Var.setTranslationY(f10 - L2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + hm.L(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        el3 el3Var = this.L1;
        if (el3Var != null) {
            el3Var.setTranslationY(hm.R1(f3 - L2, (-hm.L(3.0f)) - (this.b0 == null ? hm.L(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        dl3 dl3Var = this.M1;
        if (dl3Var != null) {
            dl3Var.setTranslationY(f10 - L2);
            float U1 = hm.U1(Math.min(f6, f4), hm.L(7.0f), hm.L(50.0f));
            dl3 dl3Var2 = this.M1;
            float min = Math.min(hm.L(40.0f), (f7 + f5) - U1);
            Matrix matrix = dl3Var2.b;
            if (dl3Var2.e != U1 || dl3Var2.f != min) {
                dl3Var2.e = U1;
                dl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, U1);
                LinearGradient linearGradient = dl3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                dl3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f4, f6));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.H3.c() || !this.H3.getFragment().onBackPressed(z)) {
            bw5 bw5Var = this.M0;
            if (bw5Var == null) {
                ok3 ok3Var = this.A0;
                if (ok3Var == null || !ok3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.z()) {
                        if (!this.b.f) {
                            ok3 ok3Var2 = this.A0;
                            if (ok3Var2 != null && ok3Var2.getVisibility() == 0 && !this.j3) {
                                ok3 ok3Var3 = this.A0;
                                if (!ok3Var3.Q && !this.o3) {
                                    ArrayList arrayList = ok3Var3.h;
                                    if (!arrayList.isEmpty() && ok3Var3.M != ((gh4) arrayList.get(0)).a) {
                                        if (z) {
                                            ok3 ok3Var4 = this.A0;
                                            ArrayList arrayList2 = ok3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                ok3Var4.i((gh4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            ij3 ij3Var = this.D1;
                            if (ij3Var == null || !ij3Var.V0()) {
                                pj3 pj3Var = this.F0;
                                if (pj3Var.P != 0 || pj3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                pj3Var.h.A0(0);
                                return false;
                            }
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        hk3 hk3Var = this.D0;
                        if (hk3Var != null && hk3Var.getVisibility() == 0) {
                            this.D0.S(false);
                        }
                        A3(true);
                        return false;
                    }
                } else if (z) {
                    ok3Var.setIsEditing(false);
                    d5(false);
                    return false;
                }
            } else if (z) {
                bw5Var.u();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            hk3 hk3Var2 = this.D0;
            if (hk3Var2 != null) {
                hk3Var2.T();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        tb tbVar;
        ok3 ok3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.p(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                hk3 hk3Var = this.D0;
                if (hk3Var != null) {
                    hk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (ok3Var = this.A0) != null && ok3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.O);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.f0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        ei5 ei5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences f1 = ye7.f1();
            boolean z = f1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ye7.f1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                f1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (ei5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ei5Var.w();
        }
        hm.d3(new ki3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bw5 bw5Var = this.M0;
        if (bw5Var != null) {
            bw5Var.u();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ie ieVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (ieVar = this.V1) != null && dialog == ieVar && getParentActivity() != null) {
            C2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.n2 = bundle.getBoolean("onlySelect", false);
            this.o2 = this.arguments.getBoolean("canSelectTopics", false);
            this.s2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.T0 = this.arguments.getInt("dialogsType", 0);
            this.P0 = this.arguments.getBoolean("quote", false);
            this.O0 = this.arguments.getBoolean("reply_to", false);
            this.Q0 = this.arguments.getLong("reply_to_author", 0L);
            this.R0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.S0 = this.arguments.getLong("forward_into_channel", 0L);
            this.h2 = this.arguments.getString("selectAlertString");
            this.i2 = this.arguments.getString("selectAlertStringGroup");
            this.j2 = this.arguments.getString("addToGroupAlertString");
            this.t2 = this.arguments.getBoolean("allowSwitchAccount");
            this.u2 = this.arguments.getBoolean("checkCanWrite", true);
            this.v2 = this.arguments.getBoolean("afterSignup", false);
            this.Y2 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.a3 = j;
            if (j != 0) {
                this.b3 = getMessagesController().N0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().O0(this.a3);
            }
            this.k2 = this.arguments.getBoolean("resetDelegate", true);
            this.U0 = this.arguments.getInt("messagesCount", 0);
            this.V0 = this.arguments.getInt("hasPoll", 0);
            this.W0 = this.arguments.getBoolean("hasInvoice", false);
            this.w2 = this.arguments.getBoolean("showSetPasswordConfirm", this.w2);
            this.arguments.getInt("otherwiseRelogin");
            this.x2 = this.arguments.getBoolean("allowGroups", true);
            this.y2 = this.arguments.getBoolean("allowMegagroups", true);
            this.z2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.A2 = this.arguments.getBoolean("allowChannels", true);
            this.B2 = this.arguments.getBoolean("allowUsers", true);
            this.C2 = this.arguments.getBoolean("allowBots", true);
            this.D2 = this.arguments.getBoolean("closeFragment", true);
            this.G = this.arguments.getBoolean("allowGlobalSearch", true);
            this.X = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.H = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.I = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.T0 == 0) {
            this.W1 = ye7.g1().getBoolean("askAboutContacts", true);
            rha.t();
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new nba(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(op7.l4);
            if (!this.n2) {
                this.L3.e(op7.L4);
                this.L3.e(op7.D4);
                this.L3.b(op7.Q2);
                this.L3.b(op7.d2);
            }
            nba nbaVar = this.L3;
            nbaVar.b(op7.r);
            nbaVar.b(op7.N2);
            nbaVar.b(op7.O2);
            nbaVar.b(op7.P2);
            nbaVar.b(2);
            nbaVar.b(op7.Y);
            nbaVar.b(op7.N);
            nbaVar.b(op7.H2);
            nbaVar.b(op7.h0);
            nbaVar.b(op7.f0);
            nbaVar.b(op7.I);
            nbaVar.b(op7.J);
            nbaVar.b(op7.L);
            nbaVar.b(op7.P0);
            nbaVar.b(op7.s0);
            nbaVar.b(op7.t5);
            nbaVar.b(op7.S0);
            nbaVar.b(op7.T1);
            nbaVar.b(op7.e5);
            nbaVar.b(op7.J2);
            nbaVar.b(op7.d0);
            nbaVar.b(op7.s1);
            nbaVar.b(op7.b5);
            nbaVar.b(op7.c5);
            nbaVar.b(op7.M);
            nbaVar.b(op7.p5);
            nbaVar.b(op7.i5);
            this.L3.e(op7.n0);
        }
        nba nbaVar2 = this.L3;
        nbaVar2.b(op7.v);
        nbaVar2.b(op7.V4);
        nbaVar2.b(op7.d5);
        nbaVar2.b(op7.T);
        nbaVar2.b(op7.O4);
        nbaVar2.b(op7.w5);
        nbaVar2.b(op7.y5);
        nbaVar2.b(op7.a3);
        nbaVar2.b(op7.e3);
        nbaVar2.b(op7.j5);
        nbaVar2.b(op7.z3);
        nbaVar2.b(op7.B3);
        nbaVar2.b(op7.V5);
        nbaVar2.b(op7.W5);
        nbaVar2.b(op7.R3);
        nbaVar2.b(op7.S3);
        if (this.T0 == 0) {
            this.L3.b(op7.C5);
            this.L3.b(op7.P1);
        }
        x4(getAccountInstance());
        z8b P1 = getMessagesController().P1();
        if (!P1.A) {
            P1.V();
            if (!P1.s) {
                ConnectionsManager.getInstance(P1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new d8b(P1, (byte) 4));
            }
        }
        getMessagesController().k3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            la3 la3Var = this.X3;
            if (la3Var.getParent() != null) {
                ((ViewGroup) la3Var.getParent()).removeView(la3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            z8b P12 = getMessagesController().P1();
            if (P12.z) {
                P12.S(true);
            }
        } else {
            getMessagesController().P1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            gw9 G1 = getMessagesController().G1();
            if (!G1.e) {
                G1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().f3(0, this.a3, true);
        }
        pk0 a = pk0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = f21.a;
                z = j3 > 43200000;
            }
            if (!z) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(a.b);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(currentTimeMillis);
                z = (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1)) ? false : true;
            }
            if (z) {
                a.e = true;
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new zf(a, (byte) 3));
            }
        }
        this.o4 = this.X ? hm.L(72.0f) : 0;
        this.p4 = this.X ? hm.L(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        hm.r(this.T3);
        hm.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        nba nbaVar = this.L3;
        if (nbaVar != null) {
            nbaVar.a();
            this.L3 = null;
        }
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.i1();
        }
        mha mhaVar = this.I2;
        if (mhaVar != null) {
            mhaVar.j();
        }
        ye3 ye3Var = this.J2;
        if (ye3Var != null) {
            hm.r(ye3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = uz4.l1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ij3 ij3Var = this.D1;
            int i = 0;
            if (ij3Var == null || !ij3Var.V0()) {
                while (true) {
                    al3[] al3VarArr = this.f0;
                    if (i >= al3VarArr.length) {
                        break;
                    }
                    al3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    v31 v31Var = this.q3;
                    if (v31Var != null) {
                        v31Var.l();
                    }
                }
                hk3 hk3Var = this.D0;
                if (hk3Var != null) {
                    hk3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                al3[] al3VarArr2 = this.f0;
                if (i >= al3VarArr2.length) {
                    break;
                }
                al3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                v31 v31Var2 = this.q3;
                if (v31Var2 != null) {
                    v31Var2.l();
                }
            }
            hk3 hk3Var2 = this.D0;
            if (hk3Var2 != null) {
                hk3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hm.r(this.Q3);
        this.P3.y();
        v31 v31Var = this.T;
        if (v31Var != null) {
            v31Var.b();
            this.T = null;
        }
        sj3 sj3Var = this.H3;
        if (sj3Var != null) {
            sj3Var.r = true;
            zj3 zj3Var = sj3Var.a;
            if (zj3Var != null) {
                zj3Var.onPause();
            }
        }
        bw5 bw5Var = this.M0;
        if (bw5Var != null) {
            bw5Var.u();
        }
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.k1();
        }
        int i = 0;
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.f0 == null) {
            return;
        }
        while (true) {
            al3[] al3VarArr = this.f0;
            if (i >= al3VarArr.length) {
                return;
            }
            al3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ac0 ac0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (ac0Var = FilesMigrationService.e) == null) {
                    return;
                }
                ac0Var.E0();
                return;
            }
            return;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (iArr.length > i3) {
                String str = strArr[i3];
                str.getClass();
                switch (str) {
                    case "android.permission.POST_NOTIFICATIONS":
                        if (iArr[i3] == 0) {
                            nr7.n(this.currentAccount).Y();
                            break;
                        } else {
                            xq7.E0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            dp5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            hm.c3(new ki3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = ye7.g1().edit();
                            this.W1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.B0) {
            this.B0 = false;
            e5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        bl3 bl3Var;
        al3 al3Var;
        fj3 fj3Var;
        a0a a0aVar;
        tb tbVar;
        super.onResume();
        w4();
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            ArrayList arrayList = pj3Var.y;
            z8b z8bVar = pj3Var.s;
            z8bVar.k(z8bVar.g);
            z8bVar.k(z8bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = z8bVar.x(((vh3) arrayList.get(i)).c);
                if (x != null) {
                    z8bVar.Z(x);
                }
            }
        }
        sj3 sj3Var = this.H3;
        if (sj3Var != null) {
            sj3Var.r = false;
            zj3 zj3Var = sj3Var.a;
            if (zj3Var != null) {
                zj3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i2 >= al3VarArr.length) {
                    break;
                }
                al3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    al3[] al3VarArr2 = this.f0;
                    if (i3 >= al3VarArr2.length) {
                        break;
                    }
                    al3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        ij3 ij3Var = this.D1;
        if (ij3Var != null) {
            ij3Var.l1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        hk3 hk3Var = this.D0;
        if (hk3Var != null && (a0aVar = hk3Var.e0) != null) {
            a0aVar.f();
        }
        boolean z = this.v2 || getUserConfig().a0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        byte b2 = 9;
        if (z && this.Y2 == 0 && this.a3 == 0 && this.e2 && !this.n2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.e2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || f21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                bl3Var = this;
                bw2 bw2Var = new bw2(bl3Var, z4, z2, z3, parentActivity);
                if (bl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                hm.d3(bw2Var, j);
            } else {
                bl3Var = this;
            }
        } else {
            bl3Var = this;
            if (!bl3Var.n2 && bl3Var.Y2 == 0 && bl3Var.a3 == 0 && q6f.b() && !q6f.a()) {
                if (bl3Var.getParentActivity() == null) {
                    return;
                }
                if (!ye7.g1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
                    int i5 = brb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, bl3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, bl3Var.getResourceProvider());
                    String M0 = nd6.M0(2131746993, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.U = M0;
                    alertDialog$Builder.j(nd6.M0(2131746995, null), new gi3(bl3Var, b));
                    alertDialog$Builder.g(nd6.M0(2131751705, null), new lb3((byte) 17));
                    bl3Var.showDialog(ieVar);
                }
            } else if (bl3Var.Y2 == 0 && bl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (bl3Var.getParentActivity() == null) {
                    return;
                }
                if (!ye7.g1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bl3Var.getParentActivity());
                    int i6 = brb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, bl3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, bl3Var.getResourceProvider());
                    String M02 = nd6.M0(2131747009, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.U = M02;
                    alertDialog$Builder2.j(nd6.M0(2131746995, null), new gi3(bl3Var, b2));
                    alertDialog$Builder2.g(nd6.M0(2131751705, null), new lb3((byte) 18));
                    bl3Var.showDialog(ieVar2);
                }
            }
        }
        bl3Var.e5();
        if (bl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                al3[] al3VarArr3 = bl3Var.f0;
                if (i7 >= al3VarArr3.length) {
                    break;
                }
                al3 al3Var2 = al3VarArr3[i7];
                if (al3Var2.s == 0 && al3Var2.w == 2 && al3Var2.c.K0() == 0 && bl3Var.y3()) {
                    bl3Var.f0[i7].c.g1(1, (int) bl3Var.O);
                }
                al3[] al3VarArr4 = bl3Var.f0;
                if (i7 == 0) {
                    al3VarArr4[i7].d.getClass();
                } else {
                    al3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        bl3Var.g5();
        bl3Var.setBulletinDelegate(new s20(bl3Var, b2));
        if (bl3Var.s3) {
            hm.V2(bl3Var.getParentActivity(), bl3Var.classGuid);
        }
        bl3Var.G5(0, false);
        bl3Var.w5(false, true);
        bl3Var.E5(false);
        bl3Var.N2();
        bl3Var.X2();
        if (bl3Var.A0 == null || (al3Var = bl3Var.f0[0]) == null || (fj3Var = al3Var.d) == null) {
            return;
        }
        int i8 = fj3Var.h;
        if (i8 == 7 || i8 == 8) {
            ee7 ee7Var = bl3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (ee7Var != null) {
                bl3Var.A0.k(ee7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (rha.o() <= 0) {
            boolean z2 = f21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(brb.d6));
            H2();
            r5();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        bl3 bl3Var;
        sj3 sj3Var = this.H3;
        if (sj3Var == null || !sj3Var.c()) {
            if (z && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
                this.L0.setVisibility(8);
                this.L0.setBackground(null);
            }
            if (z && this.v2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).w0.c(false);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (bl3Var = this.Z2) != null) {
            bl3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        sj3 sj3Var = this.H3;
        if (sj3Var == null || !sj3Var.c()) {
            tb tbVar = this.L0;
            if (tbVar != null && tbVar.getVisibility() == 0) {
                tb tbVar2 = this.L0;
                if (z) {
                    tbVar2.setAlpha(1.0f - f);
                } else {
                    tbVar2.setAlpha(f);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        }
        X2();
    }

    public final float p3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - t3()) * this.r.e;
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            v31 I = d41.b0(this).I(R.raw.gift, nd6.M0(2131746553, null), nd6.M0(2131746552, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (userFull != null) {
            int i = userFull.flags2;
            if (tL_birthday == null) {
                userFull.flags2 = i & (-33);
            } else {
                userFull.flags2 = i | 32;
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().l2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            ht2.v(null, 2131743502, d41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = nd6.M0(2131746549, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131746550, null);
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            showDialog(ieVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x03ca, code lost:
    
        if (r1.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0408  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p5(boolean z) {
        boolean z2;
        r7 r7Var;
        ?? r5;
        a8 a8Var;
        r7 r7Var2;
        ok3 ok3Var;
        gh4 e;
        ok3 ok3Var2;
        gh4 e2;
        TLRPC.User Y1;
        this.X2 = false;
        this.V2 = 0;
        this.S2 = 0;
        this.R2 = 0;
        this.Q2 = 0;
        this.P2 = 0;
        this.W2 = 0;
        this.T2 = 0;
        this.U2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.K2;
        int size = arrayList.size();
        long e3 = getUserConfig().e();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i < size) {
            ArrayList arrayList2 = arrayList;
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean H3 = H3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().w2(j2)) {
                    this.W2++;
                }
                if (getMessagesController().q2(j2, 0L, null)) {
                    this.S2++;
                } else {
                    this.R2++;
                }
                if (z3) {
                    this.P2++;
                }
                if (this.Y2 == 1 || dialog.folder_id == 1) {
                    this.V2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().H2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!fh3.D(j2) || j2 == j || j2 == 489000 || ye7.L2(getMessagesController().Y1(Long.valueOf(j2)))) {
                    i7++;
                } else if (ow6.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (fh3.x(dialog)) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j2));
                    if (getMessagesController().H2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().t2;
                        int i9 = ye7.t5;
                        if (i8 == 1) {
                            i2++;
                            this.X2 = true;
                        }
                    } else {
                        if (H3) {
                            i6++;
                        } else {
                            this.Q2++;
                        }
                        if (N0 == null || !N0.megagroup) {
                            this.T2++;
                        } else if (de2.t0(N0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = fh3.y(dialog.id);
                    if (y) {
                        getMessagesController().N0(Long.valueOf(-dialog.id));
                    }
                    if (fh3.B(dialog.id)) {
                        TLRPC.EncryptedChat b1 = getMessagesController().b1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        Y1 = b1 != null ? getMessagesController().Y1(Long.valueOf(b1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        Y1 = (y || !fh3.D(dialog.id)) ? null : getMessagesController().Y1(Long.valueOf(dialog.id));
                    }
                    if (Y1 != null && Y1.bot) {
                        int i10 = ye7.t5;
                    }
                    if (H3) {
                        i6++;
                    } else {
                        this.Q2++;
                    }
                }
                i4++;
                i2++;
            }
            i++;
            arrayList = arrayList2;
            e3 = j;
        }
        ArrayList arrayList3 = arrayList;
        r7 r7Var3 = this.l1;
        if (r7Var3 != null) {
            if (i2 != size || i3 > 0) {
                r7Var3.setVisibility(8);
            } else {
                r7Var3.setVisibility(0);
            }
        }
        a8 a8Var2 = this.t1;
        if (a8Var2 != null) {
            int i11 = this.T2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                a8Var2.setVisibility(0);
                int i12 = this.T2;
                a8 a8Var3 = this.t1;
                if (i12 != 0) {
                    a8Var3.setText(nd6.M0(2131752021, null));
                } else {
                    a8Var3.setText(nd6.M0(2131752022, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.s1;
        if (a8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M0 = nd6.M0(2131743538, null);
                this.s1.j(M0, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M0);
                ok3 ok3Var3 = this.A0;
                if (ok3Var3 == null || ok3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = nd6.M0(2131754133, null);
                this.s1.j(M02, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M02);
                ok3 ok3Var4 = this.A0;
                if (ok3Var4 == null || ok3Var4.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else {
                a8Var4.setVisibility(8);
                this.o1.setVisibility(8);
            }
        }
        r7 r7Var4 = this.m1;
        if (r7Var4 != null && this.p1 != null) {
            if (this.Q2 + i6 == size && this.a3 == 0) {
                ok3 ok3Var5 = this.A0;
                if (ok3Var5 == null || ok3Var5.getVisibility() != 0) {
                    this.m1.setVisibility(0);
                    this.p1.setVisibility(8);
                } else {
                    this.p1.setVisibility(0);
                    this.m1.setVisibility(8);
                }
            } else {
                r7Var4.setVisibility(8);
                this.p1.setVisibility(8);
            }
        }
        a8 a8Var5 = this.v1;
        if (a8Var5 != null) {
            if (i7 != 0) {
                a8Var5.setVisibility(8);
            } else {
                a8Var5.setVisibility(0);
            }
        }
        if (this.r1 != null) {
            ok3 ok3Var6 = this.A0;
            boolean z4 = ok3Var6 == null || ok3Var6.getVisibility() != 0 || ((e2 = (ok3Var2 = this.A0).e()) != null && e2.a == ok3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= o3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            a8 a8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                a8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (ok3Var = this.A0).e()) != null && e.a == ok3Var.M) {
                            int i13 = gi4.w1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().G0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                ee7 ee7Var = (ee7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!gi4.E0(this, ee7Var, arrayList6, true, true).isEmpty() && !ee7Var.d()) {
                                    arrayList4.add(ee7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.q1.setVisibility(8);
                    }
                    this.q1.setVisibility(0);
                }
                r7Var = this.n1;
                if (r7Var != null) {
                    r5 = 0;
                } else if (this.S2 != 0) {
                    r7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.n1.setContentDescription(nd6.M0(2131752098, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(nd6.M0(2131752108, null));
                }
                a8Var = this.u1;
                if (a8Var != 0) {
                    if (this.P2 != 0) {
                        a8Var.j(nd6.M0(2131748403, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        a8Var.j(nd6.M0(2131748402, r5), R.drawable.msg_markunread, r5);
                        this.u1.setVisibility(0);
                    } else {
                        a8Var.setVisibility(8);
                    }
                }
                r7Var2 = this.m1;
                if (r7Var2 != null || this.p1 == null) {
                }
                if (this.Q2 != 0) {
                    r7Var2.setIcon(R.drawable.msg_pin);
                    this.m1.setContentDescription(nd6.M0(2131746932, null));
                    this.p1.setText(nd6.M0(2131751386, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(nd6.M0(2131743468, null));
                    this.p1.setText(nd6.M0(2131751385, null));
                    return;
                }
            }
            a8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.q1 != null) {
        }
        r7Var = this.n1;
        if (r7Var != null) {
        }
        a8Var = this.u1;
        if (a8Var != 0) {
        }
        r7Var2 = this.m1;
        if (r7Var2 != null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            V4(true);
        } else {
            this.g4 = null;
            this.f4 = false;
            V4(false);
            Z4(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                al3[] al3VarArr = this.f0;
                if (i >= al3VarArr.length) {
                    break;
                }
                al3VarArr[i].d.getClass();
                i++;
            }
        }
        ei5 ei5Var = this.q0;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        ei5 ei5Var2 = this.r0;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
        v31.e();
        return presentFragment;
    }

    public final int q3() {
        if (!this.L) {
            return hm.L(48.0f);
        }
        return hm.L(48.0f) + hm.L(81.0f);
    }

    public final /* synthetic */ void q4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (Z1 != null) {
            tL_birthday2 = Z1.birthday;
            Z1.flags2 |= 32;
            Z1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().k2();
        getConnectionsManager().sendRequest(updatebirthday, new fo0((Object) this, (Object) Z1, (Object) tL_birthday2, (byte) 21), 1024);
        ye7.t1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x092c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q5() {
        boolean z;
        sj3 sj3Var;
        fn0 fn0Var;
        boolean z2;
        boolean z3;
        l9 l9Var;
        sj3 sj3Var2;
        cx4 cx4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        zbc zbcVar;
        boolean z5;
        sj3 sj3Var3;
        long j;
        nk0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        am3 am3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (am3Var != null) {
            try {
                ((q49) ((rc0) am3Var.h.getImageReceiver().n0).K).M(null);
            } catch (Exception unused) {
            }
            am3 am3Var2 = this.O1;
            am3Var2.setCompact(false);
            am3Var2.a(aec.t0, null);
            df0 df0Var = am3Var2.h;
            df0Var.setVisibility(8);
            df0Var.b();
        }
        byte b3 = 19;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().y2()) {
                this.O1.setOnClickListener(new fi3(this, b6));
                this.O1.c(nd6.M0(2131754696, null), nd6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new fi3(this, b3));
                this.O1.b(uw3.p(nd6.M0(2131747325, null), this.O1.c, new ki3(this, b6)), nd6.M0(2131747326, null));
                this.O1.setOnCloseListener(new fi3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new fi3(this, (byte) 26));
                this.O1.b(uw3.p(nd6.M0(2131749264, null), this.O1.c, new ki3(this, b6)), nd6.M0(2131749268, null));
                this.O1.setOnCloseListener(new fi3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().x3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                s67.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable A5 = s67.A5(uw3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                s67.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(A5, s67.A5(uw3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: vi3
                    public final /* synthetic */ bl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        bl3 bl3Var = this.b;
                        switch (b7) {
                            case 0:
                                m11.u(bl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                bl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: vi3
                    public final /* synthetic */ bl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        bl3 bl3Var = this.b;
                        switch (b7) {
                            case 0:
                                m11.u(bl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                bl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && ye7.t1(this.currentAccount).v3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    e0b v = e0b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = fh3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().Y1(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().N0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            e0b v2 = e0b.v(this.currentAccount, false);
                            ArrayList arrayList2 = v2.z;
                            StringBuilder sb2 = new StringBuilder();
                            if (arrayList2.isEmpty()) {
                                sb = sb2;
                                j2 = j;
                                j3 = j2;
                            } else {
                                int i3 = 0;
                                long j7 = j;
                                j3 = j7;
                                while (i3 < arrayList2.size()) {
                                    TL_stars.StarsSubscription starsSubscription2 = (TL_stars.StarsSubscription) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = fh3.n(starsSubscription2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(n2));
                                        if (Y1 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(nec.r(Y1));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-n2));
                                        if (N0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(N0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: wi3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    bl3 bl3Var = bl3.this;
                                    new x1b(bl3Var.getParentActivity(), bl3Var.getResourceProvider(), j2, 2, sb3, new ai3(bl3Var, (byte) 21), j3).show();
                                }
                            });
                            am3 am3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            am3Var3.b(h2b.b1(false, nd6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), nd6.M0(2131744614, null));
                            this.O1.setOnCloseListener(new fi3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = pk0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().w3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            nk0 b7 = pk0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new sf3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(uw3.p(hm.N2(arrayList3.size() == 1 ? nd6.a0(null, null, 2131753667, nec.l((TLRPC.User) arrayList3.get(0))) : nd6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), brb.I6, 2, null, null), this.O1.c, new ki3(this, b6)), nd6.a0(null, null, arrayList3.size() == 1 ? 2131753668 : 2131753671, new Object[0]));
                            this.O1.setOnCloseListener(new fi3(this, (byte) 14));
                            e0b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && ye7.t1(this.currentAccount).v3.contains("BIRTHDAY_SETUP") && getMessagesController().Z1(getUserConfig().e()) != null && getMessagesController().Z1(getUserConfig().e()).birthday == null) {
                            rw2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new fi3(this, (byte) 15));
                            this.O1.b(uw3.p(nd6.M0(2131753673, null), this.O1.c, new ki3(this, b6)), nd6.a0(null, null, 2131753674, new Object[0]));
                            this.O1.setOnCloseListener(new fi3(this, (byte) 16));
                        } else if (!((ye7.t1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? ye7.t1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new x10((byte) 3));
                            this.O1.b(uw3.m(hm.N2(nd6.M0(2131749430, null), brb.I6, 2, null, null), null, false, null, 0), nd6.a0(null, null, 2131753292, new Object[0]));
                            this.O1.setOnCloseListener(new fi3(this, (byte) 17));
                        } else if (!ye7.t1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && ye7.t1(this.currentAccount).v3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && iu6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new fi3(this, (byte) 18));
                            this.O1.b(hm.N2(nd6.a0(null, null, 2131745759, iu6.d0(this.currentAccount).i0(false)), brb.I6, 2, null, null), nd6.M0(2131745760, null));
                        } else if (ye7.t1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(ye7.t1(this.currentAccount).v3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!ye7.t1(this.currentAccount).v3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!aec.h(this.currentAccount).p() ? iu6.d0(this.currentAccount).i0(false) == null : f21.b() || iu6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    ye7.f1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > ye7.f1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new fi3(this, (byte) 22));
                                    this.O1.b(hm.N2(nd6.a0(null, null, 2131751981, hm.i0(this.Q1.longValue(), false, false)), brb.I6, 2, null, null), nd6.M0(2131751982, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && ye7.t1(this.currentAccount).v3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new fi3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                rc0 rc0Var = new rc0((wqb) null);
                                rc0Var.setBounds(0, 0, hm.L(36.0f), hm.L(36.0f));
                                long e = getUserConfig().e();
                                rc0Var.A = true;
                                rc0Var.b = true;
                                rc0Var.c = false;
                                int i5 = brb.p8[rc0.d(e)];
                                wqb wqbVar = rc0Var.z;
                                rc0Var.d = brb.v0(i5, wqbVar);
                                rc0Var.e = brb.v0(brb.q8[rc0.d(e)], wqbVar);
                                rc0Var.n = (byte) 0;
                                rc0Var.m = false;
                                rc0.a("", "", "", rc0Var.q);
                                rc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(rc0Var);
                                this.O1.b(uw3.p(nd6.M0(2131749023, null), this.O1.c, new ki3(this, b6)), nd6.M0(2131749022, null));
                                this.O1.setOnCloseListener(new fi3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : ye7.t1(this.currentAccount).v3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = ye7.t1(this.currentAccount).v3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new fi3(this, (byte) 21));
                            this.O1.b(hm.N2(nd6.a0(null, null, this.C3 ? 2131745630 : 2131743429, iu6.d0(this.currentAccount).i0(false)), brb.I6, 2, null, null), nd6.M0(this.C3 ? 2131743432 : 2131745631, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new gza(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((ye7.t1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? ye7.t1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            sj3Var = this.H3;
            fn0Var = this.b;
            if ((sj3Var != null && sj3Var.c()) || fn0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            L2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().S1().b.isEmpty() && ((sj3Var3 = this.H3) == null || !sj3Var3.c()) && !fn0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        zbc zbcVar2 = new zbc(getParentActivity());
                        this.P1 = zbcVar2;
                        this.L1.addView(zbcVar2);
                    }
                    zbc zbcVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = zbcVar3.c;
                    TextView textView2 = zbcVar3.b;
                    ArrayList arrayList4 = ye7.t1(i6).S1().b;
                    ybc ybcVar = zbcVar3.d;
                    ybcVar.setText(nd6.M0(2131743533, null));
                    ybcVar.a(false, false);
                    ybc ybcVar2 = zbcVar3.e;
                    ybcVar2.setText(nd6.M0(2131743523, null));
                    ybcVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            wbc wbcVar = (wbc) arrayList4.get(0);
                            boolean z6 = wbcVar.a;
                            String str3 = wbcVar.f;
                            textView2.setText(nd6.M0(z6 ? 2131743513 : 2131743514, null));
                            String valueOf = String.valueOf(wbcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = b10.i(valueOf, str3);
                            if (wbcVar.a) {
                                textView.setText(nd6.a0(null, null, 2131743515, "@" + fh3.s(wbcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(nd6.a0(null, null, 2131743516, i7));
                                z5 = false;
                            }
                            ybcVar.setOnClickListener(new vm1(this, z5, i6, arrayList4));
                            ybcVar2.setOnClickListener(new af((Object) zbcVar3, i6, (Object) arrayList4, (byte) 19));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(nd6.M0(2131743514, null));
                            String str4 = ((wbc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((wbc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(nd6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(nd6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    ybcVar.setOnClickListener(new vm1(this, z5, i6, arrayList4));
                    ybcVar2.setOnClickListener(new af((Object) zbcVar3, i6, (Object) arrayList4, (byte) 19));
                }
                zbcVar = this.P1;
                if (zbcVar != null) {
                    this.L1.j(zbcVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                gx4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().Y3;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            dx4 dx4Var = (dx4) longSparseArray.valueAt(i9);
                            cx4 cx4Var2 = dx4Var.b;
                            if (cx4Var2 != null && !cx4Var2.f() && (tL_starGiftAuctionState = (cx4Var = dx4Var.b).f) != null && (i = cx4Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                            }
                        }
                        Collections.sort(arrayList5);
                        int size2 = arrayList5.size();
                        long j9 = 0;
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayList5.get(i10);
                            i10++;
                            Long l = (Long) obj;
                            j9 = iu6.r(iu6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new lc(0 == true ? 1 : 0), new iv4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((sj3Var2 = this.H3) == null || !sj3Var2.c()) && !fn0Var.f)) {
                            z3 = true;
                            if (z3 && this.N1 == null) {
                                l9 l9Var2 = new l9(getParentActivity(), this.currentAccount);
                                this.N1 = l9Var2;
                                this.L1.addView(l9Var2);
                            }
                            l9Var = this.N1;
                            if (l9Var != null) {
                                this.L1.j(l9Var, z3, true);
                                return;
                            }
                            return;
                        }
                    }
                }
                z2 = false;
                if (!giftAuctionsController.c.isEmpty()) {
                    z3 = true;
                    if (z3) {
                        l9 l9Var22 = new l9(getParentActivity(), this.currentAccount);
                        this.N1 = l9Var22;
                        this.L1.addView(l9Var22);
                    }
                    l9Var = this.N1;
                    if (l9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            l9Var = this.N1;
            if (l9Var != null) {
            }
        }
        z = false;
        sj3Var = this.H3;
        fn0Var = this.b;
        if (sj3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            L2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                zbcVar = this.P1;
                if (zbcVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.L1.j(this.O1, z, true);
        L2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final int r3() {
        if (this.L) {
            return hm.L(81.0f);
        }
        return 0;
    }

    public final void r4() {
        ye7.t1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        v31 K = d41.b0(this).K(R.raw.chats_infotip, nd6.M0(2131753675, null), nd6.M0(2131745191, null), new ai3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        az9 az9Var;
        xk3 xk3Var;
        try {
            ij3 ij3Var = this.D1;
            if (ij3Var != null && ij3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(brb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(brb.y8));
            }
            ok3 ok3Var = this.A0;
            int i = 0;
            if (ok3Var != null && (ok3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.z() ? brb.xi : brb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.M(getThemedColor(brb.Q8), false);
                    this.actionBar.M(getThemedColor(brb.R8), true);
                }
                if (this.actionBar.z()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(brb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    al3[] al3VarArr = this.f0;
                    if (i >= al3VarArr.length) {
                        break;
                    }
                    al3 al3Var = al3VarArr[i];
                    if (al3Var != null && (xk3Var = al3Var.a) != null) {
                        xk3Var.setGlowColor(getThemedColor(brb.d6));
                    }
                    i++;
                }
            }
            hk3 hk3Var = this.D0;
            if (hk3Var != null && (az9Var = hk3Var.b0) != null) {
                az9Var.setGlowColor(getThemedColor(brb.d6));
            }
            kj3 kj3Var = this.E1;
            if (kj3Var != null) {
                kj3Var.setScrimViewBackgroundColor(getThemedColor(brb.d6));
            }
            ei5 ei5Var = this.q0;
            if (ei5Var != null) {
                ei5Var.i(getThemedColor(brb.wj));
            }
            ei5 ei5Var2 = this.r0;
            if (ei5Var2 != null) {
                ei5Var2.i(getThemedColor(brb.wj));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final ee7 s3(al3 al3Var) {
        if (al3Var == null) {
            return null;
        }
        int i = al3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[al3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void s4() {
        ye7.t1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        v31 G = d41.b0(this).G(R.raw.gift, 4, nd6.M0(2131753291, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0308  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        ee7 ee7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        sj3 sj3Var = this.H3;
        if (sj3Var == null || !sj3Var.c()) {
            bw5 bw5Var = this.M0;
            String str = null;
            if (bw5Var != null) {
                bw5Var.u();
                this.M0 = null;
            }
            ArrayList U0 = getMessagesController().U0();
            int size = U0.size();
            fn0 fn0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.A0.getVisibility() != 8) {
                    this.A0.setIsEditing(false);
                    d5(false);
                    this.p3 = false;
                    if (this.o3) {
                        this.o3 = false;
                        this.f0[0].setTranslationX(0.0f);
                        this.f0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.f0[0].h != this.A0.getDefaultTabId()) {
                        this.f0[0].h = this.A0.getDefaultTabId();
                        fj3 fj3Var = this.f0[0].d;
                        fj3Var.h = 0;
                        fj3Var.f();
                        al3 al3Var = this.f0[0];
                        al3Var.s = this.T0;
                        al3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    al3 al3Var2 = this.f0[1];
                    al3Var2.h = 0;
                    fj3 fj3Var2 = al3Var2.d;
                    fj3Var2.h = 0;
                    fj3Var2.f();
                    al3 al3Var3 = this.f0[1];
                    al3Var3.s = this.T0;
                    al3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            fn0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        al3[] al3VarArr = this.f0;
                        if (i >= al3VarArr.length) {
                            break;
                        }
                        al3 al3Var4 = al3VarArr[i];
                        if (al3Var4.s == 0 && al3Var4.w == 2 && y3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
                            this.f0[i].c.g1(1, (int) this.O);
                        }
                        this.f0[i].a.setScrollingTouchSlop(0);
                        this.f0[i].a.requestLayout();
                        this.f0[i].requestLayout();
                        i++;
                    }
                    this.A0.M = -1;
                    r5 = 0;
                }
            } else if (z || this.A0.getVisibility() != 0) {
                boolean z8 = this.A0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.A0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.X3 != null) ? false : z2;
                    if (!this.s3) {
                        fn0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.A0.getCurrentTabId();
                int currentTabStableId = this.A0.getCurrentTabStableId();
                if (currentTabId == this.A0.getDefaultTabId() || currentTabId < U0.size()) {
                    objArr = false;
                } else {
                    this.A0.M = -1;
                    objArr = true;
                }
                ok3 ok3Var = this.A0;
                ok3Var.h.clear();
                ok3Var.l0.clear();
                ok3Var.n0.clear();
                ok3Var.o0.clear();
                ok3Var.p0.clear();
                ok3Var.q0.clear();
                ok3Var.N = 0;
                int size2 = U0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((ee7) U0.get(i2)).d()) {
                        this.A0.b(i2, 0, nd6.M0(2131750740, str), null, false, true, ((ee7) U0.get(i2)).p);
                        z5 = z6;
                    } else {
                        ee7 ee7Var2 = (ee7) U0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, ee7Var2.o, ee7Var2.b, ee7Var2.c, ee7Var2.n, false, ((ee7) U0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.A0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            ok3 ok3Var2 = this.A0;
                            if (ok3Var2.k(ok3Var2.m0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.A0.m0.get(this.f0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.f0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    al3[] al3VarArr2 = this.f0;
                    if (i3 >= al3VarArr2.length) {
                        break;
                    }
                    if (al3VarArr2[i3].h >= U0.size()) {
                        this.f0[i3].h = U0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                ok3 ok3Var3 = this.A0;
                ok3Var3.G.setItemAnimator(z8 ? ok3Var3.u0 : null);
                ok3Var3.J.f();
                if (isEmpty) {
                    n5(z10);
                }
                ok3 ok3Var4 = this.A0;
                int currentTabId2 = ok3Var4.getCurrentTabId();
                ArrayList arrayList = ok3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((gh4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((gh4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    ok3 ok3Var5 = this.A0;
                    ArrayList arrayList2 = ok3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        ok3Var5.i((gh4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (ee7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < U0.size(); i6++) {
                    ee7 ee7Var3 = (ee7) U0.get(i6);
                    if (ee7Var3 == null || ee7Var3.a != ee7Var.a) {
                    }
                }
                z3 = false;
                n5(false);
                F5(-1, this.A0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            F5(-1, this.A0.getVisibility() != 0 ? z3 : true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            if (!this.H0 || z) {
                pj3Var.setVisibility(8);
            } else {
                pj3Var.setVisibility(0);
            }
        }
        v5(true);
        q5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        uj3 uj3Var;
        um umVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (uj3Var = this.N0) != null && (uj3Var.getContentView() instanceof g4a)) {
            yoa titleTextView = this.actionBar.getTitleTextView();
            g4a g4aVar = (g4a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                umVar = this.F3;
            }
            umVar = null;
            g4aVar.y(umVar, titleTextView);
        }
        pj3 pj3Var = this.F0;
        if (pj3Var != null) {
            jo joVar = pj3Var.U;
            pj3Var.V.a(i == 2131751738 ? hm.E2(nd6.M0(2131743734, null), true, hm.L(2.6666667f), hm.L(2.0f)) : null, true);
            if (str != null) {
                pj3Var.h0 = true;
                if (pj3Var.i0 != i) {
                    pj3Var.i0 = i;
                    joVar.c(nd6.M0(i, str), !nd6.a0, true);
                }
            } else {
                pj3Var.h0 = false;
                pj3Var.i0 = 0;
                joVar.c(pj3Var.g0, !nd6.a0, true);
            }
            pj3Var.a.a(pj3Var.h0, true);
            pj3Var.M0.F(joVar);
        }
    }

    public final float t3() {
        sj3 sj3Var = this.H3;
        if (sj3Var == null || !sj3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final /* synthetic */ void t4() {
        ye7.t1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        hk3 hk3Var;
        boolean z4;
        wlc wlcVar;
        if (!this.s3 || this.n2 || (hk3Var = this.D0) == null) {
            return;
        }
        ArrayList<vi4> currentSearchFilters = hk3Var.getCurrentSearchFilters();
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i = 0; i < currentSearchFilters.size(); i++) {
            if (currentSearchFilters.get(i).a()) {
                z6 = true;
            } else if (currentSearchFilters.get(i).d == 4) {
                z7 = true;
            } else if (currentSearchFilters.get(i).d == 6) {
                z8 = true;
            } else if (currentSearchFilters.get(i).d == 7) {
                z5 = true;
            }
        }
        if (z5) {
            z2 = false;
        }
        boolean z9 = !(arrayList == null || arrayList.isEmpty()) || !(arrayList2 == null || arrayList2.isEmpty()) || z2;
        if ((z6 || z9 || !z) && z9) {
            if (arrayList == null || arrayList.isEmpty() || z7) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z8) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null || z2) {
                this.c0.F1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.F1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                wlcVar = this.b0;
                if (wlcVar != null) {
                    wlcVar.b(z4, true);
                }
                this.c0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        wlcVar = this.b0;
        if (wlcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    @Override // el6
    public final void u() {
        R4(true, true);
    }

    public final float u3() {
        return -hm.U1(this.b.e, hm.L(4.0f), hm.L(48.0f));
    }

    public final /* synthetic */ void u4() {
        ye7.t1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.setTranslationY(f);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.setTranslationY(f - hm.L(52.0f));
            ei5 ei5Var = this.q0;
            if (ei5Var != null) {
                ei5Var.setTranslationY(f - hm.L(52.0f));
            }
        }
    }

    public final z8b v3() {
        return getMessagesController().P1();
    }

    public final /* synthetic */ void v4() {
        ye7.t1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.e(z3, z);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.e(z3, z);
        }
    }

    public final UndoView w3() {
        j3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            uk3 uk3Var = (uk3) this.fragmentView;
            uk3Var.removeView(undoViewArr[0]);
            uk3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        al3 al3Var;
        if (this.T0 != 0) {
            return;
        }
        ki3 ki3Var = this.Q3;
        hm.r(ki3Var);
        hm.d3(ki3Var, 500L);
        al3[] al3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        xk3 xk3Var = (al3VarArr == null || (al3Var = al3VarArr[0]) == null) ? null : al3Var.a;
        if (hm.O1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        nba nbaVar = this.P3;
        if (xk3Var != null && !this.s3 && xk3Var.getScrollState() == 0) {
            p15 p15Var = hb4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof fl6) && ((fl6) eVar).c0() == this) {
                        e = hb4.e(eVar) && !hb4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = xk3Var.getPaddingTop() + this.O;
                            float height = xk3Var.getHeight() - xk3Var.getPaddingBottom();
                            i = 0;
                            while (i < xk3Var.getChildCount()) {
                                View childAt = xk3Var.getChildAt(i);
                                if ((childAt instanceof xg3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((xg3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (de2.V(getMessagesController().N0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().S.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    s67 s67Var = (s67) obj;
                                                    if (s67Var.e1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, s67Var.e1());
                                                    } else {
                                                        i4 = i5;
                                                    }
                                                    i5 = i4;
                                                }
                                            }
                                            i3 = i5;
                                            long y = (long) childAt.getY();
                                            long[] jArr = new long[3];
                                            jArr[i3] = dialogId;
                                            jArr[1] = i6;
                                            jArr[2] = y;
                                            arrayList.add(jArr);
                                        } else {
                                            i3 = i5;
                                        }
                                        i++;
                                        height = f;
                                        i5 = i3;
                                    }
                                }
                                i3 = i5;
                                f = height;
                                i++;
                                height = f;
                                i5 = i3;
                            }
                            int i8 = i5;
                            Object obj2 = nbaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) nbaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    nbaVar.m(jArr3, uptimeMillis);
                                }
                                String str = jArr2[i8] + ":" + jArr2[1];
                                if (jArr3 == null || jArr3[2] != jArr2[2]) {
                                    jArr3 = new long[4];
                                    jArr3[i8] = jArr2[i8];
                                    jArr3[1] = jArr2[1];
                                    jArr3[2] = jArr2[2];
                                    jArr3[3] = uptimeMillis;
                                }
                                linkedHashMap.put(str, jArr3);
                            }
                            nbaVar.y();
                            nbaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = hb4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = xk3Var.getPaddingTop() + this.O;
                float height2 = xk3Var.getHeight() - xk3Var.getPaddingBottom();
                i = 0;
                while (i < xk3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = nbaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                nbaVar.y();
                nbaVar.d = linkedHashMap2;
                return;
            }
        }
        nbaVar.y();
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        if (this.o0 != null) {
            r7 r7Var = this.n0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().H.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().S(((s67) getDownloadController().H.get(i)).S0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().J.size() > 0 || z3 || (this.h0.getVisibility() == 0 && this.h0.getAlpha() == 1.0f && !z2)) {
                    this.j0 = true;
                } else {
                    this.j0 = false;
                }
                T2();
                boolean z4 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.f2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.p0.setSubtext(nd6.M0(z4 ? z5 ? 2131748330 : 2131748329 : 2131748328, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final ee7 x3() {
        al3[] al3VarArr = this.f0;
        if (al3VarArr != null && al3VarArr[0] != null) {
            ArrayList U0 = getMessagesController().U0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < U0.size()) {
                return (ee7) U0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? brb.v8 : brb.O8);
        a aVar = this.actionBar;
        int i = brb.y8;
        aVar.I(co2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.I(co2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.H(co2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? brb.t8 : brb.N8), getThemedColor(brb.z8)), false);
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        ye7 messagesController = getMessagesController();
        messagesController.getClass();
        return rha.m1 && messagesController.R.f(2305843009213693953L) != null;
    }

    public final void y4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j2);
        int i = 0;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(dialog.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.z() || this.actionBar.A(null)) && H4(this.f0[0], dialog)) {
            U4(true, true);
            I2();
            if (this.T1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.T1.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) this.T1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().w2(j2) || getMessagesController().D2(j2)) {
            ye7 messagesController = getMessagesController();
            nh7 messagesStorage = messagesController.getMessagesStorage();
            cc7 cc7Var = new cc7(messagesController, j2);
            aq3 aq3Var = messagesStorage.a;
            ag2 ag2Var = new ag2((Object) messagesStorage, j2, (Object) cc7Var, (byte) 5);
            j2 = j2;
            aq3Var.c(ag2Var);
        }
        getMessagesController().x3(j2, 0L);
        ye7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.s3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        mha mhaVar;
        ij3 ij3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ij3Var == null) {
            if (this.T0 == 10) {
                B3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        z5();
        if (arrayList.isEmpty()) {
            String M0 = nd6.M0((this.T0 == 3 && this.h2 == null) ? 2131750503 : 2131745365, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.O(M0, true, 350L, r53.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.O0(false, false, false);
                this.D1.U();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!z3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (mhaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = nd6.M0(2131745125, null);
                    mhaVar.j();
                    mhaVar.G = M02;
                    ((yoa) mhaVar.a[0].f).l(M02, false);
                    xy9 xy9Var = new xy9(mhaVar, (byte) 22);
                    mhaVar.H = xy9Var;
                    hm.d3(xy9Var, 1000L);
                }
            }
            this.E1.g(Math.max(1, arrayList.size()), true);
            int i = this.U0 + (!TextUtils.isEmpty(this.D1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long N1 = getMessagesController().N1(longValue);
                if (N1 <= 0 && longValue > 0) {
                    N1 = fh3.j(getMessagesController().Q2(longValue));
                }
                j += N1;
            }
            this.E1.i(i, j, true);
            this.D1.O2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(nd6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.O(nd6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, r53.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    @Override // el6
    public final k15 z() {
        return this.s4;
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (de2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = de2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().A2(chat, user) || de2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == de2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().D3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().D3(chat, user, this.H.bot_admin_rights) || de2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        mha mhaVar = this.I2;
        if (mhaVar != null) {
            int i = this.currentAccount;
            mhaVar.h(i);
            mhaVar.d = aec.h(k5.a(i).a).e();
            ArrayList arrayList = mhaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ex3 ex3Var = mhaVar.a[0];
            if (mhaVar.b == 1) {
                ((yoa) ex3Var.e).l(mhaVar.c(ex3Var), false);
            }
        }
    }

    @Override // el6
    public final void F() {
    }
}
