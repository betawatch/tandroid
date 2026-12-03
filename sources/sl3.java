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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class sl3 extends e implements as7, xn4, ta4, fn6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final xh3 H4 = new xh3((byte) 1);
    public static float I4;
    public gl3 A0;
    public pb2 A1;
    public boolean A2;
    public float A3;
    public final ArrayList A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public final RectF C4;
    public zk3 D0;
    public ak3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public moa E0;
    public ck3 E1;
    public ml3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public hk3 F0;
    public r7 F1;
    public ArrayList F2;
    public cm F3;
    public boolean G;
    public tl3 G0;
    public final TextPaint G1;
    public String G2;
    public mn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public yj3 H1;
    public CharSequence H2;
    public kk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public hka I2;
    public final zj3 I3;
    public ValueAnimator J;
    public float J0;
    public yj3 J1;
    public vi3 J2;
    public final zj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public ap3 K3;
    public boolean L;
    public tb L0;
    public vl3 L1;
    public boolean L2;
    public hea L3;
    public boolean M;
    public dy5 M0;
    public ul3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public mk3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public rm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public xec P1;
    public int P2;
    public final hea P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final bj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public bq2 S1;
    public int S2;
    public boolean S3;
    public u31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final bj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public qd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public qz7 X0;
    public boolean X1;
    public boolean X2;
    public db3 X3;
    public fl3 Y;
    public nh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public d2a Z;
    public nh3 Z0;
    public TLObject Z1;
    public sl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public p1a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final dn0 b;
    public voc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final dn0 c;
    public mk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final dn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public bf0 d3;
    public float d4;
    public final dn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public pc0 e3;
    public boolean e4;
    public final dn0 f;
    public rl3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public ee0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final dn0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public ur5 h4;
    public qs3 i0;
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
    public u31 k4;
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
    public final dn0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public m29 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public gk5 q0;
    public a8 q1;
    public String q2;
    public u31 q3;
    public int q4;
    public final dn0 r;
    public gk5 r0;
    public a8 r1;
    public final oj7 r2;
    public final co r3;
    public final vs3 r4;
    public final dn0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final c35 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final c35 t4;
    public ss4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final z25 u4;
    public ss4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final jm0 v4;
    public final n9d w;
    public b61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final jm0 w4;
    public boolean x;
    public l02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final jm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final jm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public jj3 z4;

    public sl3(Bundle bundle) {
        super(bundle);
        jm0 jm0Var;
        jm0 jm0Var2;
        jm0 jm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        k63 k63Var = k63.h;
        this.b = new dn0(1, this, k63Var, 350L, false);
        this.c = new dn0(2, this, k63Var, 350L, false);
        this.d = new dn0(3, this, k63Var, 350L, false);
        this.e = new dn0(4, this, k63Var, 350L, false);
        this.f = new dn0(5, this, k63Var, 350L, false);
        this.h = new dn0(6, this, k63Var, 350L, false);
        this.n = new dn0(7, this, k63Var, 350L, false);
        this.r = new dn0(8, this, k63Var, 350L, false);
        this.s = new dn0(9, this, k63Var, 350L, false);
        this.w = new n9d(new bj3(this, (byte) 7));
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
        this.r2 = new oj7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new co((int[]) null);
        this.I3 = new zj3(this, (byte) 0);
        this.J3 = new zj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = wc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        yt3 yt3Var = new yt3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        ge geVar = new ge(i2, (byte) 5);
        hea heaVar = new hea();
        heaVar.d = new LinkedHashMap();
        heaVar.a = yt3Var;
        heaVar.b = hashSet;
        heaVar.c = geVar;
        this.P3 = heaVar;
        this.Q3 = new bj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new bj3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        this.q4 = -1;
        ArrayList arrayList = new ArrayList();
        this.A4 = arrayList;
        RectF rectF = new RectF();
        this.B4 = rectF;
        RectF rectF2 = new RectF();
        this.C4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        z25 d = this.glassEngine.d(new xi3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            vs3 vs3Var = new vs3(false);
            this.r4 = vs3Var;
            c35 c35Var = new c35(d);
            this.t4 = c35Var;
            c35Var.f = d;
            c35Var.d = vs3Var;
            c35Var.e = -2;
            c35 c35Var2 = new c35(null);
            this.s4 = c35Var2;
            c35Var2.f = d;
            c35Var2.d = vs3Var;
            c35Var2.e = -3;
            jm0Var2 = new jm0(c35Var, c35Var, c35Var);
            this.x4 = jm0Var2;
            jm0Var2.k = true;
            int M = hc6.e(262144) ? pl.M(8.0f) : pl.M(48.0f);
            jm0Var2.d = M;
            jm0Var2.e = M;
            jm0Var = new jm0(c35Var2, c35Var2, c35Var2);
            this.v4 = jm0Var;
            jm0Var.k = true;
            int M2 = pl.M(48.0f);
            jm0Var.d = M2;
            jm0Var.e = M2;
            jm0Var3 = new jm0(c35Var2, c35Var2, c35Var2);
            this.w4 = jm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            jm0Var = new jm0(d, d, d);
            this.v4 = jm0Var;
            jm0Var2 = new jm0(d, d, d);
            this.x4 = jm0Var2;
            jm0Var3 = new jm0(d, d, d);
            this.w4 = jm0Var3;
        }
        jm0 jm0Var4 = new jm0(d, d, d);
        this.y4 = jm0Var4;
        f25 f25Var = this.glassEngine;
        jm0Var2.j = f25Var;
        jm0Var.j = f25Var;
        jm0Var3.j = f25Var;
        jm0Var4.j = f25Var;
    }

    public static void C3(cw1 cw1Var, u87 u87Var) {
        if (u87Var == null || !u87Var.s2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(u87Var.z) ? u87Var.z : u87Var.v;
            CharSequence x1 = pl.x1(charSequence, u87Var.a2, null);
            if (x1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) x1;
                br4[] br4VarArr = (br4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), br4.class);
                if (br4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(br4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(br4VarArr[0]);
                    for (int i = 1; i < br4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(br4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(br4VarArr[i]);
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
                    cw1Var.Lb(u87Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public static nh3 n3(rl3 rl3Var) {
        ol3 ol3Var = rl3Var.a;
        for (int i = 0; i < ol3Var.getChildCount(); i++) {
            View childAt = ol3Var.getChildAt(i);
            if (childAt instanceof nh3) {
                nh3 nh3Var = (nh3) childAt;
                if (nh3Var.Y()) {
                    return nh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (zArr[i]) {
            return;
        }
        ah7 s1 = ah7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.m2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = ah7.s1(s1.currentAccount).Z3;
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
            s1.m2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                s1.getConnectionsManager().sendRequest(getnotifysettings, new fc7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new kb7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.n2) {
            s1.n2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new kb7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.w3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new kb7(s1, (byte) 6));
        }
        s1.o3(0, ygc.h(i).f(), false);
        jx2.r(i).f();
        iw6.d0(i).w(false);
        pl.f3(new cf3(k5Var, b), 200L);
        Iterator it = s1.B3.iterator();
        while (it.hasNext()) {
            iw6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    @Override // fn6
    public final c35 A() {
        return this.t4;
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof nh3) {
                ((nh3) view).e0(false, true);
            } else if (view instanceof m09) {
                ((m09) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof nh3) {
            ((nh3) view).e0(true, true);
        } else if (view instanceof m09) {
            ((m09) view).x(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.A();
        this.K2.clear();
        ee0 ee0Var = this.g1;
        if (ee0Var != null) {
            ee0Var.c(true, 0.0f);
        }
        gl3 gl3Var = this.A0;
        if (gl3Var != null) {
            gl3Var.c(wtb.K8, wtb.I8, wtb.J8, wtb.L8, wtb.d6);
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
            rl3[] rl3VarArr = this.f0;
            if (i >= rl3VarArr.length) {
                break;
            }
            rl3 rl3Var = rl3VarArr[i];
            if (rl3Var != null) {
                rl3Var.a.M0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, pl.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new fj3(this, max, (byte) 1));
        this.x3.addListener(new tk3(this, max, b));
        this.x3.setInterpolator(k63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                gg7 gg7Var = (gg7) arrayList.get(i2);
                hi4.z0(gg7Var, gg7Var.g, gg7Var.b, gg7Var.c, gg7Var.n, gg7Var.m, gg7Var.h, gg7Var.i, gg7Var.j, false, false, true, true, false, this, null);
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
                rl3[] rl3VarArr2 = this.f0;
                if (i3 >= rl3VarArr2.length) {
                    break;
                }
                rl3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = ah7.u5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || mhc.B(user) || mhc.z(user)) {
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
            u87 u87Var = (u87) obj;
            if (u87Var.F0() != null && u87Var.F0().size >= 157286400) {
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
            u87 u87Var2 = (u87) obj2;
            if (u87Var2.F0() != null && u87Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void B2(kk4 kk4Var) {
        zk3 zk3Var;
        if (!this.s3 || (zk3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = zk3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (kk4Var.b((kk4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(kk4Var);
        fl3 fl3Var = this.Y;
        fl3Var.H.add(kk4Var);
        fl3Var.K = r1.size() - 1;
        fl3Var.f();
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
            gk5 gk5Var = this.q0;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            gk5 gk5Var2 = this.r0;
            if (gk5Var2 != null) {
                gk5Var2.f(true);
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        ly0 i = op8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, mka.l1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? qf6.M0(2131748425, null) : null, qf6.M0(mka.l1 ? 2131746960 : 2131749070, null)};
        p30 p30Var = new p30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = p30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        cm cmVar;
        hk3 hk3Var = this.F0;
        cm cmVar2 = null;
        if (hk3Var != null && (cmVar = hk3Var.b0) != null && hk3Var.r0 != null) {
            Long i = mhc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                cmVar.j(i.longValue(), z);
                cmVar.m(z2, z);
            } else {
                if (user != null) {
                    ah7.s1(hk3Var.f);
                    if (ah7.F2(user)) {
                        if (hk3Var.O0 == null) {
                            hk3Var.O0 = hk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            hk3Var.O0 = new hi3(pl.M(18.0f), pl.M(18.0f), hk3Var.O0);
                        }
                        Drawable drawable = hk3Var.O0;
                        int i2 = wtb.qi;
                        sl3 sl3Var = hk3Var.f0;
                        uub.x(hk3Var, drawable, i2, sl3Var != null ? sl3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        cmVar.g(hk3Var.O0, z);
                        cmVar.m(false, z);
                    }
                }
                cmVar.g(null, z);
                cmVar.m(false, z);
            }
            cmVar.k(Integer.valueOf(hk3Var.f(wtb.qi)));
            hk3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = mhc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new wi3(this, (byte) 1));
            y6a.s(this.currentAccount);
        } else {
            if (user != null) {
                ah7.s1(this.currentAccount);
                if (ah7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new xk3(pl.M(18.0f), pl.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(wtb.qi);
                    this.E4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new wi3(this, (byte) 2));
                    y6a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        cm cmVar3 = this.F3;
        int i4 = wtb.qi;
        cmVar3.k(Integer.valueOf(getThemedColor(i4)));
        mn mnVar = this.G3;
        if (mnVar != null) {
            mnVar.setColor(getThemedColor(i4));
        }
        mk3 mk3Var = this.N0;
        if (mk3Var == null || !(mk3Var.getContentView() instanceof y6a)) {
            return;
        }
        ura titleTextView = this.actionBar.getTitleTextView();
        y6a y6aVar = (y6a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            cm cmVar4 = this.F3;
            if (rightDrawable == cmVar4) {
                cmVar2 = cmVar4;
            }
        }
        y6aVar.y(cmVar2, titleTextView);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && ot7.z0(parentActivity)) {
                if (z) {
                    showDialog(new ot7(parentActivity, !h2f.a(), new cj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    qd qdVar = rj.v(parentActivity, new pi3(this, b)).a;
                    this.V1 = qdVar;
                    showDialog(qdVar);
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
            } else if ((i <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
    
        r13 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4(View view, int i, lc9 lc9Var) {
        lc9 lc9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        u87 u87Var;
        long j2;
        long j3;
        s2a s2aVar;
        kk3 kk3Var;
        long j4;
        long j5;
        int i5;
        u87 u87Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        zk3 zk3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z4 = lc9Var instanceof dm3;
            if (z4) {
                dm3 dm3Var = (dm3) lc9Var;
                int i9 = dm3Var.h;
                if (i9 == 7 || i9 == 8) {
                    gg7 gg7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (gg7Var != null) {
                        i7 = gg7Var.a;
                        J = dm3Var.J(i);
                        if (this.E2 == null && dm3Var.n && lc9Var.d(i) == 21) {
                            this.E2.t(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i8 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.C(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new sl3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.C(null)) {
                                    h5(j8, view);
                                    return;
                                }
                                lc9Var2 = lc9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                u87Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof TLRPC.TL_recentMeUrlChat) {
                                j9 = ((TLRPC.TL_recentMeUrlChat) J).chat_id;
                            } else if (J instanceof TLRPC.TL_recentMeUrlUser) {
                                j8 = ((TLRPC.TL_recentMeUrlUser) J).user_id;
                            } else {
                                if (!(J instanceof TLRPC.TL_recentMeUrlChatInvite)) {
                                    if (J instanceof TLRPC.TL_recentMeUrlStickerSet) {
                                        TLRPC.StickerSet stickerSet = ((TLRPC.TL_recentMeUrlStickerSet) J).set.set;
                                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                                        tL_inputStickerSetID.id = stickerSet.id;
                                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                                        showDialog(new nab(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                lc9Var2 = lc9Var;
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
                                    showDialog(new h06(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (oe2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new h06(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                u87Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        lc9Var2 = lc9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        u87Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = dm3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                lc9Var2 = lc9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                u87Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                lc9Var2 = lc9Var;
                zk3 zk3Var2 = this.D0;
                if (zk3Var2 == null || lc9Var2 != (s2aVar = zk3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    u87Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = s2aVar.I(i);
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
                        E = vh3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof u87) {
                            u87Var2 = (u87) I;
                            long B0 = u87.B0(u87Var2.k);
                            int f1 = u87Var2.f1();
                            j = 0;
                            j5 = oe2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? u87.c2(u87Var2.K1, u87Var2.k, true, false) : 0L;
                            zk3 zk3Var3 = this.D0;
                            if (zk3Var3 != null) {
                                s2a s2aVar2 = zk3Var3.e0;
                                s2aVar2.k0.a(s2aVar2.a0);
                            }
                            i5 = f1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                zk3 zk3Var4 = this.D0;
                                if (zk3Var4 != null && !zk3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    up7 up7Var = new up7(this, getParentActivity());
                                    up7Var.C0(str3, true);
                                    up7Var.show();
                                }
                            } else if (I instanceof gx2) {
                                gx2 gx2Var = (gx2) I;
                                rj.u(this, gx2Var.i, gx2Var.j, (String) gx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (kk3Var = this.H3) != null && (kk3Var.getFragment() instanceof r5c)) {
                                j4 = -((r5c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                u87Var2 = null;
                            }
                            i5 = 0;
                            u87Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.B()) {
                            if (this.actionBar.C("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        u87Var = u87Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    u87Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    u87Var = u87Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || K2(j3)) {
                                    boolean A2 = A2(j3, view);
                                    zk3 zk3Var5 = this.D0;
                                    if (zk3Var5 != null && lc9Var2 == zk3Var5.e0) {
                                        this.actionBar.r(true);
                                        m3(j3, A2);
                                    }
                                    y5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.o2 && getMessagesController().n2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            sl3 sl3Var = new sl3(bundle2);
                            sl3Var.Z2 = this;
                            sl3Var.E2 = this.E2;
                            presentFragment(sl3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().v2(j3) || G3(j3)) && !getMessagesController().C2(j3))) {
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
                        r5c r5cVar = new r5c(bundle3);
                        r5cVar.M0 = this;
                        presentFragment(r5cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (vh3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (vh3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (M0 = getMessagesController().M0(Long.valueOf(-j3))) == null || M0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -M0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.Z1;
                    if (tLObject != null) {
                        zk3 zk3Var6 = this.D0;
                        if (zk3Var6 != null) {
                            zk3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    f3();
                }
                boolean z5 = (qf6.a0 || this.l2 || (pl.Q1() && i2 != 0) || !hc6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (pl.Q1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((zk3Var = this.D0) == null || lc9Var2 != zk3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (dq1.n(1, fragmentStack) instanceof cw1)) {
                            ((cw1) dq1.n(1, fragmentStack)).ja();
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
                zk3 zk3Var7 = this.D0;
                if (zk3Var7 != null && zk3Var7.B0) {
                    zk3Var7.Q(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().S3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", ygc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    moa moaVar = this.E0;
                    if (moaVar == null) {
                        moaVar = new moa(this);
                        this.E0 = moaVar;
                    }
                    presentFragment(new eq6(bundle5, moaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(es7.s, new Object[0]);
                        cw1 cw1Var = new cw1(bundle4);
                        C3(cw1Var, u87Var);
                        presentFragment(cw1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = oe2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = xq2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new h06(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        zt2.v(null, V ? 2131751887 : 2131751884, c41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (oe2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new sl3(bundle6));
                            return;
                        }
                        cw1 cw1Var2 = new cw1(bundle4);
                        if (j6 != j) {
                            lr4.a(cw1Var2, oj7.a(j3, j6));
                        }
                        if (z4 && vh3.D(j3) && getMessagesController().T.f(j3) == null) {
                            iw6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                cw1Var2.aa = document;
                                cw1Var2.ba = true;
                            }
                        }
                        if (pl.Q1()) {
                            kk3 kk3Var2 = this.H3;
                            if (kk3Var2.a != null) {
                                kk3Var2.a();
                            }
                        }
                        C3(cw1Var2, u87Var);
                        presentFragment(cw1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !oe2.A(this.currentAccount, M02, 24));
                        cw1 cw1Var3 = new cw1(bundle4);
                        C3(cw1Var3, u87Var);
                        presentFragment(cw1Var3);
                        return;
                    }
                    if (oe2.a(M02)) {
                        cw1 cw1Var4 = new cw1(bundle4);
                        lr4.a(cw1Var4, oj7.a(-M02.id, getMessagesController().a4.getLong(x07.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(cw1Var4);
                        return;
                    }
                    if (!hc6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new r5c(bundle4));
                            return;
                        }
                        cw1 cw1Var5 = new cw1(bundle4);
                        C3(cw1Var5, u87Var);
                        presentFragment(cw1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new r5c(bundle4));
                            return;
                        }
                        cw1 cw1Var6 = new cw1(bundle4);
                        C3(cw1Var6, u87Var);
                        presentFragment(cw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        cw1 cw1Var7 = new cw1(bundle4);
                        C3(cw1Var7, u87Var);
                        presentFragment(cw1Var7);
                        return;
                    }
                    kk3 kk3Var3 = this.H3;
                    rk3 rk3Var = kk3Var3.a;
                    if (rk3Var == null || (-rk3Var.a) != j3) {
                        ol3 ol3Var = this.f0[0].a;
                        ol3Var.w3 = 0.0f;
                        ol3Var.x3 = ol3Var.v3;
                        ol3Var.y3 = ol3Var.p3 != 0.0f;
                        rk3 rk3Var2 = new rk3(bundle4);
                        rk3Var2.N0 = this;
                        final kk3 kk3Var4 = this.H3;
                        so5 parentLayout = getParentLayout();
                        co coVar = kk3Var4.n;
                        if (!kk3Var4.r) {
                            kk3Var4.x = parentLayout;
                            rk3Var2.onFragmentCreate();
                            rk3Var2.setInPreviewMode(true);
                            rk3Var2.setParentLayout(parentLayout);
                            View performCreateView = rk3Var2.performCreateView(kk3Var4.getContext());
                            rk3Var2.onResume();
                            kk3Var4.b = performCreateView;
                            kk3Var4.addView(performCreateView);
                            final rk3 rk3Var3 = kk3Var4.a;
                            beb bebVar = rk3Var2.e;
                            kk3Var4.c = bebVar;
                            kk3Var4.addView(bebVar);
                            kk3Var4.a = rk3Var2;
                            bs9.R = j;
                            bs9.R = -rk3Var2.a;
                            if (rk3Var2.getActionBar() != null) {
                                a actionBar = rk3Var2.getActionBar();
                                kk3Var4.d = actionBar;
                                kk3Var4.addView(actionBar);
                                kk3Var4.d.f1 = new n99(kk3Var4, (byte) 20);
                            }
                            if (rk3Var3 != null) {
                                final rk3 rk3Var4 = kk3Var4.a;
                                if (mka.c()) {
                                    nva nvaVar = kk3Var4.y;
                                    if (nvaVar != null) {
                                        nvaVar.d();
                                    }
                                    rk3Var4.onTransitionAnimationStart(true, false);
                                    kk3Var4.F = rk3Var3;
                                    kk3Var4.w = true;
                                    coVar.d();
                                    nva nvaVar2 = new nva(new qn4(0.0f));
                                    kk3Var4.y = nvaVar2;
                                    nvaVar2.m = dq1.k(1000.0f, 400.0f, 1.0f);
                                    bs9.f(rk3Var3, rk3Var4, 0.0f);
                                    kk3Var4.y.b(new g20(kk3Var4, (byte) 13));
                                    kk3Var4.y.a(new su3() { // from class: zr9
                                        @Override // su3
                                        public final void a(nva nvaVar3, boolean z7, float f, float f2) {
                                            kk3 kk3Var5 = kk3.this;
                                            if (kk3Var5.y == null) {
                                                return;
                                            }
                                            kk3Var5.y = null;
                                            rk3 rk3Var5 = rk3Var4;
                                            rk3Var5.onTransitionAnimationEnd(true, false);
                                            rk3 rk3Var6 = rk3Var3;
                                            bs9.f(rk3Var6, rk3Var5, 1.0f);
                                            kk3Var5.w = false;
                                            kk3Var5.F = null;
                                            rk3Var6.onPause();
                                            rk3Var6.onFragmentDestroy();
                                            kk3Var5.removeView(rk3Var6.getFragmentView());
                                            kk3Var5.removeView(rk3Var6.getActionBar());
                                            kk3Var5.n.e();
                                        }
                                    });
                                    kk3Var4.y.h();
                                } else {
                                    rk3Var4.onTransitionAnimationStart(true, false);
                                    rk3Var4.onTransitionAnimationEnd(true, false);
                                    bs9.f(rk3Var3, rk3Var4, 1.0f);
                                    kk3Var4.w = false;
                                    kk3Var4.F = null;
                                    rk3Var3.onPause();
                                    rk3Var3.onFragmentDestroy();
                                    kk3Var4.removeView(rk3Var3.getFragmentView());
                                    kk3Var4.removeView(rk3Var3.getActionBar());
                                    coVar.e();
                                }
                            } else if (!kk3Var4.f) {
                                kk3Var4.f = true;
                                if (mka.c()) {
                                    coVar.d();
                                    kk3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    kk3Var4.e = 0.0f;
                                    kk3Var4.e(true);
                                    kk3Var4.g();
                                    rk3Var2.onTransitionAnimationStart(true, false);
                                    kk3Var4.h.addUpdateListener(new p89(kk3Var4, (byte) 9));
                                    kk3Var4.h.addListener(new aj8((Object) kk3Var4, (Object) rk3Var2, (byte) 11));
                                    kk3Var4.h.setDuration(250L);
                                    kk3Var4.h.setInterpolator(k63.f);
                                    kk3Var4.h.setStartDelay(mka.o() >= 2 ? 50L : 150L);
                                    kk3Var4.h.start();
                                } else {
                                    kk3Var4.e(true);
                                    rk3Var2.onTransitionAnimationStart(true, false);
                                    rk3Var2.onTransitionAnimationEnd(true, false);
                                    kk3Var4.e = 1.0f;
                                    kk3Var4.g();
                                    kk3Var4.d(false);
                                }
                            }
                            rk3Var2.setPreviewDelegate(new jk9(kk3Var4, (byte) 10));
                            WeakHashMap weakHashMap = knc.a;
                            anc.c(kk3Var4);
                        }
                    } else {
                        kk3Var3.a();
                    }
                    zk3 zk3Var8 = this.D0;
                    if (zk3Var8 != null) {
                        zk3Var8.R();
                    }
                }
            }
        }
    }

    public final void C5() {
        gk5 gk5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (gk5Var = this.q0) != null) {
                gk5Var.w();
            }
            this.R3 = l5;
        }
        ss4 ss4Var = this.u0;
        if (ss4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            ss4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(qf6.M0(2131751311, null));
        } else {
            ss4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(qf6.M0(2131748013, null));
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            fl3 fl3Var = this.Y;
            dn0 dn0Var = this.b;
            fl3Var.setBlurredBackgroundVisibility(dn0Var.e);
            float a = ure.a(dn0Var.e);
            bf0 bf0Var = this.d3;
            if (bf0Var != null) {
                bf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float T1 = pl.T1(0.9f, 1.0f, a);
                this.w0.setScaleX(T1);
                this.w0.setScaleY(T1);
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

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                hka hkaVar = new hka(getParentActivity(), getResourceProvider());
                this.I2 = hkaVar;
                byte b = 11;
                hkaVar.setLayoutClickListener(new wi3(this, b));
                this.I2.setOnModeChangeListener(new xi3(this, b));
                ak3 ak3Var = this.D1;
                hka hkaVar2 = this.I2;
                if (hkaVar2 == null) {
                    ak3Var.getClass();
                } else {
                    ak3Var.v2 = hkaVar2;
                    ak3Var.addView(hkaVar2, 0, sye.e(-1, 48, 51));
                    ak3Var.V3 = false;
                    ak3Var.T();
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
                    hka hkaVar3 = this.I2;
                    hkaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        hkaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        hka hkaVar4 = this.I2;
                        hkaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            hkaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(qf6.M0(z3() ? 2131754447 : 2131745174, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.m2(false, false);
            }
            z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i) {
        vs3 vs3Var;
        if (Build.VERSION.SDK_INT < 31 || (vs3Var = this.r4) == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            int M = pl.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - pl.M(8.0f);
            int M2 = measuredHeight - pl.M(56.0f);
            int M3 = pl.M(this.L ? 81.0f : 0.0f) + pl.M(48.0f) + this.actionBar.getMeasuredHeight();
            gl3 gl3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((gl3Var == null || gl3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            vl3 vl3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((vl3Var == null || vl3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.B4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), pl.W1(this.b.e, sumHeightOfAllVisibleChild, pl.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.C4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, hc6.e(262144) ? 0.0f : -pl.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, hc6.e(262144) ? 0.0f : -pl.M(48.0f));
                }
                vs3Var.g(z ? 2 : 1, this.A4);
            }
            z = true;
            vs3Var.g(z ? 2 : 1, this.A4);
        }
        vs3Var.e(this.z4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean D4(View view, int i, float f, lc9 lc9Var) {
        s2a s2aVar;
        s2a s2aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof rm3) && lc9Var.d(i) != 21) {
            if (!this.actionBar.B() && !pl.Q1() && !this.n2 && (view instanceof nh3)) {
                nh3 nh3Var = (nh3) view;
                if (!getMessagesController().v2(nh3Var.getDialogId()) && !this.H3.c() && nh3Var.b0(f)) {
                    return c5(nh3Var);
                }
            }
            kk3 kk3Var = this.H3;
            if (kk3Var == null || !kk3Var.c()) {
                zk3 zk3Var = this.D0;
                char c = 1;
                if (zk3Var != null && lc9Var == (s2aVar2 = zk3Var.e0)) {
                    Object I = s2aVar2.I(i);
                    zk3 zk3Var2 = this.D0;
                    if (!zk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = qf6.M0(2131752011, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                qdVar.U = qf6.a0("ClearSearchSingleChatAlertText", null, 2131752010, lr4.j(this.currentAccount, chat, false));
                            } else {
                                qdVar.U = qf6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                qdVar.U = qf6.a0("ClearSearchSingleChatAlertText", null, 2131752010, qf6.M0(2131745613, null));
                            } else {
                                qdVar.U = qf6.a0("ClearSearchSingleUserAlertText", null, 2131752008, jx2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            qdVar.U = qf6.a0("ClearSearchSingleUserAlertText", null, 2131752008, jx2.m(0, X1.first_name, X1.last_name));
                            E = vh3.E(r14.id);
                        }
                        alertDialog$Builder.j(qf6.M0(2131752012, null), new i12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        showDialog(qdVar);
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    zk3Var = zk3Var2;
                }
                if (zk3Var == null || lc9Var != (s2aVar = zk3Var.e0)) {
                    Object J = ((dm3) lc9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !e3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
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
                                r5c r5cVar = new r5c(bundle);
                                r5cVar.M0 = this;
                                presentFragment(r5cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                B4(view);
                                return false;
                            }
                            if (!this.actionBar.B() || !H3(dialog)) {
                                h5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        C4(view, i, lc9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof m09) || s2aVar.N(i)) ? 0L : ((m09) view).getDialogId();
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
        hk3 hk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        hk3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / pl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - pl.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-pl.M(81.0f)) - pl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-pl.M(81.0f))) - pl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                hk3 hk3Var2 = this.F0;
                hk3Var2.setClipTop((int) (pl.m - hk3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(pl.m);
        this.actionBar.getTitlesContainer().setPivotX(pl.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-pl.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // xn4
    public final List E() {
        return Arrays.asList(new wn4(qf6.M0(2131751605, null)), new wn4(qf6.M0(2131752033, null), new qi3(this, (byte) 28)), new wn4(qf6.M0(2131751606, null), new qi3(this, (byte) 29)));
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return qf6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(qf6.M0(2131745613, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? vh3.k(i2, longValue) : vh3.r(i2, longValue));
            }
        }
        return qf6.a0(null, null, 2131745151, sb.toString());
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (ygc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new c23((byte) 12));
        dy5 K = dy5.K(this, view);
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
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
                int i3 = wtb.i6;
                Drawable Y = wtb.Y(getThemedColor(i3), 0, 0);
                qub M = uub.M(i3);
                stb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = ygc.h(intValue).f();
                pc0 pc0Var = new pc0((stb) null);
                pc0Var.q(f);
                el3 el3Var = new el3(this, getParentActivity(), z);
                linearLayout.addView(el3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                bf0 bf0Var = new bf0(getParentActivity());
                if (z) {
                    bf0Var.setScaleX(0.833f);
                    bf0Var.setScaleY(0.833f);
                }
                bf0Var.setRoundRadius(pl.M(16.0f));
                bf0Var.getImageReceiver().d = intValue;
                bf0Var.g(f, pc0Var);
                el3Var.addView(bf0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(mhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ie((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, sye.o(es7.F3, 48));
            }
        }
        ShapeDrawable b0 = wtb.b0(pl.M(24.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
        K.E.set(-pl.M(4.0f), -pl.M(4.0f), -pl.M(4.0f), -pl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -pl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        xbb v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        kk3 kk3Var = this.H3;
        if ((kk3Var != null && kk3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.B() || this.n2) {
            return;
        }
        ohb ohbVar = ohb.H2;
        int i = 0;
        if ((ohbVar != null && ohbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                ofFloat.addUpdateListener(new af0(this, (byte) 4));
                this.K.addListener(new fi2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(k63.f);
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
                ofFloat2.addUpdateListener(new yk3(this, f, z2, q3));
                this.J.addListener(new qk3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(k63.f);
                this.J.start();
                return;
            }
            this.L = z2;
            hk3 hk3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            hk3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -pl.M(81.0f);
                W4(-q3());
            } else {
                W4(0.0f);
            }
            while (true) {
                rl3[] rl3VarArr = this.f0;
                if (i >= rl3VarArr.length) {
                    break;
                }
                rl3 rl3Var = rl3VarArr[i];
                if (rl3Var != null) {
                    rl3Var.a.requestLayout();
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
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f) + pl.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? pl.M(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((l79) ((pc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            ur5 ur5Var = new ur5(0, true, true);
            this.h4 = ur5Var;
            ur5Var.I = true;
            ur5Var.a = this;
            ur5Var.b = new dl3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ygc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        x22 x22Var = this.h4.c;
        if (x22Var != null) {
            x22Var.O();
        }
        ur5 ur5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        ur5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new qi3(this, (byte) 5), new si3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        gg7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3);
        gl3 gl3Var = this.A0;
        if (z && gl3Var.getVisibility() == 0) {
            z2 = true;
        }
        gl3Var.m(z3, z2);
    }

    @Override // ta4
    public final void G(float f, int i) {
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
        if (mka.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = iw6.d0(this.currentAccount).E;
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
                    qe4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !oe2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!mhc.w(X1)) {
            return false;
        }
        ArrayList l = ah7.s1(this.currentAccount).j4.l(-X1.id);
        return (l == null || l.isEmpty()) && ah7.s1(this.currentAccount).j4.e(-X1.id);
    }

    public final void G4() {
        if (this.R3) {
            gk5 gk5Var = this.q0;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            ky n = ah7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new k86(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                ohb D = ohb.D(getParentActivity(), this.currentAccount);
                D.y = new bk3(this);
                D.R(null);
                return;
            }
        }
        gk5 gk5Var2 = this.r0;
        if (gk5Var2 != null) {
            if (gk5Var2.W) {
                return;
            } else {
                pl.D2(gk5Var2);
            }
        }
        SpannableStringBuilder P2 = pl.P2(qf6.N0("StoriesPremiumHint2").replace('\n', ' '), wtb.xj, 0, new bj3(this, (byte) 16), null);
        gk5 gk5Var3 = new gk5(getParentActivity(), 2);
        gk5Var3.r(8.0f);
        gk5Var3.d = 8000L;
        gk5Var3.j(true);
        gk5Var3.q(true);
        gk5Var3.h = pl.q.x - pl.M(148.0f);
        gk5Var3.u(P2);
        gk5Var3.o(1.0f, -40.0f);
        gk5Var3.i(getThemedColor(wtb.wj));
        this.r0 = gk5Var3;
        gk5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, sye.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = ah7.u5;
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
                zk3 zk3Var = this.D0;
                recyclerView = zk3Var != null ? zk3Var.b0 : null;
            } else {
                rl3[] rl3VarArr = this.f0;
                if (rl3VarArr != null) {
                    ol3 ol3Var = i6 < rl3VarArr.length ? rl3VarArr[i6].a : null;
                    if (ol3Var != null) {
                        r6 = rl3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = ol3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = ah7.u5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof nh3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            nh3 nh3Var = (nh3) childAt;
                            int i9 = ah7.u5;
                            if ((i & i4) != 0) {
                                nh3Var.c0(this.actionBar.B(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                nh3Var.e0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (nh3Var.k0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && pl.Q1()) {
                                    i2 = i6;
                                    nh3Var.setDialogSelected(nh3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    nh3Var.e0(arrayList.contains(Long.valueOf(nh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof vgc)) {
                                    ((vgc) childAt).i(i);
                                } else if (childAt instanceof m09) {
                                    m09 m09Var = (m09) childAt;
                                    m09Var.z(i);
                                    if (arrayList != null) {
                                        m09Var.x(arrayList.contains(Long.valueOf(m09Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof mc9)) {
                                    mc9 mc9Var = (mc9) childAt;
                                    childCount = mc9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = mc9Var.getChildAt(i3);
                                        if (childAt2 instanceof ak5) {
                                            ((ak5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof vgc)) {
                        }
                        if (!this.U1) {
                            mc9 mc9Var2 = (mc9) childAt;
                            childCount = mc9Var2.getChildCount();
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
        so8 so8Var;
        wj3 wj3Var;
        s2a s2aVar;
        mub mubVar;
        zk3 zk3Var = this.D0;
        if (zk3Var != null && (s2aVar = zk3Var.e0) != null && (mubVar = s2aVar.l0) != null) {
            int childCount = mubVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = mubVar.getChildAt(i);
                if (childAt instanceof ak5) {
                    ak5 ak5Var = (ak5) childAt;
                    pc0 pc0Var = ak5Var.c;
                    boolean D = vh3.D(ak5Var.f);
                    int i2 = ak5Var.h;
                    if (D) {
                        TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(ak5Var.f));
                        ak5Var.e = X1;
                        pc0Var.q(X1);
                    } else {
                        pc0Var.p(ah7.s1(i2).M0(Long.valueOf(-ak5Var.f)));
                        ak5Var.e = null;
                    }
                    ak5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                rl3[] rl3VarArr = this.f0;
                if (i3 >= rl3VarArr.length) {
                    break;
                }
                rl3 rl3Var = rl3VarArr[i3];
                if (rl3Var != null && (wj3Var = rl3Var.n) != null) {
                    wj3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(wtb.G8), true);
            this.actionBar.N(getThemedColor(wtb.E8), false, true);
            this.actionBar.N(getThemedColor(wtb.F8), true, true);
            this.actionBar.O(getThemedColor(wtb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(wtb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            cm cmVar = this.F3;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(themedColor2));
            }
            mn mnVar = this.G3;
            if (mnVar != null) {
                mnVar.setColor(themedColor2);
            }
        }
        rm3 rm3Var = this.O1;
        if (rm3Var != null) {
            wtb.F1(rm3Var.getBackground(), wtb.w0(null, wtb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(wtb.v8));
        }
        ak3 ak3Var = this.D1;
        if (ak3Var != null) {
            ak3Var.updateColors();
        }
        gl3 gl3Var = this.A0;
        if (gl3Var != null) {
            hm0 hm0Var = gl3Var.G0;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            hp0 hp0Var = gl3Var.A0;
            if (hp0Var != null) {
                hp0Var.e();
            }
            gl3Var.invalidate();
        }
        mk4 mk4Var = this.c0;
        if (mk4Var != null) {
            mk4Var.updateColors();
        }
        zk3 zk3Var2 = this.D0;
        if (zk3Var2 != null && (so8Var = zk3Var2.s0) != null) {
            so8Var.c();
        }
        voc vocVar = this.b0;
        if (vocVar != null) {
            vocVar.updateColors();
        }
        p1a p1aVar = this.a0;
        if (p1aVar != null) {
            p1aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = mo2.o(getThemedColor(wtb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (!z) {
                tbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) tbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        ss4 ss4Var = this.u0;
        if (ss4Var != null) {
            ss4Var.updateColors();
        }
        ss4 ss4Var2 = this.v0;
        if (ss4Var2 != null) {
            ss4Var2.updateColors();
        }
        int i4 = wtb.d6;
        this.u4.a(getThemedColor(i4));
        vl3 vl3Var = this.L1;
        if (vl3Var != null) {
            vl3Var.updateColors();
        }
        ul3 ul3Var = this.M1;
        if (ul3Var != null) {
            ul3Var.setColor(wtb.w0(null, i4, false));
        }
        yj3 yj3Var = this.J1;
        if (yj3Var != null) {
            yj3Var.updateColors();
        }
        yj3 yj3Var2 = this.H1;
        if (yj3Var2 != null) {
            yj3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        hk3 hk3Var = this.F0;
        if (hk3Var != null) {
            hk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(wtb.Xl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        fl3 fl3Var = this.Y;
        if (fl3Var != null) {
            fl3Var.updateColors();
        }
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            gg7 gg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.B() || this.actionBar.C(null))) {
                gg7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (gg7Var == null) {
                return dialog.pinned;
            }
            if (gg7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(rl3 rl3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (rl3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(rl3Var)) {
                    return true;
                }
                gg7 s3 = s3(rl3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = ah7.u5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (vh3.B(j) && (a1 = ah7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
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
        TLRPC.Chat M0;
        ak3 ak3Var;
        if ((this.U0 <= 1 && ((ak3Var = this.D1) == null || ak3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !vh3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || oe2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        rj.r0(this, qf6.M0(2131745022, null), qf6.M0(2131745014, null), null);
        return false;
    }

    public final void I2() {
        pl.f3(new qi3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().u2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(rl3 rl3Var) {
        if (rl3Var == null) {
            return false;
        }
        if (K3(rl3Var)) {
            return true;
        }
        gg7 s3 = s3(rl3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = ah7.u5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(rl3 rl3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int q3 = q3();
        int r3 = r3();
        if (i == 0 || i == q3 || i == r3 || !rl3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (r3 >= i || i >= q3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / pl.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            xp xpVar = rl3Var.b;
            if (i2 < f) {
                xpVar.z(-i);
                return true;
            }
            xpVar.z(r3 - i);
            return true;
        }
        int M = pl.M(48.0f);
        int i3 = i - r3;
        int i4 = M / 2;
        xp xpVar2 = rl3Var.b;
        if (i3 < i4) {
            xpVar2.z(-i3);
            return true;
        }
        xpVar2.z(M - i3);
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
        } else if (oe2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (pl.Q1()) {
            getNotificationCenter().k(es7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!vh3.y(j)) {
            if (!vh3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qf6.M0(2131745308, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                qdVar.U = qf6.M0(2131743726, null);
            } else if (i3 != 0) {
                qdVar.U = qf6.M0(2131746890, null);
            } else {
                qdVar.U = qf6.M0(2131748850, null);
            }
            alertDialog$Builder.g(qf6.M0(2131747545, null), null);
            showDialog(qdVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!oe2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = ah7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((oe2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = qf6.M0(2131745308, null);
        qd qdVar2 = alertDialog$Builder2.a;
        qdVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            qdVar2.U = qf6.M0(2131743727, null);
        } else if (i4 == 2) {
            qdVar2.U = qf6.M0(2131746301, null);
        } else {
            qdVar2.U = qf6.M0(2131752406, null);
        }
        alertDialog$Builder2.g(qf6.M0(2131747545, null), null);
        showDialog(qdVar2);
        return false;
    }

    public final boolean K3(rl3 rl3Var) {
        return rl3Var != null && I3(rl3Var.s);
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
            Method dump skipped, instructions count: 2669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(boolean z) {
        bq2 bq2Var;
        TLRPC.ChatFull chatFull;
        vl3 vl3Var = this.L1;
        if (vl3Var == null || (bq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        vl3Var.j(bq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(qf6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void L3() {
        b31 b31Var = new b31(getParentActivity(), this.resourceProvider);
        b31Var.h(R.raw.email_check_inbox, new String[0]);
        b31Var.b.setText(qf6.M0(2131742352, null));
        u31.g(this, b31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, gg7 gg7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (gg7Var != null) {
            int i5 = gg7Var.j.get(j, TLObject.FLAG_31);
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
        if (gg7Var != null) {
            LongSparseIntArray longSparseIntArray = gg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(gg7Var);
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
                rl3 rl3Var = this.f0[0];
                tj3 tj3Var = rl3Var.c;
                if (rl3Var.s == 0 && y3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                tj3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                pl.f3(new qi3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().W1.get(r14.Y2) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(rl3 rl3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = rl3Var.c.K0();
        int M0 = rl3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        gl3 gl3Var = this.A0;
        if (gl3Var != null && gl3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            pd9 L = rl3Var.a.L(M0);
            boolean z6 = L != null && L.f == 11;
            this.d2 = z6;
            if (z6) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i3 = rl3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = rl3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((gg7) T0.get(rl3Var.h)).g;
                int i6 = ah7.u5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, rl3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().W1.get(1)))) {
                    boolean z7 = getMessagesController().W1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().X1.get(1)) ? false : true;
                    if (abs > 0 || M0 < o3(this.currentAccount, rl3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = rl3Var.s) == 7 || i == 8 || K3(rl3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = rl3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            pl.e3(new Runnable() { // from class: gj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    sl3 sl3Var = sl3.this;
                                    if (z3) {
                                        ah7 messagesController = sl3Var.getMessagesController();
                                        int i7 = sl3Var.Y2;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        sl3Var.getMessagesController().d3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().W1.get(this.Y2);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().X1.get(this.Y2)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = rl3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            pl.e3(new Runnable() { // from class: gj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    sl3 sl3Var = sl3.this;
                                    if (z3) {
                                        ah7 messagesController = sl3Var.getMessagesController();
                                        int i7 = sl3Var.Y2;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        sl3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = rl3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    pl.e3(new Runnable() { // from class: gj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            sl3 sl3Var = sl3.this;
                            if (z3) {
                                ah7 messagesController = sl3Var.getMessagesController();
                                int i7 = sl3Var.Y2;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                sl3Var.getMessagesController().d3(1, -1, 100, z822, null);
                            }
                        }
                    });
                }
            }
        }
        z2 = false;
        z = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        i2 = rl3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        pl.e3(new Runnable() { // from class: gj3
            @Override // java.lang.Runnable
            public final void run() {
                sl3 sl3Var = sl3.this;
                if (z3) {
                    ah7 messagesController = sl3Var.getMessagesController();
                    int i7 = sl3Var.Y2;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    sl3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void M3(int i) {
        cec G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = ps0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.Q2(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof u87) {
            u87 u87Var = (u87) obj;
            Bundle bundle = new Bundle();
            long B0 = u87.B0(u87Var.k);
            TLRPC.Message message = u87Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", u87.B0(message));
            } else {
                bundle.putLong("chat_id", -u87.B0(message));
            }
            bundle.putInt("message_id", u87Var.f1());
            cw1 cw1Var = new cw1(bundle);
            C3(cw1Var, u87Var);
            presentFragment(cw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(wtb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / es7.J2));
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
        n2a n2aVar = this.D0.r0;
        if (i < n2aVar.a0 || i >= n2aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            cec G = n2aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = qf6.M0(2131754165, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.a0(null, null, 2131754164, "\"" + mhc.r(user) + "\"");
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            alertDialog$Builder.j(qf6.M0(2131746035, null), new f92((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        rl3[] rl3VarArr = this.f0;
        if (rl3VarArr != null && !this.U1) {
            for (rl3 rl3Var : rl3VarArr) {
                if (rl3Var.getVisibility() == 0) {
                    if (z) {
                        rj3 rj3Var = rl3Var.y;
                        rj3Var.D();
                        rj3Var.A = true;
                    }
                    rl3Var.b(z);
                    M2(rl3Var);
                }
            }
        }
        gl3 gl3Var = this.A0;
        if (gl3Var == null || gl3Var.getVisibility() != 0) {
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
            rl3[] rl3VarArr = this.f0;
            if (i >= rl3VarArr.length) {
                return;
            }
            rl3 rl3Var = rl3VarArr[i];
            if (rl3Var != null) {
                ol3 ol3Var = rl3Var.a;
                ol3Var.setPadding(0, ol3Var.g3, 0, F2);
            }
            i++;
        }
    }

    public final void O3(rl3 rl3Var, View view, int i) {
        int i2;
        if (view instanceof i95) {
            return;
        }
        boolean z = view instanceof nh3;
        if (z) {
            nh3 nh3Var = (nh3) view;
            if (nh3Var.o2) {
                i5(nh3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            D4(view, i, 0.0f, rl3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof qqb)) {
            rl3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = zt2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            tg5 tg5Var = new tg5(k);
            tg5Var.Z = new uj3(this);
            presentFragment(tg5Var);
            return;
        }
        if ((view instanceof rm3) && ((i2 = rl3Var.s) == 7 || i2 == 8)) {
            bm3 bm3Var = (bm3) rl3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (bm3Var == null || bm3Var.a != 17) ? null : bm3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                gg7 gg7Var = getMessagesController().N[rl3Var.s - 7];
                if (gg7Var != null) {
                    int i5 = gg7Var.a;
                    jq4 jq4Var = new jq4(this, false);
                    jq4Var.P1 = -1;
                    jq4Var.T1 = "";
                    jq4Var.U1 = new ArrayList();
                    jq4Var.W1 = "";
                    jq4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    jq4Var.Z1 = arrayList;
                    jq4Var.q2 = -1;
                    jq4Var.t2 = -5;
                    jq4Var.P1 = i5;
                    jq4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    jq4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((gg7) arrayList2.get(i4)).a == i5) {
                                jq4Var.T1 = ((gg7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    jq4Var.V0();
                    showDialog(jq4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.B() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((nh3) view).Z1;
            pl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, rl3Var.d);
    }

    public final void O4(rl3 rl3Var) {
        int i;
        if (rl3Var.getVisibility() != 0) {
            return;
        }
        int i2 = rl3Var.d.w;
        if (rl3Var.s == 0 && y3() && rl3Var.a.getChildCount() == 0 && rl3Var.w == 2) {
            ((w86) rl3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        rl3Var.d.getClass();
        rl3Var.d.Q();
        int b = rl3Var.d.b();
        if (b == 1 && i2 == 1 && rl3Var.d.d(0) == 5) {
            rl3Var.b(true);
        } else {
            rl3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                rl3Var.E.b(i2);
            }
        }
        try {
            rl3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? rl3Var.x : null);
        } catch (Exception e) {
            ve4.g(e, true);
        }
        M2(rl3Var);
    }

    public final void P2() {
        pb2 pb2Var = this.A1;
        if (pb2Var != null) {
            pb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f));
        }
    }

    public final void P3() {
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (ah7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(zt2.k("destroyAfterSelect", true)));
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
                arrayList2.add(oj7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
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
        animatorSet.setInterpolator(k63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Q2() {
        rl3 rl3Var;
        float p3 = p3(true);
        gl3 gl3Var = this.A0;
        if (gl3Var != null) {
            boolean z = gl3Var.getAlpha() != p3;
            float T1 = pl.T1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(T1);
            this.A0.setScaleY(T1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (rl3Var = this.f0[0]) != null) {
                rl3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        ah7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        wi4 wi4Var;
        gl3 gl3Var = this.A0;
        if (gl3Var == null) {
            s5(true, true);
            gl3Var = this.A0;
            if (gl3Var == null) {
                return;
            }
        }
        int tabsCount = gl3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((gg7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        gl3 gl3Var2 = this.A0;
        if (tabsCount < 0) {
            gl3Var2.getClass();
        } else if (tabsCount < gl3Var2.getTabsCount()) {
            wi4Var = (wi4) gl3Var2.h.get(tabsCount);
            if (wi4Var != null) {
                gl3 gl3Var3 = this.A0;
                ArrayList arrayList = gl3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                gl3Var3.i((wi4) a10.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            rl3[] rl3VarArr = this.f0;
            if (rl3VarArr == null || rl3VarArr.length <= 0 || rl3VarArr[0].h != wi4Var.a) {
                this.A0.i(wi4Var, tabsCount);
                return;
            }
            return;
        }
        wi4Var = null;
        if (wi4Var != null) {
        }
    }

    public final void R2() {
        float f = this.n.e;
        float T1 = pl.T1(0.2f, 1.0f, f);
        ck3 ck3Var = this.E1;
        if (ck3Var != null) {
            ck3Var.setScaleX(T1);
            this.E1.setScaleY(T1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        pb2 pb2Var = this.A1;
        if (pb2Var != null) {
            pb2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void R3(qd[] qdVarArr) {
        xq2.e(qdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        kk3 kk3Var = this.H3;
        if (kk3Var == null || !kk3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -pl.M(81.0f);
            rl3[] rl3VarArr = this.f0;
            if (!z) {
                rl3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                e07 e07Var = rl3VarArr[0].r;
                e07Var.b = 1;
                e07Var.n(i, i2, false, false);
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
        ss4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final void S3(qd qdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (tLObject == null) {
            rj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(es7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        wt wtVar = new wt((Object) this, j, (byte) 14);
        Pattern pattern = rj.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = ygc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            uub.X(textView, wtb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((qf6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.s(pl.M(12.0f));
            bf0 bf0Var = new bf0(parentActivity);
            bf0Var.setRoundRadius(pl.M(20.0f));
            frameLayout.addView(bf0Var, sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            zt2.t(textView2, wtb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((qf6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(qf6.M0(2131748991, null));
            boolean z = qf6.a0;
            frameLayout.addView(textView2, sye.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                pc0Var.p(chat);
                bf0Var.g(chat, pc0Var);
            } else if (mhc.B(user)) {
                pc0Var.p = 0.8f;
                pc0Var.f(12);
                bf0Var.n(null, null, pc0Var, user);
            } else if (user.id == e2) {
                pc0Var.p = 0.8f;
                pc0Var.f(1);
                bf0Var.n(null, null, pc0Var, user);
            } else {
                pc0Var.p = 1.0f;
                pc0Var.q(user);
                bf0Var.g(user, pc0Var);
            }
            textView.setText(pl.U2(str));
            alertDialog$Builder.j(qf6.M0(2131749011, null), new m0(wtVar, (byte) 10));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        d2a d2aVar = this.Z;
        if (d2aVar != null) {
            d2aVar.b(true);
        }
        fl3 fl3Var = this.Y;
        if (fl3Var != null) {
            fl3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        ss4.d(this.h0, zzb.B(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        for (rl3 rl3Var : this.f0) {
            ol3 ol3Var = rl3Var.a;
            for (int i = 0; i < ol3Var.getChildCount(); i++) {
                View childAt = ol3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= rl3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        ss4.d(this.g0, zzb.B(mka.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        rl3 rl3Var = this.f0[0];
        rl3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = rl3Var.a.e0();
        rl3[] rl3VarArr = this.f0;
        if (e0) {
            rl3VarArr[0].a.post(new qi3(this, b));
        } else {
            rl3VarArr[0].d.f();
        }
    }

    public final void V2() {
        ss4.d(this.k0, zzb.B(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        hk3 hk3Var = this.F0;
        if (hk3Var != null) {
            hk3Var.invalidate();
        }
    }

    public final void V3(int i, dy5 dy5Var) {
        if (this.currentAccount != i) {
            dy5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ml3 ml3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            ak3 ak3Var = this.D1;
            CharSequence fieldText = ak3Var != null ? ak3Var.getFieldText() : null;
            launchActivity.N0(i);
            sl3 sl3Var = new sl3(this.arguments);
            sl3Var.E2 = ml3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    sl3Var.Y4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        sl3Var.H2 = null;
                    } else {
                        sl3Var.H2 = charSequence;
                        sl3Var.G2 = null;
                        sl3Var.F2 = null;
                        if (sl3Var.D1 != null) {
                            sl3Var.D2(fieldText);
                        } else {
                            sl3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                sl3Var.F2 = null;
            } else {
                sl3Var.F2 = arrayList;
                sl3Var.G2 = null;
                sl3Var.O2 = false;
                if (sl3Var.D1 != null) {
                    sl3Var.D2(fieldText);
                } else {
                    sl3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(sl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        rl3 rl3Var;
        if (mka.o() <= 1 || !hc6.e(32768)) {
            return;
        }
        rl3[] rl3VarArr = this.f0;
        if (z) {
            if (rl3VarArr != null && (rl3Var = rl3VarArr[0]) != null) {
                rl3Var.setLayerType(2, null);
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
        if (rl3VarArr != null) {
            int i = 0;
            while (true) {
                rl3[] rl3VarArr2 = this.f0;
                if (i >= rl3VarArr2.length) {
                    break;
                }
                rl3 rl3Var2 = rl3VarArr2[i];
                if (rl3Var2 != null) {
                    rl3Var2.setLayerType(0, null);
                    rl3Var2.setClipChildren(true);
                    rl3Var2.setClipToPadding(true);
                    rl3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        hk3 hk3Var = this.F0;
        if (hk3Var != null) {
            hk3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    public final void W2() {
        ss4.d(this.m0, zzb.B(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void W3() {
        ah7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        rl3[] rl3VarArr = this.f0;
        if (rl3VarArr != null) {
            int paddingTop = rl3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                rl3[] rl3VarArr2 = this.f0;
                if (i >= rl3VarArr2.length) {
                    break;
                }
                rl3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        u31 u31Var = this.q3;
        if (u31Var != null) {
            u31Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            mn mnVar = this.G3;
            float f2 = (int) f;
            float f3 = mnVar.f;
            mnVar.h = f2;
            mnVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(yze.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e, fn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        kk3 kk3Var;
        tb tbVar;
        gl3 gl3Var;
        if (!this.s3 && (((kk3Var = this.H3) == null || !kk3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((gl3Var = this.A0) == null || !gl3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                gl3 gl3Var2 = this.A0;
                boolean z2 = gl3Var2 == null || gl3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                gl3 gl3Var3 = this.A0;
                boolean z3 = gl3Var3 == null || gl3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                mka.m(this.currentAccount);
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

    public final void X2() {
        tb tbVar;
        boolean z = !this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        ap3 ap3Var = this.K3;
        if (ap3Var != null) {
            ((gn6) ap3Var.b).F.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            ah7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (mka.o() != 0) {
            hc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        ss4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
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
        getMessagesController().l0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        ah7 messagesController = getMessagesController();
        messagesController.l0 = false;
        messagesController.getNotificationCenter().k(es7.r, Boolean.TRUE);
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
        String M0 = qf6.M0(t3() > 0.5f ? 2131745418 : 2131745525, null);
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
        if (i == 103 && oe2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || oe2.t0(chat2)) {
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
            w3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: ej3
                @Override // java.lang.Runnable
                public final void run() {
                    sl3.this.J4(i, j, chat2, z, z2);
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
        if (mka.o() <= 0) {
            boolean z = e21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (mka.o() > 1 && hc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-pl.M(40.0f));
                hk3 hk3Var = this.F0;
                if (hk3Var != null) {
                    hk3Var.setTranslationX(f2);
                }
                fl3 fl3Var = this.Y;
                if (fl3Var != null) {
                    fl3Var.setTranslationX(f2);
                }
                kk3 kk3Var = this.H3;
                if (kk3Var == null || kk3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -pl.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            hk3 hk3Var2 = this.F0;
            if (hk3Var2 != null) {
                hk3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            fl3 fl3Var2 = this.Y;
            if (fl3Var2 != null) {
                fl3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            kk3 kk3Var2 = this.H3;
            if (kk3Var2 == null || kk3Var2.getFragmentView() == null) {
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
        float a = 1.0f - yze.a(((-this.O) - r3()) / pl.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - t3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", ygc.h(this.currentAccount).e());
        presentFragment(new cw1(bundle));
    }

    public final void a5(rl3 rl3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            rl3Var.a.setViewsOffset(f);
            rl3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= pl.M(90.0f) || this.V) {
                return;
            }
            hk3 hk3Var = this.F0;
            ValueAnimator valueAnimator = hk3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                hk3Var.i(hk3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().u(new bj3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Zk));
        hashSet.add(Integer.valueOf(wtb.Yk));
        hashSet.add(Integer.valueOf(wtb.dl));
        hashSet.add(Integer.valueOf(wtb.cl));
        hashSet.add(Integer.valueOf(wtb.bl));
        hashSet.add(Integer.valueOf(wtb.al));
        hashSet.add(Integer.valueOf(wtb.Ti));
        hashSet.add(Integer.valueOf(wtb.g8));
        hashSet.add(Integer.valueOf(wtb.Ne));
        hashSet.add(Integer.valueOf(wtb.Jj));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Me));
        hashSet.add(Integer.valueOf(wtb.Le));
        hashSet.add(Integer.valueOf(wtb.Ke));
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.T8));
        hashSet.add(Integer.valueOf(wtb.f9));
        hashSet.add(Integer.valueOf(wtb.W8));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.S9));
        hashSet.add(Integer.valueOf(wtb.R9));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.Zl));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.e9));
        hashSet.add(Integer.valueOf(wtb.d9));
        hashSet.add(Integer.valueOf(wtb.c9));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.M7));
        hashSet.add(Integer.valueOf(wtb.N7));
        hashSet.add(Integer.valueOf(wtb.h9));
        hashSet.add(Integer.valueOf(wtb.n9));
        hashSet.add(Integer.valueOf(wtb.l9));
        hashSet.add(Integer.valueOf(wtb.Y8));
        hashSet.add(Integer.valueOf(wtb.o9));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.k9));
        hashSet.add(Integer.valueOf(wtb.L7));
        hashSet.add(Integer.valueOf(wtb.b8));
        hashSet.add(Integer.valueOf(wtb.a8));
        hashSet.add(Integer.valueOf(wtb.Z7));
        hashSet.add(Integer.valueOf(wtb.Y7));
        hashSet.add(Integer.valueOf(wtb.X7));
        hashSet.add(Integer.valueOf(wtb.W7));
        hashSet.add(Integer.valueOf(wtb.V7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.K7));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.p6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.qk));
        hashSet.add(Integer.valueOf(wtb.Z5));
        hashSet.add(Integer.valueOf(wtb.B9));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.y9));
        hashSet.add(Integer.valueOf(wtb.x9));
        hashSet.add(Integer.valueOf(wtb.w9));
        hashSet.add(Integer.valueOf(wtb.v9));
        hashSet.add(Integer.valueOf(wtb.u9));
        hashSet.add(Integer.valueOf(wtb.t9));
        hashSet.add(Integer.valueOf(wtb.s9));
        hashSet.add(Integer.valueOf(wtb.r9));
        hashSet.add(Integer.valueOf(wtb.q9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.b9));
        hashSet.add(Integer.valueOf(wtb.a9));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.U9));
        hashSet.add(Integer.valueOf(wtb.T9));
        hashSet.add(Integer.valueOf(wtb.yi));
        hashSet.add(Integer.valueOf(wtb.I5));
        hashSet.add(Integer.valueOf(wtb.E8));
        hashSet.add(Integer.valueOf(wtb.G8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float T1 = pl.T1(0.98f, 1.0f, f);
            this.a0.setScaleX(T1);
            this.a0.setScaleY(T1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        voc vocVar = this.b0;
        dn0 dn0Var = this.s;
        if (vocVar != null) {
            float f2 = 1.0f - dn0Var.e;
            vocVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        mk4 mk4Var = this.c0;
        if (mk4Var != null) {
            float f3 = dn0Var.e;
            mk4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        iw6 d0 = iw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new ub7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ls lsVar = new ls(getParentActivity(), this.currentAccount, getResourceProvider(), new vi3(this, r1, (byte) 1), new cf3(r1, (byte) 2));
        ly0 i = op8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = lsVar;
        i.S0 = (byte) 49;
        i.show();
        ly0[] ly0VarArr = {i};
        i.I(wtb.h5);
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = pl.n;
        int M = pl.M(this.a);
        int i2 = this.q4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.b0 != null ? pl.M(50.0f) : 0);
        vl3 vl3Var = this.L1;
        int c = M2 + (vl3Var != null ? (int) vl3Var.c(pl.M(7.0f)) : 0);
        zk3 zk3Var = this.D0;
        SparseArray sparseArray = zk3Var.h;
        zk3Var.X0 = c;
        zk3Var.Y0 = i;
        s1a s1aVar = zk3Var.b0;
        if (z) {
            s1aVar.x1(0, c, 0, i);
        } else {
            s1aVar.setPadding(0, c, 0, i);
        }
        zk3Var.P0.j(zk3Var.X0, zk3Var.Y0, z);
        m2a m2aVar = zk3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) m2aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = zk3Var.X0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != zk3Var.Y0) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = zk3Var.Y0;
            m2aVar.requestLayout();
        }
        z2a.P(zk3Var.i0, zk3Var.l0, zk3Var.X0, zk3Var.Y0, z);
        z2a.P(zk3Var.n0, zk3Var.q0, zk3Var.X0, zk3Var.Y0, z);
        z2a.P(zk3Var.u0, zk3Var.x0, zk3Var.X0, zk3Var.Y0, z);
        so8 so8Var = zk3Var.s0;
        int i5 = zk3Var.X0;
        int i6 = zk3Var.Y0;
        so8Var.setClipToPadding(false);
        qfc qfcVar = so8Var.c;
        so8Var.K = z;
        so8Var.setPadding(0, i5, 0, i6);
        if (z) {
            qfcVar.x1(0, i5, 0, i6);
        } else {
            qfcVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qfcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        so8Var.K = false;
        l1a l1aVar = zk3Var.J0;
        if (l1aVar != null) {
            l1aVar.b(zk3Var.X0, zk3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof uj4) {
                ((uj4) view).j(zk3Var.X0, zk3Var.Y0, z);
            }
        }
        for (int i8 = 0; i8 < zk3Var.getChildCount(); i8++) {
            if (zk3Var.getChildAt(i8) instanceof uj4) {
                ((uj4) zk3Var.getChildAt(i8)).j(zk3Var.X0, zk3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ah7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new do0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean c5(nh3 nh3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        sl3 sl3Var;
        char c;
        long j3;
        gg7 gg7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        sl3 sl3Var2;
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
        sk3 sk3Var;
        a8 a8Var;
        boolean z6;
        final sl3 sl3Var3 = this;
        int i9 = es7.s;
        boolean Y = oe2.Y(nh3Var.h2);
        byte b2 = 0;
        if (!nh3Var.X()) {
            long dialogId = nh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = nh3Var.getMessageId();
            if (!vh3.B(dialogId)) {
                if (vh3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (sl3Var3.a3 == 0 || ((b = xq2.b(sl3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = sl3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
                        if (messageId == 0 || M0 == null || M0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -M0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = sl3Var3.a3 == j && sl3Var3.getMessagesController().n4.R0.f && sl3Var3.getMessagesController().N0 && sl3Var3.getMessagesController().I0 != null && sl3Var3.getMessagesController().I0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(sl3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    sk3 sk3Var2 = new sk3(sl3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(sl3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    sk3Var2.addView(linearLayout3);
                    int size = sl3Var3.getMessagesController().I0.size();
                    int i10 = 0;
                    a8 a8Var2 = null;
                    while (i10 < size) {
                        final gg7 gg7Var2 = (gg7) sl3Var3.getMessagesController().I0.get(i10);
                        if (gg7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = gg7Var2.a(k5.a(sl3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = wj4.y0(sl3Var3, gg7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, sl3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = gg7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable C5 = u87.C5(tx3.m(str, paint.getFontMetricsInt(), false, null, 0), gg7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(gg7Var2.n ? 26 : 0);
                            a8Var3.j(C5, 0, new kq4(sl3Var3.getParentActivity(), R.drawable.msg_folders, gg7Var2.m));
                            a8Var3.getTextView().setEmojiColor(sl3Var3.getThemedColor(wtb.Fi));
                            a8Var3.setMinimumWidth(es7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            sk3Var = sk3Var2;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: kj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    gg7 gg7Var3 = gg7Var2;
                                    LongSparseIntArray longSparseIntArray = gg7Var3.j;
                                    sl3 sl3Var4 = sl3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z8) {
                                        gg7Var3.h.remove(Long.valueOf(j7));
                                        gg7Var3.i.add(Long.valueOf(j7));
                                        hi4.z0(gg7Var3, gg7Var3.g, gg7Var3.b, gg7Var3.c, gg7Var3.n, gg7Var3.m, gg7Var3.h, gg7Var3.i, longSparseIntArray, false, false, true, true, false, sl3Var4, null);
                                        sl3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), gg7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                gg7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            gg7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            hi4.z0(gg7Var3, gg7Var3.g, gg7Var3.b, gg7Var3.c, gg7Var3.n, gg7Var3.m, gg7Var3.h, gg7Var3.i, longSparseIntArray, false, false, true, true, false, sl3Var4, null);
                                            gg7Var3 = gg7Var3;
                                        }
                                        sl3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), gg7Var3, null, null);
                                    }
                                    sl3Var4.A3(true);
                                    sl3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            sl3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            sk3Var2 = sk3Var;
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
                        sk3Var = sk3Var2;
                        z6 = z7;
                        dialogId = j5;
                        sl3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        sk3Var2 = sk3Var;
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
                    sk3 sk3Var3 = sk3Var2;
                    if (a8Var4 != null) {
                        a8Var4.n(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(wtb.H8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.j(qf6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(es7.p2);
                        a8Var5.setOnClickListener(new lj3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, sye.o(-1, 8));
                        linearLayout2.addView(sk3Var3);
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
                    a8Var6.j(qf6.M0(2131750769, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(es7.p2);
                    a8Var6.setOnClickListener(new jg3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new ev2(objArr3, (byte) 25));
                }
                if (z) {
                    sl3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (nh3Var.getHasUnread()) {
                        a8Var7.j(qf6.M0(2131748424, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.j(qf6.M0(2131748423, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(es7.p2);
                    sl3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new lg(sl3Var, nh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
                int i11 = sl3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!sl3Var.actionBar.B() || sl3Var.actionBar.C(null));
                if (z8) {
                    j3 = dialogId;
                    gg7Var = sl3Var.getMessagesController().N[sl3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    gg7Var = null;
                }
                if (sl3Var.H3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = sl3Var.getMessagesController().W0(sl3Var.Y2);
                    int size2 = W0.size();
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
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) W0.get(i12);
                        zArr = zArr2;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            z4 = z8;
                            if (!sl3Var.H3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!sl3Var.getMessagesController().G2(dialog2.id, false)) {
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
                                if (vh3.B(dialog2.id)) {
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
                    if (dialog == null || sl3Var.H3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = vh3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (gg7Var == null || !gg7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || gg7Var == null) ? (sl3Var.Y2 == 0 && gg7Var == null) ? sl3Var.getUserConfig().p() ? sl3Var.getMessagesController().n4.i1.f() : sl3Var.getMessagesController().n4.h1.f() : sl3Var.getUserConfig().p() ? sl3Var.getMessagesController().g3 : sl3Var.getMessagesController().f3 : 100 - gg7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(sl3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (sl3Var.H3(dialog)) {
                        a8Var8.j(qf6.M0(2131743482, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.j(qf6.M0(2131746959, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(es7.p2);
                    long j7 = j3;
                    wo0 wo0Var = new wo0(sl3Var, gg7Var, dialog, j7, (byte) 2);
                    sl3Var2 = sl3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(wo0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var8);
                } else {
                    sl3Var2 = sl3Var;
                    j4 = j3;
                }
                if (vh3.D(j4) && mhc.D(sl3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    a8 a8Var9 = new a8(sl3Var2.getParentActivity(), false, false);
                    if (sl3Var2.getMessagesController().p2(j4, 0L, null)) {
                        a8Var9.j(qf6.M0(2131743487, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.j(qf6.M0(2131748057, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(es7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new lz(sl3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var9);
                }
                if (z) {
                    if (sl3Var2.p2 != null) {
                        sl3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    sl3Var2.M4();
                    sl3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    sl3 sl3Var4 = new sl3(bundle2);
                    Point point = pl.q;
                    if (point.x > point.y) {
                        objArr[0] = sl3Var4;
                        sl3Var2.presentFragmentAsPreview(sl3Var4);
                        return false;
                    }
                    objArr[0] = sl3Var4;
                    sl3Var2.presentFragmentAsPreviewWithMenu(sl3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                a8 a8Var10 = new a8(sl3Var2.getParentActivity(), i2, z3);
                a8Var10.setIconColor(sl3Var2.getThemedColor(wtb.p7));
                int i16 = wtb.q7;
                a8Var10.setTextColor(sl3Var2.getThemedColor(i16));
                a8Var10.h(0.12f, i16);
                a8Var10.j(qf6.M0(2131751555, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(es7.p2);
                a8Var10.setOnClickListener(new jg3(sl3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var10);
                if (!sl3Var2.getMessagesController().C(bundle, sl3Var2, null, null)) {
                    return false;
                }
                if (sl3Var2.p2 != null) {
                    sl3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                sl3Var2.M4();
                sl3Var2.parentLayout.setHighlightActionButtons(true);
                cw1 cw1Var = new cw1(bundle);
                Point point2 = pl.q;
                if (point2.x > point2.y) {
                    objArr[0] = cw1Var;
                    sl3Var2.presentFragmentAsPreview(cw1Var);
                    return true;
                }
                objArr[0] = cw1Var;
                sl3Var2.presentFragmentAsPreviewWithMenu(cw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                cw1Var.ia = true;
                try {
                    cw1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (nh3Var.getCurrentDialogFolderId() == 1) {
            B4(nh3Var);
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        gl3 gl3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (gl3Var = this.A0) == null || gl3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        zk3 zk3Var = this.D0;
        if (zk3Var == null) {
            return true;
        }
        zk3Var.R();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        v20 v20Var = new v20(this, context, this.resourceProvider, (byte) 1);
        v20Var.setAllowOverlayTitle(true);
        v20Var.H0 = true;
        if (v20Var.G0 == null) {
            b6 b6Var = new b6(v20Var.getContext(), (byte) 0);
            v20Var.G0 = b6Var;
            v20Var.addView(b6Var);
        }
        uub.l(v20Var, 3, wtb.t8, getResourceProvider());
        uub.a(v20Var, wtb.z8, getResourceProvider(), true);
        uub.l(v20Var, 1, wtb.v8, getResourceProvider());
        uub.b(v20Var, wtb.y8, getResourceProvider(), true);
        if (v20Var.A1 == null) {
            c6 c6Var = new c6(v20Var, v20Var.getContext(), v20Var.K0, v20Var.P0);
            v20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            v20Var.addView(v20Var.A1);
        }
        v20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(pl.M(4.0f));
        v20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-pl.M(3.0f));
        if (!this.inPreviewMode && (!pl.Q1() || this.Y2 == 0 || F3())) {
            return v20Var;
        }
        v20Var.setOccupyStatusBar(false);
        return v20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c91  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d86  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e1b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c57  */
    /* JADX WARN: Type inference failed for: r0v100, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r0v178, types: [mc9, ol3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [pb2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v12, types: [mc9, ol3] */
    /* JADX WARN: Type inference failed for: r12v13, types: [mc9, ol3] */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.recyclerview.widget.RecyclerView, ol3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v281, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [jm0] */
    /* JADX WARN: Type inference failed for: r9v40, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        byte b;
        float f2;
        float f3;
        cw1 cw1Var;
        gl3 gl3Var;
        fl3 fl3Var;
        fl3 fl3Var2;
        vl3 vl3Var;
        ml3 ml3Var;
        int i;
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
        pl.e3(new zg1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 w = this.actionBar.w();
        w.setTranslationX(-pl.M(5.0f));
        r7 a = w.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new wi3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (F3() && o3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = wtb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = wtb.v8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.n0 = r7Var;
            r7Var.setText(qf6.L0(2131751311).toUpperCase());
            if (this.n0.getTextView() != null) {
                uub.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.n0;
            uub.R(r7Var2, r7Var2.getBackground(), null, uub.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new wi3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new m29(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.p0 = a8Var;
            a8Var.setItemHeight(56);
            this.p0.j(qf6.L0(2131748348), 0, this.o0);
            this.p0.setContentDescription(qf6.L0(2131746315));
            r7 a2 = w.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(qf6.L0(2131754808));
            ?? d = w.d(3, new ColorDrawable(0));
            this.h0 = d;
            qs3 qs3Var = new qs3(context2, this.currentAccount);
            this.i0 = qs3Var;
            d.addView(qs3Var);
            this.h0.setContentDescription(qf6.L0(2131751300));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        fl3 fl3Var3 = new fl3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = fl3Var3;
        fl3Var3.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            r7 a3 = w.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            pl.D2(a3);
            this.m0.setOnClickListener(new wi3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new bj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new st0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        d2a d2aVar = new d2a(r3, new p20(this, b7));
        this.Z = d2aVar;
        r3.addTextChangedListener(d2aVar);
        this.Y.setSearchFiltersListener(new wk3(this));
        this.Z.a();
        if (this.T0 == 0) {
            r7 a4 = w.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(qf6.L0(2131754834));
            this.l0.setOnClickListener(new wi3(this, (byte) 9));
            this.l0.setOnLongClickListener(new aj3(this, b5));
        }
        this.k0.setSearchFieldHint(qf6.L0(2131745548));
        this.k0.setContentDescription(qf6.L0(2131745548));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(qf6.L0(2131753085));
            } else if (this.O0) {
                this.actionBar.setTitle(qf6.L0(2131745964));
            } else if (this.P0) {
                this.actionBar.setTitle(qf6.L0(2131746143));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(qf6.L0(2131750527));
            } else if (i4 == 10) {
                this.actionBar.setTitle(qf6.L0(2131745380));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(qf6.L0(2131752082));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(qf6.L0(2131745381));
                        } else {
                            this.actionBar.setTitle(qf6.L0(2131752092));
                        }
                    } else {
                        this.actionBar.setTitle(qf6.L0(2131752067));
                    }
                } else {
                    this.actionBar.setTitle(qf6.L0(2131752094));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(qf6.L0(2131752094));
                        } else {
                            aVar.setTitle(qf6.L0(2131752067));
                        }
                    } else {
                        this.actionBar.setTitle(qf6.L0(2131752067));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(qf6.L0(2131752092));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(qf6.L0(2131752082));
                    } else {
                        aVar2.setTitle(qf6.L0(2131745381));
                    }
                }
            }
            uub.h(wtb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                ee0 ee0Var = new ee0(false);
                this.g1 = ee0Var;
                r4.setBackButtonDrawable(ee0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(qf6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(vh3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(pl.M(28.0f));
                this.e3 = new pc0(this.b3);
                bf0 bf0Var = new bf0(getContext());
                this.d3 = bf0Var;
                bf0Var.setRoundRadius(pl.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, sye.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                cm cmVar = new cm(pl.M(26.0f), null);
                this.F3 = cmVar;
                cmVar.a = true;
                Drawable e = a10.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, pl.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + pl.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(wtb.Xl);
                this.D4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                B5(ygc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new bj3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            gl3 gl3Var2 = new gl3(this, context2, this.resourceProvider);
            this.A0 = gl3Var2;
            gl3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new jl3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && ygc.c() > 1) {
            this.F1 = w.g(11, 0, pl.M(56.0f));
            pc0 pc0Var = new pc0();
            pc0Var.s(pl.M(12.0f));
            bf0 bf0Var2 = new bf0(context2);
            bf0Var2.setRoundRadius(pl.M(18.0f));
            this.F1.addView(bf0Var2, sye.e(36, 36, 17));
            this.F1.setOnClickListener(new wi3(this, b7));
            this.F1.setOnLongClickListener(new aj3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            pc0Var.q(f4);
            ImageReceiver imageReceiver = bf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            bf0Var2.k(er5.m(i7, 1, f4), "50_50", er5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? pc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 12));
        ll3 ll3Var = new ll3(this, context2);
        this.fragmentView = ll3Var;
        this.z4 = new jj3(this, ll3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new rl3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 24;
            if (i9 >= i8) {
                break;
            }
            rl3 rl3Var = new rl3(this, context2);
            ll3Var.addView(rl3Var, sye.c(-1.0f, -1));
            rl3Var.s = this.T0;
            this.f0[i9] = rl3Var;
            mn4 mn4Var = new mn4(context2);
            rl3Var.x = mn4Var;
            mn4Var.setViewType(7);
            rl3Var.x.setVisibility(b3);
            rl3Var.addView(rl3Var.x, sye.e(-2, -2, i6));
            ol3 ol3Var = new ol3(this, context2, rl3Var);
            rl3Var.a = ol3Var;
            this.glassEngine.b(ol3Var);
            ol3 ol3Var2 = rl3Var.a;
            rl3Var.b = new xp(ol3Var2);
            ol3Var2.setAllowStopHeaveOperations(true);
            rl3Var.a.setAccessibilityEnabled(r11);
            rl3Var.a.w1(r11, true);
            rl3Var.a.setClipToPadding(r11);
            rl3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                uub.h(wtb.a7, getResourceProvider(), rl3Var.a);
            }
            rl3Var.y = new rj3(rl3Var.a, rl3Var);
            rl3Var.a.setVerticalScrollBarEnabled(true);
            rl3Var.a.setInstantClick(true);
            tj3 tj3Var = new tj3(this, rl3Var);
            rl3Var.c = tj3Var;
            tj3Var.i1(1);
            rl3Var.a.setLayoutManager(rl3Var.c);
            rl3Var.a.setVerticalScrollbarPosition(qf6.a0 ? 1 : 2);
            rl3Var.addView(rl3Var.a, sye.c(-1.0f, -1));
            rl3Var.a.setOnItemClickListener(new f92((Object) this, (Object) rl3Var, (byte) 25));
            rl3Var.a.setOnItemLongClickListener(new bj2(this, rl3Var, r11, b8));
            rl3Var.f = new ql3(this, rl3Var);
            rl3Var.E = new qb9(rl3Var.a, r11);
            jy5 jy5Var = new jy5(rl3Var.f);
            rl3Var.e = jy5Var;
            jy5Var.h(rl3Var.a);
            rl3Var.a.setOnScrollListener(new vj3(this, rl3Var, ll3Var));
            rl3Var.w = mka.l1 ? (byte) 2 : r11;
            if (rl3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                rl3Var.n = new wj3(qf6.L0(2131754715), qf6.L0(2131754717), rl3Var);
                boolean y3 = y3();
                wj3 wj3Var = rl3Var.n;
                if (y3) {
                    wj3Var.g();
                } else {
                    wj3Var.b();
                }
                rl3Var.n.X = rl3Var.w != 0;
            }
            ll3 ll3Var2 = ll3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            xj3 xj3Var = new xj3(this, this, context, rl3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, rl3Var);
            context2 = context;
            rl3Var.d = xj3Var;
            xj3Var.L = rl3Var.a;
            xj3Var.R = this.v2;
            if (rl3Var.s == 3) {
                xj3Var.n = getMessagesController().l5() && (ml3Var = this.E2) != null && ml3Var.F();
            }
            if (pl.Q1()) {
                long j = this.r2.a;
                if (j != 0) {
                    rl3Var.d.s = j;
                }
            }
            xj3 xj3Var2 = rl3Var.d;
            xj3Var2.M = rl3Var.n;
            rl3Var.a.setAdapter(xj3Var2);
            rl3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? rl3Var.x : null);
            e07 e07Var = new e07(rl3Var.a, rl3Var.c);
            rl3Var.r = e07Var;
            e07Var.c = true;
            e07Var.d = true;
            e07Var.n = new xi3(this, b9);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            ll3Var = ll3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
            b3 = 8;
        }
        ll3 ll3Var3 = ll3Var;
        byte b10 = 3;
        ul3 ul3Var = new ul3(context2);
        this.M1 = ul3Var;
        int i12 = wtb.d6;
        ul3Var.setColor(wtb.u0(i12));
        ll3Var3.addView(this.M1, sye.e(-1, 100, 48));
        this.C0 = ll3Var3.getChildCount();
        p1a p1aVar = new p1a((Activity) getContext());
        this.a0 = p1aVar;
        ll3Var3.addView(p1aVar, sye.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        p1a p1aVar2 = this.a0;
        mm0 n = h0e.n(this.resourceProvider);
        ?? r5 = this.x4;
        hm0 b11 = r5.b(p1aVar2, n);
        op8.r(b11, pl.M(18.0f), 6.666f);
        this.a0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
        this.a0.setBlurredBackground(b11);
        mk4 mk4Var = new mk4(getParentActivity(), null);
        this.c0 = mk4Var;
        mk4Var.setPadding(0, pl.M(3.0f), 0, pl.M(3.0f));
        mk4 mk4Var2 = this.c0;
        mk4Var2.i3 = false;
        mk4Var2.setOnItemClickListener(new yi3(this, b2));
        this.a0.addView(this.c0, sye.e(-1, -1, 48));
        ss4 ss4Var = new ss4(this.resourceProvider, context2, true);
        this.v0 = ss4Var;
        ss4Var.setContentDescription(qf6.L0(2131744195));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new wi3(this, (byte) 20));
        ll3Var3.addView(this.v0, ss4.c());
        ss4 ss4Var2 = new ss4(context2, this.resourceProvider);
        this.u0 = ss4Var2;
        ll3Var3.addView(ss4Var2, ss4.b());
        this.u0.setOnClickListener(new wi3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && ah7.s1(this.currentAccount).a4.getBoolean("storyhint", true)) {
            gk5 gk5Var = new gk5(context2, 2);
            gk5Var.r(8.0f);
            gk5Var.d = 8000L;
            gk5Var.j(true);
            gk5Var.h = pl.M(165.0f);
            gk5Var.q(true);
            f = 8.0f;
            gk5Var.u(pl.I2(qf6.L0(2131744352), ohb.l(context2), "%s"));
            gk5Var.o(1.0f, -40.0f);
            gk5Var.i(getThemedColor(wtb.wj));
            gk5Var.r0 = new bj3(this, (byte) 13);
            this.q0 = gk5Var;
            ll3Var3.addView(gk5Var, sye.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        C5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || e3()) {
                pb2 pb2Var = new pb2(context2);
                this.A1 = pb2Var;
                pb2Var.setClipChildren(false);
                ?? r0 = this.A1;
                n9d n9dVar = this.w;
                r0.setWindowInsetsProvider(n9dVar);
                pb2 pb2Var2 = this.A1;
                pb2Var2.setInputIslandBubbleDrawable(r5.b(pb2Var2, h0e.n(this.resourceProvider)));
                pb2 pb2Var3 = this.A1;
                pb2Var3.setUnderKeyboardBackgroundDrawable(this.v4.b(pb2Var3, h0e.n(this.resourceProvider)));
                pm0 pm0Var = new pm0(this.y4.b(this.A1, null));
                if (!mka.f() || hc6.e(262144)) {
                    pm0Var.b(pl.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(pm0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                ak3 ak3Var = this.D1;
                if (ak3Var != null) {
                    ak3Var.f1();
                }
                ak3 ak3Var2 = new ak3(this, getParentActivity(), ll3Var3);
                this.D1 = ak3Var2;
                ak3Var2.setInAppInsetsController(n9dVar);
                this.D1.j6 = false;
                ll3Var3.setClipChildren(false);
                ll3Var3.setClipToPadding(false);
                ak3 ak3Var3 = this.D1;
                ak3Var3.i6 = false;
                ak3Var3.X2 = !pl.E && ((cw1Var = ak3Var3.E3) == null || !cw1Var.isInBubbleMode());
                this.D1.F1(false, false, false);
                this.D1.Q1(true, false);
                this.D1.o2.setPadding(0, pl.M(1.0f), pl.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, sye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                ll3Var3.addView(this.A1.getFadeView(), sye.c(-1.0f, -1));
                ll3Var3.addView(this.A1, sye.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new bk3(this));
                ck3 ck3Var = new ck3(this, context2, this.resourceProvider);
                this.E1 = ck3Var;
                int M = pl.M(52.0f);
                int M2 = pl.M(38.0f);
                ck3Var.L = M;
                ck3Var.M = M2;
                ck3 ck3Var2 = this.E1;
                float M3 = pl.M(7.0f);
                float M4 = pl.M(f);
                ck3Var2.P = M3;
                ck3Var2.Q = M4;
                ck3 ck3Var3 = this.E1;
                ck3Var3.t0 = true;
                ll3Var3.addView(ck3Var3, sye.e(es7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new wi3(this, b));
                this.E1.setOnLongClickListener(new aj3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                ep9.o(this.G1, pl.M(12.0f));
                gl3Var = this.A0;
                if (gl3Var != null) {
                    hm0 b12 = r5.b(gl3Var, h0e.r(this.resourceProvider));
                    op8.r(b12, pl.M(18.0f), 6.666f);
                    this.A0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new bj3(this, (byte) 2), new bj3(this, b));
                    ll3Var3.addView(this.A0, sye.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                fl3Var = this.Y;
                if (fl3Var != null) {
                    fl3Var.setupBlurredBackground(r5.b(fl3Var, h0e.n(this.resourceProvider)));
                }
                hk3 hk3Var = new hk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = hk3Var;
                hk3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? pl.M(68.0f) : pl.O(16.66f));
                hk3 hk3Var2 = this.F0;
                hk3Var2.m0 = false;
                hk3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    ah7.s1(this.currentAccount).I1();
                }
                ll3Var3.addView(this.actionBar, sye.c(-2.0f, -1));
                if (!this.n2) {
                    mn mnVar = new mn(context2);
                    this.G3 = mnVar;
                    ll3Var3.addView(mnVar, sye.e(20, 20, 51));
                }
                fl3Var2 = this.Y;
                if (fl3Var2 != null) {
                    ll3Var3.addView(fl3Var2, sye.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = ll3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(pl.M(4.0f));
                    uub.d(this.actionBar, wtb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    uub.b(this.actionBar, wtb.O8, getResourceProvider(), false);
                    uub.a(this.actionBar, wtb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(wtb.Q8), false);
                    this.actionBar.P(getThemedColor(wtb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    tb tbVar = new tb((byte) 12, context2, this);
                    this.L0 = tbVar;
                    tbVar.setForeground(new ColorDrawable(mo2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new wi3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    ll3Var3.addView(this.L0, sye.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i12));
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
                    fl3 fl3Var4 = this.Y;
                    if (fl3Var4 != null) {
                        fl3Var4.setTranslationY(u3() + (-pl.M(36.0f)));
                    }
                } else {
                    k5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                this.actionBar.setDrawBlurBackground(ll3Var3);
                this.H3 = new kk3(this, context2, ll3Var3, context2);
                s5(true, false);
                this.H3.setOpenProgress(f3);
                ll3Var3.addView(this.F0, sye.c(81.0f, -1));
                ll3Var3.addView(this.H3, sye.c(-1.0f, -1));
                this.G0 = new tl3(context2);
                vl3Var = this.L1;
                if (vl3Var != null) {
                    ll3Var3.addView(vl3Var, sye.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && oe2.c(this.b3)) {
                    no2 no2Var = new no2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) qf6.L0(2131751946));
                    spannableStringBuilder2.setSpan(no2Var, 0, 1, 33);
                    b61 b61Var = new b61(context2, this.resourceProvider);
                    this.w0 = b61Var;
                    b61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new jg3(this, new qd[1], b10));
                    l02 l02Var = new l02(getContext());
                    this.x0 = l02Var;
                    l02Var.setupColorKey(wtb.a7);
                    this.x0.setFadeZoneBottom(pl.M(f2) + pl.n);
                    this.x0.setFadeHeightBottom(pl.M(24.0f));
                    ll3Var3.addView(this.x0, sye.g());
                    ll3Var3.addView(this.w0, sye.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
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
                this.glassEngine.a = new xi3(this, (byte) 6);
                View view = this.fragmentView;
                xi3 xi3Var = new xi3(this, (byte) 7);
                WeakHashMap weakHashMap = knc.a;
                cnc.i(view, xi3Var);
                return this.fragmentView;
            }
        } else {
            vl3 vl3Var2 = new vl3(context2);
            this.L1 = vl3Var2;
            byte b13 = 17;
            vl3Var2.setOnAnimatedHeightChangedListener(new bj3(this, b13));
            hm0 a5 = r5.a(this.L1);
            a5.q(h0e.n(this.resourceProvider));
            a5.r(pl.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(pl.M(11.0f), pl.M(21.0f), pl.M(11.0f), pl.M(21.0f));
            this.L1.setBlurredBackground(a5);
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
            yj3 yj3Var = new yj3(this, context2, this, (byte) 0);
            this.H1 = yj3Var;
            this.I1.addView(yj3Var);
            yj3 yj3Var2 = new yj3(this, context2, this, (byte) 1);
            this.J1 = yj3Var2;
            this.K1.addView(yj3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            rm3 rm3Var = new rm3(context2);
            this.O1 = rm3Var;
            rm3Var.setBackground(wtb.L0(false));
            q5();
            y71.d0(new ri3(this, (byte) 0));
            y71.m0(new ca2(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                bq2 bq2Var = new bq2(this.resourceProvider, context2, true);
                this.S1 = bq2Var;
                bq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, qf6.L0(2131751852), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(wtb.L0(false));
                this.S1.setOnClickListener(new wi3(this, b10));
                this.L1.addView(this.S1);
                L2(false);
            }
        }
        f3 = 0.0f;
        gl3Var = this.A0;
        if (gl3Var != null) {
        }
        fl3Var = this.Y;
        if (fl3Var != null) {
        }
        hk3 hk3Var3 = new hk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
        this.F0 = hk3Var3;
        hk3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!F3() ? pl.M(68.0f) : pl.O(16.66f));
        hk3 hk3Var22 = this.F0;
        hk3Var22.m0 = false;
        hk3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            ah7.s1(this.currentAccount).I1();
        }
        ll3Var3.addView(this.actionBar, sye.c(-2.0f, -1));
        if (!this.n2) {
        }
        fl3Var2 = this.Y;
        if (fl3Var2 != null) {
        }
        this.y0 = ll3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        uub.b(this.actionBar, wtb.O8, getResourceProvider(), false);
        uub.a(this.actionBar, wtb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(wtb.Q8), false);
        this.actionBar.P(getThemedColor(wtb.R8), true);
        if (!this.n2) {
            tb tbVar2 = new tb((byte) 12, context2, this);
            this.L0 = tbVar2;
            tbVar2.setForeground(new ColorDrawable(mo2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new wi3(this, (byte) 6));
            this.L0.setVisibility(8);
            ll3Var3.addView(this.L0, sye.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        this.actionBar.setDrawBlurBackground(ll3Var3);
        this.H3 = new kk3(this, context2, ll3Var3, context2);
        s5(true, false);
        this.H3.setOpenProgress(f3);
        ll3Var3.addView(this.F0, sye.c(81.0f, -1));
        ll3Var3.addView(this.H3, sye.c(-1.0f, -1));
        this.G0 = new tl3(context2);
        vl3Var = this.L1;
        if (vl3Var != null) {
        }
        if (this.a3 != 0) {
            no2 no2Var2 = new no2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) qf6.L0(2131751946));
            spannableStringBuilder22.setSpan(no2Var2, 0, 1, 33);
            b61 b61Var2 = new b61(context2, this.resourceProvider);
            this.w0 = b61Var2;
            b61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new jg3(this, new qd[1], b10));
            l02 l02Var2 = new l02(getContext());
            this.x0 = l02Var2;
            l02Var2.setupColorKey(wtb.a7);
            this.x0.setFadeZoneBottom(pl.M(f2) + pl.n);
            this.x0.setFadeHeightBottom(pl.M(24.0f));
            ll3Var3.addView(this.x0, sye.g());
            ll3Var3.addView(this.w0, sye.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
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
        this.glassEngine.a = new xi3(this, (byte) 6);
        View view2 = this.fragmentView;
        xi3 xi3Var2 = new xi3(this, (byte) 7);
        WeakHashMap weakHashMap2 = knc.a;
        cnc.i(view2, xi3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float T1 = pl.T1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(T1);
            this.L1.setScaleY(T1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            w3d.a(getParentActivity(), new tt(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        this.V3.addListener(new qk3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058b, code lost:
    
        if (oe2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        gg7 gg7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        s2a s2aVar;
        s2a s2aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == es7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                rl3[] rl3VarArr = this.f0;
                if (i9 >= rl3VarArr.length) {
                    break;
                }
                rl3 rl3Var = rl3VarArr[i9];
                boolean I42 = I4(rl3Var);
                if (this.B3 && I42) {
                    pl.f3(new ex2(this, rl3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    O4(rl3Var);
                }
                i9++;
            }
            gl3 gl3Var = this.A0;
            if (gl3Var != null && gl3Var.getVisibility() == 0) {
                this.A0.d();
            }
            F5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == es7.t5) {
            G5(0, true);
            rl3[] rl3VarArr2 = this.f0;
            if (rl3VarArr2 != null) {
                for (rl3 rl3Var2 : rl3VarArr2) {
                    if (rl3Var2.getVisibility() == 0 && I4(rl3Var2)) {
                        bj3 bj3Var = this.T3;
                        pl.r(bj3Var);
                        pl.f3(bj3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == es7.T) {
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
                rl3[] rl3VarArr3 = this.f0;
                if (i6 >= rl3VarArr3.length) {
                    return;
                }
                O4(rl3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == es7.d2) {
                gl3 gl3Var2 = this.A0;
                if (gl3Var2 == null || gl3Var2.getVisibility() != 0) {
                    return;
                }
                gl3 gl3Var3 = this.A0;
                int defaultTabId = gl3Var3.getDefaultTabId();
                su suVar = gl3Var3.G;
                ArrayList arrayList2 = gl3Var3.h;
                int i10 = gl3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                wi4 wi4Var = (wi4) arrayList2.get(i10);
                if (wi4Var.d == gl3Var3.K.u(wi4Var.a) || gl3Var3.K.u(wi4Var.a) < 0) {
                    return;
                }
                suVar.m1();
                if (gl3Var3.o0.get(i10) != wi4Var.a(true) || gl3Var3.j0) {
                    gl3Var3.j0 = true;
                    gl3Var3.requestLayout();
                    suVar.setItemAnimator(gl3Var3.u0);
                    q30 q30Var = gl3Var3.J;
                    if (q30Var != null) {
                        q30Var.f();
                    }
                    gl3Var3.N = 0;
                    wi4 e = gl3Var3.e();
                    if (e != null) {
                        e.b(qf6.M0(2131750764, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        gl3Var3.N = ep9.v(24.0f, ((wi4) arrayList2.get(i11)).a(true), gl3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == es7.c5) {
                G5(0, true);
                return;
            }
            if (i == es7.b5) {
                G5(0, true);
                return;
            }
            if (i == es7.l4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        rl3[] rl3VarArr4 = this.f0;
                        if (i12 >= rl3VarArr4.length) {
                            break;
                        }
                        ol3 ol3Var = rl3VarArr4[i12].a;
                        if (ol3Var != null) {
                            for (int i13 = 0; i13 < ol3Var.getChildCount(); i13++) {
                                View childAt = ol3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                gl3 gl3Var4 = this.A0;
                if (gl3Var4 != null) {
                    gl3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == es7.L4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == es7.D4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                gl3 gl3Var5 = this.A0;
                if (gl3Var5 != null && gl3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = ah7.u5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = ah7.u5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(vh3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = ah7.u5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(ygc.h(i2).f(), true);
                return;
            }
            int i18 = es7.H2;
            boolean[] zArr = G4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == es7.Y) {
                G5(0, true);
                return;
            }
            if (i == es7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                ss4 ss4Var = this.u0;
                if (ss4Var != null) {
                    z2 = ss4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (rl3 rl3Var3 : this.f0) {
                    rl3Var3.d.e = false;
                }
                if (z2) {
                    T4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(k63.f);
                    this.e0.addUpdateListener(new ti3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    rl3[] rl3VarArr5 = this.f0;
                    if (i19 >= rl3VarArr5.length) {
                        break;
                    }
                    if (!rl3VarArr5[i19].a() || getMessagesController().D0() > 10) {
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
            if (i != es7.h0) {
                if (i == es7.f0) {
                    G5(0, true);
                    return;
                }
                if (i == es7.I || i == es7.J || i == es7.L) {
                    int i20 = ah7.u5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == es7.n0) {
                    U2();
                    return;
                }
                byte b2 = 15;
                if (i == es7.P0) {
                    zk3 zk3Var = this.D0;
                    if (zk3Var == null || (s2aVar2 = zk3Var.e0) == null || (i5 = s2aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = s2aVar2.t0;
                    pj7.a0(i21).a.b(new ot(i21, i5, (Object) new jn3(s2aVar2), (byte) 6));
                    return;
                }
                if (i == es7.s0) {
                    int i22 = ah7.u5;
                    G5(32768, true);
                    return;
                }
                if (i == es7.S0) {
                    zk3 zk3Var2 = this.D0;
                    if (zk3Var2 == null || (s2aVar = zk3Var2.e0) == null) {
                        return;
                    }
                    s2aVar.f();
                    return;
                }
                if (i == es7.T1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == es7.e5) {
                    w5(true, false);
                    zk3 zk3Var3 = this.D0;
                    if (zk3Var3 != null) {
                        int currentPosition = zk3Var3.getCurrentPosition();
                        zn0 zn0Var = zk3Var3.W;
                        A5(zn0Var != null && zn0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == es7.J2) {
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
                        Runnable mj3Var = new mj3(this, chat, longValue, booleanValue, user, z);
                        j3();
                        if (this.z0[0] == null) {
                            mj3Var.run();
                            return;
                        }
                        if (oe2.c0(chat)) {
                            mj3Var.run();
                            return;
                        }
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(booleanValue ? 1 : 95, longValue, mj3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == es7.d0) {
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
                if (i == es7.N2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == es7.O2) {
                    z3 = true;
                } else if (i != es7.P2) {
                    if (i == es7.Q2) {
                        e5();
                        return;
                    }
                    if (i == es7.s1) {
                        g5();
                        q5();
                        ah7 messagesController = getMessagesController();
                        if (!messagesController.m5 && messagesController.D4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.x3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                tl6 tl6Var = new tl6();
                                bj3 bj3Var2 = new bj3(this, (byte) 14);
                                bj3 bj3Var3 = new bj3(this, b2);
                                boolean z5 = c == 2;
                                tl6Var.G = (byte) 3;
                                tl6Var.a = 12;
                                tl6Var.e0 = bj3Var2;
                                tl6Var.f0 = bj3Var3;
                                tl6Var.h0 = z5;
                                tl6Var.i0 = true;
                                presentFragment(tl6Var);
                                getMessagesController().m5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == es7.M) {
                            ss4 ss4Var2 = this.u0;
                            if (ss4Var2 != null) {
                                ss4Var2.f(true, true);
                            }
                            rl3[] rl3VarArr6 = this.f0;
                            if (rl3VarArr6 != null) {
                                for (rl3 rl3Var4 : rl3VarArr6) {
                                    xj3 xj3Var = rl3Var4.d;
                                    xj3Var.R = false;
                                    xj3Var.e = true;
                                    xj3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == es7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            zk3 zk3Var4 = this.D0;
                            HashMap hashMap = zk3Var4.C0;
                            SparseArray sparseArray = zk3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof uj4) {
                                    ((uj4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < zk3Var4.getChildCount(); i25++) {
                                if (zk3Var4.getChildAt(i25) instanceof uj4) {
                                    ((uj4) zk3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            zk3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                mj4 mj4Var = (mj4) arrayList4.get(i26);
                                u87 u87Var = (u87) hashMap.get(mj4Var);
                                if (u87Var != null) {
                                    long B0 = u87.B0(u87Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (u87Var.f1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(mj4Var);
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
                                zk3Var4.A0.a(hashMap.size(), true);
                                r7 r7Var = zk3Var4.F0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == es7.O4) {
                            if (this.f0 != null) {
                                while (true) {
                                    rl3[] rl3VarArr7 = this.f0;
                                    if (i7 >= rl3VarArr7.length) {
                                        break;
                                    }
                                    am3 am3Var = rl3VarArr7[i7].d.Q;
                                    if (am3Var != null) {
                                        am3Var.a.clear();
                                        am3Var.b.clear();
                                        am3Var.c.clear();
                                        am3Var.d.clear();
                                        pl.r(am3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = l15.h1;
                            return;
                        }
                        if (i == es7.W5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            so5 so5Var = this.parentLayout;
                            if (so5Var == null || so5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == es7.V5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == es7.V4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                db3 db3Var = this.X3;
                                if (!booleanValue3) {
                                    if (db3Var == null || db3Var.getTag() == null) {
                                        return;
                                    }
                                    db3 db3Var2 = this.X3;
                                    db3Var2.animate().setListener(null).cancel();
                                    db3Var2.animate().setListener(new v5(this, db3Var2, (byte) 18)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (db3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    db3 db3Var3 = new db3(context);
                                    LinearLayout i30 = ep9.i(context, 1);
                                    o79 o79Var = new o79(context);
                                    o79Var.f(R.raw.db_migration_placeholder, es7.f2, es7.f2, null);
                                    o79Var.getAnimatedDrawable().G(1);
                                    o79Var.d();
                                    i30.addView(o79Var, sye.r(es7.f2, es7.f2, 1));
                                    TextView textView = new TextView(context);
                                    zt2.q(24.0f, 1, 2131747492, textView, null);
                                    int i31 = wtb.G6;
                                    uub.X(textView, i31, null);
                                    textView.setGravity(1);
                                    TextView m = op8.m(i30, textView, sye.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(pl.M(2.0f), 1.0f);
                                    zt2.q(14.0f, 1, 2131747491, m, null);
                                    uub.X(m, i31, null);
                                    m.setGravity(1);
                                    TextView m2 = op8.m(i30, m, sye.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    zt2.q(14.0f, 1, 2131747490, m2, null);
                                    uub.X(m2, i31, null);
                                    m2.setGravity(1);
                                    i30.addView(m2, sye.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    db3Var3.addView(i30, sye.e(-1, -2, 16));
                                    uub.h(wtb.d6, null, db3Var3);
                                    db3Var3.setOnTouchListener(new cb3());
                                    this.X3 = db3Var3;
                                    db3Var3.setAlpha(0.0f);
                                    ((ll3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == es7.d5) {
                            N2();
                            return;
                        }
                        if (i == es7.p5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == es7.i5) {
                            B5(ygc.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == es7.w5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == es7.C5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                rl3[] rl3VarArr8 = this.f0;
                                if (i8 >= rl3VarArr8.length) {
                                    return;
                                }
                                rl3 rl3Var5 = rl3VarArr8[i8];
                                if (rl3Var5 != null && (((i3 = rl3Var5.s) == 7 || i3 == 8) && (gg7Var = getMessagesController().N[rl3Var5.s - 7]) != null && intValue5 == gg7Var.a)) {
                                    rl3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != es7.P1) {
                                if (i == es7.y5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == es7.a3) {
                                    C5();
                                    return;
                                }
                                if (i == es7.e3) {
                                    q5();
                                    return;
                                }
                                if (i == es7.j5) {
                                    q5();
                                    return;
                                }
                                if (i == es7.z3 || i == es7.B3) {
                                    q5();
                                    return;
                                } else if (i == es7.R3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == es7.S3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i32 = 0;
                            while (true) {
                                rl3[] rl3VarArr9 = this.f0;
                                if (i32 >= rl3VarArr9.length) {
                                    return;
                                }
                                rl3 rl3Var6 = rl3VarArr9[i32];
                                if (rl3Var6.a != null) {
                                    int i33 = 0;
                                    while (true) {
                                        if (i33 < rl3Var6.a.getChildCount()) {
                                            View childAt2 = rl3Var6.a.getChildAt(i33);
                                            if (childAt2 instanceof nh3) {
                                                nh3 nh3Var = (nh3) childAt2;
                                                if (longValue4 == nh3Var.getDialogId()) {
                                                    nh3Var.y();
                                                    break;
                                                }
                                            }
                                            i33++;
                                        }
                                    }
                                }
                                i32++;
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
            int i34 = 0;
            while (true) {
                rl3[] rl3VarArr10 = this.f0;
                if (i34 >= rl3VarArr10.length) {
                    int i35 = ah7.u5;
                    G5(512, true);
                    return;
                }
                if (rl3VarArr10[i34].a() && pl.Q1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    oj7 oj7Var = this.r2;
                    if (booleanValue4) {
                        long j = oj7Var.a;
                        if (longValue5 == j && longValue6 == oj7Var.b) {
                            oj7Var.a = 0L;
                            oj7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j;
                        }
                    } else {
                        oj7Var.a = longValue5;
                        oj7Var.b = longValue6;
                    }
                    this.f0[i34].d.s = longValue5;
                }
                i34++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof vx0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        return this.T0 == 10;
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        vx0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().N0 || !getMessagesController().p3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = ah7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        pl.f3(new qi3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        if (!pl.Q1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.r(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            zk3 zk3Var = this.D0;
            if (zk3Var != null) {
                zk3Var.e0.Q(this.Y1, tLObject);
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

    /* JADX WARN: Removed duplicated region for block: B:86:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0297  */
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
        ui3 ui3Var;
        vi3 vi3Var;
        int i3;
        a8 a8Var;
        stb stbVar;
        int intValue;
        Integer num;
        int i4;
        dy5 K = dy5.K(this, this.l0);
        int i5 = wtb.A8;
        K.V(getThemedColor(i5), getThemedColor(i5));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (oe2.N(this.b3)) {
                K.b(R.drawable.msg_customize, qf6.M0(2131751870, null), new qi3(this, b2), false);
                K.k();
            }
            K.h(new qi3(this, (byte) 11), qf6.M0(2131751869, null), this.b3.collapsed_in_dialogs);
            K.h(new qi3(this, (byte) 12), qf6.M0(2131751868, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-pl.M(64.0f));
            return;
        }
        if (F3()) {
            K.b(R.drawable.msg_customize, qf6.M0(2131754128, null), new qi3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, qf6.M0(2131749022, null), new qi3(this, (byte) 14), false);
            K.c0();
            K.a0(-pl.M(64.0f));
            return;
        }
        stb stbVar2 = this.resourceProvider;
        if (stbVar2 != null ? stbVar2.b() : wtb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743936;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743935;
        }
        K.b(i, qf6.M0(i2, null), new qi3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, qf6.M0(2131751737, null), new qi3(this, b4), false);
        K.b(R.drawable.msg_calls, qf6.M0(2131752569, null), new qi3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, qf6.M0(2131748016, null), new qi3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, qf6.M0(2131745613, null), new qi3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().n4.w0.f) {
            K.b(R.drawable.ic_gram, qf6.M0(2131742828, null), new qi3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = iw6.d0(ygc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i6);
                    i6++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        ui3 ui3Var2 = new ui3(this, tL_attachMenuBot2, launchActivity2, b3);
                        vi3 vi3Var2 = new vi3(this, tL_attachMenuBot2, b3);
                        stb stbVar3 = K.d;
                        if (K.e != null) {
                            int i7 = wtb.F8;
                            b = b4;
                            int i8 = wtb.E8;
                            f = f2;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(pl.M(18.0f), b3, pl.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = qqb.b(str);
                            }
                            Pattern pattern = iw6.U1;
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
                                cmb f3 = nr3.f(tL_attachMenuBotIcon.icon, wtb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.v0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : wtb.v0(i7, stbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                er5 b5 = er5.b(tL_attachMenuBotIcon.icon);
                                i3 = i7;
                                stbVar = stbVar3;
                                ui3Var = ui3Var2;
                                a8Var = a8Var2;
                                vi3Var = vi3Var2;
                                a8Var.k(charSequence, b5, "24_24", f3, tL_attachMenuBot2);
                                bf0 bf0Var = a8Var.h;
                                if (bf0Var != null) {
                                    bf0Var.setLayoutParams(sye.e(24, 24, (qf6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                ui3Var = ui3Var2;
                                vi3Var = vi3Var2;
                                i3 = i7;
                                a8Var = a8Var2;
                                stbVar = stbVar3;
                                a8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.u0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.v0 == null) {
                                a8Var.c(i8, i3);
                                Integer num4 = K.v0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : wtb.v0(i3, stbVar));
                                num = K.w0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.h(0.12f, i8);
                                }
                                a8Var.setOnClickListener(new jg3(K, ui3Var, (byte) 28));
                                a8Var.setOnLongClickListener(new v0(K, vi3Var, (byte) 2));
                                i4 = K.d0;
                                if (i4 <= 0) {
                                    a8Var.setMinimumWidth(pl.M(i4));
                                    K.r(a8Var, sye.o(K.d0, -2));
                                } else {
                                    K.r(a8Var, sye.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = wtb.v0(i8, stbVar);
                            }
                            Integer num5 = K.v0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : wtb.v0(i3, stbVar));
                            Integer num42 = K.v0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : wtb.v0(i3, stbVar));
                            num = K.w0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new jg3(K, ui3Var, (byte) 28));
                            a8Var.setOnLongClickListener(new v0(K, vi3Var, (byte) 2));
                            i4 = K.d0;
                            if (i4 <= 0) {
                            }
                            b4 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            f2 = f;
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
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, qf6.M0(2131745207, null), new qi3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.p0;
        if (a8Var3 != null) {
            uub.X(a8Var3.b, wtb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new jg3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().n3 && !mka.u1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-pl.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        dy5 dy5Var = this.M0;
        if (dy5Var != null) {
            dy5Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.r(true);
        this.s3 = false;
        s5(true, true);
    }

    public final /* synthetic */ void g4() {
        presentFragment(new PrivacySettingsActivity());
        pl.h3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qf6.M0(2131749065, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = pl.U2(qf6.M0(2131749066, null));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    alertDialog$Builder.j(qf6.M0(2131749296, null), new xi3(this, (byte) 5));
                    showDialog(qdVar, new si3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final no5 getBackButtonState() {
        return (F3() || this.H3.f) ? no5.a : no5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? es7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new ti3(this, (byte) 1));
        this.g4.setInterpolator(k63.g);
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
            arrayList.add(new wub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.t8));
        }
        int i2 = this.Y2;
        zk3 zk3Var = this.D0;
        if (i2 == 0) {
            if (zk3Var != null) {
                arrayList.add(new wub(zk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
            }
            arrayList.add(new wub(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{wtb.s1}, (vub) null, !this.X ? wtb.A8 : wtb.Xl));
            arrayList.add(new wub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C8));
            arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D8));
        } else {
            if (zk3Var != null) {
                arrayList.add(new wub(zk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
            }
            arrayList.add(new wub(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{wtb.s1}, (vub) null, !this.X ? wtb.P8 : wtb.Xl));
            arrayList.add(new wub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q8));
            arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.R8));
        }
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = wtb.y8;
        arrayList.add(new wub(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.B()) {
                arrayList.add(new wub(this.A0, 0, new Class[]{aj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (vub) null, wtb.K8));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{yi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.I8));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{yi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.J8));
                arrayList.add(new wub(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.L8));
            } else {
                arrayList.add(new wub(this.A0, 0, new Class[]{aj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (vub) null, wtb.xi));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{yi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.wi));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{yi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.vi));
            }
        }
        byte b = 6;
        arrayList.addAll(u5f.a(new s10(this, b), wtb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                zk3 zk3Var2 = this.D0;
                if (zk3Var2 != null) {
                    view = zk3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new wub(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
                        arrayList.add(new wub(view2, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
                        int i5 = i95.h;
                        arrayList.add(new wub(view2, 4, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                rl3[] rl3VarArr = this.f0;
                if (rl3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < rl3VarArr.length ? rl3VarArr[i4].a : null;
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
                rl3[] rl3VarArr2 = this.f0;
                if (i6 >= rl3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    ol3 ol3Var = rl3VarArr2[i6].a;
                    int i7 = wtb.d6;
                    arrayList.add(new wub(ol3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
                    i = i7;
                } else {
                    ol3 ol3Var2 = rl3VarArr2[i6].a;
                    int i8 = wtb.d6;
                    arrayList.add(new wub(ol3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
                    i = i8;
                }
                boolean z = mka.a;
                int i9 = wtb.q6;
                arrayList.add(new wub(this.f0[i6].a, 0, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i9));
                arrayList.add(new wub(this.f0[i6].a, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, i9));
                arrayList.add(new wub(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new wub((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new wub(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.wj));
            i10++;
        }
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.o5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.q7));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.p5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.q5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.r5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.J5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.t5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.u5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.v5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.w5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.z5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.I5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.A5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.B5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.K5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.M5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.N5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.O5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.P5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.R5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.S5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.U5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.V5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.zj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Aj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ej));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Fj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Gj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Hj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ij));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Jj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Kj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Lj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Kh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Lh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ph));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Qh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Sh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Th));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Uh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ai));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.bi));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Xh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Yh));
        mk4 mk4Var = this.c0;
        if (mk4Var != null) {
            arrayList.addAll(mk4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        qs3 qs3Var = this.i0;
        if (qs3Var != null) {
            qs3Var.updateColors();
            this.i0.invalidate();
        }
        zk3 zk3Var3 = this.D0;
        if (zk3Var3 != null) {
            m2a m2aVar = zk3Var3.c0;
            SparseArray sparseArray = zk3Var3.h;
            s1a s1aVar = zk3Var3.b0;
            for (int i11 = 0; i11 < s1aVar.getChildCount(); i11++) {
                View childAt = s1aVar.getChildAt(i11);
                if ((childAt instanceof m09) || (childAt instanceof nh3) || (childAt instanceof si5)) {
                    arrayList.add(new wub(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
                }
            }
            for (int i12 = 0; i12 < zk3Var3.getChildCount(); i12++) {
                if (zk3Var3.getChildAt(i12) instanceof uj4) {
                    arrayList.addAll(((uj4) zk3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof uj4) {
                    arrayList.addAll(((uj4) view3).getThemeDescriptions());
                }
            }
            uj4 uj4Var = zk3Var3.P0;
            if (uj4Var != null) {
                arrayList.addAll(uj4Var.getThemeDescriptions());
            }
            arrayList.add(new wub(m2aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
            arrayList.add(new wub(m2aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
            arrayList.addAll(u5f.a(new s10(zk3Var3, (byte) 17), wtb.y8));
        }
        rm3 rm3Var = this.O1;
        byte b2 = 18;
        if (rm3Var != null) {
            arrayList.addAll(u5f.a(new s10(new cf3(rm3Var, (byte) 4), b2), wtb.d6, wtb.G6, wtb.y6));
        }
        xec xecVar = this.P1;
        if (xecVar != null) {
            arrayList.addAll(u5f.a(new s10(new cf3(xecVar, (byte) 5), b2), wtb.d6, wtb.G6, wtb.y6, wtb.I6, wtb.q7));
        }
        l9 l9Var = this.N1;
        if (l9Var != null) {
            arrayList.addAll(u5f.a(new s10(new cf3(l9Var, b), b2), wtb.d6, wtb.G6, wtb.y6, wtb.I6, wtb.q7));
        }
        return arrayList;
    }

    public final void h3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 t = this.actionBar.t(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new ee0(true));
            uub.s(this.i1, wtb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = wtb.z8;
            uub.R(imageView2, wtb.f0(getThemedColor(i), 1, -1), null, uub.M(i), getResourceProvider());
            this.i1.setOnClickListener(new wi3(this, b));
            t.addView(this.i1, sye.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(pl.o());
        this.j1.setTextColor(getThemedColor(wtb.y8));
        t.addView(this.j1, sye.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new e12((byte) 5));
        this.m1 = t.g(100, R.drawable.msg_pin, pl.M(48.0f));
        this.n1 = t.g(es7.o1, R.drawable.msg_mute, pl.M(48.0f));
        this.o1 = t.g(es7.r1, R.drawable.msg_archive, pl.M(48.0f));
        this.l1 = t.h(es7.m1, R.drawable.msg_delete, pl.M(48.0f), qf6.M0(2131751555, null));
        r7 h = t.h(0, R.drawable.ic_ab_other, pl.M(48.0f), qf6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), sye.o(5, -1));
        this.s1 = h.e(es7.p1, R.drawable.msg_archive, qf6.M0(2131754157, null));
        this.p1 = h.e(es7.s1, R.drawable.msg_pin, qf6.M0(2131751410, null));
        this.q1 = h.e(es7.t1, R.drawable.msg_addfolder, qf6.M0(2131750769, null));
        this.r1 = h.e(es7.u1, R.drawable.msg_removefolder, qf6.M0(2131750667, null));
        this.u1 = h.e(101, R.drawable.msg_markread, qf6.M0(2131748424, null));
        this.t1 = h.e(es7.n1, R.drawable.msg_clear, qf6.M0(2131752046, null));
        this.v1 = h.e(es7.q1, R.drawable.msg_block, qf6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new aj3(this, b2));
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
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        rl3[] rl3VarArr;
        float max;
        gl3 gl3Var;
        ee0 ee0Var;
        A2(j, view);
        boolean B = this.actionBar.B();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!B) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof g67)) {
                    this.actionBar.setBackButtonDrawable(new ee0(false));
                }
            } else {
                h3(null);
            }
            pl.v1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(wtb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.B() && !this.actionBar.C(null))) {
                o3 = getMessagesController().W0(this.Y2);
            } else if (K3(this.f0[0])) {
                gg7 s3 = s3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && s3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (vh3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = a1.user_id;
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
                            rl3[] rl3VarArr2 = this.f0;
                            if (i5 >= rl3VarArr2.length) {
                                break;
                            }
                            rl3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = ah7.u5;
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
                        pl.y(view2);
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
                    rl3VarArr = this.f0;
                    if (i2 < rl3VarArr.length) {
                        break;
                    }
                    rl3 rl3Var = rl3VarArr[i2];
                    if (rl3Var != null) {
                        rl3Var.a.M0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, pl.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new fj3(this, max, (byte) 0));
                this.x3.addListener(new tk3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(k63.f);
                this.x3.setDuration(200L);
                this.x3.start();
                gl3Var = this.A0;
                if (gl3Var != null) {
                    gl3Var.c(wtb.xi, wtb.wi, wtb.vi, wtb.yi, wtb.w8);
                }
                ee0Var = this.g1;
                if (ee0Var != null) {
                    ee0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = o3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!H3(dialog2)) {
                        if (!getMessagesController().G2(dialog2.id, false)) {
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
                rl3VarArr = this.f0;
                if (i2 < rl3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, pl.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new fj3(this, max, (byte) 0));
            this.x3.addListener(new tk3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(k63.f);
            this.x3.setDuration(200L);
            this.x3.start();
            gl3Var = this.A0;
            if (gl3Var != null) {
            }
            ee0Var = this.g1;
            if (ee0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            A3(true);
            return;
        }
        p5(false);
        this.j1.a(arrayList.size(), z);
    }

    public final void i3() {
        zk3 zk3Var = this.D0;
        if ((zk3Var != null && zk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        zk3 zk3Var2 = new zk3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new vu2(this));
        this.D0 = zk3Var2;
        this.glassEngine.c(zk3Var2);
        ((ll3) this.fragmentView).addView(this.D0, this.C0);
        zk3 zk3Var3 = this.D0;
        zk3Var3.e0.V = new bl3(this);
        zk3Var3.l0.setOnItemClickListener(new xi3(this, b3));
        this.D0.q0.setOnItemClickListener(new xi3(this, b));
        this.D0.x0.setOnItemClickListener(new yi3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new xi3(this, b2));
        this.D0.b0.setOnItemClickListener(new xi3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new uj3(this));
        this.D0.setFilteredSearchViewDelegate(new xi3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        pl.C3(i, view, null);
        wx0.E.a();
        String r = j >= 0 ? mhc.r(ah7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? c41.b0(this).Q(R.raw.star_premium_2, 36, pl.U2(qf6.a0(null, null, 2131743398, r))) : c41.b0(this).K(R.raw.star_premium_2, pl.U2(qf6.a0(null, null, 2131743398, r)), qf6.M0(2131743397, null), new bj3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        kk3 kk3Var;
        return (this.l2 || (kk3Var = this.H3) == null || kk3Var.getFragment() == null) ? mo2.h(getThemedColor(wtb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // fn6
    public final c35 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new uk3(this, parentActivity);
            FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            ll3 ll3Var = (ll3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            ll3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void j4() {
        ah7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            rl3[] rl3VarArr = this.f0;
            if (i >= rl3VarArr.length) {
                return;
            }
            if (z) {
                rl3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void k3(final long j, final long j2, boolean z, final r5c r5cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (K2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (vh3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (!X1.mutual_contact) {
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = X1;
                    chat = null;
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                    if (!oe2.N(M03) || !oe2.w(1, M03)) {
                        UndoView w32 = w3();
                        if (w32 != null) {
                            w32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = M03;
                    user = null;
                }
                qd qdVar = new qd(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new pj3(this, qdVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    qdVar.q(300L);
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
                    arrayList.add(oj7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, r5cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable lg2Var = new lg2((Object) this, j, (Object) new l40((Object) this, j, j2, (Object) r5cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().M0(Long.valueOf(-j)), lg2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = qf6.a0(null, null, 2131754059, mhc.k(X12, true), mhc.k(X13, true));
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = a0;
                qdVar2.U = TextUtils.concat(pl.U2(qf6.a0(null, null, 2131754060, mhc.k(X12, true), mhc.k(X13, true))));
                alertDialog$Builder.j(qf6.a0("Send", null, 2131745352, new Object[0]), new ev2(lg2Var, (byte) 23));
                alertDialog$Builder.g(qf6.a0("Cancel", null, 2131752562, new Object[0]), new dx9((byte) 26));
                showDialog(qdVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (vh3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = qf6.M0(2131745308, null);
                    b0 = qf6.b0(this.h2, mhc.r(X14));
                    M02 = qf6.M0(2131745352, null);
                } else if (!vh3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().j4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = qf6.M0(2131754359, null);
                        b0 = qf6.b0(this.j2, str);
                        M02 = qf6.M0(2131754479, null);
                    } else {
                        M0 = qf6.M0(2131745308, null);
                        b0 = qf6.b0(this.i2, str);
                        M02 = qf6.M0(2131745352, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = qf6.M0(2131745308, null);
                    b0 = qf6.b0(this.i2, qf6.M0(2131745613, null));
                    M02 = qf6.M0(2131745352, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = qf6.M0(2131745308, null);
                    b0 = qf6.b0(this.h2, mhc.r(X15));
                    M02 = qf6.M0(2131745352, null);
                }
                qd qdVar3 = alertDialog$Builder2.a;
                qdVar3.S = M0;
                qdVar3.U = pl.U2(b0);
                alertDialog$Builder2.j(M02, new nd() { // from class: qj3
                    @Override // nd
                    public final void n(qd qdVar4, int i2) {
                        sl3.this.k3(j, j2, false, r5cVar);
                    }
                });
                alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                if (showDialog(qdVar3) == null) {
                    qdVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        ah7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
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
        zk3 zk3Var;
        boolean z6;
        voc vocVar;
        TLRPC.Chat chat;
        kk3 kk3Var;
        zk3 zk3Var2;
        zk3 zk3Var3;
        float f;
        hk3 hk3Var;
        zk3 zk3Var4;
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
                    zk3Var = this.D0;
                    if (zk3Var != null) {
                        zk3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    vocVar = this.b0;
                    if (vocVar != null && zk3Var != null && !z5 && this.a3 == 0) {
                        voc k = zk3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, sye.e(-1, -1, es7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        pl.D2(vocVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        c3(false);
                        this.D0.setKeyboardHeight(((ll3) this.fragmentView).getKeyboardHeight());
                        zk3 zk3Var5 = this.D0;
                        zk3Var5.D0.clear();
                        zk3Var5.K();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        kk4 kk4Var = new kk4(R.drawable.search_users_filled, 4, vh3.t(chat));
                        kk4Var.f = this.b3;
                        B2(kk4Var);
                    } else if (this.Y2 != 0 && ((kk3Var = this.H3) == null || !kk3Var.c())) {
                        B2(new kk4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            zk3Var = this.D0;
            if (zk3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            vocVar = this.b0;
            if (vocVar != null) {
            }
            if (this.a0 != null) {
                pl.D2(vocVar);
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
        if (z7 && (zk3Var4 = this.D0) != null && zk3Var4.e0.M()) {
            pl.i3(getParentActivity(), this.classGuid);
        } else {
            pl.X2(getParentActivity(), this.classGuid);
        }
        if (!z && (hk3Var = this.F0) != null && this.H0) {
            hk3Var.setVisibility(0);
        }
        Object[] objArr = mka.o() == 0 || !hc6.e(32768);
        if (z7) {
            if (z) {
                zk3 zk3Var6 = this.D0;
                if (zk3Var6 != null) {
                    zk3Var6.setVisibility(0);
                    zk3 zk3Var7 = this.D0;
                    zk3Var7.setPosition(0);
                    if (zk3Var7.e0.b() > 0) {
                        zk3Var7.f0.g1(0, 0);
                    }
                    w86 w86Var = zk3Var7.k0;
                    if (w86Var != null) {
                        w86Var.g1(0, 0);
                    }
                    w86 w86Var2 = zk3Var7.p0;
                    if (w86Var2 != null) {
                        w86Var2.g1(0, 0);
                    }
                    w86 w86Var3 = zk3Var7.w0;
                    if (w86Var3 != null) {
                        w86Var3.g1(0, 0);
                    }
                    zk3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                voc vocVar2 = this.b0;
                if (vocVar2 != null) {
                    vocVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            zk3 zk3Var8 = this.D0;
            if (zk3Var8 != null) {
                uub.h(wtb.d6, getResourceProvider(), zk3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            rl3 rl3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(rl3Var, (Property<rl3, Float>) property, z ? 0.0f : 1.0f));
            rl3[] rl3VarArr = this.f0;
            if (objArr == true) {
                rl3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(rl3VarArr[0], (Property<rl3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<rl3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            kk3 kk3Var2 = this.H3;
            if (kk3Var2 != null) {
                kk3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<kk3, Float>) property, z ? 0.0f : 1.0f));
            }
            zk3 zk3Var9 = this.D0;
            if (zk3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(zk3Var9, (Property<zk3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = pl.M(81.0f) + this.O + pl.M(48.0f);
                    zk3 zk3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(zk3Var10, this.J3, f, M));
                }
                zk3 zk3Var11 = this.D0;
                if (objArr == true) {
                    zk3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(zk3Var11, (Property<zk3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<zk3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                w5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new ti3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(k63.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new qk3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            U4(false, true);
            rl3[] rl3VarArr2 = this.f0;
            if (z) {
                rl3VarArr2[0].a.h1();
            } else {
                ol3 ol3Var = rl3VarArr2[0].a;
                if (ol3Var.h1) {
                    ol3Var.h1 = false;
                    ol3Var.O0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            rl3[] rl3VarArr3 = this.f0;
            if (objArr == true) {
                rl3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                rl3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            zk3 zk3Var12 = this.D0;
            if (zk3Var12 != null) {
                zk3Var12.setAlpha(z ? 1.0f : 0.0f);
                zk3 zk3Var13 = this.D0;
                if (objArr == true) {
                    zk3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    zk3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            fl3 fl3Var = this.Y;
            if (fl3Var != null) {
                fl3Var.setTranslationY(u3() + (z ? -pl.M(36.0f) : 0));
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
        if (i2 >= 0 && (zk3Var3 = this.D0) != null) {
            zk3Var3.setPosition(zk3Var3.M(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (zk3Var2 = this.D0) != null) {
            zk3Var2.setPosition((zk3Var2.t0 ? 1 : 0) + 5);
            A5(true);
        }
        b3();
        q5();
    }

    public final void l3(Canvas canvas, int i) {
        so5 so5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (so5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) so5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ah7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || mka.v) {
            return;
        }
        if (!this.L || this.F0.g()) {
            o6a[] o6aVarArr = new o6a[1];
            TLRPC.User f = ygc.h(ygc.t0).f();
            ura titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = pl.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - pl.M(16.0f);
                i = pl.M(4.0f) + (rect.centerX() - pl.M(16.0f));
                mn mnVar = this.G3;
                if (mnVar != null) {
                    mnVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            lk3 lk3Var = new lk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), o6aVarArr);
            if (f != null && vh3.g(f.emoji_status) > 0) {
                lk3Var.setExpireDateHint(vh3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                lk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                lk3Var.setSelected(drawable2 instanceof em ? Long.valueOf(((em) drawable2).h()) : null);
            }
            lk3Var.setSaveState(1);
            lk3Var.y(this.F3, titleTextView);
            mk3 mk3Var = new mk3(this, lk3Var);
            this.N0 = mk3Var;
            o6aVarArr[0] = mk3Var;
            mk3Var.showAsDropDown(this.actionBar, pl.M(16.0f), i2, 48);
            o6aVarArr[0].a();
        }
    }

    public final void m3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            rl3[] rl3VarArr = this.f0;
            if (i >= rl3VarArr.length) {
                return;
            }
            int childCount = rl3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof nh3) {
                        nh3 nh3Var = (nh3) childAt;
                        if (nh3Var.getDialogId() == j) {
                            nh3Var.e0(z, true);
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
        ah7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
    /* JADX WARN: Type inference failed for: r13v0, types: [org.telegram.ui.ActionBar.e, sl3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = oe2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = qf6.a0(null, null, 2131754059, chat.title, mhc.k(X1, true));
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = a02;
        SpannableStringBuilder U2 = pl.U2(qf6.a0(null, null, 2131754060, chat.title, mhc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = qf6.a0(null, null, 2131754062, mhc.k(X1, true), chat.title);
        } else {
            String k = mhc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = ih9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                x07.q(1, V ? qf6.M0(2131751281, null) : qf6.M0(2131751280, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                x07.q(1, qf6.M0(2131751269, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                x07.q(1, qf6.M0(2131751276, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                x07.q(1, qf6.M0(V ? 2131751278 : 2131751273, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                x07.q(1, qf6.M0(2131751285, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                x07.q(1, qf6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                x07.q(1, qf6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                x07.q(1, qf6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                x07.q(1, qf6.M0(2131751260, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                x07.q(1, qf6.M0(2131744541, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                x07.q(1, qf6.M0(2131748435, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((jh9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((jh9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = qf6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", pl.U2(a0));
        qdVar.U = TextUtils.concat(U2, charSequence);
        alertDialog$Builder.j(qf6.a0("Send", null, 2131745352, new Object[0]), new be(runnable, (byte) 7));
        alertDialog$Builder.g(qf6.a0("Cancel", null, 2131752562, new Object[0]), new be(runnable2, (byte) 8));
        showDialog(qdVar);
    }

    public final void n4(mk0 mk0Var) {
        ArrayList arrayList = mk0Var.c;
        if (arrayList.size() != 1) {
            l05.a1(false, mk0Var);
            return;
        }
        i15 i15Var = new i15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        i15Var.V0(true);
        showDialog(i15Var);
    }

    public final void n5(boolean z) {
        rl3[] rl3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            rl3VarArr = this.f0;
            if (i2 >= rl3VarArr.length) {
                break;
            }
            rl3VarArr[i2].a.G0();
            i2++;
        }
        char c = (!z || rl3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = rl3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        gg7 gg7Var = (gg7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = gg7Var.d();
        rl3[] rl3VarArr2 = this.f0;
        if (d) {
            rl3 rl3Var = rl3VarArr2[c];
            rl3Var.s = this.T0;
            ol3 ol3Var = rl3Var.a;
            int i4 = ol3.C3;
            ol3Var.K1();
        } else {
            if (rl3VarArr2[c ^ 1].s == 7) {
                rl3VarArr2[c].s = 8;
            } else {
                rl3VarArr2[c].s = 7;
            }
            rl3VarArr2[c].a.setScrollEnabled(true);
            ah7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            gg7[] gg7VarArr = messagesController.N;
            gg7 gg7Var2 = gg7VarArr[c2];
            if (gg7Var2 != gg7Var) {
                gg7VarArr[c2] = gg7Var;
                int i5 = c2 ^ 1;
                if (gg7VarArr[i5] == gg7Var) {
                    gg7VarArr[i5] = null;
                }
                if (gg7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (gg7Var2 != null) {
                    gg7Var2.k.clear();
                    gg7Var2.l.clear();
                }
            }
        }
        rl3[] rl3VarArr3 = this.f0;
        if (rl3VarArr3.length > 1) {
            rl3VarArr3[1].F = gg7Var.p;
        }
        rl3 rl3Var2 = rl3VarArr3[c];
        xj3 xj3Var = rl3Var2.d;
        xj3Var.h = rl3Var2.s;
        xj3Var.f();
        rl3 rl3Var3 = this.f0[c];
        tj3 tj3Var = rl3Var3.c;
        if (rl3Var3.s == 0 && y3() && this.f0[c].w == 2) {
            i = 1;
        }
        tj3Var.g1(i, (int) this.O);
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
        ah7 s1 = ah7.s1(k5.a(i).a);
        bm6 bm6Var = s1.T;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && E3()) ? s1.s4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new nl3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new nl3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && oe2.U(i, -dialog.id)) || (this.x2 && (oe2.m0(i, -dialog.id) || !oe2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new nl3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return s1.E;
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
            gg7 gg7Var = s1.N[i2 != 7 ? 1 : 0];
            return gg7Var == null ? s1.W0(i3) : this.T0 == 3 ? gg7Var.l : gg7Var.k;
        }
        if (i2 == 9) {
            return s1.L;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User X1 = s1.X1(Long.valueOf(this.I));
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = s1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (A4(getMessagesController().X1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !bm6Var.d(user.id) && A4(user)) {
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
                    ConcurrentHashMap concurrentHashMap2 = s1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (z4(getMessagesController().M0(Long.valueOf(-dialog3.id)), X1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !bm6Var.d(-chat.id) && z4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (oe2.T(chat)) {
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
                TLRPC.User X12 = s1.X1(Long.valueOf(dialog4.id));
                if (X12 != null && !mhc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (mhc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (mhc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!mhc.C(X12.id) && !ah7.K2(X12)) {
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
                TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog5.id));
                if (M0 != null && !oe2.V(M0)) {
                    if (r9) {
                        if (oe2.n0(M0)) {
                            this.Z3.add(dialog5);
                        }
                    } else if (s1.x(dialog5)) {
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
                TLRPC.Chat M02 = s1.M0(Long.valueOf(-dialog6.id));
                if (M02 != null && !oe2.V(M02)) {
                    if (r9) {
                        if (oe2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!oe2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && oe2.n0(M02)) {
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
                TLRPC.Chat M03 = s1.M0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (M03 instanceof TLRPC.TL_channel) {
                        this.Z3.add(dialog7);
                    }
                } else if (s1.x(dialog7)) {
                    this.Z3.add(dialog7);
                }
            }
        }
        ah7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.v4);
        }
        return this.Z3;
    }

    public final void o4() {
        ok0 a = ok0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        mk0 mk0Var = a.c;
        if (mk0Var != null && !set.contains(mk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ah7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            es7.f(i).k(es7.j5, new Object[0]);
        }
        ah7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        u31 G = c41.b0(this).G(R.raw.gift, 4, qf6.M0(2131753315, null));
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
        p1a p1aVar = this.a0;
        float measuredHeight = (p1aVar == null || p1aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? pl.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + en4.z(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        fl3 fl3Var = this.Y;
        float M2 = pl.M(4.0f) * ((fl3Var == null || fl3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        gl3 gl3Var = this.A0;
        if (gl3Var != null) {
            gl3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + pl.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        vl3 vl3Var = this.L1;
        if (vl3Var != null) {
            vl3Var.setTranslationY(pl.T1(f3 - M2, (-pl.M(3.0f)) - (this.b0 == null ? pl.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        ul3 ul3Var = this.M1;
        if (ul3Var != null) {
            ul3Var.setTranslationY(f10 - M2);
            float W1 = pl.W1(Math.min(f6, f4), pl.M(7.0f), pl.M(50.0f));
            ul3 ul3Var2 = this.M1;
            float min = Math.min(pl.M(40.0f), (f7 + f5) - W1);
            Matrix matrix = ul3Var2.b;
            if (ul3Var2.e != W1 || ul3Var2.f != min) {
                ul3Var2.e = W1;
                ul3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, W1);
                LinearGradient linearGradient = ul3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                ul3Var2.invalidate();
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
            dy5 dy5Var = this.M0;
            if (dy5Var == null) {
                gl3 gl3Var = this.A0;
                if (gl3Var == null || !gl3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.B()) {
                        if (!this.b.f) {
                            gl3 gl3Var2 = this.A0;
                            if (gl3Var2 != null && gl3Var2.getVisibility() == 0 && !this.j3) {
                                gl3 gl3Var3 = this.A0;
                                if (!gl3Var3.Q && !this.o3) {
                                    ArrayList arrayList = gl3Var3.h;
                                    if (!arrayList.isEmpty() && gl3Var3.M != ((wi4) arrayList.get(0)).a) {
                                        if (z) {
                                            gl3 gl3Var4 = this.A0;
                                            ArrayList arrayList2 = gl3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                gl3Var4.i((wi4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            ak3 ak3Var = this.D1;
                            if (ak3Var == null || !ak3Var.T0()) {
                                hk3 hk3Var = this.F0;
                                if (hk3Var.P != 0 || hk3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                hk3Var.h.C0(0);
                                return false;
                            }
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        zk3 zk3Var = this.D0;
                        if (zk3Var != null && zk3Var.getVisibility() == 0) {
                            this.D0.Q(false);
                        }
                        A3(true);
                        return false;
                    }
                } else if (z) {
                    gl3Var.setIsEditing(false);
                    d5(false);
                    return false;
                }
            } else if (z) {
                dy5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            zk3 zk3Var2 = this.D0;
            if (zk3Var2 != null) {
                zk3Var2.R();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        tb tbVar;
        gl3 gl3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                zk3 zk3Var = this.D0;
                if (zk3Var != null) {
                    zk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (gl3Var = this.A0) != null && gl3Var.getVisibility() == 0 && this.r.f) {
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
        gk5 gk5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = ah7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ah7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (gk5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            gk5Var.w();
        }
        pl.f3(new bj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dy5 dy5Var = this.M0;
        if (dy5Var != null) {
            dy5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        qd qdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (qdVar = this.V1) != null && dialog == qdVar && getParentActivity() != null) {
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
                this.b3 = getMessagesController().M0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().N0(this.a3);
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
            this.W1 = ah7.f1().getBoolean("askAboutContacts", true);
            mka.t();
        }
        es7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new hea(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.d(es7.l4);
            if (!this.n2) {
                this.L3.d(es7.L4);
                this.L3.d(es7.D4);
                this.L3.b(es7.Q2);
                this.L3.b(es7.d2);
            }
            hea heaVar = this.L3;
            heaVar.b(es7.r);
            heaVar.b(es7.N2);
            heaVar.b(es7.O2);
            heaVar.b(es7.P2);
            heaVar.b(2);
            heaVar.b(es7.Y);
            heaVar.b(es7.N);
            heaVar.b(es7.H2);
            heaVar.b(es7.h0);
            heaVar.b(es7.f0);
            heaVar.b(es7.I);
            heaVar.b(es7.J);
            heaVar.b(es7.L);
            heaVar.b(es7.P0);
            heaVar.b(es7.s0);
            heaVar.b(es7.t5);
            heaVar.b(es7.S0);
            heaVar.b(es7.T1);
            heaVar.b(es7.e5);
            heaVar.b(es7.J2);
            heaVar.b(es7.d0);
            heaVar.b(es7.s1);
            heaVar.b(es7.b5);
            heaVar.b(es7.c5);
            heaVar.b(es7.M);
            heaVar.b(es7.p5);
            heaVar.b(es7.i5);
            this.L3.d(es7.n0);
        }
        hea heaVar2 = this.L3;
        heaVar2.b(es7.v);
        heaVar2.b(es7.V4);
        heaVar2.b(es7.d5);
        heaVar2.b(es7.T);
        heaVar2.b(es7.O4);
        heaVar2.b(es7.w5);
        heaVar2.b(es7.y5);
        heaVar2.b(es7.a3);
        heaVar2.b(es7.e3);
        heaVar2.b(es7.j5);
        heaVar2.b(es7.z3);
        heaVar2.b(es7.B3);
        heaVar2.b(es7.V5);
        heaVar2.b(es7.W5);
        heaVar2.b(es7.R3);
        heaVar2.b(es7.S3);
        if (this.T0 == 0) {
            this.L3.b(es7.C5);
            this.L3.b(es7.P1);
        }
        x4(getAccountInstance());
        xbb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new bbb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            db3 db3Var = this.X3;
            if (db3Var.getParent() != null) {
                ((ViewGroup) db3Var.getParent()).removeView(db3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            xbb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            xy9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        ok0 a = ok0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = e21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new gf(a, (byte) 3));
            }
        }
        this.o4 = this.X ? pl.M(72.0f) : 0;
        this.p4 = this.X ? pl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        pl.r(this.T3);
        pl.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        hea heaVar = this.L3;
        if (heaVar != null) {
            heaVar.a();
            this.L3 = null;
        }
        ak3 ak3Var = this.D1;
        if (ak3Var != null) {
            ak3Var.f1();
        }
        hka hkaVar = this.I2;
        if (hkaVar != null) {
            hkaVar.j();
        }
        vi3 vi3Var = this.J2;
        if (vi3Var != null) {
            pl.r(vi3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = l15.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ak3 ak3Var = this.D1;
            int i = 0;
            if (ak3Var == null || !ak3Var.T0()) {
                while (true) {
                    rl3[] rl3VarArr = this.f0;
                    if (i >= rl3VarArr.length) {
                        break;
                    }
                    rl3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    u31 u31Var = this.q3;
                    if (u31Var != null) {
                        u31Var.l();
                    }
                }
                zk3 zk3Var = this.D0;
                if (zk3Var != null) {
                    zk3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                rl3[] rl3VarArr2 = this.f0;
                if (i >= rl3VarArr2.length) {
                    break;
                }
                rl3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                u31 u31Var2 = this.q3;
                if (u31Var2 != null) {
                    u31Var2.l();
                }
            }
            zk3 zk3Var2 = this.D0;
            if (zk3Var2 != null) {
                zk3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pl.r(this.Q3);
        this.P3.y();
        u31 u31Var = this.T;
        if (u31Var != null) {
            u31Var.b();
            this.T = null;
        }
        kk3 kk3Var = this.H3;
        if (kk3Var != null) {
            kk3Var.r = true;
            rk3 rk3Var = kk3Var.a;
            if (rk3Var != null) {
                rk3Var.onPause();
            }
        }
        dy5 dy5Var = this.M0;
        if (dy5Var != null) {
            dy5Var.v();
        }
        ak3 ak3Var = this.D1;
        if (ak3Var != null) {
            ak3Var.h1();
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
            rl3[] rl3VarArr = this.f0;
            if (i >= rl3VarArr.length) {
                return;
            }
            rl3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yb0 yb0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (yb0Var = FilesMigrationService.e) == null) {
                    return;
                }
                yb0Var.y0();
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
                            fu7.n(this.currentAccount).Y();
                            break;
                        } else {
                            ot7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            dr5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            pl.e3(new bj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = ah7.f1().edit();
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
        sl3 sl3Var;
        rl3 rl3Var;
        xj3 xj3Var;
        s2a s2aVar;
        tb tbVar;
        super.onResume();
        w4();
        hk3 hk3Var = this.F0;
        if (hk3Var != null) {
            ArrayList arrayList = hk3Var.y;
            xbb xbbVar = hk3Var.s;
            xbbVar.k(xbbVar.g);
            xbbVar.k(xbbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = xbbVar.x(((li3) arrayList.get(i)).c);
                if (x != null) {
                    xbbVar.Z(x);
                }
            }
        }
        kk3 kk3Var = this.H3;
        if (kk3Var != null) {
            kk3Var.r = false;
            rk3 rk3Var = kk3Var.a;
            if (rk3Var != null) {
                rk3Var.onResume();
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
                rl3[] rl3VarArr = this.f0;
                if (i2 >= rl3VarArr.length) {
                    break;
                }
                rl3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    rl3[] rl3VarArr2 = this.f0;
                    if (i3 >= rl3VarArr2.length) {
                        break;
                    }
                    rl3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        ak3 ak3Var = this.D1;
        if (ak3Var != null) {
            ak3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        zk3 zk3Var = this.D0;
        if (zk3Var != null && (s2aVar = zk3Var.e0) != null) {
            s2aVar.f();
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
                boolean z3 = (i4 <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                sl3Var = this;
                tw2 tw2Var = new tw2(sl3Var, z4, z2, z3, parentActivity);
                if (sl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                pl.f3(tw2Var, j);
            } else {
                sl3Var = this;
            }
        } else {
            sl3Var = this;
            if (!sl3Var.n2 && sl3Var.Y2 == 0 && sl3Var.a3 == 0 && caf.b() && !caf.a()) {
                if (sl3Var.getParentActivity() == null) {
                    return;
                }
                if (!ah7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl3Var.getParentActivity());
                    int i5 = wtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, sl3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, sl3Var.getResourceProvider());
                    String M0 = qf6.M0(2131747012, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    alertDialog$Builder.j(qf6.M0(2131747014, null), new xi3(sl3Var, b));
                    alertDialog$Builder.g(qf6.M0(2131751729, null), new dc3((byte) 17));
                    sl3Var.showDialog(qdVar);
                }
            } else if (sl3Var.Y2 == 0 && sl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (sl3Var.getParentActivity() == null) {
                    return;
                }
                if (!ah7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sl3Var.getParentActivity());
                    int i6 = wtb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, sl3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, sl3Var.getResourceProvider());
                    String M02 = qf6.M0(2131747028, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.U = M02;
                    alertDialog$Builder2.j(qf6.M0(2131747014, null), new xi3(sl3Var, b2));
                    alertDialog$Builder2.g(qf6.M0(2131751729, null), new dc3((byte) 18));
                    sl3Var.showDialog(qdVar2);
                }
            }
        }
        sl3Var.e5();
        if (sl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                rl3[] rl3VarArr3 = sl3Var.f0;
                if (i7 >= rl3VarArr3.length) {
                    break;
                }
                rl3 rl3Var2 = rl3VarArr3[i7];
                if (rl3Var2.s == 0 && rl3Var2.w == 2 && rl3Var2.c.K0() == 0 && sl3Var.y3()) {
                    sl3Var.f0[i7].c.g1(1, (int) sl3Var.O);
                }
                rl3[] rl3VarArr4 = sl3Var.f0;
                if (i7 == 0) {
                    rl3VarArr4[i7].d.getClass();
                } else {
                    rl3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        sl3Var.g5();
        sl3Var.setBulletinDelegate(new ty(sl3Var, b2));
        if (sl3Var.s3) {
            pl.X2(sl3Var.getParentActivity(), sl3Var.classGuid);
        }
        sl3Var.G5(0, false);
        sl3Var.w5(false, true);
        sl3Var.E5(false);
        sl3Var.N2();
        sl3Var.X2();
        if (sl3Var.A0 == null || (rl3Var = sl3Var.f0[0]) == null || (xj3Var = rl3Var.d) == null) {
            return;
        }
        int i8 = xj3Var.h;
        if (i8 == 7 || i8 == 8) {
            gg7 gg7Var = sl3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (gg7Var != null) {
                sl3Var.A0.k(gg7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (mka.o() <= 0) {
            boolean z2 = e21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(wtb.d6));
            H2();
            r5();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        sl3 sl3Var;
        kk3 kk3Var = this.H3;
        if (kk3Var == null || !kk3Var.c()) {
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
        if (!z && (sl3Var = this.Z2) != null) {
            sl3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        kk3 kk3Var = this.H3;
        if (kk3Var == null || !kk3Var.c()) {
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
            u31 I = c41.b0(this).I(R.raw.gift, qf6.M0(2131746572, null), qf6.M0(2131746571, null));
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
            getMessagesStorage().m2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            zt2.v(null, 2131743517, c41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = qf6.M0(2131746568, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131746569, null);
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            showDialog(qdVar);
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
        gl3 gl3Var;
        wi4 e;
        gl3 gl3Var2;
        wi4 e2;
        TLRPC.User X1;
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean H3 = H3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().v2(j2)) {
                    this.W2++;
                }
                if (getMessagesController().p2(j2, 0L, null)) {
                    this.S2++;
                } else {
                    this.R2++;
                }
                if (z3) {
                    this.P2++;
                }
                if (this.Y2 == 1 || dialog.folder_id == 1) {
                    this.V2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().G2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!vh3.D(j2) || j2 == j || j2 == 489000 || ah7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (x07.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (vh3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().v2;
                        int i9 = ah7.u5;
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
                        if (M0 == null || !M0.megagroup) {
                            this.T2++;
                        } else if (oe2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = vh3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (vh3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !vh3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = ah7.u5;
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
                    a8Var3.setText(qf6.M0(2131752045, null));
                } else {
                    a8Var3.setText(qf6.M0(2131752046, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.s1;
        if (a8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = qf6.M0(2131743553, null);
                this.s1.j(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                gl3 gl3Var3 = this.A0;
                if (gl3Var3 == null || gl3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = qf6.M0(2131754157, null);
                this.s1.j(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                gl3 gl3Var4 = this.A0;
                if (gl3Var4 == null || gl3Var4.getVisibility() != 0) {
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
                gl3 gl3Var5 = this.A0;
                if (gl3Var5 == null || gl3Var5.getVisibility() != 0) {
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
            gl3 gl3Var6 = this.A0;
            boolean z4 = gl3Var6 == null || gl3Var6.getVisibility() != 0 || ((e2 = (gl3Var2 = this.A0).e()) != null && e2.a == gl3Var2.M);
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
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (gl3Var = this.A0).e()) != null && e.a == gl3Var.M) {
                            int i13 = wj4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().I0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                gg7 gg7Var = (gg7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!wj4.y0(this, gg7Var, arrayList6, true, true).isEmpty() && !gg7Var.d()) {
                                    arrayList4.add(gg7Var);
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
                    this.n1.setContentDescription(qf6.M0(2131752122, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(qf6.M0(2131752132, null));
                }
                a8Var = this.u1;
                if (a8Var != 0) {
                    if (this.P2 != 0) {
                        a8Var.j(qf6.M0(2131748424, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        a8Var.j(qf6.M0(2131748423, r5), R.drawable.msg_markunread, r5);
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
                    this.m1.setContentDescription(qf6.M0(2131746951, null));
                    this.p1.setText(qf6.M0(2131751410, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(qf6.M0(2131743483, null));
                    this.p1.setText(qf6.M0(2131751409, null));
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
                rl3[] rl3VarArr = this.f0;
                if (i >= rl3VarArr.length) {
                    break;
                }
                rl3VarArr[i].d.getClass();
                i++;
            }
        }
        gk5 gk5Var = this.q0;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
        gk5 gk5Var2 = this.r0;
        if (gk5Var2 != null) {
            gk5Var2.f(true);
        }
        u31.e();
        return presentFragment;
    }

    public final int q3() {
        if (!this.L) {
            return pl.M(48.0f);
        }
        return pl.M(48.0f) + pl.M(81.0f);
    }

    public final /* synthetic */ void q4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 != null) {
            tL_birthday2 = Y1.birthday;
            Y1.flags2 |= 32;
            Y1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().j2();
        getConnectionsManager().sendRequest(updatebirthday, new do0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        ah7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.lang.Runnable, stb] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q5() {
        boolean z;
        boolean z2;
        l9 l9Var;
        kk3 kk3Var;
        uy4 uy4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z3;
        boolean z4;
        kk3 kk3Var2;
        long j;
        mk0 b;
        ?? r7;
        String G;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        rm3 rm3Var = this.O1;
        boolean z5 = false;
        r7 = false;
        boolean z6 = false;
        if (rm3Var != null) {
            try {
                ((l79) ((pc0) rm3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            rm3 rm3Var2 = this.O1;
            rm3Var2.setCompact(false);
            rm3Var2.a(ygc.t0, null);
            bf0 bf0Var = rm3Var2.h;
            bf0Var.setVisibility(8);
            bf0Var.b();
        }
        byte b2 = 2;
        long j4 = 0;
        final byte b3 = 1;
        if (!isInPreviewMode()) {
            byte b4 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new wi3(this, b4));
                this.O1.c(qf6.M0(2131754696, null), qf6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new wi3(this, (byte) 19));
                this.O1.b(tx3.p(qf6.M0(2131747344, null), this.O1.c, new bj3(this, b4)), qf6.M0(2131747345, null));
                this.O1.setOnCloseListener(new wi3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new wi3(this, (byte) 26));
                this.O1.b(tx3.p(qf6.M0(2131749288, null), this.O1.c, new bj3(this, b4)), qf6.M0(2131749292, null));
                this.O1.setOnCloseListener(new wi3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().z3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().z3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                u87.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable C5 = u87.C5(tx3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                u87.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(C5, u87.C5(tx3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                rm3 rm3Var3 = this.O1;
                final byte b5 = z5 ? (byte) 1 : (byte) 0;
                rm3Var3.setOnClickListener(new View.OnClickListener(this) { // from class: nj3
                    public final /* synthetic */ sl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        sl3 sl3Var = this.b;
                        switch (b6) {
                            case 0:
                                l11.u(sl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                sl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: nj3
                    public final /* synthetic */ sl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        sl3 sl3Var = this.b;
                        switch (b6) {
                            case 0:
                                l11.u(sl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                sl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && ah7.s1(this.currentAccount).x3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    c3b v = c3b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = vh3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().X1(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().M0(Long.valueOf(-n)) == null) {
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
                            c3b v2 = c3b.v(this.currentAccount, false);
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
                                    TLRPC.Peer peer = starsSubscription2.peer;
                                    Object[] objArr = z6 ? 1 : 0;
                                    long n2 = vh3.n(peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(n2));
                                        if (X1 == null) {
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(mhc.r(X1));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        }
                                    } else {
                                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-n2));
                                        if (M0 == null) {
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(M0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            boolean z7 = z6;
                            final String sb3 = sb.toString();
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: oj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    sl3 sl3Var = sl3.this;
                                    new v4b(sl3Var.getParentActivity(), sl3Var.getResourceProvider(), j2, 2, sb3, new qi3(sl3Var, (byte) 21), j3).show();
                                }
                            });
                            rm3 rm3Var4 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            Object[] objArr2 = new Object[1];
                            objArr2[z7 ? 1 : 0] = sb3;
                            rm3Var4.b(f5b.b1(z7, qf6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', objArr2), 0.72f, null), qf6.M0(2131744629, null));
                            this.O1.setOnCloseListener(new wi3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = ok0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().y3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            mk0 b6 = ok0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b6.c;
                            this.O1.setOnClickListener(new jg3(this, b6, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            rm3 rm3Var5 = this.O1;
                            if (arrayList3.size() == 1) {
                                r7 = 0;
                                G = qf6.a0(null, null, 2131753691, mhc.l((TLRPC.User) arrayList3.get(0)));
                            } else {
                                r7 = 0;
                                G = qf6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]);
                            }
                            rm3Var5.b(tx3.p(pl.P2(G, wtb.I6, 2, r7, r7), this.O1.c, new bj3(this, b4)), qf6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new wi3(this, (byte) 14));
                            c3b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && ah7.s1(this.currentAccount).x3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            jx2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new wi3(this, (byte) 15));
                            this.O1.b(tx3.p(qf6.M0(2131753697, null), this.O1.c, new bj3(this, b4)), qf6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new wi3(this, (byte) 16));
                        } else if (!((ah7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? ah7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new w10((byte) 3));
                            this.O1.b(tx3.m(pl.P2(qf6.M0(2131749454, null), wtb.I6, 2, null, null), null, false, null, 0), qf6.a0(null, null, 2131753316, new Object[0]));
                            this.O1.setOnCloseListener(new wi3(this, (byte) 17));
                        } else if (!ah7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && ah7.s1(this.currentAccount).x3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && iw6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new wi3(this, (byte) 18));
                            this.O1.b(pl.P2(qf6.a0(null, null, 2131745775, iw6.d0(this.currentAccount).i0(false)), wtb.I6, 2, null, null), qf6.M0(2131745776, null));
                        } else if (ah7.s1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(ah7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!ah7.s1(this.currentAccount).x3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!ygc.h(this.currentAccount).p() ? iw6.d0(this.currentAccount).i0(false) == null : e21.b() || iw6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    ah7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > ah7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new wi3(this, (byte) 22));
                                    this.O1.b(pl.P2(qf6.a0(null, null, 2131752005, pl.j0(this.Q1.longValue(), false, false)), wtb.I6, 2, null, null), qf6.M0(2131752006, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && ah7.s1(this.currentAccount).x3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new wi3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                pc0 pc0Var = new pc0((stb) null);
                                pc0Var.setBounds(0, 0, pl.M(36.0f), pl.M(36.0f));
                                long e = getUserConfig().e();
                                pc0Var.A = true;
                                pc0Var.b = true;
                                pc0Var.c = false;
                                int i4 = wtb.p8[pc0.d(e)];
                                stb stbVar = pc0Var.z;
                                pc0Var.d = wtb.v0(i4, stbVar);
                                pc0Var.e = wtb.v0(wtb.q8[pc0.d(e)], stbVar);
                                pc0Var.n = (byte) 0;
                                pc0Var.m = false;
                                pc0.a("", "", "", pc0Var.q);
                                pc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(pc0Var);
                                this.O1.b(tx3.p(qf6.M0(2131749047, null), this.O1.c, new bj3(this, b4)), qf6.M0(2131749046, null));
                                this.O1.setOnCloseListener(new wi3(this, (byte) 24));
                            } else {
                                if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                    for (String str : ah7.s1(this.currentAccount).x3) {
                                        org.telegram.messenger.a.a.getClass();
                                    }
                                }
                                z5 = false;
                            }
                        } else {
                            this.C3 = ah7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new wi3(this, (byte) 21));
                            this.O1.b(pl.P2(qf6.a0(null, null, this.C3 ? 2131745646 : 2131743444, iw6.d0(this.currentAccount).i0(false)), wtb.I6, 2, null, null), qf6.M0(this.C3 ? 2131743447 : 2131745647, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new e2b(v, b2));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((ah7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? ah7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z5 = true;
        }
        kk3 kk3Var3 = this.H3;
        dn0 dn0Var = this.b;
        if ((kk3Var3 != null && kk3Var3.c()) || dn0Var.f) {
            z5 = false;
        }
        this.L1.j(this.O1, z5, true);
        L2(true);
        if (this.fragmentView != null && this.L1 != null) {
            boolean z8 = !isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((kk3Var2 = this.H3) == null || !kk3Var2.c()) && !dn0Var.f;
            if (z8) {
                if (this.P1 == null) {
                    xec xecVar = new xec(getParentActivity());
                    this.P1 = xecVar;
                    this.L1.addView(xecVar);
                }
                xec xecVar2 = this.P1;
                int i5 = this.currentAccount;
                TextView textView = xecVar2.c;
                TextView textView2 = xecVar2.b;
                ArrayList arrayList4 = ah7.s1(i5).R1().b;
                wec wecVar = xecVar2.d;
                wecVar.setText(qf6.M0(2131743548, null));
                wecVar.a(false, false);
                wec wecVar2 = xecVar2.e;
                wecVar2.setText(qf6.M0(2131743538, null));
                wecVar2.a(false, false);
                if (arrayList4 != null) {
                    if (arrayList4.size() == 1) {
                        uec uecVar = (uec) arrayList4.get(0);
                        boolean z9 = uecVar.a;
                        String str2 = uecVar.f;
                        textView2.setText(qf6.M0(z9 ? 2131743528 : 2131743529, null));
                        String valueOf = String.valueOf(uecVar.e);
                        if (!TextUtils.isEmpty(str2) && !valueOf.isEmpty()) {
                            valueOf = valueOf.concat(", ");
                        }
                        String i6 = a10.i(valueOf, str2);
                        if (uecVar.a) {
                            textView.setText(qf6.a0(null, null, 2131743530, "@" + vh3.s(uecVar.c), i6));
                            z4 = true;
                        } else {
                            textView.setText(qf6.a0(null, null, 2131743531, i6));
                            z4 = false;
                        }
                        z3 = z4;
                        wecVar.setOnClickListener(new ym1(this, z3, i5, arrayList4));
                        wecVar2.setOnClickListener(new ie((Object) xecVar2, i5, (Object) arrayList4, (byte) 20));
                    } else if (arrayList4.size() > 1) {
                        textView2.setText(qf6.M0(2131743529, null));
                        String str3 = ((uec) arrayList4.get(0)).f;
                        int i7 = 1;
                        while (true) {
                            if (i7 >= arrayList4.size()) {
                                break;
                            }
                            if (!TextUtils.equals(str3, ((uec) arrayList4.get(i7)).f)) {
                                str3 = null;
                                break;
                            }
                            i7++;
                        }
                        if (str3 == null) {
                            textView.setText(qf6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                        } else {
                            textView.setText(qf6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str3));
                        }
                    }
                }
                z3 = false;
                wecVar.setOnClickListener(new ym1(this, z3, i5, arrayList4));
                wecVar2.setOnClickListener(new ie((Object) xecVar2, i5, (Object) arrayList4, (byte) 20));
            }
            xec xecVar3 = this.P1;
            if (xecVar3 != null) {
                this.L1.j(xecVar3, z8, true);
            }
        }
        if (this.fragmentView == null || this.L1 == null) {
            return;
        }
        if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
            yy4 giftAuctionsController = getGiftAuctionsController();
            if (!giftAuctionsController.d) {
                SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().a4;
                if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                    giftAuctionsController.d = true;
                    TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                    ArrayList arrayList5 = new ArrayList();
                    LongSparseArray longSparseArray = giftAuctionsController.b;
                    int size = longSparseArray.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        vy4 vy4Var = (vy4) longSparseArray.valueAt(i8);
                        uy4 uy4Var2 = vy4Var.b;
                        if (uy4Var2 != null && !uy4Var2.f() && (tL_starGiftAuctionState = (uy4Var = vy4Var.b).f) != null && (i = uy4Var.e.bid_date) > 0) {
                            arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                        }
                    }
                    Collections.sort(arrayList5);
                    int size2 = arrayList5.size();
                    long j9 = 0;
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList5.get(i9);
                        i9++;
                        Long l = (Long) obj;
                        j9 = iw6.r(iw6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                    }
                    tL_getStarGiftActiveAuctions.hash = j9;
                    z = false;
                    giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new qc(0 == true ? 1 : 0), new ax4((Object) giftAuctionsController, (byte) 1));
                    if (!giftAuctionsController.c.isEmpty() && (((kk3Var = this.H3) == null || !kk3Var.c()) && !dn0Var.f)) {
                        z2 = true;
                        if (z2 && this.N1 == null) {
                            l9 l9Var2 = new l9(getParentActivity(), this.currentAccount);
                            this.N1 = l9Var2;
                            this.L1.addView(l9Var2);
                        }
                        l9Var = this.N1;
                        if (l9Var != null) {
                            this.L1.j(l9Var, z2, true);
                            return;
                        }
                        return;
                    }
                }
            }
            z = false;
            if (!giftAuctionsController.c.isEmpty()) {
                z2 = true;
                if (z2) {
                    l9 l9Var22 = new l9(getParentActivity(), this.currentAccount);
                    this.N1 = l9Var22;
                    this.L1.addView(l9Var22);
                }
                l9Var = this.N1;
                if (l9Var != null) {
                }
            }
        } else {
            z = false;
        }
        z2 = z;
        if (z2) {
        }
        l9Var = this.N1;
        if (l9Var != null) {
        }
    }

    public final int r3() {
        if (this.L) {
            return pl.M(81.0f);
        }
        return 0;
    }

    public final void r4() {
        ah7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        u31 K = c41.b0(this).K(R.raw.chats_infotip, qf6.M0(2131753699, null), qf6.M0(2131745207, null), new qi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        s1a s1aVar;
        ol3 ol3Var;
        try {
            ak3 ak3Var = this.D1;
            if (ak3Var != null && ak3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(wtb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.y8));
            }
            gl3 gl3Var = this.A0;
            int i = 0;
            if (gl3Var != null && (gl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.B() ? wtb.xi : wtb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(wtb.Q8), false);
                    this.actionBar.P(getThemedColor(wtb.R8), true);
                }
                if (this.actionBar.B()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(wtb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    rl3[] rl3VarArr = this.f0;
                    if (i >= rl3VarArr.length) {
                        break;
                    }
                    rl3 rl3Var = rl3VarArr[i];
                    if (rl3Var != null && (ol3Var = rl3Var.a) != null) {
                        ol3Var.setGlowColor(getThemedColor(wtb.d6));
                    }
                    i++;
                }
            }
            zk3 zk3Var = this.D0;
            if (zk3Var != null && (s1aVar = zk3Var.b0) != null) {
                s1aVar.setGlowColor(getThemedColor(wtb.d6));
            }
            ck3 ck3Var = this.E1;
            if (ck3Var != null) {
                ck3Var.setScrimViewBackgroundColor(getThemedColor(wtb.d6));
            }
            gk5 gk5Var = this.q0;
            if (gk5Var != null) {
                gk5Var.i(getThemedColor(wtb.wj));
            }
            gk5 gk5Var2 = this.r0;
            if (gk5Var2 != null) {
                gk5Var2.i(getThemedColor(wtb.wj));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final gg7 s3(rl3 rl3Var) {
        if (rl3Var == null) {
            return null;
        }
        int i = rl3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[rl3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void s4() {
        ah7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        u31 G = c41.b0(this).G(R.raw.gift, 4, qf6.M0(2131753315, null));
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
        gg7 gg7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        kk3 kk3Var = this.H3;
        if (kk3Var == null || !kk3Var.c()) {
            dy5 dy5Var = this.M0;
            String str = null;
            if (dy5Var != null) {
                dy5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            dn0 dn0Var = this.r;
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
                        xj3 xj3Var = this.f0[0].d;
                        xj3Var.h = 0;
                        xj3Var.f();
                        rl3 rl3Var = this.f0[0];
                        rl3Var.s = this.T0;
                        rl3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    rl3 rl3Var2 = this.f0[1];
                    rl3Var2.h = 0;
                    xj3 xj3Var2 = rl3Var2.d;
                    xj3Var2.h = 0;
                    xj3Var2.f();
                    rl3 rl3Var3 = this.f0[1];
                    rl3Var3.s = this.T0;
                    rl3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            dn0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        rl3[] rl3VarArr = this.f0;
                        if (i >= rl3VarArr.length) {
                            break;
                        }
                        rl3 rl3Var4 = rl3VarArr[i];
                        if (rl3Var4.s == 0 && rl3Var4.w == 2 && y3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                        dn0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.A0.getCurrentTabId();
                int currentTabStableId = this.A0.getCurrentTabStableId();
                if (currentTabId == this.A0.getDefaultTabId() || currentTabId < T0.size()) {
                    objArr = false;
                } else {
                    this.A0.M = -1;
                    objArr = true;
                }
                gl3 gl3Var = this.A0;
                gl3Var.h.clear();
                gl3Var.l0.clear();
                gl3Var.n0.clear();
                gl3Var.o0.clear();
                gl3Var.p0.clear();
                gl3Var.q0.clear();
                gl3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((gg7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, qf6.M0(2131750764, str), null, false, true, ((gg7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        gg7 gg7Var2 = (gg7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, gg7Var2.o, gg7Var2.b, gg7Var2.c, gg7Var2.n, false, ((gg7) T0.get(i2)).p);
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
                            gl3 gl3Var2 = this.A0;
                            if (gl3Var2.k(gl3Var2.m0.get(currentTabId, -1))) {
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
                    rl3[] rl3VarArr2 = this.f0;
                    if (i3 >= rl3VarArr2.length) {
                        break;
                    }
                    if (rl3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                gl3 gl3Var3 = this.A0;
                gl3Var3.G.setItemAnimator(z8 ? gl3Var3.u0 : null);
                gl3Var3.J.f();
                if (isEmpty) {
                    n5(z10);
                }
                gl3 gl3Var4 = this.A0;
                int currentTabId2 = gl3Var4.getCurrentTabId();
                ArrayList arrayList = gl3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((wi4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((wi4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    gl3 gl3Var5 = this.A0;
                    ArrayList arrayList2 = gl3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        gl3Var5.i((wi4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (gg7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    gg7 gg7Var3 = (gg7) T0.get(i6);
                    if (gg7Var3 == null || gg7Var3.a != gg7Var.a) {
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
        hk3 hk3Var = this.F0;
        if (hk3Var != null) {
            if (!this.H0 || z) {
                hk3Var.setVisibility(8);
            } else {
                hk3Var.setVisibility(0);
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
        mk3 mk3Var;
        cm cmVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (mk3Var = this.N0) != null && (mk3Var.getContentView() instanceof y6a)) {
            ura titleTextView = this.actionBar.getTitleTextView();
            y6a y6aVar = (y6a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                cmVar = this.F3;
            }
            cmVar = null;
            y6aVar.y(cmVar, titleTextView);
        }
        hk3 hk3Var = this.F0;
        if (hk3Var != null) {
            vn vnVar = hk3Var.U;
            hk3Var.V.a(i == 2131751762 ? pl.G2(qf6.M0(2131743749, null), true, pl.M(2.6666667f), pl.M(2.0f)) : null, true);
            if (str != null) {
                hk3Var.h0 = true;
                if (hk3Var.i0 != i) {
                    hk3Var.i0 = i;
                    vnVar.c(qf6.M0(i, str), !qf6.a0, true);
                }
            } else {
                hk3Var.h0 = false;
                hk3Var.i0 = 0;
                vnVar.c(hk3Var.g0, !qf6.a0, true);
            }
            hk3Var.a.a(hk3Var.h0, true);
            hk3Var.M0.F(vnVar);
        }
    }

    public final float t3() {
        kk3 kk3Var = this.H3;
        if (kk3Var == null || !kk3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final /* synthetic */ void t4() {
        ah7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        zk3 zk3Var;
        boolean z4;
        voc vocVar;
        if (!this.s3 || this.n2 || (zk3Var = this.D0) == null) {
            return;
        }
        ArrayList<kk4> currentSearchFilters = zk3Var.getCurrentSearchFilters();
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
                this.c0.K1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.K1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                vocVar = this.b0;
                if (vocVar != null) {
                    vocVar.b(z4, true);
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
        vocVar = this.b0;
        if (vocVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final float u3() {
        return -pl.W1(this.b.e, pl.M(4.0f), pl.M(48.0f));
    }

    public final /* synthetic */ void u4() {
        ah7.s1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        ss4 ss4Var = this.u0;
        if (ss4Var != null) {
            ss4Var.setTranslationY(f);
        }
        ss4 ss4Var2 = this.v0;
        if (ss4Var2 != null) {
            ss4Var2.setTranslationY(f - pl.M(52.0f));
            gk5 gk5Var = this.q0;
            if (gk5Var != null) {
                gk5Var.setTranslationY(f - pl.M(52.0f));
            }
        }
    }

    @Override // fn6
    public final void v() {
        R4(true, true);
    }

    public final xbb v3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void v4() {
        ah7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        ss4 ss4Var = this.u0;
        if (ss4Var != null) {
            ss4Var.e(z3, z);
        }
        ss4 ss4Var2 = this.v0;
        if (ss4Var2 != null) {
            ss4Var2.e(z3, z);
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
            ll3 ll3Var = (ll3) this.fragmentView;
            ll3Var.removeView(undoViewArr[0]);
            ll3Var.addView(undoViewArr[0]);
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
        rl3 rl3Var;
        if (this.T0 != 0) {
            return;
        }
        bj3 bj3Var = this.Q3;
        pl.r(bj3Var);
        pl.f3(bj3Var, 500L);
        rl3[] rl3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        ol3 ol3Var = (rl3VarArr == null || (rl3Var = rl3VarArr[0]) == null) ? null : rl3Var.a;
        if (pl.Q1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        hea heaVar = this.P3;
        if (ol3Var != null && !this.s3 && ol3Var.getScrollState() == 0) {
            fd4 fd4Var = wc4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof gn6) && ((gn6) eVar).c0() == this) {
                        e = wc4.e(eVar) && !wc4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = ol3Var.getPaddingTop() + this.O;
                            float height = ol3Var.getHeight() - ol3Var.getPaddingBottom();
                            i = 0;
                            while (i < ol3Var.getChildCount()) {
                                View childAt = ol3Var.getChildAt(i);
                                if ((childAt instanceof nh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((nh3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (oe2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().U.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    u87 u87Var = (u87) obj;
                                                    if (u87Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, u87Var.f1());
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
                            Object obj2 = heaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) heaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    heaVar.l(jArr3, uptimeMillis);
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
                            heaVar.y();
                            heaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = wc4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = ol3Var.getPaddingTop() + this.O;
                float height2 = ol3Var.getHeight() - ol3Var.getPaddingBottom();
                i = 0;
                while (i < ol3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = heaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                heaVar.y();
                heaVar.d = linkedHashMap2;
                return;
            }
        }
        heaVar.y();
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
                        if (getFileLoader().U(((u87) getDownloadController().H.get(i)).T0())) {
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
                this.p0.setSubtext(qf6.M0(z4 ? z5 ? 2131748351 : 2131748350 : 2131748349, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final gg7 x3() {
        rl3[] rl3VarArr = this.f0;
        if (rl3VarArr != null && rl3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (gg7) T0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? wtb.v8 : wtb.O8);
        a aVar = this.actionBar;
        int i = wtb.y8;
        aVar.L(mo2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(mo2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(mo2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? wtb.t8 : wtb.N8), getThemedColor(wtb.z8)), false);
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        ah7 messagesController = getMessagesController();
        messagesController.getClass();
        return mka.l1 && messagesController.T.f(2305843009213693953L) != null;
    }

    public final void y4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j2);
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
        if ((!this.actionBar.B() || this.actionBar.C(null)) && H4(this.f0[0], dialog)) {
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
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            ah7 messagesController = getMessagesController();
            pj7 messagesStorage = messagesController.getMessagesStorage();
            ee7 ee7Var = new ee7(messagesController, j2);
            vq3 vq3Var = messagesStorage.a;
            lg2 lg2Var = new lg2((Object) messagesStorage, j2, (Object) ee7Var, (byte) 5);
            j2 = j2;
            vq3Var.b(lg2Var);
        }
        getMessagesController().w3(j2, 0L);
        ah7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        hka hkaVar;
        ak3 ak3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ak3Var == null) {
            if (this.T0 == 10) {
                B3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        z5();
        if (arrayList.isEmpty()) {
            String M0 = qf6.M0((this.T0 == 3 && this.h2 == null) ? 2131750527 : 2131745381, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, k63.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.N0(false, false, false);
                this.D1.V();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!z3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (hkaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = qf6.M0(2131745141, null);
                    hkaVar.j();
                    hkaVar.G = M02;
                    ((ura) hkaVar.a[0].f).l(M02, false);
                    d1a d1aVar = new d1a(hkaVar, (byte) 25);
                    hkaVar.H = d1aVar;
                    pl.f3(d1aVar, 1000L);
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
                long M1 = getMessagesController().M1(longValue);
                if (M1 <= 0 && longValue > 0) {
                    M1 = vh3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.I2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(qf6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(qf6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, k63.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (oe2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = oe2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || oe2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == oe2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || oe2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        hka hkaVar = this.I2;
        if (hkaVar != null) {
            int i = this.currentAccount;
            hkaVar.h(i);
            hkaVar.d = ygc.h(k5.a(i).a).e();
            ArrayList arrayList = hkaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            dy3 dy3Var = hkaVar.a[0];
            if (hkaVar.b == 1) {
                ((ura) dy3Var.e).l(hkaVar.c(dy3Var), false);
            }
        }
    }

    @Override // fn6
    public final void H() {
    }
}
