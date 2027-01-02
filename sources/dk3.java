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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class dk3 extends e implements fq7, ql4, s84, cl6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final og3 K4 = new og3((byte) 1);
    public static float L4;
    public xy1 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final bn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final bn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public ai3 C4;
    public sj3 D0;
    public r92 D1;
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
    public mj3 G0;
    public qi3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public sga H0;
    public si3 H1;
    public xj3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public xi3 I0;
    public t7 I1;
    public ArrayList I2;
    public cn I3;
    public boolean J;
    public ek3 J0;
    public final TextPaint J1;
    public String J2;
    public no J3;
    public erc K;
    public boolean K0;
    public oi3 K1;
    public CharSequence K2;
    public aj3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public tda L2;
    public final pi3 L3;
    public ValueAnimator M;
    public float M0;
    public oi3 M1;
    public fe3 M2;
    public final pi3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public o53 N3;
    public boolean O;
    public wb O0;
    public gk3 O1;
    public boolean O2;
    public f8a O3;
    public boolean P;
    public uv5 P0;
    public fk3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public bj3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public bl3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public uff S1;
    public int S2;
    public final f8a S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final uh3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public xn2 V1;
    public int V2;
    public boolean V3;
    public w31 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final uh3 W3;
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
    public gy7 a1;
    public boolean a2;
    public boolean a3;
    public l83 a4;
    public final wn0 b;
    public rj3 b0;
    public fg3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final wn0 c;
    public gw9 c0;
    public fg3 c1;
    public TLObject c2;
    public dk3 c3;
    public ArrayList c4;
    public final wn0 d;
    public vv9 d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final wn0 e;
    public rrf e0;
    public boolean e1;
    public int e2;
    public jlb e3;
    public CharSequence e4;
    public final wn0 f;
    public gi4 f0;
    public final ArrayList f1;
    public boolean f2;
    public nlb f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public vf0 g3;
    public float g4;
    public final wn0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public md0 h3;
    public boolean h4;
    public ck3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public ye0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public jp5 k4;
    public fr3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final wn0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public w31 n4;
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
    public final wn0 r;
    public sy8 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final wn0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public yh5 t0;
    public c8 t1;
    public String t2;
    public w31 t3;
    public int t4;
    public yh5 u0;
    public c8 u1;
    public final gg7 u2;
    public final ep u3;
    public final kr3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final o25 v4;
    public final vbg w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final o25 w4;
    public boolean x;
    public jq4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final k25 x4;
    public int y;
    public jq4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final bn0 y4;
    public e61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final bn0 z4;

    public dk3(Bundle bundle) {
        super(bundle);
        bn0 bn0Var;
        bn0 bn0Var2;
        bn0 bn0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        q33 q33Var = q33.h;
        this.b = new wn0(1, this, q33Var, 350L, false);
        this.c = new wn0(2, this, q33Var, 350L, false);
        this.d = new wn0(3, this, q33Var, 350L, false);
        this.e = new wn0(4, this, q33Var, 350L, false);
        this.f = new wn0(5, this, q33Var, 350L, false);
        this.h = new wn0(6, this, q33Var, 350L, false);
        this.n = new wn0(7, this, q33Var, 350L, false);
        this.r = new wn0(8, this, q33Var, 350L, false);
        this.s = new wn0(9, this, q33Var, 350L, false);
        this.w = new vbg(new uh3(this, (byte) 7));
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
        this.u2 = new gg7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new ep((int[]) null);
        this.L3 = new pi3(this, (byte) 0);
        this.M3 = new pi3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ab4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        cp3 cp3Var = new cp3((byte) 27);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        zf zfVar = new zf(i2, (byte) 6);
        f8a f8aVar = new f8a();
        f8aVar.d = new LinkedHashMap();
        f8aVar.a = cp3Var;
        f8aVar.b = hashSet;
        f8aVar.c = zfVar;
        this.S3 = f8aVar;
        this.T3 = new uh3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new uh3(this, (byte) 9);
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
        k25 d = this.glassEngine.d(new oh3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            kr3 kr3Var = new kr3(false);
            this.u4 = kr3Var;
            o25 o25Var = new o25(d);
            this.w4 = o25Var;
            o25Var.f = d;
            o25Var.d = kr3Var;
            o25Var.e = -2;
            o25 o25Var2 = new o25(null);
            this.v4 = o25Var2;
            o25Var2.f = d;
            o25Var2.d = kr3Var;
            o25Var2.e = -3;
            bn0Var2 = new bn0(o25Var, o25Var, o25Var);
            this.A4 = bn0Var2;
            bn0Var2.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            bn0Var2.d = M;
            bn0Var2.e = M;
            bn0Var = new bn0(o25Var2, o25Var2, o25Var2);
            this.y4 = bn0Var;
            bn0Var.k = true;
            int M2 = pm.M(48.0f);
            bn0Var.d = M2;
            bn0Var.e = M2;
            bn0Var3 = new bn0(o25Var2, o25Var2, o25Var2);
            this.z4 = bn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            bn0Var = new bn0(d, d, d);
            this.y4 = bn0Var;
            bn0Var2 = new bn0(d, d, d);
            this.A4 = bn0Var2;
            bn0Var3 = new bn0(d, d, d);
            this.z4 = bn0Var3;
        }
        bn0 bn0Var4 = new bn0(d, d, d);
        this.B4 = bn0Var4;
        n15 n15Var = this.glassEngine;
        bn0Var2.j = n15Var;
        bn0Var.j = n15Var;
        bn0Var3.j = n15Var;
        bn0Var4.j = n15Var;
    }

    public static void F4(l5 l5Var) {
        SharedPreferences.Editor editor;
        int i = l5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        rd7 w1 = rd7.w1(i);
        byte b = 1;
        byte b2 = 0;
        if (w1.p2 == 0 && !w1.getUserConfig().W) {
            SharedPreferences sharedPreferences = rd7.w1(w1.currentAccount).c4;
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
                wwd wwdVar = new wwd();
                if (i2 == 0) {
                    wwdVar.peer = new f2c(b);
                } else if (i2 == 1) {
                    wwdVar.peer = new f2c((byte) 2);
                } else {
                    wwdVar.peer = new f2c(b2);
                }
                w1.getConnectionsManager().sendRequest(wwdVar, new v87(w1, i2, b));
            }
            byte b3 = 9;
            w1.getConnectionsManager().sendRequest(new jwd(b3), new w77(w1, b3));
        }
        if (!w1.getUserConfig().X && !w1.q2) {
            w1.q2 = true;
            w1.getConnectionsManager().sendRequest(new rwd(), new w77(w1, (byte) 16));
        }
        w1.g3(0, 0, 100, true, null);
        if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
            d7e d7eVar = new d7e();
            d7eVar.referer = w1.z3;
            w1.getConnectionsManager().sendRequest(d7eVar, new w77(w1, (byte) 8));
        }
        w1.r3(0, yhf.h(i).f(), false);
        wu2.r(i).f();
        ut6.e0(i).x(false);
        pm.i3(new la3((Object) l5Var, (byte) 7), 200L);
        Iterator it = w1.E3.iterator();
        while (it.hasNext()) {
            ut6.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(ku1 ku1Var, n57 n57Var) {
        if (n57Var == null || !n57Var.C2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(n57Var.z) ? n57Var.z : n57Var.v;
            CharSequence z1 = pm.z1(charSequence, n57Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                to4[] to4VarArr = (to4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), to4.class);
                if (to4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(to4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(to4VarArr[0]);
                    for (int i = 1; i < to4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(to4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(to4VarArr[i]);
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
                    ku1Var.Yb(n57Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static fg3 u3(ck3 ck3Var) {
        zj3 zj3Var = ck3Var.a;
        for (int i = 0; i < zj3Var.getChildCount(); i++) {
            View childAt = zj3Var.getChildAt(i);
            if (childAt instanceof fg3) {
                fg3 fg3Var = (fg3) childAt;
                if (fg3Var.R()) {
                    return fg3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        aj3 aj3Var = this.K3;
        if (aj3Var == null || !aj3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        rd7.w1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        A5();
        w31 G = d41.b0(this).G(R.raw.gift, 4, md6.M0(2131753285, null));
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
        aj3 aj3Var;
        wn0 wn0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        aj3 aj3Var2;
        tw4 tw4Var;
        cxc cxcVar;
        int i;
        boolean z4;
        uff uffVar;
        boolean z5;
        aj3 aj3Var3;
        long j;
        m7g b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        bl3 bl3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (bl3Var != null) {
            try {
                ((n39) ((md0) bl3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            bl3 bl3Var2 = this.R1;
            bl3Var2.setCompact(false);
            bl3Var2.a(yhf.w0, null);
            vf0 vf0Var = bl3Var2.h;
            vf0Var.setVisibility(8);
            vf0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().B2()) {
                this.R1.setOnClickListener(new nh3(this, b6));
                this.R1.c(md6.M0(2131754696, null), md6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new nh3(this, b3));
                this.R1.b(lw3.q(md6.M0(2131747162, null), this.R1.c, new uh3(this, b6)), md6.M0(2131747163, null));
                this.R1.setOnCloseListener(new nh3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new nh3(this, (byte) 26));
                this.R1.b(lw3.q(md6.M0(2131749184, null), this.R1.c, new uh3(this, b6)), md6.M0(2131749188, null));
                this.R1.setOnCloseListener(new nh3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final wmc wmcVar = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wmcVar.title.text);
                n57.b(spannableStringBuilder, wmcVar.title.entities, false, false, true, true, 0);
                Spannable Q5 = n57.Q5(lw3.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), wmcVar.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wmcVar.description.text);
                n57.b(spannableStringBuilder2, wmcVar.description.entities, false, false, true, true, 0);
                this.R1.b(Q5, n57.Q5(lw3.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), wmcVar.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: di3
                    public final /* synthetic */ dk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        wmc wmcVar2 = wmcVar;
                        dk3 dk3Var = this.b;
                        switch (b7) {
                            case 0:
                                i4h.u(dk3Var.getParentActivity(), wmcVar2.url);
                                break;
                            default:
                                dk3Var.t4(wmcVar2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: di3
                    public final /* synthetic */ dk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        wmc wmcVar2 = wmcVar;
                        dk3 dk3Var = this.b;
                        switch (b7) {
                            case 0:
                                i4h.u(dk3Var.getParentActivity(), wmcVar2.url);
                                break;
                            default:
                                dk3Var.t4(wmcVar2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && rd7.w1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    nva v = nva.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            iyc iycVar = (iyc) arrayList.get(i2);
                            long j6 = j4;
                            long n = pth.n(iycVar.peer);
                            if (n >= j6) {
                                if (getMessagesController().b2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += iycVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().O0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += iycVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            nva v2 = nva.v(this.currentAccount, false);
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
                                    iyc iycVar2 = (iyc) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = pth.n(iycVar2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        w8d b22 = getMessagesController().b2(Long.valueOf(n2));
                                        if (b22 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(hif.r(b22));
                                            j7 += iycVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        jlb O0 = getMessagesController().O0(Long.valueOf(-n2));
                                        if (O0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(O0.title);
                                            j7 += iycVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: ei3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    dk3 dk3Var = dk3.this;
                                    new dxa(dk3Var.getParentActivity(), dk3Var.getResourceProvider(), j2, 2, sb3, new ih3(dk3Var, (byte) 21), j3).show();
                                }
                            });
                            bl3 bl3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            bl3Var3.b(oxa.j1(false, md6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), md6.M0(2131744403, null));
                            this.R1.setOnCloseListener(new nh3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().S3() && (b = el0.a(this.currentAccount).b()) != null && !((ArrayList) b.d).isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            m7g b7 = el0.a(this.currentAccount).b();
                            ArrayList arrayList3 = (ArrayList) b7.d;
                            this.R1.setOnClickListener(new sf3(this, b7, (byte) 5));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(lw3.q(pm.S2(arrayList3.size() == 1 ? md6.a0(null, null, 2131753660, hif.l((w8d) arrayList3.get(0))) : md6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), eve.C6, 2, null, null), this.R1.c, new uh3(this, b6)), md6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new nh3(this, (byte) 14));
                            nva.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && rd7.w1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().c2(getUserConfig().e()) != null && getMessagesController().c2(getUserConfig().e()).birthday == null) {
                            wu2.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new nh3(this, (byte) 15));
                            this.R1.b(lw3.q(md6.M0(2131753666, null), this.R1.c, new uh3(this, b6)), md6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new nh3(this, (byte) 16));
                        } else if (!((rd7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? rd7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new t20((byte) 3));
                            this.R1.b(lw3.m(pm.S2(md6.M0(2131749362, null), eve.C6, 2, null, null), null, false, null, 0), md6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new nh3(this, (byte) 17));
                        } else if (!rd7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j && rd7.w1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && ut6.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new nh3(this, (byte) 18));
                            this.R1.b(pm.S2(md6.a0(null, null, 2131745592, ut6.e0(this.currentAccount).j0(false)), eve.C6, 2, null, null), md6.M0(2131745593, null));
                        } else if (rd7.w1(this.currentAccount).R3() || this.b3 != 0 || this.d3 != j || ((!(rd7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!rd7.w1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!yhf.h(this.currentAccount).p() ? ut6.e0(this.currentAccount).j0(false) == null : i21.b() || ut6.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    rd7.g1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > rd7.g1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new nh3(this, (byte) 22));
                                    this.R1.b(pm.S2(md6.a0(null, null, 2131751971, pm.j0(this.T1.longValue(), false, false)), eve.C6, 2, null, null), md6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof w9d)) && rd7.w1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new nh3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                md0 md0Var = new md0((ave) null);
                                md0Var.setBounds(0, 0, pm.M(36.0f), pm.M(36.0f));
                                long e = getUserConfig().e();
                                md0Var.A = true;
                                md0Var.b = true;
                                md0Var.c = false;
                                int i5 = eve.j8[md0.d(e)];
                                ave aveVar = md0Var.z;
                                md0Var.d = eve.u0(i5, aveVar);
                                md0Var.e = eve.u0(eve.k8[md0.d(e)], aveVar);
                                md0Var.n = (byte) 0;
                                md0Var.m = false;
                                md0.a("", "", "", md0Var.q);
                                md0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(md0Var);
                                this.R1.b(lw3.q(md6.M0(2131748943, null), this.R1.c, new uh3(this, b6)), md6.M0(2131748942, null));
                                this.R1.setOnCloseListener(new nh3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : rd7.w1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = rd7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new nh3(this, (byte) 21));
                            this.R1.b(pm.S2(md6.a0(null, null, this.F3 ? 2131745463 : 2131743157, ut6.e0(this.currentAccount).j0(false)), eve.C6, 2, null, null), md6.M0(this.F3 ? 2131743160 : 2131745464, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        rie rieVar = new rie();
                        rieVar.peer = new a3c();
                        rieVar.missing_balance = true;
                        rieVar.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(rieVar, new qua(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((rd7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? rd7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            aj3Var = this.K3;
            wn0Var = this.b;
            if ((aj3Var != null && aj3Var.c()) || wn0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().V1().b.isEmpty() && ((aj3Var3 = this.K3) == null || !aj3Var3.c()) && !wn0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        uff uffVar2 = new uff(getParentActivity());
                        this.S1 = uffVar2;
                        this.O1.addView(uffVar2);
                    }
                    uff uffVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = uffVar3.c;
                    TextView textView2 = uffVar3.b;
                    ArrayList arrayList4 = rd7.w1(i6).V1().b;
                    tff tffVar = uffVar3.d;
                    tffVar.setText(md6.M0(2131743261, null));
                    tffVar.a(false, false);
                    tff tffVar2 = uffVar3.e;
                    tffVar2.setText(md6.M0(2131743251, null));
                    tffVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            rff rffVar = (rff) arrayList4.get(0);
                            boolean z6 = rffVar.a;
                            String str3 = rffVar.f;
                            textView2.setText(md6.M0(z6 ? 2131743241 : 2131743242, null));
                            String valueOf = String.valueOf(rffVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = b50.i(valueOf, str3);
                            if (rffVar.a) {
                                textView.setText(md6.a0(null, null, 2131743243, "@" + pth.s(rffVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(md6.a0(null, null, 2131743244, i7));
                                z5 = false;
                            }
                            tffVar.setOnClickListener(new im1(this, z5, i6, arrayList4));
                            tffVar2.setOnClickListener(new ag((Object) uffVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(md6.M0(2131743242, null));
                            String str4 = ((rff) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((rff) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(md6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(md6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    tffVar.setOnClickListener(new im1(this, z5, i6, arrayList4));
                    tffVar2.setOnClickListener(new ag((Object) uffVar3, i6, (Object) arrayList4, (byte) 20));
                }
                uffVar = this.S1;
                if (uffVar != null) {
                    this.O1.j(uffVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                xw4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        die dieVar = new die();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            uw4 uw4Var = (uw4) longSparseArray.valueAt(i9);
                            tw4 tw4Var2 = uw4Var.b;
                            if (tw4Var2 != null && !tw4Var2.f() && (cxcVar = (tw4Var = uw4Var.b).f) != null && (i = tw4Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | cxcVar.version));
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
                            j9 = ut6.s(ut6.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        dieVar.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(dieVar, new mc(0 == true ? 1 : 0), new zu4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((aj3Var2 = this.K3) == null || !aj3Var2.c()) && !wn0Var.f)) {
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
        aj3Var = this.K3;
        wn0Var = this.b;
        if (aj3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                uffVar = this.S1;
                if (uffVar != null) {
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
        rd7.w1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        A5();
    }

    public final void B5() {
        b78 b78Var;
        zj3 zj3Var;
        try {
            qi3 qi3Var = this.G1;
            if (qi3Var != null && qi3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(eve.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(eve.s8));
            }
            sj3 sj3Var = this.D0;
            int i = 0;
            if (sj3Var != null && (sj3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.D() ? eve.pi : eve.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(eve.K8), false);
                    this.actionBar.Q(getThemedColor(eve.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(eve.X5));
                }
                H5();
            }
            if (this.i0 != null) {
                while (true) {
                    ck3[] ck3VarArr = this.i0;
                    if (i >= ck3VarArr.length) {
                        break;
                    }
                    ck3 ck3Var = ck3VarArr[i];
                    if (ck3Var != null && (zj3Var = ck3Var.a) != null) {
                        zj3Var.setGlowColor(getThemedColor(eve.X5));
                    }
                    i++;
                }
            }
            mj3 mj3Var = this.G0;
            if (mj3Var != null && (b78Var = mj3Var.e0) != null) {
                b78Var.setGlowColor(getThemedColor(eve.X5));
            }
            si3 si3Var = this.H1;
            if (si3Var != null) {
                si3Var.setScrimViewBackgroundColor(getThemedColor(eve.X5));
            }
            yh5 yh5Var = this.t0;
            if (yh5Var != null) {
                yh5Var.i(getThemedColor(eve.oj));
            }
            yh5 yh5Var2 = this.u0;
            if (yh5Var2 != null) {
                yh5Var2.i(getThemedColor(eve.oj));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final o3b C3() {
        return getMessagesController().S1();
    }

    public final /* synthetic */ void C4() {
        rd7.w1(this.currentAccount).A4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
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
        xc7 xc7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        aj3 aj3Var = this.K3;
        if (aj3Var == null || !aj3Var.c()) {
            uv5 uv5Var = this.P0;
            String str = null;
            if (uv5Var != null) {
                uv5Var.v();
                this.P0 = null;
            }
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            wn0 wn0Var = this.r;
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
                        ni3 ni3Var = this.i0[0].d;
                        ni3Var.h = 0;
                        ni3Var.f();
                        ck3 ck3Var = this.i0[0];
                        ck3Var.s = this.W0;
                        ck3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    ck3 ck3Var2 = this.i0[1];
                    ck3Var2.h = 0;
                    ni3 ni3Var2 = ck3Var2.d;
                    ni3Var2.h = 0;
                    ni3Var2.f();
                    ck3 ck3Var3 = this.i0[1];
                    ck3Var3.s = this.W0;
                    ck3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            wn0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        ck3[] ck3VarArr = this.i0;
                        if (i >= ck3VarArr.length) {
                            break;
                        }
                        ck3 ck3Var4 = ck3VarArr[i];
                        if (ck3Var4.s == 0 && ck3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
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
                        wn0Var.a(this.x, z9);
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
                sj3 sj3Var = this.D0;
                sj3Var.h.clear();
                sj3Var.o0.clear();
                sj3Var.q0.clear();
                sj3Var.r0.clear();
                sj3Var.s0.clear();
                sj3Var.t0.clear();
                sj3Var.Q = 0;
                int size2 = V0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((xc7) V0.get(i2)).d()) {
                        this.D0.b(i2, 0, md6.M0(2131750730, str), null, false, true, ((xc7) V0.get(i2)).p);
                        z5 = z6;
                    } else {
                        xc7 xc7Var2 = (xc7) V0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, xc7Var2.o, xc7Var2.b, xc7Var2.c, xc7Var2.n, false, ((xc7) V0.get(i2)).p);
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
                            sj3 sj3Var2 = this.D0;
                            if (sj3Var2.k(sj3Var2.p0.get(currentTabId, -1))) {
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
                    ck3[] ck3VarArr2 = this.i0;
                    if (i3 >= ck3VarArr2.length) {
                        break;
                    }
                    if (ck3VarArr2[i3].h >= V0.size()) {
                        this.i0[i3].h = V0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                sj3 sj3Var3 = this.D0;
                sj3Var3.J.setItemAnimator(z8 ? sj3Var3.x0 : null);
                sj3Var3.M.f();
                if (isEmpty) {
                    x5(z10);
                }
                sj3 sj3Var4 = this.D0;
                int currentTabId2 = sj3Var4.getCurrentTabId();
                ArrayList arrayList = sj3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((ug4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((ug4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    sj3 sj3Var5 = this.D0;
                    ArrayList arrayList2 = sj3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        sj3Var5.i((ug4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            z5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (xc7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < V0.size(); i6++) {
                    xc7 xc7Var3 = (xc7) V0.get(i6);
                    if (xc7Var3 == null || xc7Var3.a != xc7Var.a) {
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
            wj3 wj3Var = (wj3) this.fragmentView;
            wj3Var.removeView(undoViewArr[0]);
            wj3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        rd7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
        A5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        mj3 mj3Var;
        boolean z4;
        rrf rrfVar;
        if (!this.v3 || this.q2 || (mj3Var = this.G0) == null) {
            return;
        }
        ArrayList<ei4> currentSearchFilters = mj3Var.getCurrentSearchFilters();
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
                rrfVar = this.e0;
                if (rrfVar != null) {
                    rrfVar.c(z4, true);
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
        rrfVar = this.e0;
        if (rrfVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    @Override // cl6
    public final o25 E() {
        return this.w4;
    }

    public final xc7 E3() {
        ck3[] ck3VarArr = this.i0;
        if (ck3VarArr != null && ck3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (xc7) V0.get(i);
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
        ck3 ck3Var;
        if (this.W0 != 0) {
            return;
        }
        uh3 uh3Var = this.T3;
        pm.r(uh3Var);
        pm.i3(uh3Var, 500L);
        ck3[] ck3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        zj3 zj3Var = (ck3VarArr == null || (ck3Var = ck3VarArr[0]) == null) ? null : ck3Var.a;
        if (pm.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        f8a f8aVar = this.S3;
        if (zj3Var != null && !this.v3 && zj3Var.getScrollState() == 0) {
            sa9 sa9Var = ab4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof dl6) && ((dl6) eVar).u0() == this) {
                        e = ab4.e(eVar) && !ab4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = zj3Var.getPaddingTop() + this.R;
                            float height = zj3Var.getHeight() - zj3Var.getPaddingBottom();
                            i = 0;
                            while (i < zj3Var.getChildCount()) {
                                View childAt = zj3Var.getChildAt(i);
                                if ((childAt instanceof fg3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((fg3) childAt).getDialogId();
                                    krb krbVar = (krb) getMessagesController().W.f(dialogId);
                                    if (krbVar != null && krbVar.unread_count > 0) {
                                        f = height;
                                        if (lc2.V(getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                            int i6 = krbVar.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    n57 n57Var = (n57) obj;
                                                    if (n57Var.j1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, n57Var.j1());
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
                            Object obj2 = f8aVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) f8aVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    f8aVar.p(uptimeMillis, jArr3);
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
                            f8aVar.h0();
                            f8aVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = ab4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = zj3Var.getPaddingTop() + this.R;
                float height2 = zj3Var.getHeight() - zj3Var.getPaddingBottom();
                i = 0;
                while (i < zj3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = f8aVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                f8aVar.h0();
                f8aVar.d = linkedHashMap2;
                return;
            }
        }
        f8aVar.h0();
    }

    public final void E5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        jq4 jq4Var = this.x0;
        if (jq4Var != null) {
            jq4Var.setTranslationY(f);
        }
        jq4 jq4Var2 = this.y0;
        if (jq4Var2 != null) {
            jq4Var2.setTranslationY(f - pm.M(52.0f));
            yh5 yh5Var = this.t0;
            if (yh5Var != null) {
                yh5Var.setTranslationY(f - pm.M(52.0f));
            }
        }
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        rd7 messagesController = getMessagesController();
        messagesController.getClass();
        return yda.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        jq4 jq4Var = this.x0;
        if (jq4Var != null) {
            jq4Var.e(z3, z);
        }
        jq4 jq4Var2 = this.y0;
        if (jq4Var2 != null) {
            jq4Var2.e(z3, z);
        }
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void G4(long j) {
        long j2 = j;
        krb krbVar = (krb) getMessagesController().W.f(j2);
        int i = 0;
        if (krbVar instanceof zrb) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(krbVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((krb) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], krbVar)) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    }
                    if (((krb) this.W1.get(i3)).id == j2) {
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
            rd7 messagesController = getMessagesController();
            hg7 messagesStorage = messagesController.getMessagesStorage();
            va7 va7Var = new va7(messagesController, j2);
            kp3 kp3Var = messagesStorage.a;
            ge2 ge2Var = new ge2((Object) messagesStorage, j2, (Object) va7Var, (byte) 5);
            j2 = j2;
            kp3Var.b(ge2Var);
        }
        getMessagesController().z3(j2, 0L);
        rd7 messagesController2 = getMessagesController();
        int i5 = krbVar.top_message;
        messagesController2.u3(j2, i5, i5, krbVar.last_message_date, false, 0L, 0, true, 0);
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
                        if (getFileLoader().V(((n57) getDownloadController().K.get(i)).W0())) {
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
                this.s0.setSubtext(md6.M0(z4 ? z5 ? 2131748214 : 2131748213 : 2131748212, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    @Override // ql4
    public final List H() {
        return Arrays.asList(new pl4(md6.M0(2131751571, null)), new pl4(md6.M0(2131751999, null), new ih3(this, (byte) 28)), new pl4(md6.M0(2131751572, null), new ih3(this, (byte) 29)));
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof fg3) {
                ((fg3) view).Y(false, true);
            } else if (view instanceof ww8) {
                ((ww8) view).u(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof fg3) {
            ((fg3) view).Y(true, true);
        } else if (view instanceof ww8) {
            ((ww8) view).u(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ye0 ye0Var = this.j1;
        if (ye0Var != null) {
            ye0Var.c(true, 0.0f);
        }
        sj3 sj3Var = this.D0;
        if (sj3Var != null) {
            sj3Var.c(eve.E8, eve.C8, eve.D8, eve.F8, eve.X5);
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
            ck3[] ck3VarArr = this.i0;
            if (i >= ck3VarArr.length) {
                break;
            }
            ck3 ck3Var = ck3VarArr[i];
            if (ck3Var != null) {
                ck3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, pm.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new wh3(this, max, (byte) 1));
        this.A3.addListener(new hj3(this, max, b));
        this.A3.setInterpolator(q33.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                xc7 xc7Var = (xc7) arrayList.get(i2);
                fg4.H0(xc7Var, xc7Var.g, xc7Var.b, xc7Var.c, xc7Var.n, xc7Var.m, xc7Var.h, xc7Var.i, xc7Var.j, false, false, true, true, false, this, null);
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
                ck3[] ck3VarArr2 = this.i0;
                if (i3 >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = rd7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        Q5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r1.booleanValue() == (lc2.K(false, r6) != null)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(jlb jlbVar, w8d w8dVar) {
        if (jlbVar != null) {
            boolean V = lc2.V(jlbVar);
            erc ercVar = this.K;
            if (V == (ercVar instanceof frc) && ((!ercVar.creator || jlbVar.creator) && (!ercVar.bot_participant || getMessagesController().D2(jlbVar, w8dVar) || lc2.b(jlbVar)))) {
                Boolean bool = this.K.has_username;
                if (bool != null) {
                }
                Boolean bool2 = this.K.forum;
                if ((bool2 == null || bool2.booleanValue() == lc2.c0(jlbVar)) && ((this.K.user_admin_rights == null || getMessagesController().F3(jlbVar, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().F3(jlbVar, w8dVar, this.K.bot_admin_rights) || lc2.w(4, jlbVar)))) {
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
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? eve.p8 : eve.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = eve.s8;
        aVar.M(im2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.M(im2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(im2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? eve.n8 : eve.H8), getThemedColor(eve.t8)), false);
    }

    public final void I2(ei4 ei4Var) {
        mj3 mj3Var;
        if (!this.v3 || (mj3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = mj3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (ei4Var.b((ei4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(ei4Var);
        rj3 rj3Var = this.b0;
        rj3Var.K.add(ei4Var);
        rj3Var.N = r1.size() - 1;
        rj3Var.f();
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
            yh5 yh5Var = this.t0;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            yh5 yh5Var2 = this.u0;
            if (yh5Var2 != null) {
                yh5Var2.f(true);
            }
        }
    }

    public final boolean I4(w8d w8dVar) {
        irc ircVar = (irc) this.K;
        if (w8dVar == null || hif.B(w8dVar) || hif.z(w8dVar)) {
            return false;
        }
        Boolean bool = ircVar.bot;
        if (bool != null && bool.booleanValue() != w8dVar.bot) {
            return false;
        }
        Boolean bool2 = ircVar.premium;
        return bool2 == null || bool2.booleanValue() == w8dVar.premium;
    }

    public final void I5() {
        tda tdaVar;
        qi3 qi3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (qi3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        J5();
        if (arrayList.isEmpty()) {
            String M0 = md6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745192, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.S(M0, true, 350L, q33.h);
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
                if (!this.f4 && (tdaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = md6.M0(2131744952, null);
                    tdaVar.j();
                    tdaVar.J = M02;
                    ((nka) tdaVar.a[0].f).l(M02, false);
                    j1a j1aVar = new j1a(tdaVar, (byte) 16);
                    tdaVar.K = j1aVar;
                    pm.i3(j1aVar, 1000L);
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
                    Q1 = pth.j(getMessagesController().R2(longValue));
                }
                j += Q1;
            }
            this.H1.i(i, j, true);
            this.G1.S2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(md6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.S(md6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, q33.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && tr7.A0(parentActivity)) {
                if (z) {
                    showDialog(new tr7(parentActivity, !s6i.a(), new vh3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    bf bfVar = sk.v(parentActivity, new hh3(this, b)).a;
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
            } else if ((i <= 28 || i21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
        ny0 j = qm8.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, yda.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? md6.M0(2131748288, null) : null, md6.M0(yda.m1 ? 2131746777 : 2131748966, null)};
        m40 m40Var = new m40(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = m40Var;
        showDialog(j);
    }

    public final void J5() {
        tda tdaVar = this.L2;
        if (tdaVar != null) {
            int i = this.currentAccount;
            tdaVar.h(i);
            tdaVar.d = yhf.h(l5.a(i).a).e();
            ArrayList arrayList = tdaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            tw3 tw3Var = tdaVar.a[0];
            if (tdaVar.b == 1) {
                ((nka) tw3Var.e).l(tdaVar.c(tw3Var), false);
            }
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            rj3 rj3Var = this.b0;
            wn0 wn0Var = this.b;
            rj3Var.setBlurredBackgroundVisibility(wn0Var.e);
            float a = twh.a(wn0Var.e);
            vf0 vf0Var = this.g3;
            if (vf0Var != null) {
                vf0Var.setScaleX(a);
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

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                tda tdaVar = new tda(getParentActivity(), getResourceProvider());
                this.L2 = tdaVar;
                byte b = 11;
                tdaVar.setLayoutClickListener(new nh3(this, b));
                this.L2.setOnModeChangeListener(new oh3(this, b));
                qi3 qi3Var = this.G1;
                tda tdaVar2 = this.L2;
                if (tdaVar2 == null) {
                    qi3Var.getClass();
                } else {
                    qi3Var.y2 = tdaVar2;
                    qi3Var.addView(tdaVar2, 0, f2i.e(-1, 48, 51));
                    qi3Var.Y3 = false;
                    qi3Var.U();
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
                    tda tdaVar3 = this.L2;
                    tdaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        tdaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        tda tdaVar4 = this.L2;
                        tdaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            tdaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(md6.M0(G3() ? 2131754447 : 2131744985, null));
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
        kr3 kr3Var;
        if (Build.VERSION.SDK_INT < 31 || (kr3Var = this.u4) == null) {
            return;
        }
        if (h3h.a(i, 4)) {
            int M = pm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - pm.M(8.0f);
            int M2 = measuredHeight - pm.M(56.0f);
            int M3 = pm.M(this.O ? 81.0f : 0.0f) + pm.M(48.0f) + this.actionBar.getMeasuredHeight();
            sj3 sj3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((sj3Var == null || sj3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            gk3 gk3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((gk3Var == null || gk3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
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
                kr3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            kr3Var.g(z ? 2 : 1, this.D4);
        }
        kr3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void K4(View view, int i, d89 d89Var) {
        d89 d89Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        n57 n57Var;
        long j2;
        long j3;
        uw9 uw9Var;
        aj3 aj3Var;
        long j4;
        long j5;
        int i5;
        n57 n57Var2;
        long E;
        long j6;
        long j7;
        jlb O0;
        boolean z2;
        mj3 mj3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = d89Var instanceof ok3;
            if (z3) {
                ok3 ok3Var = (ok3) d89Var;
                int i8 = ok3Var.h;
                if (i8 == 7 || i8 == 8) {
                    xc7 xc7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (xc7Var != null) {
                        i6 = xc7Var.a;
                        J = ok3Var.J(i);
                        if (this.H2 == null && ok3Var.n && d89Var.d(i) == 21) {
                            this.H2.w(this);
                            return;
                        }
                        if (J instanceof w8d) {
                            if (J instanceof jlb) {
                                j9 = ((jlb) J).id;
                            } else if (J instanceof krb) {
                                krb krbVar = (krb) J;
                                i7 = krbVar.folder_id;
                                if (krbVar instanceof asb) {
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((asb) krbVar).folder.id);
                                    presentFragment(new dk3(bundle));
                                    return;
                                }
                                j8 = krbVar.id;
                                if (this.actionBar.E(null)) {
                                    q5(j8, view);
                                    return;
                                }
                                d89Var2 = d89Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                n57Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof kqc) {
                                j9 = ((kqc) J).chat_id;
                            } else if (J instanceof oqc) {
                                j8 = ((oqc) J).user_id;
                            } else {
                                if (!(J instanceof lqc)) {
                                    if (J instanceof mqc) {
                                        uzc uzcVar = ((mqc) J).set.set;
                                        k5c k5cVar = new k5c();
                                        k5cVar.id = uzcVar.id;
                                        k5cVar.access_hash = uzcVar.access_hash;
                                        showDialog(new i2b(getParentActivity(), this, k5cVar, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                lqc lqcVar = (lqc) J;
                                d89Var2 = d89Var;
                                hnb hnbVar = lqcVar.chat_invite;
                                jlb jlbVar = hnbVar.chat;
                                if (jlbVar == null) {
                                    if (hnbVar.channel) {
                                    }
                                    String str = lqcVar.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new ux5(getParentActivity(), hnbVar, str, this, null));
                                    return;
                                }
                                if (lc2.T(jlbVar)) {
                                    jlbVar = hnbVar.chat;
                                }
                                String str2 = lqcVar.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new ux5(getParentActivity(), hnbVar, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                n57Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((w8d) J).id;
                        }
                        d89Var2 = d89Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        n57Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = ok3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof w8d) {
                }
                d89Var2 = d89Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                n57Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                d89Var2 = d89Var;
                mj3 mj3Var2 = this.G0;
                if (mj3Var2 == null || d89Var2 != (uw9Var = mj3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    n57Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = uw9Var.I(i);
                    z = this.G0.h0.N(i);
                    if (I instanceof w8d) {
                        w8d w8dVar = (w8d) I;
                        E = w8dVar.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = w8dVar;
                        }
                    } else if (I instanceof jlb) {
                        jlb jlbVar2 = (jlb) I;
                        E = -jlbVar2.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = jlbVar2;
                        }
                    } else if (I instanceof eub) {
                        eub eubVar = (eub) I;
                        E = pth.E(eubVar.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = eubVar;
                        }
                    } else {
                        if (I instanceof n57) {
                            n57Var2 = (n57) I;
                            long E0 = n57.E0(n57Var2.k);
                            int j1 = n57Var2.j1();
                            j = 0;
                            j5 = lc2.c0(getMessagesController().O0(Long.valueOf(-E0))) ? n57.j2(n57Var2.K1, n57Var2.k, true, false) : 0L;
                            mj3 mj3Var3 = this.G0;
                            if (mj3Var3 != null) {
                                uw9 uw9Var2 = mj3Var3.h0;
                                uw9Var2.n0.a(uw9Var2.d0);
                            }
                            i5 = j1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                mj3 mj3Var4 = this.G0;
                                if (mj3Var4 != null && !mj3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    xm7 xm7Var = new xm7(this, getParentActivity());
                                    xm7Var.D0(str3, true);
                                    xm7Var.show();
                                }
                            } else if (I instanceof tu2) {
                                tu2 tu2Var = (tu2) I;
                                sk.u(this, tu2Var.i, tu2Var.j, (String) tu2Var.e.get(0));
                            } else if ((I instanceof xvb) && (aj3Var = this.K3) != null && (aj3Var.getFragment() instanceof n6f)) {
                                j4 = -((n6f) this.K3.getFragment()).a;
                                j5 = ((xvb) I).id;
                                i5 = 0;
                                n57Var2 = null;
                            }
                            i5 = 0;
                            n57Var2 = null;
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
                        n57Var = n57Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    n57Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    n57Var = n57Var2;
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
                                    mj3 mj3Var5 = this.G0;
                                    if (mj3Var5 != null && d89Var2 == mj3Var5.h0) {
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
                            dk3 dk3Var = new dk3(bundle2);
                            dk3Var.c3 = this;
                            dk3Var.H2 = this.H2;
                            presentFragment(dk3Var);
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
                        n6f n6fVar = new n6f(bundle3);
                        n6fVar.P0 = this;
                        presentFragment(n6fVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (pth.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (pth.D(j3)) {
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
                        mj3 mj3Var6 = this.G0;
                        if (mj3Var6 != null) {
                            mj3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (md6.a0 || this.o2 || (pm.S1() && i2 != 0) || !a3i.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (pm.S1() && ((!getMessagesController().z2(j3) || !z4) && this.u2.a == j3 && ((mj3Var = this.G0) == null || d89Var2 != mj3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (op1.n(1, fragmentStack) instanceof ku1)) {
                            ((ku1) op1.n(1, fragmentStack)).ua();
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
                mj3 mj3Var7 = this.G0;
                if (mj3Var7 != null && mj3Var7.E0) {
                    mj3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", yhf.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    sga sgaVar = this.H0;
                    if (sgaVar == null) {
                        sgaVar = new sga(this);
                        this.H0 = sgaVar;
                    }
                    presentFragment(new do6(bundle5, sgaVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(jq7.s, new Object[0]);
                        ku1 ku1Var = new ku1(bundle4);
                        J3(ku1Var, n57Var);
                        presentFragment(ku1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    jlb O02 = getMessagesController().O0(Long.valueOf(-j3));
                    krb U0 = getMessagesController().U0(j3);
                    boolean V = lc2.V(O02);
                    boolean z5 = U0 != null && U0.view_forum_as_messages;
                    int b = (this.d3 == j || O02 == null) ? 0 : noh.b(this.currentAccount, -O02.id);
                    if (b == 3) {
                        showDialog(new ux5(getParentActivity(), O02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        sr2.u(null, V ? 2131751853 : 2131751850, d41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (O02 == null || !(((z2 = O02.monoforum) || O02.forum) && j6 == j)) {
                        if (lc2.Y(O02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", O02.id);
                            presentFragment(new dk3(bundle6));
                            return;
                        }
                        ku1 ku1Var2 = new ku1(bundle4);
                        if (j6 != j) {
                            dp4.a(ku1Var2, gg7.a(j3, j6));
                        }
                        if (z3 && pth.D(j3) && getMessagesController().W.f(j3) == null) {
                            ut6 mediaDataController = getMediaDataController();
                            dsb dsbVar = mediaDataController.C0;
                            mediaDataController.q1();
                            if (dsbVar != null) {
                                ku1Var2.ka = dsbVar;
                                ku1Var2.la = true;
                            }
                        }
                        if (pm.S1()) {
                            aj3 aj3Var2 = this.K3;
                            if (aj3Var2.a != null) {
                                aj3Var2.a();
                            }
                        }
                        J3(ku1Var2, n57Var);
                        presentFragment(ku1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !lc2.A(this.currentAccount, O02, 24));
                        ku1 ku1Var3 = new ku1(bundle4);
                        J3(ku1Var3, n57Var);
                        presentFragment(ku1Var3);
                        return;
                    }
                    if (lc2.a(O02)) {
                        ku1 ku1Var4 = new ku1(bundle4);
                        dp4.a(ku1Var4, gg7.a(-O02.id, getMessagesController().d4.getLong(tm6.o(O02.id, "forumlasttopic"), 1L)));
                        presentFragment(ku1Var4);
                        return;
                    }
                    if (!a3i.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new n6f(bundle4));
                            return;
                        }
                        ku1 ku1Var5 = new ku1(bundle4);
                        J3(ku1Var5, n57Var);
                        presentFragment(ku1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new n6f(bundle4));
                            return;
                        }
                        ku1 ku1Var6 = new ku1(bundle4);
                        J3(ku1Var6, n57Var);
                        presentFragment(ku1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        ku1 ku1Var7 = new ku1(bundle4);
                        J3(ku1Var7, n57Var);
                        presentFragment(ku1Var7);
                        return;
                    }
                    aj3 aj3Var3 = this.K3;
                    fj3 fj3Var = aj3Var3.a;
                    if (fj3Var == null || (-fj3Var.a) != j3) {
                        zj3 zj3Var = this.i0[0].a;
                        zj3Var.z3 = 0.0f;
                        zj3Var.A3 = zj3Var.y3;
                        zj3Var.B3 = zj3Var.s3 != 0.0f;
                        fj3 fj3Var2 = new fj3(bundle4);
                        fj3Var2.Q0 = this;
                        final aj3 aj3Var4 = this.K3;
                        hm5 parentLayout = getParentLayout();
                        ep epVar = aj3Var4.n;
                        if (!aj3Var4.r) {
                            aj3Var4.x = parentLayout;
                            fj3Var2.onFragmentCreate();
                            fj3Var2.setInPreviewMode(true);
                            fj3Var2.setParentLayout(parentLayout);
                            View performCreateView = fj3Var2.performCreateView(aj3Var4.getContext());
                            fj3Var2.onResume();
                            aj3Var4.b = performCreateView;
                            aj3Var4.addView(performCreateView);
                            final fj3 fj3Var3 = aj3Var4.a;
                            nia niaVar = fj3Var2.e;
                            aj3Var4.c = niaVar;
                            aj3Var4.addView(niaVar);
                            aj3Var4.a = fj3Var2;
                            cm9.U = j;
                            cm9.U = -fj3Var2.a;
                            if (fj3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = fj3Var2.getActionBar();
                                aj3Var4.d = actionBar;
                                aj3Var4.addView(actionBar);
                                aj3Var4.d.i1 = new vf9(aj3Var4, (byte) 9);
                            }
                            if (fj3Var3 != null) {
                                final fj3 fj3Var4 = aj3Var4.a;
                                if (yda.c()) {
                                    eoa eoaVar = aj3Var4.y;
                                    if (eoaVar != null) {
                                        eoaVar.d();
                                    }
                                    fj3Var4.onTransitionAnimationStart(true, false);
                                    aj3Var4.I = fj3Var3;
                                    aj3Var4.w = true;
                                    epVar.d();
                                    eoa eoaVar2 = new eoa(new jl4(0.0f));
                                    aj3Var4.y = eoaVar2;
                                    eoaVar2.m = op1.k(1000.0f, 400.0f, 1.0f);
                                    cm9.f(fj3Var3, fj3Var4, 0.0f);
                                    aj3Var4.y.b(new d30(aj3Var4, (byte) 13));
                                    aj3Var4.y.a(new ft3() { // from class: am9
                                        @Override // ft3
                                        public final void a(eoa eoaVar3, boolean z6, float f, float f2) {
                                            aj3 aj3Var5 = aj3.this;
                                            if (aj3Var5.y == null) {
                                                return;
                                            }
                                            aj3Var5.y = null;
                                            fj3 fj3Var5 = fj3Var4;
                                            fj3Var5.onTransitionAnimationEnd(true, false);
                                            fj3 fj3Var6 = fj3Var3;
                                            cm9.f(fj3Var6, fj3Var5, 1.0f);
                                            aj3Var5.w = false;
                                            aj3Var5.I = null;
                                            fj3Var6.onPause();
                                            fj3Var6.onFragmentDestroy();
                                            aj3Var5.removeView(fj3Var6.getFragmentView());
                                            aj3Var5.removeView(fj3Var6.getActionBar());
                                            aj3Var5.n.e();
                                        }
                                    });
                                    aj3Var4.y.h();
                                } else {
                                    fj3Var4.onTransitionAnimationStart(true, false);
                                    fj3Var4.onTransitionAnimationEnd(true, false);
                                    cm9.f(fj3Var3, fj3Var4, 1.0f);
                                    aj3Var4.w = false;
                                    aj3Var4.I = null;
                                    fj3Var3.onPause();
                                    fj3Var3.onFragmentDestroy();
                                    aj3Var4.removeView(fj3Var3.getFragmentView());
                                    aj3Var4.removeView(fj3Var3.getActionBar());
                                    epVar.e();
                                }
                            } else if (!aj3Var4.f) {
                                aj3Var4.f = true;
                                if (yda.c()) {
                                    epVar.d();
                                    aj3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    aj3Var4.e = 0.0f;
                                    aj3Var4.e(true);
                                    aj3Var4.g();
                                    fj3Var2.onTransitionAnimationStart(true, false);
                                    aj3Var4.h.addUpdateListener(new ds8(aj3Var4, (byte) 19));
                                    aj3Var4.h.addListener(new t38((Object) aj3Var4, (Object) fj3Var2, (byte) 14));
                                    aj3Var4.h.setDuration(250L);
                                    aj3Var4.h.setInterpolator(q33.f);
                                    aj3Var4.h.setStartDelay(yda.o() >= 2 ? 50L : 150L);
                                    aj3Var4.h.start();
                                } else {
                                    aj3Var4.e(true);
                                    fj3Var2.onTransitionAnimationStart(true, false);
                                    fj3Var2.onTransitionAnimationEnd(true, false);
                                    aj3Var4.e = 1.0f;
                                    aj3Var4.g();
                                    aj3Var4.d(false);
                                }
                            }
                            fj3Var2.setPreviewDelegate(new jx8((Object) aj3Var4, (byte) 20));
                            WeakHashMap weakHashMap = eqf.a;
                            upf.c(aj3Var4);
                        }
                    } else {
                        aj3Var3.a();
                    }
                    mj3 mj3Var8 = this.G0;
                    if (mj3Var8 != null) {
                        mj3Var8.S();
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
            n57 n57Var = (n57) obj;
            if (n57Var.I0() != null && n57Var.I0().size >= 157286400) {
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
            n57 n57Var2 = (n57) obj2;
            if (n57Var2.I0() != null && n57Var2.I0().size >= 157286400) {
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
            return md6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(md6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? pth.k(i2, longValue) : pth.r(i2, longValue));
            }
        }
        return md6.a0(null, null, 2131744962, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, d89 d89Var) {
        uw9 uw9Var;
        uw9 uw9Var2;
        long E;
        if (getParentActivity() != null && !(view instanceof bl3) && d89Var.d(i) != 21) {
            if (!this.actionBar.D() && !pm.S1() && !this.q2 && (view instanceof fg3)) {
                fg3 fg3Var = (fg3) view;
                if (!getMessagesController().z2(fg3Var.getDialogId()) && !this.K3.c() && fg3Var.V(f)) {
                    return l5(fg3Var);
                }
            }
            aj3 aj3Var = this.K3;
            if (aj3Var == null || !aj3Var.c()) {
                mj3 mj3Var = this.G0;
                char c = 1;
                if (mj3Var != null && d89Var == (uw9Var2 = mj3Var.h0)) {
                    Object I = uw9Var2.I(i);
                    mj3 mj3Var2 = this.G0;
                    if (!mj3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = md6.M0(2131751977, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        if (I instanceof jlb) {
                            jlb jlbVar = (jlb) I;
                            if (jlbVar.monoforum) {
                                bfVar.X = md6.a0("ClearSearchSingleChatAlertText", null, 2131751976, dp4.i(this.currentAccount, jlbVar, false));
                            } else {
                                bfVar.X = md6.a0("ClearSearchSingleChatAlertText", null, 2131751976, jlbVar.title);
                            }
                            E = -jlbVar.id;
                        } else if (I instanceof w8d) {
                            w8d w8dVar = (w8d) I;
                            if (w8dVar.id == getUserConfig().n) {
                                bfVar.X = md6.a0("ClearSearchSingleChatAlertText", null, 2131751976, md6.M0(2131745430, null));
                            } else {
                                bfVar.X = md6.a0("ClearSearchSingleUserAlertText", null, 2131751974, wu2.m(0, w8dVar.first_name, w8dVar.last_name));
                            }
                            E = w8dVar.id;
                        } else if (I instanceof eub) {
                            w8d b2 = getMessagesController().b2(Long.valueOf(((eub) I).user_id));
                            bfVar.X = md6.a0("ClearSearchSingleUserAlertText", null, 2131751974, wu2.m(0, b2.first_name, b2.last_name));
                            E = pth.E(r14.id);
                        }
                        alertDialog$Builder.j(md6.M0(2131751978, null), new tz1((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            fwe.X(textView, eve.k7, getResourceProvider());
                        }
                        return true;
                    }
                    mj3Var = mj3Var2;
                }
                if (mj3Var == null || d89Var != (uw9Var = mj3Var.h0)) {
                    Object J = ((ok3) d89Var).J(i);
                    if (J instanceof krb) {
                        krb krbVar = (krb) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && R5(krbVar.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().z2(krbVar.id)) {
                                    H2(krbVar.id, view);
                                    I5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -krbVar.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                n6f n6fVar = new n6f(bundle);
                                n6fVar.P0 = this;
                                presentFragment(n6fVar);
                                return false;
                            }
                        } else {
                            if (krbVar instanceof asb) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.D() || !P3(krbVar)) {
                                q5(krbVar.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, d89Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof ww8) || uw9Var.N(i)) ? 0L : ((ww8) view).getDialogId();
                    if (dialogId != 0) {
                        q5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5(w8d w8dVar, boolean z) {
        cn cnVar;
        xi3 xi3Var = this.I0;
        byte b = 0;
        cn cnVar2 = null;
        if (xi3Var != null && (cnVar = xi3Var.e0) != null && xi3Var.u0 != null) {
            Long i = hif.i(w8dVar);
            if (i != null) {
                boolean z2 = w8dVar.emoji_status instanceof ztb;
                cnVar.j(i.longValue(), z);
                cnVar.m(z2, z);
            } else {
                if (w8dVar != null) {
                    rd7.w1(xi3Var.f);
                    if (rd7.J2(w8dVar)) {
                        if (xi3Var.R0 == null) {
                            xi3Var.R0 = xi3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            xi3Var.R0 = new yg3(xi3Var.R0, pm.M(18.0f), pm.M(18.0f), b);
                        }
                        Drawable drawable = xi3Var.R0;
                        int i2 = eve.ii;
                        dk3 dk3Var = xi3Var.i0;
                        fwe.x(xi3Var, drawable, i2, dk3Var != null ? dk3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        cnVar.i(xi3Var.R0, z);
                        cnVar.m(false, z);
                    }
                }
                cnVar.i(null, z);
                cnVar.m(false, z);
            }
            cnVar.k(Integer.valueOf(xi3Var.f(eve.ii)));
            xi3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = hif.i(w8dVar);
        this.G3 = null;
        if (i3 != null) {
            boolean z3 = w8dVar.emoji_status instanceof ztb;
            this.I3.j(i3.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((ztb) w8dVar.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new nh3(this, (byte) 2));
            d1a.r(this.currentAccount);
        } else {
            if (w8dVar != null) {
                rd7.w1(this.currentAccount);
                if (rd7.J2(w8dVar)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new yg3(this.P3, pm.M(18.0f), pm.M(18.0f), (byte) 1);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(eve.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.i(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new nh3(this, (byte) 3));
                    d1a.r(this.currentAccount);
                }
            }
            this.I3.i(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        cn cnVar3 = this.I3;
        int i4 = eve.ii;
        cnVar3.k(Integer.valueOf(getThemedColor(i4)));
        no noVar = this.J3;
        if (noVar != null) {
            noVar.setColor(getThemedColor(i4));
        }
        bj3 bj3Var = this.Q0;
        if (bj3Var == null || !(bj3Var.getContentView() instanceof d1a)) {
            return;
        }
        nka titleTextView = this.actionBar.getTitleTextView();
        d1a d1aVar = (d1a) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            cn cnVar4 = this.I3;
            if (rightDrawable == cnVar4) {
                cnVar2 = cnVar4;
            }
        }
        d1aVar.x(cnVar2, titleTextView);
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
            if (yhf.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new mz2((byte) 12));
        uv5 K = uv5.K(this, view);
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
                int i3 = eve.c6;
                Drawable W = eve.W(getThemedColor(i3), 0, 0);
                bwe M = fwe.M(i3);
                ave resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                fwe.j(linearLayout, W, null, M, resourceProvider);
                w8d f = yhf.h(intValue).f();
                md0 md0Var = new md0((ave) null);
                md0Var.p(f);
                qj3 qj3Var = new qj3(this, getParentActivity(), z);
                linearLayout.addView(qj3Var, f2i.t(34, 34, 16, 12, 0, 0, 0));
                vf0 vf0Var = new vf0(getParentActivity());
                if (z) {
                    vf0Var.setScaleX(0.833f);
                    vf0Var.setScaleY(0.833f);
                }
                vf0Var.setRoundRadius(pm.M(16.0f));
                vf0Var.getImageReceiver().d = intValue;
                vf0Var.h(f, md0Var);
                qj3Var.addView(vf0Var, f2i.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                fwe.X(textView, eve.d5, getResourceProvider());
                textView.setText(hif.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, f2i.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ag((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, f2i.o(jq7.G3, 48));
            }
        }
        ShapeDrawable Z = eve.Z(pm.M(24.0f), getThemedColor(eve.X5));
        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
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
            if (!this.U3 && p5 && this.t0 != null && (wu2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        jq4 jq4Var = this.x0;
        if (jq4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            jq4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(md6.M0(2131751277, null));
        } else {
            jq4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(md6.M0(2131747871, null));
        }
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            jlb O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (O0 != null && !lc2.l(O0)) {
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
            ((n39) ((md0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            jp5 jp5Var = new jp5(0, true, true);
            this.k4 = jp5Var;
            jp5Var.L = true;
            jp5Var.a = this;
            jp5Var.b = new pj3(this);
            getMediaDataController().A();
            getMessagesController().o3();
            getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
        }
        w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(yhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yhf.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        f12 f12Var = this.k4.c;
        if (f12Var != null) {
            f12Var.N();
        }
        jp5 jp5Var2 = this.k4;
        u9d u9dVar = b2.photo;
        jp5Var2.n((u9dVar == null || u9dVar.photo_big == null || (u9dVar instanceof w9d)) ? false : true, new ih3(this, (byte) 5), new kh3(this, b), 0);
    }

    public final void N5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        xi3 xi3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        xi3Var.setAlpha(f4 * f5);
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
                xi3 xi3Var2 = this.I0;
                xi3Var2.setClipTop((int) (pm.m - xi3Var2.getY()));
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
        ul8 ul8Var;
        mi3 mi3Var;
        uw9 uw9Var;
        tve tveVar;
        mj3 mj3Var = this.G0;
        if (mj3Var != null && (uw9Var = mj3Var.h0) != null && (tveVar = uw9Var.o0) != null) {
            int childCount = tveVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = tveVar.getChildAt(i);
                if (childAt instanceof sh5) {
                    sh5 sh5Var = (sh5) childAt;
                    md0 md0Var = sh5Var.c;
                    boolean D = pth.D(sh5Var.f);
                    int i2 = sh5Var.h;
                    if (D) {
                        w8d b2 = rd7.w1(i2).b2(Long.valueOf(sh5Var.f));
                        sh5Var.e = b2;
                        md0Var.p(b2);
                    } else {
                        md0Var.o(rd7.w1(i2).O0(Long.valueOf(-sh5Var.f)));
                        sh5Var.e = null;
                    }
                    sh5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                ck3[] ck3VarArr = this.i0;
                if (i3 >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i3];
                if (ck3Var != null && (mi3Var = ck3Var.n) != null) {
                    mi3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(eve.A8), true);
            this.actionBar.O(getThemedColor(eve.y8), false, true);
            this.actionBar.O(getThemedColor(eve.z8), true, true);
            this.actionBar.P(getThemedColor(eve.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(eve.ii);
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
        bl3 bl3Var = this.R1;
        if (bl3Var != null) {
            eve.G1(bl3Var.getBackground(), eve.v0(null, eve.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(eve.p8));
        }
        qi3 qi3Var = this.G1;
        if (qi3Var != null) {
            qi3Var.updateColors();
        }
        sj3 sj3Var = this.D0;
        if (sj3Var != null) {
            zm0 zm0Var = sj3Var.J0;
            if (zm0Var != null) {
                zm0Var.updateColors();
            }
            up0 up0Var = sj3Var.D0;
            if (up0Var != null) {
                up0Var.h();
            }
            sj3Var.invalidate();
        }
        gi4 gi4Var = this.f0;
        if (gi4Var != null) {
            gi4Var.updateColors();
        }
        mj3 mj3Var2 = this.G0;
        if (mj3Var2 != null && (ul8Var = mj3Var2.v0) != null) {
            ul8Var.c();
        }
        rrf rrfVar = this.e0;
        if (rrfVar != null) {
            rrfVar.updateColors();
        }
        vv9 vv9Var = this.d0;
        if (vv9Var != null) {
            vv9Var.updateColors();
        }
        if (this.O0 != null) {
            int p = im2.p(getThemedColor(eve.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        jq4 jq4Var = this.x0;
        if (jq4Var != null) {
            jq4Var.updateColors();
        }
        jq4 jq4Var2 = this.y0;
        if (jq4Var2 != null) {
            jq4Var2.updateColors();
        }
        int i4 = eve.X5;
        this.x4.a(getThemedColor(i4));
        gk3 gk3Var = this.O1;
        if (gk3Var != null) {
            gk3Var.updateColors();
        }
        fk3 fk3Var = this.P1;
        if (fk3Var != null) {
            fk3Var.setColor(eve.v0(null, i4, false));
        }
        oi3 oi3Var = this.M1;
        if (oi3Var != null) {
            oi3Var.updateColors();
        }
        oi3 oi3Var2 = this.K1;
        if (oi3Var2 != null) {
            oi3Var2.updateColors();
        }
        H5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        xi3 xi3Var = this.I0;
        if (xi3Var != null) {
            xi3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(eve.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        rj3 rj3Var = this.b0;
        if (rj3Var != null) {
            rj3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(j));
        if (!hif.w(b2)) {
            return false;
        }
        ArrayList m = rd7.w1(this.currentAccount).m4.m(-b2.id);
        return (m == null || m.isEmpty()) && rd7.w1(this.currentAccount).m4.f(-b2.id);
    }

    public final void O4() {
        if (this.U3) {
            yh5 yh5Var = this.t0;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            dz n = rd7.w1(this.currentAccount).S1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new u56(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                e9b D = e9b.D(getParentActivity(), this.currentAccount);
                D.y = new jj3(this);
                D.R(null);
                return;
            }
        }
        yh5 yh5Var2 = this.u0;
        if (yh5Var2 != null) {
            if (yh5Var2.c0) {
                return;
            } else {
                pm.F2(yh5Var2);
            }
        }
        SpannableStringBuilder S2 = pm.S2(md6.N0("StoriesPremiumHint2").replace('\n', ' '), eve.pj, 0, new uh3(this, (byte) 16), null);
        yh5 yh5Var3 = new yh5(getParentActivity(), 2);
        yh5Var3.s(8.0f);
        yh5Var3.d = 8000L;
        yh5Var3.j(true);
        yh5Var3.r(true);
        yh5Var3.h = pm.q.x - pm.M(148.0f);
        yh5Var3.v(S2);
        yh5Var3.p(1.0f, -40.0f);
        yh5Var3.i(getThemedColor(eve.oj));
        this.u0 = yh5Var3;
        yh5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, f2i.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.y();
    }

    public final void O5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        o3b C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        aj3 aj3Var = this.K3;
        if ((aj3Var != null && aj3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.D() || this.q2) {
            return;
        }
        e9b e9bVar = e9b.K2;
        int i = 0;
        if ((e9bVar != null && e9bVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                ofFloat.addUpdateListener(new uf0(this, (byte) 3));
                this.N.addListener(new ve2((Object) this, (byte) 12));
                this.N.setDuration(200L);
                this.N.setInterpolator(q33.f);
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
                ofFloat2.addUpdateListener(new kj3(this, f, z2, x3));
                this.M.addListener(new ej3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(q33.f);
                this.M.start();
                return;
            }
            this.O = z2;
            xi3 xi3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            xi3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -pm.M(81.0f);
                f5(-x3());
            } else {
                f5(0.0f);
            }
            while (true) {
                ck3[] ck3VarArr = this.i0;
                if (i >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i];
                if (ck3Var != null) {
                    ck3Var.a.requestLayout();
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
        pm.i3(new ih3(this, (byte) 7), 300L);
    }

    public final boolean P3(krb krbVar) {
        if (krbVar != null) {
            int i = this.i0[0].s;
            xc7 xc7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                xc7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (xc7Var == null) {
                return krbVar.pinned;
            }
            if (xc7Var.j.indexOfKey(krbVar.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(ck3 ck3Var, krb krbVar) {
        eub c1;
        if (ck3Var != null && krbVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(krbVar.id))) {
                if (S3(ck3Var)) {
                    return true;
                }
                xc7 z3 = z3(ck3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = rd7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = krbVar.id;
                        if (pth.B(j) && (c1 = rd7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        xc7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3);
        sj3 sj3Var = this.D0;
        if (z && sj3Var.getVisibility() == 0) {
            z2 = true;
        }
        sj3Var.m(z3, z2);
    }

    public final boolean Q2(ck3 ck3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !ck3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / pm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            yq yqVar = ck3Var.b;
            if (i2 < f) {
                yqVar.R(-i);
                return true;
            }
            yqVar.R(y3 - i);
            return true;
        }
        int M = pm.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        yq yqVar2 = ck3Var.b;
        if (i3 < i4) {
            yqVar2.R(-i3);
            return true;
        }
        yqVar2.R(M - i3);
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

    public final boolean Q4(ck3 ck3Var) {
        if (ck3Var == null) {
            return false;
        }
        if (S3(ck3Var)) {
            return true;
        }
        xc7 z3 = z3(ck3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = rd7.A5;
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
            int i5 = rd7.A5;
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
                mj3 mj3Var = this.G0;
                recyclerView = mj3Var != null ? mj3Var.e0 : null;
            } else {
                ck3[] ck3VarArr = this.i0;
                if (ck3VarArr != null) {
                    zj3 zj3Var = i6 < ck3VarArr.length ? ck3VarArr[i6].a : null;
                    if (zj3Var != null) {
                        r6 = ck3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = zj3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = rd7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof fg3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            fg3 fg3Var = (fg3) childAt;
                            int i9 = rd7.A5;
                            if ((i & i4) != 0) {
                                fg3Var.W(this.actionBar.D(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                fg3Var.Y(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (fg3Var.h0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && pm.S1()) {
                                    i2 = i6;
                                    fg3Var.setDialogSelected(fg3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    fg3Var.Y(arrayList.contains(Long.valueOf(fg3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof vhf)) {
                                    ((vhf) childAt).i(i);
                                } else if (childAt instanceof ww8) {
                                    ww8 ww8Var = (ww8) childAt;
                                    ww8Var.w(i);
                                    if (arrayList != null) {
                                        ww8Var.u(arrayList.contains(Long.valueOf(ww8Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof a89)) {
                                    a89 a89Var = (a89) childAt;
                                    childCount = a89Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = a89Var.getChildAt(i3);
                                        if (childAt2 instanceof sh5) {
                                            ((sh5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof vhf)) {
                        }
                        if (!this.X1) {
                            a89 a89Var2 = (a89) childAt;
                            childCount = a89Var2.getChildCount();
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
        if (!pth.y(j)) {
            if (!pth.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131745119, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                bfVar.X = md6.M0(2131743439, null);
            } else if (i3 != 0) {
                bfVar.X = md6.M0(2131746707, null);
            } else {
                bfVar.X = md6.M0(2131748746, null);
            }
            alertDialog$Builder.g(md6.M0(2131747363, null), null);
            showDialog(bfVar);
            return false;
        }
        long j2 = -j;
        jlb O0 = getMessagesController().O0(Long.valueOf(j2));
        if (!lc2.T(O0) || O0.megagroup) {
            return true;
        }
        if (!this.v2) {
            jlb O02 = rd7.w1(this.currentAccount).O0(Long.valueOf(j2));
            if ((lc2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = md6.M0(2131745119, null);
        bf bfVar2 = alertDialog$Builder2.a;
        bfVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            bfVar2.X = md6.M0(2131743440, null);
        } else if (i4 == 2) {
            bfVar2.X = md6.M0(2131746118, null);
        } else {
            bfVar2.X = md6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(md6.M0(2131747363, null), null);
        showDialog(bfVar2);
        return false;
    }

    public final boolean R3() {
        return this.H2 == null && this.s2 == null;
    }

    public final void R4(int i, long j, jlb jlbVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (jlbVar == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (lc2.r0(jlbVar)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (pm.S1()) {
            getNotificationCenter().k(jq7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final boolean R5(long j) {
        jlb O0;
        qi3 qi3Var;
        if ((this.X0 <= 1 && ((qi3Var = this.G1) == null || qi3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !pth.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || lc2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        sk.r0(this, md6.M0(2131744802, null), md6.M0(2131744794, null), null);
        return false;
    }

    public final void S2(boolean z) {
        xn2 xn2Var;
        nlb nlbVar;
        gk3 gk3Var = this.O1;
        if (gk3Var == null || (xn2Var = this.V1) == null || (nlbVar = this.f3) == null) {
            return;
        }
        gk3Var.j(xn2Var, (this.d3 == 0 || nlbVar.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(md6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(ck3 ck3Var) {
        return ck3Var != null && Q3(ck3Var.s);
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
        throw new UnsupportedOperationException("Method not decompiled: dk3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(ck3 ck3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = ck3Var.c.K0();
        int M0 = ck3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        sj3 sj3Var = this.D0;
        if (sj3Var != null && sj3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            z89 N = ck3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = ck3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList V0 = getMessagesController().V0();
            int i4 = ck3Var.h;
            if (i4 >= 0 && i4 < V0.size()) {
                int i5 = ((xc7) V0.get(ck3Var.h)).g;
                int i6 = rd7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, ck3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, ck3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = ck3Var.s) == 7 || i == 8 || S3(ck3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = ck3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            pm.h3(new Runnable() { // from class: xh3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    dk3 dk3Var = dk3.this;
                                    if (z3) {
                                        rd7 messagesController = dk3Var.getMessagesController();
                                        int i7 = dk3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.g3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        dk3Var.getMessagesController().g3(1, -1, 100, z8, null);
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
                            i2 = ck3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            pm.h3(new Runnable() { // from class: xh3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    dk3 dk3Var = dk3.this;
                                    if (z3) {
                                        rd7 messagesController = dk3Var.getMessagesController();
                                        int i7 = dk3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        dk3Var.getMessagesController().g3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = ck3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    pm.h3(new Runnable() { // from class: xh3
                        @Override // java.lang.Runnable
                        public final void run() {
                            dk3 dk3Var = dk3.this;
                            if (z3) {
                                rd7 messagesController = dk3Var.getMessagesController();
                                int i7 = dk3Var.b3;
                                boolean z92 = z4;
                                messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                dk3Var.getMessagesController().g3(1, -1, 100, z822, null);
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
        i2 = ck3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        pm.h3(new Runnable() { // from class: xh3
            @Override // java.lang.Runnable
            public final void run() {
                dk3 dk3Var = dk3.this;
                if (z3) {
                    rd7 messagesController = dk3Var.getMessagesController();
                    int i7 = dk3Var.b3;
                    boolean z92 = z4;
                    messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    dk3Var.getMessagesController().g3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        e31 e31Var = new e31(getParentActivity(), this.resourceProvider);
        e31Var.h(R.raw.email_check_inbox, new String[0]);
        e31Var.b.setText(md6.M0(2131742058, null));
        w31.g(this, e31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, xc7 xc7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean P3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (xc7Var != null) {
            int i5 = xc7Var.j.get(j, TLObject.FLAG_31);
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
                    if (((krb) this.W1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (xc7Var != null) {
            LongSparseIntArray longSparseIntArray = xc7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(xc7Var);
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
                    if (((krb) v3.get(i8)).id == j) {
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
                arrayList.add(i6, (krb) arrayList.remove(i2));
                this.i0[0].y.D();
                this.i0[0].b(true);
                ck3 ck3Var = this.i0[0];
                ji3 ji3Var = ck3Var.c;
                if (ck3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                ji3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                pm.i3(new ih3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        zef G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof w8d) {
            int i2 = this.currentAccount;
            long j = ((w8d) obj).id;
            e l0 = ws0.l0(i2, j);
            if (l0 == null) {
                l0 = ProfileActivity.m3(j);
            }
            presentFragment(l0);
            return;
        }
        if (obj instanceof n57) {
            n57 n57Var = (n57) obj;
            Bundle bundle = new Bundle();
            long E0 = n57.E0(n57Var.k);
            a9c a9cVar = n57Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", n57.E0(a9cVar));
            } else {
                bundle.putLong("chat_id", -n57.E0(a9cVar));
            }
            bundle.putInt("message_id", n57Var.j1());
            ku1 ku1Var = new ku1(bundle);
            J3(ku1Var, n57Var);
            presentFragment(ku1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(eve.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / jq7.J2));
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
            ck3[] ck3VarArr = this.i0;
            if (i >= ck3VarArr.length) {
                return;
            }
            ck3 ck3Var = ck3VarArr[i];
            if (ck3Var != null) {
                zj3 zj3Var = ck3Var.a;
                zj3Var.setPadding(0, zj3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        pw9 pw9Var = this.G0.u0;
        if (i < pw9Var.d0 || i >= pw9Var.e0) {
            obj = Boolean.FALSE;
        } else {
            zef G = pw9Var.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof w8d) {
            w8d w8dVar = (w8d) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = md6.M0(2131754133, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.a0(null, null, 2131754132, "\"" + hif.r(w8dVar) + "\"");
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.j(md6.M0(2131745852, null), new i72((Object) this, (Object) w8dVar, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        ck3[] ck3VarArr = this.i0;
        if (ck3VarArr != null && !this.X1) {
            for (ck3 ck3Var : ck3VarArr) {
                if (ck3Var.getVisibility() == 0) {
                    if (z) {
                        hi3 hi3Var = ck3Var.y;
                        hi3Var.D();
                        hi3Var.A = true;
                    }
                    ck3Var.b(z);
                    T2(ck3Var);
                }
            }
        }
        sj3 sj3Var = this.D0;
        if (sj3Var == null || sj3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        r92 r92Var = this.D1;
        if (r92Var != null) {
            r92Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + pm.M(9.0f) + pm.M(7.0f));
        }
    }

    public final void W3(ck3 ck3Var, View view, int i) {
        int i2;
        if (view instanceof u85) {
            return;
        }
        boolean z = view instanceof fg3;
        if (z) {
            fg3 fg3Var = (fg3) view;
            if (fg3Var.r2) {
                r5(fg3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, ck3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof wre)) {
            ck3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = sr2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            ue5 ue5Var = new ue5(m);
            ue5Var.a0 = new ki3(this);
            presentFragment(ue5Var);
            return;
        }
        if ((view instanceof bl3) && ((i2 = ck3Var.s) == 7 || i2 == 8)) {
            mk3 mk3Var = (mk3) ck3Var.d.Q.get(0);
            xhd xhdVar = (mk3Var == null || mk3Var.a != 17) ? null : mk3Var.i;
            if (xhdVar != null) {
                xc7 xc7Var = getMessagesController().Q[ck3Var.s - 7];
                if (xc7Var != null) {
                    int i5 = xc7Var.a;
                    bo4 bo4Var = new bo4(this, false);
                    bo4Var.S1 = -1;
                    bo4Var.W1 = "";
                    bo4Var.X1 = new ArrayList();
                    bo4Var.Z1 = "";
                    bo4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    bo4Var.c2 = arrayList;
                    bo4Var.t2 = -1;
                    bo4Var.w2 = -5;
                    bo4Var.S1 = i5;
                    bo4Var.U1 = xhdVar;
                    arrayList.clear();
                    bo4Var.a2 = xhdVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((xc7) arrayList2.get(i4)).a == i5) {
                                bo4Var.W1 = ((xc7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    bo4Var.W0();
                    showDialog(bo4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((fg3) view).c2;
            pm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, ck3Var.d);
    }

    public final void W4(ck3 ck3Var) {
        int i;
        if (ck3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ck3Var.d.w;
        if (ck3Var.s == 0 && F3() && ck3Var.a.getChildCount() == 0 && ck3Var.w == 2) {
            ((h66) ck3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        ck3Var.d.getClass();
        ck3Var.d.Q();
        int b = ck3Var.d.b();
        if (b == 1 && i2 == 1 && ck3Var.d.d(0) == 5) {
            ck3Var.b(true);
        } else {
            ck3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                ck3Var.H.b(i2);
            }
        }
        try {
            ck3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? ck3Var.x : null);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        T2(ck3Var);
    }

    public final void X2() {
        ck3 ck3Var;
        float w3 = w3(true);
        sj3 sj3Var = this.D0;
        if (sj3Var != null) {
            boolean z = sj3Var.getAlpha() != w3;
            float V1 = pm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (ck3Var = this.i0[0]) != null) {
                ck3Var.a.requestLayout();
            }
        }
        y5();
    }

    public final void X3() {
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (rd7.w1(this.currentAccount).B2()) {
                kzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(sr2.m("destroyAfterSelect", true)));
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
                arrayList2.add(gg7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.H2.s(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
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
        animatorSet.setInterpolator(q33.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = pm.V1(0.2f, 1.0f, f);
        si3 si3Var = this.H1;
        if (si3Var != null) {
            si3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        r92 r92Var = this.D1;
        if (r92Var != null) {
            r92Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        rd7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        ug4 ug4Var;
        sj3 sj3Var = this.D0;
        if (sj3Var == null) {
            C5(true, true);
            sj3Var = this.D0;
            if (sj3Var == null) {
                return;
            }
        }
        int tabsCount = sj3Var.getTabsCount() - 1;
        ArrayList V0 = getMessagesController().V0();
        int i2 = 0;
        while (true) {
            if (i2 >= V0.size()) {
                break;
            }
            if (((xc7) V0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        sj3 sj3Var2 = this.D0;
        if (tabsCount < 0) {
            sj3Var2.getClass();
        } else if (tabsCount < sj3Var2.getTabsCount()) {
            ug4Var = (ug4) sj3Var2.h.get(tabsCount);
            if (ug4Var != null) {
                sj3 sj3Var3 = this.D0;
                ArrayList arrayList = sj3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                sj3Var3.i((ug4) b50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            ck3[] ck3VarArr = this.i0;
            if (ck3VarArr == null || ck3VarArr.length <= 0 || ck3VarArr[0].h != ug4Var.a) {
                this.D0.i(ug4Var, tabsCount);
                return;
            }
            return;
        }
        ug4Var = null;
        if (ug4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        jq4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(bf[] bfVarArr) {
        noh.e(bfVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        aj3 aj3Var = this.K3;
        if (aj3Var == null || !aj3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -pm.M(81.0f);
            ck3[] ck3VarArr = this.i0;
            if (!z) {
                ck3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                ox6 ox6Var = ck3VarArr[0].r;
                ox6Var.b = 1;
                ox6Var.g(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        jq4.d(this.k0, dja.B(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(bf bfVar, TLObject tLObject, w8d w8dVar, jlb jlbVar, long j, bvb bvbVar, t7e t7eVar) {
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (tLObject == null) {
            sk.c0(this.currentAccount, bvbVar, this, t7eVar, new Object[0]);
            getNotificationCenter().k(jq7.x1, Long.valueOf(j), t7eVar, bvbVar);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((cmd) tLObject).confirm_text;
        uu uuVar = new uu((Object) this, j, (byte) 13);
        Pattern pattern = sk.a;
        if (getParentActivity() != null) {
            if (jlbVar == null && w8dVar == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = yhf.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            fwe.X(textView, eve.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((md6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            md0 md0Var = new md0((ave) null);
            md0Var.s(pm.M(12.0f));
            vf0 vf0Var = new vf0(parentActivity);
            vf0Var.setRoundRadius(pm.M(20.0f));
            frameLayout.addView(vf0Var, f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            vd4.x(textView2, eve.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((md6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(md6.M0(2131748887, null));
            boolean z = md6.a0;
            frameLayout.addView(textView2, f2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (w8dVar == null) {
                md0Var.o(jlbVar);
                vf0Var.h(jlbVar, md0Var);
            } else if (hif.B(w8dVar)) {
                md0Var.p = 0.8f;
                md0Var.f(12);
                vf0Var.m(null, null, md0Var, w8dVar);
            } else if (w8dVar.id == e2) {
                md0Var.p = 0.8f;
                md0Var.f(1);
                vf0Var.m(null, null, md0Var, w8dVar);
            } else {
                md0Var.p = 1.0f;
                md0Var.p(w8dVar);
                vf0Var.h(w8dVar, md0Var);
            }
            textView.setText(pm.X2(str));
            alertDialog$Builder.j(md6.M0(2131748907, null), new l0(uuVar, (byte) 14));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        u5(true, false, true, false);
        gw9 gw9Var = this.c0;
        if (gw9Var != null) {
            gw9Var.b(true);
        }
        rj3 rj3Var = this.b0;
        if (rj3Var != null) {
            rj3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.Rk));
        hashSet.add(Integer.valueOf(eve.Qk));
        hashSet.add(Integer.valueOf(eve.Vk));
        hashSet.add(Integer.valueOf(eve.Uk));
        hashSet.add(Integer.valueOf(eve.Tk));
        hashSet.add(Integer.valueOf(eve.Sk));
        hashSet.add(Integer.valueOf(eve.Li));
        hashSet.add(Integer.valueOf(eve.a8));
        hashSet.add(Integer.valueOf(eve.He));
        hashSet.add(Integer.valueOf(eve.Bj));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.Ge));
        hashSet.add(Integer.valueOf(eve.Fe));
        hashSet.add(Integer.valueOf(eve.Ee));
        hashSet.add(Integer.valueOf(eve.De));
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.pj));
        hashSet.add(Integer.valueOf(eve.N8));
        hashSet.add(Integer.valueOf(eve.Z8));
        hashSet.add(Integer.valueOf(eve.Q8));
        hashSet.add(Integer.valueOf(eve.P8));
        hashSet.add(Integer.valueOf(eve.O8));
        hashSet.add(Integer.valueOf(eve.M9));
        hashSet.add(Integer.valueOf(eve.L9));
        hashSet.add(Integer.valueOf(eve.a9));
        hashSet.add(Integer.valueOf(eve.g9));
        hashSet.add(Integer.valueOf(eve.Rl));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.Y8));
        hashSet.add(Integer.valueOf(eve.X8));
        hashSet.add(Integer.valueOf(eve.W8));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.G7));
        hashSet.add(Integer.valueOf(eve.H7));
        hashSet.add(Integer.valueOf(eve.b9));
        hashSet.add(Integer.valueOf(eve.h9));
        hashSet.add(Integer.valueOf(eve.f9));
        hashSet.add(Integer.valueOf(eve.S8));
        hashSet.add(Integer.valueOf(eve.i9));
        hashSet.add(Integer.valueOf(eve.d9));
        hashSet.add(Integer.valueOf(eve.e9));
        hashSet.add(Integer.valueOf(eve.F7));
        hashSet.add(Integer.valueOf(eve.V7));
        hashSet.add(Integer.valueOf(eve.U7));
        hashSet.add(Integer.valueOf(eve.T7));
        hashSet.add(Integer.valueOf(eve.S7));
        hashSet.add(Integer.valueOf(eve.R7));
        hashSet.add(Integer.valueOf(eve.Q7));
        hashSet.add(Integer.valueOf(eve.P7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.E7));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.j6));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.e7));
        hashSet.add(Integer.valueOf(eve.ik));
        hashSet.add(Integer.valueOf(eve.T5));
        hashSet.add(Integer.valueOf(eve.v9));
        hashSet.add(Integer.valueOf(eve.t9));
        hashSet.add(Integer.valueOf(eve.u9));
        hashSet.add(Integer.valueOf(eve.s9));
        hashSet.add(Integer.valueOf(eve.r9));
        hashSet.add(Integer.valueOf(eve.q9));
        hashSet.add(Integer.valueOf(eve.p9));
        hashSet.add(Integer.valueOf(eve.o9));
        hashSet.add(Integer.valueOf(eve.n9));
        hashSet.add(Integer.valueOf(eve.m9));
        hashSet.add(Integer.valueOf(eve.l9));
        hashSet.add(Integer.valueOf(eve.k9));
        hashSet.add(Integer.valueOf(eve.j9));
        hashSet.add(Integer.valueOf(eve.c9));
        hashSet.add(Integer.valueOf(eve.T8));
        hashSet.add(Integer.valueOf(eve.R8));
        hashSet.add(Integer.valueOf(eve.V8));
        hashSet.add(Integer.valueOf(eve.U8));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.O9));
        hashSet.add(Integer.valueOf(eve.N9));
        hashSet.add(Integer.valueOf(eve.qi));
        hashSet.add(Integer.valueOf(eve.C5));
        hashSet.add(Integer.valueOf(eve.y8));
        hashSet.add(Integer.valueOf(eve.A8));
    }

    public final void b3() {
        jq4.d(this.j0, dja.B(yda.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        for (ck3 ck3Var : this.i0) {
            zj3 zj3Var = ck3Var.a;
            for (int i = 0; i < zj3Var.getChildCount(); i++) {
                View childAt = zj3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= ck3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e, cl6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        aj3 aj3Var;
        wb wbVar;
        sj3 sj3Var;
        if (!this.v3 && (((aj3Var = this.K3) == null || !aj3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((sj3Var = this.D0) == null || !sj3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                sj3 sj3Var2 = this.D0;
                boolean z2 = sj3Var2 == null || sj3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                sj3 sj3Var3 = this.D0;
                boolean z3 = sj3Var3 == null || sj3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                yda.m(this.currentAccount);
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
        jq4.d(this.n0, dja.B(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        xi3 xi3Var = this.I0;
        if (xi3Var != null) {
            xi3Var.invalidate();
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
        ck3 ck3Var = this.i0[0];
        ck3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = ck3Var.a.g0();
        ck3[] ck3VarArr = this.i0;
        if (g0) {
            ck3VarArr[0].a.post(new ih3(this, b));
        } else {
            ck3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        sj3 sj3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (sj3Var = this.D0) == null || sj3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        mj3 mj3Var = this.G0;
        if (mj3Var == null) {
            return true;
        }
        mj3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        s30 s30Var = new s30(this, context, this.resourceProvider, (byte) 1);
        s30Var.setAllowOverlayTitle(true);
        s30Var.K0 = true;
        if (s30Var.J0 == null) {
            c6 c6Var = new c6(s30Var.getContext(), (byte) 0);
            s30Var.J0 = c6Var;
            s30Var.addView(c6Var);
        }
        fwe.l(s30Var, 3, eve.n8, getResourceProvider());
        fwe.a(s30Var, eve.t8, getResourceProvider(), true);
        fwe.l(s30Var, 1, eve.p8, getResourceProvider());
        fwe.b(s30Var, eve.s8, getResourceProvider(), true);
        if (s30Var.D1 == null) {
            d6 d6Var = new d6(s30Var, s30Var.getContext(), s30Var.N0, s30Var.S0);
            s30Var.D1 = d6Var;
            d6Var.setClipChildren(false);
            s30Var.addView(s30Var.D1);
        }
        s30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(pm.M(4.0f));
        s30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-pm.M(3.0f));
        if (!this.inPreviewMode && (!pm.S1() || this.b3 == 0 || N3())) {
            return s30Var;
        }
        s30Var.setOccupyStatusBar(false);
        return s30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bcf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c22  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c8a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cc7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d79  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0dd6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e1a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0d93  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c53  */
    /* JADX WARN: Type inference failed for: r0v181, types: [a89, zj3] */
    /* JADX WARN: Type inference failed for: r0v28, types: [r92] */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r3v281, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r5v66, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARN: Type inference failed for: r8v11, types: [bn0] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        float f2;
        float f3;
        int i;
        ku1 ku1Var;
        sj3 sj3Var;
        rj3 rj3Var;
        rj3 rj3Var2;
        gk3 gk3Var;
        xj3 xj3Var;
        int i2;
        u9d u9dVar;
        ?? r5;
        Context context2 = context;
        byte b = 0;
        this.o2 = false;
        this.p2 = false;
        this.Z = false;
        this.a1 = null;
        this.D0 = null;
        ArrayList arrayList = this.N2;
        arrayList.clear();
        this.q3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        pm.h3(new wg1(context2, b2));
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
        a.setOnClickListener(new nh3(this, b));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i3 = eve.n8;
            int themedColor = getThemedColor(i3);
            int i4 = eve.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i4));
            this.q0 = t7Var;
            t7Var.setText(md6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                fwe.X(this.q0.getTextView(), i4, getResourceProvider());
            }
            t7 t7Var2 = this.q0;
            fwe.R(t7Var2, t7Var2.getBackground(), null, fwe.M(i3), getResourceProvider());
            this.actionBar.addView(this.q0, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new nh3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new sy8(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.s0 = c8Var;
            c8Var.setItemHeight(56);
            this.s0.k(md6.L0(2131748211), 0, this.r0);
            this.s0.setContentDescription(md6.L0(2131746132));
            t7 a2 = y.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(md6.L0(2131754808));
            ?? c = y.c(3, new ColorDrawable(0));
            this.k0 = c;
            fr3 fr3Var = new fr3(context2, this.currentAccount);
            this.l0 = fr3Var;
            c.addView(fr3Var);
            this.k0.setContentDescription(md6.L0(2131751266));
            this.k0.setVisibility(8);
            G5(false, false);
        }
        rj3 rj3Var3 = new rj3(context2, this.resourceProvider, b);
        this.b0 = rj3Var3;
        rj3Var3.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            t7 a3 = y.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            pm.F2(a3);
            this.p0.setOnClickListener(new nh3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new uh3(this, b6));
        this.b0.r.setOnFocusChangeListener(new xt0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        gw9 gw9Var = new gw9(r3, new m30(this, b7));
        this.c0 = gw9Var;
        r3.addTextChangedListener(gw9Var);
        this.b0.setSearchFiltersListener(new lj3(this));
        this.c0.a();
        if (this.W0 == 0) {
            t7 a4 = y.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(md6.L0(2131754834));
            this.o0.setOnClickListener(new nh3(this, (byte) 9));
            this.o0.setOnLongClickListener(new th3(this, b5));
        }
        this.n0.setSearchFieldHint(md6.L0(2131745365));
        this.n0.setContentDescription(md6.L0(2131745365));
        byte b8 = 14;
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i5 = this.W0;
            if (i5 == 16) {
                this.actionBar.setTitle(md6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(md6.L0(2131745781));
            } else if (this.S0) {
                this.actionBar.setTitle(md6.L0(2131745960));
            } else if (i5 == 3 && this.k2 == null) {
                this.actionBar.setTitle(md6.L0(2131750493));
            } else if (i5 == 10) {
                this.actionBar.setTitle(md6.L0(2131745191));
            } else if (i5 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(md6.L0(2131752048));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(md6.L0(2131745192));
                        } else {
                            this.actionBar.setTitle(md6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(md6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(md6.L0(2131752060));
                }
            } else {
                erc ercVar = this.K;
                if (ercVar instanceof irc) {
                    Boolean bool = ((irc) ercVar).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(md6.L0(2131752060));
                        } else {
                            aVar.setTitle(md6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(md6.L0(2131752033));
                    }
                } else {
                    boolean z4 = ercVar instanceof frc;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(md6.L0(2131752058));
                    } else if (ercVar instanceof grc) {
                        aVar2.setTitle(md6.L0(2131752048));
                    } else {
                        aVar2.setTitle(md6.L0(2131745192));
                    }
                }
            }
            fwe.h(eve.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r32 = this.actionBar;
                ye0 ye0Var = new ye0(false);
                this.j1 = ye0Var;
                r32.setBackButtonDrawable(ye0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(md6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(pth.l(this.e3));
                this.actionBar.setAdditionalTextLeft(pm.M(28.0f));
                this.h3 = new md0(this.e3);
                vf0 vf0Var = new vf0(getContext());
                this.g3 = vf0Var;
                vf0Var.setRoundRadius(pm.M(11.0f));
                this.g3.h(this.e3, this.h3);
                this.actionBar.addView(this.g3, f2i.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                cn cnVar = new cn(pm.M(26.0f), null);
                this.I3 = cnVar;
                cnVar.a = true;
                Drawable e = b50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, pm.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + pm.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(eve.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.R(spannableStringBuilder, this.I3);
                L5(yhf.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new uh3(this, (byte) 6));
        int i6 = this.W0;
        if (((i6 == 0 && !this.q2) || i6 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            sj3 sj3Var2 = new sj3(this, context2, this.resourceProvider);
            this.D0 = sj3Var2;
            sj3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new nf3((Object) this, (Object) context2, (byte) 2));
        }
        int i7 = 17;
        if (this.w2 && yhf.c() > 1) {
            this.I1 = y.f(11, 0, pm.M(56.0f));
            md0 md0Var = new md0();
            md0Var.s(pm.M(12.0f));
            vf0 vf0Var2 = new vf0(context2);
            vf0Var2.setRoundRadius(pm.M(18.0f));
            this.I1.addView(vf0Var2, f2i.e(36, 36, 17));
            this.I1.setOnClickListener(new nh3(this, b7));
            this.I1.setOnLongClickListener(new th3(this, (byte) 2));
            w8d f4 = getUserConfig().f();
            md0Var.p(f4);
            ImageReceiver imageReceiver = vf0Var2.getImageReceiver();
            int i8 = this.currentAccount;
            imageReceiver.d = i8;
            vf0Var2.k(vo5.m(i8, 1, f4), "50_50", vo5.n(f4), "50_50", (f4 == null || (u9dVar = f4.photo) == null || (r5 = u9dVar.strippedBitmap) == null) ? md0Var : r5, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, b8));
        wj3 wj3Var = new wj3(this, context2);
        this.fragmentView = wj3Var;
        this.C4 = new ai3(this, wj3Var, new PointF(), b);
        int i9 = (this.b3 == 0 && this.d3 == 0 && (((i2 = this.W0) == 0 && !this.q2) || i2 == 3)) ? 2 : 1;
        this.i0 = new ck3[i9];
        int i10 = 0;
        while (i10 < i9) {
            ck3 ck3Var = new ck3(this, context2);
            wj3Var.addView(ck3Var, f2i.c(-1.0f, -1));
            ck3Var.s = this.W0;
            this.i0[i10] = ck3Var;
            fl4 fl4Var = new fl4(context2);
            ck3Var.x = fl4Var;
            fl4Var.setViewType(7);
            ck3Var.x.setVisibility(8);
            ck3Var.addView(ck3Var.x, f2i.e(-2, -2, i7));
            zj3 zj3Var = new zj3(this, context2, ck3Var);
            ck3Var.a = zj3Var;
            this.glassEngine.b(zj3Var);
            zj3 zj3Var2 = ck3Var.a;
            ck3Var.b = new yq(zj3Var2, b8);
            zj3Var2.setAllowStopHeaveOperations(true);
            ck3Var.a.setAccessibilityEnabled(false);
            ck3Var.a.x1(0, true);
            ck3Var.a.setClipToPadding(false);
            ck3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                fwe.h(eve.U6, getResourceProvider(), ck3Var.a);
            }
            ck3Var.y = new hi3(ck3Var.a, ck3Var);
            ck3Var.a.setVerticalScrollBarEnabled(true);
            ck3Var.a.setInstantClick(true);
            ji3 ji3Var = new ji3(this, ck3Var);
            ck3Var.c = ji3Var;
            ji3Var.i1(1);
            ck3Var.a.setLayoutManager(ck3Var.c);
            ck3Var.a.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
            ck3Var.addView(ck3Var.a, f2i.c(-1.0f, -1));
            ck3Var.a.setOnItemClickListener(new i72((Object) this, (Object) ck3Var, (byte) 27));
            ck3Var.a.setOnItemLongClickListener(new nf3(this, ck3Var, b2));
            ck3Var.f = new bk3(this, ck3Var);
            ck3Var.H = new f79(ck3Var.a, false);
            zv5 zv5Var = new zv5(ck3Var.f);
            ck3Var.e = zv5Var;
            zv5Var.h(ck3Var.a);
            ck3Var.a.setOnScrollListener(new li3(this, ck3Var));
            ck3Var.w = yda.m1 ? (byte) 2 : (byte) 0;
            if (ck3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                ck3Var.n = new mi3(md6.L0(2131754715), md6.L0(2131754717), ck3Var);
                boolean F3 = F3();
                mi3 mi3Var = ck3Var.n;
                if (F3) {
                    mi3Var.g();
                } else {
                    mi3Var.b();
                }
                ck3Var.n.X = ck3Var.w != 0;
            }
            wj3 wj3Var2 = wj3Var;
            int i11 = i10;
            int i12 = i9;
            ni3 ni3Var = new ni3(this, this, context, ck3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, ck3Var);
            context2 = context;
            ck3Var.d = ni3Var;
            ni3Var.O = ck3Var.a;
            ni3Var.U = this.y2;
            if (ck3Var.s == 3) {
                ni3Var.n = getMessagesController().p5() && (xj3Var = this.H2) != null && xj3Var.I();
            }
            if (pm.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    ck3Var.d.s = j;
                }
            }
            ni3 ni3Var2 = ck3Var.d;
            ni3Var2.P = ck3Var.n;
            ck3Var.a.setAdapter(ni3Var2);
            ck3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? ck3Var.x : null);
            ox6 ox6Var = new ox6(ck3Var.a, ck3Var.c);
            ck3Var.r = ox6Var;
            ox6Var.c = true;
            ox6Var.e = true;
            ox6Var.i = new oh3(this, (byte) 12);
            if (i11 != 0) {
                this.i0[i11].setVisibility(8);
            }
            i10 = i11 + 1;
            wj3Var = wj3Var2;
            b5 = 3;
            i9 = i12;
            b8 = 14;
            i7 = 17;
        }
        wj3 wj3Var3 = wj3Var;
        byte b9 = b5;
        fk3 fk3Var = new fk3(context2);
        this.P1 = fk3Var;
        int i13 = eve.X5;
        fk3Var.setColor(eve.t0(i13));
        wj3Var3.addView(this.P1, f2i.e(-1, 100, 48));
        this.F0 = wj3Var3.getChildCount();
        vv9 vv9Var = new vv9((Activity) getContext());
        this.d0 = vv9Var;
        wj3Var3.addView(vv9Var, f2i.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        vv9 vv9Var2 = this.d0;
        en0 o = n3h.o(this.resourceProvider);
        ?? r8 = this.A4;
        zm0 b10 = r8.b(vv9Var2, o);
        qm8.s(b10, pm.M(18.0f), 6.666f);
        this.d0.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
        this.d0.setBlurredBackground(b10);
        gi4 gi4Var = new gi4(getParentActivity(), null);
        this.f0 = gi4Var;
        gi4Var.setPadding(0, pm.M(3.0f), 0, pm.M(3.0f));
        gi4 gi4Var2 = this.f0;
        gi4Var2.l3 = false;
        gi4Var2.setOnItemClickListener(new ph3(this, b2));
        this.d0.addView(this.f0, f2i.e(-1, -1, 48));
        jq4 jq4Var = new jq4(this.resourceProvider, context2, true);
        this.y0 = jq4Var;
        jq4Var.setContentDescription(md6.L0(2131743919));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new nh3(this, (byte) 19));
        wj3Var3.addView(this.y0, jq4.c());
        jq4 jq4Var2 = new jq4(context2, this.resourceProvider);
        this.x0 = jq4Var2;
        wj3Var3.addView(jq4Var2, jq4.b());
        this.x0.setOnClickListener(new nh3(this, (byte) 28));
        byte b11 = 13;
        if (!N3() && this.W0 == 0 && rd7.w1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            yh5 yh5Var = new yh5(context2, 2);
            yh5Var.s(8.0f);
            f = 8.0f;
            yh5Var.d = 8000L;
            yh5Var.j(true);
            yh5Var.h = pm.M(165.0f);
            yh5Var.r(true);
            yh5Var.v(pm.L2(md6.L0(2131744095), e9b.l(context2), "%s"));
            yh5Var.p(1.0f, -40.0f);
            yh5Var.i(getThemedColor(eve.oj));
            yh5Var.u0 = new uh3(this, b11);
            this.t0 = yh5Var;
            wj3Var3.addView(yh5Var, f2i.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        M5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            f2 = 72.0f;
            if (this.W0 == b9 || l3()) {
                r92 r92Var = new r92(context2);
                this.D1 = r92Var;
                r92Var.setClipChildren(false);
                ?? r0 = this.D1;
                vbg vbgVar = this.w;
                r0.setWindowInsetsProvider(vbgVar);
                r92 r92Var2 = this.D1;
                r92Var2.setInputIslandBubbleDrawable(r8.b(r92Var2, n3h.o(this.resourceProvider)));
                r92 r92Var3 = this.D1;
                r92Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(r92Var3, n3h.o(this.resourceProvider)));
                in0 in0Var = new in0(this.B4.b(this.D1, null));
                if (!yda.f() || a3i.e(262144)) {
                    in0Var.b(pm.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(in0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                qi3 qi3Var = this.G1;
                if (qi3Var != null) {
                    qi3Var.n1();
                }
                qi3 qi3Var2 = new qi3(this, getParentActivity(), wj3Var3);
                this.G1 = qi3Var2;
                qi3Var2.setInAppInsetsController(vbgVar);
                this.G1.l6 = false;
                wj3Var3.setClipChildren(false);
                wj3Var3.setClipToPadding(false);
                qi3 qi3Var3 = this.G1;
                qi3Var3.getClass();
                qi3Var3.a3 = !pm.E && ((ku1Var = qi3Var3.H3) == null || !ku1Var.isInBubbleMode());
                this.G1.N1(false, false, false);
                this.G1.Y1(true, false);
                this.G1.r2.setPadding(0, pm.M(1.0f), pm.M(20.0f), 0);
                f3 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, f2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                i = -1;
                wj3Var3.addView(this.D1.getFadeView(), f2i.c(-1.0f, -1));
                wj3Var3.addView(this.D1, f2i.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new ri3(this));
                si3 si3Var = new si3(this, context2, this.resourceProvider);
                this.H1 = si3Var;
                int M = pm.M(52.0f);
                int M2 = pm.M(38.0f);
                si3Var.O = M;
                si3Var.P = M2;
                si3 si3Var2 = this.H1;
                float M3 = pm.M(7.0f);
                float M4 = pm.M(f);
                si3Var2.S = M3;
                si3Var2.T = M4;
                si3 si3Var3 = this.H1;
                si3Var3.w0 = true;
                wj3Var3.addView(si3Var3, f2i.e(jq7.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i13));
                this.H1.setOnClickListener(new nh3(this, (byte) 4));
                this.H1.setOnLongClickListener(new th3(this, b));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                s98.n(this.J1, pm.M(12.0f));
                sj3Var = this.D0;
                if (sj3Var != null) {
                    zm0 b12 = r8.b(sj3Var, n3h.s(this.resourceProvider));
                    qm8.s(b12, pm.M(18.0f), 6.666f);
                    this.D0.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
                    this.D0.setBlurredBackground(b12);
                    this.D0.l(new uh3(this, (byte) 2), new uh3(this, (byte) 4));
                    wj3Var3.addView(this.D0, f2i.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                rj3Var = this.b0;
                if (rj3Var != null) {
                    rj3Var.setupBlurredBackground(r8.b(rj3Var, n3h.o(this.resourceProvider)));
                }
                xi3 xi3Var = new xi3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = xi3Var;
                xi3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? pm.M(68.0f) : pm.O(16.66f));
                xi3 xi3Var2 = this.I0;
                xi3Var2.p0 = false;
                xi3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == b9) {
                    rd7.w1(this.currentAccount).M1();
                }
                wj3Var3.addView(this.actionBar, f2i.c(-2.0f, i));
                if (!this.q2) {
                    no noVar = new no(context2);
                    this.J3 = noVar;
                    wj3Var3.addView(noVar, f2i.e(20, 20, 51));
                }
                rj3Var2 = this.b0;
                if (rj3Var2 != null) {
                    wj3Var3.addView(rj3Var2, f2i.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = wj3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(pm.M(4.0f));
                    fwe.d(this.actionBar, eve.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i13));
                    fwe.b(this.actionBar, eve.I8, getResourceProvider(), false);
                    fwe.a(this.actionBar, eve.H8, getResourceProvider(), false);
                    this.actionBar.Q(getThemedColor(eve.K8), false);
                    this.actionBar.Q(getThemedColor(eve.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    wb wbVar = new wb((byte) 13, context2, this);
                    this.O0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(im2.p(getThemedColor(i13), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new nh3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    wj3Var3.addView(this.O0, f2i.c(-1.0f, i));
                }
                this.k1.setColor(getThemedColor(i13));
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
                    rj3 rj3Var4 = this.b0;
                    if (rj3Var4 != null) {
                        rj3Var4.setTranslationY(B3() + (-pm.M(36.0f)));
                    }
                } else {
                    t5(false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                wj3 wj3Var4 = (wj3) this.fragmentView;
                Objects.requireNonNull(wj3Var4);
                aVar3.setDrawBlurBackground(new ql2(wj3Var4, (byte) 26));
                this.K3 = new aj3(this, context2, wj3Var3, context2);
                C5(true, false);
                this.K3.setOpenProgress(f3);
                wj3Var3.addView(this.I0, f2i.c(81.0f, i));
                wj3Var3.addView(this.K3, f2i.c(-1.0f, i));
                this.J0 = new ek3(context2);
                gk3Var = this.O1;
                if (gk3Var != null) {
                    wj3Var3.addView(gk3Var, f2i.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != b9 && lc2.c(this.e3)) {
                    jm2 jm2Var = new jm2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) md6.L0(2131751912));
                    spannableStringBuilder2.setSpan(jm2Var, 0, 1, 33);
                    e61 e61Var = new e61(context2, this.resourceProvider);
                    this.z0 = e61Var;
                    e61Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new sf3(this, new bf[1], (byte) 2));
                    xy1 xy1Var = new xy1(getContext());
                    this.A0 = xy1Var;
                    xy1Var.setupColorKey(eve.U6);
                    this.A0.setFadeZoneBottom(pm.M(f2) + pm.n);
                    this.A0.setFadeHeightBottom(pm.M(24.0f));
                    wj3Var3.addView(this.A0, f2i.g());
                    wj3Var3.addView(this.z0, f2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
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
                this.glassEngine.a = new oh3(this, (byte) 6);
                View view = this.fragmentView;
                oh3 oh3Var = new oh3(this, (byte) 7);
                WeakHashMap weakHashMap = eqf.a;
                wpf.i(view, oh3Var);
                return this.fragmentView;
            }
        } else {
            gk3 gk3Var2 = new gk3(context2);
            this.O1 = gk3Var2;
            gk3Var2.setOnAnimatedHeightChangedListener(new uh3(this, (byte) 17));
            zm0 a5 = r8.a(this.O1);
            a5.q(n3h.o(this.resourceProvider));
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
            this.O1.i(4, this.N1);
            this.O1.h(this.N1);
            this.O1.j(this.N1, true, false);
            oi3 oi3Var = new oi3(this, context2, this, (byte) 0);
            this.K1 = oi3Var;
            this.L1.addView(oi3Var);
            oi3 oi3Var2 = new oi3(this, context2, this, (byte) 1);
            this.M1 = oi3Var2;
            this.N1.addView(oi3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            bl3 bl3Var = new bl3(context2);
            this.R1 = bl3Var;
            bl3Var.setBackground(eve.L0(false));
            A5();
            b81.j0(new jh3(this, b));
            b81.u0(new i82(this, (byte) 17));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                xn2 xn2Var = new xn2(this.resourceProvider, context2, true);
                this.V1 = xn2Var;
                xn2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, md6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(eve.L0(false));
                this.V1.setOnClickListener(new nh3(this, b2));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f3 = 0.0f;
        i = -1;
        sj3Var = this.D0;
        if (sj3Var != null) {
        }
        rj3Var = this.b0;
        if (rj3Var != null) {
        }
        xi3 xi3Var3 = new xi3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = xi3Var3;
        xi3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? pm.M(68.0f) : pm.O(16.66f));
        xi3 xi3Var22 = this.I0;
        xi3Var22.p0 = false;
        xi3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            rd7.w1(this.currentAccount).M1();
        }
        wj3Var3.addView(this.actionBar, f2i.c(-2.0f, i));
        if (!this.q2) {
        }
        rj3Var2 = this.b0;
        if (rj3Var2 != null) {
        }
        this.B0 = wj3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i13));
        fwe.b(this.actionBar, eve.I8, getResourceProvider(), false);
        fwe.a(this.actionBar, eve.H8, getResourceProvider(), false);
        this.actionBar.Q(getThemedColor(eve.K8), false);
        this.actionBar.Q(getThemedColor(eve.L8), true);
        if (!this.q2) {
            wb wbVar2 = new wb((byte) 13, context2, this);
            this.O0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(im2.p(getThemedColor(i13), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new nh3(this, (byte) 6));
            this.O0.setVisibility(8);
            wj3Var3.addView(this.O0, f2i.c(-1.0f, i));
        }
        this.k1.setColor(getThemedColor(i13));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        wj3 wj3Var42 = (wj3) this.fragmentView;
        Objects.requireNonNull(wj3Var42);
        aVar32.setDrawBlurBackground(new ql2(wj3Var42, (byte) 26));
        this.K3 = new aj3(this, context2, wj3Var3, context2);
        C5(true, false);
        this.K3.setOpenProgress(f3);
        wj3Var3.addView(this.I0, f2i.c(81.0f, i));
        wj3Var3.addView(this.K3, f2i.c(-1.0f, i));
        this.J0 = new ek3(context2);
        gk3Var = this.O1;
        if (gk3Var != null) {
        }
        if (this.d3 != 0) {
            jm2 jm2Var2 = new jm2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) md6.L0(2131751912));
            spannableStringBuilder22.setSpan(jm2Var2, 0, 1, 33);
            e61 e61Var2 = new e61(context2, this.resourceProvider);
            this.z0 = e61Var2;
            e61Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new sf3(this, new bf[1], (byte) 2));
            xy1 xy1Var2 = new xy1(getContext());
            this.A0 = xy1Var2;
            xy1Var2.setupColorKey(eve.U6);
            this.A0.setFadeZoneBottom(pm.M(f2) + pm.n);
            this.A0.setFadeHeightBottom(pm.M(24.0f));
            wj3Var3.addView(this.A0, f2i.g());
            wj3Var3.addView(this.z0, f2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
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
        this.glassEngine.a = new oh3(this, (byte) 6);
        View view2 = this.fragmentView;
        oh3 oh3Var2 = new oh3(this, (byte) 7);
        WeakHashMap weakHashMap2 = eqf.a;
        wpf.i(view2, oh3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        jq4.d(this.p0, dja.B(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, uv5 uv5Var) {
        if (this.currentAccount != i) {
            uv5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            xj3 xj3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            qi3 qi3Var = this.G1;
            CharSequence fieldText = qi3Var != null ? qi3Var.getFieldText() : null;
            launchActivity.P0(i);
            dk3 dk3Var = new dk3(this.arguments);
            dk3Var.H2 = xj3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    dk3Var.h5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        dk3Var.K2 = null;
                    } else {
                        dk3Var.K2 = charSequence;
                        dk3Var.J2 = null;
                        dk3Var.I2 = null;
                        if (dk3Var.G1 != null) {
                            dk3Var.K2(fieldText);
                        } else {
                            dk3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                dk3Var.I2 = null;
            } else {
                dk3Var.I2 = arrayList;
                dk3Var.J2 = null;
                dk3Var.R2 = false;
                if (dk3Var.G1 != null) {
                    dk3Var.K2(fieldText);
                } else {
                    dk3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(dk3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        ck3 ck3Var;
        if (yda.o() <= 1 || !a3i.e(32768)) {
            return;
        }
        ck3[] ck3VarArr = this.i0;
        if (z) {
            if (ck3VarArr != null && (ck3Var = ck3VarArr[0]) != null) {
                ck3Var.setLayerType(2, null);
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
        if (ck3VarArr != null) {
            int i = 0;
            while (true) {
                ck3[] ck3VarArr2 = this.i0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3 ck3Var2 = ck3VarArr2[i];
                if (ck3Var2 != null) {
                    ck3Var2.setLayerType(0, null);
                    ck3Var2.setClipChildren(true);
                    ck3Var2.setClipToPadding(true);
                    ck3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        xi3 xi3Var = this.I0;
        if (xi3Var != null) {
            xi3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058f, code lost:
    
        if (lc2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        xc7 xc7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        uw9 uw9Var;
        uw9 uw9Var2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == jq7.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                ck3[] ck3VarArr = this.i0;
                if (i9 >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i9];
                boolean Q4 = Q4(ck3Var);
                if (this.E3 && Q4) {
                    pm.i3(new qu2(this, ck3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(ck3Var);
                }
                i9++;
            }
            sj3 sj3Var = this.D0;
            if (sj3Var != null && sj3Var.getVisibility() == 0) {
                this.D0.d();
            }
            P5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == jq7.z5) {
            Q5(0, true);
            ck3[] ck3VarArr2 = this.i0;
            if (ck3VarArr2 != null) {
                for (ck3 ck3Var2 : ck3VarArr2) {
                    if (ck3Var2.getVisibility() == 0 && Q4(ck3Var2)) {
                        uh3 uh3Var = this.W3;
                        pm.r(uh3Var);
                        pm.i3(uh3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            if (this.d3 != nlbVar.id) {
                return;
            }
            this.f3 = nlbVar;
            S2(false);
            if (this.i0 == null || this.X1) {
                return;
            }
            while (true) {
                ck3[] ck3VarArr3 = this.i0;
                if (i6 >= ck3VarArr3.length) {
                    return;
                }
                W4(ck3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == jq7.f2) {
                sj3 sj3Var2 = this.D0;
                if (sj3Var2 == null || sj3Var2.getVisibility() != 0) {
                    return;
                }
                sj3 sj3Var3 = this.D0;
                int defaultTabId = sj3Var3.getDefaultTabId();
                pv pvVar = sj3Var3.J;
                ArrayList arrayList2 = sj3Var3.h;
                int i10 = sj3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                ug4 ug4Var = (ug4) arrayList2.get(i10);
                if (ug4Var.d == sj3Var3.N.y(ug4Var.a) || sj3Var3.N.y(ug4Var.a) < 0) {
                    return;
                }
                pvVar.n1();
                if (sj3Var3.r0.get(i10) != ug4Var.a(true) || sj3Var3.m0) {
                    sj3Var3.m0 = true;
                    sj3Var3.requestLayout();
                    pvVar.setItemAnimator(sj3Var3.x0);
                    st stVar = sj3Var3.M;
                    if (stVar != null) {
                        stVar.f();
                    }
                    sj3Var3.Q = 0;
                    ug4 e = sj3Var3.e();
                    if (e != null) {
                        e.b(md6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        sj3Var3.Q = s98.u(24.0f, ((ug4) arrayList2.get(i11)).a(true), sj3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == jq7.i5) {
                Q5(0, true);
                return;
            }
            if (i == jq7.h5) {
                Q5(0, true);
                return;
            }
            if (i == jq7.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        ck3[] ck3VarArr4 = this.i0;
                        if (i12 >= ck3VarArr4.length) {
                            break;
                        }
                        zj3 zj3Var = ck3VarArr4[i12].a;
                        if (zj3Var != null) {
                            for (int i13 = 0; i13 < zj3Var.getChildCount(); i13++) {
                                View childAt = zj3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                sj3 sj3Var4 = this.D0;
                if (sj3Var4 != null) {
                    sj3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == jq7.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.t(true);
                    return;
                }
                return;
            }
            if (i == jq7.J4) {
                G5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                Q5(num.intValue(), true);
                sj3 sj3Var5 = this.D0;
                if (sj3Var5 != null && sj3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = rd7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = rd7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        jlb O0 = getMessagesController().O0(Long.valueOf(this.d3));
                        this.e3 = O0;
                        this.actionBar.setTitle(pth.l(O0));
                        this.g3.h(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = rd7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                L5(yhf.h(i2).f(), true);
                return;
            }
            int i18 = jq7.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == jq7.a0) {
                Q5(0, true);
                return;
            }
            if (i == jq7.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                jq4 jq4Var = this.x0;
                if (jq4Var != null) {
                    z2 = jq4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (ck3 ck3Var3 : this.i0) {
                    ck3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(q33.f);
                    this.h0.addUpdateListener(new lh3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    ck3[] ck3VarArr5 = this.i0;
                    if (i19 >= ck3VarArr5.length) {
                        break;
                    }
                    if (!ck3VarArr5[i19].a() || getMessagesController().F0() > 10) {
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
            if (i != jq7.j0) {
                if (i == jq7.h0) {
                    Q5(0, true);
                    return;
                }
                if (i == jq7.I || i == jq7.J || i == jq7.L) {
                    int i20 = rd7.A5;
                    Q5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == jq7.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == jq7.R0) {
                    mj3 mj3Var = this.G0;
                    if (mj3Var == null || (uw9Var2 = mj3Var.h0) == null || (i5 = uw9Var2.l0) == 15) {
                        return;
                    }
                    int i21 = uw9Var2.w0;
                    hg7.c0(i21).a.b(new nu(i21, i5, (Object) new tl3(uw9Var2), (byte) 5));
                    return;
                }
                if (i == jq7.u0) {
                    int i22 = rd7.A5;
                    Q5(32768, true);
                    return;
                }
                if (i == jq7.U0) {
                    mj3 mj3Var2 = this.G0;
                    if (mj3Var2 == null || (uw9Var = mj3Var2.h0) == null) {
                        return;
                    }
                    uw9Var.f();
                    return;
                }
                if (i == jq7.V1) {
                    int connectionState = ConnectionsManager.getInstance(l5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        G5(true, false);
                        return;
                    }
                    return;
                }
                if (i == jq7.k5) {
                    G5(true, false);
                    mj3 mj3Var3 = this.G0;
                    if (mj3Var3 != null) {
                        int currentPosition = mj3Var3.getCurrentPosition();
                        qo0 qo0Var = mj3Var3.c0;
                        K5(qo0Var != null && qo0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == jq7.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        w8d w8dVar = (w8d) objArr[1];
                        jlb jlbVar = (jlb) objArr[2];
                        if (w8dVar == null || !w8dVar.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        Runnable ci3Var = new ci3(this, jlbVar, longValue, booleanValue, w8dVar, z);
                        q3();
                        if (this.C0[0] == null) {
                            ci3Var.run();
                            return;
                        }
                        if (lc2.c0(jlbVar)) {
                            ci3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(booleanValue ? 1 : 95, longValue, ci3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == jq7.f0) {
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
                if (i == jq7.P2) {
                    C5(true, true);
                    P5(-1, true);
                    return;
                }
                if (i == jq7.Q2) {
                    z3 = true;
                } else if (i != jq7.R2) {
                    if (i == jq7.S2) {
                        n5();
                        return;
                    }
                    if (i == jq7.u1) {
                        p5();
                        A5();
                        rd7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                pj6 pj6Var = new pj6();
                                uh3 uh3Var2 = new uh3(this, (byte) 14);
                                uh3 uh3Var3 = new uh3(this, b2);
                                boolean z5 = c == 2;
                                pj6Var.J = (byte) 3;
                                pj6Var.a = 12;
                                pj6Var.j0 = uh3Var2;
                                pj6Var.k0 = uh3Var3;
                                pj6Var.m0 = z5;
                                pj6Var.n0 = true;
                                presentFragment(pj6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == jq7.M) {
                            jq4 jq4Var2 = this.x0;
                            if (jq4Var2 != null) {
                                jq4Var2.b.a(true, true);
                            }
                            ck3[] ck3VarArr6 = this.i0;
                            if (ck3VarArr6 != null) {
                                for (ck3 ck3Var4 : ck3VarArr6) {
                                    ni3 ni3Var = ck3Var4.d;
                                    ni3Var.U = false;
                                    ni3Var.e = true;
                                    ni3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == jq7.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            mj3 mj3Var4 = this.G0;
                            HashMap hashMap = mj3Var4.F0;
                            SparseArray sparseArray = mj3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof oh4) {
                                    ((oh4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < mj3Var4.getChildCount(); i25++) {
                                if (mj3Var4.getChildAt(i25) instanceof oh4) {
                                    ((oh4) mj3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            mj3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                jh4 jh4Var = (jh4) arrayList4.get(i26);
                                n57 n57Var = (n57) hashMap.get(jh4Var);
                                if (n57Var != null) {
                                    long E0 = n57.E0(n57Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (n57Var.j1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(jh4Var);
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
                                mj3Var4.D0.a(hashMap.size(), true);
                                t7 t7Var = mj3Var4.I0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == jq7.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    ck3[] ck3VarArr7 = this.i0;
                                    if (i7 >= ck3VarArr7.length) {
                                        break;
                                    }
                                    lk3 lk3Var = ck3VarArr7[i7].d.T;
                                    if (lk3Var != null) {
                                        lk3Var.a.clear();
                                        lk3Var.b.clear();
                                        lk3Var.c.clear();
                                        lk3Var.d.clear();
                                        pm.r(lk3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = ts1.m1;
                            return;
                        }
                        if (i == jq7.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            hm5 hm5Var = this.parentLayout;
                            if (hm5Var == null || hm5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == jq7.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == jq7.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                l83 l83Var = this.a4;
                                if (!booleanValue3) {
                                    if (l83Var == null || l83Var.getTag() == null) {
                                        return;
                                    }
                                    l83 l83Var2 = this.a4;
                                    l83Var2.animate().setListener(null).cancel();
                                    l83Var2.animate().setListener(new w5((Object) this, (Object) l83Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (l83Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    l83 l83Var3 = new l83(context);
                                    LinearLayout j = s98.j(context, 1);
                                    p39 p39Var = new p39(context);
                                    p39Var.f(R.raw.db_migration_placeholder, jq7.f2, jq7.f2, null);
                                    p39Var.getAnimatedDrawable().G(1);
                                    p39Var.d();
                                    j.addView(p39Var, f2i.r(jq7.f2, jq7.f2, 1));
                                    TextView textView = new TextView(context);
                                    s98.l(24.0f, 1, 2131747310, textView, null);
                                    int i30 = eve.A6;
                                    fwe.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView i31 = dja.i(j, textView, f2i.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    i31.setLineSpacing(pm.M(2.0f), 1.0f);
                                    s98.l(14.0f, 1, 2131747309, i31, null);
                                    fwe.X(i31, i30, null);
                                    i31.setGravity(1);
                                    TextView i32 = dja.i(j, i31, f2i.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    s98.l(14.0f, 1, 2131747308, i32, null);
                                    fwe.X(i32, i30, null);
                                    i32.setGravity(1);
                                    j.addView(i32, f2i.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    l83Var3.addView(j, f2i.e(-1, -2, 16));
                                    fwe.h(eve.X5, null, l83Var3);
                                    l83Var3.setOnTouchListener(new k83());
                                    this.a4 = l83Var3;
                                    l83Var3.setAlpha(0.0f);
                                    ((wj3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == jq7.j5) {
                            U2();
                            return;
                        }
                        if (i == jq7.v5) {
                            L5((w8d) objArr[0], true);
                            return;
                        }
                        if (i == jq7.o5) {
                            L5(yhf.h(i2).f(), true);
                            M5();
                            return;
                        }
                        if (i == jq7.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().m3(this.b3);
                            return;
                        }
                        if (i == jq7.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                ck3[] ck3VarArr8 = this.i0;
                                if (i8 >= ck3VarArr8.length) {
                                    return;
                                }
                                ck3 ck3Var5 = ck3VarArr8[i8];
                                if (ck3Var5 != null && (((i3 = ck3Var5.s) == 7 || i3 == 8) && (xc7Var = getMessagesController().Q[ck3Var5.s - 7]) != null && intValue5 == xc7Var.a)) {
                                    ck3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != jq7.R1) {
                                if (i == jq7.E5) {
                                    O5(this.Z);
                                    Q5(0, true);
                                    return;
                                }
                                if (i == jq7.c3) {
                                    M5();
                                    return;
                                }
                                if (i == jq7.g3) {
                                    A5();
                                    return;
                                }
                                if (i == jq7.p5) {
                                    A5();
                                    return;
                                }
                                if (i == jq7.E3 || i == jq7.G3) {
                                    A5();
                                    return;
                                } else if (i == jq7.W3) {
                                    A5();
                                    return;
                                } else {
                                    if (i == jq7.X3) {
                                        A5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i33 = 0;
                            while (true) {
                                ck3[] ck3VarArr9 = this.i0;
                                if (i33 >= ck3VarArr9.length) {
                                    return;
                                }
                                ck3 ck3Var6 = ck3VarArr9[i33];
                                if (ck3Var6.a != null) {
                                    int i34 = 0;
                                    while (true) {
                                        if (i34 < ck3Var6.a.getChildCount()) {
                                            View childAt2 = ck3Var6.a.getChildAt(i34);
                                            if (childAt2 instanceof fg3) {
                                                fg3 fg3Var = (fg3) childAt2;
                                                if (longValue4 == fg3Var.getDialogId()) {
                                                    fg3Var.v();
                                                    break;
                                                }
                                            }
                                            i34++;
                                        }
                                    }
                                }
                                i33++;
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
            int i35 = 0;
            while (true) {
                ck3[] ck3VarArr10 = this.i0;
                if (i35 >= ck3VarArr10.length) {
                    int i36 = rd7.A5;
                    Q5(512, true);
                    return;
                }
                if (ck3VarArr10[i35].a() && pm.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    gg7 gg7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = gg7Var.a;
                        if (longValue5 == j2 && longValue6 == gg7Var.b) {
                            gg7Var.a = 0L;
                            gg7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        gg7Var.a = longValue5;
                        gg7Var.b = longValue6;
                    }
                    this.i0[i35].d.s = longValue5;
                }
                i35++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof xx0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // cl6
    public final o25 e() {
        return this.v4;
    }

    public final void e3() {
        wb wbVar;
        boolean z = !this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        o53 o53Var = this.N3;
        if (o53Var != null) {
            ((dl6) o53Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        rd7.w1(this.currentAccount).k0(null);
    }

    public final void e5(boolean z) {
        zj3 zj3Var;
        h66 h66Var;
        ck3[] ck3VarArr = this.i0;
        if (ck3VarArr != null) {
            for (ck3 ck3Var : ck3VarArr) {
                if (ck3Var != null && (zj3Var = ck3Var.a) != null && (h66Var = (h66) zj3Var.getLayoutManager()) != null) {
                    h66Var.u = z;
                }
            }
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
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
        if (yda.o() != 0) {
            kkd kkdVar = ut6.e0(this.currentAccount).H;
            String x0 = PremiumPreviewFragment.x0(2);
            if (kkdVar != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= kkdVar.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (kkdVar.video_sections.get(i2).equals(x0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    sc4.I(this.currentAccount).a0(kkdVar.videos.get(i2), kkdVar, 3, 0);
                }
            }
        }
    }

    public final void f3() {
        Z2();
        jq4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            rd7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
            A5();
        }
    }

    public final void f5(float f) {
        ck3[] ck3VarArr = this.i0;
        if (ck3VarArr != null) {
            int paddingTop = ck3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                ck3[] ck3VarArr2 = this.i0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        w31 w31Var = this.t3;
        if (w31Var != null) {
            w31Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            no noVar = this.J3;
            float f2 = (int) f;
            float f3 = noVar.f;
            noVar.h = f2;
            noVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(s3i.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        uv5 uv5Var = this.P0;
        if (uv5Var != null) {
            uv5Var.v();
        }
    }

    public final void g3() {
        String M0 = md6.M0(A3() > 0.5f ? 2131745235 : 2131745342, null);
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
        rd7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(jq7.r, Boolean.TRUE);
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
        if (yda.o() != 0) {
            a3i.e(32768);
        }
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cm5 getBackButtonState() {
        return (N3() || this.K3.f) ? cm5.a : cm5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? jq7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new lh3(this, (byte) 1));
        this.j4.setInterpolator(q33.g);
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
            arrayList.add(new hwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.n8));
        }
        int i2 = this.b3;
        mj3 mj3Var = this.G0;
        if (i2 == 0) {
            if (mj3Var != null) {
                arrayList.add(new hwe(mj3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
            }
            arrayList.add(new hwe(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{eve.q1}, (gwe) null, !this.a0 ? eve.u8 : eve.Pl));
            arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w8));
            arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x8));
        } else {
            if (mj3Var != null) {
                arrayList.add(new hwe(mj3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
            }
            arrayList.add(new hwe(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{eve.q1}, (gwe) null, !this.a0 ? eve.J8 : eve.Pl));
            arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.K8));
            arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.L8));
        }
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = eve.s8;
        arrayList.add(new hwe(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.D()) {
                arrayList.add(new hwe(this.D0, 0, new Class[]{yg4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (gwe) null, eve.E8));
                arrayList.add(new hwe(this.D0.getTabsContainer(), 262148, new Class[]{wg4.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.C8));
                arrayList.add(new hwe(this.D0.getTabsContainer(), 262148, new Class[]{wg4.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.D8));
                arrayList.add(new hwe(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.F8));
            } else {
                arrayList.add(new hwe(this.D0, 0, new Class[]{yg4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (gwe) null, eve.pi));
                arrayList.add(new hwe(this.D0.getTabsContainer(), 262148, new Class[]{wg4.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.oi));
                arrayList.add(new hwe(this.D0.getTabsContainer(), 262148, new Class[]{wg4.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.ni));
            }
        }
        arrayList.addAll(dbi.a(new p20(this, (byte) 6), eve.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                mj3 mj3Var2 = this.G0;
                if (mj3Var2 != null) {
                    view = mj3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new hwe(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c6));
                        arrayList.add(new hwe(view2, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, eve.b6));
                        int i5 = u85.h;
                        arrayList.add(new hwe(view2, 4, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                ck3[] ck3VarArr = this.i0;
                if (ck3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < ck3VarArr.length ? ck3VarArr[i4].a : null;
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
                ck3[] ck3VarArr2 = this.i0;
                if (i6 >= ck3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    zj3 zj3Var = ck3VarArr2[i6].a;
                    int i7 = eve.X5;
                    arrayList.add(new hwe(zj3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i7));
                    i = i7;
                } else {
                    zj3 zj3Var2 = ck3VarArr2[i6].a;
                    int i8 = eve.X5;
                    arrayList.add(new hwe(zj3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i8));
                    i = i8;
                }
                boolean z = yda.a;
                int i9 = eve.k6;
                arrayList.add(new hwe(this.i0[i6].a, 0, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i9));
                arrayList.add(new hwe(this.i0[i6].a, 0, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, i9));
                arrayList.add(new hwe(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new hwe((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new hwe(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.oj));
            i10++;
        }
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.d5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.i5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.k7));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.j5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.k5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.l5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.D5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.n5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.o5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.p5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.q5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.r5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.s5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.t5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.y5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.C5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.u5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.v5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.z5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.E5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.G5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.H5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.I5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.J5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.K5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.L5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.M5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.O5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.P5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.rj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.sj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.wj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.xj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.yj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.zj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Aj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Bj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Cj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Dj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ej));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Fj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Gj));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ch));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Dh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Eh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Fh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Gh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ih));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Jh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Kh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Lh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Mh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Nh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Oh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Rh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Sh));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Th));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ph));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qh));
        gi4 gi4Var = this.f0;
        if (gi4Var != null) {
            arrayList.addAll(gi4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        fr3 fr3Var = this.l0;
        if (fr3Var != null) {
            fr3Var.updateColors();
            this.l0.invalidate();
        }
        mj3 mj3Var3 = this.G0;
        if (mj3Var3 != null) {
            ow9 ow9Var = mj3Var3.f0;
            SparseArray sparseArray = mj3Var3.h;
            b78 b78Var = mj3Var3.e0;
            for (int i11 = 0; i11 < b78Var.getChildCount(); i11++) {
                View childAt = b78Var.getChildAt(i11);
                if ((childAt instanceof ww8) || (childAt instanceof fg3) || (childAt instanceof og5)) {
                    arrayList.add(new hwe(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
                }
            }
            for (int i12 = 0; i12 < mj3Var3.getChildCount(); i12++) {
                if (mj3Var3.getChildAt(i12) instanceof oh4) {
                    arrayList.addAll(((oh4) mj3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof oh4) {
                    arrayList.addAll(((oh4) view3).getThemeDescriptions());
                }
            }
            oh4 oh4Var = mj3Var3.S0;
            if (oh4Var != null) {
                arrayList.addAll(oh4Var.getThemeDescriptions());
            }
            arrayList.add(new hwe(ow9Var.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
            arrayList.add(new hwe(ow9Var.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.s6));
            arrayList.addAll(dbi.a(new p20(mj3Var3, (byte) 17), eve.s8));
        }
        bl3 bl3Var = this.R1;
        byte b = 18;
        if (bl3Var != null) {
            arrayList.addAll(dbi.a(new p20(new la3((Object) bl3Var, (byte) 8), b), eve.X5, eve.A6, eve.s6));
        }
        uff uffVar = this.S1;
        if (uffVar != null) {
            arrayList.addAll(dbi.a(new p20(new la3((Object) uffVar, (byte) 9), b), eve.X5, eve.A6, eve.s6, eve.C6, eve.k7));
        }
        o9 o9Var = this.Q1;
        if (o9Var != null) {
            arrayList.addAll(dbi.a(new p20(new la3((Object) o9Var, (byte) 10), b), eve.X5, eve.A6, eve.s6, eve.C6, eve.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - s3i.a(((-this.R) - y3()) / pm.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(int i, long j, jlb jlbVar, boolean z, boolean z2) {
        jlb jlbVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && lc2.T(jlbVar)) {
            jlbVar2 = jlbVar;
            if (!jlbVar2.megagroup || lc2.t0(jlbVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            jlbVar2 = jlbVar;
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
                    if (((krb) this.W1.get(i3)).id == j) {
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
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new rh3(this, i, j, jlbVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((krb) arrayList2.get(i6)).id == j) {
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
        rrf rrfVar = this.e0;
        wn0 wn0Var = this.s;
        if (rrfVar != null) {
            float f2 = 1.0f - wn0Var.e;
            rrfVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        gi4 gi4Var = this.f0;
        if (gi4Var != null) {
            float f3 = wn0Var.e;
            gi4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", yhf.h(this.currentAccount).e());
        presentFragment(new ku1(bundle));
    }

    public final void i5(float f) {
        if (yda.o() <= 0) {
            boolean z = i21.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (yda.o() > 1 && a3i.e(32768)) {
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
                xi3 xi3Var = this.I0;
                if (xi3Var != null) {
                    xi3Var.setTranslationX(f2);
                }
                rj3 rj3Var = this.b0;
                if (rj3Var != null) {
                    rj3Var.setTranslationX(f2);
                }
                aj3 aj3Var = this.K3;
                if (aj3Var == null || aj3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -pm.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            xi3 xi3Var2 = this.I0;
            if (xi3Var2 != null) {
                xi3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            rj3 rj3Var2 = this.b0;
            if (rj3Var2 != null) {
                rj3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            aj3 aj3Var2 = this.K3;
            if (aj3Var2 == null || aj3Var2.getFragmentView() == null) {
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
        aj3 aj3Var;
        return (this.o2 || (aj3Var = this.K3) == null || aj3Var.getFragment() == null) ? im2.h(getThemedColor(eve.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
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
        gk3 gk3Var = this.O1;
        int c = M2 + (gk3Var != null ? (int) gk3Var.c(pm.M(7.0f)) : 0);
        mj3 mj3Var = this.G0;
        SparseArray sparseArray = mj3Var.h;
        mj3Var.Z0 = c;
        mj3Var.a1 = i;
        b78 b78Var = mj3Var.e0;
        if (z) {
            b78Var.y1(0, c, 0, i);
        } else {
            b78Var.setPadding(0, c, 0, i);
        }
        mj3Var.S0.j(mj3Var.Z0, mj3Var.a1, z);
        ow9 ow9Var = mj3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ow9Var.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = mj3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != mj3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = mj3Var.a1;
            ow9Var.requestLayout();
        }
        bx9.Q(mj3Var.l0, mj3Var.o0, mj3Var.Z0, mj3Var.a1, z);
        bx9.Q(mj3Var.q0, mj3Var.t0, mj3Var.Z0, mj3Var.a1, z);
        bx9.Q(mj3Var.x0, mj3Var.A0, mj3Var.Z0, mj3Var.a1, z);
        ul8 ul8Var = mj3Var.v0;
        int i5 = mj3Var.Z0;
        int i6 = mj3Var.a1;
        ul8Var.setClipToPadding(false);
        ogf ogfVar = ul8Var.c;
        ul8Var.N = z;
        ul8Var.setPadding(0, i5, 0, i6);
        if (z) {
            ogfVar.y1(0, i5, 0, i6);
        } else {
            ogfVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ogfVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        ul8Var.N = false;
        rv9 rv9Var = mj3Var.M0;
        if (rv9Var != null) {
            rv9Var.b(mj3Var.Z0, mj3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof oh4) {
                ((oh4) view).j(mj3Var.Z0, mj3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < mj3Var.getChildCount(); i8++) {
            if (mj3Var.getChildAt(i8) instanceof oh4) {
                ((oh4) mj3Var.getChildAt(i8)).j(mj3Var.Z0, mj3Var.a1, z);
            }
        }
    }

    public final void j4(efb efbVar, LaunchActivity launchActivity) {
        efbVar.side_menu_disclaimer_needed = false;
        efbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, efbVar, null, true);
        ut6 e0 = ut6.e0(this.currentAccount);
        mfb mfbVar = e0.b;
        if (mfbVar != null) {
            e0.getMessagesStorage().a.b(new o87((Object) e0, (Object) mfbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5(ck3 ck3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            ck3Var.a.setViewsOffset(f);
            ck3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= pm.M(90.0f) || this.Y) {
                return;
            }
            xi3 xi3Var = this.I0;
            ValueAnimator valueAnimator = xi3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                xi3Var.i(xi3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new uh3(this, b));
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

    public final void k4(efb efbVar, LaunchActivity launchActivity) {
        xfe xfeVar = new xfe();
        xfeVar.bot = rd7.w1(this.currentAccount).s1(efbVar.bot_id);
        xfeVar.enabled = true;
        xfeVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(xfeVar, new to0((Object) this, (Object) efbVar, (Object) launchActivity, (byte) 22), 66);
    }

    public final void k5() {
        getContactsController().B();
        mt mtVar = new mt(getParentActivity(), this.currentAccount, getResourceProvider(), new fe3(this, r1, (byte) 3), new la3((Object) r1, (byte) 6));
        ny0 j = qm8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = mtVar;
        j.V0 = (byte) 49;
        j.show();
        ny0[] ny0VarArr = {j};
        j.G(eve.b5);
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(efb efbVar, LaunchActivity launchActivity) {
        if (efbVar.inactive || efbVar.side_menu_disclaimer_needed) {
            mlf.f(getParentActivity(), new ec7(this, efbVar, launchActivity, (byte) 16), null);
        } else {
            LaunchActivity.H0(launchActivity, this.currentAccount, efbVar, null, true);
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
    public final boolean l5(fg3 fg3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        byte b2;
        LinearLayout linearLayout;
        dk3 dk3Var;
        char c;
        long j3;
        xc7 xc7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        boolean z;
        ?? r5;
        dk3 dk3Var2;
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
        gj3 gj3Var;
        final dk3 dk3Var3 = this;
        int i7 = jq7.s;
        boolean Y = lc2.Y(fg3Var.k2);
        byte b3 = 0;
        if (!fg3Var.Q()) {
            long dialogId = fg3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = fg3Var.getMessageId();
            if (!pth.B(dialogId)) {
                if (pth.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (dk3Var3.d3 == 0 || ((b = noh.b(dk3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        jlb O0 = dk3Var3.getMessagesController().O0(Long.valueOf(-dialogId));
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
                boolean z4 = dk3Var3.d3 == j && dk3Var3.getMessagesController().r4.Z0.f && dk3Var3.getMessagesController().Q0 && dk3Var3.getMessagesController().L0 != null && dk3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z4) {
                    LinearLayout linearLayout2 = new LinearLayout(dk3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    gj3 gj3Var2 = new gj3(dk3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(dk3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    gj3Var2.addView(linearLayout3);
                    int size = dk3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    c8 c8Var = null;
                    gj3 gj3Var3 = gj3Var2;
                    while (i8 < size) {
                        final xc7 xc7Var2 = (xc7) dk3Var3.getMessagesController().L0.get(i8);
                        if (xc7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = xc7Var2.a(l5.a(dk3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList z0 = qh4.z0(dk3Var3, xc7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var2 = new c8(2, null, dk3Var3.getParentActivity(), false, false);
                            c8Var2.setChecked(a);
                            String str = xc7Var2.b;
                            TextPaint paint = c8Var2.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            gj3 gj3Var4 = gj3Var3;
                            Spannable Q5 = n57.Q5(lw3.m(str, paint.getFontMetricsInt(), false, null, 0), xc7Var2.c, c8Var2.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var2.setEmojiCacheType(xc7Var2.n ? 26 : 0);
                            i6 = size;
                            c8Var2.k(Q5, 0, new co4(dk3Var3.getParentActivity(), R.drawable.msg_folders, xc7Var2.m));
                            c8Var2.getTextView().setEmojiColor(dk3Var3.getThemedColor(eve.xi));
                            c8Var2.setMinimumWidth(jq7.p2);
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            gj3Var = gj3Var4;
                            dialogId = j5;
                            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: bi3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    xc7 xc7Var3 = xc7Var2;
                                    LongSparseIntArray longSparseIntArray = xc7Var3.j;
                                    dk3 dk3Var4 = dk3.this;
                                    boolean z5 = a;
                                    ArrayList arrayList6 = z0;
                                    long j7 = j5;
                                    if (z5) {
                                        xc7Var3.h.remove(Long.valueOf(j7));
                                        xc7Var3.i.add(Long.valueOf(j7));
                                        fg4.H0(xc7Var3, xc7Var3.g, xc7Var3.b, xc7Var3.c, xc7Var3.n, xc7Var3.m, xc7Var3.h, xc7Var3.i, longSparseIntArray, false, false, true, true, false, dk3Var4, null);
                                        dk3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), xc7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                xc7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            xc7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            fg4.H0(xc7Var3, xc7Var3.g, xc7Var3.b, xc7Var3.c, xc7Var3.n, xc7Var3.m, xc7Var3.h, xc7Var3.i, longSparseIntArray, false, false, true, true, false, dk3Var4, null);
                                            xc7Var3 = xc7Var3;
                                        }
                                        dk3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), xc7Var3, null, null);
                                    }
                                    dk3Var4.H3(true);
                                    dk3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var2);
                            c8Var = c8Var2;
                            i8++;
                            dk3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            size = i6;
                            arrayList3 = arrayList2;
                            gj3Var3 = gj3Var;
                        }
                        arrayList2 = arrayList3;
                        gj3Var = gj3Var3;
                        i6 = size;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        dialogId = j5;
                        i8++;
                        dk3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        size = i6;
                        arrayList3 = arrayList2;
                        gj3Var3 = gj3Var;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr6 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    gj3 gj3Var5 = gj3Var3;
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
                        l8 l8Var = new l8(eve.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var4 = new c8(getParentActivity(), true, false);
                        c8Var4.k(md6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        c8Var4.setMinimumWidth(jq7.p2);
                        b2 = 2;
                        c8Var4.setOnClickListener(new af3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, b2));
                        linearLayout2.addView(c8Var4);
                        linearLayout2.addView(l8Var, f2i.o(-1, 8));
                        linearLayout2.addView(gj3Var5);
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
                    c8Var5.k(md6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    c8Var5.setMinimumWidth(jq7.p2);
                    c8Var5.setOnClickListener(new sf3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 3));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var5);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new ql2(eVarArr, (byte) 27));
                }
                if (Y) {
                    dk3Var = this;
                    c = 0;
                } else {
                    c8 c8Var6 = new c8(getParentActivity(), !z4, false);
                    if (fg3Var.getHasUnread()) {
                        c8Var6.k(md6.M0(2131748287, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var6.k(md6.M0(2131748286, null), R.drawable.msg_markunread, null);
                    }
                    c8Var6.setMinimumWidth(jq7.p2);
                    dk3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var6.setOnClickListener(new yh(dk3Var, fg3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                krb krbVar = (krb) dk3Var.getMessagesController().W.f(dialogId);
                int i9 = dk3Var.i0[c].s;
                boolean z5 = (i9 == 7 || i9 == 8) && (!dk3Var.actionBar.D() || dk3Var.actionBar.E(null));
                if (z5) {
                    j3 = dialogId;
                    xc7Var = dk3Var.getMessagesController().Q[dk3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    xc7Var = null;
                }
                if (dk3Var.P3(krbVar)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    z = Y;
                    r5 = 0;
                } else {
                    ArrayList Y0 = dk3Var.getMessagesController().Y0(dk3Var.b3);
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
                        krb krbVar2 = (krb) Y0.get(i10);
                        ArrayList arrayList5 = Y0;
                        if (!(krbVar2 instanceof asb)) {
                            if (!dk3Var.P3(krbVar2)) {
                                z3 = z5;
                                i5 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                z = Y;
                                if (!dk3Var.getMessagesController().K2(krbVar2.id, false)) {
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
                                if (pth.B(krbVar2.id)) {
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
                    if (krbVar == null || dk3Var.P3(krbVar)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = pth.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (xc7Var == null || !xc7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z3 || xc7Var == null) ? (dk3Var.b3 == 0 && xc7Var == null) ? dk3Var.getUserConfig().p() ? dk3Var.getMessagesController().r4.q1.f() : dk3Var.getMessagesController().r4.p1.f() : dk3Var.getUserConfig().p() ? dk3Var.getMessagesController().j3 : dk3Var.getMessagesController().i3 : 100 - xc7Var.h.size();
                    boolean z6 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z6;
                }
                if (zArr[r5]) {
                    c8 c8Var7 = new c8(dk3Var.getParentActivity(), (z4 || !z) ? r5 : true, r5);
                    if (dk3Var.P3(krbVar)) {
                        c8Var7.k(md6.M0(2131743195, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var7.k(md6.M0(2131746776, null), R.drawable.msg_pin, null);
                    }
                    c8Var7.setMinimumWidth(jq7.p2);
                    long j7 = j3;
                    mp0 mp0Var = new mp0(dk3Var, xc7Var, krbVar, j7, (byte) 2);
                    dk3Var2 = dk3Var;
                    j4 = j7;
                    c8Var7.setOnClickListener(mp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var7);
                } else {
                    dk3Var2 = dk3Var;
                    j4 = j3;
                }
                if (pth.D(j4) && hif.D(dk3Var2.getMessagesController().b2(Long.valueOf(j4)))) {
                    z2 = true;
                    i = 0;
                } else {
                    c8 c8Var8 = new c8(dk3Var2.getParentActivity(), false, false);
                    if (dk3Var2.getMessagesController().t2(j4, 0L, null)) {
                        c8Var8.k(md6.M0(2131743200, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var8.k(md6.M0(2131747915, null), R.drawable.msg_mute, null);
                    }
                    c8Var8.setMinimumWidth(jq7.p2);
                    z2 = true;
                    c8Var8.setOnClickListener(new g00(dk3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var8);
                }
                if (z) {
                    if (dk3Var2.s2 != null) {
                        dk3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    dk3Var2.U4();
                    dk3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    dk3 dk3Var4 = new dk3(bundle2);
                    Point point = pm.q;
                    if (point.x > point.y) {
                        eVarArr[0] = dk3Var4;
                        dk3Var2.presentFragmentAsPreview(dk3Var4);
                        return false;
                    }
                    eVarArr[0] = dk3Var4;
                    dk3Var2.presentFragmentAsPreviewWithMenu(dk3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                c8 c8Var9 = new c8(dk3Var2.getParentActivity(), i, z2);
                c8Var9.setIconColor(dk3Var2.getThemedColor(eve.j7));
                int i14 = eve.k7;
                c8Var9.setTextColor(dk3Var2.getThemedColor(i14));
                c8Var9.i(0.12f, i14);
                c8Var9.k(md6.M0(2131751521, null), R.drawable.msg_delete, null);
                c8Var9.setMinimumWidth(jq7.p2);
                c8Var9.setOnClickListener(new sf3(dk3Var2, arrayList, (byte) 4));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var9);
                if (!dk3Var2.getMessagesController().C(bundle, dk3Var2, null, null)) {
                    return false;
                }
                if (dk3Var2.s2 != null) {
                    dk3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                dk3Var2.U4();
                dk3Var2.parentLayout.setHighlightActionButtons(true);
                ku1 ku1Var = new ku1(bundle);
                Point point2 = pm.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = ku1Var;
                    dk3Var2.presentFragmentAsPreview(ku1Var);
                    return true;
                }
                eVarArr[0] = ku1Var;
                dk3Var2.presentFragmentAsPreviewWithMenu(ku1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                ku1Var.sa = true;
                try {
                    ku1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (fg3Var.getCurrentDialogFolderId() == 1) {
            J4(fg3Var);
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
            mj3 mj3Var = this.G0;
            if (mj3Var != null) {
                mj3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(efb efbVar) {
        xx0.l(this.currentAccount, efbVar.bot_id, null);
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
        this.Y3.addListener(new ej3(this, z, b));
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
        SharedPreferences g1 = rd7.g1();
        if (g1.getBoolean("filterhint", false)) {
            return;
        }
        g1.edit().putBoolean("filterhint", true).apply();
        pm.i3(new ih3(this, (byte) 2), 1000L);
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
            this.l1.setImageDrawable(new ye0(true));
            fwe.s(this.l1, eve.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = eve.t8;
            fwe.R(imageView2, eve.d0(getThemedColor(i), 1, -1), null, fwe.M(i), getResourceProvider());
            this.l1.setOnClickListener(new nh3(this, b));
            v.addView(this.l1, f2i.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(pm.o());
        this.m1.setTextColor(getThemedColor(eve.s8));
        v.addView(this.m1, f2i.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new a42((byte) 3));
        this.p1 = v.f(100, R.drawable.msg_pin, pm.M(48.0f));
        this.q1 = v.f(jq7.o1, R.drawable.msg_mute, pm.M(48.0f));
        this.r1 = v.f(jq7.r1, R.drawable.msg_archive, pm.M(48.0f));
        this.o1 = v.g(jq7.m1, R.drawable.msg_delete, pm.M(48.0f), md6.M0(2131751521, null));
        t7 g = v.g(0, R.drawable.ic_ab_other, pm.M(48.0f), md6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), f2i.o(5, -1));
        this.v1 = g.e(jq7.p1, R.drawable.msg_archive, md6.M0(2131754125, null));
        this.s1 = g.e(jq7.s1, R.drawable.msg_pin, md6.M0(2131751376, null));
        this.t1 = g.e(jq7.t1, R.drawable.msg_addfolder, md6.M0(2131750735, null));
        this.u1 = g.e(jq7.u1, R.drawable.msg_removefolder, md6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, md6.M0(2131748287, null));
        this.w1 = g.e(jq7.n1, R.drawable.msg_clear, md6.M0(2131752012, null));
        this.y1 = g.e(jq7.q1, R.drawable.msg_block, md6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new th3(this, b2));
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
        ArrayList<efb> arrayList;
        ArrayList<efb> arrayList2;
        LaunchActivity launchActivity;
        int i3;
        byte b;
        float f;
        gfb gfbVar;
        mh3 mh3Var;
        fe3 fe3Var;
        ave aveVar;
        int i4;
        int intValue;
        Integer num;
        int i5;
        uv5 K = uv5.K(this, this.o0);
        int i6 = eve.u8;
        K.V(getThemedColor(i6), getThemedColor(i6));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (lc2.N(this.e3)) {
                K.b(R.drawable.msg_customize, md6.M0(2131751836, null), new ih3(this, b2), false);
                K.k();
            }
            K.h(new ih3(this, (byte) 11), md6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new ih3(this, (byte) 12), md6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-pm.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, md6.M0(2131754096, null), new ih3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, md6.M0(2131748918, null), new ih3(this, (byte) 14), false);
            K.c0();
            K.a0(-pm.M(64.0f));
            return;
        }
        ave aveVar2 = this.resourceProvider;
        if (aveVar2 != null ? aveVar2.a() : eve.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743651;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743650;
        }
        K.b(i, md6.M0(i2, null), new ih3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, md6.M0(2131751703, null), new ih3(this, b4), false);
        K.b(R.drawable.msg_calls, md6.M0(2131752539, null), new ih3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, md6.M0(2131747874, null), new ih3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, md6.M0(2131745430, null), new ih3(this, (byte) 19), false);
        a aVar = a.a;
        if (getMessagesController().r4.D0.f) {
            K.b(R.drawable.ic_gram, md6.M0(2131742539, null), new ih3(this, (byte) 9), false);
        } else {
            mfb mfbVar = ut6.e0(yhf.w0).b;
            if (launchActivity2 != null && mfbVar != null && (arrayList = mfbVar.bots) != null && !arrayList.isEmpty()) {
                ArrayList<efb> arrayList3 = mfbVar.bots;
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    efb efbVar = arrayList3.get(i7);
                    i7++;
                    efb efbVar2 = efbVar;
                    if (efbVar2.show_in_side_menu) {
                        mh3 mh3Var2 = new mh3(this, efbVar2, launchActivity2, b3);
                        fe3 fe3Var2 = new fe3(this, efbVar2, (byte) 2);
                        ave aveVar3 = K.d;
                        if (K.e != null) {
                            int i8 = eve.z8;
                            b = b4;
                            int i9 = eve.y8;
                            f = f2;
                            c8 c8Var = new c8(0, K.d, K.e, false, false);
                            c8Var.setPadding(pm.M(18.0f), b3, pm.M(18.0f), b3);
                            boolean z = efbVar2.side_menu_disclaimer_needed;
                            String str = efbVar2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = wre.b(str);
                            }
                            Pattern pattern = ut6.X1;
                            ArrayList<gfb> arrayList4 = efbVar2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    launchActivity = launchActivity2;
                                    gfbVar = null;
                                    break;
                                }
                                gfb gfbVar2 = arrayList4.get(i10);
                                int i11 = i10 + 1;
                                gfb gfbVar3 = gfbVar2;
                                launchActivity = launchActivity2;
                                if (gfbVar3.name.equals("android_side_menu_static")) {
                                    gfbVar = gfbVar3;
                                    break;
                                } else {
                                    i10 = i11;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (gfbVar != null) {
                                i3 = size;
                                aeb e = iuh.e(gfbVar.icon, eve.W6, 1.0f, null);
                                if (e != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : eve.u0(i8, aveVar3), PorterDuff.Mode.SRC_IN);
                                }
                                vo5 b5 = vo5.b(gfbVar.icon);
                                i4 = i8;
                                fe3Var = fe3Var2;
                                aveVar = aveVar3;
                                mh3Var = mh3Var2;
                                c8Var.l(charSequence, b5, "24_24", e, efbVar2);
                                vf0 vf0Var = c8Var.h;
                                if (vf0Var != null) {
                                    vf0Var.setLayoutParams(f2i.e(24, 24, (md6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                i3 = size;
                                mh3Var = mh3Var2;
                                fe3Var = fe3Var2;
                                aveVar = aveVar3;
                                i4 = i8;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i9, i4);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : eve.u0(i4, aveVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i9);
                                }
                                c8Var.setOnClickListener(new iv5(K, mh3Var, (byte) 0));
                                c8Var.setOnLongClickListener(new u0(K, fe3Var, (byte) 4));
                                i5 = K.j0;
                                if (i5 <= 0) {
                                    c8Var.setMinimumWidth(pm.M(i5));
                                    K.r(c8Var, f2i.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, f2i.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                size = i3;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = eve.u0(i9, aveVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : eve.u0(i4, aveVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : eve.u0(i4, aveVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new iv5(K, mh3Var, (byte) 0));
                            c8Var.setOnLongClickListener(new u0(K, fe3Var, (byte) 4));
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
        float f3 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, md6.M0(2131745018, null), new ih3(this, (byte) 10), false);
        }
        c8 c8Var2 = this.s0;
        if (c8Var2 != null) {
            fwe.X(c8Var2.b, eve.Ji, getResourceProvider());
            this.s0.setOnClickListener(new sf3(this, K, (byte) 1));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !yda.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-pm.M(f3));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.K3.c() || !this.K3.getFragment().onBackPressed(z)) {
            uv5 uv5Var = this.P0;
            if (uv5Var == null) {
                sj3 sj3Var = this.D0;
                if (sj3Var == null || !sj3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.D()) {
                        if (!this.b.f) {
                            sj3 sj3Var2 = this.D0;
                            if (sj3Var2 != null && sj3Var2.getVisibility() == 0 && !this.m3) {
                                sj3 sj3Var3 = this.D0;
                                if (!sj3Var3.T && !this.r3) {
                                    ArrayList arrayList = sj3Var3.h;
                                    if (!arrayList.isEmpty() && sj3Var3.P != ((ug4) arrayList.get(0)).a) {
                                        if (z) {
                                            sj3 sj3Var4 = this.D0;
                                            ArrayList arrayList2 = sj3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                sj3Var4.i((ug4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            qi3 qi3Var = this.G1;
                            if (qi3Var == null || !qi3Var.a1()) {
                                xi3 xi3Var = this.I0;
                                if (xi3Var.S != 0 || xi3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                xi3Var.h.E0(0);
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
                        mj3 mj3Var = this.G0;
                        if (mj3Var != null && mj3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    sj3Var.setIsEditing(false);
                    m5(false);
                    return false;
                }
            } else if (z) {
                uv5Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            mj3 mj3Var2 = this.G0;
            if (mj3Var2 != null) {
                mj3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        sj3 sj3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                mj3 mj3Var = this.G0;
                if (mj3Var != null) {
                    mj3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (sj3Var = this.D0) != null && sj3Var.getVisibility() == 0 && this.r.f) {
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
            SharedPreferences g1 = rd7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                rd7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                k5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (wu2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        pm.i3(new uh3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        uv5 uv5Var = this.P0;
        if (uv5Var != null) {
            uv5Var.v();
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
                    this.K = erc.a(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = rd7.h1().getBoolean("askAboutContacts", true);
            yda.t();
        }
        jq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new f8a(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.g(jq7.r4);
            if (!this.q2) {
                this.O3.g(jq7.R4);
                this.O3.g(jq7.J4);
                this.O3.d(jq7.S2);
                this.O3.d(jq7.f2);
            }
            f8a f8aVar = this.O3;
            f8aVar.d(jq7.r);
            f8aVar.d(jq7.P2);
            f8aVar.d(jq7.Q2);
            f8aVar.d(jq7.R2);
            f8aVar.d(2);
            f8aVar.d(jq7.a0);
            f8aVar.d(jq7.N);
            f8aVar.d(jq7.J2);
            f8aVar.d(jq7.j0);
            f8aVar.d(jq7.h0);
            f8aVar.d(jq7.I);
            f8aVar.d(jq7.J);
            f8aVar.d(jq7.L);
            f8aVar.d(jq7.R0);
            f8aVar.d(jq7.u0);
            f8aVar.d(jq7.z5);
            f8aVar.d(jq7.U0);
            f8aVar.d(jq7.V1);
            f8aVar.d(jq7.k5);
            f8aVar.d(jq7.L2);
            f8aVar.d(jq7.f0);
            f8aVar.d(jq7.u1);
            f8aVar.d(jq7.h5);
            f8aVar.d(jq7.i5);
            f8aVar.d(jq7.M);
            f8aVar.d(jq7.v5);
            f8aVar.d(jq7.o5);
            this.O3.g(jq7.p0);
        }
        f8a f8aVar2 = this.O3;
        f8aVar2.d(jq7.v);
        f8aVar2.d(jq7.b5);
        f8aVar2.d(jq7.j5);
        f8aVar2.d(jq7.V);
        f8aVar2.d(jq7.U4);
        f8aVar2.d(jq7.C5);
        f8aVar2.d(jq7.E5);
        f8aVar2.d(jq7.c3);
        f8aVar2.d(jq7.g3);
        f8aVar2.d(jq7.p5);
        f8aVar2.d(jq7.E3);
        f8aVar2.d(jq7.G3);
        f8aVar2.d(jq7.b6);
        f8aVar2.d(jq7.c6);
        f8aVar2.d(jq7.W3);
        f8aVar2.d(jq7.X3);
        if (this.W0 == 0) {
            this.O3.d(jq7.I5);
            this.O3.d(jq7.R1);
        }
        F4(getAccountInstance());
        o3b S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new j9e((byte) 8), new t2b(S1, (byte) 4));
            }
        }
        getMessagesController().m3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            l83 l83Var = this.a4;
            if (l83Var.getParent() != null) {
                ((ViewGroup) l83Var.getParent()).removeView(l83Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            o3b S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            ht9 J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().h3(0, this.d3, true);
        }
        el0 a = el0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = i21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new jwd((byte) 22), new jg(a, (byte) 3));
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
        this.S3.h0();
        super.onFragmentDestroy();
        f8a f8aVar = this.O3;
        if (f8aVar != null) {
            f8aVar.c();
            this.O3 = null;
        }
        qi3 qi3Var = this.G1;
        if (qi3Var != null) {
            qi3Var.n1();
        }
        tda tdaVar = this.L2;
        if (tdaVar != null) {
            tdaVar.j();
        }
        fe3 fe3Var = this.M2;
        if (fe3Var != null) {
            pm.r(fe3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.u3.e();
        this.H2 = null;
        int i = ts1.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            qi3 qi3Var = this.G1;
            int i = 0;
            if (qi3Var == null || !qi3Var.a1()) {
                while (true) {
                    ck3[] ck3VarArr = this.i0;
                    if (i >= ck3VarArr.length) {
                        break;
                    }
                    ck3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    w31 w31Var = this.t3;
                    if (w31Var != null) {
                        w31Var.l();
                    }
                }
                mj3 mj3Var = this.G0;
                if (mj3Var != null) {
                    mj3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                ck3[] ck3VarArr2 = this.i0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                w31 w31Var2 = this.t3;
                if (w31Var2 != null) {
                    w31Var2.l();
                }
            }
            mj3 mj3Var2 = this.G0;
            if (mj3Var2 != null) {
                mj3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pm.r(this.T3);
        this.S3.h0();
        w31 w31Var = this.W;
        if (w31Var != null) {
            w31Var.b();
            this.W = null;
        }
        aj3 aj3Var = this.K3;
        if (aj3Var != null) {
            aj3Var.r = true;
            fj3 fj3Var = aj3Var.a;
            if (fj3Var != null) {
                fj3Var.onPause();
            }
        }
        uv5 uv5Var = this.P0;
        if (uv5Var != null) {
            uv5Var.v();
        }
        qi3 qi3Var = this.G1;
        if (qi3Var != null) {
            qi3Var.p1();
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
            ck3[] ck3VarArr = this.i0;
            if (i >= ck3VarArr.length) {
                return;
            }
            ck3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        xc0 xc0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (xc0Var = FilesMigrationService.e) == null) {
                    return;
                }
                xc0Var.z0();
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
                            is7.o(this.currentAccount).d0();
                            break;
                        } else {
                            tr7.z0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            uo5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            pm.h3(new uh3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = rd7.h1().edit();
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
        dk3 dk3Var;
        ck3 ck3Var;
        ni3 ni3Var;
        uw9 uw9Var;
        wb wbVar;
        super.onResume();
        E4();
        xi3 xi3Var = this.I0;
        if (xi3Var != null) {
            ArrayList arrayList = xi3Var.y;
            o3b o3bVar = xi3Var.s;
            o3bVar.l(o3bVar.g);
            o3bVar.l(o3bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                nmc x = o3bVar.x(((dh3) arrayList.get(i)).c);
                if (x != null) {
                    o3bVar.Z(x);
                }
            }
        }
        aj3 aj3Var = this.K3;
        if (aj3Var != null) {
            aj3Var.r = false;
            fj3 fj3Var = aj3Var.a;
            if (fj3Var != null) {
                fj3Var.onResume();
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
                ck3[] ck3VarArr = this.i0;
                if (i2 >= ck3VarArr.length) {
                    break;
                }
                ck3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    ck3[] ck3VarArr2 = this.i0;
                    if (i3 >= ck3VarArr2.length) {
                        break;
                    }
                    ck3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        P5(-1, false);
        qi3 qi3Var = this.G1;
        if (qi3Var != null) {
            qi3Var.q1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        mj3 mj3Var = this.G0;
        if (mj3Var != null && (uw9Var = mj3Var.h0) != null) {
            uw9Var.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || i21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                dk3Var = this;
                gu2 gu2Var = new gu2(dk3Var, z4, z2, z3, parentActivity);
                if (dk3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                pm.i3(gu2Var, j);
            } else {
                dk3Var = this;
            }
        } else {
            dk3Var = this;
            if (!dk3Var.q2 && dk3Var.b3 == 0 && dk3Var.d3 == 0 && dgi.b() && !dgi.a()) {
                if (dk3Var.getParentActivity() == null) {
                    return;
                }
                if (!rd7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
                    int i5 = eve.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, dk3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, dk3Var.getResourceProvider());
                    String M0 = md6.M0(2131746830, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.X = M0;
                    alertDialog$Builder.j(md6.M0(2131746832, null), new oh3(dk3Var, b));
                    alertDialog$Builder.g(md6.M0(2131751695, null), new o93((byte) 22));
                    dk3Var.showDialog(bfVar);
                }
            } else if (dk3Var.b3 == 0 && dk3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (dk3Var.getParentActivity() == null) {
                    return;
                }
                if (!rd7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dk3Var.getParentActivity());
                    int i6 = eve.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, dk3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, dk3Var.getResourceProvider());
                    String M02 = md6.M0(2131746846, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.X = M02;
                    alertDialog$Builder2.j(md6.M0(2131746832, null), new oh3(dk3Var, (byte) 9));
                    alertDialog$Builder2.g(md6.M0(2131751695, null), new o93((byte) 23));
                    dk3Var.showDialog(bfVar2);
                }
            }
        }
        dk3Var.n5();
        if (dk3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                ck3[] ck3VarArr3 = dk3Var.i0;
                if (i7 >= ck3VarArr3.length) {
                    break;
                }
                ck3 ck3Var2 = ck3VarArr3[i7];
                if (ck3Var2.s == 0 && ck3Var2.w == 2 && ck3Var2.c.K0() == 0 && dk3Var.F3()) {
                    dk3Var.i0[i7].c.g1(1, (int) dk3Var.R);
                }
                ck3[] ck3VarArr4 = dk3Var.i0;
                if (i7 == 0) {
                    ck3VarArr4[i7].d.getClass();
                } else {
                    ck3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        dk3Var.p5();
        dk3Var.setBulletinDelegate(new oz(dk3Var, (byte) 10));
        if (dk3Var.v3) {
            pm.a3(dk3Var.getParentActivity(), dk3Var.classGuid);
        }
        dk3Var.Q5(0, false);
        dk3Var.G5(false, true);
        dk3Var.O5(false);
        dk3Var.U2();
        dk3Var.e3();
        if (dk3Var.D0 == null || (ck3Var = dk3Var.i0[0]) == null || (ni3Var = ck3Var.d) == null) {
            return;
        }
        int i8 = ni3Var.h;
        if (i8 == 7 || i8 == 8) {
            xc7 xc7Var = dk3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (xc7Var != null) {
                dk3Var.D0.k(xc7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (yda.o() <= 0) {
            boolean z2 = i21.a;
        } else if (this.i4 && this.j4 == null) {
            i5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(eve.X5));
            O2();
            B5();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        dk3 dk3Var;
        aj3 aj3Var = this.K3;
        if (aj3Var == null || !aj3Var.c()) {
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
        if (!z && (dk3Var = this.c3) != null) {
            dk3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        aj3 aj3Var = this.K3;
        if (aj3Var == null || !aj3Var.c()) {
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
        mj3 mj3Var = this.G0;
        if ((mj3Var != null && mj3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        mj3 mj3Var2 = new mj3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new lj3(this));
        this.G0 = mj3Var2;
        this.glassEngine.c(mj3Var2);
        ((wj3) this.fragmentView).addView(this.G0, this.F0);
        mj3 mj3Var3 = this.G0;
        mj3Var3.h0.Y = new ki3(this);
        mj3Var3.o0.setOnItemClickListener(new oh3(this, b3));
        this.G0.t0.setOnItemClickListener(new oh3(this, b));
        this.G0.A0.setOnItemClickListener(new ph3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new oh3(this, b2));
        this.G0.e0.setOnItemClickListener(new oh3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new ri3(this));
        this.G0.setFilteredSearchViewDelegate(new oh3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        kzg.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void p5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = md6.M0(2131748961, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.M0(2131748962, null));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    alertDialog$Builder.j(md6.M0(2131749192, null), new oh3(this, (byte) 5));
                    showDialog(bfVar, new kh3(this, (byte) 1));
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
                ck3[] ck3VarArr = this.i0;
                if (i >= ck3VarArr.length) {
                    break;
                }
                ck3VarArr[i].d.getClass();
                i++;
            }
        }
        yh5 yh5Var = this.t0;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        yh5 yh5Var2 = this.u0;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
        w31.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new is1((byte) 1, parentActivity, this);
            FrameLayout.LayoutParams d = f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            wj3 wj3Var = (wj3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            wj3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.l0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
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
        eub c1;
        ValueAnimator valueAnimator;
        int i2;
        ck3[] ck3VarArr;
        float max;
        sj3 sj3Var;
        ye0 ye0Var;
        H2(j, view);
        boolean D = this.actionBar.D();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!D) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof h37)) {
                    this.actionBar.setBackButtonDrawable(new ye0(false));
                }
            } else {
                o3(null);
            }
            pm.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(eve.X5));
            this.actionBar.W(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.D() && !this.actionBar.E(null))) {
                v3 = getMessagesController().Y0(this.b3);
            } else if (S3(this.i0[0])) {
                xc7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    krb krbVar = (krb) arrayList2.get(i4);
                    if (!(krbVar instanceof asb) && z3.j.get(krbVar.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = krbVar.id;
                        if (pth.B(j2) && (c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = c1.user_id;
                        }
                        if (z3.b(getAccountInstance(), j2, krbVar, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.i0 != null) {
                        int i5 = 0;
                        while (true) {
                            ck3[] ck3VarArr2 = this.i0;
                            if (i5 >= ck3VarArr2.length) {
                                break;
                            }
                            ck3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = rd7.A5;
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
                    ck3VarArr = this.i0;
                    if (i2 < ck3VarArr.length) {
                        break;
                    }
                    ck3 ck3Var = ck3VarArr[i2];
                    if (ck3Var != null) {
                        ck3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, pm.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new wh3(this, max, (byte) 0));
                this.A3.addListener(new hj3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(q33.f);
                this.A3.setDuration(200L);
                this.A3.start();
                sj3Var = this.D0;
                if (sj3Var != null) {
                    sj3Var.c(eve.pi, eve.oi, eve.ni, eve.qi, eve.q8);
                }
                ye0Var = this.j1;
                if (ye0Var != null) {
                    ye0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                v3 = v3(this.currentAccount, this.i0[0].s, this.b3, this.X1);
            }
            int size2 = v3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                krb krbVar2 = (krb) v3.get(i8);
                if (!(krbVar2 instanceof asb)) {
                    if (!P3(krbVar2)) {
                        if (!getMessagesController().K2(krbVar2.id, false)) {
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
                ck3VarArr = this.i0;
                if (i2 < ck3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, pm.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new wh3(this, max, (byte) 0));
            this.A3.addListener(new hj3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(q33.f);
            this.A3.setDuration(200L);
            this.A3.start();
            sj3Var = this.D0;
            if (sj3Var != null) {
            }
            ye0Var = this.j1;
            if (ye0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        z5(false);
        this.m1.a(arrayList.size(), z);
    }

    public final void r3(final long j, final long j2, boolean z, final n6f n6fVar) {
        jlb jlbVar;
        w8d w8dVar;
        String M0;
        String b0;
        String M02;
        xvb g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (pth.D(j)) {
                    w8d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (!b2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    w8dVar = b2;
                    jlbVar = null;
                } else {
                    jlb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (!lc2.N(O0) || !lc2.w(1, O0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    jlbVar = O0;
                    w8dVar = null;
                }
                bf bfVar = new bf(3, null, getParentActivity());
                t7e t7eVar = new t7e();
                t7eVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(t7eVar, new fi3(this, bfVar, w8dVar, jlbVar, j, t7eVar));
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
                    arrayList.add(gg7.a(j, j2));
                    if (this.H2.s(this, arrayList, null, false, this.O2, this.P2, this.Q2, n6fVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable ge2Var = new ge2((Object) this, j, (Object) new j50((Object) this, j, j2, (Object) n6fVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    w5(getMessagesController().O0(Long.valueOf(-j)), ge2Var, null);
                    return;
                }
                w8d b22 = getMessagesController().b2(Long.valueOf(j));
                w8d b23 = getMessagesController().b2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = md6.a0(null, null, 2131754027, hif.k(b22, true), hif.k(b23, true));
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = a0;
                bfVar2.X = TextUtils.concat(pm.X2(md6.a0(null, null, 2131754028, hif.k(b22, true), hif.k(b23, true))));
                alertDialog$Builder.j(md6.a0("Send", null, 2131745163, new Object[0]), new ql2(ge2Var, (byte) 24));
                alertDialog$Builder.g(md6.a0("Cancel", null, 2131752532, new Object[0]), new d7a((byte) 7));
                showDialog(bfVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (pth.B(j)) {
                    w8d b24 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (b24 == null) {
                        return;
                    }
                    M0 = md6.M0(2131745119, null);
                    b0 = md6.b0(this.k2, hif.r(b24));
                    M02 = md6.M0(2131745163, null);
                } else if (!pth.D(j)) {
                    jlb O02 = getMessagesController().O0(Long.valueOf(-j));
                    if (O02 == null) {
                        return;
                    }
                    String str = O02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(O02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = md6.M0(2131754359, null);
                        b0 = md6.b0(this.m2, str);
                        M02 = md6.M0(2131754479, null);
                    } else {
                        M0 = md6.M0(2131745119, null);
                        b0 = md6.b0(this.l2, str);
                        M02 = md6.M0(2131745163, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = md6.M0(2131745119, null);
                    b0 = md6.b0(this.l2, md6.M0(2131745430, null));
                    M02 = md6.M0(2131745163, null);
                } else {
                    w8d b25 = getMessagesController().b2(Long.valueOf(j));
                    if (b25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = md6.M0(2131745119, null);
                    b0 = md6.b0(this.k2, hif.r(b25));
                    M02 = md6.M0(2131745163, null);
                }
                bf bfVar3 = alertDialog$Builder2.a;
                bfVar3.V = M0;
                bfVar3.X = pm.X2(b0);
                alertDialog$Builder2.j(M02, new te() { // from class: gi3
                    @Override // te
                    public final void r(bf bfVar4, int i2) {
                        dk3.this.r3(j, j2, false, n6fVar);
                    }
                });
                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                if (showDialog(bfVar3) == null) {
                    bfVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        rd7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        A5();
    }

    public final void r5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        pm.F3(i, view, null);
        yx0.H.a();
        String r = j >= 0 ? hif.r(rd7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
        (getMessagesController().R3() ? d41.b0(this).Q(R.raw.star_premium_2, 36, pm.X2(md6.a0(null, null, 2131743111, r))) : d41.b0(this).K(R.raw.star_premium_2, pm.X2(md6.a0(null, null, 2131743111, r)), md6.M0(2131743110, null), new uh3(this, (byte) 3))).j();
    }

    public final void s3(Canvas canvas, int i) {
        hm5 hm5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (hm5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) hm5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        rd7.w1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
        A5();
    }

    public final void s5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.i0;
            if (i >= ck3VarArr.length) {
                return;
            }
            if (z) {
                ck3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        xi3 xi3Var = this.I0;
        if (xi3Var != null) {
            if (!this.K0 || z) {
                xi3Var.setVisibility(8);
            } else {
                xi3Var.setVisibility(0);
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
        bj3 bj3Var;
        cn cnVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (bj3Var = this.Q0) != null && (bj3Var.getContentView() instanceof d1a)) {
            nka titleTextView = this.actionBar.getTitleTextView();
            d1a d1aVar = (d1a) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                cnVar = this.I3;
            }
            cnVar = null;
            d1aVar.x(cnVar, titleTextView);
        }
        xi3 xi3Var = this.I0;
        if (xi3Var != null) {
            xo xoVar = xi3Var.a0;
            xi3Var.b0.a(i == 2131751728 ? pm.J2(md6.M0(2131743462, null), true, pm.M(2.6666667f), pm.M(2.0f)) : null, true);
            if (str != null) {
                xi3Var.k0 = true;
                if (xi3Var.l0 != i) {
                    xi3Var.l0 = i;
                    xoVar.c(md6.M0(i, str), !md6.a0, true);
                }
            } else {
                xi3Var.k0 = false;
                xi3Var.l0 = 0;
                xoVar.c(xi3Var.j0, !md6.a0, true);
            }
            xi3Var.a.a(xi3Var.k0, true);
            xi3Var.P0.h0(xoVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.i0;
            if (i >= ck3VarArr.length) {
                return;
            }
            int childCount = ck3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof fg3) {
                        fg3 fg3Var = (fg3) childAt;
                        if (fg3Var.getDialogId() == j) {
                            fg3Var.Y(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void t4(wmc wmcVar) {
        rd7.w1(this.currentAccount).A4(0L, wmcVar.suggestion);
        A5();
    }

    public final void t5(boolean z, boolean z2) {
        u5(z, false, z2, false);
    }

    public final /* synthetic */ void u4() {
        rd7.w1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
        mj3 mj3Var;
        boolean z6;
        rrf rrfVar;
        jlb jlbVar;
        aj3 aj3Var;
        mj3 mj3Var2;
        mj3 mj3Var3;
        float f;
        xi3 xi3Var;
        mj3 mj3Var4;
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
                    mj3Var = this.G0;
                    if (mj3Var != null) {
                        mj3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    rrfVar = this.e0;
                    if (rrfVar != null && mj3Var != null && !z5 && this.d3 == 0) {
                        rrf m = mj3Var.m(-2, false);
                        this.e0 = m;
                        this.d0.addView(m, 0, f2i.e(-1, -1, jq7.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        pm.F2(rrfVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((wj3) this.fragmentView).getKeyboardHeight());
                        mj3 mj3Var5 = this.G0;
                        mj3Var5.G0.clear();
                        mj3Var5.L();
                    }
                    jlbVar = this.e3;
                    if (jlbVar == null) {
                        ei4 ei4Var = new ei4(R.drawable.search_users_filled, 4, pth.t(jlbVar));
                        ei4Var.f = this.e3;
                        I2(ei4Var);
                    } else if (this.b3 != 0 && ((aj3Var = this.K3) == null || !aj3Var.c())) {
                        I2(new ei4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            mj3Var = this.G0;
            if (mj3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            rrfVar = this.e0;
            if (rrfVar != null) {
            }
            if (this.d0 != null) {
                pm.F2(rrfVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            jlbVar = this.e3;
            if (jlbVar == null) {
            }
        } else {
            C5(false, z7);
        }
        if (z7 && (mj3Var4 = this.G0) != null && mj3Var4.h0.M()) {
            pm.l3(getParentActivity(), this.classGuid);
        } else {
            pm.a3(getParentActivity(), this.classGuid);
        }
        if (!z && (xi3Var = this.I0) != null && this.K0) {
            xi3Var.setVisibility(0);
        }
        Object[] objArr = yda.o() == 0 || !a3i.e(32768);
        if (z7) {
            if (z) {
                mj3 mj3Var6 = this.G0;
                if (mj3Var6 != null) {
                    mj3Var6.setVisibility(0);
                    mj3 mj3Var7 = this.G0;
                    mj3Var7.setPosition(0);
                    if (mj3Var7.h0.b() > 0) {
                        mj3Var7.i0.g1(0, 0);
                    }
                    h66 h66Var = mj3Var7.n0;
                    if (h66Var != null) {
                        h66Var.g1(0, 0);
                    }
                    h66 h66Var2 = mj3Var7.s0;
                    if (h66Var2 != null) {
                        h66Var2.g1(0, 0);
                    }
                    h66 h66Var3 = mj3Var7.z0;
                    if (h66Var3 != null) {
                        h66Var3.g1(0, 0);
                    }
                    mj3Var7.h.clear();
                }
                D5(true, null, null, false, false);
                rrf rrfVar2 = this.e0;
                if (rrfVar2 != null) {
                    rrfVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            mj3 mj3Var8 = this.G0;
            if (mj3Var8 != null) {
                fwe.h(eve.X5, getResourceProvider(), mj3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            ck3 ck3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(ck3Var, (Property<ck3, Float>) property, z ? 0.0f : 1.0f));
            ck3[] ck3VarArr = this.i0;
            if (objArr == true) {
                ck3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(ck3VarArr[0], (Property<ck3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<ck3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            aj3 aj3Var2 = this.K3;
            if (aj3Var2 != null) {
                aj3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<aj3, Float>) property, z ? 0.0f : 1.0f));
            }
            mj3 mj3Var9 = this.G0;
            if (mj3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(mj3Var9, (Property<mj3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = pm.M(81.0f) + this.R + pm.M(48.0f);
                    mj3 mj3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(mj3Var10, this.M3, f, M));
                }
                mj3 mj3Var11 = this.G0;
                if (objArr == true) {
                    mj3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(mj3Var11, (Property<mj3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<mj3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                G5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new lh3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(q33.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new ej3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            ck3[] ck3VarArr2 = this.i0;
            if (z) {
                ck3VarArr2[0].a.i1();
            } else {
                zj3 zj3Var = ck3VarArr2[0].a;
                if (zj3Var.k1) {
                    zj3Var.k1 = false;
                    zj3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            ck3[] ck3VarArr3 = this.i0;
            if (objArr == true) {
                ck3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                ck3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            mj3 mj3Var12 = this.G0;
            if (mj3Var12 != null) {
                mj3Var12.setAlpha(z ? 1.0f : 0.0f);
                mj3 mj3Var13 = this.G0;
                if (objArr == true) {
                    mj3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    mj3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            rj3 rj3Var = this.b0;
            if (rj3Var != null) {
                rj3Var.setTranslationY(B3() + (z ? -pm.M(36.0f) : 0));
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
        if (i2 >= 0 && (mj3Var3 = this.G0) != null) {
            mj3Var3.setPosition(mj3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (mj3Var2 = this.G0) != null) {
            mj3Var2.setPosition((mj3Var2.w0 ? 1 : 0) + 5);
            K5(true);
        }
        i3();
        A5();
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
        rd7 w1 = rd7.w1(l5.a(i).a);
        xj6 xj6Var = w1.W;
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
                arrayList8.add(new yj3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new yj3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    krb krbVar = (krb) arrayList7.get(i4);
                    if ((this.D2 && lc2.U(i, -krbVar.id)) || (this.A2 && (lc2.m0(i, -krbVar.id) || !lc2.S(i, -krbVar.id)))) {
                        if (r9) {
                            arrayList8.add(new yj3(2));
                            r9 = false;
                        }
                        arrayList8.add(krbVar);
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
            xc7 xc7Var = w1.Q[i2 != 7 ? 1 : 0];
            return xc7Var == null ? w1.Y0(i3) : this.W0 == 3 ? xc7Var.l : xc7Var.k;
        }
        if (i2 == 9) {
            return w1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            w8d b2 = w1.b2(Long.valueOf(this.L));
            erc ercVar = this.K;
            if (ercVar instanceof irc) {
                ConcurrentHashMap concurrentHashMap = w1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    krb krbVar2 = (krb) obj;
                    if (I4(getMessagesController().b2(Long.valueOf(krbVar2.id)))) {
                        arrayList9.add(krbVar2);
                    }
                }
                for (w8d w8dVar : concurrentHashMap.values()) {
                    if (w8dVar != null && !xj6Var.d(w8dVar.id) && I4(w8dVar)) {
                        yrb yrbVar = new yrb();
                        umc umcVar = new umc();
                        yrbVar.peer = umcVar;
                        long j2 = w8dVar.id;
                        umcVar.user_id = j2;
                        yrbVar.id = j2;
                        arrayList9.add(yrbVar);
                    }
                }
            } else {
                boolean z3 = ercVar instanceof grc;
                if (z3 || (ercVar instanceof frc)) {
                    ConcurrentHashMap concurrentHashMap2 = w1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        krb krbVar3 = (krb) obj2;
                        if (H4(getMessagesController().O0(Long.valueOf(-krbVar3.id)), b2)) {
                            arrayList9.add(krbVar3);
                        }
                    }
                    for (jlb jlbVar : concurrentHashMap2.values()) {
                        if (jlbVar != null && !xj6Var.d(-jlbVar.id) && H4(jlbVar, b2)) {
                            yrb yrbVar2 = new yrb();
                            if (lc2.T(jlbVar)) {
                                qmc qmcVar = new qmc();
                                yrbVar2.peer = qmcVar;
                                j = jlbVar.id;
                                qmcVar.channel_id = j;
                            } else {
                                smc smcVar = new smc();
                                yrbVar2.peer = smcVar;
                                j = jlbVar.id;
                                smcVar.chat_id = j;
                            }
                            yrbVar2.id = -j;
                            arrayList9.add(yrbVar2);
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
                krb krbVar4 = (krb) obj3;
                w8d b22 = w1.b2(Long.valueOf(krbVar4.id));
                if (b22 != null && !hif.z(b22)) {
                    if (!r9) {
                        if (b22.bot) {
                            if (this.F2) {
                                if (hif.D(b22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (hif.D(b22)) {
                            }
                        }
                        this.c4.add(krbVar4);
                    } else if (!hif.C(b22.id) && !rd7.O2(b22)) {
                        this.c4.add(krbVar4);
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
                krb krbVar5 = (krb) obj4;
                jlb O0 = w1.O0(Long.valueOf(-krbVar5.id));
                if (O0 != null && !lc2.V(O0)) {
                    if (r9) {
                        if (lc2.n0(O0)) {
                            this.c4.add(krbVar5);
                        }
                    } else if (w1.x(krbVar5)) {
                        this.c4.add(krbVar5);
                    }
                }
            }
        } else if (z2 || this.B2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                krb krbVar6 = (krb) obj5;
                jlb O02 = w1.O0(Long.valueOf(-krbVar6.id));
                if (O02 != null && !lc2.V(O02)) {
                    if (r9) {
                        if (lc2.n0(O02)) {
                            this.c4.add(krbVar6);
                        }
                    } else if (w1.x(krbVar6)) {
                        if (this.C2) {
                            if (!lc2.n0(O02)) {
                                this.c4.add(krbVar6);
                            }
                        }
                        if (this.B2 && lc2.n0(O02)) {
                            this.c4.add(krbVar6);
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
                krb krbVar7 = (krb) obj6;
                jlb O03 = w1.O0(Long.valueOf(-krbVar7.id));
                if (r9) {
                    if (O03 instanceof mob) {
                        this.c4.add(krbVar7);
                    }
                } else if (w1.x(krbVar7)) {
                    this.c4.add(krbVar7);
                }
            }
        }
        rd7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.z4);
        }
        return this.c4;
    }

    public final void v4(m7g m7gVar) {
        ArrayList arrayList = (ArrayList) m7gVar.d;
        if (arrayList.size() != 1) {
            mz4.c1(false, m7gVar);
            return;
        }
        h05 h05Var = new h05(getParentActivity(), this.currentAccount, ((w8d) arrayList.get(0)).id, null, null);
        h05Var.W0(true);
        showDialog(h05Var);
    }

    public final void v5() {
        int i;
        int i2;
        if (this.Q0 != null || yda.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            u0a[] u0aVarArr = new u0a[1];
            w8d f = yhf.h(yhf.w0).f();
            nka titleTextView = this.actionBar.getTitleTextView();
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
            p0 p0Var = new p0(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), u0aVarArr);
            if (f != null && pth.g(f.emoji_status) > 0) {
                p0Var.setExpireDateHint(pth.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                p0Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                p0Var.setSelected(drawable2 instanceof en ? Long.valueOf(((en) drawable2).h()) : null);
            }
            p0Var.setSaveState(1);
            p0Var.x(this.I3, titleTextView);
            bj3 bj3Var = new bj3(this, p0Var);
            this.Q0 = bj3Var;
            u0aVarArr[0] = bj3Var;
            bj3Var.showAsDropDown(this.actionBar, pm.M(16.0f), i2, 48);
            u0aVarArr[0].a();
        }
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        el0 a = el0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        m7g m7gVar = a.c;
        if (m7gVar != null && !set.contains((String) m7gVar.b)) {
            set.add((String) a.c.b);
            SharedPreferences.Editor edit = rd7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            jq7.f(i).k(jq7.p5, new Object[0]);
        }
        rd7.w1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        A5();
        w31 G = d41.b0(this).G(R.raw.gift, 4, md6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0063, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [dk3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w5(jlb jlbVar, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        w8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        boolean V = lc2.V(jlbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = md6.a0(null, null, 2131754027, jlbVar.title, hif.k(b2, true));
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a02;
        SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, 2131754028, jlbVar.title, hif.k(b2, true)));
        ?? r10 = "";
        if (!this.K.bot_participant || getMessagesController().D2(jlbVar, b2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = md6.a0(null, null, 2131754030, hif.k(b2, true), jlbVar.title);
        } else {
            String k = hif.k(b2, true);
            String str = jlbVar.title;
            klb klbVar = this.K.bot_admin_rights;
            int i = sc9.c;
            ArrayList arrayList = new ArrayList();
            if (klbVar.change_info) {
                s98.m(1, V ? md6.M0(2131751247, null) : md6.M0(2131751246, null), arrayList);
            }
            if (klbVar.post_messages && V) {
                s98.m(1, md6.M0(2131751235, null), arrayList);
            }
            if (klbVar.edit_messages && V) {
                s98.m(1, md6.M0(2131751242, null), arrayList);
            }
            if (klbVar.delete_messages) {
                s98.m(1, md6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (klbVar.ban_users && !V) {
                s98.m(1, md6.M0(2131751251, null), arrayList);
            }
            if (klbVar.invite_users) {
                s98.m(1, md6.M0(2131751253, null), arrayList);
            }
            if (klbVar.pin_messages && !V) {
                s98.m(1, md6.M0(2131751236, null), arrayList);
            }
            if (klbVar.add_admins) {
                s98.m(1, md6.M0(2131751254, null), arrayList);
            }
            if (klbVar.anonymous && !V) {
                s98.m(1, md6.M0(2131751226, null), arrayList);
            }
            if (klbVar.manage_call) {
                s98.m(1, md6.M0(2131744309, null), arrayList);
            }
            if (klbVar.manage_topics && !V) {
                s98.m(1, md6.M0(2131748298, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((tc9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((tc9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = md6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", pm.X2(a0));
        bfVar.X = TextUtils.concat(X2, charSequence);
        alertDialog$Builder.j(md6.a0("Send", null, 2131745163, new Object[0]), new gg(runnable, (byte) 7));
        alertDialog$Builder.g(md6.a0("Cancel", null, 2131752532, new Object[0]), new gg(runnable2, (byte) 8));
        showDialog(bfVar);
    }

    @Override // cl6
    public final void x() {
        Z4(true, true);
    }

    public final int x3() {
        if (!this.O) {
            return pm.M(48.0f);
        }
        return pm.M(48.0f) + pm.M(81.0f);
    }

    public final void x4(TLObject tLObject, x8d x8dVar, wfb wfbVar, bvb bvbVar) {
        String str;
        if (dja.b(xfb.b, tLObject)) {
            w31 I = d41.b0(this).I(R.raw.gift, md6.M0(2131746389, null), md6.M0(2131746388, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (x8dVar != null) {
            int i = x8dVar.flags2;
            if (wfbVar == null) {
                x8dVar.flags2 = i & (-33);
            } else {
                x8dVar.flags2 = i | 32;
            }
            x8dVar.birthday = wfbVar;
            getMessagesStorage().r2(x8dVar, false);
        }
        if (bvbVar == null || (str = bvbVar.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            sr2.u(null, 2131743230, d41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = md6.M0(2131746385, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131746386, null);
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            showDialog(bfVar);
        }
    }

    public final void x5(boolean z) {
        ck3[] ck3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            ck3VarArr = this.i0;
            if (i2 >= ck3VarArr.length) {
                break;
            }
            ck3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || ck3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = ck3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().V0().size()) {
            return;
        }
        xc7 xc7Var = (xc7) getMessagesController().V0().get(this.i0[c].h);
        boolean d = xc7Var.d();
        ck3[] ck3VarArr2 = this.i0;
        if (d) {
            ck3 ck3Var = ck3VarArr2[c];
            ck3Var.s = this.W0;
            zj3 zj3Var = ck3Var.a;
            int i4 = zj3.F3;
            zj3Var.M1();
        } else {
            if (ck3VarArr2[c ^ 1].s == 7) {
                ck3VarArr2[c].s = 8;
            } else {
                ck3VarArr2[c].s = 7;
            }
            ck3VarArr2[c].a.setScrollEnabled(true);
            rd7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            xc7[] xc7VarArr = messagesController.Q;
            xc7 xc7Var2 = xc7VarArr[c2];
            if (xc7Var2 != xc7Var) {
                xc7VarArr[c2] = xc7Var;
                int i5 = c2 ^ 1;
                if (xc7VarArr[i5] == xc7Var) {
                    xc7VarArr[i5] = null;
                }
                if (xc7VarArr[c2] != null) {
                    messagesController.m5(null);
                } else if (xc7Var2 != null) {
                    xc7Var2.k.clear();
                    xc7Var2.l.clear();
                }
            }
        }
        ck3[] ck3VarArr3 = this.i0;
        if (ck3VarArr3.length > 1) {
            ck3VarArr3[1].I = xc7Var.p;
        }
        ck3 ck3Var2 = ck3VarArr3[c];
        ni3 ni3Var = ck3Var2.d;
        ni3Var.h = ck3Var2.s;
        ni3Var.f();
        ck3 ck3Var3 = this.i0[c];
        ji3 ji3Var = ck3Var3.c;
        if (ck3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        ji3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    public final int y3() {
        if (this.O) {
            return pm.M(81.0f);
        }
        return 0;
    }

    public final void y4(wfb wfbVar) {
        wfb wfbVar2;
        azd azdVar = new azd();
        azdVar.birthday = wfbVar;
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            wfbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = wfbVar;
        } else {
            wfbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(azdVar, new to0((Object) this, (Object) c2, (Object) wfbVar2, (byte) 21), 1024);
        rd7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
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
        vv9 vv9Var = this.d0;
        float measuredHeight = (vv9Var == null || vv9Var.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? pm.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + vd4.A(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        rj3 rj3Var = this.b0;
        float M2 = pm.M(4.0f) * ((rj3Var == null || rj3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        sj3 sj3Var = this.D0;
        if (sj3Var != null) {
            sj3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + pm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        gk3 gk3Var = this.O1;
        if (gk3Var != null) {
            gk3Var.setTranslationY(pm.V1(f3 - M2, (-pm.M(3.0f)) - (this.e0 == null ? pm.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        fk3 fk3Var = this.P1;
        if (fk3Var != null) {
            fk3Var.setTranslationY(f10 - M2);
            float Y1 = pm.Y1(Math.min(f6, f4), pm.M(7.0f), pm.M(50.0f));
            fk3 fk3Var2 = this.P1;
            float min = Math.min(pm.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = fk3Var2.b;
            if (fk3Var2.e != Y1 || fk3Var2.f != min) {
                fk3Var2.e = Y1;
                fk3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = fk3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                fk3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    public final xc7 z3(ck3 ck3Var) {
        if (ck3Var == null) {
            return null;
        }
        int i = ck3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[ck3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        rd7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        A5();
        w31 K = d41.b0(this).K(R.raw.chats_infotip, md6.M0(2131753668, null), md6.M0(2131745018, null), new ih3(this, (byte) 4));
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
        sj3 sj3Var;
        ug4 e;
        sj3 sj3Var2;
        ug4 e2;
        w8d b2;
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
            krb krbVar = (krb) getMessagesController().W.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (krbVar != null) {
                long j2 = krbVar.id;
                boolean P3 = P3(krbVar);
                boolean z3 = krbVar.unread_count != 0 || krbVar.unread_mark;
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
                if (this.b3 == 1 || krbVar.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && krbVar.community_id == 0 && j2 != 777000 && !getMessagesController().K2(j2, false)) {
                    i5++;
                }
                if (krbVar.community_id != 0) {
                    i3++;
                }
                if (!pth.D(j2) || j2 == j || j2 == 489000 || rd7.O2(getMessagesController().b2(Long.valueOf(j2)))) {
                    i7++;
                } else if (tm6.z("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (pth.x(krbVar)) {
                    jlb O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (getMessagesController().K2(krbVar.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = rd7.A5;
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
                        } else if (lc2.t0(O0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = pth.y(krbVar.id);
                    if (y) {
                        getMessagesController().O0(Long.valueOf(-krbVar.id));
                    }
                    if (pth.B(krbVar.id)) {
                        eub c1 = getMessagesController().c1(Integer.valueOf((int) (krbVar.id & 4294967295L)));
                        b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : new jad();
                    } else {
                        b2 = (y || !pth.D(krbVar.id)) ? null : getMessagesController().b2(Long.valueOf(krbVar.id));
                    }
                    if (b2 != null && b2.bot) {
                        int i10 = rd7.A5;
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
                    c8Var3.setText(md6.M0(2131752011, null));
                } else {
                    c8Var3.setText(md6.M0(2131752012, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.v1;
        if (c8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = md6.M0(2131743266, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                sj3 sj3Var3 = this.D0;
                if (sj3Var3 == null || sj3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = md6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                sj3 sj3Var4 = this.D0;
                if (sj3Var4 == null || sj3Var4.getVisibility() != 0) {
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
                sj3 sj3Var5 = this.D0;
                if (sj3Var5 == null || sj3Var5.getVisibility() != 0) {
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
            sj3 sj3Var6 = this.D0;
            boolean z4 = sj3Var6 == null || sj3Var6.getVisibility() != 0 || ((e2 = (sj3Var2 = this.D0).e()) != null && e2.a == sj3Var2.P);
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
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (sj3Var = this.D0).e()) != null && e.a == sj3Var.P) {
                            int i13 = qh4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                xc7 xc7Var = (xc7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!qh4.z0(this, xc7Var, arrayList6, true, true).isEmpty() && !xc7Var.d()) {
                                    arrayList4.add(xc7Var);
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
                    this.q1.setContentDescription(md6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(md6.M0(2131752098, null));
                }
                c8Var = this.x1;
                if (c8Var != 0) {
                    if (this.S2 != 0) {
                        c8Var.k(md6.M0(2131748287, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        c8Var.k(md6.M0(2131748286, r5), R.drawable.msg_markunread, r5);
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
                    this.p1.setContentDescription(md6.M0(2131746768, null));
                    this.s1.setText(md6.M0(2131751376, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(md6.M0(2131743196, null));
                    this.s1.setText(md6.M0(2131751375, null));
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

    @Override // cl6
    public final void J() {
    }
}
