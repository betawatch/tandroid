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
import j$.util.Objects;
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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class jl3 extends e implements ss7, kn4, ka4, gn6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final rh3 K4 = new rh3((byte) 1);
    public static float L4;
    public kz1 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final en0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final en0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public dj3 C4;
    public yk3 D0;
    public ma2 D1;
    public boolean D2;
    public float D3;
    public final ArrayList D4;
    public boolean E0;
    public FrameLayout E1;
    public boolean E2;
    public boolean E3;
    public final RectF E4;
    public int F0;
    public FrameLayout F1;
    public boolean F2;
    public boolean F3;
    public final RectF F4;
    public sk3 G0;
    public uj3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public nla H0;
    public wj3 H1;
    public dl3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public bk3 I0;
    public t7 I1;
    public ArrayList I2;
    public cn I3;
    public boolean J;
    public kl3 J0;
    public final TextPaint J1;
    public String J2;
    public no J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public sj3 K1;
    public CharSequence K2;
    public ek3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public jia L2;
    public final tj3 L3;
    public ValueAnimator M;
    public float M0;
    public sj3 M1;
    public jf3 M2;
    public final tj3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public lh3 N3;
    public boolean O;
    public wb O0;
    public ml3 O1;
    public boolean O2;
    public r7g O3;
    public boolean P;
    public wx5 P0;
    public ll3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public gk3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public hm3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public vff S1;
    public int S2;
    public final r7g S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final xi3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public to2 V1;
    public int V2;
    public boolean V3;
    public c41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final xi3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public bf Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public w08 a1;
    public boolean a2;
    public boolean a3;
    public q93 a4;
    public final zn0 b;
    public xk3 b0;
    public hh3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final zn0 c;
    public q0a c0;
    public hh3 c1;
    public TLObject c2;
    public jl3 c3;
    public ArrayList c4;
    public final zn0 d;
    public f0a d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final zn0 e;
    public trf e0;
    public boolean e1;
    public int e2;
    public iqb e3;
    public CharSequence e4;
    public final zn0 f;
    public ak4 f0;
    public final ArrayList f1;
    public boolean f2;
    public lqb f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public wf0 g3;
    public float g4;
    public final zn0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public nd0 h3;
    public boolean h4;
    public il3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public ze0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public hr5 k4;
    public os3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final zn0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public c41 n4;
    public t7 o0;
    public t7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public t7 p0;
    public t7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public t7 q0;
    public t7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final zn0 r;
    public b29 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final zn0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public wj5 t0;
    public c8 t1;
    public String t2;
    public c41 t3;
    public int t4;
    public wj5 u0;
    public c8 u1;
    public final vi7 u2;
    public final ep u3;
    public final ts3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final k45 v4;
    public final ybg w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final k45 w4;
    public boolean x;
    public ds4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final g45 x4;
    public int y;
    public ds4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final en0 y4;
    public k61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final en0 z4;

    public jl3(Bundle bundle) {
        super(bundle);
        en0 en0Var;
        en0 en0Var2;
        en0 en0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        t43 t43Var = t43.h;
        this.b = new zn0(1, this, t43Var, 350L, false);
        this.c = new zn0(2, this, t43Var, 350L, false);
        this.d = new zn0(3, this, t43Var, 350L, false);
        this.e = new zn0(4, this, t43Var, 350L, false);
        this.f = new zn0(5, this, t43Var, 350L, false);
        this.h = new zn0(6, this, t43Var, 350L, false);
        this.n = new zn0(7, this, t43Var, 350L, false);
        this.r = new zn0(8, this, t43Var, 350L, false);
        this.s = new zn0(9, this, t43Var, 350L, false);
        this.w = new ybg(new xi3(this, (byte) 7));
        this.y = -1;
        this.J = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.U = true;
        this.g0 = 1.0f;
        this.C0 = new UndoView[2];
        this.f1 = new ArrayList();
        this.k1 = new Paint();
        this.n1 = new ArrayList();
        new Paint(1);
        this.J1 = new TextPaint(1);
        this.Z1 = true;
        this.h2 = true;
        this.n2 = true;
        this.u2 = new vi7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new ep((int[]) null);
        this.L3 = new tj3(this, (byte) 0);
        this.M3 = new tj3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = sc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        lq3 lq3Var = new lq3((byte) 27);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        zf zfVar = new zf(i2, (byte) 6);
        r7g r7gVar = new r7g();
        r7gVar.d = new LinkedHashMap();
        r7gVar.a = lq3Var;
        r7gVar.b = hashSet;
        r7gVar.c = zfVar;
        this.S3 = r7gVar;
        this.T3 = new xi3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new xi3(this, (byte) 9);
        this.X3 = -1;
        this.g4 = 1.0f;
        this.t4 = -1;
        ArrayList arrayList = new ArrayList();
        this.D4 = arrayList;
        RectF rectF = new RectF();
        this.E4 = rectF;
        RectF rectF2 = new RectF();
        this.F4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        g45 d = this.glassEngine.d(new ri3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            ts3 ts3Var = new ts3(false);
            this.u4 = ts3Var;
            k45 k45Var = new k45(d);
            this.w4 = k45Var;
            k45Var.f = d;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            k45 k45Var2 = new k45(null);
            this.v4 = k45Var2;
            k45Var2.f = d;
            k45Var2.d = ts3Var;
            k45Var2.e = -3;
            en0Var2 = new en0(k45Var, k45Var, k45Var);
            this.A4 = en0Var2;
            en0Var2.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            en0Var2.d = M;
            en0Var2.e = M;
            en0Var = new en0(k45Var2, k45Var2, k45Var2);
            this.y4 = en0Var;
            en0Var.k = true;
            int M2 = pm.M(48.0f);
            en0Var.d = M2;
            en0Var.e = M2;
            en0Var3 = new en0(k45Var2, k45Var2, k45Var2);
            this.z4 = en0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            en0Var = new en0(d, d, d);
            this.y4 = en0Var;
            en0Var2 = new en0(d, d, d);
            this.A4 = en0Var2;
            en0Var3 = new en0(d, d, d);
            this.z4 = en0Var3;
        }
        en0 en0Var4 = new en0(d, d, d);
        this.B4 = en0Var4;
        j35 j35Var = this.glassEngine;
        en0Var2.j = j35Var;
        en0Var.j = j35Var;
        en0Var3.j = j35Var;
        en0Var4.j = j35Var;
    }

    public static void F4(l5 l5Var) {
        SharedPreferences.Editor editor;
        int i = l5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        gg7 w1 = gg7.w1(i);
        byte b = 1;
        byte b2 = 0;
        if (w1.p2 == 0 && !w1.getUserConfig().W) {
            SharedPreferences sharedPreferences = gg7.w1(w1.currentAccount).c4;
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
            w1.p2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                rwd rwdVar = new rwd();
                if (i2 == 0) {
                    rwdVar.peer = new v3c(b);
                } else if (i2 == 1) {
                    rwdVar.peer = new v3c((byte) 2);
                } else {
                    rwdVar.peer = new v3c(b2);
                }
                w1.getConnectionsManager().sendRequest(rwdVar, new jb7(w1, i2, b));
            }
            byte b3 = 9;
            w1.getConnectionsManager().sendRequest(new ewd(b3), new ja7(w1, b3));
        }
        if (!w1.getUserConfig().X && !w1.q2) {
            w1.q2 = true;
            w1.getConnectionsManager().sendRequest(new mwd(), new ja7(w1, (byte) 16));
        }
        w1.g3(0, 0, 100, true, null);
        if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
            y6e y6eVar = new y6e();
            y6eVar.referer = w1.z3;
            w1.getConnectionsManager().sendRequest(y6eVar, new ja7(w1, (byte) 8));
        }
        w1.r3(0, zhf.h(i).f(), false);
        uv2.r(i).f();
        cw6.e0(i).x(false);
        pm.i3(new qb3((Object) l5Var, (byte) 7), 200L);
        Iterator it = w1.E3.iterator();
        while (it.hasNext()) {
            cw6.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(wu1 wu1Var, z77 z77Var) {
        if (z77Var == null || !z77Var.C2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(z77Var.z) ? z77Var.z : z77Var.v;
            CharSequence z1 = pm.z1(charSequence, z77Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                nq4[] nq4VarArr = (nq4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nq4.class);
                if (nq4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(nq4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(nq4VarArr[0]);
                    for (int i = 1; i < nq4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(nq4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(nq4VarArr[i]);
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
                    wu1Var.Yb(z77Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public static hh3 u3(il3 il3Var) {
        fl3 fl3Var = il3Var.a;
        for (int i = 0; i < fl3Var.getChildCount(); i++) {
            View childAt = fl3Var.getChildAt(i);
            if (childAt instanceof hh3) {
                hh3 hh3Var = (hh3) childAt;
                if (hh3Var.U()) {
                    return hh3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        ek3 ek3Var = this.K3;
        if (ek3Var == null || !ek3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        gg7.w1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        A5();
        c41 G = j41.b0(this).G(R.raw.gift, 4, rf6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0930  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A5() {
        boolean z;
        ek3 ek3Var;
        zn0 zn0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        ek3 ek3Var2;
        ny4 ny4Var;
        fxc fxcVar;
        int i;
        boolean z4;
        vff vffVar;
        boolean z5;
        ek3 ek3Var3;
        long j;
        r7g b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        hm3 hm3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (hm3Var != null) {
            try {
                ((a79) ((nd0) hm3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            hm3 hm3Var2 = this.R1;
            hm3Var2.setCompact(false);
            hm3Var2.a(zhf.w0, null);
            wf0 wf0Var = hm3Var2.h;
            wf0Var.setVisibility(8);
            wf0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().B2()) {
                this.R1.setOnClickListener(new qi3(this, b6));
                this.R1.c(rf6.M0(2131754696, null), rf6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new qi3(this, b3));
                this.R1.b(wx3.q(rf6.M0(2131747162, null), this.R1.c, new xi3(this, b6)), rf6.M0(2131747163, null));
                this.R1.setOnCloseListener(new qi3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new qi3(this, (byte) 26));
                this.R1.b(wx3.q(rf6.M0(2131749184, null), this.R1.c, new xi3(this, b6)), rf6.M0(2131749188, null));
                this.R1.setOnCloseListener(new qi3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final ync yncVar = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yncVar.title.text);
                z77.b(spannableStringBuilder, yncVar.title.entities, false, false, true, true, 0);
                Spannable Q5 = z77.Q5(wx3.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), yncVar.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(yncVar.description.text);
                z77.b(spannableStringBuilder2, yncVar.description.entities, false, false, true, true, 0);
                this.R1.b(Q5, z77.Q5(wx3.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), yncVar.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: gj3
                    public final /* synthetic */ jl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        ync yncVar2 = yncVar;
                        jl3 jl3Var = this.b;
                        switch (b7) {
                            case 0:
                                j4h.u(jl3Var.getParentActivity(), yncVar2.url);
                                break;
                            default:
                                jl3Var.t4(yncVar2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: gj3
                    public final /* synthetic */ jl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        ync yncVar2 = yncVar;
                        jl3 jl3Var = this.b;
                        switch (b7) {
                            case 0:
                                j4h.u(jl3Var.getParentActivity(), yncVar2.url);
                                break;
                            default:
                                jl3Var.t4(yncVar2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && gg7.w1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    l0b v = l0b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            fyc fycVar = (fyc) arrayList.get(i2);
                            long j6 = j4;
                            long n = nth.n(fycVar.peer);
                            if (n >= j6) {
                                if (getMessagesController().b2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += fycVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().O0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += fycVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            l0b v2 = l0b.v(this.currentAccount, false);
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
                                    fyc fycVar2 = (fyc) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = nth.n(fycVar2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        s8d b22 = getMessagesController().b2(Long.valueOf(n2));
                                        if (b22 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(iif.r(b22));
                                            j7 += fycVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        iqb O0 = getMessagesController().O0(Long.valueOf(-n2));
                                        if (O0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(O0.title);
                                            j7 += fycVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: hj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    jl3 jl3Var = jl3.this;
                                    new c2b(jl3Var.getParentActivity(), jl3Var.getResourceProvider(), j2, 2, sb3, new li3(jl3Var, (byte) 21), j3).show();
                                }
                            });
                            hm3 hm3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            hm3Var3.b(n2b.j1(false, rf6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), rf6.M0(2131744407, null));
                            this.R1.setOnCloseListener(new qi3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().S3() && (b = gl0.a(this.currentAccount).b()) != null && !((ArrayList) b.c).isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            r7g b7 = gl0.a(this.currentAccount).b();
                            ArrayList arrayList3 = (ArrayList) b7.c;
                            this.R1.setOnClickListener(new ug3(this, b7, (byte) 5));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(wx3.q(pm.S2(arrayList3.size() == 1 ? rf6.a0(null, null, 2131753660, iif.l((s8d) arrayList3.get(0))) : rf6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), ave.C6, 2, null, null), this.R1.c, new xi3(this, b6)), rf6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new qi3(this, (byte) 14));
                            l0b.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && gg7.w1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().c2(getUserConfig().e()) != null && getMessagesController().c2(getUserConfig().e()).birthday == null) {
                            uv2.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new qi3(this, (byte) 15));
                            this.R1.b(wx3.q(rf6.M0(2131753666, null), this.R1.c, new xi3(this, b6)), rf6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new qi3(this, (byte) 16));
                        } else if (!((gg7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? gg7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new u20((byte) 3));
                            this.R1.b(wx3.m(pm.S2(rf6.M0(2131749362, null), ave.C6, 2, null, null), null, false, null, 0), rf6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new qi3(this, (byte) 17));
                        } else if (!gg7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j && gg7.w1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && cw6.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new qi3(this, (byte) 18));
                            this.R1.b(pm.S2(rf6.a0(null, null, 2131745592, cw6.e0(this.currentAccount).j0(false)), ave.C6, 2, null, null), rf6.M0(2131745593, null));
                        } else if (gg7.w1(this.currentAccount).R3() || this.b3 != 0 || this.d3 != j || ((!(gg7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!gg7.w1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!zhf.h(this.currentAccount).p() ? cw6.e0(this.currentAccount).j0(false) == null : n21.b() || cw6.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    gg7.g1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > gg7.g1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new qi3(this, (byte) 22));
                                    this.R1.b(pm.S2(rf6.a0(null, null, 2131751971, pm.j0(this.T1.longValue(), false, false)), ave.C6, 2, null, null), rf6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof s9d)) && gg7.w1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new qi3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                nd0 nd0Var = new nd0((wue) null);
                                nd0Var.setBounds(0, 0, pm.M(36.0f), pm.M(36.0f));
                                long e = getUserConfig().e();
                                nd0Var.A = true;
                                nd0Var.b = true;
                                nd0Var.c = false;
                                int i5 = ave.j8[nd0.d(e)];
                                wue wueVar = nd0Var.z;
                                nd0Var.d = ave.u0(i5, wueVar);
                                nd0Var.e = ave.u0(ave.k8[nd0.d(e)], wueVar);
                                nd0Var.n = (byte) 0;
                                nd0Var.m = false;
                                nd0.a("", "", "", nd0Var.q);
                                nd0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(nd0Var);
                                this.R1.b(wx3.q(rf6.M0(2131748943, null), this.R1.c, new xi3(this, b6)), rf6.M0(2131748942, null));
                                this.R1.setOnCloseListener(new qi3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : gg7.w1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = gg7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new qi3(this, (byte) 21));
                            this.R1.b(pm.S2(rf6.a0(null, null, this.F3 ? 2131745463 : 2131743219, cw6.e0(this.currentAccount).j0(false)), ave.C6, 2, null, null), rf6.M0(this.F3 ? 2131743222 : 2131745464, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        jie jieVar = new jie();
                        jieVar.peer = new q4c();
                        jieVar.missing_balance = true;
                        jieVar.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(jieVar, new oza(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((gg7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? gg7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            ek3Var = this.K3;
            zn0Var = this.b;
            if ((ek3Var != null && ek3Var.c()) || zn0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().V1().b.isEmpty() && ((ek3Var3 = this.K3) == null || !ek3Var3.c()) && !zn0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        vff vffVar2 = new vff(getParentActivity());
                        this.S1 = vffVar2;
                        this.O1.addView(vffVar2);
                    }
                    vff vffVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = vffVar3.c;
                    TextView textView2 = vffVar3.b;
                    ArrayList arrayList4 = gg7.w1(i6).V1().b;
                    uff uffVar = vffVar3.d;
                    uffVar.setText(rf6.M0(2131743323, null));
                    uffVar.a(false, false);
                    uff uffVar2 = vffVar3.e;
                    uffVar2.setText(rf6.M0(2131743313, null));
                    uffVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            sff sffVar = (sff) arrayList4.get(0);
                            boolean z6 = sffVar.a;
                            String str3 = sffVar.f;
                            textView2.setText(rf6.M0(z6 ? 2131743303 : 2131743304, null));
                            String valueOf = String.valueOf(sffVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = c50.i(valueOf, str3);
                            if (sffVar.a) {
                                textView.setText(rf6.a0(null, null, 2131743305, "@" + nth.s(sffVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(rf6.a0(null, null, 2131743306, i7));
                                z5 = false;
                            }
                            uffVar.setOnClickListener(new pm1(this, z5, i6, arrayList4));
                            uffVar2.setOnClickListener(new ag((Object) vffVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(rf6.M0(2131743304, null));
                            String str4 = ((sff) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((sff) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(rf6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(rf6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    uffVar.setOnClickListener(new pm1(this, z5, i6, arrayList4));
                    uffVar2.setOnClickListener(new ag((Object) vffVar3, i6, (Object) arrayList4, (byte) 20));
                }
                vffVar = this.S1;
                if (vffVar != null) {
                    this.O1.j(vffVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                ry4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        vhe vheVar = new vhe();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            oy4 oy4Var = (oy4) longSparseArray.valueAt(i9);
                            ny4 ny4Var2 = oy4Var.b;
                            if (ny4Var2 != null && !ny4Var2.f() && (fxcVar = (ny4Var = oy4Var.b).f) != null && (i = ny4Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | fxcVar.version));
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
                            j9 = cw6.s(cw6.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        vheVar.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(vheVar, new mc(0 == true ? 1 : 0), new tw4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((ek3Var2 = this.K3) == null || !ek3Var2.c()) && !zn0Var.f)) {
                            z3 = true;
                            if (z3 && this.Q1 == null) {
                                o9 o9Var2 = new o9(getParentActivity(), this.currentAccount);
                                this.Q1 = o9Var2;
                                this.O1.addView(o9Var2);
                            }
                            o9Var = this.Q1;
                            if (o9Var != null) {
                                this.O1.j(o9Var, z3, true);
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
                        o9 o9Var22 = new o9(getParentActivity(), this.currentAccount);
                        this.Q1 = o9Var22;
                        this.O1.addView(o9Var22);
                    }
                    o9Var = this.Q1;
                    if (o9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            o9Var = this.Q1;
            if (o9Var != null) {
            }
        }
        z = false;
        ek3Var = this.K3;
        zn0Var = this.b;
        if (ek3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                vffVar = this.S1;
                if (vffVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.O1.j(this.R1, z, true);
        S2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final float B3() {
        return -pm.Y1(this.b.e, pm.M(4.0f), pm.M(48.0f));
    }

    public final /* synthetic */ void B4() {
        gg7.w1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        A5();
    }

    public final void B5() {
        u98 u98Var;
        fl3 fl3Var;
        try {
            uj3 uj3Var = this.G1;
            if (uj3Var != null && uj3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(ave.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ave.s8));
            }
            yk3 yk3Var = this.D0;
            int i = 0;
            if (yk3Var != null && (yk3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.D() ? ave.pi : ave.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.P(getThemedColor(ave.K8), false);
                    this.actionBar.P(getThemedColor(ave.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(ave.X5));
                }
                H5();
            }
            if (this.i0 != null) {
                while (true) {
                    il3[] il3VarArr = this.i0;
                    if (i >= il3VarArr.length) {
                        break;
                    }
                    il3 il3Var = il3VarArr[i];
                    if (il3Var != null && (fl3Var = il3Var.a) != null) {
                        fl3Var.setGlowColor(getThemedColor(ave.X5));
                    }
                    i++;
                }
            }
            sk3 sk3Var = this.G0;
            if (sk3Var != null && (u98Var = sk3Var.e0) != null) {
                u98Var.setGlowColor(getThemedColor(ave.X5));
            }
            wj3 wj3Var = this.H1;
            if (wj3Var != null) {
                wj3Var.setScrimViewBackgroundColor(getThemedColor(ave.X5));
            }
            wj5 wj5Var = this.t0;
            if (wj5Var != null) {
                wj5Var.i(getThemedColor(ave.oj));
            }
            wj5 wj5Var2 = this.u0;
            if (wj5Var2 != null) {
                wj5Var2.i(getThemedColor(ave.oj));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final t8b C3() {
        return getMessagesController().S1();
    }

    public final /* synthetic */ void C4() {
        gg7.w1(this.currentAccount).A4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        A5();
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
    public final void C5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        mf7 mf7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        ek3 ek3Var = this.K3;
        if (ek3Var == null || !ek3Var.c()) {
            wx5 wx5Var = this.P0;
            String str = null;
            if (wx5Var != null) {
                wx5Var.v();
                this.P0 = null;
            }
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            zn0 zn0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.D0.getVisibility() != 8) {
                    this.D0.setIsEditing(false);
                    m5(false);
                    this.s3 = false;
                    if (this.r3) {
                        this.r3 = false;
                        this.i0[0].setTranslationX(0.0f);
                        this.i0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.i0[0].h != this.D0.getDefaultTabId()) {
                        this.i0[0].h = this.D0.getDefaultTabId();
                        rj3 rj3Var = this.i0[0].d;
                        rj3Var.h = 0;
                        rj3Var.f();
                        il3 il3Var = this.i0[0];
                        il3Var.s = this.W0;
                        il3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    il3 il3Var2 = this.i0[1];
                    il3Var2.h = 0;
                    rj3 rj3Var2 = il3Var2.d;
                    rj3Var2.h = 0;
                    rj3Var2.f();
                    il3 il3Var3 = this.i0[1];
                    il3Var3.s = this.W0;
                    il3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            zn0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        il3[] il3VarArr = this.i0;
                        if (i >= il3VarArr.length) {
                            break;
                        }
                        il3 il3Var4 = il3VarArr[i];
                        if (il3Var4.s == 0 && il3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
                            this.i0[i].c.g1(1, (int) this.R);
                        }
                        this.i0[i].a.setScrollingTouchSlop(0);
                        this.i0[i].a.requestLayout();
                        this.i0[i].requestLayout();
                        i++;
                    }
                    this.D0.P = -1;
                    r5 = 0;
                }
            } else if (z || this.D0.getVisibility() != 0) {
                boolean z8 = this.D0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.D0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.a4 != null) ? false : z2;
                    if (!this.v3) {
                        zn0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.D0.getCurrentTabId();
                int currentTabStableId = this.D0.getCurrentTabStableId();
                if (currentTabId == this.D0.getDefaultTabId() || currentTabId < V0.size()) {
                    objArr = false;
                } else {
                    this.D0.P = -1;
                    objArr = true;
                }
                yk3 yk3Var = this.D0;
                yk3Var.h.clear();
                yk3Var.o0.clear();
                yk3Var.q0.clear();
                yk3Var.r0.clear();
                yk3Var.s0.clear();
                yk3Var.t0.clear();
                yk3Var.Q = 0;
                int size2 = V0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((mf7) V0.get(i2)).d()) {
                        this.D0.b(i2, 0, rf6.M0(2131750730, str), null, false, true, ((mf7) V0.get(i2)).p);
                        z5 = z6;
                    } else {
                        mf7 mf7Var2 = (mf7) V0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, mf7Var2.o, mf7Var2.b, mf7Var2.c, mf7Var2.n, false, ((mf7) V0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.D0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            yk3 yk3Var2 = this.D0;
                            if (yk3Var2.k(yk3Var2.p0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.D0.p0.get(this.i0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.i0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    il3[] il3VarArr2 = this.i0;
                    if (i3 >= il3VarArr2.length) {
                        break;
                    }
                    if (il3VarArr2[i3].h >= V0.size()) {
                        this.i0[i3].h = V0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                yk3 yk3Var3 = this.D0;
                yk3Var3.J.setItemAnimator(z8 ? yk3Var3.x0 : null);
                yk3Var3.M.f();
                if (isEmpty) {
                    x5(z10);
                }
                yk3 yk3Var4 = this.D0;
                int currentTabId2 = yk3Var4.getCurrentTabId();
                ArrayList arrayList = yk3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((mi4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((mi4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    yk3 yk3Var5 = this.D0;
                    ArrayList arrayList2 = yk3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        yk3Var5.i((mi4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            z5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (mf7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < V0.size(); i6++) {
                    mf7 mf7Var3 = (mf7) V0.get(i6);
                    if (mf7Var3 == null || mf7Var3.a != mf7Var.a) {
                    }
                }
                z3 = false;
                x5(false);
                P5(-1, this.D0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            P5(-1, this.D0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(true, 2);
            cl3 cl3Var = (cl3) this.fragmentView;
            cl3Var.removeView(undoViewArr[0]);
            cl3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        gg7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
        A5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        sk3 sk3Var;
        boolean z4;
        trf trfVar;
        if (!this.v3 || this.q2 || (sk3Var = this.G0) == null) {
            return;
        }
        ArrayList<yj4> currentSearchFilters = sk3Var.getCurrentSearchFilters();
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
                this.f0.M1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.f0.M1(null, null, false);
                }
                if (!z3) {
                    this.f0.getAdapter().f();
                }
                trfVar = this.e0;
                if (trfVar != null) {
                    trfVar.c(z4, true);
                }
                this.f0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        trfVar = this.e0;
        if (trfVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final mf7 E3() {
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null && il3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (mf7) V0.get(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        il3 il3Var;
        if (this.W0 != 0) {
            return;
        }
        xi3 xi3Var = this.T3;
        pm.r(xi3Var);
        pm.i3(xi3Var, 500L);
        il3[] il3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        fl3 fl3Var = (il3VarArr == null || (il3Var = il3VarArr[0]) == null) ? null : il3Var.a;
        if (pm.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        r7g r7gVar = this.S3;
        if (fl3Var != null && !this.v3 && fl3Var.getScrollState() == 0) {
            le9 le9Var = sc4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof hn6) && ((hn6) eVar).j0() == this) {
                        e = sc4.e(eVar) && !sc4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = fl3Var.getPaddingTop() + this.R;
                            float height = fl3Var.getHeight() - fl3Var.getPaddingBottom();
                            i = 0;
                            while (i < fl3Var.getChildCount()) {
                                View childAt = fl3Var.getChildAt(i);
                                if ((childAt instanceof hh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((hh3) childAt).getDialogId();
                                    qub qubVar = (qub) getMessagesController().W.f(dialogId);
                                    if (qubVar != null && qubVar.unread_count > 0) {
                                        f = height;
                                        if (gd2.V(getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                            int i6 = qubVar.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    z77 z77Var = (z77) obj;
                                                    if (z77Var.j1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, z77Var.j1());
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
                            Object obj2 = r7gVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) r7gVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    r7gVar.n(uptimeMillis, jArr3);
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
                            r7gVar.J();
                            r7gVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = sc4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = fl3Var.getPaddingTop() + this.R;
                float height2 = fl3Var.getHeight() - fl3Var.getPaddingBottom();
                i = 0;
                while (i < fl3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = r7gVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                r7gVar.J();
                r7gVar.d = linkedHashMap2;
                return;
            }
        }
        r7gVar.J();
    }

    public final void E5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        ds4 ds4Var = this.x0;
        if (ds4Var != null) {
            ds4Var.setTranslationY(f);
        }
        ds4 ds4Var2 = this.y0;
        if (ds4Var2 != null) {
            ds4Var2.setTranslationY(f - pm.M(52.0f));
            wj5 wj5Var = this.t0;
            if (wj5Var != null) {
                wj5Var.setTranslationY(f - pm.M(52.0f));
            }
        }
    }

    @Override // gn6
    public final k45 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        gg7 messagesController = getMessagesController();
        messagesController.getClass();
        return oia.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        ds4 ds4Var = this.x0;
        if (ds4Var != null) {
            ds4Var.e(z3, z);
        }
        ds4 ds4Var2 = this.y0;
        if (ds4Var2 != null) {
            ds4Var2.e(z3, z);
        }
    }

    @Override // ka4
    public final void G0(float f, int i) {
        t7 t7Var;
        if (i != 3 || (t7Var = this.p0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (oia.o() != 0) {
            gkd gkdVar = cw6.e0(this.currentAccount).H;
            String w0 = PremiumPreviewFragment.w0(2);
            if (gkdVar != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= gkdVar.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (gkdVar.video_sections.get(i2).equals(w0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    le4.I(this.currentAccount).a0(gkdVar.videos.get(i2), gkdVar, 3, 0);
                }
            }
        }
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void G4(long j) {
        long j2 = j;
        qub qubVar = (qub) getMessagesController().W.f(j2);
        int i = 0;
        if (qubVar instanceof fvb) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(qubVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((qub) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], qubVar)) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    }
                    if (((qub) this.W1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    c5(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().z2(j2) || getMessagesController().G2(j2)) {
            gg7 messagesController = getMessagesController();
            wi7 messagesStorage = messagesController.getMessagesStorage();
            id7 id7Var = new id7(messagesController, j2);
            tq3 tq3Var = messagesStorage.a;
            bf2 bf2Var = new bf2((Object) messagesStorage, j2, (Object) id7Var, (byte) 5);
            j2 = j2;
            tq3Var.b(bf2Var);
        }
        getMessagesController().z3(j2, 0L);
        gg7 messagesController2 = getMessagesController();
        int i5 = qubVar.top_message;
        messagesController2.u3(j2, i5, i5, qubVar.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5(boolean z, boolean z2) {
        boolean z3;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().K.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().V(((z77) getDownloadController().K.get(i)).W0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().M.size() > 0 || z3 || (this.k0.getVisibility() == 0 && this.k0.getAlpha() == 1.0f && !z2)) {
                    this.m0 = true;
                } else {
                    this.m0 = false;
                }
                a3();
                boolean z4 = a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.i2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.s0.setSubtext(rf6.M0(z4 ? z5 ? 2131748214 : 2131748213 : 2131748212, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof hh3) {
                ((hh3) view).a0(false, true);
            } else if (view instanceof f09) {
                ((f09) view).u(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof hh3) {
            ((hh3) view).a0(true, true);
        } else if (view instanceof f09) {
            ((f09) view).u(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ze0 ze0Var = this.j1;
        if (ze0Var != null) {
            ze0Var.c(true, 0.0f);
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            yk3Var.c(ave.E8, ave.C8, ave.D8, ave.F8, ave.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        f5(-x3());
        byte b = 0;
        int i = 0;
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i >= il3VarArr.length) {
                break;
            }
            il3 il3Var = il3VarArr[i];
            if (il3Var != null) {
                il3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, pm.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new zi3(this, max, (byte) 1));
        this.A3.addListener(new nk3(this, max, b));
        this.A3.setInterpolator(t43.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                mf7 mf7Var = (mf7) arrayList.get(i2);
                yh4.H0(mf7Var, mf7Var.g, mf7Var.b, mf7Var.c, mf7Var.n, mf7Var.m, mf7Var.h, mf7Var.i, mf7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().C4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        z5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i3 >= il3VarArr2.length) {
                    break;
                }
                il3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = gg7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        Q5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (gd2.K(false, r6) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(iqb iqbVar, s8d s8dVar) {
        Boolean bool;
        Boolean bool2;
        if (iqbVar != null) {
            boolean V = gd2.V(iqbVar);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || iqbVar.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().D2(iqbVar, s8dVar) || gd2.b(iqbVar)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == gd2.c0(iqbVar)) && ((this.K.user_admin_rights == null || getMessagesController().F3(iqbVar, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().F3(iqbVar, s8dVar, this.K.bot_admin_rights) || gd2.w(4, iqbVar)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? ave.p8 : ave.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = ave.s8;
        aVar.L(en2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(en2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(en2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? ave.n8 : ave.H8), getThemedColor(ave.t8)), false);
    }

    @Override // kn4
    public final List I() {
        return Arrays.asList(new jn4(rf6.M0(2131751571, null)), new jn4(rf6.M0(2131751999, null), new li3(this, (byte) 28)), new jn4(rf6.M0(2131751572, null), new li3(this, (byte) 29)));
    }

    public final void I2(yj4 yj4Var) {
        sk3 sk3Var;
        if (!this.v3 || (sk3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = sk3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (yj4Var.b((yj4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(yj4Var);
        xk3 xk3Var = this.b0;
        xk3Var.K.add(yj4Var);
        xk3Var.N = r1.size() - 1;
        xk3Var.f();
        this.b0.r.getText().clear();
        D5(true, null, null, false, true);
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (z && this.g2) {
            return;
        }
        this.d4 = z;
        F5(true);
        if (z) {
            wj5 wj5Var = this.t0;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = this.u0;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
            }
        }
    }

    public final boolean I4(s8d s8dVar) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (s8dVar == null || iif.B(s8dVar) || iif.z(s8dVar)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != s8dVar.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == s8dVar.premium;
    }

    public final void I5() {
        jia jiaVar;
        uj3 uj3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (uj3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        J5();
        if (arrayList.isEmpty()) {
            String M0 = rf6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745192, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.S(M0, true, 350L, t43.h);
            }
            if (this.G1.getTag() != null) {
                this.G1.S0(false, false, false);
                this.G1.W();
                this.G1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.G1.getTag() == null) {
                if (!G3() && this.J2 == null) {
                    this.G1.setFieldText("");
                }
                this.G1.setTag(1);
                if (!this.f4 && (jiaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = rf6.M0(2131744952, null);
                    jiaVar.j();
                    jiaVar.J = M02;
                    ((kpa) jiaVar.a[0].f).l(M02, false);
                    d5a d5aVar = new d5a(jiaVar, (byte) 17);
                    jiaVar.K = d5aVar;
                    pm.i3(d5aVar, 1000L);
                }
            }
            this.H1.g(Math.max(1, arrayList.size()), true);
            int i = this.X0 + (!TextUtils.isEmpty(this.G1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long Q1 = getMessagesController().Q1(longValue);
                if (Q1 <= 0 && longValue > 0) {
                    Q1 = nth.j(getMessagesController().R2(longValue));
                }
                j += Q1;
            }
            this.H1.i(i, j, true);
            this.G1.S2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(rf6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.S(rf6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, t43.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && gu7.z0(parentActivity)) {
                if (z) {
                    showDialog(new gu7(parentActivity, !l6i.a(), new yi3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    bf bfVar = sk.v(parentActivity, new ki3(this, b)).a;
                    this.Y1 = bfVar;
                    showDialog(bfVar);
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
            } else if ((i <= 28 || n21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.E0) {
                this.E0 = false;
                n5();
            }
        }
    }

    public final void J4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        sy0 j = qp8.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, oia.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? rf6.M0(2131748288, null) : null, rf6.M0(oia.m1 ? 2131746777 : 2131748966, null)};
        n40 n40Var = new n40(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = n40Var;
        showDialog(j);
    }

    public final void J5() {
        jia jiaVar = this.L2;
        if (jiaVar != null) {
            int i = this.currentAccount;
            jiaVar.h(i);
            jiaVar.d = zhf.h(l5.a(i).a).e();
            ArrayList arrayList = jiaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            gy3 gy3Var = jiaVar.a[0];
            if (jiaVar.b == 1) {
                ((kpa) gy3Var.e).l(jiaVar.c(gy3Var), false);
            }
        }
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                jia jiaVar = new jia(getParentActivity(), getResourceProvider());
                this.L2 = jiaVar;
                byte b = 11;
                jiaVar.setLayoutClickListener(new qi3(this, b));
                this.L2.setOnModeChangeListener(new ri3(this, b));
                uj3 uj3Var = this.G1;
                jia jiaVar2 = this.L2;
                if (jiaVar2 == null) {
                    uj3Var.getClass();
                } else {
                    uj3Var.y2 = jiaVar2;
                    uj3Var.addView(jiaVar2, 0, g2i.e(-1, 48, 51));
                    uj3Var.Y3 = false;
                    uj3Var.U();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L2.getLayoutParams();
                layoutParams.rightMargin = -this.G1.getPaddingRight();
                this.L2.setLayoutParams(layoutParams);
            }
            if (G3()) {
                this.L2.i(this.currentAccount, this.I2);
            } else {
                String str = this.J2;
                if (str != null) {
                    jia jiaVar3 = this.L2;
                    jiaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        jiaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        jia jiaVar4 = this.L2;
                        jiaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            jiaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(rf6.M0(G3() ? 2131754447 : 2131744985, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.t2(false, false);
            }
            J5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K3(int i) {
        ts3 ts3Var;
        if (Build.VERSION.SDK_INT < 31 || (ts3Var = this.u4) == null) {
            return;
        }
        if (o3h.a(i, 4)) {
            int M = pm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - pm.M(8.0f);
            int M2 = measuredHeight - pm.M(56.0f);
            int M3 = pm.M(this.O ? 81.0f : 0.0f) + pm.M(48.0f) + this.actionBar.getMeasuredHeight();
            yk3 yk3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((yk3Var == null || yk3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            ml3 ml3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((ml3Var == null || ml3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), pm.Y1(this.b.e, sumHeightOfAllVisibleChild, pm.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, a3i.e(262144) ? 0.0f : -pm.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, a3i.e(262144) ? 0.0f : -pm.M(48.0f));
                }
                ts3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            ts3Var.g(z ? 2 : 1, this.D4);
        }
        ts3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void K4(View view, int i, qb9 qb9Var) {
        qb9 qb9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        z77 z77Var;
        long j2;
        long j3;
        e1a e1aVar;
        ek3 ek3Var;
        long j4;
        long j5;
        int i5;
        z77 z77Var2;
        long E;
        long j6;
        long j7;
        iqb O0;
        boolean z2;
        sk3 sk3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = qb9Var instanceof ul3;
            if (z3) {
                ul3 ul3Var = (ul3) qb9Var;
                int i8 = ul3Var.h;
                if (i8 == 7 || i8 == 8) {
                    mf7 mf7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (mf7Var != null) {
                        i6 = mf7Var.a;
                        J = ul3Var.J(i);
                        if (this.H2 == null && ul3Var.n && qb9Var.d(i) == 21) {
                            this.H2.w(this);
                            return;
                        }
                        if (J instanceof s8d) {
                            if (J instanceof iqb) {
                                j9 = ((iqb) J).id;
                            } else if (J instanceof qub) {
                                qub qubVar = (qub) J;
                                i7 = qubVar.folder_id;
                                if (qubVar instanceof gvb) {
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((gvb) qubVar).folder.id);
                                    presentFragment(new jl3(bundle));
                                    return;
                                }
                                j8 = qubVar.id;
                                if (this.actionBar.E(null)) {
                                    q5(j8, view);
                                    return;
                                }
                                qb9Var2 = qb9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                z77Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof brc) {
                                j9 = ((brc) J).chat_id;
                            } else if (J instanceof frc) {
                                j8 = ((frc) J).user_id;
                            } else {
                                if (!(J instanceof crc)) {
                                    if (J instanceof drc) {
                                        rzc rzcVar = ((drc) J).set.set;
                                        a7c a7cVar = new a7c();
                                        a7cVar.id = rzcVar.id;
                                        a7cVar.access_hash = rzcVar.access_hash;
                                        showDialog(new l7b(getParentActivity(), this, a7cVar, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                crc crcVar = (crc) J;
                                qb9Var2 = qb9Var;
                                bsb bsbVar = crcVar.chat_invite;
                                iqb iqbVar = bsbVar.chat;
                                if (iqbVar == null) {
                                    if (bsbVar.channel) {
                                    }
                                    String str = crcVar.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new wz5(getParentActivity(), bsbVar, str, this, null));
                                    return;
                                }
                                if (gd2.T(iqbVar)) {
                                    iqbVar = bsbVar.chat;
                                }
                                String str2 = crcVar.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new wz5(getParentActivity(), bsbVar, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                z77Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((s8d) J).id;
                        }
                        qb9Var2 = qb9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        z77Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = ul3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof s8d) {
                }
                qb9Var2 = qb9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                z77Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                qb9Var2 = qb9Var;
                sk3 sk3Var2 = this.G0;
                if (sk3Var2 == null || qb9Var2 != (e1aVar = sk3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    z77Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = e1aVar.I(i);
                    z = this.G0.h0.N(i);
                    if (I instanceof s8d) {
                        s8d s8dVar = (s8d) I;
                        E = s8dVar.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = s8dVar;
                        }
                    } else if (I instanceof iqb) {
                        iqb iqbVar2 = (iqb) I;
                        E = -iqbVar2.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = iqbVar2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = nth.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof z77) {
                            z77Var2 = (z77) I;
                            long E0 = z77.E0(z77Var2.k);
                            int j1 = z77Var2.j1();
                            j = 0;
                            j5 = gd2.c0(getMessagesController().O0(Long.valueOf(-E0))) ? z77.j2(z77Var2.K1, z77Var2.k, true, false) : 0L;
                            sk3 sk3Var3 = this.G0;
                            if (sk3Var3 != null) {
                                e1a e1aVar2 = sk3Var3.h0;
                                e1aVar2.n0.a(e1aVar2.d0);
                            }
                            i5 = j1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                sk3 sk3Var4 = this.G0;
                                if (sk3Var4 != null && !sk3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    kp7 kp7Var = new kp7(this, getParentActivity());
                                    kp7Var.C0(str3, true);
                                    kp7Var.show();
                                }
                            } else if (I instanceof rv2) {
                                rv2 rv2Var = (rv2) I;
                                sk.u(this, rv2Var.i, rv2Var.j, (String) rv2Var.e.get(0));
                            } else if ((I instanceof fyb) && (ek3Var = this.K3) != null && (ek3Var.getFragment() instanceof l6f)) {
                                j4 = -((l6f) this.K3.getFragment()).a;
                                j5 = ((fyb) I).id;
                                i5 = 0;
                                z77Var2 = null;
                            }
                            i5 = 0;
                            z77Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.D()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                q5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        z77Var = z77Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    z77Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    z77Var = z77Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (R5(j3)) {
                        if ((!getMessagesController().z2(j3) && !getMessagesController().r2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    sk3 sk3Var5 = this.G0;
                                    if (sk3Var5 != null && qb9Var2 == sk3Var5.h0) {
                                        this.actionBar.t(true);
                                        t3(j3, H2);
                                    }
                                    I5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().r2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            jl3 jl3Var = new jl3(bundle2);
                            jl3Var.c3 = this;
                            jl3Var.H2 = this.H2;
                            presentFragment(jl3Var);
                            return;
                        }
                        if (!this.r2 || ((!getMessagesController().z2(j3) || O3(j3)) && !getMessagesController().G2(j3))) {
                            r3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.W0 == 1);
                        bundle3.putBoolean("quote", this.S0);
                        bundle3.putBoolean("reply_to", this.R0);
                        l6f l6fVar = new l6f(bundle3);
                        l6fVar.P0 = this;
                        presentFragment(l6fVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (nth.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (nth.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (O0 = getMessagesController().O0(Long.valueOf(-j3))) == null || O0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -O0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.c2;
                    if (tLObject != null) {
                        sk3 sk3Var6 = this.G0;
                        if (sk3Var6 != null) {
                            sk3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (rf6.a0 || this.o2 || (pm.S1() && i2 != 0) || !a3i.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (pm.S1() && ((!getMessagesController().z2(j3) || !z4) && this.u2.a == j3 && ((sk3Var = this.G0) == null || qb9Var2 != sk3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (vp1.n(1, fragmentStack) instanceof wu1)) {
                            ((wu1) vp1.n(1, fragmentStack)).ua();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.u0.k(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.u0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                sk3 sk3Var7 = this.G0;
                if (sk3Var7 != null && sk3Var7.E0) {
                    sk3Var7.Q(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", zhf.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    nla nlaVar = this.H0;
                    if (nlaVar == null) {
                        nlaVar = new nla(this);
                        this.H0 = nlaVar;
                    }
                    presentFragment(new jq6(bundle5, nlaVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(ws7.s, new Object[0]);
                        wu1 wu1Var = new wu1(bundle4);
                        J3(wu1Var, z77Var);
                        presentFragment(wu1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    iqb O02 = getMessagesController().O0(Long.valueOf(-j3));
                    qub U0 = getMessagesController().U0(j3);
                    boolean V = gd2.V(O02);
                    boolean z5 = U0 != null && U0.view_forum_as_messages;
                    int b = (this.d3 == j || O02 == null) ? 0 : qoh.b(this.currentAccount, -O02.id);
                    if (b == 3) {
                        showDialog(new wz5(getParentActivity(), O02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        os2.v(null, V ? 2131751853 : 2131751850, j41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (O02 == null || !(((z2 = O02.monoforum) || O02.forum) && j6 == j)) {
                        if (gd2.Y(O02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", O02.id);
                            presentFragment(new jl3(bundle6));
                            return;
                        }
                        wu1 wu1Var2 = new wu1(bundle4);
                        if (j6 != j) {
                            xq4.a(wu1Var2, vi7.a(j3, j6));
                        }
                        if (z3 && nth.D(j3) && getMessagesController().W.f(j3) == null) {
                            cw6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.q1();
                            if (document != null) {
                                wu1Var2.ka = document;
                                wu1Var2.la = true;
                            }
                        }
                        if (pm.S1()) {
                            ek3 ek3Var2 = this.K3;
                            if (ek3Var2.a != null) {
                                ek3Var2.a();
                            }
                        }
                        J3(wu1Var2, z77Var);
                        presentFragment(wu1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !gd2.A(this.currentAccount, O02, 24));
                        wu1 wu1Var3 = new wu1(bundle4);
                        J3(wu1Var3, z77Var);
                        presentFragment(wu1Var3);
                        return;
                    }
                    if (gd2.a(O02)) {
                        wu1 wu1Var4 = new wu1(bundle4);
                        xq4.a(wu1Var4, vi7.a(-O02.id, getMessagesController().d4.getLong(zo6.n(O02.id, "forumlasttopic"), 1L)));
                        presentFragment(wu1Var4);
                        return;
                    }
                    if (!a3i.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new l6f(bundle4));
                            return;
                        }
                        wu1 wu1Var5 = new wu1(bundle4);
                        J3(wu1Var5, z77Var);
                        presentFragment(wu1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new l6f(bundle4));
                            return;
                        }
                        wu1 wu1Var6 = new wu1(bundle4);
                        J3(wu1Var6, z77Var);
                        presentFragment(wu1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        wu1 wu1Var7 = new wu1(bundle4);
                        J3(wu1Var7, z77Var);
                        presentFragment(wu1Var7);
                        return;
                    }
                    ek3 ek3Var3 = this.K3;
                    lk3 lk3Var = ek3Var3.a;
                    if (lk3Var == null || (-lk3Var.a) != j3) {
                        fl3 fl3Var = this.i0[0].a;
                        fl3Var.z3 = 0.0f;
                        fl3Var.A3 = fl3Var.y3;
                        fl3Var.B3 = fl3Var.s3 != 0.0f;
                        lk3 lk3Var2 = new lk3(bundle4);
                        lk3Var2.Q0 = this;
                        final ek3 ek3Var4 = this.K3;
                        fo5 parentLayout = getParentLayout();
                        ep epVar = ek3Var4.n;
                        if (!ek3Var4.r) {
                            ek3Var4.x = parentLayout;
                            lk3Var2.onFragmentCreate();
                            lk3Var2.setInPreviewMode(true);
                            lk3Var2.setParentLayout(parentLayout);
                            View performCreateView = lk3Var2.performCreateView(ek3Var4.getContext());
                            lk3Var2.onResume();
                            ek3Var4.b = performCreateView;
                            ek3Var4.addView(performCreateView);
                            final lk3 lk3Var3 = ek3Var4.a;
                            kna knaVar = lk3Var2.e;
                            ek3Var4.c = knaVar;
                            ek3Var4.addView(knaVar);
                            ek3Var4.a = lk3Var2;
                            jq9.U = j;
                            jq9.U = -lk3Var2.a;
                            if (lk3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = lk3Var2.getActionBar();
                                ek3Var4.d = actionBar;
                                ek3Var4.addView(actionBar);
                                ek3Var4.d.i1 = new jj9(ek3Var4, (byte) 10);
                            }
                            if (lk3Var3 != null) {
                                final lk3 lk3Var4 = ek3Var4.a;
                                if (oia.c()) {
                                    ata ataVar = ek3Var4.y;
                                    if (ataVar != null) {
                                        ataVar.d();
                                    }
                                    lk3Var4.onTransitionAnimationStart(true, false);
                                    ek3Var4.I = lk3Var3;
                                    ek3Var4.w = true;
                                    epVar.d();
                                    ata ataVar2 = new ata(new dn4(0.0f));
                                    ek3Var4.y = ataVar2;
                                    ataVar2.m = vp1.k(1000.0f, 400.0f, 1.0f);
                                    jq9.f(lk3Var3, lk3Var4, 0.0f);
                                    ek3Var4.y.b(new e30(ek3Var4, (byte) 13));
                                    ek3Var4.y.a(new pu3() { // from class: hq9
                                        @Override // pu3
                                        public final void a(ata ataVar3, boolean z6, float f, float f2) {
                                            ek3 ek3Var5 = ek3.this;
                                            if (ek3Var5.y == null) {
                                                return;
                                            }
                                            ek3Var5.y = null;
                                            lk3 lk3Var5 = lk3Var4;
                                            lk3Var5.onTransitionAnimationEnd(true, false);
                                            lk3 lk3Var6 = lk3Var3;
                                            jq9.f(lk3Var6, lk3Var5, 1.0f);
                                            ek3Var5.w = false;
                                            ek3Var5.I = null;
                                            lk3Var6.onPause();
                                            lk3Var6.onFragmentDestroy();
                                            ek3Var5.removeView(lk3Var6.getFragmentView());
                                            ek3Var5.removeView(lk3Var6.getActionBar());
                                            ek3Var5.n.e();
                                        }
                                    });
                                    ek3Var4.y.h();
                                } else {
                                    lk3Var4.onTransitionAnimationStart(true, false);
                                    lk3Var4.onTransitionAnimationEnd(true, false);
                                    jq9.f(lk3Var3, lk3Var4, 1.0f);
                                    ek3Var4.w = false;
                                    ek3Var4.I = null;
                                    lk3Var3.onPause();
                                    lk3Var3.onFragmentDestroy();
                                    ek3Var4.removeView(lk3Var3.getFragmentView());
                                    ek3Var4.removeView(lk3Var3.getActionBar());
                                    epVar.e();
                                }
                            } else if (!ek3Var4.f) {
                                ek3Var4.f = true;
                                if (oia.c()) {
                                    epVar.d();
                                    ek3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ek3Var4.e = 0.0f;
                                    ek3Var4.e(true);
                                    ek3Var4.g();
                                    lk3Var2.onTransitionAnimationStart(true, false);
                                    ek3Var4.h.addUpdateListener(new gv8(ek3Var4, (byte) 19));
                                    ek3Var4.h.addListener(new j68((Object) ek3Var4, (Object) lk3Var2, (byte) 14));
                                    ek3Var4.h.setDuration(250L);
                                    ek3Var4.h.setInterpolator(t43.f);
                                    ek3Var4.h.setStartDelay(oia.o() >= 2 ? 50L : 150L);
                                    ek3Var4.h.start();
                                } else {
                                    ek3Var4.e(true);
                                    lk3Var2.onTransitionAnimationStart(true, false);
                                    lk3Var2.onTransitionAnimationEnd(true, false);
                                    ek3Var4.e = 1.0f;
                                    ek3Var4.g();
                                    ek3Var4.d(false);
                                }
                            }
                            lk3Var2.setPreviewDelegate(new s09((Object) ek3Var4, (byte) 20));
                            WeakHashMap weakHashMap = fqf.a;
                            vpf.c(ek3Var4);
                        }
                    } else {
                        ek3Var3.a();
                    }
                    sk3 sk3Var8 = this.G0;
                    if (sk3Var8 != null) {
                        sk3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5(boolean z) {
        boolean z2;
        if (this.p0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().K;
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
            z77 z77Var = (z77) obj;
            if (z77Var.I0() != null && z77Var.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().L;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            z77 z77Var2 = (z77) obj2;
            if (z77Var2.I0() != null && z77Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().R3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return rf6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(rf6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? nth.k(i2, longValue) : nth.r(i2, longValue));
            }
        }
        return rf6.a0(null, null, 2131744962, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, qb9 qb9Var) {
        e1a e1aVar;
        e1a e1aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof hm3) && qb9Var.d(i) != 21) {
            if (!this.actionBar.D() && !pm.S1() && !this.q2 && (view instanceof hh3)) {
                hh3 hh3Var = (hh3) view;
                if (!getMessagesController().z2(hh3Var.getDialogId()) && !this.K3.c() && hh3Var.X(f)) {
                    return l5(hh3Var);
                }
            }
            ek3 ek3Var = this.K3;
            if (ek3Var == null || !ek3Var.c()) {
                sk3 sk3Var = this.G0;
                char c = 1;
                if (sk3Var != null && qb9Var == (e1aVar2 = sk3Var.h0)) {
                    Object I = e1aVar2.I(i);
                    sk3 sk3Var2 = this.G0;
                    if (!sk3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = rf6.M0(2131751977, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        if (I instanceof iqb) {
                            iqb iqbVar = (iqb) I;
                            if (iqbVar.monoforum) {
                                bfVar.X = rf6.a0("ClearSearchSingleChatAlertText", null, 2131751976, xq4.i(this.currentAccount, iqbVar, false));
                            } else {
                                bfVar.X = rf6.a0("ClearSearchSingleChatAlertText", null, 2131751976, iqbVar.title);
                            }
                            E = -iqbVar.id;
                        } else if (I instanceof s8d) {
                            s8d s8dVar = (s8d) I;
                            if (s8dVar.id == getUserConfig().n) {
                                bfVar.X = rf6.a0("ClearSearchSingleChatAlertText", null, 2131751976, rf6.M0(2131745430, null));
                            } else {
                                bfVar.X = rf6.a0("ClearSearchSingleUserAlertText", null, 2131751974, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                            }
                            E = s8dVar.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            s8d b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            bfVar.X = rf6.a0("ClearSearchSingleUserAlertText", null, 2131751974, uv2.m(0, b2.first_name, b2.last_name));
                            E = nth.E(r14.id);
                        }
                        alertDialog$Builder.j(rf6.M0(2131751978, null), new g02((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, getResourceProvider());
                        }
                        return true;
                    }
                    sk3Var = sk3Var2;
                }
                if (sk3Var == null || qb9Var != (e1aVar = sk3Var.h0)) {
                    Object J = ((ul3) qb9Var).J(i);
                    if (J instanceof qub) {
                        qub qubVar = (qub) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && R5(qubVar.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().z2(qubVar.id)) {
                                    H2(qubVar.id, view);
                                    I5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -qubVar.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                l6f l6fVar = new l6f(bundle);
                                l6fVar.P0 = this;
                                presentFragment(l6fVar);
                                return false;
                            }
                        } else {
                            if (qubVar instanceof gvb) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.D() || !P3(qubVar)) {
                                q5(qubVar.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, qb9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof f09) || e1aVar.N(i)) ? 0L : ((f09) view).getDialogId();
                    if (dialogId != 0) {
                        q5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5(s8d s8dVar, boolean z) {
        cn cnVar;
        bk3 bk3Var = this.I0;
        byte b = 0;
        cn cnVar2 = null;
        if (bk3Var != null && (cnVar = bk3Var.e0) != null && bk3Var.u0 != null) {
            Long i = iif.i(s8dVar);
            if (i != null) {
                boolean z2 = s8dVar.emoji_status instanceof twb;
                cnVar.j(i.longValue(), z);
                cnVar.m(z2, z);
            } else {
                if (s8dVar != null) {
                    gg7.w1(bk3Var.f);
                    if (gg7.J2(s8dVar)) {
                        if (bk3Var.R0 == null) {
                            bk3Var.R0 = bk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            bk3Var.R0 = new bi3(bk3Var.R0, pm.M(18.0f), pm.M(18.0f), b);
                        }
                        Drawable drawable = bk3Var.R0;
                        int i2 = ave.ii;
                        jl3 jl3Var = bk3Var.i0;
                        bwe.x(bk3Var, drawable, i2, jl3Var != null ? jl3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        cnVar.g(bk3Var.R0, z);
                        cnVar.m(false, z);
                    }
                }
                cnVar.g(null, z);
                cnVar.m(false, z);
            }
            cnVar.k(Integer.valueOf(bk3Var.f(ave.ii)));
            bk3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = iif.i(s8dVar);
        this.G3 = null;
        if (i3 != null) {
            boolean z3 = s8dVar.emoji_status instanceof twb;
            this.I3.j(i3.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((twb) s8dVar.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new qi3(this, (byte) 2));
            q5a.r(this.currentAccount);
        } else {
            if (s8dVar != null) {
                gg7.w1(this.currentAccount);
                if (gg7.J2(s8dVar)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new bi3(this.P3, pm.M(18.0f), pm.M(18.0f), (byte) 1);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(ave.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new qi3(this, (byte) 3));
                    q5a.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        cn cnVar3 = this.I3;
        int i4 = ave.ii;
        cnVar3.k(Integer.valueOf(getThemedColor(i4)));
        no noVar = this.J3;
        if (noVar != null) {
            noVar.setColor(getThemedColor(i4));
        }
        gk3 gk3Var = this.Q0;
        if (gk3Var == null || !(gk3Var.getContentView() instanceof q5a)) {
            return;
        }
        kpa titleTextView = this.actionBar.getTitleTextView();
        q5a q5aVar = (q5a) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            cn cnVar4 = this.I3;
            if (rightDrawable == cnVar4) {
                cnVar2 = cnVar4;
            }
        }
        q5aVar.x(cnVar2, titleTextView);
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + pm.M(9.0f) + pm.M(7.0f) + pm.M(2.0f));
        }
        long j = this.d3;
        int i = this.p4;
        return j != 0 ? pm.M(72.0f) + i : i + this.r4;
    }

    public final boolean M3() {
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (zhf.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new m03((byte) 12));
        wx5 K = wx5.K(this, view);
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
                int i3 = ave.c6;
                Drawable W = ave.W(getThemedColor(i3), 0, 0);
                xve M = bwe.M(i3);
                wue resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                bwe.j(linearLayout, W, null, M, resourceProvider);
                s8d f = zhf.h(intValue).f();
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.p(f);
                wk3 wk3Var = new wk3(this, getParentActivity(), z);
                linearLayout.addView(wk3Var, g2i.t(34, 34, 16, 12, 0, 0, 0));
                wf0 wf0Var = new wf0(getParentActivity());
                if (z) {
                    wf0Var.setScaleX(0.833f);
                    wf0Var.setScaleY(0.833f);
                }
                wf0Var.setRoundRadius(pm.M(16.0f));
                wf0Var.getImageReceiver().d = intValue;
                wf0Var.g(f, nd0Var);
                wk3Var.addView(wf0Var, g2i.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                bwe.X(textView, ave.d5, getResourceProvider());
                textView.setText(iif.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, g2i.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ag((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, g2i.o(ws7.G3, 48));
            }
        }
        ShapeDrawable Z = ave.Z(pm.M(24.0f), getThemedColor(ave.X5));
        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
        K.G.set(-pm.M(4.0f), -pm.M(4.0f), -pm.M(4.0f), -pm.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -pm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5() {
        boolean p5 = getMessagesController().p5();
        if (this.U3 != p5) {
            E5();
            if (!this.U3 && p5 && this.t0 != null && (uv2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        ds4 ds4Var = this.x0;
        if (ds4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            ds4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(rf6.M0(2131751277, null));
        } else {
            ds4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(rf6.M0(2131747871, null));
        }
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            iqb O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (O0 != null && !gd2.l(O0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean N3() {
        return this.b3 == 1;
    }

    public final void N4() {
        try {
            ((a79) ((nd0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            hr5 hr5Var = new hr5(0, true, true);
            this.k4 = hr5Var;
            hr5Var.L = true;
            hr5Var.a = this;
            hr5Var.b = new vk3(this);
            getMediaDataController().A();
            getMessagesController().o3();
            getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
        }
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = zhf.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        s12 s12Var = this.k4.c;
        if (s12Var != null) {
            s12Var.M();
        }
        hr5 hr5Var2 = this.k4;
        q9d q9dVar = b2.photo;
        hr5Var2.n((q9dVar == null || q9dVar.photo_big == null || (q9dVar instanceof s9d)) ? false : true, new li3(this, (byte) 5), new ni3(this, b), 0);
    }

    public final void N5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        bk3 bk3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        bk3Var.setAlpha(f4 * f5);
        if (this.O || this.Q) {
            float i2 = Utilities.i((-this.R) / pm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (this.O || !this.Q) {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - pm.M(8.0f));
                this.I0.l(!this.K3.c(), i2);
                if (this.Q) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.L0;
                }
            } else {
                this.I0.setTranslationY((-pm.M(81.0f)) - pm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-pm.M(81.0f))) - pm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                bk3 bk3Var2 = this.I0;
                bk3Var2.setClipTop((int) (pm.m - bk3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.z3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(pm.m);
        this.actionBar.getTitlesContainer().setPivotX(pm.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-pm.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.z3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final void O2() {
        int themedColor;
        uo8 uo8Var;
        qj3 qj3Var;
        e1a e1aVar;
        pve pveVar;
        sk3 sk3Var = this.G0;
        if (sk3Var != null && (e1aVar = sk3Var.h0) != null && (pveVar = e1aVar.o0) != null) {
            int childCount = pveVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = pveVar.getChildAt(i);
                if (childAt instanceof qj5) {
                    qj5 qj5Var = (qj5) childAt;
                    nd0 nd0Var = qj5Var.c;
                    boolean D = nth.D(qj5Var.f);
                    int i2 = qj5Var.h;
                    if (D) {
                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(qj5Var.f));
                        qj5Var.e = b2;
                        nd0Var.p(b2);
                    } else {
                        nd0Var.o(gg7.w1(i2).O0(Long.valueOf(-qj5Var.f)));
                        qj5Var.e = null;
                    }
                    qj5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i3 >= il3VarArr.length) {
                    break;
                }
                il3 il3Var = il3VarArr[i3];
                if (il3Var != null && (qj3Var = il3Var.n) != null) {
                    qj3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(ave.A8), true);
            this.actionBar.N(getThemedColor(ave.y8), false, true);
            this.actionBar.N(getThemedColor(ave.z8), true, true);
            this.actionBar.O(getThemedColor(ave.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(ave.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            cn cnVar = this.I3;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(themedColor2));
            }
            no noVar = this.J3;
            if (noVar != null) {
                noVar.setColor(themedColor2);
            }
        }
        hm3 hm3Var = this.R1;
        if (hm3Var != null) {
            ave.G1(hm3Var.getBackground(), ave.v0(null, ave.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(ave.p8));
        }
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.updateColors();
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            cn0 cn0Var = yk3Var.J0;
            if (cn0Var != null) {
                cn0Var.updateColors();
            }
            xp0 xp0Var = yk3Var.D0;
            if (xp0Var != null) {
                xp0Var.e();
            }
            yk3Var.invalidate();
        }
        ak4 ak4Var = this.f0;
        if (ak4Var != null) {
            ak4Var.updateColors();
        }
        sk3 sk3Var2 = this.G0;
        if (sk3Var2 != null && (uo8Var = sk3Var2.v0) != null) {
            uo8Var.c();
        }
        trf trfVar = this.e0;
        if (trfVar != null) {
            trfVar.updateColors();
        }
        f0a f0aVar = this.d0;
        if (f0aVar != null) {
            f0aVar.updateColors();
        }
        if (this.O0 != null) {
            int p = en2.p(getThemedColor(ave.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        ds4 ds4Var = this.x0;
        if (ds4Var != null) {
            ds4Var.updateColors();
        }
        ds4 ds4Var2 = this.y0;
        if (ds4Var2 != null) {
            ds4Var2.updateColors();
        }
        int i4 = ave.X5;
        this.x4.a(getThemedColor(i4));
        ml3 ml3Var = this.O1;
        if (ml3Var != null) {
            ml3Var.updateColors();
        }
        ll3 ll3Var = this.P1;
        if (ll3Var != null) {
            ll3Var.setColor(ave.v0(null, i4, false));
        }
        sj3 sj3Var = this.M1;
        if (sj3Var != null) {
            sj3Var.updateColors();
        }
        sj3 sj3Var2 = this.K1;
        if (sj3Var2 != null) {
            sj3Var2.updateColors();
        }
        H5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            bk3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(ave.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        xk3 xk3Var = this.b0;
        if (xk3Var != null) {
            xk3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(j));
        if (!iif.w(b2)) {
            return false;
        }
        ArrayList m = gg7.w1(this.currentAccount).m4.m(-b2.id);
        return (m == null || m.isEmpty()) && gg7.w1(this.currentAccount).m4.f(-b2.id);
    }

    public final void O4() {
        if (this.U3) {
            wj5 wj5Var = this.t0;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            ez n = gg7.w1(this.currentAccount).S1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new z76(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                neb D = neb.D(getParentActivity(), this.currentAccount);
                D.y = new pk3(this);
                D.R(null);
                return;
            }
        }
        wj5 wj5Var2 = this.u0;
        if (wj5Var2 != null) {
            if (wj5Var2.c0) {
                return;
            } else {
                pm.F2(wj5Var2);
            }
        }
        SpannableStringBuilder S2 = pm.S2(rf6.N0("StoriesPremiumHint2").replace('\n', ' '), ave.pj, 0, new xi3(this, (byte) 16), null);
        wj5 wj5Var3 = new wj5(getParentActivity(), 2);
        wj5Var3.s(8.0f);
        wj5Var3.d = 8000L;
        wj5Var3.j(true);
        wj5Var3.r(true);
        wj5Var3.h = pm.q.x - pm.M(148.0f);
        wj5Var3.v(S2);
        wj5Var3.p(1.0f, -40.0f);
        wj5Var3.i(getThemedColor(ave.oj));
        this.u0 = wj5Var3;
        wj5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, g2i.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.y();
    }

    public final void O5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        t8b C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        ek3 ek3Var = this.K3;
        if ((ek3Var != null && ek3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.D() || this.q2) {
            return;
        }
        neb nebVar = neb.K2;
        int i = 0;
        if ((nebVar != null && nebVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
            z = false;
        }
        boolean z3 = !N3() && C3().H();
        if (this.d3 != 0) {
            z2 = false;
        } else if (N3()) {
            z2 = !C3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (C3 = C3()).g) != null && arrayList.size() > 0) || C3.I());
            z3 = C3().H();
        }
        this.P = z3;
        boolean z4 = this.K0;
        boolean z5 = z3 || z2;
        this.K0 = z5;
        if (z2 || z5) {
            this.I0.p(z, z5 != z4);
        }
        boolean z6 = this.K0;
        byte b = 2;
        int i2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.K0 && !isInPreviewMode()) {
                    this.I0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, this.K0 ? 1.0f : 0.0f);
                this.N = ofFloat;
                ofFloat.addUpdateListener(new vf0(this, (byte) 3));
                this.N.addListener(new qf2((Object) this, (byte) 12));
                this.N.setDuration(200L);
                this.N.setInterpolator(t43.f);
                this.N.start();
            } else {
                this.I0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.L0 = this.K0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.Q) {
            this.Q = z2;
            if (z2) {
                this.I0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.I0.setVisibility(0);
                float f = -this.R;
                float x3 = z2 ? 0.0f : x3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat2;
                ofFloat2.addUpdateListener(new qk3(this, f, z2, x3));
                this.M.addListener(new kk3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(t43.f);
                this.M.start();
                return;
            }
            this.O = z2;
            bk3 bk3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            bk3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -pm.M(81.0f);
                f5(-x3());
            } else {
                f5(0.0f);
            }
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i >= il3VarArr.length) {
                    break;
                }
                il3 il3Var = il3VarArr[i];
                if (il3Var != null) {
                    il3Var.a.requestLayout();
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

    public final void P2() {
        pm.i3(new li3(this, (byte) 7), 300L);
    }

    public final boolean P3(qub qubVar) {
        if (qubVar != null) {
            int i = this.i0[0].s;
            mf7 mf7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                mf7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (mf7Var == null) {
                return qubVar.pinned;
            }
            if (mf7Var.j.indexOfKey(qubVar.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(il3 il3Var, qub qubVar) {
        TLRPC.EncryptedChat c1;
        if (il3Var != null && qubVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(qubVar.id))) {
                if (S3(il3Var)) {
                    return true;
                }
                mf7 z3 = z3(il3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = gg7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = qubVar.id;
                        if (nth.B(j) && (c1 = gg7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        if (!z3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void P5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        mf7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3);
        yk3 yk3Var = this.D0;
        if (z && yk3Var.getVisibility() == 0) {
            z2 = true;
        }
        yk3Var.m(z3, z2);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            xk3 xk3Var = this.b0;
            zn0 zn0Var = this.b;
            xk3Var.setBlurredBackgroundVisibility(zn0Var.e);
            float a = qwh.a(zn0Var.e);
            wf0 wf0Var = this.g3;
            if (wf0Var != null) {
                wf0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                this.g3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.z0 != null) {
                float V1 = pm.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                this.z0.setVisibility(a > 0.0f ? 0 : 8);
                this.A0.setAlpha(a);
                this.A0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            f3();
            h3();
            return;
        }
        if (i == 3) {
            d3();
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
            c3();
            return;
        }
        if (i == 6) {
            f3();
            h3();
        } else {
            if (i == 7) {
                Y2();
                return;
            }
            if (i == 8) {
                X2();
                i3();
            } else if (i == 9) {
                i3();
            }
        }
    }

    public final boolean Q2(il3 il3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !il3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / pm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            yq yqVar = il3Var.b;
            if (i2 < f) {
                yqVar.B(-i);
                return true;
            }
            yqVar.B(y3 - i);
            return true;
        }
        int M = pm.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        yq yqVar2 = il3Var.b;
        if (i3 < i4) {
            yqVar2.B(-i3);
            return true;
        }
        yqVar2.B(M - i3);
        return true;
    }

    public final boolean Q3(int i) {
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            if (getMessagesController().y2(getMessagesController().Q[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(il3 il3Var) {
        if (il3Var == null) {
            return false;
        }
        if (S3(il3Var)) {
            return true;
        }
        mf7 z3 = z3(il3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = gg7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.X1) {
            int i5 = gg7.A5;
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
                sk3 sk3Var = this.G0;
                recyclerView = sk3Var != null ? sk3Var.e0 : null;
            } else {
                il3[] il3VarArr = this.i0;
                if (il3VarArr != null) {
                    fl3 fl3Var = i6 < il3VarArr.length ? il3VarArr[i6].a : null;
                    if (fl3Var != null) {
                        r6 = il3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = fl3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = gg7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof hh3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            hh3 hh3Var = (hh3) childAt;
                            int i9 = gg7.A5;
                            if ((i & i4) != 0) {
                                hh3Var.Y(this.actionBar.D(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                hh3Var.a0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (hh3Var.h0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && pm.S1()) {
                                    i2 = i6;
                                    hh3Var.setDialogSelected(hh3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    hh3Var.a0(arrayList.contains(Long.valueOf(hh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof whf)) {
                                    ((whf) childAt).i(i);
                                } else if (childAt instanceof f09) {
                                    f09 f09Var = (f09) childAt;
                                    f09Var.w(i);
                                    if (arrayList != null) {
                                        f09Var.u(arrayList.contains(Long.valueOf(f09Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof rb9)) {
                                    rb9 rb9Var = (rb9) childAt;
                                    childCount = rb9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = rb9Var.getChildAt(i3);
                                        if (childAt2 instanceof qj5) {
                                            ((qj5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof whf)) {
                        }
                        if (!this.X1) {
                            rb9 rb9Var2 = (rb9) childAt;
                            childCount = rb9Var2.getChildCount();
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

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 == 15 || i2 == 16 || this.m2 != null || !this.x2) {
            return true;
        }
        if (!nth.y(j)) {
            if (!nth.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131745119, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                bfVar.X = rf6.M0(2131743501, null);
            } else if (i3 != 0) {
                bfVar.X = rf6.M0(2131746707, null);
            } else {
                bfVar.X = rf6.M0(2131748746, null);
            }
            alertDialog$Builder.g(rf6.M0(2131747363, null), null);
            showDialog(bfVar);
            return false;
        }
        long j2 = -j;
        iqb O0 = getMessagesController().O0(Long.valueOf(j2));
        if (!gd2.T(O0) || O0.megagroup) {
            return true;
        }
        if (!this.v2) {
            iqb O02 = gg7.w1(this.currentAccount).O0(Long.valueOf(j2));
            if ((gd2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = rf6.M0(2131745119, null);
        bf bfVar2 = alertDialog$Builder2.a;
        bfVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            bfVar2.X = rf6.M0(2131743502, null);
        } else if (i4 == 2) {
            bfVar2.X = rf6.M0(2131746118, null);
        } else {
            bfVar2.X = rf6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(rf6.M0(2131747363, null), null);
        showDialog(bfVar2);
        return false;
    }

    public final boolean R3() {
        return this.H2 == null && this.s2 == null;
    }

    public final void R4(int i, long j, iqb iqbVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (iqbVar == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (gd2.r0(iqbVar)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (pm.S1()) {
            getNotificationCenter().k(ws7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final boolean R5(long j) {
        iqb O0;
        uj3 uj3Var;
        if ((this.X0 <= 1 && ((uj3Var = this.G1) == null || uj3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !nth.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || gd2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        sk.r0(this, rf6.M0(2131744802, null), rf6.M0(2131744794, null), null);
        return false;
    }

    public final void S2(boolean z) {
        to2 to2Var;
        lqb lqbVar;
        ml3 ml3Var = this.O1;
        if (ml3Var == null || (to2Var = this.V1) == null || (lqbVar = this.f3) == null) {
            return;
        }
        ml3Var.j(to2Var, (this.d3 == 0 || lqbVar.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(rf6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(il3 il3Var) {
        return il3Var != null && Q3(il3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        /*
            Method dump skipped, instructions count: 2719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jl3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(il3 il3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = il3Var.c.K0();
        int M0 = il3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null && yk3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            rc9 N = il3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = il3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList V0 = getMessagesController().V0();
            int i4 = il3Var.h;
            if (i4 >= 0 && i4 < V0.size()) {
                int i5 = ((mf7) V0.get(il3Var.h)).g;
                int i6 = gg7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, il3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, il3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = il3Var.s) == 7 || i == 8 || S3(il3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = il3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            pm.h3(new Runnable() { // from class: aj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    jl3 jl3Var = jl3.this;
                                    if (z3) {
                                        gg7 messagesController = jl3Var.getMessagesController();
                                        int i7 = jl3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.g3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        jl3Var.getMessagesController().g3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().Z1.get(this.b3);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().a2.get(this.b3)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = il3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            pm.h3(new Runnable() { // from class: aj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    jl3 jl3Var = jl3.this;
                                    if (z3) {
                                        gg7 messagesController = jl3Var.getMessagesController();
                                        int i7 = jl3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        jl3Var.getMessagesController().g3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = il3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    pm.h3(new Runnable() { // from class: aj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            jl3 jl3Var = jl3.this;
                            if (z3) {
                                gg7 messagesController = jl3Var.getMessagesController();
                                int i7 = jl3Var.b3;
                                boolean z92 = z4;
                                messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                jl3Var.getMessagesController().g3(1, -1, 100, z822, null);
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
        i2 = il3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        pm.h3(new Runnable() { // from class: aj3
            @Override // java.lang.Runnable
            public final void run() {
                jl3 jl3Var = jl3.this;
                if (z3) {
                    gg7 messagesController = jl3Var.getMessagesController();
                    int i7 = jl3Var.b3;
                    boolean z92 = z4;
                    messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    jl3Var.getMessagesController().g3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        j31 j31Var = new j31(getParentActivity(), this.resourceProvider);
        j31Var.h(R.raw.email_check_inbox, new String[0]);
        j31Var.b.setText(rf6.M0(2131742120, null));
        c41.g(this, j31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, mf7 mf7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean P3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (mf7Var != null) {
            int i5 = mf7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                for (int i7 = 0; i7 < this.W1.size(); i7++) {
                    if (((qub) this.W1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (mf7Var != null) {
            LongSparseIntArray longSparseIntArray = mf7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(mf7Var);
            }
            P3 = true;
        } else {
            P3 = getMessagesController().P3(j, z, null, -1L);
        }
        if (P3) {
            if (z3) {
                if (this.W0 != 10) {
                    I3(false);
                }
                Z4(true, false);
            } else {
                ArrayList v3 = v3(this.currentAccount, this.i0[0].s, this.b3, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= v3.size()) {
                        break;
                    }
                    if (((qub) v3.get(i8)).id == j) {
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
            ArrayList arrayList = this.W1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (qub) arrayList.remove(i2));
                this.i0[0].y.D();
                this.i0[0].b(true);
                il3 il3Var = this.i0[0];
                mj3 mj3Var = il3Var.c;
                if (il3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                mj3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                pm.i3(new li3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        aff G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof s8d) {
            int i2 = this.currentAccount;
            long j = ((s8d) obj).id;
            e m0 = zs0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.m3(j);
            }
            presentFragment(m0);
            return;
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            Bundle bundle = new Bundle();
            long E0 = z77.E0(z77Var.k);
            fac facVar = z77Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", z77.E0(facVar));
            } else {
                bundle.putLong("chat_id", -z77.E0(facVar));
            }
            bundle.putInt("message_id", z77Var.j1());
            wu1 wu1Var = new wu1(bundle);
            J3(wu1Var, z77Var);
            presentFragment(wu1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(ave.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ws7.J2));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    public final void V2() {
        if (this.i0 == null) {
            return;
        }
        int M2 = M2();
        int i = 0;
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i >= il3VarArr.length) {
                return;
            }
            il3 il3Var = il3VarArr[i];
            if (il3Var != null) {
                fl3 fl3Var = il3Var.a;
                fl3Var.setPadding(0, fl3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        z0a z0aVar = this.G0.u0;
        if (i < z0aVar.d0 || i >= z0aVar.e0) {
            obj = Boolean.FALSE;
        } else {
            aff G = z0aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof s8d) {
            s8d s8dVar = (s8d) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = rf6.M0(2131754133, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.a0(null, null, 2131754132, "\"" + iif.r(s8dVar) + "\"");
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.j(rf6.M0(2131745852, null), new y72((Object) this, (Object) s8dVar, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null && !this.X1) {
            for (il3 il3Var : il3VarArr) {
                if (il3Var.getVisibility() == 0) {
                    if (z) {
                        kj3 kj3Var = il3Var.y;
                        kj3Var.D();
                        kj3Var.A = true;
                    }
                    il3Var.b(z);
                    T2(il3Var);
                }
            }
        }
        yk3 yk3Var = this.D0;
        if (yk3Var == null || yk3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        ma2 ma2Var = this.D1;
        if (ma2Var != null) {
            ma2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + pm.M(9.0f) + pm.M(7.0f));
        }
    }

    public final void W3(il3 il3Var, View view, int i) {
        int i2;
        if (view instanceof qa5) {
            return;
        }
        boolean z = view instanceof hh3;
        if (z) {
            hh3 hh3Var = (hh3) view;
            if (hh3Var.r2) {
                r5(hh3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, il3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof rre)) {
            il3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = os2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            qg5 qg5Var = new qg5(m);
            qg5Var.a0 = new nj3(this);
            presentFragment(qg5Var);
            return;
        }
        if ((view instanceof hm3) && ((i2 = il3Var.s) == 7 || i2 == 8)) {
            sl3 sl3Var = (sl3) il3Var.d.Q.get(0);
            thd thdVar = (sl3Var == null || sl3Var.a != 17) ? null : sl3Var.i;
            if (thdVar != null) {
                mf7 mf7Var = getMessagesController().Q[il3Var.s - 7];
                if (mf7Var != null) {
                    int i5 = mf7Var.a;
                    vp4 vp4Var = new vp4(this, false);
                    vp4Var.S1 = -1;
                    vp4Var.W1 = "";
                    vp4Var.X1 = new ArrayList();
                    vp4Var.Z1 = "";
                    vp4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    vp4Var.c2 = arrayList;
                    vp4Var.t2 = -1;
                    vp4Var.w2 = -5;
                    vp4Var.S1 = i5;
                    vp4Var.U1 = thdVar;
                    arrayList.clear();
                    vp4Var.a2 = thdVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((mf7) arrayList2.get(i4)).a == i5) {
                                vp4Var.W1 = ((mf7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    vp4Var.W0();
                    showDialog(vp4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((hh3) view).c2;
            pm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, il3Var.d);
    }

    public final void W4(il3 il3Var) {
        int i;
        if (il3Var.getVisibility() != 0) {
            return;
        }
        int i2 = il3Var.d.w;
        if (il3Var.s == 0 && F3() && il3Var.a.getChildCount() == 0 && il3Var.w == 2) {
            ((l86) il3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        il3Var.d.getClass();
        il3Var.d.Q();
        int b = il3Var.d.b();
        if (b == 1 && i2 == 1 && il3Var.d.d(0) == 5) {
            il3Var.b(true);
        } else {
            il3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                il3Var.H.b(i2);
            }
        }
        try {
            il3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? il3Var.x : null);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        T2(il3Var);
    }

    public final void X2() {
        il3 il3Var;
        float w3 = w3(true);
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            boolean z = yk3Var.getAlpha() != w3;
            float V1 = pm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (il3Var = this.i0[0]) != null) {
                il3Var.a.requestLayout();
            }
        }
        y5();
    }

    public final void X3() {
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (gg7.w1(this.currentAccount).B2()) {
                rzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(os2.m("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.H2 != null) {
            ArrayList arrayList = this.N2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(vi7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
        }
    }

    public final void X4() {
        boolean z;
        if (this.R == 0.0f || (z = this.O)) {
            return;
        }
        float f = z ? -y3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.L3, f));
        animatorSet.setInterpolator(t43.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = pm.V1(0.2f, 1.0f, f);
        wj3 wj3Var = this.H1;
        if (wj3Var != null) {
            wj3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ma2 ma2Var = this.D1;
        if (ma2Var != null) {
            ma2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        gg7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        mi4 mi4Var;
        yk3 yk3Var = this.D0;
        if (yk3Var == null) {
            C5(true, true);
            yk3Var = this.D0;
            if (yk3Var == null) {
                return;
            }
        }
        int tabsCount = yk3Var.getTabsCount() - 1;
        ArrayList V0 = getMessagesController().V0();
        int i2 = 0;
        while (true) {
            if (i2 >= V0.size()) {
                break;
            }
            if (((mf7) V0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        yk3 yk3Var2 = this.D0;
        if (tabsCount < 0) {
            yk3Var2.getClass();
        } else if (tabsCount < yk3Var2.getTabsCount()) {
            mi4Var = (mi4) yk3Var2.h.get(tabsCount);
            if (mi4Var != null) {
                yk3 yk3Var3 = this.D0;
                ArrayList arrayList = yk3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                yk3Var3.i((mi4) c50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            il3[] il3VarArr = this.i0;
            if (il3VarArr == null || il3VarArr.length <= 0 || il3VarArr[0].h != mi4Var.a) {
                this.D0.i(mi4Var, tabsCount);
                return;
            }
            return;
        }
        mi4Var = null;
        if (mi4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        ds4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(bf[] bfVarArr) {
        qoh.e(bfVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        ek3 ek3Var = this.K3;
        if (ek3Var == null || !ek3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -pm.M(81.0f);
            il3[] il3VarArr = this.i0;
            if (!z) {
                il3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                vz6 vz6Var = il3VarArr[0].r;
                vz6Var.b = 1;
                vz6Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        ds4.d(this.k0, loa.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(bf bfVar, TLObject tLObject, s8d s8dVar, iqb iqbVar, long j, jxb jxbVar, o7e o7eVar) {
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (tLObject == null) {
            sk.c0(this.currentAccount, jxbVar, this, o7eVar, new Object[0]);
            getNotificationCenter().k(ws7.x1, Long.valueOf(j), o7eVar, jxbVar);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((yld) tLObject).confirm_text;
        uu uuVar = new uu((Object) this, j, (byte) 13);
        Pattern pattern = sk.a;
        if (getParentActivity() != null) {
            if (iqbVar == null && s8dVar == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = zhf.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            bwe.X(textView, ave.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((rf6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.s(pm.M(12.0f));
            wf0 wf0Var = new wf0(parentActivity);
            wf0Var.setRoundRadius(pm.M(20.0f));
            frameLayout.addView(wf0Var, g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            of4.x(textView2, ave.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((rf6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(rf6.M0(2131748887, null));
            boolean z = rf6.a0;
            frameLayout.addView(textView2, g2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (s8dVar == null) {
                nd0Var.o(iqbVar);
                wf0Var.g(iqbVar, nd0Var);
            } else if (iif.B(s8dVar)) {
                nd0Var.p = 0.8f;
                nd0Var.f(12);
                wf0Var.n(null, null, nd0Var, s8dVar);
            } else if (s8dVar.id == e2) {
                nd0Var.p = 0.8f;
                nd0Var.f(1);
                wf0Var.n(null, null, nd0Var, s8dVar);
            } else {
                nd0Var.p = 1.0f;
                nd0Var.p(s8dVar);
                wf0Var.g(s8dVar, nd0Var);
            }
            textView.setText(pm.X2(str));
            alertDialog$Builder.j(rf6.M0(2131748907, null), new l0(uuVar, (byte) 14));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        u5(true, false, true, false);
        q0a q0aVar = this.c0;
        if (q0aVar != null) {
            q0aVar.b(true);
        }
        xk3 xk3Var = this.b0;
        if (xk3Var != null) {
            xk3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Rk));
        hashSet.add(Integer.valueOf(ave.Qk));
        hashSet.add(Integer.valueOf(ave.Vk));
        hashSet.add(Integer.valueOf(ave.Uk));
        hashSet.add(Integer.valueOf(ave.Tk));
        hashSet.add(Integer.valueOf(ave.Sk));
        hashSet.add(Integer.valueOf(ave.Li));
        hashSet.add(Integer.valueOf(ave.a8));
        hashSet.add(Integer.valueOf(ave.He));
        hashSet.add(Integer.valueOf(ave.Bj));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.Ge));
        hashSet.add(Integer.valueOf(ave.Fe));
        hashSet.add(Integer.valueOf(ave.Ee));
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.N8));
        hashSet.add(Integer.valueOf(ave.Z8));
        hashSet.add(Integer.valueOf(ave.Q8));
        hashSet.add(Integer.valueOf(ave.P8));
        hashSet.add(Integer.valueOf(ave.O8));
        hashSet.add(Integer.valueOf(ave.M9));
        hashSet.add(Integer.valueOf(ave.L9));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.Y8));
        hashSet.add(Integer.valueOf(ave.X8));
        hashSet.add(Integer.valueOf(ave.W8));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.G7));
        hashSet.add(Integer.valueOf(ave.H7));
        hashSet.add(Integer.valueOf(ave.b9));
        hashSet.add(Integer.valueOf(ave.h9));
        hashSet.add(Integer.valueOf(ave.f9));
        hashSet.add(Integer.valueOf(ave.S8));
        hashSet.add(Integer.valueOf(ave.i9));
        hashSet.add(Integer.valueOf(ave.d9));
        hashSet.add(Integer.valueOf(ave.e9));
        hashSet.add(Integer.valueOf(ave.F7));
        hashSet.add(Integer.valueOf(ave.V7));
        hashSet.add(Integer.valueOf(ave.U7));
        hashSet.add(Integer.valueOf(ave.T7));
        hashSet.add(Integer.valueOf(ave.S7));
        hashSet.add(Integer.valueOf(ave.R7));
        hashSet.add(Integer.valueOf(ave.Q7));
        hashSet.add(Integer.valueOf(ave.P7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.E7));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.j6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.ik));
        hashSet.add(Integer.valueOf(ave.T5));
        hashSet.add(Integer.valueOf(ave.v9));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.s9));
        hashSet.add(Integer.valueOf(ave.r9));
        hashSet.add(Integer.valueOf(ave.q9));
        hashSet.add(Integer.valueOf(ave.p9));
        hashSet.add(Integer.valueOf(ave.o9));
        hashSet.add(Integer.valueOf(ave.n9));
        hashSet.add(Integer.valueOf(ave.m9));
        hashSet.add(Integer.valueOf(ave.l9));
        hashSet.add(Integer.valueOf(ave.k9));
        hashSet.add(Integer.valueOf(ave.j9));
        hashSet.add(Integer.valueOf(ave.c9));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.V8));
        hashSet.add(Integer.valueOf(ave.U8));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.O9));
        hashSet.add(Integer.valueOf(ave.N9));
        hashSet.add(Integer.valueOf(ave.qi));
        hashSet.add(Integer.valueOf(ave.C5));
        hashSet.add(Integer.valueOf(ave.y8));
        hashSet.add(Integer.valueOf(ave.A8));
    }

    public final void b3() {
        ds4.d(this.j0, loa.C(oia.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void b4(float f, ValueAnimator valueAnimator) {
        this.i0[0].setTranslationY((1.0f - this.z3) * f);
        this.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        h3();
        Z2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void b5(float f) {
        this.g0 = f;
        for (il3 il3Var : this.i0) {
            fl3 fl3Var = il3Var.a;
            for (int i = 0; i < fl3Var.getChildCount(); i++) {
                View childAt = fl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= il3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e, gn6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        ek3 ek3Var;
        wb wbVar;
        yk3 yk3Var;
        if (!this.v3 && (((ek3Var = this.K3) == null || !ek3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((yk3Var = this.D0) == null || !yk3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                yk3 yk3Var2 = this.D0;
                boolean z2 = yk3Var2 == null || yk3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                yk3 yk3Var3 = this.D0;
                boolean z3 = yk3Var3 == null || yk3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                oia.m(this.currentAccount);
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

    public final void c3() {
        ds4.d(this.n0, loa.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            bk3Var.invalidate();
        }
    }

    public final /* synthetic */ void c4() {
        if (this.i0 == null) {
            return;
        }
        if (this.X1 || this.isPaused) {
            this.V3 = true;
            return;
        }
        this.V3 = false;
        getMessagesController().m5(null);
        V4(false);
    }

    public final void c5(boolean z, boolean z2) {
        if (this.i0 == null || this.X1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.W1 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        } else {
            this.W1 = null;
        }
        this.X1 = z;
        il3 il3Var = this.i0[0];
        il3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = il3Var.a.g0();
        il3[] il3VarArr = this.i0;
        if (g0) {
            il3VarArr[0].a.post(new li3(this, b));
        } else {
            il3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        yk3 yk3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (yk3Var = this.D0) == null || yk3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        sk3 sk3Var = this.G0;
        if (sk3Var == null) {
            return true;
        }
        sk3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        t30 t30Var = new t30(this, context, this.resourceProvider, (byte) 1);
        t30Var.setAllowOverlayTitle(true);
        t30Var.K0 = true;
        if (t30Var.J0 == null) {
            c6 c6Var = new c6(t30Var.getContext(), (byte) 0);
            t30Var.J0 = c6Var;
            t30Var.addView(c6Var);
        }
        bwe.l(t30Var, 3, ave.n8, getResourceProvider());
        bwe.a(t30Var, ave.t8, getResourceProvider(), true);
        bwe.l(t30Var, 1, ave.p8, getResourceProvider());
        bwe.b(t30Var, ave.s8, getResourceProvider(), true);
        if (t30Var.D1 == null) {
            d6 d6Var = new d6(t30Var, t30Var.getContext(), t30Var.N0, t30Var.S0);
            t30Var.D1 = d6Var;
            d6Var.setClipChildren(false);
            t30Var.addView(t30Var.D1);
        }
        t30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(pm.M(4.0f));
        t30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-pm.M(3.0f));
        if (!this.inPreviewMode && (!pm.S1() || this.b3 == 0 || N3())) {
            return t30Var;
        }
        t30Var.setOccupyStatusBar(false);
        return t30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bcc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c1e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c47  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cc6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d7b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0dd8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e1d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0d95  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c4f  */
    /* JADX WARN: Type inference failed for: r0v179, types: [fl3, rb9] */
    /* JADX WARN: Type inference failed for: r0v28, types: [ma2] */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v263, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [en0] */
    /* JADX WARN: Type inference failed for: r8v61, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        byte b;
        float f2;
        float f3;
        wu1 wu1Var;
        yk3 yk3Var;
        xk3 xk3Var;
        xk3 xk3Var2;
        ml3 ml3Var;
        dl3 dl3Var;
        int i;
        q9d q9dVar;
        ?? r8;
        Context context2 = context;
        byte b2 = 0;
        this.o2 = false;
        this.p2 = false;
        this.Z = false;
        this.a1 = null;
        this.D0 = null;
        ArrayList arrayList = this.N2;
        arrayList.clear();
        this.q3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b3 = 1;
        pm.h3(new ch1(context2, b3));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        t6 y = this.actionBar.y();
        y.setTranslationX(-pm.M(5.0f));
        t7 a = y.a(0, R.drawable.outline_header_search);
        a.O();
        this.n0 = a;
        a.setOnClickListener(new qi3(this, b2));
        byte b4 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b5 = 7;
        byte b6 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = ave.n8;
            int themedColor = getThemedColor(i2);
            int i3 = ave.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.q0 = t7Var;
            t7Var.setText(rf6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                bwe.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.q0;
            bwe.R(t7Var2, t7Var2.getBackground(), null, bwe.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new qi3(this, b5));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new b29(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.s0 = c8Var;
            c8Var.setItemHeight(56);
            this.s0.k(rf6.L0(2131748211), 0, this.r0);
            this.s0.setContentDescription(rf6.L0(2131746132));
            t7 a2 = y.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(rf6.L0(2131754808));
            ?? c = y.c(3, new ColorDrawable(0));
            this.k0 = c;
            os3 os3Var = new os3(context2, this.currentAccount);
            this.l0 = os3Var;
            c.addView(os3Var);
            this.k0.setContentDescription(rf6.L0(2131751266));
            this.k0.setVisibility(8);
            G5(false, false);
        }
        xk3 xk3Var3 = new xk3(context2, this.resourceProvider, b2);
        this.b0 = xk3Var3;
        xk3Var3.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            t7 a3 = y.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            pm.F2(a3);
            this.p0.setOnClickListener(new qi3(this, b4));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b7 = 5;
        this.b0.setCloseButtonOnClickListener(new xi3(this, b7));
        this.b0.r.setOnFocusChangeListener(new au0(this, b7));
        ?? r3 = this.b0.r;
        byte b8 = 10;
        q0a q0aVar = new q0a(r3, new n30(this, b8));
        this.c0 = q0aVar;
        r3.addTextChangedListener(q0aVar);
        this.b0.setSearchFiltersListener(new rk3(this));
        this.c0.a();
        if (this.W0 == 0) {
            t7 a4 = y.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(rf6.L0(2131754834));
            this.o0.setOnClickListener(new qi3(this, (byte) 9));
            this.o0.setOnLongClickListener(new wi3(this, b6));
        }
        this.n0.setSearchFieldHint(rf6.L0(2131745365));
        this.n0.setContentDescription(rf6.L0(2131745365));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(rf6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(rf6.L0(2131745781));
            } else if (this.S0) {
                this.actionBar.setTitle(rf6.L0(2131745960));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(rf6.L0(2131750493));
            } else if (i4 == 10) {
                this.actionBar.setTitle(rf6.L0(2131745191));
            } else if (i4 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(rf6.L0(2131752048));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(rf6.L0(2131745192));
                        } else {
                            this.actionBar.setTitle(rf6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(rf6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(rf6.L0(2131752060));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(rf6.L0(2131752060));
                        } else {
                            aVar.setTitle(rf6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(rf6.L0(2131752033));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(rf6.L0(2131752058));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(rf6.L0(2131752048));
                    } else {
                        aVar2.setTitle(rf6.L0(2131745192));
                    }
                }
            }
            bwe.h(ave.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                ze0 ze0Var = new ze0(false);
                this.j1 = ze0Var;
                r4.setBackButtonDrawable(ze0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(rf6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(nth.l(this.e3));
                this.actionBar.setAdditionalTextLeft(pm.M(28.0f));
                this.h3 = new nd0(this.e3);
                wf0 wf0Var = new wf0(getContext());
                this.g3 = wf0Var;
                wf0Var.setRoundRadius(pm.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, g2i.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                cn cnVar = new cn(pm.M(26.0f), null);
                this.I3 = cnVar;
                cnVar.a = true;
                Drawable e = c50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, pm.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + pm.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(ave.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.R(spannableStringBuilder, this.I3);
                L5(zhf.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new xi3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            yk3 yk3Var2 = new yk3(this, context2, this.resourceProvider);
            this.D0 = yk3Var2;
            yk3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new uh2(this, context2, (byte) 29));
        }
        int i6 = 17;
        if (this.w2 && zhf.c() > 1) {
            this.I1 = y.f(11, 0, pm.M(56.0f));
            nd0 nd0Var = new nd0();
            nd0Var.s(pm.M(12.0f));
            wf0 wf0Var2 = new wf0(context2);
            wf0Var2.setRoundRadius(pm.M(18.0f));
            this.I1.addView(wf0Var2, g2i.e(36, 36, 17));
            this.I1.setOnClickListener(new qi3(this, b8));
            this.I1.setOnLongClickListener(new wi3(this, (byte) 2));
            s8d f4 = getUserConfig().f();
            nd0Var.p(f4);
            ImageReceiver imageReceiver = wf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            wf0Var2.k(tq5.m(i7, 1, f4), "50_50", tq5.n(f4), "50_50", (f4 == null || (q9dVar = f4.photo) == null || (r8 = q9dVar.strippedBitmap) == null) ? nd0Var : r8, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 13));
        cl3 cl3Var = new cl3(this, context2);
        this.fragmentView = cl3Var;
        this.C4 = new dj3(this, cl3Var, new PointF(), b2);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new il3[i8];
        int i9 = 0;
        while (i9 < i8) {
            il3 il3Var = new il3(this, context2);
            cl3Var.addView(il3Var, g2i.c(-1.0f, -1));
            il3Var.s = this.W0;
            this.i0[i9] = il3Var;
            zm4 zm4Var = new zm4(context2);
            il3Var.x = zm4Var;
            zm4Var.setViewType(7);
            il3Var.x.setVisibility(8);
            il3Var.addView(il3Var.x, g2i.e(-2, -2, i6));
            fl3 fl3Var = new fl3(this, context2, il3Var);
            il3Var.a = fl3Var;
            this.glassEngine.b(fl3Var);
            fl3 fl3Var2 = il3Var.a;
            il3Var.b = new yq((rb9) fl3Var2, (byte) 14);
            fl3Var2.setAllowStopHeaveOperations(true);
            il3Var.a.setAccessibilityEnabled(false);
            il3Var.a.x1(0, true);
            il3Var.a.setClipToPadding(false);
            il3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                bwe.h(ave.U6, getResourceProvider(), il3Var.a);
            }
            il3Var.y = new kj3(il3Var.a, il3Var);
            il3Var.a.setVerticalScrollBarEnabled(true);
            il3Var.a.setInstantClick(true);
            mj3 mj3Var = new mj3(this, il3Var);
            il3Var.c = mj3Var;
            mj3Var.i1(1);
            il3Var.a.setLayoutManager(il3Var.c);
            il3Var.a.setVerticalScrollbarPosition(rf6.a0 ? 1 : 2);
            il3Var.addView(il3Var.a, g2i.c(-1.0f, -1));
            il3Var.a.setOnItemClickListener(new y72((Object) this, (Object) il3Var, (byte) 27));
            il3Var.a.setOnItemLongClickListener(new oj3(this, il3Var, b2));
            il3Var.f = new hl3(this, il3Var);
            il3Var.H = new wa9(il3Var.a, false);
            cy5 cy5Var = new cy5(il3Var.f);
            il3Var.e = cy5Var;
            cy5Var.h(il3Var.a);
            il3Var.a.setOnScrollListener(new pj3(this, il3Var));
            il3Var.w = oia.m1 ? (byte) 2 : (byte) 0;
            if (il3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                il3Var.n = new qj3(rf6.L0(2131754715), rf6.L0(2131754717), il3Var);
                boolean F3 = F3();
                qj3 qj3Var = il3Var.n;
                if (F3) {
                    qj3Var.g();
                } else {
                    qj3Var.b();
                }
                il3Var.n.X = il3Var.w != 0;
            }
            cl3 cl3Var2 = cl3Var;
            int i10 = i8;
            int i11 = i9;
            rj3 rj3Var = new rj3(this, this, context, il3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, il3Var);
            context2 = context;
            il3Var.d = rj3Var;
            rj3Var.O = il3Var.a;
            rj3Var.U = this.y2;
            if (il3Var.s == 3) {
                rj3Var.n = getMessagesController().p5() && (dl3Var = this.H2) != null && dl3Var.J();
            }
            if (pm.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    il3Var.d.s = j;
                }
            }
            rj3 rj3Var2 = il3Var.d;
            rj3Var2.P = il3Var.n;
            il3Var.a.setAdapter(rj3Var2);
            il3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? il3Var.x : null);
            vz6 vz6Var = new vz6(il3Var.a, il3Var.c);
            il3Var.r = vz6Var;
            vz6Var.c = true;
            vz6Var.d = true;
            vz6Var.h = new ri3(this, (byte) 12);
            if (i11 != 0) {
                this.i0[i11].setVisibility(8);
            }
            i9 = i11 + 1;
            cl3Var = cl3Var2;
            i8 = i10;
            i6 = 17;
        }
        cl3 cl3Var3 = cl3Var;
        ll3 ll3Var = new ll3(context2);
        this.P1 = ll3Var;
        int i12 = ave.X5;
        ll3Var.setColor(ave.t0(i12));
        cl3Var3.addView(this.P1, g2i.e(-1, 100, 48));
        this.F0 = cl3Var3.getChildCount();
        f0a f0aVar = new f0a((Activity) getContext());
        this.d0 = f0aVar;
        cl3Var3.addView(f0aVar, g2i.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        f0a f0aVar2 = this.d0;
        hn0 o = u3h.o(this.resourceProvider);
        ?? r5 = this.A4;
        cn0 b9 = r5.b(f0aVar2, o);
        qp8.s(b9, pm.M(18.0f), 6.666f);
        this.d0.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
        this.d0.setBlurredBackground(b9);
        ak4 ak4Var = new ak4(getParentActivity(), null);
        this.f0 = ak4Var;
        ak4Var.setPadding(0, pm.M(3.0f), 0, pm.M(3.0f));
        ak4 ak4Var2 = this.f0;
        ak4Var2.l3 = false;
        ak4Var2.setOnItemClickListener(new si3(this, b3));
        this.d0.addView(this.f0, g2i.e(-1, -1, 48));
        ds4 ds4Var = new ds4(this.resourceProvider, context2, true);
        this.y0 = ds4Var;
        ds4Var.setContentDescription(rf6.L0(2131743972));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new qi3(this, (byte) 19));
        cl3Var3.addView(this.y0, ds4.c());
        ds4 ds4Var2 = new ds4(context2, this.resourceProvider);
        this.x0 = ds4Var2;
        cl3Var3.addView(ds4Var2, ds4.b());
        this.x0.setOnClickListener(new qi3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && gg7.w1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            wj5 wj5Var = new wj5(context2, 2);
            wj5Var.s(8.0f);
            wj5Var.d = 8000L;
            wj5Var.j(true);
            wj5Var.h = pm.M(165.0f);
            wj5Var.r(true);
            f = 8.0f;
            wj5Var.v(pm.L2(rf6.L0(2131744130), neb.l(context2), "%s"));
            wj5Var.p(1.0f, -40.0f);
            wj5Var.i(getThemedColor(ave.oj));
            wj5Var.u0 = new xi3(this, (byte) 13);
            this.t0 = wj5Var;
            cl3Var3.addView(wj5Var, g2i.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        M5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.W0 == 3 || l3()) {
                ma2 ma2Var = new ma2(context2);
                this.D1 = ma2Var;
                ma2Var.setClipChildren(false);
                ?? r0 = this.D1;
                ybg ybgVar = this.w;
                r0.setWindowInsetsProvider(ybgVar);
                ma2 ma2Var2 = this.D1;
                ma2Var2.setInputIslandBubbleDrawable(r5.b(ma2Var2, u3h.o(this.resourceProvider)));
                ma2 ma2Var3 = this.D1;
                ma2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(ma2Var3, u3h.o(this.resourceProvider)));
                ln0 ln0Var = new ln0(this.B4.b(this.D1, null));
                if (!oia.f() || a3i.e(262144)) {
                    ln0Var.b(pm.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(ln0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                uj3 uj3Var = this.G1;
                if (uj3Var != null) {
                    uj3Var.n1();
                }
                uj3 uj3Var2 = new uj3(this, getParentActivity(), cl3Var3);
                this.G1 = uj3Var2;
                uj3Var2.setInAppInsetsController(ybgVar);
                this.G1.l6 = false;
                cl3Var3.setClipChildren(false);
                cl3Var3.setClipToPadding(false);
                uj3 uj3Var3 = this.G1;
                uj3Var3.getClass();
                uj3Var3.a3 = !pm.E && ((wu1Var = uj3Var3.H3) == null || !wu1Var.isInBubbleMode());
                this.G1.N1(false, false, false);
                this.G1.Y1(true, false);
                this.G1.r2.setPadding(0, pm.M(1.0f), pm.M(20.0f), 0);
                f3 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, g2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                cl3Var3.addView(this.D1.getFadeView(), g2i.c(-1.0f, -1));
                cl3Var3.addView(this.D1, g2i.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new vj3(this));
                wj3 wj3Var = new wj3(this, context2, this.resourceProvider);
                this.H1 = wj3Var;
                int M = pm.M(52.0f);
                int M2 = pm.M(38.0f);
                wj3Var.O = M;
                wj3Var.P = M2;
                wj3 wj3Var2 = this.H1;
                float M3 = pm.M(7.0f);
                float M4 = pm.M(f);
                wj3Var2.S = M3;
                wj3Var2.T = M4;
                wj3 wj3Var3 = this.H1;
                wj3Var3.w0 = true;
                cl3Var3.addView(wj3Var3, g2i.e(ws7.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new qi3(this, b));
                this.H1.setOnLongClickListener(new wi3(this, b2));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                dd8.n(this.J1, pm.M(12.0f));
                yk3Var = this.D0;
                if (yk3Var != null) {
                    cn0 b10 = r5.b(yk3Var, u3h.s(this.resourceProvider));
                    qp8.s(b10, pm.M(18.0f), 6.666f);
                    this.D0.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
                    this.D0.setBlurredBackground(b10);
                    this.D0.l(new xi3(this, (byte) 2), new xi3(this, b));
                    cl3Var3.addView(this.D0, g2i.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                xk3Var = this.b0;
                if (xk3Var != null) {
                    xk3Var.setupBlurredBackground(r5.b(xk3Var, u3h.o(this.resourceProvider)));
                }
                bk3 bk3Var = new bk3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = bk3Var;
                bk3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? pm.M(68.0f) : pm.O(16.66f));
                bk3 bk3Var2 = this.I0;
                bk3Var2.p0 = false;
                bk3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    gg7.w1(this.currentAccount).M1();
                }
                cl3Var3.addView(this.actionBar, g2i.c(-2.0f, -1));
                if (!this.q2) {
                    no noVar = new no(context2);
                    this.J3 = noVar;
                    cl3Var3.addView(noVar, g2i.e(20, 20, 51));
                }
                xk3Var2 = this.b0;
                if (xk3Var2 != null) {
                    cl3Var3.addView(xk3Var2, g2i.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = cl3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(pm.M(4.0f));
                    bwe.d(this.actionBar, ave.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    bwe.b(this.actionBar, ave.I8, getResourceProvider(), false);
                    bwe.a(this.actionBar, ave.H8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(ave.K8), false);
                    this.actionBar.P(getThemedColor(ave.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    wb wbVar = new wb((byte) 13, context2, this);
                    this.O0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(en2.p(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new qi3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    cl3Var3.addView(this.O0, g2i.c(-1.0f, -1));
                }
                this.k1.setColor(getThemedColor(i12));
                this.v3 = false;
                if (this.s2 == null) {
                    t5(true, false);
                    this.b0.r.setText(this.s2);
                    this.b0.r.setSelection(this.s2.length());
                } else if (this.t2 != null) {
                    u5(true, false, false, true);
                    this.c0.b(true);
                    this.b0.r.setText(this.t2);
                    this.b0.r.setSelection(this.t2.length());
                    this.t2 = null;
                    xk3 xk3Var4 = this.b0;
                    if (xk3Var4 != null) {
                        xk3Var4.setTranslationY(B3() + (-pm.M(36.0f)));
                    }
                } else {
                    t5(false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                cl3 cl3Var4 = (cl3) this.fragmentView;
                Objects.requireNonNull(cl3Var4);
                aVar3.setDrawBlurBackground(new mm2(cl3Var4, (byte) 26));
                this.K3 = new ek3(this, context2, cl3Var3, context2);
                C5(true, false);
                this.K3.setOpenProgress(f3);
                cl3Var3.addView(this.I0, g2i.c(81.0f, -1));
                cl3Var3.addView(this.K3, g2i.c(-1.0f, -1));
                this.J0 = new kl3(context2);
                ml3Var = this.O1;
                if (ml3Var != null) {
                    cl3Var3.addView(ml3Var, g2i.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && gd2.c(this.e3)) {
                    fn2 fn2Var = new fn2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) rf6.L0(2131751912));
                    spannableStringBuilder2.setSpan(fn2Var, 0, 1, 33);
                    k61 k61Var = new k61(context2, this.resourceProvider);
                    this.z0 = k61Var;
                    k61Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new ug3(this, new bf[1], (byte) 2));
                    kz1 kz1Var = new kz1(getContext());
                    this.A0 = kz1Var;
                    kz1Var.setupColorKey(ave.U6);
                    this.A0.setFadeZoneBottom(pm.M(f2) + pm.n);
                    this.A0.setFadeHeightBottom(pm.M(24.0f));
                    cl3Var3.addView(this.A0, g2i.g());
                    cl3Var3.addView(this.z0, g2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
                }
                O5(false);
                F5(false);
                i3();
                f3();
                h3();
                g3();
                e3();
                Y2();
                this.b0.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new ri3(this, (byte) 6);
                View view = this.fragmentView;
                ri3 ri3Var = new ri3(this, (byte) 7);
                WeakHashMap weakHashMap = fqf.a;
                xpf.i(view, ri3Var);
                return this.fragmentView;
            }
        } else {
            ml3 ml3Var2 = new ml3(context2);
            this.O1 = ml3Var2;
            byte b11 = 17;
            ml3Var2.setOnAnimatedHeightChangedListener(new xi3(this, b11));
            cn0 a5 = r5.a(this.O1);
            a5.q(u3h.o(this.resourceProvider));
            a5.r(pm.M(7.0f));
            f2 = 72.0f;
            this.O1.setPadding(pm.M(11.0f), pm.M(21.0f), pm.M(11.0f), pm.M(21.0f));
            this.O1.setBlurredBackground(a5);
            this.O1.setDefaultRadiusDp(this.d3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.L1 = frameLayout;
            this.O1.addView(frameLayout);
            this.O1.i(5, this.L1);
            this.O1.h(this.L1);
            this.O1.j(this.L1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.N1 = frameLayout2;
            this.O1.addView(frameLayout2);
            b = 4;
            this.O1.i(4, this.N1);
            this.O1.h(this.N1);
            this.O1.j(this.N1, true, false);
            sj3 sj3Var = new sj3(this, context2, this, (byte) 0);
            this.K1 = sj3Var;
            this.L1.addView(sj3Var);
            sj3 sj3Var2 = new sj3(this, context2, this, (byte) 1);
            this.M1 = sj3Var2;
            this.N1.addView(sj3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            hm3 hm3Var = new hm3(context2);
            this.R1 = hm3Var;
            hm3Var.setBackground(ave.L0(false));
            A5();
            h81.k0(new mi3(this, b2));
            h81.t0(new z82(this, b11));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                to2 to2Var = new to2(this.resourceProvider, context2, true);
                this.V1 = to2Var;
                to2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, rf6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(ave.L0(false));
                this.V1.setOnClickListener(new qi3(this, b3));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f3 = 0.0f;
        yk3Var = this.D0;
        if (yk3Var != null) {
        }
        xk3Var = this.b0;
        if (xk3Var != null) {
        }
        bk3 bk3Var3 = new bk3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = bk3Var3;
        bk3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? pm.M(68.0f) : pm.O(16.66f));
        bk3 bk3Var22 = this.I0;
        bk3Var22.p0 = false;
        bk3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            gg7.w1(this.currentAccount).M1();
        }
        cl3Var3.addView(this.actionBar, g2i.c(-2.0f, -1));
        if (!this.q2) {
        }
        xk3Var2 = this.b0;
        if (xk3Var2 != null) {
        }
        this.B0 = cl3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        bwe.b(this.actionBar, ave.I8, getResourceProvider(), false);
        bwe.a(this.actionBar, ave.H8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(ave.K8), false);
        this.actionBar.P(getThemedColor(ave.L8), true);
        if (!this.q2) {
            wb wbVar2 = new wb((byte) 13, context2, this);
            this.O0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(en2.p(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new qi3(this, (byte) 6));
            this.O0.setVisibility(8);
            cl3Var3.addView(this.O0, g2i.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        cl3 cl3Var42 = (cl3) this.fragmentView;
        Objects.requireNonNull(cl3Var42);
        aVar32.setDrawBlurBackground(new mm2(cl3Var42, (byte) 26));
        this.K3 = new ek3(this, context2, cl3Var3, context2);
        C5(true, false);
        this.K3.setOpenProgress(f3);
        cl3Var3.addView(this.I0, g2i.c(81.0f, -1));
        cl3Var3.addView(this.K3, g2i.c(-1.0f, -1));
        this.J0 = new kl3(context2);
        ml3Var = this.O1;
        if (ml3Var != null) {
        }
        if (this.d3 != 0) {
            fn2 fn2Var2 = new fn2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) rf6.L0(2131751912));
            spannableStringBuilder22.setSpan(fn2Var2, 0, 1, 33);
            k61 k61Var2 = new k61(context2, this.resourceProvider);
            this.z0 = k61Var2;
            k61Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new ug3(this, new bf[1], (byte) 2));
            kz1 kz1Var2 = new kz1(getContext());
            this.A0 = kz1Var2;
            kz1Var2.setupColorKey(ave.U6);
            this.A0.setFadeZoneBottom(pm.M(f2) + pm.n);
            this.A0.setFadeHeightBottom(pm.M(24.0f));
            cl3Var3.addView(this.A0, g2i.g());
            cl3Var3.addView(this.z0, g2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
        }
        O5(false);
        F5(false);
        i3();
        f3();
        h3();
        g3();
        e3();
        Y2();
        this.b0.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new ri3(this, (byte) 6);
        View view2 = this.fragmentView;
        ri3 ri3Var2 = new ri3(this, (byte) 7);
        WeakHashMap weakHashMap2 = fqf.a;
        xpf.i(view2, ri3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        ds4.d(this.p0, loa.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, wx5 wx5Var) {
        if (this.currentAccount != i) {
            wx5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            dl3 dl3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            uj3 uj3Var = this.G1;
            CharSequence fieldText = uj3Var != null ? uj3Var.getFieldText() : null;
            launchActivity.P0(i);
            jl3 jl3Var = new jl3(this.arguments);
            jl3Var.H2 = dl3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    jl3Var.h5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        jl3Var.K2 = null;
                    } else {
                        jl3Var.K2 = charSequence;
                        jl3Var.J2 = null;
                        jl3Var.I2 = null;
                        if (jl3Var.G1 != null) {
                            jl3Var.K2(fieldText);
                        } else {
                            jl3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                jl3Var.I2 = null;
            } else {
                jl3Var.I2 = arrayList;
                jl3Var.J2 = null;
                jl3Var.R2 = false;
                if (jl3Var.G1 != null) {
                    jl3Var.K2(fieldText);
                } else {
                    jl3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(jl3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        il3 il3Var;
        if (oia.o() <= 1 || !a3i.e(32768)) {
            return;
        }
        il3[] il3VarArr = this.i0;
        if (z) {
            if (il3VarArr != null && (il3Var = il3VarArr[0]) != null) {
                il3Var.setLayerType(2, null);
                this.i0[0].setClipChildren(false);
                this.i0[0].setClipToPadding(false);
                this.i0[0].a.setClipChildren(false);
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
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
        if (il3VarArr != null) {
            int i = 0;
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i >= il3VarArr2.length) {
                    break;
                }
                il3 il3Var2 = il3VarArr2[i];
                if (il3Var2 != null) {
                    il3Var2.setLayerType(0, null);
                    il3Var2.setClipChildren(true);
                    il3Var2.setClipToPadding(true);
                    il3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            bk3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058f, code lost:
    
        if (gd2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        mf7 mf7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        e1a e1aVar;
        e1a e1aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == ws7.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i9 >= il3VarArr.length) {
                    break;
                }
                il3 il3Var = il3VarArr[i9];
                boolean Q4 = Q4(il3Var);
                if (this.E3 && Q4) {
                    pm.i3(new ov2(this, il3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(il3Var);
                }
                i9++;
            }
            yk3 yk3Var = this.D0;
            if (yk3Var != null && yk3Var.getVisibility() == 0) {
                this.D0.d();
            }
            P5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == ws7.z5) {
            Q5(0, true);
            il3[] il3VarArr2 = this.i0;
            if (il3VarArr2 != null) {
                for (il3 il3Var2 : il3VarArr2) {
                    if (il3Var2.getVisibility() == 0 && Q4(il3Var2)) {
                        xi3 xi3Var = this.W3;
                        pm.r(xi3Var);
                        pm.i3(xi3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (this.d3 != lqbVar.id) {
                return;
            }
            this.f3 = lqbVar;
            S2(false);
            if (this.i0 == null || this.X1) {
                return;
            }
            while (true) {
                il3[] il3VarArr3 = this.i0;
                if (i6 >= il3VarArr3.length) {
                    return;
                }
                W4(il3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == ws7.f2) {
                yk3 yk3Var2 = this.D0;
                if (yk3Var2 == null || yk3Var2.getVisibility() != 0) {
                    return;
                }
                yk3 yk3Var3 = this.D0;
                int defaultTabId = yk3Var3.getDefaultTabId();
                pv pvVar = yk3Var3.J;
                ArrayList arrayList2 = yk3Var3.h;
                int i10 = yk3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                mi4 mi4Var = (mi4) arrayList2.get(i10);
                if (mi4Var.d == yk3Var3.N.u0(mi4Var.a) || yk3Var3.N.u0(mi4Var.a) < 0) {
                    return;
                }
                pvVar.n1();
                if (yk3Var3.r0.get(i10) != mi4Var.a(true) || yk3Var3.m0) {
                    yk3Var3.m0 = true;
                    yk3Var3.requestLayout();
                    pvVar.setItemAnimator(yk3Var3.x0);
                    st stVar = yk3Var3.M;
                    if (stVar != null) {
                        stVar.f();
                    }
                    yk3Var3.Q = 0;
                    mi4 e = yk3Var3.e();
                    if (e != null) {
                        e.b(rf6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        yk3Var3.Q = dd8.v(24.0f, ((mi4) arrayList2.get(i11)).a(true), yk3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == ws7.i5) {
                Q5(0, true);
                return;
            }
            if (i == ws7.h5) {
                Q5(0, true);
                return;
            }
            if (i == ws7.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        il3[] il3VarArr4 = this.i0;
                        if (i12 >= il3VarArr4.length) {
                            break;
                        }
                        fl3 fl3Var = il3VarArr4[i12].a;
                        if (fl3Var != null) {
                            for (int i13 = 0; i13 < fl3Var.getChildCount(); i13++) {
                                View childAt = fl3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                yk3 yk3Var4 = this.D0;
                if (yk3Var4 != null) {
                    yk3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == ws7.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.t(true);
                    return;
                }
                return;
            }
            if (i == ws7.J4) {
                G5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                Q5(num.intValue(), true);
                yk3 yk3Var5 = this.D0;
                if (yk3Var5 != null && yk3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = gg7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = gg7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        iqb O0 = getMessagesController().O0(Long.valueOf(this.d3));
                        this.e3 = O0;
                        this.actionBar.setTitle(nth.l(O0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = gg7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                L5(zhf.h(i2).f(), true);
                return;
            }
            int i18 = ws7.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == ws7.a0) {
                Q5(0, true);
                return;
            }
            if (i == ws7.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                ds4 ds4Var = this.x0;
                if (ds4Var != null) {
                    z2 = ds4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (il3 il3Var3 : this.i0) {
                    il3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(t43.f);
                    this.h0.addUpdateListener(new oi3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    il3[] il3VarArr5 = this.i0;
                    if (i19 >= il3VarArr5.length) {
                        break;
                    }
                    if (!il3VarArr5[i19].a() || getMessagesController().F0() > 10) {
                        z4 = true;
                    } else {
                        this.i0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    Q5(0, true);
                    return;
                }
                return;
            }
            if (i != ws7.j0) {
                if (i == ws7.h0) {
                    Q5(0, true);
                    return;
                }
                if (i == ws7.I || i == ws7.J || i == ws7.L) {
                    int i20 = gg7.A5;
                    Q5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == ws7.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == ws7.R0) {
                    sk3 sk3Var = this.G0;
                    if (sk3Var == null || (e1aVar2 = sk3Var.h0) == null || (i5 = e1aVar2.l0) == 15) {
                        return;
                    }
                    int i21 = e1aVar2.w0;
                    wi7.c0(i21).a.b(new nu(i21, i5, (Object) new zm3(e1aVar2), (byte) 5));
                    return;
                }
                if (i == ws7.u0) {
                    int i22 = gg7.A5;
                    Q5(32768, true);
                    return;
                }
                if (i == ws7.U0) {
                    sk3 sk3Var2 = this.G0;
                    if (sk3Var2 == null || (e1aVar = sk3Var2.h0) == null) {
                        return;
                    }
                    e1aVar.f();
                    return;
                }
                if (i == ws7.V1) {
                    int connectionState = ConnectionsManager.getInstance(l5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        G5(true, false);
                        return;
                    }
                    return;
                }
                if (i == ws7.k5) {
                    G5(true, false);
                    sk3 sk3Var3 = this.G0;
                    if (sk3Var3 != null) {
                        int currentPosition = sk3Var3.getCurrentPosition();
                        to0 to0Var = sk3Var3.c0;
                        K5(to0Var != null && to0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == ws7.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        s8d s8dVar = (s8d) objArr[1];
                        iqb iqbVar = (iqb) objArr[2];
                        if (s8dVar == null || !s8dVar.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        Runnable fj3Var = new fj3(this, iqbVar, longValue, booleanValue, s8dVar, z);
                        q3();
                        if (this.C0[0] == null) {
                            fj3Var.run();
                            return;
                        }
                        if (gd2.c0(iqbVar)) {
                            fj3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(booleanValue ? 1 : 95, longValue, fj3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == ws7.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.b3;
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
                if (i == ws7.P2) {
                    C5(true, true);
                    P5(-1, true);
                    return;
                }
                if (i == ws7.Q2) {
                    z3 = true;
                } else if (i != ws7.R2) {
                    if (i == ws7.S2) {
                        n5();
                        return;
                    }
                    if (i == ws7.u1) {
                        p5();
                        A5();
                        gg7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                tl6 tl6Var = new tl6();
                                xi3 xi3Var2 = new xi3(this, (byte) 14);
                                xi3 xi3Var3 = new xi3(this, b2);
                                boolean z5 = c == 2;
                                tl6Var.J = (byte) 3;
                                tl6Var.a = 12;
                                tl6Var.j0 = xi3Var2;
                                tl6Var.k0 = xi3Var3;
                                tl6Var.m0 = z5;
                                tl6Var.n0 = true;
                                presentFragment(tl6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == ws7.M) {
                            ds4 ds4Var2 = this.x0;
                            if (ds4Var2 != null) {
                                ds4Var2.b.a(true, true);
                            }
                            il3[] il3VarArr6 = this.i0;
                            if (il3VarArr6 != null) {
                                for (il3 il3Var4 : il3VarArr6) {
                                    rj3 rj3Var = il3Var4.d;
                                    rj3Var.U = false;
                                    rj3Var.e = true;
                                    rj3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ws7.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            sk3 sk3Var4 = this.G0;
                            HashMap hashMap = sk3Var4.F0;
                            SparseArray sparseArray = sk3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof hj4) {
                                    ((hj4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < sk3Var4.getChildCount(); i25++) {
                                if (sk3Var4.getChildAt(i25) instanceof hj4) {
                                    ((hj4) sk3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            sk3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                bj4 bj4Var = (bj4) arrayList4.get(i26);
                                z77 z77Var = (z77) hashMap.get(bj4Var);
                                if (z77Var != null) {
                                    long E0 = z77.E0(z77Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (z77Var.j1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(bj4Var);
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
                                sk3Var4.D0.a(hashMap.size(), true);
                                t7 t7Var = sk3Var4.I0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ws7.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    il3[] il3VarArr7 = this.i0;
                                    if (i7 >= il3VarArr7.length) {
                                        break;
                                    }
                                    rl3 rl3Var = il3VarArr7[i7].d.T;
                                    if (rl3Var != null) {
                                        rl3Var.a.clear();
                                        rl3Var.b.clear();
                                        rl3Var.c.clear();
                                        rl3Var.d.clear();
                                        pm.r(rl3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = ct1.m1;
                            return;
                        }
                        if (i == ws7.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            fo5 fo5Var = this.parentLayout;
                            if (fo5Var == null || fo5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == ws7.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == ws7.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                q93 q93Var = this.a4;
                                if (!booleanValue3) {
                                    if (q93Var == null || q93Var.getTag() == null) {
                                        return;
                                    }
                                    q93 q93Var2 = this.a4;
                                    q93Var2.animate().setListener(null).cancel();
                                    q93Var2.animate().setListener(new w5((Object) this, (Object) q93Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (q93Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    q93 q93Var3 = new q93(context);
                                    LinearLayout j = dd8.j(context, 1);
                                    d79 d79Var = new d79(context);
                                    d79Var.f(R.raw.db_migration_placeholder, ws7.f2, ws7.f2, null);
                                    d79Var.getAnimatedDrawable().G(1);
                                    d79Var.d();
                                    j.addView(d79Var, g2i.r(ws7.f2, ws7.f2, 1));
                                    TextView textView = new TextView(context);
                                    os2.q(24.0f, 1, 2131747310, textView, null);
                                    int i30 = ave.A6;
                                    bwe.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView l = dd8.l(j, textView, g2i.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    l.setLineSpacing(pm.M(2.0f), 1.0f);
                                    os2.q(14.0f, 1, 2131747309, l, null);
                                    bwe.X(l, i30, null);
                                    l.setGravity(1);
                                    TextView l2 = dd8.l(j, l, g2i.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    os2.q(14.0f, 1, 2131747308, l2, null);
                                    bwe.X(l2, i30, null);
                                    l2.setGravity(1);
                                    j.addView(l2, g2i.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    q93Var3.addView(j, g2i.e(-1, -2, 16));
                                    bwe.h(ave.X5, null, q93Var3);
                                    q93Var3.setOnTouchListener(new p93());
                                    this.a4 = q93Var3;
                                    q93Var3.setAlpha(0.0f);
                                    ((cl3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == ws7.j5) {
                            U2();
                            return;
                        }
                        if (i == ws7.v5) {
                            L5((s8d) objArr[0], true);
                            return;
                        }
                        if (i == ws7.o5) {
                            L5(zhf.h(i2).f(), true);
                            M5();
                            return;
                        }
                        if (i == ws7.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().m3(this.b3);
                            return;
                        }
                        if (i == ws7.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                il3[] il3VarArr8 = this.i0;
                                if (i8 >= il3VarArr8.length) {
                                    return;
                                }
                                il3 il3Var5 = il3VarArr8[i8];
                                if (il3Var5 != null && (((i3 = il3Var5.s) == 7 || i3 == 8) && (mf7Var = getMessagesController().Q[il3Var5.s - 7]) != null && intValue5 == mf7Var.a)) {
                                    il3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != ws7.R1) {
                                if (i == ws7.E5) {
                                    O5(this.Z);
                                    Q5(0, true);
                                    return;
                                }
                                if (i == ws7.c3) {
                                    M5();
                                    return;
                                }
                                if (i == ws7.g3) {
                                    A5();
                                    return;
                                }
                                if (i == ws7.p5) {
                                    A5();
                                    return;
                                }
                                if (i == ws7.E3 || i == ws7.G3) {
                                    A5();
                                    return;
                                } else if (i == ws7.W3) {
                                    A5();
                                    return;
                                } else {
                                    if (i == ws7.X3) {
                                        A5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                il3[] il3VarArr9 = this.i0;
                                if (i31 >= il3VarArr9.length) {
                                    return;
                                }
                                il3 il3Var6 = il3VarArr9[i31];
                                if (il3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < il3Var6.a.getChildCount()) {
                                            View childAt2 = il3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof hh3) {
                                                hh3 hh3Var = (hh3) childAt2;
                                                if (longValue4 == hh3Var.getDialogId()) {
                                                    hh3Var.v();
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
                V4(z3);
                P5(-1, true);
                return;
            }
            if (this.i0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                il3[] il3VarArr10 = this.i0;
                if (i33 >= il3VarArr10.length) {
                    int i34 = gg7.A5;
                    Q5(512, true);
                    return;
                }
                if (il3VarArr10[i33].a() && pm.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    vi7 vi7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = vi7Var.a;
                        if (longValue5 == j2 && longValue6 == vi7Var.b) {
                            vi7Var.a = 0L;
                            vi7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        vi7Var.a = longValue5;
                        vi7Var.b = longValue6;
                    }
                    this.i0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof cy0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        wb wbVar;
        boolean z = !this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        lh3 lh3Var = this.N3;
        if (lh3Var != null) {
            ((hn6) lh3Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        gg7.w1(this.currentAccount).k0(null);
    }

    public final void e5(boolean z) {
        fl3 fl3Var;
        l86 l86Var;
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null) {
            for (il3 il3Var : il3VarArr) {
                if (il3Var != null && (fl3Var = il3Var.a) != null && (l86Var = (l86) fl3Var.getLayoutManager()) != null) {
                    l86Var.u = z;
                }
            }
        }
    }

    public final void f3() {
        Z2();
        ds4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            gg7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
            A5();
        }
    }

    public final void f5(float f) {
        il3[] il3VarArr = this.i0;
        if (il3VarArr != null) {
            int paddingTop = il3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i >= il3VarArr2.length) {
                    break;
                }
                il3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        c41 c41Var = this.t3;
        if (c41Var != null) {
            c41Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            no noVar = this.J3;
            float f2 = (int) f;
            float f3 = noVar.f;
            noVar.h = f2;
            noVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(o3i.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        wx5 wx5Var = this.P0;
        if (wx5Var != null) {
            wx5Var.v();
        }
    }

    public final void g3() {
        String M0 = rf6.M0(A3() > 0.5f ? 2131745235 : 2131745342, null);
        this.b0.r.setContentDescription(M0);
        this.b0.r.setHint(M0);
    }

    public final void g4(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            S4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().o0 = true;
        S4(arrayList, i, false, false, z ? hashSet : null);
        gg7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(ws7.r, Boolean.TRUE);
        getMessagesController().H(this.b3);
        int i2 = this.b3;
        if (i2 == 0 || v3(this.currentAccount, this.i0[0].s, i2, false).size() != 0) {
            return;
        }
        this.i0[0].a.setEmptyView(null);
        this.i0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void g5(float f) {
        this.C1 = f;
        H5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (oia.o() != 0) {
            a3i.e(32768);
        }
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ao5 getBackButtonState() {
        return (N3() || this.K3.f) ? ao5.a : ao5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? ws7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new oi3(this, (byte) 1));
        this.j4.setInterpolator(t43.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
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
        t7 t7Var = this.q0;
        if (t7Var != null) {
            arrayList.add(new dwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.n8));
        }
        int i2 = this.b3;
        sk3 sk3Var = this.G0;
        if (i2 == 0) {
            if (sk3Var != null) {
                arrayList.add(new dwe(sk3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
            }
            arrayList.add(new dwe(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{ave.q1}, (cwe) null, !this.a0 ? ave.u8 : ave.Pl));
            arrayList.add(new dwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
            arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        } else {
            if (sk3Var != null) {
                arrayList.add(new dwe(sk3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
            }
            arrayList.add(new dwe(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{ave.q1}, (cwe) null, !this.a0 ? ave.J8 : ave.Pl));
            arrayList.add(new dwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K8));
            arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.L8));
        }
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = ave.s8;
        arrayList.add(new dwe(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.D()) {
                arrayList.add(new dwe(this.D0, 0, new Class[]{qi4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (cwe) null, ave.E8));
                arrayList.add(new dwe(this.D0.getTabsContainer(), 262148, new Class[]{oi4.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.C8));
                arrayList.add(new dwe(this.D0.getTabsContainer(), 262148, new Class[]{oi4.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.D8));
                arrayList.add(new dwe(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F8));
            } else {
                arrayList.add(new dwe(this.D0, 0, new Class[]{qi4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (cwe) null, ave.pi));
                arrayList.add(new dwe(this.D0.getTabsContainer(), 262148, new Class[]{oi4.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.oi));
                arrayList.add(new dwe(this.D0.getTabsContainer(), 262148, new Class[]{oi4.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.ni));
            }
        }
        arrayList.addAll(eai.a(new q20(this, (byte) 6), ave.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                sk3 sk3Var2 = this.G0;
                if (sk3Var2 != null) {
                    view = sk3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new dwe(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c6));
                        arrayList.add(new dwe(view2, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
                        int i5 = qa5.h;
                        arrayList.add(new dwe(view2, 4, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                il3[] il3VarArr = this.i0;
                if (il3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < il3VarArr.length ? il3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.i0 != null) {
            int i6 = 0;
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i6 >= il3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    fl3 fl3Var = il3VarArr2[i6].a;
                    int i7 = ave.X5;
                    arrayList.add(new dwe(fl3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i7));
                    i = i7;
                } else {
                    fl3 fl3Var2 = il3VarArr2[i6].a;
                    int i8 = ave.X5;
                    arrayList.add(new dwe(fl3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i8));
                    i = i8;
                }
                boolean z = oia.a;
                int i9 = ave.k6;
                arrayList.add(new dwe(this.i0[i6].a, 0, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i9));
                arrayList.add(new dwe(this.i0[i6].a, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i9));
                arrayList.add(new dwe(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new dwe((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new dwe(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.oj));
            i10++;
        }
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.i5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.k7));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.k5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.l5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.D5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.n5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.o5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.p5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.q5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.r5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.t5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.C5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.u5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.v5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.E5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.G5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.H5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.I5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.J5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.L5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.M5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.O5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.P5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.rj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.sj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.wj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.xj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.yj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.zj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Aj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Bj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Cj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Dj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ej));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ch));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Dh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Eh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ih));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Kh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Oh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Rh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Sh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Th));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ph));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qh));
        ak4 ak4Var = this.f0;
        if (ak4Var != null) {
            arrayList.addAll(ak4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        os3 os3Var = this.l0;
        if (os3Var != null) {
            os3Var.updateColors();
            this.l0.invalidate();
        }
        sk3 sk3Var3 = this.G0;
        if (sk3Var3 != null) {
            y0a y0aVar = sk3Var3.f0;
            SparseArray sparseArray = sk3Var3.h;
            u98 u98Var = sk3Var3.e0;
            for (int i11 = 0; i11 < u98Var.getChildCount(); i11++) {
                View childAt = u98Var.getChildAt(i11);
                if ((childAt instanceof f09) || (childAt instanceof hh3) || (childAt instanceof ki5)) {
                    arrayList.add(new dwe(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                }
            }
            for (int i12 = 0; i12 < sk3Var3.getChildCount(); i12++) {
                if (sk3Var3.getChildAt(i12) instanceof hj4) {
                    arrayList.addAll(((hj4) sk3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof hj4) {
                    arrayList.addAll(((hj4) view3).getThemeDescriptions());
                }
            }
            hj4 hj4Var = sk3Var3.S0;
            if (hj4Var != null) {
                arrayList.addAll(hj4Var.getThemeDescriptions());
            }
            arrayList.add(new dwe(y0aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe(y0aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s6));
            arrayList.addAll(eai.a(new q20(sk3Var3, (byte) 17), ave.s8));
        }
        hm3 hm3Var = this.R1;
        byte b = 18;
        if (hm3Var != null) {
            arrayList.addAll(eai.a(new q20(new qb3((Object) hm3Var, (byte) 8), b), ave.X5, ave.A6, ave.s6));
        }
        vff vffVar = this.S1;
        if (vffVar != null) {
            arrayList.addAll(eai.a(new q20(new qb3((Object) vffVar, (byte) 9), b), ave.X5, ave.A6, ave.s6, ave.C6, ave.k7));
        }
        o9 o9Var = this.Q1;
        if (o9Var != null) {
            arrayList.addAll(eai.a(new q20(new qb3((Object) o9Var, (byte) 10), b), ave.X5, ave.A6, ave.s6, ave.C6, ave.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - o3i.a(((-this.R) - y3()) / pm.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(int i, long j, iqb iqbVar, boolean z, boolean z2) {
        iqb iqbVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && gd2.T(iqbVar)) {
            iqbVar2 = iqbVar;
            if (!iqbVar2.megagroup || gd2.t0(iqbVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            iqbVar2 = iqbVar;
        }
        if (i == 102 && (i4 = this.b3) != 0 && v3(this.currentAccount, this.i0[0].s, i4, false).size() == 1) {
            this.i0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            c5(true, true);
            if (this.W1 != null) {
                i3 = 0;
                while (i3 < this.W1.size()) {
                    if (((qub) this.W1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            P2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView D3 = D3();
        if (D3 != null) {
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new ui3(this, i, j, iqbVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((qub) arrayList2.get(i6)).id == j) {
                i5 = i6;
                break;
            }
            i6++;
        }
        if (i == 102) {
            if (i2 < 0 || i5 >= 0 || (arrayList = this.W1) == null) {
                c5(false, true);
                return;
            }
            arrayList.remove(i2);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void h5(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.J2 = null;
            this.K2 = null;
            return;
        }
        this.J2 = str;
        this.K2 = null;
        this.I2 = null;
        if (this.G1 != null) {
            K2(charSequence);
        } else {
            this.e4 = charSequence;
        }
    }

    public final void i3() {
        if (this.d0 != null) {
            float f = (this.e0 != null ? 1.0f : 0.0f) * this.b.e;
            float V1 = pm.V1(0.98f, 1.0f, f);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f);
            this.d0.setVisibility(f > 0.0f ? 0 : 8);
        }
        trf trfVar = this.e0;
        zn0 zn0Var = this.s;
        if (trfVar != null) {
            float f2 = 1.0f - zn0Var.e;
            trfVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        ak4 ak4Var = this.f0;
        if (ak4Var != null) {
            float f3 = zn0Var.e;
            ak4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", zhf.h(this.currentAccount).e());
        presentFragment(new wu1(bundle));
    }

    public final void i5(float f) {
        if (oia.o() <= 0) {
            boolean z = n21.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (oia.o() > 1 && a3i.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-pm.M(40.0f));
                bk3 bk3Var = this.I0;
                if (bk3Var != null) {
                    bk3Var.setTranslationX(f2);
                }
                xk3 xk3Var = this.b0;
                if (xk3Var != null) {
                    xk3Var.setTranslationX(f2);
                }
                ek3 ek3Var = this.K3;
                if (ek3Var == null || ek3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -pm.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            bk3 bk3Var2 = this.I0;
            if (bk3Var2 != null) {
                bk3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            xk3 xk3Var2 = this.b0;
            if (xk3Var2 != null) {
                xk3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            ek3 ek3Var2 = this.K3;
            if (ek3Var2 == null || ek3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.H) {
                this.K3.getFragmentView().setScaleX(f6);
                this.K3.getFragmentView().setScaleY(f6);
                this.K3.getFragmentView().setTranslationX(f5);
            }
            this.K3.getFragmentView().setPivotX(0.0f);
            this.K3.getFragmentView().setPivotY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        ek3 ek3Var;
        return (this.o2 || (ek3Var = this.K3) == null || ek3Var.getFragment() == null) ? en2.h(getThemedColor(ave.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // gn6
    public final k45 j() {
        return this.v4;
    }

    public final void j3(boolean z) {
        if (this.G0 == null || this.actionBar == null) {
            return;
        }
        int i = pm.n;
        int M = pm.M(this.a);
        int i2 = this.t4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.e0 != null ? pm.M(50.0f) : 0);
        ml3 ml3Var = this.O1;
        int c = M2 + (ml3Var != null ? (int) ml3Var.c(pm.M(7.0f)) : 0);
        sk3 sk3Var = this.G0;
        SparseArray sparseArray = sk3Var.h;
        sk3Var.Z0 = c;
        sk3Var.a1 = i;
        u98 u98Var = sk3Var.e0;
        if (z) {
            u98Var.y1(0, c, 0, i);
        } else {
            u98Var.setPadding(0, c, 0, i);
        }
        sk3Var.S0.j(sk3Var.Z0, sk3Var.a1, z);
        y0a y0aVar = sk3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y0aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = sk3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != sk3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = sk3Var.a1;
            y0aVar.requestLayout();
        }
        l1a.P(sk3Var.l0, sk3Var.o0, sk3Var.Z0, sk3Var.a1, z);
        l1a.P(sk3Var.q0, sk3Var.t0, sk3Var.Z0, sk3Var.a1, z);
        l1a.P(sk3Var.x0, sk3Var.A0, sk3Var.Z0, sk3Var.a1, z);
        uo8 uo8Var = sk3Var.v0;
        int i5 = sk3Var.Z0;
        int i6 = sk3Var.a1;
        uo8Var.setClipToPadding(false);
        pgf pgfVar = uo8Var.c;
        uo8Var.N = z;
        uo8Var.setPadding(0, i5, 0, i6);
        if (z) {
            pgfVar.y1(0, i5, 0, i6);
        } else {
            pgfVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pgfVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        uo8Var.N = false;
        b0a b0aVar = sk3Var.M0;
        if (b0aVar != null) {
            b0aVar.b(sk3Var.Z0, sk3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof hj4) {
                ((hj4) view).j(sk3Var.Z0, sk3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < sk3Var.getChildCount(); i8++) {
            if (sk3Var.getChildAt(i8) instanceof hj4) {
                ((hj4) sk3Var.getChildAt(i8)).j(sk3Var.Z0, sk3Var.a1, z);
            }
        }
    }

    public final void j4(mkb mkbVar, LaunchActivity launchActivity) {
        mkbVar.side_menu_disclaimer_needed = false;
        mkbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, mkbVar, null, true);
        cw6 e0 = cw6.e0(this.currentAccount);
        ukb ukbVar = e0.b;
        if (ukbVar != null) {
            e0.getMessagesStorage().a.b(new bb7((Object) e0, (Object) ukbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5(il3 il3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            il3Var.a.setViewsOffset(f);
            il3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= pm.M(90.0f) || this.Y) {
                return;
            }
            bk3 bk3Var = this.I0;
            ValueAnimator valueAnimator = bk3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                bk3Var.i(bk3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new xi3(this, b));
            }
        }
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = pm.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(mkb mkbVar, LaunchActivity launchActivity) {
        pfe pfeVar = new pfe();
        pfeVar.bot = gg7.w1(this.currentAccount).s1(mkbVar.bot_id);
        pfeVar.enabled = true;
        pfeVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(pfeVar, new wo0((Object) this, (Object) mkbVar, (Object) launchActivity, (byte) 22), 66);
    }

    public final void k5() {
        getContactsController().B();
        mt mtVar = new mt(getParentActivity(), this.currentAccount, getResourceProvider(), new jf3(this, r1, (byte) 3), new qb3((Object) r1, (byte) 6));
        sy0 j = qp8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = mtVar;
        j.V0 = (byte) 49;
        j.show();
        sy0[] sy0VarArr = {j};
        j.F(ave.b5);
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(mkb mkbVar, LaunchActivity launchActivity) {
        if (mkbVar.inactive || mkbVar.side_menu_disclaimer_needed) {
            qqf.c(getParentActivity(), new se7(this, mkbVar, launchActivity, (byte) 16), null);
        } else {
            LaunchActivity.H0(launchActivity, this.currentAccount, mkbVar, null, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r26.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l5(hh3 hh3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        byte b2;
        LinearLayout linearLayout;
        jl3 jl3Var;
        char c;
        long j3;
        mf7 mf7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        boolean z;
        ?? r5;
        jl3 jl3Var2;
        long j4;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        final long j5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
        ArrayList arrayList2;
        mk3 mk3Var;
        final jl3 jl3Var3 = this;
        int i7 = ws7.s;
        boolean Y = gd2.Y(hh3Var.k2);
        byte b3 = 0;
        if (!hh3Var.R()) {
            long dialogId = hh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = hh3Var.getMessageId();
            if (!nth.B(dialogId)) {
                if (nth.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (jl3Var3.d3 == 0 || ((b = qoh.b(jl3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        iqb O0 = jl3Var3.getMessagesController().O0(Long.valueOf(-dialogId));
                        if (messageId == 0 || O0 == null || O0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -O0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z4 = jl3Var3.d3 == j && jl3Var3.getMessagesController().r4.Z0.f && jl3Var3.getMessagesController().Q0 && jl3Var3.getMessagesController().L0 != null && jl3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z4) {
                    LinearLayout linearLayout2 = new LinearLayout(jl3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    mk3 mk3Var2 = new mk3(jl3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(jl3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    mk3Var2.addView(linearLayout3);
                    int size = jl3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    c8 c8Var = null;
                    mk3 mk3Var3 = mk3Var2;
                    while (i8 < size) {
                        final mf7 mf7Var2 = (mf7) jl3Var3.getMessagesController().L0.get(i8);
                        if (mf7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = mf7Var2.a(l5.a(jl3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = jj4.y0(jl3Var3, mf7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var2 = new c8(2, null, jl3Var3.getParentActivity(), false, false);
                            c8Var2.setChecked(a);
                            String str = mf7Var2.b;
                            TextPaint paint = c8Var2.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            mk3 mk3Var4 = mk3Var3;
                            Spannable Q5 = z77.Q5(wx3.m(str, paint.getFontMetricsInt(), false, null, 0), mf7Var2.c, c8Var2.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var2.setEmojiCacheType(mf7Var2.n ? 26 : 0);
                            i6 = size;
                            c8Var2.k(Q5, 0, new wp4(jl3Var3.getParentActivity(), R.drawable.msg_folders, mf7Var2.m));
                            c8Var2.getTextView().setEmojiColor(jl3Var3.getThemedColor(ave.xi));
                            c8Var2.setMinimumWidth(ws7.p2);
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            mk3Var = mk3Var4;
                            dialogId = j5;
                            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: ej3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    mf7 mf7Var3 = mf7Var2;
                                    LongSparseIntArray longSparseIntArray = mf7Var3.j;
                                    jl3 jl3Var4 = jl3.this;
                                    boolean z5 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z5) {
                                        mf7Var3.h.remove(Long.valueOf(j7));
                                        mf7Var3.i.add(Long.valueOf(j7));
                                        yh4.H0(mf7Var3, mf7Var3.g, mf7Var3.b, mf7Var3.c, mf7Var3.n, mf7Var3.m, mf7Var3.h, mf7Var3.i, longSparseIntArray, false, false, true, true, false, jl3Var4, null);
                                        jl3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), mf7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                mf7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            mf7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            yh4.H0(mf7Var3, mf7Var3.g, mf7Var3.b, mf7Var3.c, mf7Var3.n, mf7Var3.m, mf7Var3.h, mf7Var3.i, longSparseIntArray, false, false, true, true, false, jl3Var4, null);
                                            mf7Var3 = mf7Var3;
                                        }
                                        jl3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), mf7Var3, null, null);
                                    }
                                    jl3Var4.H3(true);
                                    jl3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var2);
                            c8Var = c8Var2;
                            i8++;
                            jl3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            size = i6;
                            arrayList3 = arrayList2;
                            mk3Var3 = mk3Var;
                        }
                        arrayList2 = arrayList3;
                        mk3Var = mk3Var3;
                        i6 = size;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        dialogId = j5;
                        i8++;
                        jl3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        size = i6;
                        arrayList3 = arrayList2;
                        mk3Var3 = mk3Var;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr6 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    mk3 mk3Var5 = mk3Var3;
                    c8 c8Var3 = c8Var;
                    if (c8Var3 != null) {
                        c8Var3.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        b2 = 2;
                        z4 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(ave.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var4 = new c8(getParentActivity(), true, false);
                        c8Var4.k(rf6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        c8Var4.setMinimumWidth(ws7.p2);
                        b2 = 2;
                        c8Var4.setOnClickListener(new dg3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, b2));
                        linearLayout2.addView(c8Var4);
                        linearLayout2.addView(l8Var, g2i.o(-1, 8));
                        linearLayout2.addView(mk3Var5);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    b2 = 2;
                    linearLayout = null;
                }
                if (z4) {
                    b2 = 3;
                }
                e[] eVarArr = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, b2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z4) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    c8 c8Var5 = new c8(getParentActivity(), true, false);
                    c8Var5.k(rf6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    c8Var5.setMinimumWidth(ws7.p2);
                    c8Var5.setOnClickListener(new ug3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 3));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var5);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new mm2(eVarArr, (byte) 27));
                }
                if (Y) {
                    jl3Var = this;
                    c = 0;
                } else {
                    c8 c8Var6 = new c8(getParentActivity(), !z4, false);
                    if (hh3Var.getHasUnread()) {
                        c8Var6.k(rf6.M0(2131748287, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var6.k(rf6.M0(2131748286, null), R.drawable.msg_markunread, null);
                    }
                    c8Var6.setMinimumWidth(ws7.p2);
                    jl3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var6.setOnClickListener(new wh(jl3Var, hh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
                int i9 = jl3Var.i0[c].s;
                boolean z5 = (i9 == 7 || i9 == 8) && (!jl3Var.actionBar.D() || jl3Var.actionBar.E(null));
                if (z5) {
                    j3 = dialogId;
                    mf7Var = jl3Var.getMessagesController().Q[jl3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    mf7Var = null;
                }
                if (jl3Var.P3(qubVar)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    z = Y;
                    r5 = 0;
                } else {
                    ArrayList Y0 = jl3Var.getMessagesController().Y0(jl3Var.b3);
                    int size2 = Y0.size();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    while (true) {
                        if (i10 >= size2) {
                            zArr = zArr2;
                            z3 = z5;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                            z = Y;
                            break;
                        }
                        zArr = zArr2;
                        qub qubVar2 = (qub) Y0.get(i10);
                        ArrayList arrayList5 = Y0;
                        if (!(qubVar2 instanceof gvb)) {
                            if (!jl3Var.P3(qubVar2)) {
                                z3 = z5;
                                i5 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                z = Y;
                                if (!jl3Var.getMessagesController().K2(qubVar2.id, false)) {
                                    break;
                                }
                                i10++;
                                z5 = z3;
                                size2 = i5;
                                zArr2 = zArr;
                                Y = z;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                                Y0 = arrayList5;
                            } else {
                                z3 = z5;
                                i5 = size2;
                                if (nth.B(qubVar2.id)) {
                                    i12++;
                                } else {
                                    i11++;
                                }
                            }
                        } else {
                            z3 = z5;
                            i5 = size2;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                        z = Y;
                        i10++;
                        z5 = z3;
                        size2 = i5;
                        zArr2 = zArr;
                        Y = z;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        Y0 = arrayList5;
                    }
                    if (qubVar == null || jl3Var.P3(qubVar)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = nth.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (mf7Var == null || !mf7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z3 || mf7Var == null) ? (jl3Var.b3 == 0 && mf7Var == null) ? jl3Var.getUserConfig().p() ? jl3Var.getMessagesController().r4.q1.f() : jl3Var.getMessagesController().r4.p1.f() : jl3Var.getUserConfig().p() ? jl3Var.getMessagesController().j3 : jl3Var.getMessagesController().i3 : 100 - mf7Var.h.size();
                    boolean z6 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z6;
                }
                if (zArr[r5]) {
                    c8 c8Var7 = new c8(jl3Var.getParentActivity(), (z4 || !z) ? r5 : true, r5);
                    if (jl3Var.P3(qubVar)) {
                        c8Var7.k(rf6.M0(2131743257, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var7.k(rf6.M0(2131746776, null), R.drawable.msg_pin, null);
                    }
                    c8Var7.setMinimumWidth(ws7.p2);
                    long j7 = j3;
                    pp0 pp0Var = new pp0(jl3Var, mf7Var, qubVar, j7, (byte) 2);
                    jl3Var2 = jl3Var;
                    j4 = j7;
                    c8Var7.setOnClickListener(pp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var7);
                } else {
                    jl3Var2 = jl3Var;
                    j4 = j3;
                }
                if (nth.D(j4) && iif.D(jl3Var2.getMessagesController().b2(Long.valueOf(j4)))) {
                    z2 = true;
                    i = 0;
                } else {
                    c8 c8Var8 = new c8(jl3Var2.getParentActivity(), false, false);
                    if (jl3Var2.getMessagesController().t2(j4, 0L, null)) {
                        c8Var8.k(rf6.M0(2131743262, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var8.k(rf6.M0(2131747915, null), R.drawable.msg_mute, null);
                    }
                    c8Var8.setMinimumWidth(ws7.p2);
                    z2 = true;
                    c8Var8.setOnClickListener(new h00(jl3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var8);
                }
                if (z) {
                    if (jl3Var2.s2 != null) {
                        jl3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    jl3Var2.U4();
                    jl3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    jl3 jl3Var4 = new jl3(bundle2);
                    Point point = pm.q;
                    if (point.x > point.y) {
                        eVarArr[0] = jl3Var4;
                        jl3Var2.presentFragmentAsPreview(jl3Var4);
                        return false;
                    }
                    eVarArr[0] = jl3Var4;
                    jl3Var2.presentFragmentAsPreviewWithMenu(jl3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                c8 c8Var9 = new c8(jl3Var2.getParentActivity(), i, z2);
                c8Var9.setIconColor(jl3Var2.getThemedColor(ave.j7));
                int i14 = ave.k7;
                c8Var9.setTextColor(jl3Var2.getThemedColor(i14));
                c8Var9.i(0.12f, i14);
                c8Var9.k(rf6.M0(2131751521, null), R.drawable.msg_delete, null);
                c8Var9.setMinimumWidth(ws7.p2);
                c8Var9.setOnClickListener(new ug3(jl3Var2, arrayList, (byte) 4));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var9);
                if (!jl3Var2.getMessagesController().C(bundle, jl3Var2, null, null)) {
                    return false;
                }
                if (jl3Var2.s2 != null) {
                    jl3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                jl3Var2.U4();
                jl3Var2.parentLayout.setHighlightActionButtons(true);
                wu1 wu1Var = new wu1(bundle);
                Point point2 = pm.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = wu1Var;
                    jl3Var2.presentFragmentAsPreview(wu1Var);
                    return true;
                }
                eVarArr[0] = wu1Var;
                jl3Var2.presentFragmentAsPreviewWithMenu(wu1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                wu1Var.sa = true;
                try {
                    wu1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (hh3Var.getCurrentDialogFolderId() == 1) {
            J4(hh3Var);
            return false;
        }
        return false;
    }

    public final void m3() {
        if (!pm.S1()) {
            this.a2 = true;
            return;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            sk3 sk3Var = this.G0;
            if (sk3Var != null) {
                sk3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(mkb mkbVar) {
        cy0.l(this.currentAccount, mkbVar.bot_id, null);
    }

    public final void m5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.q0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.Y3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Y3 = animatorSet2;
        animatorSet2.setDuration(180L);
        t7 t7Var = this.q0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.q0, (Property<t7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new kk3(this, z, b));
        this.Y3.start();
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.t(true);
        this.v3 = false;
        C5(true, true);
    }

    public final /* synthetic */ void n4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.z3 = floatValue;
        this.i0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h3();
        Z2();
    }

    public final void n5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().V0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences g1 = gg7.g1();
        if (g1.getBoolean("filterhint", false)) {
            return;
        }
        g1.edit().putBoolean("filterhint", true).apply();
        pm.i3(new li3(this, (byte) 2), 1000L);
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        t6 v = this.actionBar.v(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ze0(true));
            bwe.s(this.l1, ave.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = ave.t8;
            bwe.R(imageView2, ave.d0(getThemedColor(i), 1, -1), null, bwe.M(i), getResourceProvider());
            this.l1.setOnClickListener(new qi3(this, b));
            v.addView(this.l1, g2i.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(pm.o());
        this.m1.setTextColor(getThemedColor(ave.s8));
        v.addView(this.m1, g2i.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new n42((byte) 3));
        this.p1 = v.f(100, R.drawable.msg_pin, pm.M(48.0f));
        this.q1 = v.f(ws7.o1, R.drawable.msg_mute, pm.M(48.0f));
        this.r1 = v.f(ws7.r1, R.drawable.msg_archive, pm.M(48.0f));
        this.o1 = v.g(ws7.m1, R.drawable.msg_delete, pm.M(48.0f), rf6.M0(2131751521, null));
        t7 g = v.g(0, R.drawable.ic_ab_other, pm.M(48.0f), rf6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), g2i.o(5, -1));
        this.v1 = g.e(ws7.p1, R.drawable.msg_archive, rf6.M0(2131754125, null));
        this.s1 = g.e(ws7.s1, R.drawable.msg_pin, rf6.M0(2131751376, null));
        this.t1 = g.e(ws7.t1, R.drawable.msg_addfolder, rf6.M0(2131750735, null));
        this.u1 = g.e(ws7.u1, R.drawable.msg_removefolder, rf6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, rf6.M0(2131748287, null));
        this.w1 = g.e(ws7.n1, R.drawable.msg_clear, rf6.M0(2131752012, null));
        this.y1 = g.e(ws7.q1, R.drawable.msg_block, rf6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new wi3(this, b2));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        z5(false);
    }

    public final /* synthetic */ void o4() {
        presentFragment(new PrivacySettingsActivity());
        pm.k3(this.parentLayout, "newChatsRow");
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o5() {
        int i;
        int i2;
        ArrayList<mkb> arrayList;
        ArrayList<mkb> arrayList2;
        LaunchActivity launchActivity;
        int i3;
        byte b;
        float f;
        okb okbVar;
        pi3 pi3Var;
        jf3 jf3Var;
        wue wueVar;
        int i4;
        int intValue;
        Integer num;
        int i5;
        wx5 K = wx5.K(this, this.o0);
        int i6 = ave.u8;
        K.V(getThemedColor(i6), getThemedColor(i6));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (gd2.N(this.e3)) {
                K.b(R.drawable.msg_customize, rf6.M0(2131751836, null), new li3(this, b2), false);
                K.k();
            }
            K.h(new li3(this, (byte) 11), rf6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new li3(this, (byte) 12), rf6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-pm.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, rf6.M0(2131754096, null), new li3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, rf6.M0(2131748918, null), new li3(this, (byte) 14), false);
            K.c0();
            K.a0(-pm.M(64.0f));
            return;
        }
        wue wueVar2 = this.resourceProvider;
        if (wueVar2 != null ? wueVar2.a() : ave.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743713;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743712;
        }
        K.b(i, rf6.M0(i2, null), new li3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, rf6.M0(2131751703, null), new li3(this, b4), false);
        K.b(R.drawable.msg_calls, rf6.M0(2131752539, null), new li3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, rf6.M0(2131747874, null), new li3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, rf6.M0(2131745430, null), new li3(this, (byte) 19), false);
        a aVar = a.a;
        if (getMessagesController().r4.D0.f) {
            K.b(R.drawable.ic_gram, rf6.M0(2131742601, null), new li3(this, (byte) 9), false);
        } else {
            ukb ukbVar = cw6.e0(zhf.w0).b;
            if (launchActivity2 != null && ukbVar != null && (arrayList = ukbVar.bots) != null && !arrayList.isEmpty()) {
                ArrayList<mkb> arrayList3 = ukbVar.bots;
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    mkb mkbVar = arrayList3.get(i7);
                    i7++;
                    mkb mkbVar2 = mkbVar;
                    if (mkbVar2.show_in_side_menu) {
                        pi3 pi3Var2 = new pi3(this, mkbVar2, launchActivity2, b3);
                        jf3 jf3Var2 = new jf3(this, mkbVar2, (byte) 2);
                        wue wueVar3 = K.d;
                        if (K.e != null) {
                            int i8 = ave.z8;
                            b = b4;
                            int i9 = ave.y8;
                            f = f2;
                            c8 c8Var = new c8(0, K.d, K.e, false, false);
                            c8Var.setPadding(pm.M(18.0f), b3, pm.M(18.0f), b3);
                            boolean z = mkbVar2.side_menu_disclaimer_needed;
                            String str = mkbVar2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = rre.b(str);
                            }
                            Pattern pattern = cw6.X1;
                            ArrayList<okb> arrayList4 = mkbVar2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    launchActivity = launchActivity2;
                                    okbVar = null;
                                    break;
                                }
                                okb okbVar2 = arrayList4.get(i10);
                                int i11 = i10 + 1;
                                okb okbVar3 = okbVar2;
                                launchActivity = launchActivity2;
                                if (okbVar3.name.equals("android_side_menu_static")) {
                                    okbVar = okbVar3;
                                    break;
                                } else {
                                    i10 = i11;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (okbVar != null) {
                                i3 = size;
                                ijb f3 = lr3.f(okbVar.icon, ave.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : ave.u0(i8, wueVar3), PorterDuff.Mode.SRC_IN);
                                }
                                tq5 c = tq5.c(okbVar.icon);
                                i4 = i8;
                                jf3Var = jf3Var2;
                                wueVar = wueVar3;
                                pi3Var = pi3Var2;
                                c8Var.l(charSequence, c, "24_24", f3, mkbVar2);
                                wf0 wf0Var = c8Var.h;
                                if (wf0Var != null) {
                                    wf0Var.setLayoutParams(g2i.e(24, 24, (rf6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                i3 = size;
                                pi3Var = pi3Var2;
                                jf3Var = jf3Var2;
                                wueVar = wueVar3;
                                i4 = i8;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i9, i4);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : ave.u0(i4, wueVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i9);
                                }
                                c8Var.setOnClickListener(new kx5(K, pi3Var, (byte) 0));
                                c8Var.setOnLongClickListener(new u0(K, jf3Var, (byte) 4));
                                i5 = K.j0;
                                if (i5 <= 0) {
                                    c8Var.setMinimumWidth(pm.M(i5));
                                    K.r(c8Var, g2i.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, g2i.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                size = i3;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = ave.u0(i9, wueVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : ave.u0(i4, wueVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : ave.u0(i4, wueVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new kx5(K, pi3Var, (byte) 0));
                            c8Var.setOnLongClickListener(new u0(K, jf3Var, (byte) 4));
                            i5 = K.j0;
                            if (i5 <= 0) {
                            }
                            b4 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            size = i3;
                            f2 = f;
                            b3 = 0;
                        }
                    }
                    arrayList2 = arrayList3;
                    launchActivity = launchActivity2;
                    i3 = size;
                    b = b4;
                    f = f2;
                    b4 = b;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    size = i3;
                    f2 = f;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, rf6.M0(2131745018, null), new li3(this, (byte) 10), false);
        }
        c8 c8Var2 = this.s0;
        if (c8Var2 != null) {
            bwe.X(c8Var2.b, ave.Ji, getResourceProvider());
            this.s0.setOnClickListener(new ug3(this, K, (byte) 1));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !oia.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-pm.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.K3.c() || !this.K3.getFragment().onBackPressed(z)) {
            wx5 wx5Var = this.P0;
            if (wx5Var == null) {
                yk3 yk3Var = this.D0;
                if (yk3Var == null || !yk3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.D()) {
                        if (!this.b.f) {
                            yk3 yk3Var2 = this.D0;
                            if (yk3Var2 != null && yk3Var2.getVisibility() == 0 && !this.m3) {
                                yk3 yk3Var3 = this.D0;
                                if (!yk3Var3.T && !this.r3) {
                                    ArrayList arrayList = yk3Var3.h;
                                    if (!arrayList.isEmpty() && yk3Var3.P != ((mi4) arrayList.get(0)).a) {
                                        if (z) {
                                            yk3 yk3Var4 = this.D0;
                                            ArrayList arrayList2 = yk3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                yk3Var4.i((mi4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            uj3 uj3Var = this.G1;
                            if (uj3Var == null || !uj3Var.a1()) {
                                bk3 bk3Var = this.I0;
                                if (bk3Var.S != 0 || bk3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                bk3Var.h.E0(0);
                                return false;
                            }
                            if (z) {
                                this.G1.R0(true);
                            }
                        } else if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        sk3 sk3Var = this.G0;
                        if (sk3Var != null && sk3Var.getVisibility() == 0) {
                            this.G0.Q(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    yk3Var.setIsEditing(false);
                    m5(false);
                    return false;
                }
            } else if (z) {
                wx5Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            sk3 sk3Var2 = this.G0;
            if (sk3Var2 != null) {
                sk3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        yk3 yk3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                sk3 sk3Var = this.G0;
                if (sk3Var != null) {
                    sk3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (yk3Var = this.D0) != null && yk3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        if (!isInPreviewMode() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        e3();
        this.v0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences g1 = gg7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                gg7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                k5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (uv2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        pm.i3(new xi3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wx5 wx5Var = this.P0;
        if (wx5Var != null) {
            wx5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        bf bfVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (bfVar = this.Y1) != null && dialog == bfVar && getParentActivity() != null) {
            J2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.q2 = bundle.getBoolean("onlySelect", false);
            this.r2 = this.arguments.getBoolean("canSelectTopics", false);
            this.v2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.W0 = this.arguments.getInt("dialogsType", 0);
            this.S0 = this.arguments.getBoolean("quote", false);
            this.R0 = this.arguments.getBoolean("reply_to", false);
            this.T0 = this.arguments.getLong("reply_to_author", 0L);
            this.U0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.V0 = this.arguments.getLong("forward_into_channel", 0L);
            this.k2 = this.arguments.getString("selectAlertString");
            this.l2 = this.arguments.getString("selectAlertStringGroup");
            this.m2 = this.arguments.getString("addToGroupAlertString");
            this.w2 = this.arguments.getBoolean("allowSwitchAccount");
            this.x2 = this.arguments.getBoolean("checkCanWrite", true);
            this.y2 = this.arguments.getBoolean("afterSignup", false);
            this.b3 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.d3 = j;
            if (j != 0) {
                this.e3 = getMessagesController().O0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().P0(this.d3);
            }
            this.n2 = this.arguments.getBoolean("resetDelegate", true);
            this.X0 = this.arguments.getInt("messagesCount", 0);
            this.Y0 = this.arguments.getInt("hasPoll", 0);
            this.Z0 = this.arguments.getBoolean("hasInvoice", false);
            this.z2 = this.arguments.getBoolean("showSetPasswordConfirm", this.z2);
            this.arguments.getInt("otherwiseRelogin");
            this.A2 = this.arguments.getBoolean("allowGroups", true);
            this.B2 = this.arguments.getBoolean("allowMegagroups", true);
            this.C2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.D2 = this.arguments.getBoolean("allowChannels", true);
            this.E2 = this.arguments.getBoolean("allowUsers", true);
            this.F2 = this.arguments.getBoolean("allowBots", true);
            this.G2 = this.arguments.getBoolean("closeFragment", true);
            this.J = this.arguments.getBoolean("allowGlobalSearch", true);
            this.a0 = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.K = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = gg7.h1().getBoolean("askAboutContacts", true);
            oia.t();
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new r7g(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(ws7.r4);
            if (!this.q2) {
                this.O3.d(ws7.R4);
                this.O3.d(ws7.J4);
                this.O3.b(ws7.S2);
                this.O3.b(ws7.f2);
            }
            r7g r7gVar = this.O3;
            r7gVar.b(ws7.r);
            r7gVar.b(ws7.P2);
            r7gVar.b(ws7.Q2);
            r7gVar.b(ws7.R2);
            r7gVar.b(2);
            r7gVar.b(ws7.a0);
            r7gVar.b(ws7.N);
            r7gVar.b(ws7.J2);
            r7gVar.b(ws7.j0);
            r7gVar.b(ws7.h0);
            r7gVar.b(ws7.I);
            r7gVar.b(ws7.J);
            r7gVar.b(ws7.L);
            r7gVar.b(ws7.R0);
            r7gVar.b(ws7.u0);
            r7gVar.b(ws7.z5);
            r7gVar.b(ws7.U0);
            r7gVar.b(ws7.V1);
            r7gVar.b(ws7.k5);
            r7gVar.b(ws7.L2);
            r7gVar.b(ws7.f0);
            r7gVar.b(ws7.u1);
            r7gVar.b(ws7.h5);
            r7gVar.b(ws7.i5);
            r7gVar.b(ws7.M);
            r7gVar.b(ws7.v5);
            r7gVar.b(ws7.o5);
            this.O3.d(ws7.p0);
        }
        r7g r7gVar2 = this.O3;
        r7gVar2.b(ws7.v);
        r7gVar2.b(ws7.b5);
        r7gVar2.b(ws7.j5);
        r7gVar2.b(ws7.V);
        r7gVar2.b(ws7.U4);
        r7gVar2.b(ws7.C5);
        r7gVar2.b(ws7.E5);
        r7gVar2.b(ws7.c3);
        r7gVar2.b(ws7.g3);
        r7gVar2.b(ws7.p5);
        r7gVar2.b(ws7.E3);
        r7gVar2.b(ws7.G3);
        r7gVar2.b(ws7.b6);
        r7gVar2.b(ws7.c6);
        r7gVar2.b(ws7.W3);
        r7gVar2.b(ws7.X3);
        if (this.W0 == 0) {
            this.O3.b(ws7.I5);
            this.O3.b(ws7.R1);
        }
        F4(getAccountInstance());
        t8b S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new e9e((byte) 8), new y7b(S1, (byte) 4));
            }
        }
        getMessagesController().m3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            q93 q93Var = this.a4;
            if (q93Var.getParent() != null) {
                ((ViewGroup) q93Var.getParent()).removeView(q93Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            t8b S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            px9 J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().h3(0, this.d3, true);
        }
        gl0 a = gl0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = n21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new ewd((byte) 22), new hg(a, (byte) 3));
            }
        }
        this.r4 = this.a0 ? pm.M(72.0f) : 0;
        this.s4 = this.a0 ? pm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        pm.r(this.W3);
        pm.r(this.T3);
        this.S3.J();
        super.onFragmentDestroy();
        r7g r7gVar = this.O3;
        if (r7gVar != null) {
            r7gVar.a();
            this.O3 = null;
        }
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.n1();
        }
        jia jiaVar = this.L2;
        if (jiaVar != null) {
            jiaVar.j();
        }
        jf3 jf3Var = this.M2;
        if (jf3Var != null) {
            pm.r(jf3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.u3.e();
        this.H2 = null;
        int i = ct1.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            uj3 uj3Var = this.G1;
            int i = 0;
            if (uj3Var == null || !uj3Var.a1()) {
                while (true) {
                    il3[] il3VarArr = this.i0;
                    if (i >= il3VarArr.length) {
                        break;
                    }
                    il3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    c41 c41Var = this.t3;
                    if (c41Var != null) {
                        c41Var.l();
                    }
                }
                sk3 sk3Var = this.G0;
                if (sk3Var != null) {
                    sk3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                il3[] il3VarArr2 = this.i0;
                if (i >= il3VarArr2.length) {
                    break;
                }
                il3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                c41 c41Var2 = this.t3;
                if (c41Var2 != null) {
                    c41Var2.l();
                }
            }
            sk3 sk3Var2 = this.G0;
            if (sk3Var2 != null) {
                sk3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pm.r(this.T3);
        this.S3.J();
        c41 c41Var = this.W;
        if (c41Var != null) {
            c41Var.b();
            this.W = null;
        }
        ek3 ek3Var = this.K3;
        if (ek3Var != null) {
            ek3Var.r = true;
            lk3 lk3Var = ek3Var.a;
            if (lk3Var != null) {
                lk3Var.onPause();
            }
        }
        wx5 wx5Var = this.P0;
        if (wx5Var != null) {
            wx5Var.v();
        }
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.p1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i >= il3VarArr.length) {
                return;
            }
            il3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yc0 yc0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (yc0Var = FilesMigrationService.e) == null) {
                    return;
                }
                yc0Var.y0();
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
                            vu7.o(this.currentAccount).b0();
                            break;
                        } else {
                            gu7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            sq5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            pm.h3(new xi3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = gg7.h1().edit();
                            this.Z1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.E0) {
            this.E0 = false;
            n5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        jl3 jl3Var;
        il3 il3Var;
        rj3 rj3Var;
        e1a e1aVar;
        wb wbVar;
        super.onResume();
        E4();
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            ArrayList arrayList = bk3Var.y;
            t8b t8bVar = bk3Var.s;
            t8bVar.l(t8bVar.g);
            t8bVar.l(t8bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                qnc x = t8bVar.x(((gi3) arrayList.get(i)).c);
                if (x != null) {
                    t8bVar.Z(x);
                }
            }
        }
        ek3 ek3Var = this.K3;
        if (ek3Var != null) {
            ek3Var.r = false;
            lk3 lk3Var = ek3Var.a;
            if (lk3Var != null) {
                lk3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i2 >= il3VarArr.length) {
                    break;
                }
                il3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    il3[] il3VarArr2 = this.i0;
                    if (i3 >= il3VarArr2.length) {
                        break;
                    }
                    il3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        P5(-1, false);
        uj3 uj3Var = this.G1;
        if (uj3Var != null) {
            uj3Var.q1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        sk3 sk3Var = this.G0;
        if (sk3Var != null && (e1aVar = sk3Var.h0) != null) {
            e1aVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || n21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                jl3Var = this;
                ev2 ev2Var = new ev2(jl3Var, z4, z2, z3, parentActivity);
                if (jl3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                pm.i3(ev2Var, j);
            } else {
                jl3Var = this;
            }
        } else {
            jl3Var = this;
            if (!jl3Var.q2 && jl3Var.b3 == 0 && jl3Var.d3 == 0 && efi.b() && !efi.a()) {
                if (jl3Var.getParentActivity() == null) {
                    return;
                }
                if (!gg7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getParentActivity());
                    int i5 = ave.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, jl3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, jl3Var.getResourceProvider());
                    String M0 = rf6.M0(2131746830, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.X = M0;
                    alertDialog$Builder.j(rf6.M0(2131746832, null), new ri3(jl3Var, b));
                    alertDialog$Builder.g(rf6.M0(2131751695, null), new ta3((byte) 22));
                    jl3Var.showDialog(bfVar);
                }
            } else if (jl3Var.b3 == 0 && jl3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (jl3Var.getParentActivity() == null) {
                    return;
                }
                if (!gg7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jl3Var.getParentActivity());
                    int i6 = ave.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, jl3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, jl3Var.getResourceProvider());
                    String M02 = rf6.M0(2131746846, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.X = M02;
                    alertDialog$Builder2.j(rf6.M0(2131746832, null), new ri3(jl3Var, (byte) 9));
                    alertDialog$Builder2.g(rf6.M0(2131751695, null), new ta3((byte) 23));
                    jl3Var.showDialog(bfVar2);
                }
            }
        }
        jl3Var.n5();
        if (jl3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                il3[] il3VarArr3 = jl3Var.i0;
                if (i7 >= il3VarArr3.length) {
                    break;
                }
                il3 il3Var2 = il3VarArr3[i7];
                if (il3Var2.s == 0 && il3Var2.w == 2 && il3Var2.c.K0() == 0 && jl3Var.F3()) {
                    jl3Var.i0[i7].c.g1(1, (int) jl3Var.R);
                }
                il3[] il3VarArr4 = jl3Var.i0;
                if (i7 == 0) {
                    il3VarArr4[i7].d.getClass();
                } else {
                    il3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        jl3Var.p5();
        jl3Var.setBulletinDelegate(new pz(jl3Var, (byte) 10));
        if (jl3Var.v3) {
            pm.a3(jl3Var.getParentActivity(), jl3Var.classGuid);
        }
        jl3Var.Q5(0, false);
        jl3Var.G5(false, true);
        jl3Var.O5(false);
        jl3Var.U2();
        jl3Var.e3();
        if (jl3Var.D0 == null || (il3Var = jl3Var.i0[0]) == null || (rj3Var = il3Var.d) == null) {
            return;
        }
        int i8 = rj3Var.h;
        if (i8 == 7 || i8 == 8) {
            mf7 mf7Var = jl3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (mf7Var != null) {
                jl3Var.D0.k(mf7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (oia.o() <= 0) {
            boolean z2 = n21.a;
        } else if (this.i4 && this.j4 == null) {
            i5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(ave.X5));
            O2();
            B5();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        jl3 jl3Var;
        ek3 ek3Var = this.K3;
        if (ek3Var == null || !ek3Var.c()) {
            if (z && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
                this.O0.setVisibility(8);
                this.O0.setBackground(null);
            }
            if (z && this.y2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).z0.c(false);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (jl3Var = this.c3) != null) {
            jl3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ek3 ek3Var = this.K3;
        if (ek3Var == null || !ek3Var.c()) {
            wb wbVar = this.O0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.O0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        }
        e3();
    }

    public final void p3() {
        sk3 sk3Var = this.G0;
        if ((sk3Var != null && sk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        sk3 sk3Var2 = new sk3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new rk3(this));
        this.G0 = sk3Var2;
        this.glassEngine.c(sk3Var2);
        ((cl3) this.fragmentView).addView(this.G0, this.F0);
        sk3 sk3Var3 = this.G0;
        sk3Var3.h0.Y = new nj3(this);
        sk3Var3.o0.setOnItemClickListener(new ri3(this, b3));
        this.G0.t0.setOnItemClickListener(new ri3(this, b));
        this.G0.A0.setOnItemClickListener(new si3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new ri3(this, b2));
        this.G0.e0.setOnItemClickListener(new ri3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new vj3(this));
        this.G0.setFilteredSearchViewDelegate(new ri3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        rzg.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131748961, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.M0(2131748962, null));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.j(rf6.M0(2131749192, null), new ri3(this, (byte) 5));
                    showDialog(bfVar, new ni3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.i4 = true;
            d5(true);
        } else {
            this.j4 = null;
            this.i4 = false;
            d5(false);
            i5(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                il3[] il3VarArr = this.i0;
                if (i >= il3VarArr.length) {
                    break;
                }
                il3VarArr[i].d.getClass();
                i++;
            }
        }
        wj5 wj5Var = this.t0;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = this.u0;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
        c41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new rs1((byte) 1, parentActivity, this);
            FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            cl3 cl3Var = (cl3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            cl3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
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
    public final void q5(long j, View view) {
        ArrayList v3;
        int i;
        TLRPC.EncryptedChat c1;
        ValueAnimator valueAnimator;
        int i2;
        il3[] il3VarArr;
        float max;
        yk3 yk3Var;
        ze0 ze0Var;
        H2(j, view);
        boolean D = this.actionBar.D();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!D) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof r57)) {
                    this.actionBar.setBackButtonDrawable(new ze0(false));
                }
            } else {
                o3(null);
            }
            pm.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(ave.X5));
            this.actionBar.W(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.D() && !this.actionBar.E(null))) {
                v3 = getMessagesController().Y0(this.b3);
            } else if (S3(this.i0[0])) {
                mf7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    qub qubVar = (qub) arrayList2.get(i4);
                    if (!(qubVar instanceof gvb) && z3.j.get(qubVar.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = qubVar.id;
                        if (nth.B(j2) && (c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = c1.user_id;
                        }
                        if (z3.b(getAccountInstance(), j2, qubVar, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.i0 != null) {
                        int i5 = 0;
                        while (true) {
                            il3[] il3VarArr2 = this.i0;
                            if (i5 >= il3VarArr2.length) {
                                break;
                            }
                            il3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = gg7.A5;
                    Q5(131072, true);
                }
                if (!this.v3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.n1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2);
                        pm.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
                i2 = 0;
                while (true) {
                    il3VarArr = this.i0;
                    if (i2 < il3VarArr.length) {
                        break;
                    }
                    il3 il3Var = il3VarArr[i2];
                    if (il3Var != null) {
                        il3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, pm.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new zi3(this, max, (byte) 0));
                this.A3.addListener(new nk3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(t43.f);
                this.A3.setDuration(200L);
                this.A3.start();
                yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.c(ave.pi, ave.oi, ave.ni, ave.qi, ave.q8);
                }
                ze0Var = this.j1;
                if (ze0Var != null) {
                    ze0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                v3 = v3(this.currentAccount, this.i0[0].s, this.b3, this.X1);
            }
            int size2 = v3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                qub qubVar2 = (qub) v3.get(i8);
                if (!(qubVar2 instanceof gvb)) {
                    if (!P3(qubVar2)) {
                        if (!getMessagesController().K2(qubVar2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.v3) {
            }
            valueAnimator = this.A3;
            if (valueAnimator != null) {
            }
            this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
            i2 = 0;
            while (true) {
                il3VarArr = this.i0;
                if (i2 < il3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, pm.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new zi3(this, max, (byte) 0));
            this.A3.addListener(new nk3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(t43.f);
            this.A3.setDuration(200L);
            this.A3.start();
            yk3Var = this.D0;
            if (yk3Var != null) {
            }
            ze0Var = this.j1;
            if (ze0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        z5(false);
        this.m1.a(arrayList.size(), z);
    }

    public final void r3(final long j, final long j2, boolean z, final l6f l6fVar) {
        iqb iqbVar;
        s8d s8dVar;
        String M0;
        String b0;
        String M02;
        fyb g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (nth.D(j)) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (!b2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    s8dVar = b2;
                    iqbVar = null;
                } else {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (!gd2.N(O0) || !gd2.w(1, O0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    iqbVar = O0;
                    s8dVar = null;
                }
                bf bfVar = new bf(3, null, getParentActivity());
                o7e o7eVar = new o7e();
                o7eVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(o7eVar, new ij3(this, bfVar, s8dVar, iqbVar, j, o7eVar));
                try {
                    bfVar.r(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.k2 == null || this.l2 == null) && this.m2 == null)) {
                if (i != 15) {
                    if (this.H2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vi7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, l6fVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable bf2Var = new bf2((Object) this, j, (Object) new k50((Object) this, j, j2, (Object) l6fVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    w5(getMessagesController().O0(Long.valueOf(-j)), bf2Var, null);
                    return;
                }
                s8d b22 = getMessagesController().b2(Long.valueOf(j));
                s8d b23 = getMessagesController().b2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = rf6.a0(null, null, 2131754027, iif.k(b22, true), iif.k(b23, true));
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = a0;
                bfVar2.X = TextUtils.concat(pm.X2(rf6.a0(null, null, 2131754028, iif.k(b22, true), iif.k(b23, true))));
                alertDialog$Builder.j(rf6.a0("Send", null, 2131745163, new Object[0]), new mm2(bf2Var, (byte) 24));
                alertDialog$Builder.g(rf6.a0("Cancel", null, 2131752532, new Object[0]), new qba((byte) 7));
                showDialog(bfVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (nth.B(j)) {
                    s8d b24 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (b24 == null) {
                        return;
                    }
                    M0 = rf6.M0(2131745119, null);
                    b0 = rf6.b0(this.k2, iif.r(b24));
                    M02 = rf6.M0(2131745163, null);
                } else if (!nth.D(j)) {
                    iqb O02 = getMessagesController().O0(Long.valueOf(-j));
                    if (O02 == null) {
                        return;
                    }
                    String str = O02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(O02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = rf6.M0(2131754359, null);
                        b0 = rf6.b0(this.m2, str);
                        M02 = rf6.M0(2131754479, null);
                    } else {
                        M0 = rf6.M0(2131745119, null);
                        b0 = rf6.b0(this.l2, str);
                        M02 = rf6.M0(2131745163, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = rf6.M0(2131745119, null);
                    b0 = rf6.b0(this.l2, rf6.M0(2131745430, null));
                    M02 = rf6.M0(2131745163, null);
                } else {
                    s8d b25 = getMessagesController().b2(Long.valueOf(j));
                    if (b25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = rf6.M0(2131745119, null);
                    b0 = rf6.b0(this.k2, iif.r(b25));
                    M02 = rf6.M0(2131745163, null);
                }
                bf bfVar3 = alertDialog$Builder2.a;
                bfVar3.V = M0;
                bfVar3.X = pm.X2(b0);
                alertDialog$Builder2.j(M02, new te() { // from class: jj3
                    @Override // te
                    public final void q(bf bfVar4, int i2) {
                        jl3.this.r3(j, j2, false, l6fVar);
                    }
                });
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                if (showDialog(bfVar3) == null) {
                    bfVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        gg7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        A5();
    }

    public final void r5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        pm.F3(i, view, null);
        dy0.H.a();
        String r = j >= 0 ? iif.r(gg7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
        (getMessagesController().R3() ? j41.b0(this).Q(R.raw.star_premium_2, 36, pm.X2(rf6.a0(null, null, 2131743173, r))) : j41.b0(this).K(R.raw.star_premium_2, pm.X2(rf6.a0(null, null, 2131743173, r)), rf6.M0(2131743172, null), new xi3(this, (byte) 3))).j();
    }

    public final void s3(Canvas canvas, int i) {
        fo5 fo5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, A3());
        float f = 1.0f;
        float f2 = 1.0f - this.C1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (fo5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) fo5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        gg7.w1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
        A5();
    }

    public final void s5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i >= il3VarArr.length) {
                return;
            }
            if (z) {
                il3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            if (!this.K0 || z) {
                bk3Var.setVisibility(8);
            } else {
                bk3Var.setVisibility(0);
            }
        }
        F5(true);
        A5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        gk3 gk3Var;
        cn cnVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (gk3Var = this.Q0) != null && (gk3Var.getContentView() instanceof q5a)) {
            kpa titleTextView = this.actionBar.getTitleTextView();
            q5a q5aVar = (q5a) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                cnVar = this.I3;
            }
            cnVar = null;
            q5aVar.x(cnVar, titleTextView);
        }
        bk3 bk3Var = this.I0;
        if (bk3Var != null) {
            xo xoVar = bk3Var.a0;
            bk3Var.b0.b(i == 2131751728 ? pm.J2(rf6.M0(2131743524, null), true, pm.M(2.6666667f), pm.M(2.0f)) : null, true);
            if (str != null) {
                bk3Var.k0 = true;
                if (bk3Var.l0 != i) {
                    bk3Var.l0 = i;
                    xoVar.c(rf6.M0(i, str), !rf6.a0, true);
                }
            } else {
                bk3Var.k0 = false;
                bk3Var.l0 = 0;
                xoVar.c(bk3Var.j0, !rf6.a0, true);
            }
            bk3Var.a.a(bk3Var.k0, true);
            bk3Var.P0.Q(xoVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            il3[] il3VarArr = this.i0;
            if (i >= il3VarArr.length) {
                return;
            }
            int childCount = il3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof hh3) {
                        hh3 hh3Var = (hh3) childAt;
                        if (hh3Var.getDialogId() == j) {
                            hh3Var.a0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void t4(ync yncVar) {
        gg7.w1(this.currentAccount).A4(0L, yncVar.suggestion);
        A5();
    }

    public final void t5(boolean z, boolean z2) {
        u5(z, false, z2, false);
    }

    public final /* synthetic */ void u4() {
        gg7.w1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        A5();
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
    public final void u5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        sk3 sk3Var;
        boolean z6;
        trf trfVar;
        iqb iqbVar;
        ek3 ek3Var;
        sk3 sk3Var2;
        sk3 sk3Var3;
        float f;
        bk3 bk3Var;
        sk3 sk3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            p3();
        } else {
            K5(false);
        }
        int i = this.W0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.B1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B1 = null;
        }
        this.v3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.y3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.q2 || (size <= 10 && !this.O)) {
                    z5 = true;
                    sk3Var = this.G0;
                    if (sk3Var != null) {
                        sk3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    trfVar = this.e0;
                    if (trfVar != null && sk3Var != null && !z5 && this.d3 == 0) {
                        trf k = sk3Var.k(-2, false);
                        this.e0 = k;
                        this.d0.addView(k, 0, g2i.e(-1, -1, ws7.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        pm.F2(trfVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((cl3) this.fragmentView).getKeyboardHeight());
                        sk3 sk3Var5 = this.G0;
                        sk3Var5.G0.clear();
                        sk3Var5.K();
                    }
                    iqbVar = this.e3;
                    if (iqbVar == null) {
                        yj4 yj4Var = new yj4(R.drawable.search_users_filled, 4, nth.t(iqbVar));
                        yj4Var.f = this.e3;
                        I2(yj4Var);
                    } else if (this.b3 != 0 && ((ek3Var = this.K3) == null || !ek3Var.c())) {
                        I2(new yj4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            sk3Var = this.G0;
            if (sk3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            trfVar = this.e0;
            if (trfVar != null) {
            }
            if (this.d0 != null) {
                pm.F2(trfVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            iqbVar = this.e3;
            if (iqbVar == null) {
            }
        } else {
            C5(false, z7);
        }
        if (z7 && (sk3Var4 = this.G0) != null && sk3Var4.h0.M()) {
            pm.l3(getParentActivity(), this.classGuid);
        } else {
            pm.a3(getParentActivity(), this.classGuid);
        }
        if (!z && (bk3Var = this.I0) != null && this.K0) {
            bk3Var.setVisibility(0);
        }
        Object[] objArr = oia.o() == 0 || !a3i.e(32768);
        if (z7) {
            if (z) {
                sk3 sk3Var6 = this.G0;
                if (sk3Var6 != null) {
                    sk3Var6.setVisibility(0);
                    sk3 sk3Var7 = this.G0;
                    sk3Var7.setPosition(0);
                    if (sk3Var7.h0.b() > 0) {
                        sk3Var7.i0.g1(0, 0);
                    }
                    l86 l86Var = sk3Var7.n0;
                    if (l86Var != null) {
                        l86Var.g1(0, 0);
                    }
                    l86 l86Var2 = sk3Var7.s0;
                    if (l86Var2 != null) {
                        l86Var2.g1(0, 0);
                    }
                    l86 l86Var3 = sk3Var7.z0;
                    if (l86Var3 != null) {
                        l86Var3.g1(0, 0);
                    }
                    sk3Var7.h.clear();
                }
                D5(true, null, null, false, false);
                trf trfVar2 = this.e0;
                if (trfVar2 != null) {
                    trfVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            sk3 sk3Var8 = this.G0;
            if (sk3Var8 != null) {
                bwe.h(ave.X5, getResourceProvider(), sk3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            il3 il3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(il3Var, (Property<il3, Float>) property, z ? 0.0f : 1.0f));
            il3[] il3VarArr = this.i0;
            if (objArr == true) {
                il3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(il3VarArr[0], (Property<il3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<il3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            ek3 ek3Var2 = this.K3;
            if (ek3Var2 != null) {
                ek3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<ek3, Float>) property, z ? 0.0f : 1.0f));
            }
            sk3 sk3Var9 = this.G0;
            if (sk3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(sk3Var9, (Property<sk3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = pm.M(81.0f) + this.R + pm.M(48.0f);
                    sk3 sk3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(sk3Var10, this.M3, f, M));
                }
                sk3 sk3Var11 = this.G0;
                if (objArr == true) {
                    sk3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(sk3Var11, (Property<sk3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<sk3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                G5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new oi3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(t43.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new kk3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            il3[] il3VarArr2 = this.i0;
            if (z) {
                il3VarArr2[0].a.i1();
            } else {
                fl3 fl3Var = il3VarArr2[0].a;
                if (fl3Var.k1) {
                    fl3Var.k1 = false;
                    fl3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            il3[] il3VarArr3 = this.i0;
            if (objArr == true) {
                il3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                il3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            sk3 sk3Var12 = this.G0;
            if (sk3Var12 != null) {
                sk3Var12.setAlpha(z ? 1.0f : 0.0f);
                sk3 sk3Var13 = this.G0;
                if (objArr == true) {
                    sk3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    sk3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            xk3 xk3Var = this.b0;
            if (xk3Var != null) {
                xk3Var.setTranslationY(B3() + (z ? -pm.M(36.0f) : 0));
            }
            if (this.I0 != null) {
                if (!this.K0 || isInPreviewMode() || z) {
                    this.I0.setVisibility(8);
                } else {
                    this.I0.setVisibility(0);
                }
            }
            g5(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (sk3Var3 = this.G0) != null) {
            sk3Var3.setPosition(sk3Var3.M(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (sk3Var2 = this.G0) != null) {
            sk3Var2.setPosition((sk3Var2.w0 ? 1 : 0) + 5);
            K5(true);
        }
        i3();
        A5();
    }

    @Override // gn6
    public final void v() {
        Z4(true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList v3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.W1) != null) {
            return arrayList;
        }
        gg7 w1 = gg7.w1(l5.a(i).a);
        bm6 bm6Var = w1.W;
        ArrayList arrayList2 = w1.N;
        ArrayList arrayList3 = w1.M;
        ArrayList arrayList4 = w1.L;
        ArrayList arrayList5 = w1.K;
        ArrayList arrayList6 = w1.P;
        ArrayList arrayList7 = w1.J;
        if (i2 == 0) {
            return (i3 == 0 && M3()) ? w1.w4 : w1.Y0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return w1.I;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.D2) {
                arrayList8.add(new el3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new el3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    qub qubVar = (qub) arrayList7.get(i4);
                    if ((this.D2 && gd2.U(i, -qubVar.id)) || (this.A2 && (gd2.m0(i, -qubVar.id) || !gd2.S(i, -qubVar.id)))) {
                        if (r9) {
                            arrayList8.add(new el3(2));
                            r9 = false;
                        }
                        arrayList8.add(qubVar);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return w1.H;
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
            mf7 mf7Var = w1.Q[i2 != 7 ? 1 : 0];
            return mf7Var == null ? w1.Y0(i3) : this.W0 == 3 ? mf7Var.l : mf7Var.k;
        }
        if (i2 == 9) {
            return w1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            s8d b2 = w1.b2(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = w1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    qub qubVar2 = (qub) obj;
                    if (I4(getMessagesController().b2(Long.valueOf(qubVar2.id)))) {
                        arrayList9.add(qubVar2);
                    }
                }
                for (s8d s8dVar : concurrentHashMap.values()) {
                    if (s8dVar != null && !bm6Var.d(s8dVar.id) && I4(s8dVar)) {
                        evb evbVar = new evb();
                        wnc wncVar = new wnc();
                        evbVar.peer = wncVar;
                        long j2 = s8dVar.id;
                        wncVar.user_id = j2;
                        evbVar.id = j2;
                        arrayList9.add(evbVar);
                    }
                }
            } else {
                boolean z3 = requestPeerType instanceof TLRPC.TL_requestPeerTypeChat;
                if (z3 || (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
                    ConcurrentHashMap concurrentHashMap2 = w1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        qub qubVar3 = (qub) obj2;
                        if (H4(getMessagesController().O0(Long.valueOf(-qubVar3.id)), b2)) {
                            arrayList9.add(qubVar3);
                        }
                    }
                    for (iqb iqbVar : concurrentHashMap2.values()) {
                        if (iqbVar != null && !bm6Var.d(-iqbVar.id) && H4(iqbVar, b2)) {
                            evb evbVar2 = new evb();
                            if (gd2.T(iqbVar)) {
                                snc sncVar = new snc();
                                evbVar2.peer = sncVar;
                                j = iqbVar.id;
                                sncVar.channel_id = j;
                            } else {
                                unc uncVar = new unc();
                                evbVar2.peer = uncVar;
                                j = iqbVar.id;
                                uncVar.chat_id = j;
                            }
                            evbVar2.id = -j;
                            arrayList9.add(evbVar2);
                        }
                    }
                }
            }
            return arrayList9;
        }
        ArrayList arrayList10 = this.c4;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.c4 = new ArrayList();
        r9 = i2 == 16;
        if (this.E2 || this.F2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                qub qubVar4 = (qub) obj3;
                s8d b22 = w1.b2(Long.valueOf(qubVar4.id));
                if (b22 != null && !iif.z(b22)) {
                    if (!r9) {
                        if (b22.bot) {
                            if (this.F2) {
                                if (iif.D(b22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (iif.D(b22)) {
                            }
                        }
                        this.c4.add(qubVar4);
                    } else if (!iif.C(b22.id) && !gg7.O2(b22)) {
                        this.c4.add(qubVar4);
                    }
                }
            }
        }
        if (this.A2 || (((z2 = this.C2) && this.B2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                qub qubVar5 = (qub) obj4;
                iqb O0 = w1.O0(Long.valueOf(-qubVar5.id));
                if (O0 != null && !gd2.V(O0)) {
                    if (r9) {
                        if (gd2.n0(O0)) {
                            this.c4.add(qubVar5);
                        }
                    } else if (w1.x(qubVar5)) {
                        this.c4.add(qubVar5);
                    }
                }
            }
        } else if (z2 || this.B2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                qub qubVar6 = (qub) obj5;
                iqb O02 = w1.O0(Long.valueOf(-qubVar6.id));
                if (O02 != null && !gd2.V(O02)) {
                    if (r9) {
                        if (gd2.n0(O02)) {
                            this.c4.add(qubVar6);
                        }
                    } else if (w1.x(qubVar6)) {
                        if (this.C2) {
                            if (!gd2.n0(O02)) {
                                this.c4.add(qubVar6);
                            }
                        }
                        if (this.B2 && gd2.n0(O02)) {
                            this.c4.add(qubVar6);
                        }
                    }
                }
            }
        }
        if (this.D2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                qub qubVar7 = (qub) obj6;
                iqb O03 = w1.O0(Long.valueOf(-qubVar7.id));
                if (r9) {
                    if (O03 instanceof gtb) {
                        this.c4.add(qubVar7);
                    }
                } else if (w1.x(qubVar7)) {
                    this.c4.add(qubVar7);
                }
            }
        }
        gg7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.z4);
        }
        return this.c4;
    }

    public final void v4(r7g r7gVar) {
        ArrayList arrayList = (ArrayList) r7gVar.c;
        if (arrayList.size() != 1) {
            i15.c1(false, r7gVar);
            return;
        }
        d25 d25Var = new d25(getParentActivity(), this.currentAccount, ((s8d) arrayList.get(0)).id, null, null);
        d25Var.W0(true);
        showDialog(d25Var);
    }

    public final void v5() {
        int i;
        int i2;
        if (this.Q0 != null || oia.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            h5a[] h5aVarArr = new h5a[1];
            s8d f = zhf.h(zhf.w0).f();
            kpa titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.I3.f();
                Drawable drawable = this.I3.f[0];
                Rect rect = pm.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - pm.M(16.0f);
                i = pm.M(4.0f) + (rect.centerX() - pm.M(16.0f));
                no noVar = this.J3;
                if (noVar != null) {
                    noVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            fk3 fk3Var = new fk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), h5aVarArr);
            if (f != null && nth.g(f.emoji_status) > 0) {
                fk3Var.setExpireDateHint(nth.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                fk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                fk3Var.setSelected(drawable2 instanceof en ? Long.valueOf(((en) drawable2).h()) : null);
            }
            fk3Var.setSaveState(1);
            fk3Var.x(this.I3, titleTextView);
            gk3 gk3Var = new gk3(this, fk3Var);
            this.Q0 = gk3Var;
            h5aVarArr[0] = gk3Var;
            gk3Var.showAsDropDown(this.actionBar, pm.M(16.0f), i2, 48);
            h5aVarArr[0].a();
        }
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        gl0 a = gl0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        r7g r7gVar = a.c;
        if (r7gVar != null && !set.contains((String) r7gVar.a)) {
            set.add((String) a.c.a);
            SharedPreferences.Editor edit = gg7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ws7.f(i).k(ws7.p5, new Object[0]);
        }
        gg7.w1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        A5();
        c41 G = j41.b0(this).G(R.raw.gift, 4, rf6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [jl3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w5(iqb iqbVar, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        boolean V = gd2.V(iqbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = rf6.a0(null, null, 2131754027, iqbVar.title, iif.k(b2, true));
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a02;
        SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, 2131754028, iqbVar.title, iif.k(b2, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().D2(iqbVar, b2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = rf6.a0(null, null, 2131754030, iif.k(b2, true), iqbVar.title);
        } else {
            String k = iif.k(b2, true);
            String str = iqbVar.title;
            jqb jqbVar = this.K.bot_admin_rights;
            int i = lg9.c;
            ArrayList arrayList = new ArrayList();
            if (jqbVar.change_info) {
                dd8.m(1, V ? rf6.M0(2131751247, null) : rf6.M0(2131751246, null), arrayList);
            }
            if (jqbVar.post_messages && V) {
                dd8.m(1, rf6.M0(2131751235, null), arrayList);
            }
            if (jqbVar.edit_messages && V) {
                dd8.m(1, rf6.M0(2131751242, null), arrayList);
            }
            if (jqbVar.delete_messages) {
                dd8.m(1, rf6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (jqbVar.ban_users && !V) {
                dd8.m(1, rf6.M0(2131751251, null), arrayList);
            }
            if (jqbVar.invite_users) {
                dd8.m(1, rf6.M0(2131751253, null), arrayList);
            }
            if (jqbVar.pin_messages && !V) {
                dd8.m(1, rf6.M0(2131751236, null), arrayList);
            }
            if (jqbVar.add_admins) {
                dd8.m(1, rf6.M0(2131751254, null), arrayList);
            }
            if (jqbVar.anonymous && !V) {
                dd8.m(1, rf6.M0(2131751226, null), arrayList);
            }
            if (jqbVar.manage_call) {
                dd8.m(1, rf6.M0(2131744319, null), arrayList);
            }
            if (jqbVar.manage_topics && !V) {
                dd8.m(1, rf6.M0(2131748298, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((mg9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((mg9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = rf6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", pm.X2(a0));
        bfVar.X = TextUtils.concat(X2, charSequence);
        alertDialog$Builder.j(rf6.a0("Send", null, 2131745163, new Object[0]), new eg(runnable, (byte) 7));
        alertDialog$Builder.g(rf6.a0("Cancel", null, 2131752532, new Object[0]), new eg(runnable2, (byte) 8));
        showDialog(bfVar);
    }

    public final int x3() {
        if (!this.O) {
            return pm.M(48.0f);
        }
        return pm.M(48.0f) + pm.M(81.0f);
    }

    public final void x4(TLObject tLObject, t8d t8dVar, elb elbVar, jxb jxbVar) {
        String str;
        if (loa.d(flb.b, tLObject)) {
            c41 I = j41.b0(this).I(R.raw.gift, rf6.M0(2131746389, null), rf6.M0(2131746388, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (t8dVar != null) {
            int i = t8dVar.flags2;
            if (elbVar == null) {
                t8dVar.flags2 = i & (-33);
            } else {
                t8dVar.flags2 = i | 32;
            }
            t8dVar.birthday = elbVar;
            getMessagesStorage().r2(t8dVar, false);
        }
        if (jxbVar == null || (str = jxbVar.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            os2.v(null, 2131743292, j41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = rf6.M0(2131746385, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131746386, null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            showDialog(bfVar);
        }
    }

    public final void x5(boolean z) {
        il3[] il3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            il3VarArr = this.i0;
            if (i2 >= il3VarArr.length) {
                break;
            }
            il3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || il3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = il3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().V0().size()) {
            return;
        }
        mf7 mf7Var = (mf7) getMessagesController().V0().get(this.i0[c].h);
        boolean d = mf7Var.d();
        il3[] il3VarArr2 = this.i0;
        if (d) {
            il3 il3Var = il3VarArr2[c];
            il3Var.s = this.W0;
            fl3 fl3Var = il3Var.a;
            int i4 = fl3.F3;
            fl3Var.M1();
        } else {
            if (il3VarArr2[c ^ 1].s == 7) {
                il3VarArr2[c].s = 8;
            } else {
                il3VarArr2[c].s = 7;
            }
            il3VarArr2[c].a.setScrollEnabled(true);
            gg7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            mf7[] mf7VarArr = messagesController.Q;
            mf7 mf7Var2 = mf7VarArr[c2];
            if (mf7Var2 != mf7Var) {
                mf7VarArr[c2] = mf7Var;
                int i5 = c2 ^ 1;
                if (mf7VarArr[i5] == mf7Var) {
                    mf7VarArr[i5] = null;
                }
                if (mf7VarArr[c2] != null) {
                    messagesController.m5(null);
                } else if (mf7Var2 != null) {
                    mf7Var2.k.clear();
                    mf7Var2.l.clear();
                }
            }
        }
        il3[] il3VarArr3 = this.i0;
        if (il3VarArr3.length > 1) {
            il3VarArr3[1].I = mf7Var.p;
        }
        il3 il3Var2 = il3VarArr3[c];
        rj3 rj3Var = il3Var2.d;
        rj3Var.h = il3Var2.s;
        rj3Var.f();
        il3 il3Var3 = this.i0[c];
        mj3 mj3Var = il3Var3.c;
        if (il3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        mj3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    public final int y3() {
        if (this.O) {
            return pm.M(81.0f);
        }
        return 0;
    }

    public final void y4(elb elbVar) {
        elb elbVar2;
        vyd vydVar = new vyd();
        vydVar.birthday = elbVar;
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            elbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = elbVar;
        } else {
            elbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(vydVar, new wo0((Object) this, (Object) c2, (Object) elbVar2, (byte) 21), 1024);
        gg7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        A5();
    }

    public final void y5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        f0a f0aVar = this.d0;
        float measuredHeight = (f0aVar == null || f0aVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? pm.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + of4.A(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        xk3 xk3Var = this.b0;
        float M2 = pm.M(4.0f) * ((xk3Var == null || xk3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        yk3 yk3Var = this.D0;
        if (yk3Var != null) {
            yk3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + pm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        ml3 ml3Var = this.O1;
        if (ml3Var != null) {
            ml3Var.setTranslationY(pm.V1(f3 - M2, (-pm.M(3.0f)) - (this.e0 == null ? pm.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        ll3 ll3Var = this.P1;
        if (ll3Var != null) {
            ll3Var.setTranslationY(f10 - M2);
            float Y1 = pm.Y1(Math.min(f6, f4), pm.M(7.0f), pm.M(50.0f));
            ll3 ll3Var2 = this.P1;
            float min = Math.min(pm.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = ll3Var2.b;
            if (ll3Var2.e != Y1 || ll3Var2.f != min) {
                ll3Var2.e = Y1;
                ll3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = ll3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                ll3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    public final mf7 z3(il3 il3Var) {
        if (il3Var == null) {
            return null;
        }
        int i = il3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[il3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        gg7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        A5();
        c41 K = j41.b0(this).K(R.raw.chats_infotip, rf6.M0(2131753668, null), rf6.M0(2131745018, null), new li3(this, (byte) 4));
        K.j = 5000;
        K.j();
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
    public final void z5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        yk3 yk3Var;
        mi4 e;
        yk3 yk3Var2;
        mi4 e2;
        s8d b2;
        this.a3 = false;
        this.Y2 = 0;
        this.V2 = 0;
        this.U2 = 0;
        this.T2 = 0;
        this.S2 = 0;
        this.Z2 = 0;
        this.W2 = 0;
        this.X2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.N2;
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
            qub qubVar = (qub) getMessagesController().W.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (qubVar != null) {
                long j2 = qubVar.id;
                boolean P3 = P3(qubVar);
                boolean z3 = qubVar.unread_count != 0 || qubVar.unread_mark;
                if (getMessagesController().z2(j2)) {
                    this.Z2++;
                }
                if (getMessagesController().t2(j2, 0L, null)) {
                    this.V2++;
                } else {
                    this.U2++;
                }
                if (z3) {
                    this.S2++;
                }
                if (this.b3 == 1 || qubVar.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && qubVar.community_id == 0 && j2 != 777000 && !getMessagesController().K2(j2, false)) {
                    i5++;
                }
                if (qubVar.community_id != 0) {
                    i3++;
                }
                if (!nth.D(j2) || j2 == j || j2 == 489000 || gg7.O2(getMessagesController().b2(Long.valueOf(j2)))) {
                    i7++;
                } else if (zo6.y("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (nth.x(qubVar)) {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (getMessagesController().K2(qubVar.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = gg7.A5;
                        if (i8 == 1) {
                            i2++;
                            this.a3 = true;
                        }
                    } else {
                        if (P3) {
                            i6++;
                        } else {
                            this.T2++;
                        }
                        if (O0 == null || !O0.megagroup) {
                            this.W2++;
                        } else if (gd2.t0(O0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = nth.y(qubVar.id);
                    if (y) {
                        getMessagesController().O0(Long.valueOf(-qubVar.id));
                    }
                    if (nth.B(qubVar.id)) {
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (qubVar.id & 4294967295L)));
                        b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : new fad();
                    } else {
                        b2 = (y || !nth.D(qubVar.id)) ? null : getMessagesController().b2(Long.valueOf(qubVar.id));
                    }
                    if (b2 != null && b2.bot) {
                        int i10 = gg7.A5;
                    }
                    if (P3) {
                        i6++;
                    } else {
                        this.T2++;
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
        t7 t7Var3 = this.o1;
        if (t7Var3 != null) {
            if (i2 != size || i3 > 0) {
                t7Var3.setVisibility(8);
            } else {
                t7Var3.setVisibility(0);
            }
        }
        c8 c8Var2 = this.w1;
        if (c8Var2 != null) {
            int i11 = this.W2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                c8Var2.setVisibility(0);
                int i12 = this.W2;
                c8 c8Var3 = this.w1;
                if (i12 != 0) {
                    c8Var3.setText(rf6.M0(2131752011, null));
                } else {
                    c8Var3.setText(rf6.M0(2131752012, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.v1;
        if (c8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = rf6.M0(2131743328, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                yk3 yk3Var3 = this.D0;
                if (yk3Var3 == null || yk3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = rf6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                yk3 yk3Var4 = this.D0;
                if (yk3Var4 == null || yk3Var4.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else {
                c8Var4.setVisibility(8);
                this.r1.setVisibility(8);
            }
        }
        t7 t7Var4 = this.p1;
        if (t7Var4 != null && this.s1 != null) {
            if (this.T2 + i6 == size && this.d3 == 0) {
                yk3 yk3Var5 = this.D0;
                if (yk3Var5 == null || yk3Var5.getVisibility() != 0) {
                    this.p1.setVisibility(0);
                    this.s1.setVisibility(8);
                } else {
                    this.s1.setVisibility(0);
                    this.p1.setVisibility(8);
                }
            } else {
                t7Var4.setVisibility(8);
                this.s1.setVisibility(8);
            }
        }
        c8 c8Var5 = this.y1;
        if (c8Var5 != null) {
            if (i7 != 0) {
                c8Var5.setVisibility(8);
            } else {
                c8Var5.setVisibility(0);
            }
        }
        if (this.u1 != null) {
            yk3 yk3Var6 = this.D0;
            boolean z4 = yk3Var6 == null || yk3Var6.getVisibility() != 0 || ((e2 = (yk3Var2 = this.D0).e()) != null && e2.a == yk3Var2.P);
            if (!z4) {
                try {
                    z4 = size >= v3(this.currentAccount, this.i0[0].d.h, this.b3, this.X1).size();
                } catch (Exception unused) {
                }
            }
            c8 c8Var6 = this.u1;
            if (!z4) {
                z2 = false;
                c8Var6.setVisibility(0);
                if (this.t1 != null) {
                    if (this.b3 != 1) {
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (yk3Var = this.D0).e()) != null && e.a == yk3Var.P) {
                            int i13 = jj4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                mf7 mf7Var = (mf7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!jj4.y0(this, mf7Var, arrayList6, true, true).isEmpty() && !mf7Var.d()) {
                                    arrayList4.add(mf7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.t1.setVisibility(8);
                    }
                    this.t1.setVisibility(0);
                }
                t7Var = this.q1;
                if (t7Var != null) {
                    r5 = 0;
                } else if (this.V2 != 0) {
                    t7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.q1.setContentDescription(rf6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(rf6.M0(2131752098, null));
                }
                c8Var = this.x1;
                if (c8Var != 0) {
                    if (this.S2 != 0) {
                        c8Var.k(rf6.M0(2131748287, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        c8Var.k(rf6.M0(2131748286, r5), R.drawable.msg_markunread, r5);
                        this.x1.setVisibility(0);
                    } else {
                        c8Var.setVisibility(8);
                    }
                }
                t7Var2 = this.p1;
                if (t7Var2 != null || this.s1 == null) {
                }
                if (this.T2 != 0) {
                    t7Var2.setIcon(R.drawable.msg_pin);
                    this.p1.setContentDescription(rf6.M0(2131746768, null));
                    this.s1.setText(rf6.M0(2131751376, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(rf6.M0(2131743258, null));
                    this.s1.setText(rf6.M0(2131751375, null));
                    return;
                }
            }
            c8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.t1 != null) {
        }
        t7Var = this.q1;
        if (t7Var != null) {
        }
        c8Var = this.x1;
        if (c8Var != 0) {
        }
        t7Var2 = this.p1;
        if (t7Var2 != null) {
        }
    }

    @Override // gn6
    public final void K() {
    }
}
