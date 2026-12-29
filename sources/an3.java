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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class an3 extends e implements ax7, wp4, lc4, xq6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final ij3 K4 = new ij3((byte) 1);
    public static float L4;
    public o02 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final kn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final kn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public uk3 C4;
    public om3 D0;
    public ub2 D1;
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
    public im3 G0;
    public kl3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public gsa H0;
    public ml3 H1;
    public um3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public rl3 I0;
    public r7 I1;
    public ArrayList I2;
    public an I3;
    public boolean J;
    public bn3 J0;
    public final TextPaint J1;
    public String J2;
    public lo J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public il3 K1;
    public CharSequence K2;
    public ul3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public voa L2;
    public final jl3 L3;
    public ValueAnimator M;
    public float M0;
    public il3 M1;
    public ah3 M2;
    public final jl3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public zd3 N3;
    public boolean O;
    public ub O0;
    public dn3 O1;
    public boolean O2;
    public zia O3;
    public boolean P;
    public h16 P0;
    public cn3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public wl3 Q0;
    public m9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public zn3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public q7f S1;
    public int S2;
    public final zzf S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final ok3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public iq2 V1;
    public int V2;
    public boolean V3;
    public o41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final ok3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ze Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public g58 a1;
    public boolean a2;
    public boolean a3;
    public eb3 a4;
    public final fo0 b;
    public nm3 b0;
    public yi3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fo0 c;
    public p6a c0;
    public yi3 c1;
    public TLObject c2;
    public an3 c3;
    public ArrayList c4;
    public final fo0 d;
    public d6a d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fo0 e;
    public pjf e0;
    public boolean e1;
    public int e2;
    public bxb e3;
    public CharSequence e4;
    public final fo0 f;
    public nm4 f0;
    public final ArrayList f1;
    public boolean f2;
    public dxb f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public cg0 g3;
    public float g4;
    public final fo0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public sd0 h3;
    public boolean h4;
    public zm3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public r7 j0;
    public ff0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public r7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public qu5 k4;
    public eu3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fo0 n;
    public r7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public o41 n4;
    public r7 o0;
    public r7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public r7 p0;
    public r7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public r7 q0;
    public r7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final fo0 r;
    public j79 r0;
    public r7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fo0 s;
    public a8 s0;
    public a8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public an5 t0;
    public a8 t1;
    public String t2;
    public o41 t3;
    public int t4;
    public an5 u0;
    public a8 u1;
    public final bn7 u2;
    public final cp u3;
    public final ju3 u4;
    public boolean v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final e75 v4;
    public final j4g w;
    public boolean w0;
    public a8 w1;
    public boolean w2;
    public boolean w3;
    public final e75 w4;
    public boolean x;
    public ru4 x0;
    public a8 x1;
    public boolean x2;
    public boolean x3;
    public final a75 x4;
    public int y;
    public ru4 y0;
    public a8 y1;
    public boolean y2;
    public boolean y3;
    public final kn0 y4;
    public w61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final kn0 z4;

    public an3(Bundle bundle) {
        super(bundle);
        kn0 kn0Var;
        kn0 kn0Var2;
        kn0 kn0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        i63 i63Var = i63.h;
        this.b = new fo0(1, this, i63Var, 350L, false);
        this.c = new fo0(2, this, i63Var, 350L, false);
        this.d = new fo0(3, this, i63Var, 350L, false);
        this.e = new fo0(4, this, i63Var, 350L, false);
        this.f = new fo0(5, this, i63Var, 350L, false);
        this.h = new fo0(6, this, i63Var, 350L, false);
        this.n = new fo0(7, this, i63Var, 350L, false);
        this.r = new fo0(8, this, i63Var, 350L, false);
        this.s = new fo0(9, this, i63Var, 350L, false);
        this.w = new j4g(new ok3(this, (byte) 7));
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
        this.u2 = new bn7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new cp((int[]) null);
        this.L3 = new jl3(this, (byte) 0);
        this.M3 = new jl3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ve4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new zzf(new bs3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new xf(i2, (byte) 6));
        this.T3 = new ok3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new ok3(this, (byte) 9);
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
        a75 d = this.glassEngine.d(new ik3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            ju3 ju3Var = new ju3(false);
            this.u4 = ju3Var;
            e75 e75Var = new e75(d);
            this.w4 = e75Var;
            e75Var.f = d;
            e75Var.d = ju3Var;
            e75Var.e = -2;
            e75 e75Var2 = new e75(null);
            this.v4 = e75Var2;
            e75Var2.f = d;
            e75Var2.d = ju3Var;
            e75Var2.e = -3;
            kn0Var2 = new kn0(e75Var, e75Var, e75Var);
            this.A4 = kn0Var2;
            kn0Var2.k = true;
            int M = tuh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var2.d = M;
            kn0Var2.e = M;
            kn0Var = new kn0(e75Var2, e75Var2, e75Var2);
            this.y4 = kn0Var;
            kn0Var.k = true;
            int M2 = nm.M(48.0f);
            kn0Var.d = M2;
            kn0Var.e = M2;
            kn0Var3 = new kn0(e75Var2, e75Var2, e75Var2);
            this.z4 = kn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            kn0Var = new kn0(d, d, d);
            this.y4 = kn0Var;
            kn0Var2 = new kn0(d, d, d);
            this.A4 = kn0Var2;
            kn0Var3 = new kn0(d, d, d);
            this.z4 = kn0Var3;
        }
        kn0 kn0Var4 = new kn0(d, d, d);
        this.B4 = kn0Var4;
        d65 d65Var = this.glassEngine;
        kn0Var2.j = d65Var;
        kn0Var.j = d65Var;
        kn0Var3.j = d65Var;
        kn0Var4.j = d65Var;
    }

    public static void F4(j5 j5Var) {
        SharedPreferences.Editor editor;
        int i = j5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        mk7 w1 = mk7.w1(i);
        byte b = 7;
        byte b2 = 1;
        byte b3 = 0;
        if (w1.p2 == 0 && !w1.getUserConfig().W) {
            SharedPreferences sharedPreferences = mk7.w1(w1.currentAccount).c4;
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
                pnd pndVar = new pnd();
                if (i2 == 0) {
                    pndVar.peer = new u7c(b2);
                } else if (i2 == 1) {
                    pndVar.peer = new u7c((byte) 2);
                } else {
                    pndVar.peer = new u7c(b3);
                }
                w1.getConnectionsManager().sendRequest(pndVar, new pf7(w1, i2, b2));
            }
            w1.getConnectionsManager().sendRequest(new cnd((byte) 9), new re7(w1, b));
        }
        if (!w1.getUserConfig().X && !w1.q2) {
            w1.q2 = true;
            w1.getConnectionsManager().sendRequest(new knd(), new re7(w1, (byte) 14));
        }
        w1.g3(0, 0, 100, true, null);
        if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
            xxd xxdVar = new xxd();
            xxdVar.referer = w1.z3;
            w1.getConnectionsManager().sendRequest(xxdVar, new re7(w1, (byte) 6));
        }
        w1.r3(0, t9f.h(i).f(), false);
        jx2.r(i).f();
        zz6.e0(i).x(false);
        nm.i3(new fd3(j5Var, b), 200L);
        Iterator it = w1.E3.iterator();
        while (it.hasNext()) {
            zz6.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(yv1 yv1Var, dc7 dc7Var) {
        if (dc7Var == null || !dc7Var.C2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(dc7Var.z) ? dc7Var.z : dc7Var.v;
            CharSequence z1 = nm.z1(charSequence, dc7Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                bt4[] bt4VarArr = (bt4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bt4.class);
                if (bt4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(bt4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(bt4VarArr[0]);
                    for (int i = 1; i < bt4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(bt4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(bt4VarArr[i]);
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
                    yv1Var.Yb(dc7Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public static yi3 u3(zm3 zm3Var) {
        wm3 wm3Var = zm3Var.a;
        for (int i = 0; i < wm3Var.getChildCount(); i++) {
            View childAt = wm3Var.getChildAt(i);
            if (childAt instanceof yi3) {
                yi3 yi3Var = (yi3) childAt;
                if (yi3Var.W()) {
                    return yi3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        ul3 ul3Var = this.K3;
        if (ul3Var == null || !ul3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        mk7.w1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        y5();
        o41 G = v41.b0(this).G(R.raw.gift, 4, fj6.M0(2131753285, null));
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
    public final void A5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        sj7 sj7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        ul3 ul3Var = this.K3;
        if (ul3Var == null || !ul3Var.c()) {
            h16 h16Var = this.P0;
            String str = null;
            if (h16Var != null) {
                h16Var.v();
                this.P0 = null;
            }
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            fo0 fo0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.D0.getVisibility() != 8) {
                    this.D0.setIsEditing(false);
                    l5(false);
                    this.s3 = false;
                    if (this.r3) {
                        this.r3 = false;
                        this.i0[0].setTranslationX(0.0f);
                        this.i0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.i0[0].h != this.D0.getDefaultTabId()) {
                        this.i0[0].h = this.D0.getDefaultTabId();
                        hl3 hl3Var = this.i0[0].d;
                        hl3Var.h = 0;
                        hl3Var.f();
                        zm3 zm3Var = this.i0[0];
                        zm3Var.s = this.W0;
                        zm3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    zm3 zm3Var2 = this.i0[1];
                    zm3Var2.h = 0;
                    hl3 hl3Var2 = zm3Var2.d;
                    hl3Var2.h = 0;
                    hl3Var2.f();
                    zm3 zm3Var3 = this.i0[1];
                    zm3Var3.s = this.W0;
                    zm3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            fo0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        zm3[] zm3VarArr = this.i0;
                        if (i >= zm3VarArr.length) {
                            break;
                        }
                        zm3 zm3Var4 = zm3VarArr[i];
                        if (zm3Var4.s == 0 && zm3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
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
                        fo0Var.a(this.x, z9);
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
                om3 om3Var = this.D0;
                om3Var.h.clear();
                om3Var.o0.clear();
                om3Var.q0.clear();
                om3Var.r0.clear();
                om3Var.s0.clear();
                om3Var.t0.clear();
                om3Var.Q = 0;
                int size2 = V0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((sj7) V0.get(i2)).d()) {
                        this.D0.b(i2, 0, fj6.M0(2131750730, str), null, false, true, ((sj7) V0.get(i2)).p);
                        z5 = z6;
                    } else {
                        sj7 sj7Var2 = (sj7) V0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, sj7Var2.o, sj7Var2.b, sj7Var2.c, sj7Var2.n, false, ((sj7) V0.get(i2)).p);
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
                            om3 om3Var2 = this.D0;
                            if (om3Var2.k(om3Var2.p0.get(currentTabId, -1))) {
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
                    zm3[] zm3VarArr2 = this.i0;
                    if (i3 >= zm3VarArr2.length) {
                        break;
                    }
                    if (zm3VarArr2[i3].h >= V0.size()) {
                        this.i0[i3].h = V0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                om3 om3Var3 = this.D0;
                om3Var3.J.setItemAnimator(z8 ? om3Var3.x0 : null);
                om3Var3.M.f();
                if (isEmpty) {
                    v5(z10);
                }
                om3 om3Var4 = this.D0;
                int currentTabId2 = om3Var4.getCurrentTabId();
                ArrayList arrayList = om3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((xk4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((xk4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    om3 om3Var5 = this.D0;
                    ArrayList arrayList2 = om3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        om3Var5.i((xk4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            x5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (sj7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < V0.size(); i6++) {
                    sj7 sj7Var3 = (sj7) V0.get(i6);
                    if (sj7Var3 == null || sj7Var3.a != sj7Var.a) {
                    }
                }
                z3 = false;
                v5(false);
                N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final float B3() {
        return -nm.Y1(this.b.e, nm.M(4.0f), nm.M(48.0f));
    }

    public final /* synthetic */ void B4() {
        mk7.w1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        y5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        im3 im3Var;
        boolean z4;
        pjf pjfVar;
        if (!this.v3 || this.q2 || (im3Var = this.G0) == null) {
            return;
        }
        ArrayList<lm4> currentSearchFilters = im3Var.getCurrentSearchFilters();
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
                pjfVar = this.e0;
                if (pjfVar != null) {
                    pjfVar.c(z4, true);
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
        pjfVar = this.e0;
        if (pjfVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final xfb C3() {
        return getMessagesController().S1();
    }

    public final /* synthetic */ void C4() {
        mk7.w1(this.currentAccount).A4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        ru4 ru4Var = this.x0;
        if (ru4Var != null) {
            ru4Var.setTranslationY(f);
        }
        ru4 ru4Var2 = this.y0;
        if (ru4Var2 != null) {
            ru4Var2.setTranslationY(f - nm.M(52.0f));
            an5 an5Var = this.t0;
            if (an5Var != null) {
                an5Var.setTranslationY(f - nm.M(52.0f));
            }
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
            undoView2.d(2, true);
            tm3 tm3Var = (tm3) this.fragmentView;
            tm3Var.removeView(undoViewArr[0]);
            tm3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        mk7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        ru4 ru4Var = this.x0;
        if (ru4Var != null) {
            ru4Var.e(z3, z);
        }
        ru4 ru4Var2 = this.y0;
        if (ru4Var2 != null) {
            ru4Var2.e(z3, z);
        }
    }

    public final sj7 E3() {
        zm3[] zm3VarArr = this.i0;
        if (zm3VarArr != null && zm3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (sj7) V0.get(i);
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
        zm3 zm3Var;
        if (this.W0 != 0) {
            return;
        }
        ok3 ok3Var = this.T3;
        nm.r(ok3Var);
        nm.i3(ok3Var, 500L);
        zm3[] zm3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        wm3 wm3Var = (zm3VarArr == null || (zm3Var = zm3VarArr[0]) == null) ? null : zm3Var.a;
        if (nm.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        zzf zzfVar = this.S3;
        if (wm3Var != null && !this.v3 && wm3Var.getScrollState() == 0) {
            vj9 vj9Var = ve4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof yq6) && ((yq6) eVar).k0() == this) {
                        e = ve4.e(eVar) && !ve4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = wm3Var.getPaddingTop() + this.R;
                            float height = wm3Var.getHeight() - wm3Var.getPaddingBottom();
                            i = 0;
                            while (i < wm3Var.getChildCount()) {
                                View childAt = wm3Var.getChildAt(i);
                                if ((childAt instanceof yi3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((yi3) childAt).getDialogId();
                                    g0c g0cVar = (g0c) getMessagesController().W.f(dialogId);
                                    if (g0cVar != null && g0cVar.unread_count > 0) {
                                        f = height;
                                        if (qe2.V(getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                            int i6 = g0cVar.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    dc7 dc7Var = (dc7) obj;
                                                    if (dc7Var.j1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, dc7Var.j1());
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
                            Object obj2 = zzfVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) zzfVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    zzfVar.g(uptimeMillis, jArr3);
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
                            zzfVar.w();
                            zzfVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = ve4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = wm3Var.getPaddingTop() + this.R;
                float height2 = wm3Var.getHeight() - wm3Var.getPaddingBottom();
                i = 0;
                while (i < wm3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = zzfVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                zzfVar.w();
                zzfVar.e = linkedHashMap2;
                return;
            }
        }
        zzfVar.w();
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        if (this.r0 != null) {
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().K.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().V(((dc7) getDownloadController().K.get(i)).W0())) {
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
                this.s0.setSubtext(fj6.M0(z4 ? z5 ? 2131748214 : 2131748213 : 2131748212, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    @Override // xq6
    public final e75 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        mk7 messagesController = getMessagesController();
        messagesController.getClass();
        return apa.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? yle.p8 : yle.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = yle.s8;
        aVar.M(so2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.M(so2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(so2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? yle.n8 : yle.H8), getThemedColor(yle.t8)), false);
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            nm3 nm3Var = this.b0;
            fo0 fo0Var = this.b;
            nm3Var.setBlurredBackgroundVisibility(fo0Var.e);
            float a = joh.a(fo0Var.e);
            cg0 cg0Var = this.g3;
            if (cg0Var != null) {
                cg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                this.g3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.z0 != null) {
                float V1 = nm.V1(0.9f, 1.0f, a);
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

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void G4(long j) {
        long j2 = j;
        g0c g0cVar = (g0c) getMessagesController().W.f(j2);
        int i = 0;
        if (g0cVar instanceof r0c) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(g0cVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((g0c) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], g0cVar)) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    }
                    if (((g0c) this.W1.get(i3)).id == j2) {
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
            mk7 messagesController = getMessagesController();
            cn7 messagesStorage = messagesController.getMessagesStorage();
            ih7 ih7Var = new ih7(messagesController, j2);
            js3 js3Var = messagesStorage.a;
            og2 og2Var = new og2((Object) messagesStorage, j2, (Object) ih7Var, (byte) 5);
            j2 = j2;
            js3Var.b(og2Var);
        }
        getMessagesController().z3(j2, 0L);
        mk7 messagesController2 = getMessagesController();
        int i5 = g0cVar.top_message;
        messagesController2.u3(j2, i5, i5, g0cVar.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        voa voaVar;
        kl3 kl3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (kl3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        H5();
        if (arrayList.isEmpty()) {
            String M0 = fj6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745192, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.S(M0, true, 350L, i63.h);
            }
            if (this.G1.getTag() != null) {
                this.G1.R0(false, false, false);
                this.G1.X();
                this.G1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.G1.getTag() == null) {
                if (!G3() && this.J2 == null) {
                    this.G1.setFieldText("");
                }
                this.G1.setTag(1);
                if (!this.f4 && (voaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = fj6.M0(2131744952, null);
                    voaVar.j();
                    voaVar.J = M02;
                    ((bwa) voaVar.a[0].f).l(M02, false);
                    l8a l8aVar = new l8a(voaVar, (byte) 20);
                    voaVar.K = l8aVar;
                    nm.i3(l8aVar, 1000L);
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
                    Q1 = gj3.j(getMessagesController().R2(longValue));
                }
                j += Q1;
            }
            this.H1.i(i, j, true);
            this.G1.Q2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(fj6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.S(fj6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, i63.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof yi3) {
                ((yi3) view).c0(false, true);
            } else if (view instanceof l59) {
                ((l59) view).v(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof yi3) {
            ((yi3) view).c0(true, true);
        } else if (view instanceof l59) {
            ((l59) view).v(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ff0 ff0Var = this.j1;
        if (ff0Var != null) {
            ff0Var.c(true, 0.0f);
        }
        om3 om3Var = this.D0;
        if (om3Var != null) {
            om3Var.c(yle.E8, yle.C8, yle.D8, yle.F8, yle.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        e5(-x3());
        byte b = 0;
        int i = 0;
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i >= zm3VarArr.length) {
                break;
            }
            zm3 zm3Var = zm3VarArr[i];
            if (zm3Var != null) {
                zm3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, nm.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new qk3(this, max, (byte) 1));
        this.A3.addListener(new dm3(this, max, b));
        this.A3.setInterpolator(i63.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                sj7 sj7Var = (sj7) arrayList.get(i2);
                ik4.H0(sj7Var, sj7Var.g, sj7Var.b, sj7Var.c, sj7Var.n, sj7Var.m, sj7Var.h, sj7Var.i, sj7Var.j, false, false, true, true, false, this, null);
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
        x5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i3 >= zm3VarArr2.length) {
                    break;
                }
                zm3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = mk7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        O5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (qe2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(bxb bxbVar, k2d k2dVar) {
        Boolean bool;
        Boolean bool2;
        if (bxbVar != null) {
            boolean V = qe2.V(bxbVar);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || bxbVar.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().D2(bxbVar, k2dVar) || qe2.b(bxbVar)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == qe2.c0(bxbVar)) && ((this.K.user_admin_rights == null || getMessagesController().F3(bxbVar, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().F3(bxbVar, k2dVar, this.K.bot_admin_rights) || qe2.w(4, bxbVar)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        voa voaVar = this.L2;
        if (voaVar != null) {
            int i = this.currentAccount;
            voaVar.h(i);
            voaVar.d = t9f.h(j5.a(i).a).e();
            ArrayList arrayList = voaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            xz3 xz3Var = voaVar.a[0];
            if (voaVar.b == 1) {
                ((bwa) xz3Var.e).l(voaVar.c(xz3Var), false);
            }
        }
    }

    public final void I2(lm4 lm4Var) {
        im3 im3Var;
        if (!this.v3 || (im3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = im3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (lm4Var.b((lm4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(lm4Var);
        nm3 nm3Var = this.b0;
        nm3Var.K.add(lm4Var);
        nm3Var.N = r1.size() - 1;
        nm3Var.f();
        this.b0.r.getText().clear();
        B5(true, null, null, false, true);
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (z && this.g2) {
            return;
        }
        this.d4 = z;
        D5(true);
        if (z) {
            an5 an5Var = this.t0;
            if (an5Var != null) {
                an5Var.f(true);
            }
            an5 an5Var2 = this.u0;
            if (an5Var2 != null) {
                an5Var2.f(true);
            }
        }
    }

    public final boolean I4(k2d k2dVar) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (k2dVar == null || faf.B(k2dVar) || faf.z(k2dVar)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != k2dVar.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == k2dVar.premium;
    }

    public final void I5(boolean z) {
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
            dc7 dc7Var = (dc7) obj;
            if (dc7Var.I0() != null && dc7Var.I0().size >= 157286400) {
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
            dc7 dc7Var2 = (dc7) obj2;
            if (dc7Var2.I0() != null && dc7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().R3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override // wp4
    public final List J() {
        return Arrays.asList(new vp4(fj6.M0(2131751571, null)), new vp4(fj6.M0(2131751999, null), new ck3(this, (byte) 28)), new vp4(fj6.M0(2131751572, null), new ck3(this, (byte) 29)));
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && oy7.A0(parentActivity)) {
                if (z) {
                    showDialog(new oy7(parentActivity, !gyh.a(), new pk3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ze zeVar = qk.v(parentActivity, new bk3(this, b)).a;
                    this.Y1 = zeVar;
                    showDialog(zeVar);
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
            } else if ((i <= 28 || z21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                m5();
            }
        }
    }

    public final void J4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        dz0 j = nu8.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, apa.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? fj6.M0(2131748288, null) : null, fj6.M0(apa.m1 ? 2131746777 : 2131748966, null)};
        s40 s40Var = new s40(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = s40Var;
        showDialog(j);
    }

    public final void J5(k2d k2dVar, boolean z) {
        an anVar;
        rl3 rl3Var = this.I0;
        byte b = 0;
        an anVar2 = null;
        if (rl3Var != null && (anVar = rl3Var.e0) != null && rl3Var.u0 != null) {
            Long h = faf.h(k2dVar);
            if (h != null) {
                boolean z2 = k2dVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                anVar.j(h.longValue(), z);
                anVar.m(z2, z);
            } else {
                if (k2dVar != null) {
                    mk7.w1(rl3Var.f);
                    if (mk7.J2(k2dVar)) {
                        if (rl3Var.R0 == null) {
                            rl3Var.R0 = rl3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            rl3Var.R0 = new sj3(rl3Var.R0, nm.M(18.0f), nm.M(18.0f), b);
                        }
                        Drawable drawable = rl3Var.R0;
                        int i = yle.ii;
                        an3 an3Var = rl3Var.i0;
                        ane.x(rl3Var, drawable, i, an3Var != null ? an3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        anVar.g(rl3Var.R0, z);
                        anVar.m(false, z);
                    }
                }
                anVar.g(null, z);
                anVar.m(false, z);
            }
            anVar.k(Integer.valueOf(rl3Var.f(yle.ii)));
            rl3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long h2 = faf.h(k2dVar);
        this.G3 = null;
        if (h2 != null) {
            boolean z3 = k2dVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.I3.j(h2.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) k2dVar.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new hk3(this, (byte) 2));
            qba.r(this.currentAccount);
        } else {
            if (k2dVar != null) {
                mk7.w1(this.currentAccount);
                if (mk7.J2(k2dVar)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new sj3(this.P3, nm.M(18.0f), nm.M(18.0f), (byte) 1);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(yle.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new hk3(this, (byte) 3));
                    qba.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        an anVar3 = this.I3;
        int i2 = yle.ii;
        anVar3.k(Integer.valueOf(getThemedColor(i2)));
        lo loVar = this.J3;
        if (loVar != null) {
            loVar.setColor(getThemedColor(i2));
        }
        wl3 wl3Var = this.Q0;
        if (wl3Var == null || !(wl3Var.getContentView() instanceof qba)) {
            return;
        }
        bwa titleTextView = this.actionBar.getTitleTextView();
        qba qbaVar = (qba) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            an anVar4 = this.I3;
            if (rightDrawable == anVar4) {
                anVar2 = anVar4;
            }
        }
        qbaVar.x(anVar2, titleTextView);
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                voa voaVar = new voa(getParentActivity(), getResourceProvider());
                this.L2 = voaVar;
                byte b = 11;
                voaVar.setLayoutClickListener(new hk3(this, b));
                this.L2.setOnModeChangeListener(new ik3(this, b));
                kl3 kl3Var = this.G1;
                voa voaVar2 = this.L2;
                if (voaVar2 == null) {
                    kl3Var.getClass();
                } else {
                    kl3Var.y2 = voaVar2;
                    kl3Var.addView(voaVar2, 0, euh.e(-1, 48, 51));
                    kl3Var.Y3 = false;
                    kl3Var.U();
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
                    voa voaVar3 = this.L2;
                    voaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        voaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        voa voaVar4 = this.L2;
                        voaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            voaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(fj6.M0(G3() ? 2131754447 : 2131744985, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K3(int i) {
        ju3 ju3Var;
        if (Build.VERSION.SDK_INT < 31 || (ju3Var = this.u4) == null) {
            return;
        }
        if (uvg.a(i, 4)) {
            int M = nm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - nm.M(8.0f);
            int M2 = measuredHeight - nm.M(56.0f);
            int M3 = nm.M(this.O ? 81.0f : 0.0f) + nm.M(48.0f) + this.actionBar.getMeasuredHeight();
            om3 om3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((om3Var == null || om3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            dn3 dn3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((dn3Var == null || dn3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), nm.Y1(this.b.e, sumHeightOfAllVisibleChild, nm.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, tuh.e(262144) ? 0.0f : -nm.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, tuh.e(262144) ? 0.0f : -nm.M(48.0f));
                }
                ju3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            ju3Var.g(z ? 2 : 1, this.D4);
        }
        ju3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void K4(View view, int i, bh9 bh9Var) {
        bh9 bh9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        dc7 dc7Var;
        long j2;
        long j3;
        e7a e7aVar;
        ul3 ul3Var;
        long j4;
        long j5;
        int i5;
        dc7 dc7Var2;
        long E;
        long j6;
        long j7;
        bxb O0;
        boolean z2;
        im3 im3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = bh9Var instanceof ln3;
            if (z3) {
                ln3 ln3Var = (ln3) bh9Var;
                int i8 = ln3Var.h;
                if (i8 == 7 || i8 == 8) {
                    sj7 sj7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (sj7Var != null) {
                        i6 = sj7Var.a;
                        J = ln3Var.J(i);
                        if (this.H2 == null && ln3Var.n && bh9Var.d(i) == 21) {
                            this.H2.w(this);
                            return;
                        }
                        if (J instanceof k2d) {
                            if (J instanceof bxb) {
                                j9 = ((bxb) J).id;
                            } else if (J instanceof g0c) {
                                g0c g0cVar = (g0c) J;
                                i7 = g0cVar.folder_id;
                                if (g0cVar instanceof s0c) {
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((s0c) g0cVar).folder.id);
                                    presentFragment(new an3(bundle));
                                    return;
                                }
                                j8 = g0cVar.id;
                                if (this.actionBar.E(null)) {
                                    p5(j8, view);
                                    return;
                                }
                                bh9Var2 = bh9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                dc7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof ync) {
                                j9 = ((ync) J).chat_id;
                            } else if (J instanceof coc) {
                                j8 = ((coc) J).user_id;
                            } else {
                                if (!(J instanceof znc)) {
                                    if (J instanceof aoc) {
                                        TLRPC.StickerSet stickerSet = ((aoc) J).set.set;
                                        wac wacVar = new wac();
                                        wacVar.id = stickerSet.id;
                                        wacVar.access_hash = stickerSet.access_hash;
                                        showDialog(new meb(getParentActivity(), this, wacVar, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                znc zncVar = (znc) J;
                                bh9Var2 = bh9Var;
                                lyb lybVar = zncVar.chat_invite;
                                bxb bxbVar = lybVar.chat;
                                if (bxbVar == null) {
                                    if (lybVar.channel) {
                                    }
                                    String str = zncVar.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new h36(getParentActivity(), lybVar, str, this, null));
                                    return;
                                }
                                if (qe2.T(bxbVar)) {
                                    bxbVar = lybVar.chat;
                                }
                                String str2 = zncVar.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new h36(getParentActivity(), lybVar, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                dc7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((k2d) J).id;
                        }
                        bh9Var2 = bh9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        dc7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = ln3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof k2d) {
                }
                bh9Var2 = bh9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                dc7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                bh9Var2 = bh9Var;
                im3 im3Var2 = this.G0;
                if (im3Var2 == null || bh9Var2 != (e7aVar = im3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    dc7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = e7aVar.I(i);
                    z = this.G0.h0.N(i);
                    if (I instanceof k2d) {
                        k2d k2dVar = (k2d) I;
                        E = k2dVar.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = k2dVar;
                        }
                    } else if (I instanceof bxb) {
                        bxb bxbVar2 = (bxb) I;
                        E = -bxbVar2.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = bxbVar2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = gj3.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof dc7) {
                            dc7Var2 = (dc7) I;
                            long E0 = dc7.E0(dc7Var2.k);
                            int j1 = dc7Var2.j1();
                            j = 0;
                            j5 = qe2.c0(getMessagesController().O0(Long.valueOf(-E0))) ? dc7.j2(dc7Var2.K1, dc7Var2.k, true, false) : 0L;
                            im3 im3Var3 = this.G0;
                            if (im3Var3 != null) {
                                e7a e7aVar2 = im3Var3.h0;
                                e7aVar2.n0.a(e7aVar2.d0);
                            }
                            i5 = j1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                im3 im3Var4 = this.G0;
                                if (im3Var4 != null && !im3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    qt7 qt7Var = new qt7(this, getParentActivity());
                                    qt7Var.D0(str3, true);
                                    qt7Var.show();
                                }
                            } else if (I instanceof gx2) {
                                gx2 gx2Var = (gx2) I;
                                qk.u(this, gx2Var.i, gx2Var.j, (String) gx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (ul3Var = this.K3) != null && (ul3Var.getFragment() instanceof xxe)) {
                                j4 = -((xxe) this.K3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                dc7Var2 = null;
                            }
                            i5 = 0;
                            dc7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.D()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                p5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        dc7Var = dc7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    dc7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    dc7Var = dc7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (P5(j3)) {
                        if ((!getMessagesController().z2(j3) && !getMessagesController().r2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    im3 im3Var5 = this.G0;
                                    if (im3Var5 != null && bh9Var2 == im3Var5.h0) {
                                        this.actionBar.t(true);
                                        t3(j3, H2);
                                    }
                                    G5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().r2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            an3 an3Var = new an3(bundle2);
                            an3Var.c3 = this;
                            an3Var.H2 = this.H2;
                            presentFragment(an3Var);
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
                        xxe xxeVar = new xxe(bundle3);
                        xxeVar.P0 = this;
                        presentFragment(xxeVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (gj3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (gj3.D(j3)) {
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
                        im3 im3Var6 = this.G0;
                        if (im3Var6 != null) {
                            im3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (fj6.a0 || this.o2 || (nm.S1() && i2 != 0) || !tuh.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (nm.S1() && ((!getMessagesController().z2(j3) || !z4) && this.u2.a == j3 && ((im3Var = this.G0) == null || bh9Var2 != im3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (oq1.n(1, fragmentStack) instanceof yv1)) {
                            ((yv1) oq1.n(1, fragmentStack)).ua();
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
                im3 im3Var7 = this.G0;
                if (im3Var7 != null && im3Var7.E0) {
                    im3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", t9f.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    gsa gsaVar = this.H0;
                    if (gsaVar == null) {
                        gsaVar = new gsa(this);
                        this.H0 = gsaVar;
                    }
                    presentFragment(new gu6(bundle5, gsaVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(ex7.s, new Object[0]);
                        yv1 yv1Var = new yv1(bundle4);
                        J3(yv1Var, dc7Var);
                        presentFragment(yv1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    bxb O02 = getMessagesController().O0(Long.valueOf(-j3));
                    g0c U0 = getMessagesController().U0(j3);
                    boolean V = qe2.V(O02);
                    boolean z5 = U0 != null && U0.view_forum_as_messages;
                    int b = (this.d3 == j || O02 == null) ? 0 : dr2.b(this.currentAccount, -O02.id);
                    if (b == 3) {
                        showDialog(new h36(getParentActivity(), O02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        eu2.v(null, V ? 2131751853 : 2131751850, v41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (O02 == null || !(((z2 = O02.monoforum) || O02.forum) && j6 == j)) {
                        if (qe2.Y(O02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", O02.id);
                            presentFragment(new an3(bundle6));
                            return;
                        }
                        yv1 yv1Var2 = new yv1(bundle4);
                        if (j6 != j) {
                            lt4.a(yv1Var2, bn7.a(j3, j6));
                        }
                        if (z3 && gj3.D(j3) && getMessagesController().W.f(j3) == null) {
                            zz6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.q1();
                            if (document != null) {
                                yv1Var2.ka = document;
                                yv1Var2.la = true;
                            }
                        }
                        if (nm.S1()) {
                            ul3 ul3Var2 = this.K3;
                            if (ul3Var2.a != null) {
                                ul3Var2.a();
                            }
                        }
                        J3(yv1Var2, dc7Var);
                        presentFragment(yv1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !qe2.A(this.currentAccount, O02, 24));
                        yv1 yv1Var3 = new yv1(bundle4);
                        J3(yv1Var3, dc7Var);
                        presentFragment(yv1Var3);
                        return;
                    }
                    if (qe2.a(O02)) {
                        yv1 yv1Var4 = new yv1(bundle4);
                        lt4.a(yv1Var4, bn7.a(-O02.id, getMessagesController().d4.getLong(zt6.n(O02.id, "forumlasttopic"), 1L)));
                        presentFragment(yv1Var4);
                        return;
                    }
                    if (!tuh.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new xxe(bundle4));
                            return;
                        }
                        yv1 yv1Var5 = new yv1(bundle4);
                        J3(yv1Var5, dc7Var);
                        presentFragment(yv1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new xxe(bundle4));
                            return;
                        }
                        yv1 yv1Var6 = new yv1(bundle4);
                        J3(yv1Var6, dc7Var);
                        presentFragment(yv1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        yv1 yv1Var7 = new yv1(bundle4);
                        J3(yv1Var7, dc7Var);
                        presentFragment(yv1Var7);
                        return;
                    }
                    ul3 ul3Var3 = this.K3;
                    bm3 bm3Var = ul3Var3.a;
                    if (bm3Var == null || (-bm3Var.a) != j3) {
                        wm3 wm3Var = this.i0[0].a;
                        wm3Var.z3 = 0.0f;
                        wm3Var.A3 = wm3Var.y3;
                        wm3Var.B3 = wm3Var.s3 != 0.0f;
                        bm3 bm3Var2 = new bm3(bundle4);
                        bm3Var2.Q0 = this;
                        final ul3 ul3Var4 = this.K3;
                        lr5 parentLayout = getParentLayout();
                        cp cpVar = ul3Var4.n;
                        if (!ul3Var4.r) {
                            ul3Var4.x = parentLayout;
                            bm3Var2.onFragmentCreate();
                            bm3Var2.setInPreviewMode(true);
                            bm3Var2.setParentLayout(parentLayout);
                            View performCreateView = bm3Var2.performCreateView(ul3Var4.getContext());
                            bm3Var2.onResume();
                            ul3Var4.b = performCreateView;
                            ul3Var4.addView(performCreateView);
                            final bm3 bm3Var3 = ul3Var4.a;
                            c3b c3bVar = bm3Var2.e;
                            ul3Var4.c = c3bVar;
                            ul3Var4.addView(c3bVar);
                            ul3Var4.a = bm3Var2;
                            iw9.U = j;
                            iw9.U = -bm3Var2.a;
                            byte b2 = 13;
                            if (bm3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = bm3Var2.getActionBar();
                                ul3Var4.d = actionBar;
                                ul3Var4.addView(actionBar);
                                ul3Var4.d.i1 = new um9(ul3Var4, b2);
                            }
                            if (bm3Var3 != null) {
                                final bm3 bm3Var4 = ul3Var4.a;
                                if (apa.c()) {
                                    sza szaVar = ul3Var4.y;
                                    if (szaVar != null) {
                                        szaVar.d();
                                    }
                                    bm3Var4.onTransitionAnimationStart(true, false);
                                    ul3Var4.I = bm3Var3;
                                    ul3Var4.w = true;
                                    cpVar.d();
                                    sza szaVar2 = new sza(new pp4(0.0f));
                                    ul3Var4.y = szaVar2;
                                    szaVar2.m = oq1.k(1000.0f, 400.0f, 1.0f);
                                    iw9.f(bm3Var3, bm3Var4, 0.0f);
                                    ul3Var4.y.b(new j30(ul3Var4, b2));
                                    ul3Var4.y.a(new fw3() { // from class: gw9
                                        @Override // fw3
                                        public final void a(sza szaVar3, boolean z6, float f, float f2) {
                                            ul3 ul3Var5 = ul3.this;
                                            if (ul3Var5.y == null) {
                                                return;
                                            }
                                            ul3Var5.y = null;
                                            bm3 bm3Var5 = bm3Var4;
                                            bm3Var5.onTransitionAnimationEnd(true, false);
                                            bm3 bm3Var6 = bm3Var3;
                                            iw9.f(bm3Var6, bm3Var5, 1.0f);
                                            ul3Var5.w = false;
                                            ul3Var5.I = null;
                                            bm3Var6.onPause();
                                            bm3Var6.onFragmentDestroy();
                                            ul3Var5.removeView(bm3Var6.getFragmentView());
                                            ul3Var5.removeView(bm3Var6.getActionBar());
                                            ul3Var5.n.e();
                                        }
                                    });
                                    ul3Var4.y.h();
                                } else {
                                    bm3Var4.onTransitionAnimationStart(true, false);
                                    bm3Var4.onTransitionAnimationEnd(true, false);
                                    iw9.f(bm3Var3, bm3Var4, 1.0f);
                                    ul3Var4.w = false;
                                    ul3Var4.I = null;
                                    bm3Var3.onPause();
                                    bm3Var3.onFragmentDestroy();
                                    ul3Var4.removeView(bm3Var3.getFragmentView());
                                    ul3Var4.removeView(bm3Var3.getActionBar());
                                    cpVar.e();
                                }
                            } else if (!ul3Var4.f) {
                                ul3Var4.f = true;
                                if (apa.c()) {
                                    cpVar.d();
                                    ul3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ul3Var4.e = 0.0f;
                                    ul3Var4.e(true);
                                    ul3Var4.g();
                                    bm3Var2.onTransitionAnimationStart(true, false);
                                    ul3Var4.h.addUpdateListener(new h09(ul3Var4, (byte) 19));
                                    ul3Var4.h.addListener(new wa8((Object) ul3Var4, (Object) bm3Var2, (byte) 14));
                                    ul3Var4.h.setDuration(250L);
                                    ul3Var4.h.setInterpolator(i63.f);
                                    ul3Var4.h.setStartDelay(apa.o() >= 2 ? 50L : 150L);
                                    ul3Var4.h.start();
                                } else {
                                    ul3Var4.e(true);
                                    bm3Var2.onTransitionAnimationStart(true, false);
                                    bm3Var2.onTransitionAnimationEnd(true, false);
                                    ul3Var4.e = 1.0f;
                                    ul3Var4.g();
                                    ul3Var4.d(false);
                                }
                            }
                            bm3Var2.setPreviewDelegate(new o79((Object) ul3Var4, (byte) 18));
                            WeakHashMap weakHashMap = cif.a;
                            shf.c(ul3Var4);
                        }
                    } else {
                        ul3Var3.a();
                    }
                    im3 im3Var8 = this.G0;
                    if (im3Var8 != null) {
                        im3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5() {
        boolean p5 = getMessagesController().p5();
        if (this.U3 != p5) {
            C5();
            if (!this.U3 && p5 && this.t0 != null && (jx2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        ru4 ru4Var = this.x0;
        if (ru4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            ru4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(fj6.M0(2131751277, null));
        } else {
            ru4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(fj6.M0(2131747871, null));
        }
    }

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return fj6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(fj6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? gj3.k(i2, longValue) : gj3.r(i2, longValue));
            }
        }
        return fj6.a0(null, null, 2131744962, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, bh9 bh9Var) {
        e7a e7aVar;
        e7a e7aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof zn3) && bh9Var.d(i) != 21) {
            if (!this.actionBar.D() && !nm.S1() && !this.q2 && (view instanceof yi3)) {
                yi3 yi3Var = (yi3) view;
                if (!getMessagesController().z2(yi3Var.getDialogId()) && !this.K3.c() && yi3Var.Z(f)) {
                    return k5(yi3Var);
                }
            }
            ul3 ul3Var = this.K3;
            if (ul3Var == null || !ul3Var.c()) {
                im3 im3Var = this.G0;
                char c = 1;
                if (im3Var != null && bh9Var == (e7aVar2 = im3Var.h0)) {
                    Object I = e7aVar2.I(i);
                    im3 im3Var2 = this.G0;
                    if (!im3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fj6.M0(2131751977, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        if (I instanceof bxb) {
                            bxb bxbVar = (bxb) I;
                            if (bxbVar.monoforum) {
                                zeVar.X = fj6.a0("ClearSearchSingleChatAlertText", null, 2131751976, lt4.i(this.currentAccount, bxbVar, false));
                            } else {
                                zeVar.X = fj6.a0("ClearSearchSingleChatAlertText", null, 2131751976, bxbVar.title);
                            }
                            E = -bxbVar.id;
                        } else if (I instanceof k2d) {
                            k2d k2dVar = (k2d) I;
                            if (k2dVar.id == getUserConfig().n) {
                                zeVar.X = fj6.a0("ClearSearchSingleChatAlertText", null, 2131751976, fj6.M0(2131745430, null));
                            } else {
                                zeVar.X = fj6.a0("ClearSearchSingleUserAlertText", null, 2131751974, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                            }
                            E = k2dVar.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            k2d b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            zeVar.X = fj6.a0("ClearSearchSingleUserAlertText", null, 2131751974, jx2.m(0, b2.first_name, b2.last_name));
                            E = gj3.E(r14.id);
                        }
                        alertDialog$Builder.j(fj6.M0(2131751978, null), new k12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, getResourceProvider());
                        }
                        return true;
                    }
                    im3Var = im3Var2;
                }
                if (im3Var == null || bh9Var != (e7aVar = im3Var.h0)) {
                    Object J = ((ln3) bh9Var).J(i);
                    if (J instanceof g0c) {
                        g0c g0cVar = (g0c) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(g0cVar.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().z2(g0cVar.id)) {
                                    H2(g0cVar.id, view);
                                    G5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -g0cVar.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                xxe xxeVar = new xxe(bundle);
                                xxeVar.P0 = this;
                                presentFragment(xxeVar);
                                return false;
                            }
                        } else {
                            if (g0cVar instanceof s0c) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.D() || !P3(g0cVar)) {
                                p5(g0cVar.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, bh9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof l59) || e7aVar.N(i)) ? 0L : ((l59) view).getDialogId();
                    if (dialogId != 0) {
                        p5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        rl3 rl3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        rl3Var.setAlpha(f4 * f5);
        if (this.O || this.Q) {
            float i2 = Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (this.O || !this.Q) {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - nm.M(8.0f));
                this.I0.l(!this.K3.c(), i2);
                if (this.Q) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.L0;
                }
            } else {
                this.I0.setTranslationY((-nm.M(81.0f)) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-nm.M(81.0f))) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                rl3 rl3Var2 = this.I0;
                rl3Var2.setClipTop((int) (nm.m - rl3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(nm.m);
        this.actionBar.getTitlesContainer().setPivotX(nm.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-nm.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.z3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f) + nm.M(2.0f));
        }
        long j = this.d3;
        int i = this.p4;
        return j != 0 ? nm.M(72.0f) + i : i + this.r4;
    }

    public final boolean M3() {
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (t9f.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b23((byte) 12));
        h16 K = h16.K(this, view);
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
                int i3 = yle.c6;
                Drawable W = yle.W(getThemedColor(i3), 0, 0);
                wme M = ane.M(i3);
                ule resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                ane.j(linearLayout, W, null, M, resourceProvider);
                k2d f = t9f.h(intValue).f();
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.p(f);
                mm3 mm3Var = new mm3(this, getParentActivity(), z);
                linearLayout.addView(mm3Var, euh.t(34, 34, 16, 12, 0, 0, 0));
                cg0 cg0Var = new cg0(getParentActivity());
                if (z) {
                    cg0Var.setScaleX(0.833f);
                    cg0Var.setScaleY(0.833f);
                }
                cg0Var.setRoundRadius(nm.M(16.0f));
                cg0Var.getImageReceiver().d = intValue;
                cg0Var.g(f, sd0Var);
                mm3Var.addView(cg0Var, euh.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                ane.X(textView, yle.d5, getResourceProvider());
                textView.setText(faf.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, euh.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new yf((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, euh.o(ex7.G3, 48));
            }
        }
        ShapeDrawable Z = yle.Z(nm.M(24.0f), getThemedColor(yle.X5));
        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
        K.G.set(-nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -nm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        xfb C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        ul3 ul3Var = this.K3;
        if ((ul3Var != null && ul3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.D() || this.q2) {
            return;
        }
        rlb rlbVar = rlb.K2;
        int i = 0;
        if ((rlbVar != null && rlbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                ofFloat.addUpdateListener(new bg0(this, (byte) 3));
                this.N.addListener(new dh2((Object) this, (byte) 12));
                this.N.setDuration(200L);
                this.N.setInterpolator(i63.f);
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
                ofFloat2.addUpdateListener(new gm3(this, f, z2, x3));
                this.M.addListener(new am3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(i63.f);
                this.M.start();
                return;
            }
            this.O = z2;
            rl3 rl3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            rl3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -nm.M(81.0f);
                e5(-x3());
            } else {
                e5(0.0f);
            }
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i >= zm3VarArr.length) {
                    break;
                }
                zm3 zm3Var = zm3VarArr[i];
                if (zm3Var != null) {
                    zm3Var.a.requestLayout();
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

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            bxb O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (O0 != null && !qe2.l(O0)) {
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
            ((ic9) ((sd0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            qu5 qu5Var = new qu5(0, true, true);
            this.k4 = qu5Var;
            qu5Var.L = true;
            qu5Var.a = this;
            qu5Var.b = new lm3(this);
            getMediaDataController().A();
            getMessagesController().o3();
            getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
        }
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = t9f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        w22 w22Var = this.k4.c;
        if (w22Var != null) {
            w22Var.N();
        }
        qu5 qu5Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        qu5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ck3(this, (byte) 5), new ek3(this, b), 0);
    }

    public final void N5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        sj7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3);
        om3 om3Var = this.D0;
        if (z && om3Var.getVisibility() == 0) {
            z2 = true;
        }
        om3Var.m(z3, z2);
    }

    public final void O2() {
        int themedColor;
        rt8 rt8Var;
        gl3 gl3Var;
        e7a e7aVar;
        ome omeVar;
        im3 im3Var = this.G0;
        if (im3Var != null && (e7aVar = im3Var.h0) != null && (omeVar = e7aVar.o0) != null) {
            int childCount = omeVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = omeVar.getChildAt(i);
                if (childAt instanceof um5) {
                    um5 um5Var = (um5) childAt;
                    sd0 sd0Var = um5Var.c;
                    boolean D = gj3.D(um5Var.f);
                    int i2 = um5Var.h;
                    if (D) {
                        k2d b2 = mk7.w1(i2).b2(Long.valueOf(um5Var.f));
                        um5Var.e = b2;
                        sd0Var.p(b2);
                    } else {
                        sd0Var.o(mk7.w1(i2).O0(Long.valueOf(-um5Var.f)));
                        um5Var.e = null;
                    }
                    um5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i3 >= zm3VarArr.length) {
                    break;
                }
                zm3 zm3Var = zm3VarArr[i3];
                if (zm3Var != null && (gl3Var = zm3Var.n) != null) {
                    gl3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(yle.A8), true);
            this.actionBar.O(getThemedColor(yle.y8), false, true);
            this.actionBar.O(getThemedColor(yle.z8), true, true);
            this.actionBar.P(getThemedColor(yle.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(yle.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            an anVar = this.I3;
            if (anVar != null) {
                anVar.k(Integer.valueOf(themedColor2));
            }
            lo loVar = this.J3;
            if (loVar != null) {
                loVar.setColor(themedColor2);
            }
        }
        zn3 zn3Var = this.R1;
        if (zn3Var != null) {
            yle.G1(zn3Var.getBackground(), yle.v0(null, yle.c6, false), true);
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(yle.p8));
        }
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.updateColors();
        }
        om3 om3Var = this.D0;
        if (om3Var != null) {
            in0 in0Var = om3Var.J0;
            if (in0Var != null) {
                in0Var.updateColors();
            }
            fq0 fq0Var = om3Var.D0;
            if (fq0Var != null) {
                fq0Var.e();
            }
            om3Var.invalidate();
        }
        nm4 nm4Var = this.f0;
        if (nm4Var != null) {
            nm4Var.updateColors();
        }
        im3 im3Var2 = this.G0;
        if (im3Var2 != null && (rt8Var = im3Var2.v0) != null) {
            rt8Var.c();
        }
        pjf pjfVar = this.e0;
        if (pjfVar != null) {
            pjfVar.updateColors();
        }
        d6a d6aVar = this.d0;
        if (d6aVar != null) {
            d6aVar.updateColors();
        }
        if (this.O0 != null) {
            int p = so2.p(getThemedColor(yle.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            ub ubVar = this.O0;
            if (!z) {
                ubVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) ubVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        ru4 ru4Var = this.x0;
        if (ru4Var != null) {
            ru4Var.updateColors();
        }
        ru4 ru4Var2 = this.y0;
        if (ru4Var2 != null) {
            ru4Var2.updateColors();
        }
        int i4 = yle.X5;
        this.x4.a(getThemedColor(i4));
        dn3 dn3Var = this.O1;
        if (dn3Var != null) {
            dn3Var.updateColors();
        }
        cn3 cn3Var = this.P1;
        if (cn3Var != null) {
            cn3Var.setColor(yle.v0(null, i4, false));
        }
        il3 il3Var = this.M1;
        if (il3Var != null) {
            il3Var.updateColors();
        }
        il3 il3Var2 = this.K1;
        if (il3Var2 != null) {
            il3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            rl3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(yle.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        nm3 nm3Var = this.b0;
        if (nm3Var != null) {
            nm3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(j));
        if (!faf.w(b2)) {
            return false;
        }
        ArrayList m = mk7.w1(this.currentAccount).m4.m(-b2.id);
        return (m == null || m.isEmpty()) && mk7.w1(this.currentAccount).m4.f(-b2.id);
    }

    public final void O4() {
        if (this.U3) {
            an5 an5Var = this.t0;
            if (an5Var != null) {
                an5Var.f(true);
            }
            iz n = mk7.w1(this.currentAccount).S1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new kb6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                rlb D = rlb.D(getParentActivity(), this.currentAccount);
                D.y = new fm3(this);
                D.R(null);
                return;
            }
        }
        an5 an5Var2 = this.u0;
        if (an5Var2 != null) {
            if (an5Var2.c0) {
                return;
            } else {
                nm.F2(an5Var2);
            }
        }
        SpannableStringBuilder S2 = nm.S2(fj6.N0("StoriesPremiumHint2").replace('\n', ' '), yle.pj, 0, new ok3(this, (byte) 16), null);
        an5 an5Var3 = new an5(getParentActivity(), 2);
        an5Var3.s(8.0f);
        an5Var3.d = 8000L;
        an5Var3.j(true);
        an5Var3.r(true);
        an5Var3.h = nm.q.x - nm.M(148.0f);
        an5Var3.v(S2);
        an5Var3.p(1.0f, -40.0f);
        an5Var3.i(getThemedColor(yle.oj));
        this.u0 = an5Var3;
        an5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, euh.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.y();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.X1) {
            int i5 = mk7.A5;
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
                im3 im3Var = this.G0;
                recyclerView = im3Var != null ? im3Var.e0 : null;
            } else {
                zm3[] zm3VarArr = this.i0;
                if (zm3VarArr != null) {
                    wm3 wm3Var = i6 < zm3VarArr.length ? zm3VarArr[i6].a : null;
                    if (wm3Var != null) {
                        r6 = zm3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = wm3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = mk7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof yi3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            yi3 yi3Var = (yi3) childAt;
                            int i9 = mk7.A5;
                            if ((i & i4) != 0) {
                                yi3Var.a0(this.actionBar.D(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                yi3Var.c0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (yi3Var.j0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && nm.S1()) {
                                    i2 = i6;
                                    yi3Var.setDialogSelected(yi3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    yi3Var.c0(arrayList.contains(Long.valueOf(yi3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof q9f)) {
                                    ((q9f) childAt).i(i);
                                } else if (childAt instanceof l59) {
                                    l59 l59Var = (l59) childAt;
                                    l59Var.x(i);
                                    if (arrayList != null) {
                                        l59Var.v(arrayList.contains(Long.valueOf(l59Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof ch9)) {
                                    ch9 ch9Var = (ch9) childAt;
                                    childCount = ch9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = ch9Var.getChildAt(i3);
                                        if (childAt2 instanceof um5) {
                                            ((um5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof q9f)) {
                        }
                        if (!this.X1) {
                            ch9 ch9Var2 = (ch9) childAt;
                            childCount = ch9Var2.getChildCount();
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

    public final void P2() {
        nm.i3(new ck3(this, (byte) 7), 300L);
    }

    public final boolean P3(g0c g0cVar) {
        if (g0cVar != null) {
            int i = this.i0[0].s;
            sj7 sj7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                sj7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (sj7Var == null) {
                return g0cVar.pinned;
            }
            if (sj7Var.j.indexOfKey(g0cVar.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(zm3 zm3Var, g0c g0cVar) {
        TLRPC.EncryptedChat c1;
        if (zm3Var != null && g0cVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(g0cVar.id))) {
                if (S3(zm3Var)) {
                    return true;
                }
                sj7 z3 = z3(zm3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = mk7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = g0cVar.id;
                        if (gj3.B(j) && (c1 = mk7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean P5(long j) {
        bxb O0;
        kl3 kl3Var;
        if ((this.X0 <= 1 && ((kl3Var = this.G1) == null || kl3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !gj3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || qe2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        qk.r0(this, fj6.M0(2131744804, null), fj6.M0(2131744796, null), null);
        return false;
    }

    public final boolean Q2(zm3 zm3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !zm3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            wq wqVar = zm3Var.b;
            if (i2 < f) {
                wqVar.z(-i);
                return true;
            }
            wqVar.z(y3 - i);
            return true;
        }
        int M = nm.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        wq wqVar2 = zm3Var.b;
        if (i3 < i4) {
            wqVar2.z(-i3);
            return true;
        }
        wqVar2.z(M - i3);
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

    public final boolean Q4(zm3 zm3Var) {
        if (zm3Var == null) {
            return false;
        }
        if (S3(zm3Var)) {
            return true;
        }
        sj7 z3 = z3(zm3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = mk7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 == 15 || i2 == 16 || this.m2 != null || !this.x2) {
            return true;
        }
        if (!gj3.y(j)) {
            if (!gj3.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131745119, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                zeVar.X = fj6.M0(2131743503, null);
            } else if (i3 != 0) {
                zeVar.X = fj6.M0(2131746707, null);
            } else {
                zeVar.X = fj6.M0(2131748746, null);
            }
            alertDialog$Builder.g(fj6.M0(2131747363, null), null);
            showDialog(zeVar);
            return false;
        }
        long j2 = -j;
        bxb O0 = getMessagesController().O0(Long.valueOf(j2));
        if (!qe2.T(O0) || O0.megagroup) {
            return true;
        }
        if (!this.v2) {
            bxb O02 = mk7.w1(this.currentAccount).O0(Long.valueOf(j2));
            if ((qe2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = fj6.M0(2131745119, null);
        ze zeVar2 = alertDialog$Builder2.a;
        zeVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            zeVar2.X = fj6.M0(2131743504, null);
        } else if (i4 == 2) {
            zeVar2.X = fj6.M0(2131746118, null);
        } else {
            zeVar2.X = fj6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(fj6.M0(2131747363, null), null);
        showDialog(zeVar2);
        return false;
    }

    public final boolean R3() {
        return this.H2 == null && this.s2 == null;
    }

    public final void R4(int i, long j, bxb bxbVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (bxbVar == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (qe2.r0(bxbVar)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (nm.S1()) {
            getNotificationCenter().k(ex7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        iq2 iq2Var;
        dxb dxbVar;
        dn3 dn3Var = this.O1;
        if (dn3Var == null || (iq2Var = this.V1) == null || (dxbVar = this.f3) == null) {
            return;
        }
        dn3Var.j(iq2Var, (this.d3 == 0 || dxbVar.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(fj6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(zm3 zm3Var) {
        return zm3Var != null && Q3(zm3Var.s);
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
        throw new UnsupportedOperationException("Method not decompiled: an3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(zm3 zm3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = zm3Var.c.K0();
        int M0 = zm3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        om3 om3Var = this.D0;
        if (om3Var != null && om3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            ci9 N = zm3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = zm3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList V0 = getMessagesController().V0();
            int i4 = zm3Var.h;
            if (i4 >= 0 && i4 < V0.size()) {
                int i5 = ((sj7) V0.get(zm3Var.h)).g;
                int i6 = mk7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, zm3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, zm3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = zm3Var.s) == 7 || i == 8 || S3(zm3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = zm3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            nm.h3(new Runnable() { // from class: rk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    an3 an3Var = an3.this;
                                    if (z3) {
                                        mk7 messagesController = an3Var.getMessagesController();
                                        int i7 = an3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.g3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        an3Var.getMessagesController().g3(1, -1, 100, z8, null);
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
                            i2 = zm3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            nm.h3(new Runnable() { // from class: rk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    an3 an3Var = an3.this;
                                    if (z3) {
                                        mk7 messagesController = an3Var.getMessagesController();
                                        int i7 = an3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        an3Var.getMessagesController().g3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = zm3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    nm.h3(new Runnable() { // from class: rk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            an3 an3Var = an3.this;
                            if (z3) {
                                mk7 messagesController = an3Var.getMessagesController();
                                int i7 = an3Var.b3;
                                boolean z92 = z4;
                                messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                an3Var.getMessagesController().g3(1, -1, 100, z822, null);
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
        i2 = zm3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        nm.h3(new Runnable() { // from class: rk3
            @Override // java.lang.Runnable
            public final void run() {
                an3 an3Var = an3.this;
                if (z3) {
                    mk7 messagesController = an3Var.getMessagesController();
                    int i7 = an3Var.b3;
                    boolean z92 = z4;
                    messagesController.g3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    an3Var.getMessagesController().g3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        v31 v31Var = new v31(getParentActivity(), this.resourceProvider);
        v31Var.h(R.raw.email_check_inbox, new String[0]);
        v31Var.b.setText(fj6.M0(2131742122, null));
        o41.g(this, v31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, sj7 sj7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean P3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (sj7Var != null) {
            int i5 = sj7Var.j.get(j, TLObject.FLAG_31);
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
                    if (((g0c) this.W1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (sj7Var != null) {
            LongSparseIntArray longSparseIntArray = sj7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(sj7Var);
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
                    if (((g0c) v3.get(i8)).id == j) {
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
                arrayList.add(i6, (g0c) arrayList.remove(i2));
                this.i0[0].y.D();
                this.i0[0].b(true);
                zm3 zm3Var = this.i0[0];
                dl3 dl3Var = zm3Var.c;
                if (zm3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                dl3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                nm.i3(new ck3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        v6f G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof k2d) {
            int i2 = this.currentAccount;
            long j = ((k2d) obj).id;
            e n0 = kt0.n0(i2, j);
            if (n0 == null) {
                n0 = ProfileActivity.m3(j);
            }
            presentFragment(n0);
            return;
        }
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            Bundle bundle = new Bundle();
            long E0 = dc7.E0(dc7Var.k);
            TLRPC.Message message = dc7Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", dc7.E0(message));
            } else {
                bundle.putLong("chat_id", -dc7.E0(message));
            }
            bundle.putInt("message_id", dc7Var.j1());
            yv1 yv1Var = new yv1(bundle);
            J3(yv1Var, dc7Var);
            presentFragment(yv1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(yle.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ex7.J2));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    @Override // lc4
    public final void V(float f, int i) {
        r7 r7Var;
        if (i != 3 || (r7Var = this.p0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (apa.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = zz6.e0(this.currentAccount).H;
            String x0 = PremiumPreviewFragment.x0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(x0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    pg4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void V2() {
        if (this.i0 == null) {
            return;
        }
        int M2 = M2();
        int i = 0;
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i >= zm3VarArr.length) {
                return;
            }
            zm3 zm3Var = zm3VarArr[i];
            if (zm3Var != null) {
                wm3 wm3Var = zm3Var.a;
                wm3Var.setPadding(0, wm3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        z6a z6aVar = this.G0.u0;
        if (i < z6aVar.d0 || i >= z6aVar.e0) {
            obj = Boolean.FALSE;
        } else {
            v6f G = z6aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof k2d) {
            k2d k2dVar = (k2d) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fj6.M0(2131754133, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.a0(null, null, 2131754132, "\"" + faf.r(k2dVar) + "\"");
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.j(fj6.M0(2131745852, null), new f92((Object) this, (Object) k2dVar, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        zm3[] zm3VarArr = this.i0;
        if (zm3VarArr != null && !this.X1) {
            for (zm3 zm3Var : zm3VarArr) {
                if (zm3Var.getVisibility() == 0) {
                    if (z) {
                        bl3 bl3Var = zm3Var.y;
                        bl3Var.D();
                        bl3Var.A = true;
                    }
                    zm3Var.b(z);
                    T2(zm3Var);
                }
            }
        }
        om3 om3Var = this.D0;
        if (om3Var == null || om3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        ub2 ub2Var = this.D1;
        if (ub2Var != null) {
            ub2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f));
        }
    }

    public final void W3(zm3 zm3Var, View view, int i) {
        int i2;
        if (view instanceof kd5) {
            return;
        }
        boolean z = view instanceof yi3;
        if (z) {
            yi3 yi3Var = (yi3) view;
            if (yi3Var.r2) {
                q5(yi3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, zm3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof pie)) {
            zm3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = eu2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            pj5 pj5Var = new pj5(m);
            pj5Var.a0 = new el3(this);
            presentFragment(pj5Var);
            return;
        }
        if ((view instanceof zn3) && ((i2 = zm3Var.s) == 7 || i2 == 8)) {
            jn3 jn3Var = (jn3) zm3Var.d.Q.get(0);
            q9d q9dVar = (jn3Var == null || jn3Var.a != 17) ? null : jn3Var.i;
            if (q9dVar != null) {
                sj7 sj7Var = getMessagesController().Q[zm3Var.s - 7];
                if (sj7Var != null) {
                    int i5 = sj7Var.a;
                    js4 js4Var = new js4(this, false);
                    js4Var.S1 = -1;
                    js4Var.W1 = "";
                    js4Var.X1 = new ArrayList();
                    js4Var.Z1 = "";
                    js4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    js4Var.c2 = arrayList;
                    js4Var.t2 = -1;
                    js4Var.w2 = -5;
                    js4Var.S1 = i5;
                    js4Var.U1 = q9dVar;
                    arrayList.clear();
                    js4Var.a2 = q9dVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((sj7) arrayList2.get(i4)).a == i5) {
                                js4Var.W1 = ((sj7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    js4Var.W0();
                    showDialog(js4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((yi3) view).c2;
            nm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, zm3Var.d);
    }

    public final void W4(zm3 zm3Var) {
        int i;
        if (zm3Var.getVisibility() != 0) {
            return;
        }
        int i2 = zm3Var.d.w;
        if (zm3Var.s == 0 && F3() && zm3Var.a.getChildCount() == 0 && zm3Var.w == 2) {
            ((xb6) zm3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        zm3Var.d.getClass();
        zm3Var.d.Q();
        int b = zm3Var.d.b();
        if (b == 1 && i2 == 1 && zm3Var.d.d(0) == 5) {
            zm3Var.b(true);
        } else {
            zm3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                zm3Var.H.b(i2);
            }
        }
        try {
            zm3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? zm3Var.x : null);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        T2(zm3Var);
    }

    public final void X2() {
        zm3 zm3Var;
        float w3 = w3(true);
        om3 om3Var = this.D0;
        if (om3Var != null) {
            boolean z = om3Var.getAlpha() != w3;
            float V1 = nm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (zm3Var = this.i0[0]) != null) {
                zm3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (mk7.w1(this.currentAccount).B2()) {
                csg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(eu2.m("destroyAfterSelect", true)));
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
                arrayList2.add(bn7.a(((Long) arrayList.get(i)).longValue(), 0L));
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
        animatorSet.setInterpolator(i63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = nm.V1(0.2f, 1.0f, f);
        ml3 ml3Var = this.H1;
        if (ml3Var != null) {
            ml3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ub2 ub2Var = this.D1;
        if (ub2Var != null) {
            ub2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        mk7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        xk4 xk4Var;
        om3 om3Var = this.D0;
        if (om3Var == null) {
            A5(true, true);
            om3Var = this.D0;
            if (om3Var == null) {
                return;
            }
        }
        int tabsCount = om3Var.getTabsCount() - 1;
        ArrayList V0 = getMessagesController().V0();
        int i2 = 0;
        while (true) {
            if (i2 >= V0.size()) {
                break;
            }
            if (((sj7) V0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        om3 om3Var2 = this.D0;
        if (tabsCount < 0) {
            om3Var2.getClass();
        } else if (tabsCount < om3Var2.getTabsCount()) {
            xk4Var = (xk4) om3Var2.h.get(tabsCount);
            if (xk4Var != null) {
                om3 om3Var3 = this.D0;
                ArrayList arrayList = om3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                om3Var3.i((xk4) h50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            zm3[] zm3VarArr = this.i0;
            if (zm3VarArr == null || zm3VarArr.length <= 0 || zm3VarArr[0].h != xk4Var.a) {
                this.D0.i(xk4Var, tabsCount);
                return;
            }
            return;
        }
        xk4Var = null;
        if (xk4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        ru4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(ze[] zeVarArr) {
        dr2.e(zeVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        ul3 ul3Var = this.K3;
        if (ul3Var == null || !ul3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -nm.M(81.0f);
            zm3[] zm3VarArr = this.i0;
            if (!z) {
                zm3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                t37 t37Var = zm3VarArr[0].r;
                t37Var.b = 1;
                t37Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        ru4.d(this.k0, mob.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ze zeVar, TLObject tLObject, k2d k2dVar, bxb bxbVar, long j, TLRPC.TL_error tL_error, nyd nydVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (tLObject == null) {
            qk.c0(this.currentAccount, tL_error, this, nydVar, new Object[0]);
            getNotificationCenter().k(ex7.x1, Long.valueOf(j), nydVar, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((rdd) tLObject).confirm_text;
        tu tuVar = new tu((Object) this, j, (byte) 13);
        Pattern pattern = qk.a;
        if (getParentActivity() != null) {
            if (bxbVar == null && k2dVar == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = t9f.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            ane.X(textView, yle.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((fj6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.s(nm.M(12.0f));
            cg0 cg0Var = new cg0(parentActivity);
            cg0Var.setRoundRadius(nm.M(20.0f));
            frameLayout.addView(cg0Var, euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            sh4.w(textView2, yle.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((fj6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(fj6.M0(2131748887, null));
            boolean z = fj6.a0;
            frameLayout.addView(textView2, euh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (k2dVar == null) {
                sd0Var.o(bxbVar);
                cg0Var.g(bxbVar, sd0Var);
            } else if (faf.B(k2dVar)) {
                sd0Var.p = 0.8f;
                sd0Var.f(12);
                cg0Var.m(null, null, sd0Var, k2dVar);
            } else if (k2dVar.id == e2) {
                sd0Var.p = 0.8f;
                sd0Var.f(1);
                cg0Var.m(null, null, sd0Var, k2dVar);
            } else {
                sd0Var.p = 1.0f;
                sd0Var.p(k2dVar);
                cg0Var.g(k2dVar, sd0Var);
            }
            textView.setText(nm.X2(str));
            alertDialog$Builder.j(fj6.M0(2131748907, null), new l0(tuVar, (byte) 14));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        p6a p6aVar = this.c0;
        if (p6aVar != null) {
            p6aVar.b(true);
        }
        nm3 nm3Var = this.b0;
        if (nm3Var != null) {
            nm3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Rk));
        hashSet.add(Integer.valueOf(yle.Qk));
        hashSet.add(Integer.valueOf(yle.Vk));
        hashSet.add(Integer.valueOf(yle.Uk));
        hashSet.add(Integer.valueOf(yle.Tk));
        hashSet.add(Integer.valueOf(yle.Sk));
        hashSet.add(Integer.valueOf(yle.Li));
        hashSet.add(Integer.valueOf(yle.a8));
        hashSet.add(Integer.valueOf(yle.He));
        hashSet.add(Integer.valueOf(yle.Bj));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.Ge));
        hashSet.add(Integer.valueOf(yle.Fe));
        hashSet.add(Integer.valueOf(yle.Ee));
        hashSet.add(Integer.valueOf(yle.De));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.N8));
        hashSet.add(Integer.valueOf(yle.Z8));
        hashSet.add(Integer.valueOf(yle.Q8));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.O8));
        hashSet.add(Integer.valueOf(yle.M9));
        hashSet.add(Integer.valueOf(yle.L9));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.Rl));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.Y8));
        hashSet.add(Integer.valueOf(yle.X8));
        hashSet.add(Integer.valueOf(yle.W8));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.G7));
        hashSet.add(Integer.valueOf(yle.H7));
        hashSet.add(Integer.valueOf(yle.b9));
        hashSet.add(Integer.valueOf(yle.h9));
        hashSet.add(Integer.valueOf(yle.f9));
        hashSet.add(Integer.valueOf(yle.S8));
        hashSet.add(Integer.valueOf(yle.i9));
        hashSet.add(Integer.valueOf(yle.d9));
        hashSet.add(Integer.valueOf(yle.e9));
        hashSet.add(Integer.valueOf(yle.F7));
        hashSet.add(Integer.valueOf(yle.V7));
        hashSet.add(Integer.valueOf(yle.U7));
        hashSet.add(Integer.valueOf(yle.T7));
        hashSet.add(Integer.valueOf(yle.S7));
        hashSet.add(Integer.valueOf(yle.R7));
        hashSet.add(Integer.valueOf(yle.Q7));
        hashSet.add(Integer.valueOf(yle.P7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.E7));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.j6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.ik));
        hashSet.add(Integer.valueOf(yle.T5));
        hashSet.add(Integer.valueOf(yle.v9));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.s9));
        hashSet.add(Integer.valueOf(yle.r9));
        hashSet.add(Integer.valueOf(yle.q9));
        hashSet.add(Integer.valueOf(yle.p9));
        hashSet.add(Integer.valueOf(yle.o9));
        hashSet.add(Integer.valueOf(yle.n9));
        hashSet.add(Integer.valueOf(yle.m9));
        hashSet.add(Integer.valueOf(yle.l9));
        hashSet.add(Integer.valueOf(yle.k9));
        hashSet.add(Integer.valueOf(yle.j9));
        hashSet.add(Integer.valueOf(yle.c9));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.V8));
        hashSet.add(Integer.valueOf(yle.U8));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.O9));
        hashSet.add(Integer.valueOf(yle.N9));
        hashSet.add(Integer.valueOf(yle.qi));
        hashSet.add(Integer.valueOf(yle.C5));
        hashSet.add(Integer.valueOf(yle.y8));
        hashSet.add(Integer.valueOf(yle.A8));
    }

    public final void b3() {
        ru4.d(this.j0, mob.C(apa.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        for (zm3 zm3Var : this.i0) {
            wm3 wm3Var = zm3Var.a;
            for (int i = 0; i < wm3Var.getChildCount(); i++) {
                View childAt = wm3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= zm3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        ru4.d(this.n0, mob.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            rl3Var.invalidate();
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
        zm3 zm3Var = this.i0[0];
        zm3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = zm3Var.a.g0();
        zm3[] zm3VarArr = this.i0;
        if (g0) {
            zm3VarArr[0].a.post(new ck3(this, b));
        } else {
            zm3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        om3 om3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (om3Var = this.D0) == null || om3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        im3 im3Var = this.G0;
        if (im3Var == null) {
            return true;
        }
        im3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        y30 y30Var = new y30(this, context, this.resourceProvider, (byte) 1);
        y30Var.setAllowOverlayTitle(true);
        y30Var.K0 = true;
        if (y30Var.J0 == null) {
            a6 a6Var = new a6(y30Var.getContext(), (byte) 0);
            y30Var.J0 = a6Var;
            y30Var.addView(a6Var);
        }
        ane.l(y30Var, 3, yle.n8, getResourceProvider());
        ane.a(y30Var, yle.t8, getResourceProvider(), true);
        ane.l(y30Var, 1, yle.p8, getResourceProvider());
        ane.b(y30Var, yle.s8, getResourceProvider(), true);
        if (y30Var.D1 == null) {
            b6 b6Var = new b6(y30Var, y30Var.getContext(), y30Var.N0, y30Var.S0);
            y30Var.D1 = b6Var;
            b6Var.setClipChildren(false);
            y30Var.addView(y30Var.D1);
        }
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(nm.M(4.0f));
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-nm.M(3.0f));
        if (!this.inPreviewMode && (!nm.S1() || this.b3 == 0 || N3())) {
            return y30Var;
        }
        y30Var.setOccupyStatusBar(false);
        return y30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c58  */
    /* JADX WARN: Type inference failed for: r0v181, types: [ch9, wm3] */
    /* JADX WARN: Type inference failed for: r0v28, types: [ub2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r12v7, types: [ch9, wm3] */
    /* JADX WARN: Type inference failed for: r12v8, types: [ch9, wm3] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.recyclerview.widget.RecyclerView, wm3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v283, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v23, types: [kn0] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        yv1 yv1Var;
        om3 om3Var;
        nm3 nm3Var;
        nm3 nm3Var2;
        dn3 dn3Var;
        um3 um3Var;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.o2 = false;
        this.p2 = false;
        this.Z = false;
        this.a1 = null;
        this.D0 = null;
        ArrayList arrayList = this.N2;
        arrayList.clear();
        this.q3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        nm.h3(new rh1(context2, b2));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        r6 y = this.actionBar.y();
        y.setTranslationX(-nm.M(5.0f));
        r7 a = y.a(0, R.drawable.outline_header_search);
        a.O();
        this.n0 = a;
        a.setOnClickListener(new hk3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = yle.n8;
            int themedColor = getThemedColor(i2);
            int i3 = yle.p8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.q0 = r7Var;
            r7Var.setText(fj6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                ane.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.q0;
            ane.R(r7Var2, r7Var2.getBackground(), null, ane.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new hk3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new j79(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.s0 = a8Var;
            a8Var.setItemHeight(56);
            this.s0.k(fj6.L0(2131748211), 0, this.r0);
            this.s0.setContentDescription(fj6.L0(2131746132));
            r7 a2 = y.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(fj6.L0(2131754808));
            ?? c = y.c(3, new ColorDrawable(0));
            this.k0 = c;
            eu3 eu3Var = new eu3(context2, this.currentAccount);
            this.l0 = eu3Var;
            c.addView(eu3Var);
            this.k0.setContentDescription(fj6.L0(2131751266));
            this.k0.setVisibility(8);
            E5(false, false);
        }
        nm3 nm3Var3 = new nm3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.b0 = nm3Var3;
        nm3Var3.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            r7 a3 = y.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            nm.F2(a3);
            this.p0.setOnClickListener(new hk3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new ok3(this, b6));
        this.b0.r.setOnFocusChangeListener(new lu0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        p6a p6aVar = new p6a(r3, new s30(this, b7));
        this.c0 = p6aVar;
        r3.addTextChangedListener(p6aVar);
        this.b0.setSearchFiltersListener(new hm3(this));
        this.c0.a();
        if (this.W0 == 0) {
            r7 a4 = y.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(fj6.L0(2131754834));
            this.o0.setOnClickListener(new hk3(this, (byte) 9));
            this.o0.setOnLongClickListener(new mk3(this, b5));
        }
        this.n0.setSearchFieldHint(fj6.L0(2131745365));
        this.n0.setContentDescription(fj6.L0(2131745365));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(fj6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(fj6.L0(2131745781));
            } else if (this.S0) {
                this.actionBar.setTitle(fj6.L0(2131745960));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(fj6.L0(2131750493));
            } else if (i4 == 10) {
                this.actionBar.setTitle(fj6.L0(2131745191));
            } else if (i4 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(fj6.L0(2131752048));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(fj6.L0(2131745192));
                        } else {
                            this.actionBar.setTitle(fj6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(fj6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(fj6.L0(2131752060));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(fj6.L0(2131752060));
                        } else {
                            aVar.setTitle(fj6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(fj6.L0(2131752033));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(fj6.L0(2131752058));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(fj6.L0(2131752048));
                    } else {
                        aVar2.setTitle(fj6.L0(2131745192));
                    }
                }
            }
            ane.h(yle.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                ff0 ff0Var = new ff0(false);
                this.j1 = ff0Var;
                r4.setBackButtonDrawable(ff0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(fj6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(gj3.l(this.e3));
                this.actionBar.setAdditionalTextLeft(nm.M(28.0f));
                this.h3 = new sd0(this.e3);
                cg0 cg0Var = new cg0(getContext());
                this.g3 = cg0Var;
                cg0Var.setRoundRadius(nm.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, euh.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                an anVar = new an(nm.M(26.0f), null);
                this.I3 = anVar;
                anVar.a = true;
                Drawable e = h50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, nm.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + nm.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(yle.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.R(spannableStringBuilder, this.I3);
                J5(t9f.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new ok3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            om3 om3Var2 = new om3(this, context2, this.resourceProvider);
            this.D0 = om3Var2;
            om3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new rm3(this, context2));
        }
        int i6 = 17;
        if (this.w2 && t9f.c() > 1) {
            this.I1 = y.f(11, 0, nm.M(56.0f));
            sd0 sd0Var = new sd0();
            sd0Var.s(nm.M(12.0f));
            cg0 cg0Var2 = new cg0(context2);
            cg0Var2.setRoundRadius(nm.M(18.0f));
            this.I1.addView(cg0Var2, euh.e(36, 36, 17));
            this.I1.setOnClickListener(new hk3(this, b7));
            this.I1.setOnLongClickListener(new mk3(this, (byte) 2));
            k2d f3 = getUserConfig().f();
            sd0Var.p(f3);
            ImageReceiver imageReceiver = cg0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            cg0Var2.k(au5.m(i7, 1, f3), "50_50", au5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? sd0Var : r9, f3);
        }
        byte b8 = 13;
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, b8));
        tm3 tm3Var = new tm3(this, context2);
        this.fragmentView = tm3Var;
        this.C4 = new uk3(this, tm3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new zm3[i8];
        int i9 = 0;
        while (true) {
            byte b9 = 12;
            if (i9 >= i8) {
                break;
            }
            zm3 zm3Var = new zm3(this, context2);
            tm3Var.addView(zm3Var, euh.c(-1.0f, -1));
            zm3Var.s = this.W0;
            this.i0[i9] = zm3Var;
            lp4 lp4Var = new lp4(context2);
            zm3Var.x = lp4Var;
            lp4Var.setViewType(7);
            zm3Var.x.setVisibility(b3);
            zm3Var.addView(zm3Var.x, euh.e(-2, -2, i6));
            wm3 wm3Var = new wm3(this, context2, zm3Var);
            zm3Var.a = wm3Var;
            this.glassEngine.b(wm3Var);
            wm3 wm3Var2 = zm3Var.a;
            zm3Var.b = new wq(wm3Var2, b8);
            wm3Var2.setAllowStopHeaveOperations(true);
            zm3Var.a.setAccessibilityEnabled(r11);
            zm3Var.a.x1(r11, true);
            zm3Var.a.setClipToPadding(r11);
            zm3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                ane.h(yle.U6, getResourceProvider(), zm3Var.a);
            }
            zm3Var.y = new bl3(zm3Var.a, zm3Var);
            zm3Var.a.setVerticalScrollBarEnabled(true);
            zm3Var.a.setInstantClick(true);
            dl3 dl3Var = new dl3(this, zm3Var);
            zm3Var.c = dl3Var;
            dl3Var.i1(1);
            zm3Var.a.setLayoutManager(zm3Var.c);
            zm3Var.a.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
            zm3Var.addView(zm3Var.a, euh.c(-1.0f, -1));
            zm3Var.a.setOnItemClickListener(new f92((Object) this, (Object) zm3Var, (byte) 27));
            zm3Var.a.setOnItemLongClickListener(new gj2(this, zm3Var, r11, (byte) 29));
            zm3Var.f = new ym3(this, zm3Var);
            zm3Var.H = new hg9(zm3Var.a, r11);
            n16 n16Var = new n16(zm3Var.f);
            zm3Var.e = n16Var;
            n16Var.h(zm3Var.a);
            zm3Var.a.setOnScrollListener(new fl3(this, zm3Var));
            zm3Var.w = apa.m1 ? (byte) 2 : r11;
            if (zm3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                zm3Var.n = new gl3(fj6.L0(2131754715), fj6.L0(2131754717), zm3Var);
                boolean F3 = F3();
                gl3 gl3Var = zm3Var.n;
                if (F3) {
                    gl3Var.g();
                } else {
                    gl3Var.b();
                }
                zm3Var.n.X = zm3Var.w != 0 ? true : r11;
            }
            tm3 tm3Var2 = tm3Var;
            int i10 = i9;
            int i11 = i8;
            hl3 hl3Var = new hl3(this, this, context, zm3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, zm3Var);
            context2 = context;
            zm3Var.d = hl3Var;
            hl3Var.O = zm3Var.a;
            hl3Var.U = this.y2;
            if (zm3Var.s == 3) {
                hl3Var.n = getMessagesController().p5() && (um3Var = this.H2) != null && um3Var.K();
            }
            if (nm.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    zm3Var.d.s = j;
                }
            }
            hl3 hl3Var2 = zm3Var.d;
            hl3Var2.P = zm3Var.n;
            zm3Var.a.setAdapter(hl3Var2);
            zm3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? zm3Var.x : null);
            t37 t37Var = new t37(zm3Var.a, zm3Var.c);
            zm3Var.r = t37Var;
            t37Var.c = true;
            t37Var.d = true;
            t37Var.h = new ik3(this, b9);
            if (i10 != 0) {
                this.i0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            tm3Var = tm3Var2;
            i8 = i11;
            i6 = 17;
            b8 = 13;
            r11 = 0;
            b3 = 8;
        }
        tm3 tm3Var3 = tm3Var;
        byte b10 = 3;
        cn3 cn3Var = new cn3(context2);
        this.P1 = cn3Var;
        int i12 = yle.X5;
        cn3Var.setColor(yle.t0(i12));
        tm3Var3.addView(this.P1, euh.e(-1, 100, 48));
        this.F0 = tm3Var3.getChildCount();
        d6a d6aVar = new d6a((Activity) getContext());
        this.d0 = d6aVar;
        tm3Var3.addView(d6aVar, euh.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        d6a d6aVar2 = this.d0;
        nn0 o = awg.o(this.resourceProvider);
        ?? r5 = this.A4;
        in0 b11 = r5.b(d6aVar2, o);
        nu8.s(b11, nm.M(18.0f), 6.666f);
        this.d0.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        this.d0.setBlurredBackground(b11);
        nm4 nm4Var = new nm4(getParentActivity(), null);
        this.f0 = nm4Var;
        nm4Var.setPadding(0, nm.M(3.0f), 0, nm.M(3.0f));
        nm4 nm4Var2 = this.f0;
        nm4Var2.l3 = false;
        nm4Var2.setOnItemClickListener(new jk3(this, b2));
        this.d0.addView(this.f0, euh.e(-1, -1, 48));
        ru4 ru4Var = new ru4(this.resourceProvider, context2, true);
        this.y0 = ru4Var;
        ru4Var.setContentDescription(fj6.L0(2131743974));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new hk3(this, (byte) 19));
        tm3Var3.addView(this.y0, ru4.c());
        ru4 ru4Var2 = new ru4(context2, this.resourceProvider);
        this.x0 = ru4Var2;
        tm3Var3.addView(ru4Var2, ru4.b());
        this.x0.setOnClickListener(new hk3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && mk7.w1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            an5 an5Var = new an5(context2, 2);
            an5Var.s(8.0f);
            an5Var.d = 8000L;
            an5Var.j(true);
            an5Var.h = nm.M(165.0f);
            an5Var.r(true);
            an5Var.v(nm.L2(fj6.L0(2131744132), rlb.l(context2), "%s"));
            an5Var.p(1.0f, -40.0f);
            an5Var.i(getThemedColor(yle.oj));
            an5Var.u0 = new ok3(this, (byte) 13);
            this.t0 = an5Var;
            tm3Var3.addView(an5Var, euh.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        K5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.W0 == 3 || l3()) {
                ub2 ub2Var = new ub2(context2);
                this.D1 = ub2Var;
                ub2Var.setClipChildren(false);
                ?? r0 = this.D1;
                j4g j4gVar = this.w;
                r0.setWindowInsetsProvider(j4gVar);
                ub2 ub2Var2 = this.D1;
                ub2Var2.setInputIslandBubbleDrawable(r5.b(ub2Var2, awg.o(this.resourceProvider)));
                ub2 ub2Var3 = this.D1;
                ub2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(ub2Var3, awg.o(this.resourceProvider)));
                rn0 rn0Var = new rn0(this.B4.b(this.D1, null));
                if (!apa.f() || tuh.e(262144)) {
                    rn0Var.b(nm.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(rn0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                kl3 kl3Var = this.G1;
                if (kl3Var != null) {
                    kl3Var.m1();
                }
                kl3 kl3Var2 = new kl3(this, getParentActivity(), tm3Var3);
                this.G1 = kl3Var2;
                kl3Var2.setInAppInsetsController(j4gVar);
                this.G1.l6 = false;
                tm3Var3.setClipChildren(false);
                tm3Var3.setClipToPadding(false);
                kl3 kl3Var3 = this.G1;
                kl3Var3.getClass();
                kl3Var3.a3 = !nm.E && ((yv1Var = kl3Var3.H3) == null || !yv1Var.isInBubbleMode());
                this.G1.M1(false, false, false);
                this.G1.X1(true, false);
                this.G1.r2.setPadding(0, nm.M(1.0f), nm.M(20.0f), 0);
                f2 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, euh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                tm3Var3.addView(this.D1.getFadeView(), euh.c(-1.0f, -1));
                tm3Var3.addView(this.D1, euh.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new ll3(this));
                ml3 ml3Var = new ml3(this, context2, this.resourceProvider);
                this.H1 = ml3Var;
                int M = nm.M(52.0f);
                int M2 = nm.M(38.0f);
                ml3Var.O = M;
                ml3Var.P = M2;
                ml3 ml3Var2 = this.H1;
                float M3 = nm.M(7.0f);
                float M4 = nm.M(8.0f);
                ml3Var2.S = M3;
                ml3Var2.T = M4;
                ml3 ml3Var3 = this.H1;
                ml3Var3.w0 = true;
                tm3Var3.addView(ml3Var3, euh.e(ex7.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new hk3(this, b));
                this.H1.setOnLongClickListener(new mk3(this, (byte) 0));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                y69.o(this.J1, nm.M(12.0f));
                om3Var = this.D0;
                if (om3Var != null) {
                    in0 b12 = r5.b(om3Var, awg.s(this.resourceProvider));
                    nu8.s(b12, nm.M(18.0f), 6.666f);
                    this.D0.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
                    this.D0.setBlurredBackground(b12);
                    this.D0.l(new ok3(this, (byte) 2), new ok3(this, b));
                    tm3Var3.addView(this.D0, euh.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                nm3Var = this.b0;
                if (nm3Var != null) {
                    nm3Var.setupBlurredBackground(r5.b(nm3Var, awg.o(this.resourceProvider)));
                }
                rl3 rl3Var = new rl3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = rl3Var;
                rl3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? nm.M(68.0f) : nm.O(16.66f));
                rl3 rl3Var2 = this.I0;
                rl3Var2.p0 = false;
                rl3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    mk7.w1(this.currentAccount).M1();
                }
                tm3Var3.addView(this.actionBar, euh.c(-2.0f, -1));
                if (!this.q2) {
                    lo loVar = new lo(context2);
                    this.J3 = loVar;
                    tm3Var3.addView(loVar, euh.e(20, 20, 51));
                }
                nm3Var2 = this.b0;
                if (nm3Var2 != null) {
                    tm3Var3.addView(nm3Var2, euh.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = tm3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(nm.M(4.0f));
                    ane.d(this.actionBar, yle.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    ane.b(this.actionBar, yle.I8, getResourceProvider(), false);
                    ane.a(this.actionBar, yle.H8, getResourceProvider(), false);
                    this.actionBar.Q(getThemedColor(yle.K8), false);
                    this.actionBar.Q(getThemedColor(yle.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    ub ubVar = new ub((byte) 12, context2, this);
                    this.O0 = ubVar;
                    ubVar.setForeground(new ColorDrawable(so2.p(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new hk3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    tm3Var3.addView(this.O0, euh.c(-1.0f, -1));
                }
                this.k1.setColor(getThemedColor(i12));
                this.v3 = false;
                if (this.s2 == null) {
                    s5(true, false, false, false);
                    this.b0.r.setText(this.s2);
                    this.b0.r.setSelection(this.s2.length());
                } else if (this.t2 != null) {
                    s5(true, false, false, true);
                    this.c0.b(true);
                    this.b0.r.setText(this.t2);
                    this.b0.r.setSelection(this.t2.length());
                    this.t2 = null;
                    nm3 nm3Var4 = this.b0;
                    if (nm3Var4 != null) {
                        nm3Var4.setTranslationY(B3() + (-nm.M(36.0f)));
                    }
                } else {
                    s5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                tm3 tm3Var4 = (tm3) this.fragmentView;
                Objects.requireNonNull(tm3Var4);
                aVar3.setDrawBlurBackground(new ao2(tm3Var4, (byte) 26));
                this.K3 = new ul3(this, context2, tm3Var3, context2);
                A5(true, false);
                this.K3.setOpenProgress(f2);
                tm3Var3.addView(this.I0, euh.c(81.0f, -1));
                tm3Var3.addView(this.K3, euh.c(-1.0f, -1));
                this.J0 = new bn3(context2);
                dn3Var = this.O1;
                if (dn3Var != null) {
                    tm3Var3.addView(dn3Var, euh.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && qe2.c(this.e3)) {
                    to2 to2Var = new to2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) fj6.L0(2131751912));
                    spannableStringBuilder2.setSpan(to2Var, 0, 1, 33);
                    w61 w61Var = new w61(context2, this.resourceProvider);
                    this.z0 = w61Var;
                    w61Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new vh3(this, new ze[1], b10));
                    o02 o02Var = new o02(getContext());
                    this.A0 = o02Var;
                    o02Var.setupColorKey(yle.U6);
                    this.A0.setFadeZoneBottom(nm.M(f) + nm.n);
                    this.A0.setFadeHeightBottom(nm.M(24.0f));
                    tm3Var3.addView(this.A0, euh.g());
                    tm3Var3.addView(this.z0, euh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
                }
                M5(false);
                D5(false);
                i3();
                f3();
                h3();
                g3();
                e3();
                Y2();
                this.b0.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new ik3(this, (byte) 6);
                View view = this.fragmentView;
                ik3 ik3Var = new ik3(this, (byte) 7);
                WeakHashMap weakHashMap = cif.a;
                uhf.i(view, ik3Var);
                return this.fragmentView;
            }
        } else {
            dn3 dn3Var2 = new dn3(context2);
            this.O1 = dn3Var2;
            byte b13 = 17;
            dn3Var2.setOnAnimatedHeightChangedListener(new ok3(this, b13));
            in0 a5 = r5.a(this.O1);
            a5.q(awg.o(this.resourceProvider));
            a5.r(nm.M(7.0f));
            f = 72.0f;
            this.O1.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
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
            il3 il3Var = new il3(this, context2, this, (byte) 0);
            this.K1 = il3Var;
            this.L1.addView(il3Var);
            il3 il3Var2 = new il3(this, context2, this, (byte) 1);
            this.M1 = il3Var2;
            this.N1.addView(il3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            zn3 zn3Var = new zn3(context2);
            this.R1 = zn3Var;
            zn3Var.setBackground(yle.L0(false));
            y5();
            t81.l0(new dk3(this, (byte) 0));
            t81.u0(new ga2(this, b13));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                iq2 iq2Var = new iq2(this.resourceProvider, context2, true);
                this.V1 = iq2Var;
                iq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, fj6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(yle.L0(false));
                this.V1.setOnClickListener(new hk3(this, b2));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f2 = 0.0f;
        om3Var = this.D0;
        if (om3Var != null) {
        }
        nm3Var = this.b0;
        if (nm3Var != null) {
        }
        rl3 rl3Var3 = new rl3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = rl3Var3;
        rl3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? nm.M(68.0f) : nm.O(16.66f));
        rl3 rl3Var22 = this.I0;
        rl3Var22.p0 = false;
        rl3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            mk7.w1(this.currentAccount).M1();
        }
        tm3Var3.addView(this.actionBar, euh.c(-2.0f, -1));
        if (!this.q2) {
        }
        nm3Var2 = this.b0;
        if (nm3Var2 != null) {
        }
        this.B0 = tm3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        ane.b(this.actionBar, yle.I8, getResourceProvider(), false);
        ane.a(this.actionBar, yle.H8, getResourceProvider(), false);
        this.actionBar.Q(getThemedColor(yle.K8), false);
        this.actionBar.Q(getThemedColor(yle.L8), true);
        if (!this.q2) {
            ub ubVar2 = new ub((byte) 12, context2, this);
            this.O0 = ubVar2;
            ubVar2.setForeground(new ColorDrawable(so2.p(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new hk3(this, (byte) 6));
            this.O0.setVisibility(8);
            tm3Var3.addView(this.O0, euh.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        tm3 tm3Var42 = (tm3) this.fragmentView;
        Objects.requireNonNull(tm3Var42);
        aVar32.setDrawBlurBackground(new ao2(tm3Var42, (byte) 26));
        this.K3 = new ul3(this, context2, tm3Var3, context2);
        A5(true, false);
        this.K3.setOpenProgress(f2);
        tm3Var3.addView(this.I0, euh.c(81.0f, -1));
        tm3Var3.addView(this.K3, euh.c(-1.0f, -1));
        this.J0 = new bn3(context2);
        dn3Var = this.O1;
        if (dn3Var != null) {
        }
        if (this.d3 != 0) {
            to2 to2Var2 = new to2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) fj6.L0(2131751912));
            spannableStringBuilder22.setSpan(to2Var2, 0, 1, 33);
            w61 w61Var2 = new w61(context2, this.resourceProvider);
            this.z0 = w61Var2;
            w61Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new vh3(this, new ze[1], b10));
            o02 o02Var2 = new o02(getContext());
            this.A0 = o02Var2;
            o02Var2.setupColorKey(yle.U6);
            this.A0.setFadeZoneBottom(nm.M(f) + nm.n);
            this.A0.setFadeHeightBottom(nm.M(24.0f));
            tm3Var3.addView(this.A0, euh.g());
            tm3Var3.addView(this.z0, euh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
        }
        M5(false);
        D5(false);
        i3();
        f3();
        h3();
        g3();
        e3();
        Y2();
        this.b0.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new ik3(this, (byte) 6);
        View view2 = this.fragmentView;
        ik3 ik3Var2 = new ik3(this, (byte) 7);
        WeakHashMap weakHashMap2 = cif.a;
        uhf.i(view2, ik3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        ru4.d(this.p0, mob.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, h16 h16Var) {
        if (this.currentAccount != i) {
            h16Var.v();
            if (getParentActivity() == null) {
                return;
            }
            um3 um3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            kl3 kl3Var = this.G1;
            CharSequence fieldText = kl3Var != null ? kl3Var.getFieldText() : null;
            launchActivity.P0(i);
            an3 an3Var = new an3(this.arguments);
            an3Var.H2 = um3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    an3Var.g5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        an3Var.K2 = null;
                    } else {
                        an3Var.K2 = charSequence;
                        an3Var.J2 = null;
                        an3Var.I2 = null;
                        if (an3Var.G1 != null) {
                            an3Var.K2(fieldText);
                        } else {
                            an3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                an3Var.I2 = null;
            } else {
                an3Var.I2 = arrayList;
                an3Var.J2 = null;
                an3Var.R2 = false;
                if (an3Var.G1 != null) {
                    an3Var.K2(fieldText);
                } else {
                    an3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(an3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        zm3 zm3Var;
        if (apa.o() <= 1 || !tuh.e(32768)) {
            return;
        }
        zm3[] zm3VarArr = this.i0;
        if (z) {
            if (zm3VarArr != null && (zm3Var = zm3VarArr[0]) != null) {
                zm3Var.setLayerType(2, null);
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
        if (zm3VarArr != null) {
            int i = 0;
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i >= zm3VarArr2.length) {
                    break;
                }
                zm3 zm3Var2 = zm3VarArr2[i];
                if (zm3Var2 != null) {
                    zm3Var2.setLayerType(0, null);
                    zm3Var2.setClipChildren(true);
                    zm3Var2.setClipToPadding(true);
                    zm3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            rl3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058f, code lost:
    
        if (qe2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        sj7 sj7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        e7a e7aVar;
        e7a e7aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == ex7.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i9 >= zm3VarArr.length) {
                    break;
                }
                zm3 zm3Var = zm3VarArr[i9];
                boolean Q4 = Q4(zm3Var);
                if (this.E3 && Q4) {
                    nm.i3(new ex2(this, zm3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(zm3Var);
                }
                i9++;
            }
            om3 om3Var = this.D0;
            if (om3Var != null && om3Var.getVisibility() == 0) {
                this.D0.d();
            }
            N5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == ex7.z5) {
            O5(0, true);
            zm3[] zm3VarArr2 = this.i0;
            if (zm3VarArr2 != null) {
                for (zm3 zm3Var2 : zm3VarArr2) {
                    if (zm3Var2.getVisibility() == 0 && Q4(zm3Var2)) {
                        ok3 ok3Var = this.W3;
                        nm.r(ok3Var);
                        nm.i3(ok3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (this.d3 != dxbVar.id) {
                return;
            }
            this.f3 = dxbVar;
            S2(false);
            if (this.i0 == null || this.X1) {
                return;
            }
            while (true) {
                zm3[] zm3VarArr3 = this.i0;
                if (i6 >= zm3VarArr3.length) {
                    return;
                }
                W4(zm3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == ex7.f2) {
                om3 om3Var2 = this.D0;
                if (om3Var2 == null || om3Var2.getVisibility() != 0) {
                    return;
                }
                om3 om3Var3 = this.D0;
                int defaultTabId = om3Var3.getDefaultTabId();
                ov ovVar = om3Var3.J;
                ArrayList arrayList2 = om3Var3.h;
                int i10 = om3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                xk4 xk4Var = (xk4) arrayList2.get(i10);
                if (xk4Var.d == om3Var3.N.l(xk4Var.a) || om3Var3.N.l(xk4Var.a) < 0) {
                    return;
                }
                ovVar.n1();
                if (om3Var3.r0.get(i10) != xk4Var.a(true) || om3Var3.m0) {
                    om3Var3.m0 = true;
                    om3Var3.requestLayout();
                    ovVar.setItemAnimator(om3Var3.x0);
                    n82 n82Var = om3Var3.M;
                    if (n82Var != null) {
                        n82Var.f();
                    }
                    om3Var3.Q = 0;
                    xk4 e = om3Var3.e();
                    if (e != null) {
                        e.b(fj6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        om3Var3.Q = y69.v(24.0f, ((xk4) arrayList2.get(i11)).a(true), om3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == ex7.i5) {
                O5(0, true);
                return;
            }
            if (i == ex7.h5) {
                O5(0, true);
                return;
            }
            if (i == ex7.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        zm3[] zm3VarArr4 = this.i0;
                        if (i12 >= zm3VarArr4.length) {
                            break;
                        }
                        wm3 wm3Var = zm3VarArr4[i12].a;
                        if (wm3Var != null) {
                            for (int i13 = 0; i13 < wm3Var.getChildCount(); i13++) {
                                View childAt = wm3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                om3 om3Var4 = this.D0;
                if (om3Var4 != null) {
                    om3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == ex7.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.t(true);
                    return;
                }
                return;
            }
            if (i == ex7.J4) {
                E5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                O5(num.intValue(), true);
                om3 om3Var5 = this.D0;
                if (om3Var5 != null && om3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = mk7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = mk7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        bxb O0 = getMessagesController().O0(Long.valueOf(this.d3));
                        this.e3 = O0;
                        this.actionBar.setTitle(gj3.l(O0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = mk7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                J5(t9f.h(i2).f(), true);
                return;
            }
            int i18 = ex7.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == ex7.a0) {
                O5(0, true);
                return;
            }
            if (i == ex7.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                ru4 ru4Var = this.x0;
                if (ru4Var != null) {
                    z2 = ru4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (zm3 zm3Var3 : this.i0) {
                    zm3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(i63.f);
                    this.h0.addUpdateListener(new fk3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    zm3[] zm3VarArr5 = this.i0;
                    if (i19 >= zm3VarArr5.length) {
                        break;
                    }
                    if (!zm3VarArr5[i19].a() || getMessagesController().F0() > 10) {
                        z4 = true;
                    } else {
                        this.i0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    O5(0, true);
                    return;
                }
                return;
            }
            if (i != ex7.j0) {
                if (i == ex7.h0) {
                    O5(0, true);
                    return;
                }
                if (i == ex7.I || i == ex7.J || i == ex7.L) {
                    int i20 = mk7.A5;
                    O5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == ex7.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == ex7.R0) {
                    im3 im3Var = this.G0;
                    if (im3Var == null || (e7aVar2 = im3Var.h0) == null || (i5 = e7aVar2.l0) == 15) {
                        return;
                    }
                    int i21 = e7aVar2.w0;
                    cn7.c0(i21).a.b(new mu(i21, i5, (Object) new qo3(e7aVar2), (byte) 5));
                    return;
                }
                if (i == ex7.u0) {
                    int i22 = mk7.A5;
                    O5(32768, true);
                    return;
                }
                if (i == ex7.U0) {
                    im3 im3Var2 = this.G0;
                    if (im3Var2 == null || (e7aVar = im3Var2.h0) == null) {
                        return;
                    }
                    e7aVar.f();
                    return;
                }
                if (i == ex7.V1) {
                    int connectionState = ConnectionsManager.getInstance(j5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        E5(true, false);
                        return;
                    }
                    return;
                }
                if (i == ex7.k5) {
                    E5(true, false);
                    im3 im3Var3 = this.G0;
                    if (im3Var3 != null) {
                        int currentPosition = im3Var3.getCurrentPosition();
                        ap0 ap0Var = im3Var3.c0;
                        I5(ap0Var != null && ap0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == ex7.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        k2d k2dVar = (k2d) objArr[1];
                        bxb bxbVar = (bxb) objArr[2];
                        if (k2dVar == null || !k2dVar.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        Runnable wk3Var = new wk3(this, bxbVar, longValue, booleanValue, k2dVar, z);
                        q3();
                        if (this.C0[0] == null) {
                            wk3Var.run();
                            return;
                        }
                        if (qe2.c0(bxbVar)) {
                            wk3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(booleanValue ? 1 : 95, longValue, wk3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == ex7.f0) {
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
                if (i == ex7.P2) {
                    A5(true, true);
                    N5(-1, true);
                    return;
                }
                if (i == ex7.Q2) {
                    z3 = true;
                } else if (i != ex7.R2) {
                    if (i == ex7.S2) {
                        m5();
                        return;
                    }
                    if (i == ex7.u1) {
                        o5();
                        y5();
                        mk7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                kp6 kp6Var = new kp6();
                                ok3 ok3Var2 = new ok3(this, (byte) 14);
                                ok3 ok3Var3 = new ok3(this, b2);
                                boolean z5 = c == 2;
                                kp6Var.J = (byte) 3;
                                kp6Var.a = 12;
                                kp6Var.j0 = ok3Var2;
                                kp6Var.k0 = ok3Var3;
                                kp6Var.m0 = z5;
                                kp6Var.n0 = true;
                                presentFragment(kp6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == ex7.M) {
                            ru4 ru4Var2 = this.x0;
                            if (ru4Var2 != null) {
                                ru4Var2.b.a(true, true);
                            }
                            zm3[] zm3VarArr6 = this.i0;
                            if (zm3VarArr6 != null) {
                                for (zm3 zm3Var4 : zm3VarArr6) {
                                    hl3 hl3Var = zm3Var4.d;
                                    hl3Var.U = false;
                                    hl3Var.e = true;
                                    hl3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ex7.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            im3 im3Var4 = this.G0;
                            HashMap hashMap = im3Var4.F0;
                            SparseArray sparseArray = im3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof vl4) {
                                    ((vl4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < im3Var4.getChildCount(); i25++) {
                                if (im3Var4.getChildAt(i25) instanceof vl4) {
                                    ((vl4) im3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            im3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                ol4 ol4Var = (ol4) arrayList4.get(i26);
                                dc7 dc7Var = (dc7) hashMap.get(ol4Var);
                                if (dc7Var != null) {
                                    long E0 = dc7.E0(dc7Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (dc7Var.j1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(ol4Var);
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
                                im3Var4.D0.a(hashMap.size(), true);
                                r7 r7Var = im3Var4.I0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ex7.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    zm3[] zm3VarArr7 = this.i0;
                                    if (i7 >= zm3VarArr7.length) {
                                        break;
                                    }
                                    in3 in3Var = zm3VarArr7[i7].d.T;
                                    if (in3Var != null) {
                                        in3Var.a.clear();
                                        in3Var.b.clear();
                                        in3Var.c.clear();
                                        in3Var.d.clear();
                                        nm.r(in3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = au1.m1;
                            return;
                        }
                        if (i == ex7.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            lr5 lr5Var = this.parentLayout;
                            if (lr5Var == null || lr5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == ex7.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == ex7.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                eb3 eb3Var = this.a4;
                                if (!booleanValue3) {
                                    if (eb3Var == null || eb3Var.getTag() == null) {
                                        return;
                                    }
                                    eb3 eb3Var2 = this.a4;
                                    eb3Var2.animate().setListener(null).cancel();
                                    eb3Var2.animate().setListener(new u5((Object) this, (Object) eb3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (eb3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    eb3 eb3Var3 = new eb3(context);
                                    LinearLayout j = y69.j(context, 1);
                                    lc9 lc9Var = new lc9(context);
                                    lc9Var.f(R.raw.db_migration_placeholder, ex7.f2, ex7.f2, null);
                                    lc9Var.getAnimatedDrawable().G(1);
                                    lc9Var.d();
                                    j.addView(lc9Var, euh.r(ex7.f2, ex7.f2, 1));
                                    TextView textView = new TextView(context);
                                    eu2.q(24.0f, 1, 2131747310, textView, null);
                                    int i30 = yle.A6;
                                    ane.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView l = y69.l(j, textView, euh.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    l.setLineSpacing(nm.M(2.0f), 1.0f);
                                    eu2.q(14.0f, 1, 2131747309, l, null);
                                    ane.X(l, i30, null);
                                    l.setGravity(1);
                                    TextView l2 = y69.l(j, l, euh.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    eu2.q(14.0f, 1, 2131747308, l2, null);
                                    ane.X(l2, i30, null);
                                    l2.setGravity(1);
                                    j.addView(l2, euh.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    eb3Var3.addView(j, euh.e(-1, -2, 16));
                                    ane.h(yle.X5, null, eb3Var3);
                                    eb3Var3.setOnTouchListener(new db3());
                                    this.a4 = eb3Var3;
                                    eb3Var3.setAlpha(0.0f);
                                    ((tm3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == ex7.j5) {
                            U2();
                            return;
                        }
                        if (i == ex7.v5) {
                            J5((k2d) objArr[0], true);
                            return;
                        }
                        if (i == ex7.o5) {
                            J5(t9f.h(i2).f(), true);
                            K5();
                            return;
                        }
                        if (i == ex7.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().m3(this.b3);
                            return;
                        }
                        if (i == ex7.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                zm3[] zm3VarArr8 = this.i0;
                                if (i8 >= zm3VarArr8.length) {
                                    return;
                                }
                                zm3 zm3Var5 = zm3VarArr8[i8];
                                if (zm3Var5 != null && (((i3 = zm3Var5.s) == 7 || i3 == 8) && (sj7Var = getMessagesController().Q[zm3Var5.s - 7]) != null && intValue5 == sj7Var.a)) {
                                    zm3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != ex7.R1) {
                                if (i == ex7.E5) {
                                    M5(this.Z);
                                    O5(0, true);
                                    return;
                                }
                                if (i == ex7.c3) {
                                    K5();
                                    return;
                                }
                                if (i == ex7.g3) {
                                    y5();
                                    return;
                                }
                                if (i == ex7.p5) {
                                    y5();
                                    return;
                                }
                                if (i == ex7.E3 || i == ex7.G3) {
                                    y5();
                                    return;
                                } else if (i == ex7.W3) {
                                    y5();
                                    return;
                                } else {
                                    if (i == ex7.X3) {
                                        y5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                zm3[] zm3VarArr9 = this.i0;
                                if (i31 >= zm3VarArr9.length) {
                                    return;
                                }
                                zm3 zm3Var6 = zm3VarArr9[i31];
                                if (zm3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < zm3Var6.a.getChildCount()) {
                                            View childAt2 = zm3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof yi3) {
                                                yi3 yi3Var = (yi3) childAt2;
                                                if (longValue4 == yi3Var.getDialogId()) {
                                                    yi3Var.w();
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
                N5(-1, true);
                return;
            }
            if (this.i0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                zm3[] zm3VarArr10 = this.i0;
                if (i33 >= zm3VarArr10.length) {
                    int i34 = mk7.A5;
                    O5(512, true);
                    return;
                }
                if (zm3VarArr10[i33].a() && nm.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    bn7 bn7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = bn7Var.a;
                        if (longValue5 == j2 && longValue6 == bn7Var.b) {
                            bn7Var.a = 0L;
                            bn7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        bn7Var.a = longValue5;
                        bn7Var.b = longValue6;
                    }
                    this.i0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof ny0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e, xq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        ul3 ul3Var;
        ub ubVar;
        om3 om3Var;
        if (!this.v3 && (((ul3Var = this.K3) == null || !ul3Var.c()) && (((ubVar = this.O0) == null || ubVar.getVisibility() != 0) && ((om3Var = this.D0) == null || !om3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                om3 om3Var2 = this.D0;
                boolean z2 = om3Var2 == null || om3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                om3 om3Var3 = this.D0;
                boolean z3 = om3Var3 == null || om3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                apa.m(this.currentAccount);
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

    public final void e3() {
        ub ubVar;
        boolean z = !this.o2 && ((ubVar = this.O0) == null || ubVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        zd3 zd3Var = this.N3;
        if (zd3Var != null) {
            ((yq6) zd3Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        mk7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        zm3[] zm3VarArr = this.i0;
        if (zm3VarArr != null) {
            int paddingTop = zm3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i >= zm3VarArr2.length) {
                    break;
                }
                zm3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        o41 o41Var = this.t3;
        if (o41Var != null) {
            o41Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            lo loVar = this.J3;
            float f2 = (int) f;
            float f3 = loVar.f;
            loVar.h = f2;
            loVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(mvh.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    public final void f3() {
        Z2();
        ru4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            mk7.w1(this.currentAccount).A4(0L, "USERPIC_SETUP");
            y5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (apa.o() != 0) {
            tuh.e(32768);
        }
        w5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        h16 h16Var = this.P0;
        if (h16Var != null) {
            h16Var.v();
        }
    }

    public final void g3() {
        String M0 = fj6.M0(A3() > 0.5f ? 2131745235 : 2131745342, null);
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
        mk7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(ex7.r, Boolean.TRUE);
        getMessagesController().H(this.b3);
        int i2 = this.b3;
        if (i2 == 0 || v3(this.currentAccount, this.i0[0].s, i2, false).size() != 0) {
            return;
        }
        this.i0[0].a.setEmptyView(null);
        this.i0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void g5(CharSequence charSequence, String str) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final gr5 getBackButtonState() {
        return (N3() || this.K3.f) ? gr5.a : gr5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? ex7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new fk3(this, (byte) 1));
        this.j4.setInterpolator(i63.g);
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
        r7 r7Var = this.q0;
        if (r7Var != null) {
            arrayList.add(new cne(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.n8));
        }
        int i2 = this.b3;
        im3 im3Var = this.G0;
        if (i2 == 0) {
            if (im3Var != null) {
                arrayList.add(new cne(im3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
            }
            arrayList.add(new cne(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{yle.q1}, (bne) null, !this.a0 ? yle.u8 : yle.Pl));
            arrayList.add(new cne(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
            arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        } else {
            if (im3Var != null) {
                arrayList.add(new cne(im3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
            }
            arrayList.add(new cne(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{yle.q1}, (bne) null, !this.a0 ? yle.J8 : yle.Pl));
            arrayList.add(new cne(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K8));
            arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.L8));
        }
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = yle.s8;
        arrayList.add(new cne(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.D()) {
                arrayList.add(new cne(this.D0, 0, new Class[]{cl4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bne) null, yle.E8));
                arrayList.add(new cne(this.D0.getTabsContainer(), 262148, new Class[]{zk4.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.C8));
                arrayList.add(new cne(this.D0.getTabsContainer(), 262148, new Class[]{zk4.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.D8));
                arrayList.add(new cne(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F8));
            } else {
                arrayList.add(new cne(this.D0, 0, new Class[]{cl4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bne) null, yle.pi));
                arrayList.add(new cne(this.D0.getTabsContainer(), 262148, new Class[]{zk4.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.oi));
                arrayList.add(new cne(this.D0.getTabsContainer(), 262148, new Class[]{zk4.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.ni));
            }
        }
        arrayList.addAll(i1i.a(new v20(this, (byte) 6), yle.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                im3 im3Var2 = this.G0;
                if (im3Var2 != null) {
                    view = im3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new cne(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c6));
                        arrayList.add(new cne(view2, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
                        int i5 = kd5.h;
                        arrayList.add(new cne(view2, 4, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                zm3[] zm3VarArr = this.i0;
                if (zm3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < zm3VarArr.length ? zm3VarArr[i4].a : null;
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
                zm3[] zm3VarArr2 = this.i0;
                if (i6 >= zm3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    wm3 wm3Var = zm3VarArr2[i6].a;
                    int i7 = yle.X5;
                    arrayList.add(new cne(wm3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i7));
                    i = i7;
                } else {
                    wm3 wm3Var2 = zm3VarArr2[i6].a;
                    int i8 = yle.X5;
                    arrayList.add(new cne(wm3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i8));
                    i = i8;
                }
                boolean z = apa.a;
                int i9 = yle.k6;
                arrayList.add(new cne(this.i0[i6].a, 0, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i9));
                arrayList.add(new cne(this.i0[i6].a, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, i9));
                arrayList.add(new cne(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new cne((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new cne(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.oj));
            i10++;
        }
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.i5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.k7));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.k5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.l5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.D5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.n5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.o5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.p5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.q5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.r5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.t5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.y5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.C5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.u5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.v5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.z5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.E5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.G5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.H5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.I5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.J5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.L5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.M5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.O5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.P5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.rj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.sj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.wj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.xj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.yj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.zj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Aj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Bj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Cj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Dj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ej));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Fj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Gj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ch));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Dh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Eh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Fh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Gh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Hh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ih));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Jh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Kh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Lh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Mh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Nh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Oh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Rh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Sh));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Th));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ph));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qh));
        nm4 nm4Var = this.f0;
        if (nm4Var != null) {
            arrayList.addAll(nm4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        eu3 eu3Var = this.l0;
        if (eu3Var != null) {
            eu3Var.updateColors();
            this.l0.invalidate();
        }
        im3 im3Var3 = this.G0;
        if (im3Var3 != null) {
            y6a y6aVar = im3Var3.f0;
            SparseArray sparseArray = im3Var3.h;
            le8 le8Var = im3Var3.e0;
            for (int i11 = 0; i11 < le8Var.getChildCount(); i11++) {
                View childAt = le8Var.getChildAt(i11);
                if ((childAt instanceof l59) || (childAt instanceof yi3) || (childAt instanceof nl5)) {
                    arrayList.add(new cne(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                }
            }
            for (int i12 = 0; i12 < im3Var3.getChildCount(); i12++) {
                if (im3Var3.getChildAt(i12) instanceof vl4) {
                    arrayList.addAll(((vl4) im3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof vl4) {
                    arrayList.addAll(((vl4) view3).getThemeDescriptions());
                }
            }
            vl4 vl4Var = im3Var3.S0;
            if (vl4Var != null) {
                arrayList.addAll(vl4Var.getThemeDescriptions());
            }
            arrayList.add(new cne(y6aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne(y6aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s6));
            arrayList.addAll(i1i.a(new v20(im3Var3, (byte) 17), yle.s8));
        }
        zn3 zn3Var = this.R1;
        byte b = 18;
        if (zn3Var != null) {
            arrayList.addAll(i1i.a(new v20(new fd3((Object) zn3Var, (byte) 8), b), yle.X5, yle.A6, yle.s6));
        }
        q7f q7fVar = this.S1;
        if (q7fVar != null) {
            arrayList.addAll(i1i.a(new v20(new fd3((Object) q7fVar, (byte) 9), b), yle.X5, yle.A6, yle.s6, yle.C6, yle.k7));
        }
        m9 m9Var = this.Q1;
        if (m9Var != null) {
            arrayList.addAll(i1i.a(new v20(new fd3((Object) m9Var, (byte) 10), b), yle.X5, yle.A6, yle.s6, yle.C6, yle.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - mvh.a(((-this.R) - y3()) / nm.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(int i, long j, bxb bxbVar, boolean z, boolean z2) {
        bxb bxbVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && qe2.T(bxbVar)) {
            bxbVar2 = bxbVar;
            if (!bxbVar2.megagroup || qe2.t0(bxbVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            bxbVar2 = bxbVar;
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
                    if (((g0c) this.W1.get(i3)).id == j) {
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
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new lk3(this, i, j, bxbVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((g0c) arrayList2.get(i6)).id == j) {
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

    public final void h5(float f) {
        if (apa.o() <= 0) {
            boolean z = z21.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (apa.o() > 1 && tuh.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-nm.M(40.0f));
                rl3 rl3Var = this.I0;
                if (rl3Var != null) {
                    rl3Var.setTranslationX(f2);
                }
                nm3 nm3Var = this.b0;
                if (nm3Var != null) {
                    nm3Var.setTranslationX(f2);
                }
                ul3 ul3Var = this.K3;
                if (ul3Var == null || ul3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -nm.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            rl3 rl3Var2 = this.I0;
            if (rl3Var2 != null) {
                rl3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            nm3 nm3Var2 = this.b0;
            if (nm3Var2 != null) {
                nm3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            ul3 ul3Var2 = this.K3;
            if (ul3Var2 == null || ul3Var2.getFragmentView() == null) {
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

    public final void i3() {
        if (this.d0 != null) {
            float f = (this.e0 != null ? 1.0f : 0.0f) * this.b.e;
            float V1 = nm.V1(0.98f, 1.0f, f);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f);
            this.d0.setVisibility(f > 0.0f ? 0 : 8);
        }
        pjf pjfVar = this.e0;
        fo0 fo0Var = this.s;
        if (pjfVar != null) {
            float f2 = 1.0f - fo0Var.e;
            pjfVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        nm4 nm4Var = this.f0;
        if (nm4Var != null) {
            float f3 = fo0Var.e;
            nm4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", t9f.h(this.currentAccount).e());
        presentFragment(new yv1(bundle));
    }

    public final void i5(zm3 zm3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            zm3Var.a.setViewsOffset(f);
            zm3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= nm.M(90.0f) || this.Y) {
                return;
            }
            rl3 rl3Var = this.I0;
            ValueAnimator valueAnimator = rl3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                rl3Var.i(rl3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new ok3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        ul3 ul3Var;
        return (this.o2 || (ul3Var = this.K3) == null || ul3Var.getFragment() == null) ? so2.h(getThemedColor(yle.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        if (this.G0 == null || this.actionBar == null) {
            return;
        }
        int i = nm.n;
        int M = nm.M(this.a);
        int i2 = this.t4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.e0 != null ? nm.M(50.0f) : 0);
        dn3 dn3Var = this.O1;
        int c = M2 + (dn3Var != null ? (int) dn3Var.c(nm.M(7.0f)) : 0);
        im3 im3Var = this.G0;
        SparseArray sparseArray = im3Var.h;
        im3Var.Z0 = c;
        im3Var.a1 = i;
        le8 le8Var = im3Var.e0;
        if (z) {
            le8Var.y1(0, c, 0, i);
        } else {
            le8Var.setPadding(0, c, 0, i);
        }
        im3Var.S0.j(im3Var.Z0, im3Var.a1, z);
        y6a y6aVar = im3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) y6aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = im3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != im3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = im3Var.a1;
            y6aVar.requestLayout();
        }
        l7a.Q(im3Var.l0, im3Var.o0, im3Var.Z0, im3Var.a1, z);
        l7a.Q(im3Var.q0, im3Var.t0, im3Var.Z0, im3Var.a1, z);
        l7a.Q(im3Var.x0, im3Var.A0, im3Var.Z0, im3Var.a1, z);
        rt8 rt8Var = im3Var.v0;
        int i5 = im3Var.Z0;
        int i6 = im3Var.a1;
        rt8Var.setClipToPadding(false);
        l8f l8fVar = rt8Var.c;
        rt8Var.N = z;
        rt8Var.setPadding(0, i5, 0, i6);
        if (z) {
            l8fVar.y1(0, i5, 0, i6);
        } else {
            l8fVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) l8fVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        rt8Var.N = false;
        z5a z5aVar = im3Var.M0;
        if (z5aVar != null) {
            z5aVar.b(im3Var.Z0, im3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof vl4) {
                ((vl4) view).j(im3Var.Z0, im3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < im3Var.getChildCount(); i8++) {
            if (im3Var.getChildAt(i8) instanceof vl4) {
                ((vl4) im3Var.getChildAt(i8)).j(im3Var.Z0, im3Var.a1, z);
            }
        }
    }

    public final void j4(wrb wrbVar, LaunchActivity launchActivity) {
        wrbVar.side_menu_disclaimer_needed = false;
        wrbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, wrbVar, null, true);
        zz6 e0 = zz6.e0(this.currentAccount);
        esb esbVar = e0.b;
        if (esbVar != null) {
            e0.getMessagesStorage().a.b(new ef7((Object) e0, (Object) esbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5() {
        getContactsController().B();
        kt ktVar = new kt(getParentActivity(), this.currentAccount, getResourceProvider(), new ah3(this, r1, (byte) 3), new fd3((Object) r1, (byte) 6));
        dz0 j = nu8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ktVar;
        j.V0 = (byte) 49;
        j.show();
        dz0[] dz0VarArr = {j};
        j.F(yle.b5);
    }

    @Override // xq6
    public final e75 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = nm.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(wrb wrbVar, LaunchActivity launchActivity) {
        o6e o6eVar = new o6e();
        o6eVar.bot = mk7.w1(this.currentAccount).s1(wrbVar.bot_id);
        o6eVar.enabled = true;
        o6eVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(o6eVar, new dp0((Object) this, (Object) wrbVar, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k5(yi3 yi3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        an3 an3Var;
        char c;
        long j3;
        sj7 sj7Var;
        boolean[] zArr;
        ?? r5;
        an3 an3Var2;
        long j4;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        int i3;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        final long j5;
        int i5;
        boolean z5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        ArrayList arrayList2;
        cm3 cm3Var;
        a8 a8Var;
        boolean z6;
        final an3 an3Var3 = this;
        int i7 = ex7.s;
        boolean Y = qe2.Y(yi3Var.k2);
        byte b3 = 0;
        if (!yi3Var.U()) {
            long dialogId = yi3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = yi3Var.getMessageId();
            if (!gj3.B(dialogId)) {
                if (gj3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (an3Var3.d3 == 0 || ((b = dr2.b(an3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        bxb O0 = an3Var3.getMessagesController().O0(Long.valueOf(-dialogId));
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
                boolean z7 = an3Var3.d3 == j && an3Var3.getMessagesController().r4.Z0.f && an3Var3.getMessagesController().Q0 && an3Var3.getMessagesController().L0 != null && an3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(an3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    cm3 cm3Var2 = new cm3(an3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(an3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    cm3Var2.addView(linearLayout3);
                    int size = an3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    a8 a8Var2 = null;
                    while (i8 < size) {
                        final sj7 sj7Var2 = (sj7) an3Var3.getMessagesController().L0.get(i8);
                        if (sj7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = sj7Var2.a(j5.a(an3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList z0 = xl4.z0(an3Var3, sj7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, an3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = sj7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            cm3 cm3Var3 = cm3Var2;
                            Spannable Q5 = dc7.Q5(oz3.m(str, paint.getFontMetricsInt(), false, null, 0), sj7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(sj7Var2.n ? 26 : 0);
                            i5 = size;
                            a8Var3.k(Q5, 0, new ks4(an3Var3.getParentActivity(), R.drawable.msg_folders, sj7Var2.m));
                            a8Var3.getTextView().setEmojiColor(an3Var3.getThemedColor(yle.xi));
                            a8Var3.setMinimumWidth(ex7.p2);
                            z5 = Y;
                            i6 = i8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            cm3Var = cm3Var3;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: vk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    sj7 sj7Var3 = sj7Var2;
                                    LongSparseIntArray longSparseIntArray = sj7Var3.j;
                                    an3 an3Var4 = an3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = z0;
                                    long j7 = j5;
                                    if (z8) {
                                        sj7Var3.h.remove(Long.valueOf(j7));
                                        sj7Var3.i.add(Long.valueOf(j7));
                                        ik4.H0(sj7Var3, sj7Var3.g, sj7Var3.b, sj7Var3.c, sj7Var3.n, sj7Var3.m, sj7Var3.h, sj7Var3.i, longSparseIntArray, false, false, true, true, false, an3Var4, null);
                                        an3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), sj7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                sj7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            sj7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            ik4.H0(sj7Var3, sj7Var3.g, sj7Var3.b, sj7Var3.c, sj7Var3.n, sj7Var3.m, sj7Var3.h, sj7Var3.i, longSparseIntArray, false, false, true, true, false, an3Var4, null);
                                            sj7Var3 = sj7Var3;
                                        }
                                        an3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), sj7Var3, null, null);
                                    }
                                    an3Var4.H3(true);
                                    an3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            an3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            cm3Var2 = cm3Var;
                            Y = z5;
                            z7 = z6;
                            size = i5;
                            a8Var2 = a8Var;
                            i8 = i6 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i5 = size;
                        z5 = Y;
                        i6 = i8;
                        a8Var = a8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        cm3Var = cm3Var2;
                        z6 = z7;
                        dialogId = j5;
                        an3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        cm3Var2 = cm3Var;
                        Y = z5;
                        z7 = z6;
                        size = i5;
                        a8Var2 = a8Var;
                        i8 = i6 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    a8 a8Var4 = a8Var2;
                    cm3 cm3Var4 = cm3Var2;
                    z2 = z7;
                    b2 = 2;
                    if (a8Var4 != null) {
                        a8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(yle.B8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.k(fj6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(ex7.p2);
                        a8Var5.setOnClickListener(new uh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, b2));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, euh.o(-1, 8));
                        linearLayout2.addView(cm3Var4);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    z2 = z7;
                    b2 = 2;
                    linearLayout = null;
                }
                e[] eVarArr = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? (byte) 3 : b2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    a8 a8Var6 = new a8(getParentActivity(), true, false);
                    a8Var6.k(fj6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(ex7.p2);
                    a8Var6.setOnClickListener(new vh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new ao2(eVarArr, (byte) 27));
                }
                if (z) {
                    an3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (yi3Var.getHasUnread()) {
                        a8Var7.k(fj6.M0(2131748287, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.k(fj6.M0(2131748286, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(ex7.p2);
                    an3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new uh(an3Var, yi3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
                int i9 = an3Var.i0[c].s;
                boolean z8 = (i9 == 7 || i9 == 8) && (!an3Var.actionBar.D() || an3Var.actionBar.E(null));
                if (z8) {
                    j3 = dialogId;
                    sj7Var = an3Var.getMessagesController().Q[an3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    sj7Var = null;
                }
                if (an3Var.P3(g0cVar)) {
                    zArr = zArr2;
                    r5 = 0;
                } else {
                    ArrayList Y0 = an3Var.getMessagesController().Y0(an3Var.b3);
                    int size2 = Y0.size();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            break;
                        }
                        g0c g0cVar2 = (g0c) Y0.get(i10);
                        ArrayList arrayList5 = Y0;
                        if (!(g0cVar2 instanceof s0c)) {
                            zArr = zArr2;
                            if (!an3Var.P3(g0cVar2)) {
                                z4 = z8;
                                if (!an3Var.getMessagesController().K2(g0cVar2.id, false)) {
                                    break;
                                }
                                i10++;
                                Y0 = arrayList5;
                                zArr2 = zArr;
                                z8 = z4;
                            } else if (gj3.B(g0cVar2.id)) {
                                i12++;
                            } else {
                                i11++;
                            }
                        } else {
                            zArr = zArr2;
                        }
                        z4 = z8;
                        i10++;
                        Y0 = arrayList5;
                        zArr2 = zArr;
                        z8 = z4;
                    }
                    if (g0cVar == null || an3Var.P3(g0cVar)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = gj3.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (sj7Var == null || !sj7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z4 || sj7Var == null) ? (an3Var.b3 == 0 && sj7Var == null) ? an3Var.getUserConfig().p() ? an3Var.getMessagesController().r4.q1.f() : an3Var.getMessagesController().r4.p1.f() : an3Var.getUserConfig().p() ? an3Var.getMessagesController().j3 : an3Var.getMessagesController().i3 : 100 - sj7Var.h.size();
                    boolean z9 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(an3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (an3Var.P3(g0cVar)) {
                        a8Var8.k(fj6.M0(2131743259, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.k(fj6.M0(2131746776, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(ex7.p2);
                    long j7 = j3;
                    wp0 wp0Var = new wp0(an3Var, sj7Var, g0cVar, j7, (byte) 2);
                    an3Var2 = an3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(wp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var8);
                } else {
                    an3Var2 = an3Var;
                    j4 = j3;
                }
                if (gj3.D(j4) && faf.D(an3Var2.getMessagesController().b2(Long.valueOf(j4)))) {
                    z3 = true;
                    i = 0;
                } else {
                    a8 a8Var9 = new a8(an3Var2.getParentActivity(), false, false);
                    if (an3Var2.getMessagesController().t2(j4, 0L, null)) {
                        a8Var9.k(fj6.M0(2131743264, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.k(fj6.M0(2131747915, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(ex7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new l00(an3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var9);
                }
                if (z) {
                    if (an3Var2.s2 != null) {
                        an3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    an3Var2.U4();
                    an3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    an3 an3Var4 = new an3(bundle2);
                    Point point = nm.q;
                    if (point.x > point.y) {
                        eVarArr[0] = an3Var4;
                        an3Var2.presentFragmentAsPreview(an3Var4);
                        return false;
                    }
                    eVarArr[0] = an3Var4;
                    an3Var2.presentFragmentAsPreviewWithMenu(an3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                a8 a8Var10 = new a8(an3Var2.getParentActivity(), i, z3);
                a8Var10.setIconColor(an3Var2.getThemedColor(yle.j7));
                int i14 = yle.k7;
                a8Var10.setTextColor(an3Var2.getThemedColor(i14));
                a8Var10.i(0.12f, i14);
                a8Var10.k(fj6.M0(2131751521, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(ex7.p2);
                a8Var10.setOnClickListener(new vh3(an3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var10);
                if (!an3Var2.getMessagesController().C(bundle, an3Var2, null, null)) {
                    return false;
                }
                if (an3Var2.s2 != null) {
                    an3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                an3Var2.U4();
                an3Var2.parentLayout.setHighlightActionButtons(true);
                yv1 yv1Var = new yv1(bundle);
                Point point2 = nm.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = yv1Var;
                    an3Var2.presentFragmentAsPreview(yv1Var);
                    return true;
                }
                eVarArr[0] = yv1Var;
                an3Var2.presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                yv1Var.sa = true;
                try {
                    yv1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (yi3Var.getCurrentDialogFolderId() == 1) {
            J4(yi3Var);
            return false;
        }
        return false;
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(wrb wrbVar, LaunchActivity launchActivity) {
        if (wrbVar.inactive || wrbVar.side_menu_disclaimer_needed) {
            cc7.S(getParentActivity(), new xi7(this, wrbVar, launchActivity, (byte) 16), null);
        } else {
            LaunchActivity.H0(launchActivity, this.currentAccount, wrbVar, null, true);
        }
    }

    public final void l5(boolean z) {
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
        r7 r7Var = this.q0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.q0, (Property<r7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new am3(this, z, b));
        this.Y3.start();
    }

    public final void m3() {
        if (!nm.S1()) {
            this.a2 = true;
            return;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            im3 im3Var = this.G0;
            if (im3Var != null) {
                im3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(wrb wrbVar) {
        ny0.l(this.currentAccount, wrbVar.bot_id, null);
    }

    public final void m5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().V0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences g1 = mk7.g1();
        if (g1.getBoolean("filterhint", false)) {
            return;
        }
        g1.edit().putBoolean("filterhint", true).apply();
        nm.i3(new ck3(this, (byte) 2), 1000L);
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.t(true);
        this.v3 = false;
        A5(true, true);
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5() {
        int i;
        int i2;
        ArrayList<wrb> arrayList;
        ArrayList<wrb> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        yrb yrbVar;
        gk3 gk3Var;
        ah3 ah3Var;
        a8 a8Var;
        ule uleVar;
        int intValue;
        Integer num;
        int i3;
        h16 K = h16.K(this, this.o0);
        int i4 = yle.u8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (qe2.N(this.e3)) {
                K.b(R.drawable.msg_customize, fj6.M0(2131751836, null), new ck3(this, b2), false);
                K.k();
            }
            K.h(new ck3(this, (byte) 11), fj6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new ck3(this, (byte) 12), fj6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-nm.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, fj6.M0(2131754096, null), new ck3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, fj6.M0(2131748918, null), new ck3(this, (byte) 14), false);
            K.c0();
            K.a0(-nm.M(64.0f));
            return;
        }
        ule uleVar2 = this.resourceProvider;
        if (uleVar2 != null ? uleVar2.a() : yle.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743715;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743714;
        }
        K.b(i, fj6.M0(i2, null), new ck3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, fj6.M0(2131751703, null), new ck3(this, b4), false);
        K.b(R.drawable.msg_calls, fj6.M0(2131752539, null), new ck3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, fj6.M0(2131747874, null), new ck3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, fj6.M0(2131745430, null), new ck3(this, (byte) 19), false);
        a aVar = a.a;
        byte b5 = 2;
        if (getMessagesController().r4.D0.f) {
            K.b(R.drawable.ic_gram, fj6.M0(2131742603, null), new ck3(this, (byte) 9), false);
        } else {
            esb esbVar = zz6.e0(t9f.w0).b;
            if (launchActivity2 != null && esbVar != null && (arrayList = esbVar.bots) != null && !arrayList.isEmpty()) {
                ArrayList<wrb> arrayList3 = esbVar.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    wrb wrbVar = arrayList3.get(i5);
                    i5++;
                    wrb wrbVar2 = wrbVar;
                    if (wrbVar2.show_in_side_menu) {
                        gk3 gk3Var2 = new gk3(this, wrbVar2, launchActivity2, b3);
                        ah3 ah3Var2 = new ah3(this, wrbVar2, b5);
                        ule uleVar3 = K.d;
                        b = b4;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = yle.z8;
                            f = f2;
                            int i7 = yle.y8;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(nm.M(18.0f), b3, nm.M(18.0f), b3);
                            boolean z = wrbVar2.side_menu_disclaimer_needed;
                            String str = wrbVar2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = pie.b(str);
                            }
                            Pattern pattern = zz6.X1;
                            ArrayList<yrb> arrayList4 = wrbVar2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    launchActivity = launchActivity2;
                                    yrbVar = null;
                                    break;
                                }
                                yrb yrbVar2 = arrayList4.get(i8);
                                int i9 = i8 + 1;
                                yrb yrbVar3 = yrbVar2;
                                launchActivity = launchActivity2;
                                if (yrbVar3.name.equals("android_side_menu_static")) {
                                    yrbVar = yrbVar3;
                                    break;
                                } else {
                                    i8 = i9;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (yrbVar != null) {
                                tqb f3 = bt3.f(yrbVar.icon, yle.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : yle.u0(i6, uleVar3), PorterDuff.Mode.SRC_IN);
                                }
                                au5 b6 = au5.b(yrbVar.icon);
                                gk3Var = gk3Var2;
                                a8Var = a8Var2;
                                uleVar = uleVar3;
                                ah3Var = ah3Var2;
                                a8Var.l(charSequence, b6, "24_24", f3, wrbVar2);
                                cg0 cg0Var = a8Var.h;
                                if (cg0Var != null) {
                                    cg0Var.setLayoutParams(euh.e(24, 24, (fj6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                gk3Var = gk3Var2;
                                ah3Var = ah3Var2;
                                a8Var = a8Var2;
                                uleVar = uleVar3;
                                a8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                a8Var.c(i7, i6);
                                Integer num4 = K.D0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : yle.u0(i6, uleVar));
                                num = K.E0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.i(0.12f, i7);
                                }
                                a8Var.setOnClickListener(new wy5(K, gk3Var, (byte) 1));
                                a8Var.setOnLongClickListener(new u0(K, ah3Var, (byte) 4));
                                i3 = K.j0;
                                if (i3 <= 0) {
                                    a8Var.setMinimumWidth(nm.M(i3));
                                    K.r(a8Var, euh.o(K.j0, -2));
                                } else {
                                    K.r(a8Var, euh.o(-1, -2));
                                }
                                b4 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b5 = 2;
                                b3 = 0;
                            } else {
                                intValue = yle.u0(i7, uleVar);
                            }
                            Integer num5 = K.D0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : yle.u0(i6, uleVar));
                            Integer num42 = K.D0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : yle.u0(i6, uleVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new wy5(K, gk3Var, (byte) 1));
                            a8Var.setOnLongClickListener(new u0(K, ah3Var, (byte) 4));
                            i3 = K.j0;
                            if (i3 <= 0) {
                            }
                            b4 = b;
                            f2 = f;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            b5 = 2;
                            b3 = 0;
                        }
                    } else {
                        arrayList2 = arrayList3;
                        launchActivity = launchActivity2;
                        b = b4;
                    }
                    f = f2;
                    b4 = b;
                    f2 = f;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    b5 = 2;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, fj6.M0(2131745018, null), new ck3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.s0;
        if (a8Var3 != null) {
            ane.X(a8Var3.b, yle.Ji, getResourceProvider());
            this.s0.setOnClickListener(new vh3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !apa.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-nm.M(f4));
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        r6 v = this.actionBar.v(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ff0(true));
            ane.s(this.l1, yle.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = yle.t8;
            ane.R(imageView2, yle.d0(getThemedColor(i), 1, -1), null, ane.M(i), getResourceProvider());
            this.l1.setOnClickListener(new hk3(this, b));
            v.addView(this.l1, euh.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(nm.o());
        this.m1.setTextColor(getThemedColor(yle.s8));
        v.addView(this.m1, euh.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new r52((byte) 3));
        this.p1 = v.f(100, R.drawable.msg_pin, nm.M(48.0f));
        this.q1 = v.f(ex7.o1, R.drawable.msg_mute, nm.M(48.0f));
        this.r1 = v.f(ex7.r1, R.drawable.msg_archive, nm.M(48.0f));
        this.o1 = v.g(ex7.m1, R.drawable.msg_delete, nm.M(48.0f), fj6.M0(2131751521, null));
        r7 g = v.g(0, R.drawable.ic_ab_other, nm.M(48.0f), fj6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), euh.o(5, -1));
        this.v1 = g.e(ex7.p1, R.drawable.msg_archive, fj6.M0(2131754125, null));
        this.s1 = g.e(ex7.s1, R.drawable.msg_pin, fj6.M0(2131751376, null));
        this.t1 = g.e(ex7.t1, R.drawable.msg_addfolder, fj6.M0(2131750735, null));
        this.u1 = g.e(ex7.u1, R.drawable.msg_removefolder, fj6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, fj6.M0(2131748287, null));
        this.w1 = g.e(ex7.n1, R.drawable.msg_clear, fj6.M0(2131752012, null));
        this.y1 = g.e(ex7.q1, R.drawable.msg_block, fj6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new mk3(this, b2));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final /* synthetic */ void o4() {
        presentFragment(new PrivacySettingsActivity());
        nm.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131748961, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(fj6.M0(2131748962, null));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131749192, null), new ik3(this, (byte) 5));
                    showDialog(zeVar, new ek3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.K3.c() || !this.K3.getFragment().onBackPressed(z)) {
            h16 h16Var = this.P0;
            if (h16Var == null) {
                om3 om3Var = this.D0;
                if (om3Var == null || !om3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.D()) {
                        if (!this.b.f) {
                            om3 om3Var2 = this.D0;
                            if (om3Var2 != null && om3Var2.getVisibility() == 0 && !this.m3) {
                                om3 om3Var3 = this.D0;
                                if (!om3Var3.T && !this.r3) {
                                    ArrayList arrayList = om3Var3.h;
                                    if (!arrayList.isEmpty() && om3Var3.P != ((xk4) arrayList.get(0)).a) {
                                        if (z) {
                                            om3 om3Var4 = this.D0;
                                            ArrayList arrayList2 = om3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                om3Var4.i((xk4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            kl3 kl3Var = this.G1;
                            if (kl3Var == null || !kl3Var.Z0()) {
                                rl3 rl3Var = this.I0;
                                if (rl3Var.S != 0 || rl3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                rl3Var.h.E0(0);
                                return false;
                            }
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        im3 im3Var = this.G0;
                        if (im3Var != null && im3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    om3Var.setIsEditing(false);
                    l5(false);
                    return false;
                }
            } else if (z) {
                h16Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            im3 im3Var2 = this.G0;
            if (im3Var2 != null) {
                im3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        ub ubVar;
        om3 om3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                im3 im3Var = this.G0;
                if (im3Var != null) {
                    im3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (om3Var = this.D0) != null && om3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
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
            SharedPreferences g1 = mk7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                mk7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (jx2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        nm.i3(new ok3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h16 h16Var = this.P0;
        if (h16Var != null) {
            h16Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ze zeVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (zeVar = this.Y1) != null && dialog == zeVar && getParentActivity() != null) {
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
            this.Z1 = mk7.h1().getBoolean("askAboutContacts", true);
            apa.t();
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new zia(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(ex7.r4);
            if (!this.q2) {
                this.O3.d(ex7.R4);
                this.O3.d(ex7.J4);
                this.O3.b(ex7.S2);
                this.O3.b(ex7.f2);
            }
            zia ziaVar = this.O3;
            ziaVar.b(ex7.r);
            ziaVar.b(ex7.P2);
            ziaVar.b(ex7.Q2);
            ziaVar.b(ex7.R2);
            ziaVar.b(2);
            ziaVar.b(ex7.a0);
            ziaVar.b(ex7.N);
            ziaVar.b(ex7.J2);
            ziaVar.b(ex7.j0);
            ziaVar.b(ex7.h0);
            ziaVar.b(ex7.I);
            ziaVar.b(ex7.J);
            ziaVar.b(ex7.L);
            ziaVar.b(ex7.R0);
            ziaVar.b(ex7.u0);
            ziaVar.b(ex7.z5);
            ziaVar.b(ex7.U0);
            ziaVar.b(ex7.V1);
            ziaVar.b(ex7.k5);
            ziaVar.b(ex7.L2);
            ziaVar.b(ex7.f0);
            ziaVar.b(ex7.u1);
            ziaVar.b(ex7.h5);
            ziaVar.b(ex7.i5);
            ziaVar.b(ex7.M);
            ziaVar.b(ex7.v5);
            ziaVar.b(ex7.o5);
            this.O3.d(ex7.p0);
        }
        zia ziaVar2 = this.O3;
        ziaVar2.b(ex7.v);
        ziaVar2.b(ex7.b5);
        ziaVar2.b(ex7.j5);
        ziaVar2.b(ex7.V);
        ziaVar2.b(ex7.U4);
        ziaVar2.b(ex7.C5);
        ziaVar2.b(ex7.E5);
        ziaVar2.b(ex7.c3);
        ziaVar2.b(ex7.g3);
        ziaVar2.b(ex7.p5);
        ziaVar2.b(ex7.E3);
        ziaVar2.b(ex7.G3);
        ziaVar2.b(ex7.b6);
        ziaVar2.b(ex7.c6);
        ziaVar2.b(ex7.W3);
        ziaVar2.b(ex7.X3);
        if (this.W0 == 0) {
            this.O3.b(ex7.I5);
            this.O3.b(ex7.R1);
        }
        F4(getAccountInstance());
        xfb S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new r0e((byte) 7), new afb(S1, (byte) 4));
            }
        }
        getMessagesController().m3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            eb3 eb3Var = this.a4;
            if (eb3Var.getParent() != null) {
                ((ViewGroup) eb3Var.getParent()).removeView(eb3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            xfb S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            n3a J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().h3(0, this.d3, true);
        }
        ml0 a = ml0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = z21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new cnd((byte) 22), new fg(a, (byte) 3));
            }
        }
        this.r4 = this.a0 ? nm.M(72.0f) : 0;
        this.s4 = this.a0 ? nm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        nm.r(this.W3);
        nm.r(this.T3);
        this.S3.w();
        super.onFragmentDestroy();
        zia ziaVar = this.O3;
        if (ziaVar != null) {
            ziaVar.a();
            this.O3 = null;
        }
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.m1();
        }
        voa voaVar = this.L2;
        if (voaVar != null) {
            voaVar.j();
        }
        ah3 ah3Var = this.M2;
        if (ah3Var != null) {
            nm.r(ah3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = au1.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            kl3 kl3Var = this.G1;
            int i = 0;
            if (kl3Var == null || !kl3Var.Z0()) {
                while (true) {
                    zm3[] zm3VarArr = this.i0;
                    if (i >= zm3VarArr.length) {
                        break;
                    }
                    zm3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    o41 o41Var = this.t3;
                    if (o41Var != null) {
                        o41Var.l();
                    }
                }
                im3 im3Var = this.G0;
                if (im3Var != null) {
                    im3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                zm3[] zm3VarArr2 = this.i0;
                if (i >= zm3VarArr2.length) {
                    break;
                }
                zm3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                o41 o41Var2 = this.t3;
                if (o41Var2 != null) {
                    o41Var2.l();
                }
            }
            im3 im3Var2 = this.G0;
            if (im3Var2 != null) {
                im3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nm.r(this.T3);
        this.S3.w();
        o41 o41Var = this.W;
        if (o41Var != null) {
            o41Var.b();
            this.W = null;
        }
        ul3 ul3Var = this.K3;
        if (ul3Var != null) {
            ul3Var.r = true;
            bm3 bm3Var = ul3Var.a;
            if (bm3Var != null) {
                bm3Var.onPause();
            }
        }
        h16 h16Var = this.P0;
        if (h16Var != null) {
            h16Var.v();
        }
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.o1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i >= zm3VarArr.length) {
                return;
            }
            zm3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dd0 dd0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (dd0Var = FilesMigrationService.e) == null) {
                    return;
                }
                dd0Var.z0();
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
                            dz7.n(this.currentAccount).Y();
                            break;
                        } else {
                            oy7.z0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            zt5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            nm.h3(new ok3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = mk7.h1().edit();
                            this.Z1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.E0) {
            this.E0 = false;
            m5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        an3 an3Var;
        zm3 zm3Var;
        hl3 hl3Var;
        e7a e7aVar;
        ub ubVar;
        super.onResume();
        E4();
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            ArrayList arrayList = rl3Var.y;
            xfb xfbVar = rl3Var.s;
            xfbVar.l(xfbVar.g);
            xfbVar.l(xfbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                flc x = xfbVar.x(((xj3) arrayList.get(i)).c);
                if (x != null) {
                    xfbVar.Z(x);
                }
            }
        }
        ul3 ul3Var = this.K3;
        if (ul3Var != null) {
            ul3Var.r = false;
            bm3 bm3Var = ul3Var.a;
            if (bm3Var != null) {
                bm3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i2 >= zm3VarArr.length) {
                    break;
                }
                zm3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    zm3[] zm3VarArr2 = this.i0;
                    if (i3 >= zm3VarArr2.length) {
                        break;
                    }
                    zm3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        kl3 kl3Var = this.G1;
        if (kl3Var != null) {
            kl3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        im3 im3Var = this.G0;
        if (im3Var != null && (e7aVar = im3Var.h0) != null) {
            e7aVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || z21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                an3Var = this;
                tw2 tw2Var = new tw2(an3Var, z4, z2, z3, parentActivity);
                if (an3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                nm.i3(tw2Var, j);
            } else {
                an3Var = this;
            }
        } else {
            an3Var = this;
            if (!an3Var.q2 && an3Var.b3 == 0 && an3Var.d3 == 0 && n6i.b() && !n6i.a()) {
                if (an3Var.getParentActivity() == null) {
                    return;
                }
                if (!mk7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(an3Var.getParentActivity());
                    int i5 = yle.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, an3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, an3Var.getResourceProvider());
                    String M0 = fj6.M0(2131746830, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    alertDialog$Builder.j(fj6.M0(2131746832, null), new ik3(an3Var, b));
                    alertDialog$Builder.g(fj6.M0(2131751695, null), new ic3((byte) 22));
                    an3Var.showDialog(zeVar);
                }
            } else if (an3Var.b3 == 0 && an3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (an3Var.getParentActivity() == null) {
                    return;
                }
                if (!mk7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(an3Var.getParentActivity());
                    int i6 = yle.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, an3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, an3Var.getResourceProvider());
                    String M02 = fj6.M0(2131746846, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    alertDialog$Builder2.j(fj6.M0(2131746832, null), new ik3(an3Var, (byte) 9));
                    alertDialog$Builder2.g(fj6.M0(2131751695, null), new ic3((byte) 23));
                    an3Var.showDialog(zeVar2);
                }
            }
        }
        an3Var.m5();
        if (an3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                zm3[] zm3VarArr3 = an3Var.i0;
                if (i7 >= zm3VarArr3.length) {
                    break;
                }
                zm3 zm3Var2 = zm3VarArr3[i7];
                if (zm3Var2.s == 0 && zm3Var2.w == 2 && zm3Var2.c.K0() == 0 && an3Var.F3()) {
                    an3Var.i0[i7].c.g1(1, (int) an3Var.R);
                }
                zm3[] zm3VarArr4 = an3Var.i0;
                if (i7 == 0) {
                    zm3VarArr4[i7].d.getClass();
                } else {
                    zm3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        an3Var.o5();
        an3Var.setBulletinDelegate(new tz(an3Var, (byte) 10));
        if (an3Var.v3) {
            nm.a3(an3Var.getParentActivity(), an3Var.classGuid);
        }
        an3Var.O5(0, false);
        an3Var.E5(false, true);
        an3Var.M5(false);
        an3Var.U2();
        an3Var.e3();
        if (an3Var.D0 == null || (zm3Var = an3Var.i0[0]) == null || (hl3Var = zm3Var.d) == null) {
            return;
        }
        int i8 = hl3Var.h;
        if (i8 == 7 || i8 == 8) {
            sj7 sj7Var = an3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (sj7Var != null) {
                an3Var.D0.k(sj7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (apa.o() <= 0) {
            boolean z2 = z21.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(yle.X5));
            O2();
            z5();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ub ubVar;
        an3 an3Var;
        ul3 ul3Var = this.K3;
        if (ul3Var == null || !ul3Var.c()) {
            if (z && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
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
        if (!z && (an3Var = this.c3) != null) {
            an3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ul3 ul3Var = this.K3;
        if (ul3Var == null || !ul3Var.c()) {
            ub ubVar = this.O0;
            if (ubVar != null && ubVar.getVisibility() == 0) {
                ub ubVar2 = this.O0;
                if (z) {
                    ubVar2.setAlpha(1.0f - f);
                } else {
                    ubVar2.setAlpha(f);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        }
        e3();
    }

    public final void p3() {
        im3 im3Var = this.G0;
        if ((im3Var != null && im3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        im3 im3Var2 = new im3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new hm3(this));
        this.G0 = im3Var2;
        this.glassEngine.c(im3Var2);
        ((tm3) this.fragmentView).addView(this.G0, this.F0);
        im3 im3Var3 = this.G0;
        im3Var3.h0.Y = new el3(this);
        im3Var3.o0.setOnItemClickListener(new ik3(this, b3));
        this.G0.t0.setOnItemClickListener(new ik3(this, b));
        this.G0.A0.setOnItemClickListener(new jk3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new ik3(this, b2));
        this.G0.e0.setOnItemClickListener(new ik3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new ll3(this));
        this.G0.setFilteredSearchViewDelegate(new ik3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        csg.c(this.currentAccount, getResourceProvider(), getParentActivity());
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
    public final void p5(long j, View view) {
        ArrayList v3;
        int i;
        TLRPC.EncryptedChat c1;
        ValueAnimator valueAnimator;
        int i2;
        zm3[] zm3VarArr;
        float max;
        om3 om3Var;
        ff0 ff0Var;
        H2(j, view);
        boolean D = this.actionBar.D();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!D) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof r97)) {
                    this.actionBar.setBackButtonDrawable(new ff0(false));
                }
            } else {
                o3(null);
            }
            nm.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(yle.X5));
            this.actionBar.X(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.D() && !this.actionBar.E(null))) {
                v3 = getMessagesController().Y0(this.b3);
            } else if (S3(this.i0[0])) {
                sj7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    g0c g0cVar = (g0c) arrayList2.get(i4);
                    if (!(g0cVar instanceof s0c) && z3.j.get(g0cVar.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = g0cVar.id;
                        if (gj3.B(j2) && (c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = c1.user_id;
                        }
                        if (z3.b(getAccountInstance(), j2, g0cVar, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.i0 != null) {
                        int i5 = 0;
                        while (true) {
                            zm3[] zm3VarArr2 = this.i0;
                            if (i5 >= zm3VarArr2.length) {
                                break;
                            }
                            zm3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = mk7.A5;
                    O5(131072, true);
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
                        nm.y(view2);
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
                    zm3VarArr = this.i0;
                    if (i2 < zm3VarArr.length) {
                        break;
                    }
                    zm3 zm3Var = zm3VarArr[i2];
                    if (zm3Var != null) {
                        zm3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, nm.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new qk3(this, max, (byte) 0));
                this.A3.addListener(new dm3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(i63.f);
                this.A3.setDuration(200L);
                this.A3.start();
                om3Var = this.D0;
                if (om3Var != null) {
                    om3Var.c(yle.pi, yle.oi, yle.ni, yle.qi, yle.q8);
                }
                ff0Var = this.j1;
                if (ff0Var != null) {
                    ff0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                v3 = v3(this.currentAccount, this.i0[0].s, this.b3, this.X1);
            }
            int size2 = v3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                g0c g0cVar2 = (g0c) v3.get(i8);
                if (!(g0cVar2 instanceof s0c)) {
                    if (!P3(g0cVar2)) {
                        if (!getMessagesController().K2(g0cVar2.id, false)) {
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
                zm3VarArr = this.i0;
                if (i2 < zm3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, nm.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new qk3(this, max, (byte) 0));
            this.A3.addListener(new dm3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(i63.f);
            this.A3.setDuration(200L);
            this.A3.start();
            om3Var = this.D0;
            if (om3Var != null) {
            }
            ff0Var = this.j1;
            if (ff0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        x5(false);
        this.m1.a(arrayList.size(), z);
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
            h5(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                zm3[] zm3VarArr = this.i0;
                if (i >= zm3VarArr.length) {
                    break;
                }
                zm3VarArr[i].d.getClass();
                i++;
            }
        }
        an5 an5Var = this.t0;
        if (an5Var != null) {
            an5Var.f(true);
        }
        an5 an5Var2 = this.u0;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
        o41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new pt1(this, parentActivity, (byte) 1);
            FrameLayout.LayoutParams d = euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            tm3 tm3Var = (tm3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            tm3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.n0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        nm.F3(i, view, null);
        oy0.H.a();
        String r = j >= 0 ? faf.r(mk7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
        (getMessagesController().R3() ? v41.b0(this).Q(R.raw.star_premium_2, 36, nm.X2(fj6.a0(null, null, 2131743175, r))) : v41.b0(this).K(R.raw.star_premium_2, nm.X2(fj6.a0(null, null, 2131743175, r)), fj6.M0(2131743174, null), new ok3(this, (byte) 3))).j();
    }

    public final void r3(final long j, final long j2, boolean z, final xxe xxeVar) {
        bxb bxbVar;
        k2d k2dVar;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (gj3.D(j)) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (!b2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    k2dVar = b2;
                    bxbVar = null;
                } else {
                    bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (!qe2.N(O0) || !qe2.w(1, O0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    bxbVar = O0;
                    k2dVar = null;
                }
                ze zeVar = new ze(3, null, getParentActivity());
                nyd nydVar = new nyd();
                nydVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(nydVar, new zk3(this, zeVar, k2dVar, bxbVar, j, nydVar));
                try {
                    zeVar.r(300L);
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
                    arrayList.add(bn7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, xxeVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable og2Var = new og2((Object) this, j, (Object) new p50((Object) this, j, j2, (Object) xxeVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    u5(getMessagesController().O0(Long.valueOf(-j)), og2Var, null);
                    return;
                }
                k2d b22 = getMessagesController().b2(Long.valueOf(j));
                k2d b23 = getMessagesController().b2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = fj6.a0(null, null, 2131754027, faf.k(b22, true), faf.k(b23, true));
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = a0;
                zeVar2.X = TextUtils.concat(nm.X2(fj6.a0(null, null, 2131754028, faf.k(b22, true), faf.k(b23, true))));
                alertDialog$Builder.j(fj6.a0("Send", null, 2131745163, new Object[0]), new ao2(og2Var, (byte) 24));
                alertDialog$Builder.g(fj6.a0("Cancel", null, 2131752532, new Object[0]), new xha((byte) 7));
                showDialog(zeVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (gj3.B(j)) {
                    k2d b24 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (b24 == null) {
                        return;
                    }
                    M0 = fj6.M0(2131745119, null);
                    b0 = fj6.b0(this.k2, faf.r(b24));
                    M02 = fj6.M0(2131745163, null);
                } else if (!gj3.D(j)) {
                    bxb O02 = getMessagesController().O0(Long.valueOf(-j));
                    if (O02 == null) {
                        return;
                    }
                    String str = O02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(O02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = fj6.M0(2131754359, null);
                        b0 = fj6.b0(this.m2, str);
                        M02 = fj6.M0(2131754479, null);
                    } else {
                        M0 = fj6.M0(2131745119, null);
                        b0 = fj6.b0(this.l2, str);
                        M02 = fj6.M0(2131745163, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = fj6.M0(2131745119, null);
                    b0 = fj6.b0(this.l2, fj6.M0(2131745430, null));
                    M02 = fj6.M0(2131745163, null);
                } else {
                    k2d b25 = getMessagesController().b2(Long.valueOf(j));
                    if (b25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = fj6.M0(2131745119, null);
                    b0 = fj6.b0(this.k2, faf.r(b25));
                    M02 = fj6.M0(2131745163, null);
                }
                ze zeVar3 = alertDialog$Builder2.a;
                zeVar3.V = M0;
                zeVar3.X = nm.X2(b0);
                alertDialog$Builder2.j(M02, new re() { // from class: al3
                    @Override // re
                    public final void u(ze zeVar4, int i2) {
                        an3.this.r3(j, j2, false, xxeVar);
                    }
                });
                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                if (showDialog(zeVar3) == null) {
                    zeVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        mk7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i >= zm3VarArr.length) {
                return;
            }
            if (z) {
                zm3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void s3(Canvas canvas, int i) {
        lr5 lr5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (lr5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) lr5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        mk7.w1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
        y5();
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
    public final void s5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        im3 im3Var;
        boolean z6;
        pjf pjfVar;
        bxb bxbVar;
        ul3 ul3Var;
        im3 im3Var2;
        im3 im3Var3;
        float f;
        rl3 rl3Var;
        im3 im3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            p3();
        } else {
            I5(false);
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
                    im3Var = this.G0;
                    if (im3Var != null) {
                        im3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    pjfVar = this.e0;
                    if (pjfVar != null && im3Var != null && !z5 && this.d3 == 0) {
                        pjf l = im3Var.l(-2, false);
                        this.e0 = l;
                        this.d0.addView(l, 0, euh.e(-1, -1, ex7.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        nm.F2(pjfVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((tm3) this.fragmentView).getKeyboardHeight());
                        im3 im3Var5 = this.G0;
                        im3Var5.G0.clear();
                        im3Var5.L();
                    }
                    bxbVar = this.e3;
                    if (bxbVar == null) {
                        lm4 lm4Var = new lm4(R.drawable.search_users_filled, 4, gj3.t(bxbVar));
                        lm4Var.f = this.e3;
                        I2(lm4Var);
                    } else if (this.b3 != 0 && ((ul3Var = this.K3) == null || !ul3Var.c())) {
                        I2(new lm4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            im3Var = this.G0;
            if (im3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            pjfVar = this.e0;
            if (pjfVar != null) {
            }
            if (this.d0 != null) {
                nm.F2(pjfVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            bxbVar = this.e3;
            if (bxbVar == null) {
            }
        } else {
            A5(false, z7);
        }
        if (z7 && (im3Var4 = this.G0) != null && im3Var4.h0.M()) {
            nm.l3(getParentActivity(), this.classGuid);
        } else {
            nm.a3(getParentActivity(), this.classGuid);
        }
        if (!z && (rl3Var = this.I0) != null && this.K0) {
            rl3Var.setVisibility(0);
        }
        Object[] objArr = apa.o() == 0 || !tuh.e(32768);
        if (z7) {
            if (z) {
                im3 im3Var6 = this.G0;
                if (im3Var6 != null) {
                    im3Var6.setVisibility(0);
                    im3 im3Var7 = this.G0;
                    im3Var7.setPosition(0);
                    if (im3Var7.h0.b() > 0) {
                        im3Var7.i0.g1(0, 0);
                    }
                    xb6 xb6Var = im3Var7.n0;
                    if (xb6Var != null) {
                        xb6Var.g1(0, 0);
                    }
                    xb6 xb6Var2 = im3Var7.s0;
                    if (xb6Var2 != null) {
                        xb6Var2.g1(0, 0);
                    }
                    xb6 xb6Var3 = im3Var7.z0;
                    if (xb6Var3 != null) {
                        xb6Var3.g1(0, 0);
                    }
                    im3Var7.h.clear();
                }
                B5(true, null, null, false, false);
                pjf pjfVar2 = this.e0;
                if (pjfVar2 != null) {
                    pjfVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            im3 im3Var8 = this.G0;
            if (im3Var8 != null) {
                ane.h(yle.X5, getResourceProvider(), im3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            zm3 zm3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(zm3Var, (Property<zm3, Float>) property, z ? 0.0f : 1.0f));
            zm3[] zm3VarArr = this.i0;
            if (objArr == true) {
                zm3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(zm3VarArr[0], (Property<zm3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<zm3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            ul3 ul3Var2 = this.K3;
            if (ul3Var2 != null) {
                ul3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<ul3, Float>) property, z ? 0.0f : 1.0f));
            }
            im3 im3Var9 = this.G0;
            if (im3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(im3Var9, (Property<im3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = nm.M(81.0f) + this.R + nm.M(48.0f);
                    im3 im3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(im3Var10, this.M3, f, M));
                }
                im3 im3Var11 = this.G0;
                if (objArr == true) {
                    im3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(im3Var11, (Property<im3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<im3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                E5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new fk3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(i63.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new am3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            zm3[] zm3VarArr2 = this.i0;
            if (z) {
                zm3VarArr2[0].a.i1();
            } else {
                wm3 wm3Var = zm3VarArr2[0].a;
                if (wm3Var.k1) {
                    wm3Var.k1 = false;
                    wm3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            zm3[] zm3VarArr3 = this.i0;
            if (objArr == true) {
                zm3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                zm3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            im3 im3Var12 = this.G0;
            if (im3Var12 != null) {
                im3Var12.setAlpha(z ? 1.0f : 0.0f);
                im3 im3Var13 = this.G0;
                if (objArr == true) {
                    im3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    im3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            nm3 nm3Var = this.b0;
            if (nm3Var != null) {
                nm3Var.setTranslationY(B3() + (z ? -nm.M(36.0f) : 0));
            }
            if (this.I0 != null) {
                if (!this.K0 || isInPreviewMode() || z) {
                    this.I0.setVisibility(8);
                } else {
                    this.I0.setVisibility(0);
                }
            }
            f5(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (im3Var3 = this.G0) != null) {
            im3Var3.setPosition(im3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (im3Var2 = this.G0) != null) {
            im3Var2.setPosition((im3Var2.w0 ? 1 : 0) + 5);
            I5(true);
        }
        i3();
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            if (!this.K0 || z) {
                rl3Var.setVisibility(8);
            } else {
                rl3Var.setVisibility(0);
            }
        }
        D5(true);
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        wl3 wl3Var;
        an anVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (wl3Var = this.Q0) != null && (wl3Var.getContentView() instanceof qba)) {
            bwa titleTextView = this.actionBar.getTitleTextView();
            qba qbaVar = (qba) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                anVar = this.I3;
            }
            anVar = null;
            qbaVar.x(anVar, titleTextView);
        }
        rl3 rl3Var = this.I0;
        if (rl3Var != null) {
            vo voVar = rl3Var.a0;
            rl3Var.b0.a(i == 2131751728 ? nm.J2(fj6.M0(2131743526, null), true, nm.M(2.6666667f), nm.M(2.0f)) : null, true);
            if (str != null) {
                rl3Var.k0 = true;
                if (rl3Var.l0 != i) {
                    rl3Var.l0 = i;
                    voVar.c(fj6.M0(i, str), !fj6.a0, true);
                }
            } else {
                rl3Var.k0 = false;
                rl3Var.l0 = 0;
                voVar.c(rl3Var.j0, !fj6.a0, true);
            }
            rl3Var.a.a(rl3Var.k0, true);
            rl3Var.P0.J(voVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            zm3[] zm3VarArr = this.i0;
            if (i >= zm3VarArr.length) {
                return;
            }
            int childCount = zm3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof yi3) {
                        yi3 yi3Var = (yi3) childAt;
                        if (yi3Var.getDialogId() == j) {
                            yi3Var.c0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void t4(nlc nlcVar) {
        mk7.w1(this.currentAccount).A4(0L, nlcVar.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        if (this.Q0 != null || apa.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            hba[] hbaVarArr = new hba[1];
            k2d f = t9f.h(t9f.w0).f();
            bwa titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.I3.f();
                Drawable drawable = this.I3.f[0];
                Rect rect = nm.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - nm.M(16.0f);
                i = nm.M(4.0f) + (rect.centerX() - nm.M(16.0f));
                lo loVar = this.J3;
                if (loVar != null) {
                    loVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            vl3 vl3Var = new vl3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), hbaVarArr);
            if (f != null && gj3.g(f.emoji_status) > 0) {
                vl3Var.setExpireDateHint(gj3.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                vl3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                vl3Var.setSelected(drawable2 instanceof cn ? Long.valueOf(((cn) drawable2).h()) : null);
            }
            vl3Var.setSaveState(1);
            vl3Var.x(this.I3, titleTextView);
            wl3 wl3Var = new wl3(this, vl3Var);
            this.Q0 = wl3Var;
            hbaVarArr[0] = wl3Var;
            wl3Var.showAsDropDown(this.actionBar, nm.M(16.0f), i2, 48);
            hbaVarArr[0].a();
        }
    }

    public final /* synthetic */ void u4() {
        mk7.w1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [an3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(bxb bxbVar, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
        boolean V = qe2.V(bxbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = fj6.a0(null, null, 2131754027, bxbVar.title, faf.k(b2, true));
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a02;
        SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, 2131754028, bxbVar.title, faf.k(b2, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().D2(bxbVar, b2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = fj6.a0(null, null, 2131754030, faf.k(b2, true), bxbVar.title);
        } else {
            String k = faf.k(b2, true);
            String str = bxbVar.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.K.bot_admin_rights;
            int i = xl9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                y69.n(1, V ? fj6.M0(2131751247, null) : fj6.M0(2131751246, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                y69.n(1, fj6.M0(2131751235, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                y69.n(1, fj6.M0(2131751242, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                y69.n(1, fj6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                y69.n(1, fj6.M0(2131751251, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                y69.n(1, fj6.M0(2131751253, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                y69.n(1, fj6.M0(2131751236, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                y69.n(1, fj6.M0(2131751254, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                y69.n(1, fj6.M0(2131751226, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                y69.n(1, fj6.M0(2131744321, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                y69.n(1, fj6.M0(2131748298, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((yl9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((yl9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = fj6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", nm.X2(a0));
        zeVar.X = TextUtils.concat(X2, charSequence);
        alertDialog$Builder.j(fj6.a0("Send", null, 2131745163, new Object[0]), new cg(runnable, (byte) 7));
        alertDialog$Builder.g(fj6.a0("Cancel", null, 2131752532, new Object[0]), new cg(runnable2, (byte) 8));
        showDialog(zeVar);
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
        mk7 w1 = mk7.w1(j5.a(i).a);
        sp6 sp6Var = w1.W;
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
                arrayList8.add(new vm3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new vm3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    g0c g0cVar = (g0c) arrayList7.get(i4);
                    if ((this.D2 && qe2.U(i, -g0cVar.id)) || (this.A2 && (qe2.m0(i, -g0cVar.id) || !qe2.S(i, -g0cVar.id)))) {
                        if (r9) {
                            arrayList8.add(new vm3(2));
                            r9 = false;
                        }
                        arrayList8.add(g0cVar);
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
            sj7 sj7Var = w1.Q[i2 != 7 ? 1 : 0];
            return sj7Var == null ? w1.Y0(i3) : this.W0 == 3 ? sj7Var.l : sj7Var.k;
        }
        if (i2 == 9) {
            return w1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            k2d b2 = w1.b2(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = w1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    g0c g0cVar2 = (g0c) obj;
                    if (I4(getMessagesController().b2(Long.valueOf(g0cVar2.id)))) {
                        arrayList9.add(g0cVar2);
                    }
                }
                for (k2d k2dVar : concurrentHashMap.values()) {
                    if (k2dVar != null && !sp6Var.d(k2dVar.id) && I4(k2dVar)) {
                        q0c q0cVar = new q0c();
                        llc llcVar = new llc();
                        q0cVar.peer = llcVar;
                        long j2 = k2dVar.id;
                        llcVar.user_id = j2;
                        q0cVar.id = j2;
                        arrayList9.add(q0cVar);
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
                        g0c g0cVar3 = (g0c) obj2;
                        if (H4(getMessagesController().O0(Long.valueOf(-g0cVar3.id)), b2)) {
                            arrayList9.add(g0cVar3);
                        }
                    }
                    for (bxb bxbVar : concurrentHashMap2.values()) {
                        if (bxbVar != null && !sp6Var.d(-bxbVar.id) && H4(bxbVar, b2)) {
                            q0c q0cVar2 = new q0c();
                            if (qe2.T(bxbVar)) {
                                hlc hlcVar = new hlc();
                                q0cVar2.peer = hlcVar;
                                j = bxbVar.id;
                                hlcVar.channel_id = j;
                            } else {
                                jlc jlcVar = new jlc();
                                q0cVar2.peer = jlcVar;
                                j = bxbVar.id;
                                jlcVar.chat_id = j;
                            }
                            q0cVar2.id = -j;
                            arrayList9.add(q0cVar2);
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
                g0c g0cVar4 = (g0c) obj3;
                k2d b22 = w1.b2(Long.valueOf(g0cVar4.id));
                if (b22 != null && !faf.z(b22)) {
                    if (!r9) {
                        if (b22.bot) {
                            if (this.F2) {
                                if (faf.D(b22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (faf.D(b22)) {
                            }
                        }
                        this.c4.add(g0cVar4);
                    } else if (!faf.C(b22.id) && !mk7.O2(b22)) {
                        this.c4.add(g0cVar4);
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
                g0c g0cVar5 = (g0c) obj4;
                bxb O0 = w1.O0(Long.valueOf(-g0cVar5.id));
                if (O0 != null && !qe2.V(O0)) {
                    if (r9) {
                        if (qe2.n0(O0)) {
                            this.c4.add(g0cVar5);
                        }
                    } else if (w1.x(g0cVar5)) {
                        this.c4.add(g0cVar5);
                    }
                }
            }
        } else if (z2 || this.B2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                g0c g0cVar6 = (g0c) obj5;
                bxb O02 = w1.O0(Long.valueOf(-g0cVar6.id));
                if (O02 != null && !qe2.V(O02)) {
                    if (r9) {
                        if (qe2.n0(O02)) {
                            this.c4.add(g0cVar6);
                        }
                    } else if (w1.x(g0cVar6)) {
                        if (this.C2) {
                            if (!qe2.n0(O02)) {
                                this.c4.add(g0cVar6);
                            }
                        }
                        if (this.B2 && qe2.n0(O02)) {
                            this.c4.add(g0cVar6);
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
                g0c g0cVar7 = (g0c) obj6;
                bxb O03 = w1.O0(Long.valueOf(-g0cVar7.id));
                if (r9) {
                    if (O03 instanceof fzb) {
                        this.c4.add(g0cVar7);
                    }
                } else if (w1.x(g0cVar7)) {
                    this.c4.add(g0cVar7);
                }
            }
        }
        mk7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.z4);
        }
        return this.c4;
    }

    public final void v4(zzf zzfVar) {
        ArrayList arrayList = (ArrayList) zzfVar.d;
        if (arrayList.size() != 1) {
            a45.c1(false, zzfVar);
            return;
        }
        x45 x45Var = new x45(getParentActivity(), this.currentAccount, ((k2d) arrayList.get(0)).id, null, null);
        x45Var.W0(true);
        showDialog(x45Var);
    }

    public final void v5(boolean z) {
        zm3[] zm3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            zm3VarArr = this.i0;
            if (i2 >= zm3VarArr.length) {
                break;
            }
            zm3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || zm3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = zm3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().V0().size()) {
            return;
        }
        sj7 sj7Var = (sj7) getMessagesController().V0().get(this.i0[c].h);
        boolean d = sj7Var.d();
        zm3[] zm3VarArr2 = this.i0;
        if (d) {
            zm3 zm3Var = zm3VarArr2[c];
            zm3Var.s = this.W0;
            wm3 wm3Var = zm3Var.a;
            int i4 = wm3.F3;
            wm3Var.M1();
        } else {
            if (zm3VarArr2[c ^ 1].s == 7) {
                zm3VarArr2[c].s = 8;
            } else {
                zm3VarArr2[c].s = 7;
            }
            zm3VarArr2[c].a.setScrollEnabled(true);
            mk7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            sj7[] sj7VarArr = messagesController.Q;
            sj7 sj7Var2 = sj7VarArr[c2];
            if (sj7Var2 != sj7Var) {
                sj7VarArr[c2] = sj7Var;
                int i5 = c2 ^ 1;
                if (sj7VarArr[i5] == sj7Var) {
                    sj7VarArr[i5] = null;
                }
                if (sj7VarArr[c2] != null) {
                    messagesController.m5(null);
                } else if (sj7Var2 != null) {
                    sj7Var2.k.clear();
                    sj7Var2.l.clear();
                }
            }
        }
        zm3[] zm3VarArr3 = this.i0;
        if (zm3VarArr3.length > 1) {
            zm3VarArr3[1].I = sj7Var.p;
        }
        zm3 zm3Var2 = zm3VarArr3[c];
        hl3 hl3Var = zm3Var2.d;
        hl3Var.h = zm3Var2.s;
        hl3Var.f();
        zm3 zm3Var3 = this.i0[c];
        dl3 dl3Var = zm3Var3.c;
        if (zm3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        dl3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        ml0 a = ml0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        zzf zzfVar = a.c;
        if (zzfVar != null && !set.contains((String) zzfVar.b)) {
            set.add((String) a.c.b);
            SharedPreferences.Editor edit = mk7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ex7.f(i).k(ex7.p5, new Object[0]);
        }
        mk7.w1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        o41 G = v41.b0(this).G(R.raw.gift, 4, fj6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        d6a d6aVar = this.d0;
        float measuredHeight = (d6aVar == null || d6aVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? nm.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + sh4.z(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        nm3 nm3Var = this.b0;
        float M2 = nm.M(4.0f) * ((nm3Var == null || nm3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        om3 om3Var = this.D0;
        if (om3Var != null) {
            om3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + nm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        dn3 dn3Var = this.O1;
        if (dn3Var != null) {
            dn3Var.setTranslationY(nm.V1(f3 - M2, (-nm.M(3.0f)) - (this.e0 == null ? nm.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        cn3 cn3Var = this.P1;
        if (cn3Var != null) {
            cn3Var.setTranslationY(f10 - M2);
            float Y1 = nm.Y1(Math.min(f6, f4), nm.M(7.0f), nm.M(50.0f));
            cn3 cn3Var2 = this.P1;
            float min = Math.min(nm.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = cn3Var2.b;
            if (cn3Var2.e != Y1 || cn3Var2.f != min) {
                cn3Var2.e = Y1;
                cn3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = cn3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                cn3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    public final int x3() {
        if (!this.O) {
            return nm.M(48.0f);
        }
        return nm.M(48.0f) + nm.M(81.0f);
    }

    public final void x4(TLObject tLObject, l2d l2dVar, osb osbVar, TLRPC.TL_error tL_error) {
        String str;
        if (mob.d(psb.b, tLObject)) {
            o41 I = v41.b0(this).I(R.raw.gift, fj6.M0(2131746389, null), fj6.M0(2131746388, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (l2dVar != null) {
            int i = l2dVar.flags2;
            if (osbVar == null) {
                l2dVar.flags2 = i & (-33);
            } else {
                l2dVar.flags2 = i | 32;
            }
            l2dVar.birthday = osbVar;
            getMessagesStorage().r2(l2dVar, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            eu2.v(null, 2131743294, v41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fj6.M0(2131746385, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131746386, null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            showDialog(zeVar);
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
    public final void x5(boolean z) {
        boolean z2;
        r7 r7Var;
        ?? r5;
        a8 a8Var;
        r7 r7Var2;
        om3 om3Var;
        xk4 e;
        om3 om3Var2;
        xk4 e2;
        k2d b2;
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
            g0c g0cVar = (g0c) getMessagesController().W.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (g0cVar != null) {
                long j2 = g0cVar.id;
                boolean P3 = P3(g0cVar);
                boolean z3 = g0cVar.unread_count != 0 || g0cVar.unread_mark;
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
                if (this.b3 == 1 || g0cVar.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && g0cVar.community_id == 0 && j2 != 777000 && !getMessagesController().K2(j2, false)) {
                    i5++;
                }
                if (g0cVar.community_id != 0) {
                    i3++;
                }
                if (!gj3.D(j2) || j2 == j || j2 == 489000 || mk7.O2(getMessagesController().b2(Long.valueOf(j2)))) {
                    i7++;
                } else if (zt6.y("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (gj3.x(g0cVar)) {
                    bxb O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (getMessagesController().K2(g0cVar.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = mk7.A5;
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
                        } else if (qe2.t0(O0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = gj3.y(g0cVar.id);
                    if (y) {
                        getMessagesController().O0(Long.valueOf(-g0cVar.id));
                    }
                    if (gj3.B(g0cVar.id)) {
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (g0cVar.id & 4294967295L)));
                        b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : new t3d();
                    } else {
                        b2 = (y || !gj3.D(g0cVar.id)) ? null : getMessagesController().b2(Long.valueOf(g0cVar.id));
                    }
                    if (b2 != null && b2.bot) {
                        int i10 = mk7.A5;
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
        r7 r7Var3 = this.o1;
        if (r7Var3 != null) {
            if (i2 != size || i3 > 0) {
                r7Var3.setVisibility(8);
            } else {
                r7Var3.setVisibility(0);
            }
        }
        a8 a8Var2 = this.w1;
        if (a8Var2 != null) {
            int i11 = this.W2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                a8Var2.setVisibility(0);
                int i12 = this.W2;
                a8 a8Var3 = this.w1;
                if (i12 != 0) {
                    a8Var3.setText(fj6.M0(2131752011, null));
                } else {
                    a8Var3.setText(fj6.M0(2131752012, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.v1;
        if (a8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = fj6.M0(2131743330, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                om3 om3Var3 = this.D0;
                if (om3Var3 == null || om3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = fj6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                om3 om3Var4 = this.D0;
                if (om3Var4 == null || om3Var4.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else {
                a8Var4.setVisibility(8);
                this.r1.setVisibility(8);
            }
        }
        r7 r7Var4 = this.p1;
        if (r7Var4 != null && this.s1 != null) {
            if (this.T2 + i6 == size && this.d3 == 0) {
                om3 om3Var5 = this.D0;
                if (om3Var5 == null || om3Var5.getVisibility() != 0) {
                    this.p1.setVisibility(0);
                    this.s1.setVisibility(8);
                } else {
                    this.s1.setVisibility(0);
                    this.p1.setVisibility(8);
                }
            } else {
                r7Var4.setVisibility(8);
                this.s1.setVisibility(8);
            }
        }
        a8 a8Var5 = this.y1;
        if (a8Var5 != null) {
            if (i7 != 0) {
                a8Var5.setVisibility(8);
            } else {
                a8Var5.setVisibility(0);
            }
        }
        if (this.u1 != null) {
            om3 om3Var6 = this.D0;
            boolean z4 = om3Var6 == null || om3Var6.getVisibility() != 0 || ((e2 = (om3Var2 = this.D0).e()) != null && e2.a == om3Var2.P);
            if (!z4) {
                try {
                    z4 = size >= v3(this.currentAccount, this.i0[0].d.h, this.b3, this.X1).size();
                } catch (Exception unused) {
                }
            }
            a8 a8Var6 = this.u1;
            if (!z4) {
                z2 = false;
                a8Var6.setVisibility(0);
                if (this.t1 != null) {
                    if (this.b3 != 1) {
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (om3Var = this.D0).e()) != null && e.a == om3Var.P) {
                            int i13 = xl4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                sj7 sj7Var = (sj7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!xl4.z0(this, sj7Var, arrayList6, true, true).isEmpty() && !sj7Var.d()) {
                                    arrayList4.add(sj7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.t1.setVisibility(8);
                    }
                    this.t1.setVisibility(0);
                }
                r7Var = this.q1;
                if (r7Var != null) {
                    r5 = 0;
                } else if (this.V2 != 0) {
                    r7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.q1.setContentDescription(fj6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(fj6.M0(2131752098, null));
                }
                a8Var = this.x1;
                if (a8Var != 0) {
                    if (this.S2 != 0) {
                        a8Var.k(fj6.M0(2131748287, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        a8Var.k(fj6.M0(2131748286, r5), R.drawable.msg_markunread, r5);
                        this.x1.setVisibility(0);
                    } else {
                        a8Var.setVisibility(8);
                    }
                }
                r7Var2 = this.p1;
                if (r7Var2 != null || this.s1 == null) {
                }
                if (this.T2 != 0) {
                    r7Var2.setIcon(R.drawable.msg_pin);
                    this.p1.setContentDescription(fj6.M0(2131746768, null));
                    this.s1.setText(fj6.M0(2131751376, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(fj6.M0(2131743260, null));
                    this.s1.setText(fj6.M0(2131751375, null));
                    return;
                }
            }
            a8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.t1 != null) {
        }
        r7Var = this.q1;
        if (r7Var != null) {
        }
        a8Var = this.x1;
        if (a8Var != 0) {
        }
        r7Var2 = this.p1;
        if (r7Var2 != null) {
        }
    }

    @Override // xq6
    public final void y() {
        Z4(true, true);
    }

    public final int y3() {
        if (this.O) {
            return nm.M(81.0f);
        }
        return 0;
    }

    public final void y4(osb osbVar) {
        osb osbVar2;
        tpd tpdVar = new tpd();
        tpdVar.birthday = osbVar;
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            osbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = osbVar;
        } else {
            osbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(tpdVar, new dp0((Object) this, (Object) c2, (Object) osbVar2, (byte) 21), 1024);
        mk7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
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
    public final void y5() {
        boolean z;
        ul3 ul3Var;
        fo0 fo0Var;
        boolean z2;
        boolean z3;
        m9 m9Var;
        ul3 ul3Var2;
        d15 d15Var;
        vsc vscVar;
        int i;
        boolean z4;
        q7f q7fVar;
        boolean z5;
        ul3 ul3Var3;
        long j;
        zzf b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        zn3 zn3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (zn3Var != null) {
            try {
                ((ic9) ((sd0) zn3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            zn3 zn3Var2 = this.R1;
            zn3Var2.setCompact(false);
            zn3Var2.a(t9f.w0, null);
            cg0 cg0Var = zn3Var2.h;
            cg0Var.setVisibility(8);
            cg0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().B2()) {
                this.R1.setOnClickListener(new hk3(this, b6));
                this.R1.c(fj6.M0(2131754696, null), fj6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new hk3(this, b3));
                this.R1.b(oz3.q(fj6.M0(2131747162, null), this.R1.c, new ok3(this, b6)), fj6.M0(2131747163, null));
                this.R1.setOnCloseListener(new hk3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new hk3(this, (byte) 26));
                this.R1.b(oz3.q(fj6.M0(2131749184, null), this.R1.c, new ok3(this, b6)), fj6.M0(2131749188, null));
                this.R1.setOnCloseListener(new hk3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final nlc nlcVar = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nlcVar.title.text);
                dc7.b(spannableStringBuilder, nlcVar.title.entities, false, false, true, true, 0);
                Spannable Q5 = dc7.Q5(oz3.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), nlcVar.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nlcVar.description.text);
                dc7.b(spannableStringBuilder2, nlcVar.description.entities, false, false, true, true, 0);
                this.R1.b(Q5, dc7.Q5(oz3.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), nlcVar.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: xk3
                    public final /* synthetic */ an3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        nlc nlcVar2 = nlcVar;
                        an3 an3Var = this.b;
                        switch (b7) {
                            case 0:
                                f21.u(an3Var.getParentActivity(), nlcVar2.url);
                                break;
                            default:
                                an3Var.t4(nlcVar2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: xk3
                    public final /* synthetic */ an3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        nlc nlcVar2 = nlcVar;
                        an3 an3Var = this.b;
                        switch (b7) {
                            case 0:
                                f21.u(an3Var.getParentActivity(), nlcVar2.url);
                                break;
                            default:
                                an3Var.t4(nlcVar2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && mk7.w1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    h7b v = h7b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            itc itcVar = (itc) arrayList.get(i2);
                            long j6 = j4;
                            long n = gj3.n(itcVar.peer);
                            if (n >= j6) {
                                if (getMessagesController().b2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += itcVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().O0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += itcVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            h7b v2 = h7b.v(this.currentAccount, false);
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
                                    itc itcVar2 = (itc) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = gj3.n(itcVar2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        k2d b22 = getMessagesController().b2(Long.valueOf(n2));
                                        if (b22 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(faf.r(b22));
                                            j7 += itcVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        bxb O0 = getMessagesController().O0(Long.valueOf(-n2));
                                        if (O0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(O0.title);
                                            j7 += itcVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: yk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    an3 an3Var = an3.this;
                                    new a9b(an3Var.getParentActivity(), an3Var.getResourceProvider(), j2, 2, sb3, new ck3(an3Var, (byte) 21), j3).show();
                                }
                            });
                            zn3 zn3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            zn3Var3.b(l9b.j1(false, fj6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), fj6.M0(2131744409, null));
                            this.R1.setOnCloseListener(new hk3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().S3() && (b = ml0.a(this.currentAccount).b()) != null && !((ArrayList) b.d).isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            zzf b7 = ml0.a(this.currentAccount).b();
                            ArrayList arrayList3 = (ArrayList) b7.d;
                            this.R1.setOnClickListener(new vh3(this, b7, (byte) 6));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(oz3.q(nm.S2(arrayList3.size() == 1 ? fj6.a0(null, null, 2131753660, faf.l((k2d) arrayList3.get(0))) : fj6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), yle.C6, 2, null, null), this.R1.c, new ok3(this, b6)), fj6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new hk3(this, (byte) 14));
                            h7b.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && mk7.w1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().c2(getUserConfig().e()) != null && getMessagesController().c2(getUserConfig().e()).birthday == null) {
                            jx2.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new hk3(this, (byte) 15));
                            this.R1.b(oz3.q(fj6.M0(2131753666, null), this.R1.c, new ok3(this, b6)), fj6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new hk3(this, (byte) 16));
                        } else if (!((mk7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? mk7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new z20((byte) 3));
                            this.R1.b(oz3.m(nm.S2(fj6.M0(2131749362, null), yle.C6, 2, null, null), null, false, null, 0), fj6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new hk3(this, (byte) 17));
                        } else if (!mk7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j && mk7.w1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && zz6.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new hk3(this, (byte) 18));
                            this.R1.b(nm.S2(fj6.a0(null, null, 2131745592, zz6.e0(this.currentAccount).j0(false)), yle.C6, 2, null, null), fj6.M0(2131745593, null));
                        } else if (mk7.w1(this.currentAccount).R3() || this.b3 != 0 || this.d3 != j || ((!(mk7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!mk7.w1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!t9f.h(this.currentAccount).p() ? zz6.e0(this.currentAccount).j0(false) == null : z21.b() || zz6.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    mk7.g1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > mk7.g1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new hk3(this, (byte) 22));
                                    this.R1.b(nm.S2(fj6.a0(null, null, 2131751971, nm.j0(this.T1.longValue(), false, false)), yle.C6, 2, null, null), fj6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && mk7.w1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new hk3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                sd0 sd0Var = new sd0((ule) null);
                                sd0Var.setBounds(0, 0, nm.M(36.0f), nm.M(36.0f));
                                long e = getUserConfig().e();
                                sd0Var.A = true;
                                sd0Var.b = true;
                                sd0Var.c = false;
                                int i5 = yle.j8[sd0.d(e)];
                                ule uleVar = sd0Var.z;
                                sd0Var.d = yle.u0(i5, uleVar);
                                sd0Var.e = yle.u0(yle.k8[sd0.d(e)], uleVar);
                                sd0Var.n = (byte) 0;
                                sd0Var.m = false;
                                sd0.a("", "", "", sd0Var.q);
                                sd0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(sd0Var);
                                this.R1.b(oz3.q(fj6.M0(2131748943, null), this.R1.c, new ok3(this, b6)), fj6.M0(2131748942, null));
                                this.R1.setOnCloseListener(new hk3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : mk7.w1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = mk7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new hk3(this, (byte) 21));
                            this.R1.b(nm.S2(fj6.a0(null, null, this.F3 ? 2131745463 : 2131743221, zz6.e0(this.currentAccount).j0(false)), yle.C6, 2, null, null), fj6.M0(this.F3 ? 2131743224 : 2131745464, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        i9e i9eVar = new i9e();
                        i9eVar.peer = new p8c();
                        i9eVar.missing_balance = true;
                        i9eVar.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(i9eVar, new m6b(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((mk7.w1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? mk7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            ul3Var = this.K3;
            fo0Var = this.b;
            if ((ul3Var != null && ul3Var.c()) || fo0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().V1().b.isEmpty() && ((ul3Var3 = this.K3) == null || !ul3Var3.c()) && !fo0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        q7f q7fVar2 = new q7f(getParentActivity());
                        this.S1 = q7fVar2;
                        this.O1.addView(q7fVar2);
                    }
                    q7f q7fVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = q7fVar3.c;
                    TextView textView2 = q7fVar3.b;
                    ArrayList arrayList4 = mk7.w1(i6).V1().b;
                    p7f p7fVar = q7fVar3.d;
                    p7fVar.setText(fj6.M0(2131743325, null));
                    p7fVar.a(false, false);
                    p7f p7fVar2 = q7fVar3.e;
                    p7fVar2.setText(fj6.M0(2131743315, null));
                    p7fVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            n7f n7fVar = (n7f) arrayList4.get(0);
                            boolean z6 = n7fVar.a;
                            String str3 = n7fVar.f;
                            textView2.setText(fj6.M0(z6 ? 2131743305 : 2131743306, null));
                            String valueOf = String.valueOf(n7fVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = h50.i(valueOf, str3);
                            if (n7fVar.a) {
                                textView.setText(fj6.a0(null, null, 2131743307, "@" + gj3.s(n7fVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(fj6.a0(null, null, 2131743308, i7));
                                z5 = false;
                            }
                            p7fVar.setOnClickListener(new in1(this, z5, i6, arrayList4));
                            p7fVar2.setOnClickListener(new yf((Object) q7fVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(fj6.M0(2131743306, null));
                            String str4 = ((n7f) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((n7f) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(fj6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(fj6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    p7fVar.setOnClickListener(new in1(this, z5, i6, arrayList4));
                    p7fVar2.setOnClickListener(new yf((Object) q7fVar3, i6, (Object) arrayList4, (byte) 20));
                }
                q7fVar = this.S1;
                if (q7fVar != null) {
                    this.O1.j(q7fVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                h15 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        u8e u8eVar = new u8e();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            e15 e15Var = (e15) longSparseArray.valueAt(i9);
                            d15 d15Var2 = e15Var.b;
                            if (d15Var2 != null && !d15Var2.f() && (vscVar = (d15Var = e15Var.b).f) != null && (i = d15Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | vscVar.version));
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
                            j9 = zz6.s(zz6.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        u8eVar.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(u8eVar, new lc(0 == true ? 1 : 0), new jz4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((ul3Var2 = this.K3) == null || !ul3Var2.c()) && !fo0Var.f)) {
                            z3 = true;
                            if (z3 && this.Q1 == null) {
                                m9 m9Var2 = new m9(getParentActivity(), this.currentAccount);
                                this.Q1 = m9Var2;
                                this.O1.addView(m9Var2);
                            }
                            m9Var = this.Q1;
                            if (m9Var != null) {
                                this.O1.j(m9Var, z3, true);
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
                        m9 m9Var22 = new m9(getParentActivity(), this.currentAccount);
                        this.Q1 = m9Var22;
                        this.O1.addView(m9Var22);
                    }
                    m9Var = this.Q1;
                    if (m9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            m9Var = this.Q1;
            if (m9Var != null) {
            }
        }
        z = false;
        ul3Var = this.K3;
        fo0Var = this.b;
        if (ul3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                q7fVar = this.S1;
                if (q7fVar != null) {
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

    public final sj7 z3(zm3 zm3Var) {
        if (zm3Var == null) {
            return null;
        }
        int i = zm3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[zm3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        mk7.w1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
        o41 K = v41.b0(this).K(R.raw.chats_infotip, fj6.M0(2131753668, null), fj6.M0(2131745018, null), new ck3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        le8 le8Var;
        wm3 wm3Var;
        try {
            kl3 kl3Var = this.G1;
            if (kl3Var != null && kl3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(yle.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(yle.s8));
            }
            om3 om3Var = this.D0;
            int i = 0;
            if (om3Var != null && (om3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.D() ? yle.pi : yle.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(yle.K8), false);
                    this.actionBar.Q(getThemedColor(yle.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(yle.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    zm3[] zm3VarArr = this.i0;
                    if (i >= zm3VarArr.length) {
                        break;
                    }
                    zm3 zm3Var = zm3VarArr[i];
                    if (zm3Var != null && (wm3Var = zm3Var.a) != null) {
                        wm3Var.setGlowColor(getThemedColor(yle.X5));
                    }
                    i++;
                }
            }
            im3 im3Var = this.G0;
            if (im3Var != null && (le8Var = im3Var.e0) != null) {
                le8Var.setGlowColor(getThemedColor(yle.X5));
            }
            ml3 ml3Var = this.H1;
            if (ml3Var != null) {
                ml3Var.setScrimViewBackgroundColor(getThemedColor(yle.X5));
            }
            an5 an5Var = this.t0;
            if (an5Var != null) {
                an5Var.i(getThemedColor(yle.oj));
            }
            an5 an5Var2 = this.u0;
            if (an5Var2 != null) {
                an5Var2.i(getThemedColor(yle.oj));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // xq6
    public final void L() {
    }
}
