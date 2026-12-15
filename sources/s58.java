// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class s58 extends owa implements d48, f74, y38, mwa, tlb {
    public int A0;
    public kd9 A1;
    public float B0;
    public vc9 B1;
    public ValueAnimator C0;
    public float C1;
    public boolean D0;
    public boolean D1;
    public final v58 E0;
    public boolean E1;
    public final w64 F0;
    public cn0 F1;
    public final int G0;
    public final v10 G1;
    public BigInteger H0;
    public final mlb H1;
    public TextView I0;
    public boolean I1;
    public TextView J0;
    public ObjectAnimator J1;
    public TextView K0;
    public boolean K1;
    public final e48 L0;
    public final td1 L1;
    public final a48 M0;
    public final gib M1;
    public final m48 N0;
    public final yl4 N1;
    public final ImageView O0;
    public final float[] O1;
    public final TextView P0;
    public h58 P1;
    public final TextView Q0;
    public boolean Q1;
    public final TextView R0;
    public boolean R1;
    public final Paint S0;
    public boolean S1;
    public final Paint T0;
    public final int[] T1;
    public float U0;
    public p54 U1;
    public boolean V0;
    public boolean V1;
    public nza W0;
    public boolean W1;
    public final c58 X0;
    public boolean X1;
    public final Paint Y0;
    public int Y1;
    public final Paint Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final q38 b0;
    public final nqb b1;
    public int b2;
    public final v38 c0;
    public boolean c1;
    public int c2;
    public final Bitmap d0;
    public nza d1;
    public boolean d2;
    public final ijc e0;
    public float e1;
    public final ur3 f0;
    public final Paint f1;
    public final lu6 g0;
    public final int g1;
    public boolean h0;
    public final er5 h1;
    public iwa i0;
    public o8 i1;
    public boolean j0;
    public r58 j1;
    public h74 k0;
    public Rect k1;
    public boolean l0;
    public Runnable l1;
    public int m0;
    public Runnable m1;
    public boolean n0;
    public final wlb n1;
    public final boolean o0;
    public AnimatorSet o1;
    public final m58 p0;
    public final d58 p1;
    public final wb q0;
    public gib q1;
    public final b58 r0;
    public ArrayList r1;
    public final n58 s0;
    public int s1;
    public final FrameLayout t0;
    public int t1;
    public final o58 u0;
    public fp2 u1;
    public final b58 v0;
    public final boolean v1;
    public final FrameLayout w0;
    public final File w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final boolean y1;
    public int z0;
    public boolean z1;

    public s58(Context context, boolean z, File file, boolean z2, boolean z3, wlb wlbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, gib gibVar, int i3, int i4, lu6 lu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, mlb mlbVar) {
        super(context, activity);
        er5 er5Var;
        cn0 cn0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final blb blbVar = (blb) this;
        w64 w64Var = new w64(blbVar);
        this.F0 = w64Var;
        Paint paint = new Paint(1);
        this.S0 = paint;
        Paint paint2 = new Paint(1);
        this.T0 = paint2;
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.a1 = paint3;
        nqb nqbVar = new nqb(1.0f, 0.016773745f, -1);
        this.b1 = nqbVar;
        this.f1 = new Paint(1);
        yl4 yl4Var = new yl4((Object) blbVar, (byte) 22);
        this.N1 = yl4Var;
        this.O1 = new float[2];
        this.R1 = false;
        this.T1 = new int[2];
        new hd7(blbVar, (byte) 4);
        setDelegate(this);
        this.F1 = cn0Var;
        this.G1 = v10Var;
        this.v1 = z;
        this.w1 = file;
        this.x1 = z2;
        this.y1 = z3;
        this.n1 = wlbVar;
        this.s1 = i3;
        this.t1 = i4;
        this.H1 = mlbVar;
        this.g1 = i;
        if (z2 && !z3 && gibVar != null && gibVar.L != null && !gibVar.v()) {
            this.M1 = gibVar;
            File file2 = gibVar.L;
            td1 td1Var = (file2 != null && file2.exists() && DictationAsr.K(i)) ? new td1(file2, yl4Var) : null;
            this.L1 = td1Var;
            if (td1Var != null) {
                td1Var.d = new r48(blbVar, (byte) 0);
            }
        }
        er5 er5Var2 = new er5(s83Var);
        this.h1 = er5Var2;
        this.g0 = lu6Var;
        this.o0 = context instanceof BubbleActivity;
        rf8 e = rf8.e(i);
        e.i(0, true);
        nqbVar.a = e.c();
        nqbVar.c = e.i;
        ur3 ur3Var = new ur3("Paint", true);
        this.f0 = ur3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        ijc ijcVar = new ijc();
        this.e0 = ijcVar;
        ijcVar.a = new us6(blbVar, (byte) 25);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        c68 c68Var = new c68(getPaintingSize(), null, i2, cn0Var);
        if (gibVar == null || !gibVar.u) {
            er5Var = er5Var2;
            cn0Var2 = cn0Var;
        } else {
            er5Var = er5Var2;
            cn0Var2 = null;
        }
        m58 m58Var = new m58(blbVar, context, c68Var, bitmap, bitmap2, cn0Var2);
        this.p0 = m58Var;
        m58Var.setDelegate(new pd3(blbVar, (byte) 25));
        m58Var.setUndoStore(ijcVar);
        m58Var.setQueue(ur3Var);
        m58Var.setVisibility(4);
        byte b = 24;
        wb wbVar = new wb(b, context, blbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        n58 n58Var = new n58(blbVar, context, new xl4(blbVar, b));
        this.s0 = n58Var;
        this.q1 = gibVar;
        this.r1 = arrayList;
        if (this.s1 > 0 && this.t1 > 0) {
            B0();
        }
        n58Var.setVisibility(4);
        this.r0 = new b58(blbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.t0 = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, j3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(eyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: s48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                blb blbVar2 = blbVar;
                switch (b3) {
                    case 0:
                        if (!blbVar2.c1) {
                            if (!blbVar2.V1) {
                                if (!blbVar2.l0) {
                                    Runnable runnable = blbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    blbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                blbVar2.m0(true);
                                break;
                            }
                        } else {
                            blbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        m58 m58Var2 = blbVar2.p0;
                        if (m58Var2 != null && (m58Var2.getCurrentBrush() instanceof d21)) {
                            m58Var2.b();
                            blbVar2.L0.setSelectedIndex(1);
                            blbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            blbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        m58 m58Var3 = blbVar2.p0;
                        ijc ijcVar2 = blbVar2.e0;
                        if (ijcVar2.a()) {
                            if (m58Var3 != null && (m58Var3.getCurrentBrush() instanceof d21)) {
                                m58Var3.b();
                                blbVar2.L0.setSelectedIndex(1);
                                blbVar2.s((e21) e21.a.get(0));
                            }
                            if (m58Var3 != null) {
                                m58Var3.a();
                            }
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            blbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = blbVar2.k0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (blbVar2.V1) {
                            blbVar2.m0(false);
                        }
                        blbVar2.v0(blbVar2.k0);
                        blbVar2.x0(null, true);
                        break;
                    default:
                        blbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, j3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(eyb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ii6.M0(2131746909, null));
        linearLayout.addView(jo4.k(context, R.drawable.photo_zoomout), j3f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, j3f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 12));
        frameLayout.addView(linearLayout, j3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.P0 = textView2;
        textView2.setBackground(eyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(ii6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: s48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                blb blbVar2 = blbVar;
                switch (b32) {
                    case 0:
                        if (!blbVar2.c1) {
                            if (!blbVar2.V1) {
                                if (!blbVar2.l0) {
                                    Runnable runnable = blbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    blbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                blbVar2.m0(true);
                                break;
                            }
                        } else {
                            blbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        m58 m58Var2 = blbVar2.p0;
                        if (m58Var2 != null && (m58Var2.getCurrentBrush() instanceof d21)) {
                            m58Var2.b();
                            blbVar2.L0.setSelectedIndex(1);
                            blbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            blbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        m58 m58Var3 = blbVar2.p0;
                        ijc ijcVar2 = blbVar2.e0;
                        if (ijcVar2.a()) {
                            if (m58Var3 != null && (m58Var3.getCurrentBrush() instanceof d21)) {
                                m58Var3.b();
                                blbVar2.L0.setSelectedIndex(1);
                                blbVar2.s((e21) e21.a.get(0));
                            }
                            if (m58Var3 != null) {
                                m58Var3.a();
                            }
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            blbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = blbVar2.k0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (blbVar2.V1) {
                            blbVar2.m0(false);
                        }
                        blbVar2.v0(blbVar2.k0);
                        blbVar2.x0(null, true);
                        break;
                    default:
                        blbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = dt8.l(frameLayout, textView2, j3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Q0 = l;
        l.setBackground(eyb.c0(822083583, 7, -1));
        l.setText(ii6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        final byte b4 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: s48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                blb blbVar2 = blbVar;
                switch (b32) {
                    case 0:
                        if (!blbVar2.c1) {
                            if (!blbVar2.V1) {
                                if (!blbVar2.l0) {
                                    Runnable runnable = blbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    blbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                blbVar2.m0(true);
                                break;
                            }
                        } else {
                            blbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        m58 m58Var2 = blbVar2.p0;
                        if (m58Var2 != null && (m58Var2.getCurrentBrush() instanceof d21)) {
                            m58Var2.b();
                            blbVar2.L0.setSelectedIndex(1);
                            blbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            blbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        m58 m58Var3 = blbVar2.p0;
                        ijc ijcVar2 = blbVar2.e0;
                        if (ijcVar2.a()) {
                            if (m58Var3 != null && (m58Var3.getCurrentBrush() instanceof d21)) {
                                m58Var3.b();
                                blbVar2.L0.setSelectedIndex(1);
                                blbVar2.s((e21) e21.a.get(0));
                            }
                            if (m58Var3 != null) {
                                m58Var3.a();
                            }
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            blbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = blbVar2.k0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (blbVar2.V1) {
                            blbVar2.m0(false);
                        }
                        blbVar2.v0(blbVar2.k0);
                        blbVar2.x0(null, true);
                        break;
                    default:
                        blbVar2.x0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = dt8.l(frameLayout, l, j3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.R0 = l2;
        l2.setBackground(eyb.c0(822083583, 7, -1));
        l2.setText(ii6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        final byte b5 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: s48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                blb blbVar2 = blbVar;
                switch (b32) {
                    case 0:
                        if (!blbVar2.c1) {
                            if (!blbVar2.V1) {
                                if (!blbVar2.l0) {
                                    Runnable runnable = blbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    blbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                blbVar2.m0(true);
                                break;
                            }
                        } else {
                            blbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        m58 m58Var2 = blbVar2.p0;
                        if (m58Var2 != null && (m58Var2.getCurrentBrush() instanceof d21)) {
                            m58Var2.b();
                            blbVar2.L0.setSelectedIndex(1);
                            blbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            blbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        m58 m58Var3 = blbVar2.p0;
                        ijc ijcVar2 = blbVar2.e0;
                        if (ijcVar2.a()) {
                            if (m58Var3 != null && (m58Var3.getCurrentBrush() instanceof d21)) {
                                m58Var3.b();
                                blbVar2.L0.setSelectedIndex(1);
                                blbVar2.s((e21) e21.a.get(0));
                            }
                            if (m58Var3 != null) {
                                m58Var3.a();
                            }
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            blbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = blbVar2.k0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (blbVar2.V1) {
                            blbVar2.m0(false);
                        }
                        blbVar2.v0(blbVar2.k0);
                        blbVar2.x0(null, true);
                        break;
                    default:
                        blbVar2.x0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, j3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        o58 o58Var = new o58(blbVar, context, e);
        this.u0 = o58Var;
        o58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        o58Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(o58Var, j3f.e(-1, sv7.o1, 80));
        e48 e48Var = new e48(context, (gibVar == null || gibVar.v() || gibVar.u || cn0Var == null) ? false : true);
        this.L0 = e48Var;
        e48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        e48Var.setDelegate(this);
        e48Var.setSelectedIndex(1);
        o58Var.addView(e48Var, j3f.c(48.0f, -1));
        a48 a48Var = new a48(context);
        this.M0 = a48Var;
        a48Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        a48Var.setVisibility(8);
        a48Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: t48
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                blb blbVar2 = blbVar;
                switch (b7) {
                    case 0:
                        nqb nqbVar2 = blbVar2.b1;
                        blbVar2.z0(nqbVar2);
                        rf8.e(i5).j(nqbVar2.c);
                        break;
                    default:
                        blbVar2.M0.setTypeface(rf8.e(i5).j);
                        break;
                }
            }
        });
        a48Var.setAlignment(rf8.e(i).g);
        o58Var.addView(a48Var, j3f.c(48.0f, -1));
        b58 b58Var = new b58(blbVar, context, (byte) 0);
        this.v0 = b58Var;
        addView(b58Var, j3f.c(-1.0f, -1));
        m48 m48Var = new m48(context);
        this.N0 = m48Var;
        m48Var.setVisibility(8);
        m48Var.setOnItemClickListener(new al4(blbVar, (byte) 16));
        a48Var.setTypefaceListView(m48Var);
        b58Var.addView(m48Var, j3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(eyb.u0(eyb.A8, er5Var));
        c58 c58Var = new c58(blbVar, context);
        this.X0 = c58Var;
        c58Var.setVisibility(8);
        c58Var.setColorPalette(rf8.e(i));
        c58Var.setColorListener(new dx(blbVar, (byte) 11));
        o58Var.addView(c58Var, j3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        q38 q38Var = new q38(context);
        this.b0 = q38Var;
        q38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        q38Var.setBackground(eyb.c0(1090519039, 1, -1));
        o58Var.addView(q38Var, j3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        q38Var.setOnClickListener(new View.OnClickListener() { // from class: s48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                blb blbVar2 = blbVar;
                switch (b32) {
                    case 0:
                        if (!blbVar2.c1) {
                            if (!blbVar2.V1) {
                                if (!blbVar2.l0) {
                                    Runnable runnable = blbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    blbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                blbVar2.m0(true);
                                break;
                            }
                        } else {
                            blbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        m58 m58Var2 = blbVar2.p0;
                        if (m58Var2 != null && (m58Var2.getCurrentBrush() instanceof d21)) {
                            m58Var2.b();
                            blbVar2.L0.setSelectedIndex(1);
                            blbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            blbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        m58 m58Var3 = blbVar2.p0;
                        ijc ijcVar2 = blbVar2.e0;
                        if (ijcVar2.a()) {
                            if (m58Var3 != null && (m58Var3.getCurrentBrush() instanceof d21)) {
                                m58Var3.b();
                                blbVar2.L0.setSelectedIndex(1);
                                blbVar2.s((e21) e21.a.get(0));
                            }
                            if (m58Var3 != null) {
                                m58Var3.a();
                            }
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            blbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = blbVar2.k0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (blbVar2.V1) {
                            blbVar2.m0(false);
                        }
                        blbVar2.v0(blbVar2.k0);
                        blbVar2.x0(null, true);
                        break;
                    default:
                        blbVar2.x0(null, true);
                        break;
                }
            }
        });
        v38 v38Var = new v38(context);
        this.c0 = v38Var;
        v38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        v38Var.setBackground(eyb.c0(1090519039, 1, -1));
        v38Var.setOnClickListener(new ux4(blbVar, context, e, (byte) 13));
        o58Var.addView(v38Var, j3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        v58 v58Var = new v58(context);
        this.E0 = v58Var;
        v58Var.setColorSwatch(nqbVar);
        v58Var.setRenderView(m58Var);
        v58Var.setValueOverride(w64Var);
        nqbVar.c = w64Var.get();
        final byte b8 = 0;
        v58Var.setOnUpdate(new Runnable() { // from class: t48
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                blb blbVar2 = blbVar;
                switch (b72) {
                    case 0:
                        nqb nqbVar2 = blbVar2.b1;
                        blbVar2.z0(nqbVar2);
                        rf8.e(i5).j(nqbVar2.c);
                        break;
                    default:
                        blbVar2.M0.setTypeface(rf8.e(i5).j);
                        break;
                }
            }
        });
        addView(v58Var, j3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w0 = frameLayout2;
        addView(frameLayout2, j3f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(nqbVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.p1 = new d58(blbVar, wlbVar, new m85(blbVar, wlbVar, (byte) 18));
        b04.y1 = 1;
    }

    public static void A0(yvb yvbVar, int i) {
        yvbVar.setAlign(i);
        int i2 = 2;
        yvbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = ii6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        yvbVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.z0 == 2 ? this.M0 : this.L0;
    }

    private int getFrameRotation() {
        int i = this.G0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private iwa getPaintingSize() {
        iwa iwaVar = this.i0;
        if (iwaVar != null) {
            return iwaVar;
        }
        iwa iwaVar2 = new iwa(1080.0f, 1920.0f);
        this.i0 = iwaVar2;
        return iwaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    return "video/webm".equals(document.mime_type) || "video/mp4".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            n58 n58Var = this.s0;
            if (i >= n58Var.getChildCount()) {
                return;
            }
            View childAt = n58Var.getChildAt(i);
            if (childAt instanceof udb) {
                ImageReceiver imageReceiver = ((udb) childAt).z0;
                eb9 y = imageReceiver.y();
                fn m = imageReceiver.m();
                boolean z2 = !z;
                imageReceiver.v0 = z2;
                imageReceiver.u0 = z2;
                if (y != null) {
                    if (z) {
                        y.stop();
                    } else {
                        y.start();
                    }
                } else if (m != null) {
                    m.E = z;
                    if (z) {
                        m.x(false);
                        m.stop();
                    } else {
                        m.start();
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        nqb nqbVar = this.b1;
        int i2 = nqbVar.a;
        nqbVar.a = i;
        y0(nqbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        h74 h74Var = this.k0;
        if (h74Var instanceof yvb) {
            ((yvb) h74Var).setType(i);
        }
        rf8 e = rf8.e(this.g1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(h74 h74Var) {
        boolean z = h74Var instanceof yd1;
        v58 v58Var = this.E0;
        if (z) {
            v58Var.b(0.3f, 1.1f);
        } else {
            v58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, j3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(ii6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = eyb.c6;
        er5 er5Var = this.h1;
        gzb.R(textView2, eyb.c0(eyb.u0(i, er5Var), 7, -1), null, gzb.M(i), er5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        final byte b2 = 1;
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        final byte b3 = 2;
        this.I0.setOnClickListener(new View.OnClickListener(this) { // from class: o48
            public final /* synthetic */ s58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                s58 s58Var = this.b;
                switch (b4) {
                    case 0:
                        s58Var.t0();
                        break;
                    case 1:
                        s58Var.L0(2);
                        if (!(s58Var.k0 instanceof yvb)) {
                            s58Var.Q1 = true;
                            s58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!s58Var.l0) {
                            s58Var.L0(0);
                            break;
                        } else {
                            s58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.I0, j3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(ii6.M0(2131746918, null).toUpperCase());
        gzb.R(this.J0, eyb.c0(eyb.u0(i, er5Var), 7, -1), null, gzb.M(i), er5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: o48
            public final /* synthetic */ s58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                s58 s58Var = this.b;
                switch (b4) {
                    case 0:
                        s58Var.t0();
                        break;
                    case 1:
                        s58Var.L0(2);
                        if (!(s58Var.k0 instanceof yvb)) {
                            s58Var.Q1 = true;
                            s58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!s58Var.l0) {
                            s58Var.L0(0);
                            break;
                        } else {
                            s58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(bm.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.x0.addView(this.J0, j3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(ii6.M0(2131746917, null).toUpperCase());
        gzb.R(this.K0, eyb.c0(eyb.u0(i, er5Var), 7, -1), null, gzb.M(i), er5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: o48
            public final /* synthetic */ s58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                s58 s58Var = this.b;
                switch (b4) {
                    case 0:
                        s58Var.t0();
                        break;
                    case 1:
                        s58Var.L0(2);
                        if (!(s58Var.k0 instanceof yvb)) {
                            s58Var.Q1 = true;
                            s58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!s58Var.l0) {
                            s58Var.L0(0);
                            break;
                        } else {
                            s58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.K0, j3f.l(1.0f, 0, -2));
    }

    @Override // f74
    public final void A(h74 h74Var) {
        I0(false);
        G0(h74Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, n58] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        xoc xocVar;
        float f;
        h74 h74Var;
        h74 h74Var2;
        oy3[] oy3VarArr;
        h74 h74Var3;
        ArrayList arrayList = this.r1;
        if (arrayList == null) {
            return;
        }
        gib gibVar = this.q1;
        this.q1 = null;
        this.r1 = null;
        int size = arrayList.size();
        boolean z = false;
        yd1 yd1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.s0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            xoc xocVar2 = (xoc) arrayList.get(i2);
            byte b = xocVar2.a;
            if (b == 11) {
                if (yd1Var != null) {
                    yd1Var.u(xocVar2.V, xocVar2.W, xocVar2.j, xocVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    yd1 Y = Y();
                    Y.setType(xocVar2.b);
                    Y.setTypeface(xocVar2.n);
                    Y.setBaseFontSize(xocVar2.m);
                    A0(Y, xocVar2.p);
                    nqb swatch = Y.getSwatch();
                    swatch.a = xocVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(xocVar2.V, xocVar2.W, xocVar2.j, xocVar2.X);
                    f = 1.0f;
                    i = i2;
                    yd1Var = Y;
                    h74Var3 = Y;
                    xocVar = xocVar2;
                    h74Var = h74Var3;
                }
            } else if (b == 0) {
                k58 e0 = e0(xocVar2.C, xocVar2.B);
                if ((xocVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = xocVar2.q;
                layoutParams.height = xocVar2.r;
                f = 1.0f;
                i = i2;
                h74Var3 = e0;
                xocVar = xocVar2;
                h74Var = h74Var3;
            } else {
                if (b == 1) {
                    yvb f0 = f0(z);
                    f0.setType(xocVar2.b);
                    f0.setTypeface(xocVar2.n);
                    f0.setBaseFontSize(xocVar2.m);
                    SpannableString spannableString = new SpannableString(xocVar2.j);
                    ArrayList arrayList2 = xocVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        woc wocVar = (woc) r3.get(r6);
                        Object obj = r3;
                        bn bnVar = new bn(wocVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = wocVar.offset;
                        spannableString.setSpan(bnVar, i3, wocVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = ry3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                        for (oy3 oy3Var : oy3VarArr) {
                            oy3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, xocVar2.p);
                    nqb swatch2 = f0.getSwatch();
                    swatch2.a = xocVar2.l;
                    f0.setSwatch(swatch2);
                    h74Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        mi8 b0 = b0(xocVar2.j, false);
                        b0.J0 = xocVar2.u;
                        b0.D0 = false;
                        if ((xocVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((xocVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = xocVar2.q;
                        layoutParams2.height = xocVar2.r;
                        h74Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = gibVar.v;
                        boolean z2 = gibVar.K;
                        this.Q1 = true;
                        f = 1.0f;
                        xocVar = xocVar2;
                        h74 j58Var = new j58(this, getContext(), V(), arrayList3, this.F1, z2, this.G1);
                        j58Var.setDelegate(this);
                        r15.addView(j58Var);
                        W();
                        if (xocVar.q > 0 && xocVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = j58Var.getLayoutParams();
                            layoutParams3.width = xocVar.q;
                            layoutParams3.height = xocVar.r;
                        }
                        h74Var = j58Var;
                    } else {
                        xocVar = xocVar2;
                        f = 1.0f;
                        if (b == 3) {
                            nk6 a0 = a0(xocVar.O, xocVar.N);
                            int i4 = xocVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(xocVar.b);
                            h74Var = a0;
                        } else {
                            if (b == 8) {
                                w7d w7dVar = xocVar.P;
                                if (w7dVar != null) {
                                    z7d g0 = g0(w7dVar);
                                    int i5 = xocVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(xocVar.b);
                                    h74Var = g0;
                                }
                            } else if (b == 7) {
                                jd6 Z = Z(xocVar.a0);
                                yc6 yc6Var = Z.s0;
                                int i6 = xocVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = yc6Var.e();
                                int i7 = yc6Var.h;
                                int i8 = yc6Var.f;
                                if (e) {
                                    yc6Var.setPreviewType(xocVar.b);
                                }
                                byte b2 = xocVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    yc6Var.d();
                                    xocVar.q = ((int) Math.ceil(yc6Var.b0)) + i8 + i8;
                                    xocVar.r = ((int) Math.ceil(yc6Var.c0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.t1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    h74Var = Z;
                                }
                            } else if (b == 4) {
                                vc9 c0 = c0(false);
                                c0.s(yd9.d(xocVar.N.reaction), false);
                                if (xocVar.N.flipped) {
                                    c0.r(false);
                                }
                                h74Var = c0;
                                if (xocVar.N.dark) {
                                    c0.q(false);
                                    h74Var = c0;
                                }
                            } else if (b == 5 && gibVar.o0 != null) {
                                oy9 d0 = d0(gibVar.p0, false);
                                xlb xlbVar = ((blb) this).f2;
                                mlb mlbVar = xlbVar.Y0;
                                if (mlbVar != null) {
                                    mlbVar.x = d0;
                                    vpc vpcVar = mlbVar.y;
                                    if (vpcVar != null) {
                                        vpcVar.z0(d0.w0);
                                    }
                                }
                                nlb nlbVar = xlbVar.d1;
                                if (nlbVar != null) {
                                    nlbVar.setHasRoundVideo(true);
                                }
                                h74Var = d0;
                                if ((xocVar.b & 2) != 0) {
                                    boolean z3 = !d0.t0;
                                    d0.t0 = z3;
                                    d0.u0.f(z3, true);
                                    d0.invalidate();
                                    h74Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                xocVar = xocVar2;
                f = 1.0f;
                h74Var = h74Var2;
            }
            h74Var.setX((xocVar.c * this.s1) - (((f - xocVar.v) * xocVar.q) / 2.0f));
            h74Var.setY((xocVar.d * this.t1) - (((f - xocVar.v) * xocVar.r) / 2.0f));
            h74Var.setPosition(new PointF((xocVar.q / 2.0f) + h74Var.getX(), (xocVar.r / 2.0f) + h74Var.getY()));
            h74Var.setScale(xocVar.v);
            h74Var.setRotation((float) (((-xocVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.c1 != z) {
            this.c1 = z;
            nza nzaVar = this.d1;
            if (nzaVar != null) {
                nzaVar.d();
            }
            nza nzaVar2 = new nza(new vo4(z ? 0.0f : 1000.0f));
            this.d1 = nzaVar2;
            oza ozaVar = new oza();
            ozaVar.i = z ? 1000.0f : 0.0f;
            ozaVar.b(1250.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            byte b = 0;
            final boolean[] zArr = {this.p1.c() || this.Y1 > 0};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.d1.b(new rv3() { // from class: p48
                @Override // rv3
                public final void a(nza nzaVar3, float f, float f2) {
                    float f3;
                    s58 s58Var = s58.this;
                    o58 o58Var = s58Var.u0;
                    float f4 = f / 1000.0f;
                    s58Var.e1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(s58Var.e1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(s58Var.e1, 0.25f) / 0.25f));
                    c58 c58Var = s58Var.X0;
                    float f6 = s58Var.e1;
                    boolean z2 = z;
                    c58Var.I1(z2, f6);
                    v38 v38Var = s58Var.c0;
                    v38Var.setProgress(s58Var.e1);
                    q38 q38Var = s58Var.b0;
                    q38Var.setProgress(s58Var.e1);
                    s58Var.x0.setTranslationY(bm.M(32.0f) * s58Var.e1);
                    AnimatorSet animatorSet = s58Var.o1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = s58Var.e1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        v38Var.setAlpha(bm.U1(f8, f3, f7));
                        q38Var.setAlpha(bm.U1(f8, z2 ? 1.0f : 0.0f, f7));
                        o58Var.setTranslationY(translationY - ((bm.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    o58Var.invalidate();
                    if (viewGroup == s58Var.M0) {
                        s58Var.v0.invalidate();
                    }
                }
            });
            this.d1.a(new q48(this, z, b));
            this.d1.h();
            if (z) {
                c58 c58Var = this.X0;
                c58Var.setVisibility(0);
                c58Var.setSelectedColorIndex(rf8.e(this.g1).d());
            }
        }
    }

    @Override // y38
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        a48 a48Var = this.M0;
        d58 d58Var = this.p1;
        byte b = 1;
        if (i == 1) {
            p54 p54Var = this.U1;
            boolean z = p54Var != null && p54Var.getVisibility() == 0;
            p54 p54Var2 = this.U1;
            wlb wlbVar = this.n1;
            if (p54Var2 != null && p54Var2.d1 != glc.t0) {
                wlbVar.removeView(p54Var2);
                p54Var2 = null;
                this.U1 = null;
            }
            if (p54Var2 == null) {
                p54 p54Var3 = new p54(null, true, false, false, getContext(), false, null, null, true, this.h1, false, false);
                this.U1 = p54Var3;
                p54Var3.x2 = false;
                p54Var3.V0 = true;
                p54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.U1.setForseMultiwindowLayout(true);
                }
                this.U1.setDelegate(new l58(this));
                wlbVar.addView(this.U1);
            }
            this.U1.setVisibility(0);
            this.V1 = true;
            p54 p54Var4 = this.U1;
            if (this.a2 <= 0) {
                if (bm.R1()) {
                    this.a2 = bm.M(150.0f);
                } else {
                    this.a2 = mj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.b2;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.b2 = i2;
                } else {
                    i2 = mj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.b2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.a2;
            }
            int paddingUnderContainer = wlbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            p54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                h74 h74Var = this.k0;
                if (h74Var instanceof yvb) {
                    bm.w1(((yvb) h74Var).getEditText());
                }
            }
            this.Y1 = paddingUnderContainer;
            d58Var.a();
            requestLayout();
            p02 emojiButton = a48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            if (!z) {
                if (this.W1) {
                    this.Z1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, 0.0f);
                    ofFloat.addUpdateListener(new n48(this, b));
                    ofFloat.addListener(new g58(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            p02 emojiButton2 = a48Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            p54 p54Var5 = this.U1;
            if (p54Var5 != null) {
                this.V1 = false;
                if (bm.D || bm.E) {
                    p54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Y1 = 0;
                d58Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(jd6 jd6Var) {
        vib vibVar = new vib(getContext(), this.h1, this.H1, new m85(this, jd6Var, (byte) 20));
        if (jd6Var != null) {
            xc6 xc6Var = jd6Var.w0;
            vibVar.T1 = true;
            ax3 ax3Var = vibVar.Q1;
            ax3 ax3Var2 = vibVar.P1;
            if (xc6Var != null) {
                vibVar.X1 = xc6Var.d;
                vibVar.Y1 = false;
                ax3Var2.setText(xc6Var.c);
                ax3Var.setText(xc6Var.b);
                vibVar.d2 = !TextUtils.isEmpty(xc6Var.b);
                vibVar.e2 = xc6Var.f;
                vibVar.f2 = xc6Var.e;
            } else {
                ax3Var2.setText("");
                ax3Var.setText("");
                vibVar.e2 = true;
                vibVar.f2 = false;
            }
            String M0 = ii6.M0(2131744198, null);
            o61 o61Var = vibVar.S1;
            o61Var.i(M0, false, true);
            ha4 ha4Var = vibVar.O1;
            if (ha4Var != null) {
                ha4Var.O(false);
            }
            o61Var.setEnabled(vibVar.V0(ax3Var2.getText().toString()));
            vibVar.T1 = false;
        }
        vibVar.setOnDismissListener(new a58(this, (byte) 1));
        vibVar.show();
        s0(true);
    }

    public final void F0(nk6 nk6Var, smc smcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new i58(this, smcVar), false, true, false, this.h1);
        b32Var.d3 = new uuf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (nk6Var != null && (messageMedia = nk6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            b32Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else if (this.v1) {
            b32Var.x4 = this.x1;
            b32Var.y4 = this.w1;
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else {
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        }
        b32Var.setOnDismissListener(new a58(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(h74 h74Var) {
        byte b = 1;
        if (h74Var instanceof la7) {
            o8 o8Var = this.i1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.i1.d(true);
            return;
        }
        int[] iArr = this.T1;
        h74Var.getLocationInWindow(iArr);
        float scaleX = h74Var.getScaleX() * h74Var.getWidth();
        n58 n58Var = this.s0;
        float scaleX2 = n58Var.getScaleX() * scaleX;
        float scaleY = n58Var.getScaleY() * h74Var.getScaleY() * h74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new u48(this, h74Var, b), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, s58 s58Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.i1;
        if (o8Var != null && o8Var.isShowing()) {
            this.i1.d(true);
            return;
        }
        if (this.j1 == null) {
            this.k1 = new Rect();
            r58 r58Var = new r58(this, getContext());
            this.j1 = r58Var;
            r58Var.setAnimationEnabled(true);
            this.j1.setOnTouchListener(new c7(this, (byte) 12));
            this.j1.setDispatchKeyEventListener(new w48(this));
            this.j1.setShownFromBottom(true);
        }
        r58 r58Var2 = this.j1;
        r58Var2.a0 = z;
        r58Var2.d();
        runnable.run();
        if (this.i1 == null) {
            o8 o8Var2 = new o8(this.j1, -2, -2);
            this.i1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.i1.setOutsideTouchable(true);
            this.i1.setClippingEnabled(true);
            this.i1.setInputMethodMode(2);
            this.i1.setSoftInputMode(0);
            this.i1.getContentView().setFocusableInTouchMode(true);
            this.i1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.j1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), TLObject.FLAG_31));
        this.i1.setFocusable(true);
        int measuredWidth = i2 - (this.j1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.j1.getMeasuredHeight();
        this.i1.showAtLocation(s58Var, i, measuredWidth, measuredHeight);
        o8.i(this.j1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        r58 r58Var3 = this.j1;
        if (z) {
            r58Var3.setBackgroundDrawable(new fn0(new gn0(this.F1, r58Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
        } else {
            r58Var3.setBackgroundDrawable(mutate);
            this.j1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.D1 != z) {
            if (z || this.A1 != null) {
                this.D1 = z;
                byte b = 0;
                if (!z) {
                    this.B1 = null;
                    if (this.A1.getReactionsWindow() != null) {
                        this.A1.getReactionsWindow().e();
                    }
                    this.A1.animate().alpha(0.0f).setDuration(150L).setListener(new g58(this, b)).start();
                    return;
                }
                this.A1.k();
                this.A1.setVisibility(0);
                this.A1.setSelectedReaction(this.B1.getCurrentReaction());
                this.A1.getParent().bringChildToFront(this.A1);
                this.E1 = true;
                this.n1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
                this.A1.setTransitionProgress(this.C1);
                ofFloat.addUpdateListener(new n48(this, (byte) 2));
                ofFloat.addListener(new gj4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        }
    }

    @Override // owa, nwa
    public final int J() {
        return this.p1.l - this.n1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.V0 != z) {
            this.V0 = z;
            nza nzaVar = this.W0;
            if (nzaVar != null) {
                nzaVar.d();
            }
            nza nzaVar2 = new nza(new vo4(z ? 0.0f : 1000.0f));
            this.W0 = nzaVar2;
            oza ozaVar = new oza();
            ozaVar.i = z ? 1000.0f : 0.0f;
            ozaVar.b(1250.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            if (z) {
                m48 m48Var = this.N0;
                m48Var.setAlpha(0.0f);
                m48Var.setVisibility(0);
            }
            this.W0.b(new p20(this, (byte) 8));
            this.W0.a(new q48(this, z, (byte) 1));
            this.W0.h();
        }
    }

    public final PointF K0(h74 h74Var) {
        float f;
        float f2;
        lu6 lu6Var = this.g0;
        float f3 = lu6Var != null ? 200.0f / lu6Var.c : 200.0f;
        float f4 = 0.2f;
        if (h74Var != null) {
            PointF position = h74Var.getPosition();
            float min = Math.min(h74Var.getHeight(), h74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = lu6Var != null ? 100.0f / lu6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                n58 n58Var = this.s0;
                if (i2 >= n58Var.getChildCount()) {
                    break;
                }
                View childAt = n58Var.getChildAt(i2);
                if (!(childAt instanceof h74) || (childAt instanceof la7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((h74) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        f3 = Math.min(childAt.getHeight(), childAt.getWidth()) * f;
                        z = true;
                    }
                }
                i2++;
                f5 = f2;
                f4 = f;
            }
            float f6 = f4;
            float f7 = f5;
            if (!z) {
                break;
            }
            i++;
            V = new PointF(V.x + f3, V.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return V;
    }

    public final void L0(int i) {
        if (this.z0 == i || this.A0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.z0;
        ViewGroup viewGroup = this.M0;
        ViewGroup viewGroup2 = this.L0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.A0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.g1;
        rf8 e = rf8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = rf8.e(i3).c();
        nqb nqbVar = this.b1;
        nqbVar.a = c;
        this.K1 = i != 2;
        y0(nqbVar, null, false);
        this.K1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.C0 = duration;
        duration.setInterpolator(f73.f);
        this.C0.addUpdateListener(new hl(this, viewGroup3, viewGroup4, (byte) 3));
        this.C0.addListener(new mr1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.C0.start();
    }

    @Override // mwa
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > bm.M(50.0f) && this.W1 && !bm.E && !bm.R1()) {
            if (z) {
                this.b2 = i;
                mj7.d1().edit().putInt("kbd_height_land3", this.b2).commit();
            } else {
                this.a2 = i;
                mj7.d1().edit().putInt("kbd_height", this.a2).commit();
            }
        }
        boolean z4 = this.V1;
        d58 d58Var = this.p1;
        if (z4) {
            int paddingUnderContainer = this.n1.getPaddingUnderContainer() + (z ? this.b2 : this.a2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.U1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = bm.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.U1.setLayoutParams(layoutParams);
                this.Y1 = layoutParams.height;
                d58Var.a();
                requestLayout();
            }
        }
        if (this.c2 == i && this.d2 == z) {
            return;
        }
        this.c2 = i;
        this.d2 = z;
        boolean z5 = this.W1;
        h74 h74Var = this.k0;
        if (h74Var instanceof yvb) {
            z2 = ((yvb) h74Var).getEditText().isFocused() && d58Var.c();
            this.W1 = z2;
        } else {
            this.W1 = false;
            z2 = false;
        }
        if (z2 && this.V1) {
            D0(0);
        }
        if (this.Y1 != 0 && !(z3 = this.W1) && z3 != z5 && !this.V1) {
            this.Y1 = 0;
            d58Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.W1 && this.Y1 > 0 && this.Z1) {
            this.Z1 = false;
        }
        M0();
    }

    public final void M0() {
        d58 d58Var = this.p1;
        a48 a48Var = this.M0;
        if (a48Var != null) {
            if (d58Var.c()) {
                a48Var.a(R.drawable.input_smile);
            } else if (this.V1) {
                a48Var.a(R.drawable.input_keyboard);
            } else {
                a48Var.a(R.drawable.msg_add);
            }
        }
        boolean z = d58Var.c() || this.V1;
        boolean z2 = !z;
        bm.R3(1.0f, this.P0, z2, false);
        bm.R3(1.0f, this.O0, z2, false);
        bm.R3(1.0f, this.R0, z, false);
        bm.R3(1.0f, this.Q0, z, false);
    }

    public final void N0() {
        h74 h74Var;
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        d58 d58Var = this.p1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!d58Var.c() || d58Var.d) && this.Y1 <= 0) || (h74Var = this.k0) == null) ? 0.0f : view.getScaleY() * (-(h74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.J1 = ofFloat;
        ofFloat.setDuration(350L);
        this.J1.setInterpolator(f73.h);
        this.J1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        if (this.k0 instanceof yvb) {
            d58 d58Var = this.p1;
            if ((d58Var.c() || this.Y1 > 0) && !d58Var.d) {
                z = true;
                View view = this.y0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new elc((byte) 29, this, z)).start();
            }
        }
        z = false;
        View view2 = this.y0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new elc((byte) 29, this, z)).start();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new h28(this, view, (byte) 1)).start();
    }

    public final PointF V() {
        n58 n58Var = this.s0;
        int measuredWidth = n58Var.getMeasuredWidth();
        int measuredHeight = n58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.t1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.x1;
        n58 n58Var = this.s0;
        boolean z2 = true;
        if (!z && !this.z1) {
            int i = 0;
            loop0: while (true) {
                if (i >= n58Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = n58Var.getChildAt(i);
                boolean z3 = childAt instanceof yvb;
                int i2 = this.g1;
                if (z3) {
                    CharSequence text = ((yvb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(i2, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                qm.g(i2).e(document);
                            }
                            xf4.H(i2);
                            if (gib.u(document, xf4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof udb) {
                    TLRPC.Document sticker = ((udb) childAt).getSticker();
                    xf4.H(i2);
                    if (gib.u(sticker, xf4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof oy9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < n58Var.getChildCount(); i3++) {
            View childAt2 = n58Var.getChildAt(i3);
            if (childAt2 instanceof h74) {
                ((h74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        gzb.X(textView, eyb.y8, this.h1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final yd1 Y() {
        iwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new nqb(1.0f, this.b1.c, -1));
        float f = paintingSize.a / 9.0f;
        v48 v48Var = new v48(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = v48Var;
        final byte b = 1;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth(this.s1 - bm.M(32.0f));
        yd1Var.setTypeface(rf8.e(this.g1).j);
        yd1Var.setType(3);
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final yl4 yl4Var = this.N1;
            Objects.requireNonNull(yl4Var);
            yd1Var.setPositionProvider(new us6(yl4Var, (byte) 26));
            final byte b2 = 0;
            yd1Var.setOnEditing(new zmc() { // from class: z48
                @Override // zmc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            yl4Var.l(((Boolean) obj).booleanValue());
                            break;
                        default:
                            yl4Var.d0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            yd1Var.setOnSeek(new zmc() { // from class: z48
                @Override // zmc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            yl4Var.l(((Boolean) obj).booleanValue());
                            break;
                        default:
                            yl4Var.d0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.s0.addView(yd1Var, j3f.c(-2.0f, -2));
        A0(yd1Var, 1);
        W();
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            yd1Var.j(1.0f / lu6Var.c);
            yd1Var.f(-(lu6Var.k + lu6Var.d));
        }
        return yd1Var;
    }

    public final jd6 Z(xc6 xc6Var) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        n58 n58Var = this.s0;
        float measuredWidth = n58Var.getMeasuredWidth() <= 0 ? this.s1 : n58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        jd6 jd6Var = new jd6(getContext(), K0, this.g1, xc6Var, measuredWidth / 360.0f, M);
        if (K0.x == n58Var.getMeasuredWidth() / 2.0f) {
            jd6Var.setStickyX(2);
        }
        if (K0.y == n58Var.getMeasuredHeight() / 2.0f) {
            jd6Var.setStickyY(2);
        }
        nqb nqbVar = this.b1;
        if (nqbVar != null && (i = nqbVar.a) != -47814) {
            jd6Var.setColor(i);
        }
        jd6Var.setDelegate(this);
        jd6Var.setMaxWidth(M);
        n58Var.addView(jd6Var, j3f.c(-2.0f, -2));
        W();
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            jd6Var.j(1.0f / lu6Var.c);
            jd6Var.f(-(lu6Var.k + lu6Var.d));
        }
        return jd6Var;
    }

    @Override // d48, y38
    public final void a() {
        C0(true);
    }

    public final nk6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        n58 n58Var = this.s0;
        float measuredWidth = n58Var.getMeasuredWidth() <= 0 ? this.s1 : n58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        nk6 nk6Var = new nk6(getContext(), K0, this.g1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == n58Var.getMeasuredWidth() / 2.0f) {
            nk6Var.setStickyX(2);
        }
        if (K0.y == n58Var.getMeasuredHeight() / 2.0f) {
            nk6Var.setStickyY(2);
        }
        nqb nqbVar = this.b1;
        if (nqbVar != null && (i = nqbVar.a) != -47814) {
            nk6Var.setColor(i);
        }
        nk6Var.setDelegate(this);
        nk6Var.setMaxWidth(M);
        n58Var.addView(nk6Var, j3f.c(-2.0f, -2));
        W();
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            nk6Var.j(1.0f / lu6Var.c);
            nk6Var.f(-(lu6Var.k + lu6Var.d));
        }
        return nk6Var;
    }

    @Override // nwa, xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A8));
        hashSet.add(Integer.valueOf(eyb.b5));
        hashSet.add(Integer.valueOf(eyb.d5));
        hashSet.add(Integer.valueOf(eyb.l5));
        hashSet.add(Integer.valueOf(eyb.tf));
        hashSet.add(Integer.valueOf(eyb.wf));
        hashSet.add(Integer.valueOf(eyb.zf));
        hashSet.add(Integer.valueOf(eyb.Df));
        hashSet.add(Integer.valueOf(eyb.yf));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.vi));
        hashSet.add(Integer.valueOf(eyb.oi));
        hashSet.add(Integer.valueOf(eyb.ni));
        hashSet.add(Integer.valueOf(eyb.pi));
        hashSet.add(Integer.valueOf(eyb.qi));
        hashSet.add(Integer.valueOf(eyb.vf));
        hashSet.add(Integer.valueOf(eyb.uf));
        hashSet.add(Integer.valueOf(eyb.U6));
    }

    @Override // y38
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final mi8 b0(String str, boolean z) {
        float f;
        iwa iwaVar;
        this.Q1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            cg4.g(e, true);
            f = 1.0f;
        }
        n58 n58Var = this.s0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.s1, n58Var.getMeasuredWidth()) * 0.5d);
            iwaVar = new iwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.t1, n58Var.getMeasuredHeight()) * 0.5d);
            iwaVar = new iwa(f * floor2, floor2);
        }
        iwa iwaVar2 = iwaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = iwaVar2.a;
            iwaVar2.a = iwaVar2.b;
            iwaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        mi8 mi8Var = new mi8(context, V, iwaVar2, str, intValue);
        mi8Var.setDelegate(this);
        n58Var.addView(mi8Var);
        W();
        return mi8Var;
    }

    @Override // y38
    public final void c(int i) {
        h74 h74Var = this.k0;
        if (h74Var instanceof yvb) {
            A0((yvb) h74Var, i);
            rf8 e = rf8.e(this.g1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final vc9 c0(boolean z) {
        String str;
        iwa iwaVar = new iwa(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        n58 n58Var = this.s0;
        if (n58Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < n58Var.getChildCount(); i++) {
                    View childAt = n58Var.getChildAt(i);
                    if (n4f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (n58Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (n58Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, n58Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, n58Var.getMeasuredHeight(), 0.0f);
            }
        }
        vc9 vc9Var = new vc9(getContext(), V);
        vc9Var.t0 = new ekb(vc9Var);
        vc9Var.u0 = new ekb(vc9Var);
        vc9Var.v0 = new sc9(vc9Var);
        vc9Var.w0 = new sc9(vc9Var);
        gn gnVar = new gn(vc9Var);
        vc9Var.y0 = gnVar;
        gn gnVar2 = new gn(vc9Var);
        vc9Var.z0 = gnVar2;
        vc9Var.B0 = 1.0f;
        vc9Var.s0 = iwaVar;
        gnVar2.e(true, 1.0f);
        gnVar.e(true, 1.0f);
        ArrayList arrayList = qy6.d0(glc.t0).h;
        sc9 sc9Var = vc9Var.v0;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                str = ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
                break;
            }
            if (((TLRPC.TL_availableReaction) arrayList.get(i2)).title.equals("Red Heart")) {
                str = ((TLRPC.TL_availableReaction) arrayList.get(i2)).reaction;
                break;
            }
            i2++;
        }
        yd9 b = yd9.b(str);
        vc9Var.x0 = b;
        sc9Var.e(b);
        vc9Var.k();
        vc9Var.setDelegate(this);
        n58Var.addView(vc9Var);
        W();
        if (z) {
            u0(vc9Var);
            w0(vc9Var);
        }
        return vc9Var;
    }

    public final oy9 d0(String str, boolean z) {
        this.Q1 = true;
        this.S1 = true;
        h0();
        n58 n58Var = this.s0;
        int measuredWidth = n58Var.getMeasuredWidth();
        n58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        iwa iwaVar = new iwa(floor, floor);
        oy9 oy9Var = new oy9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (iwaVar.b / 2.0f) + bm.M(72.0f)), iwaVar, str);
        oy9Var.setDelegate(this);
        n58Var.addView(oy9Var);
        W();
        byte b = 0;
        if (z) {
            u0(oy9Var);
            post(new x48(this, oy9Var, b));
        }
        this.S1 = false;
        return oy9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lu6 lu6Var;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (lu6Var = this.g0) != null) {
            canvas.save();
            r1 = this.o0 ? 0 : bm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = lu6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * lu6Var.e)) / lu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * lu6Var.f)) / lu6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final k58 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            f = -(lu6Var.k + lu6Var.d);
            f2 = 0.75f / lu6Var.c;
        } else {
            f = 0.0f;
        }
        j56 j56Var = new j56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        k58 k58Var = new k58(context, j56Var.a, j56Var.c, j56Var.b, new iwa(floor, floor), document, obj);
        boolean D4 = bb7.D4(document);
        ImageReceiver imageReceiver = k58Var.z0;
        if (D4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        k58Var.setDelegate(this);
        this.s0.addView(k58Var);
        W();
        return k58Var;
    }

    public final yvb f0(boolean z) {
        iwa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        yvb yvbVar = new yvb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.b1, this.m0);
        float f = paintingSize.a / 9.0f;
        v48 v48Var = new v48(this, (byte) 0);
        yvbVar.y0 = (int) (0.5f * f);
        yvbVar.z0 = (int) (f * 2.0f);
        yvbVar.A0 = v48Var;
        float f2 = K0.x;
        n58 n58Var = this.s0;
        if (f2 == n58Var.getMeasuredWidth() / 2.0f) {
            yvbVar.setStickyX(2);
        }
        if (K0.y == n58Var.getMeasuredHeight() / 2.0f) {
            yvbVar.setStickyY(2);
        }
        yvbVar.setDelegate(this);
        yvbVar.setMaxWidth(this.s1 - bm.M(32.0f));
        int i = this.g1;
        yvbVar.setTypeface(rf8.e(i).j);
        yvbVar.setType(rf8.e(i).h);
        n58Var.addView(yvbVar, j3f.c(-2.0f, -2));
        W();
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            yvbVar.j(1.0f / lu6Var.c);
            yvbVar.f(-(lu6Var.k + lu6Var.d));
        }
        if (z) {
            u0(yvbVar);
            yvbVar.q();
            x0(yvbVar, false);
            yvbVar.getFocusedView().requestFocus();
            bm.H3(yvbVar.getFocusedView());
            this.l0 = true;
            int i2 = rf8.e(i).g;
            a48 a48Var = this.M0;
            a48Var.d(i2, true);
            a48Var.setOutlineType(rf8.e(i).h);
        }
        return yvbVar;
    }

    public final z7d g0(w7d w7dVar) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        n58 n58Var = this.s0;
        float measuredWidth = n58Var.getMeasuredWidth() <= 0 ? this.s1 : n58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        z7d z7dVar = new z7d(getContext(), K0, this.g1, w7dVar, measuredWidth / 240.0f, M);
        if (K0.x == n58Var.getMeasuredWidth() / 2.0f) {
            z7dVar.setStickyX(2);
        }
        if (K0.y == n58Var.getMeasuredHeight() / 2.0f) {
            z7dVar.setStickyY(2);
        }
        nqb nqbVar = this.b1;
        if (nqbVar != null && (i = nqbVar.a) != -47814) {
            z7dVar.setColor(i);
        }
        z7dVar.setDelegate(this);
        z7dVar.setMaxWidth(M);
        n58Var.addView(z7dVar, j3f.c(-2.0f, -2));
        W();
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            z7dVar.j(1.0f / lu6Var.c);
            z7dVar.f(-(lu6Var.k + lu6Var.d));
        }
        return z7dVar;
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.p0.c(true, false);
    }

    public View getBottomLayout() {
        return this.u0;
    }

    public View getCancelView() {
        return this.b0;
    }

    public float getCropRotation() {
        lu6 lu6Var = this.g0;
        if (lu6Var != null) {
            return lu6Var.d + lu6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.c0;
    }

    public View getEntitiesView() {
        return this.s0;
    }

    public long getLcm() {
        return this.H0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        n58 n58Var = this.s0;
        int childCount = n58Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = n58Var.getChildAt(i);
            if (childAt instanceof udb) {
                TLRPC.Document sticker = ((udb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = sticker.id;
                tL_inputDocument.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                tL_inputDocument.file_reference = bArr;
                if (bArr == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                arrayList.add(tL_inputDocument);
            } else if (childAt instanceof yvb) {
                CharSequence text = ((yvb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.g1, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                tL_inputDocument2.id = document.id;
                                tL_inputDocument2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                tL_inputDocument2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    tL_inputDocument2.file_reference = new byte[0];
                                }
                                arrayList.add(tL_inputDocument2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public float getOffsetTranslationY() {
        return 0.0f;
    }

    public List<View> getPreviewViews() {
        return Arrays.asList(this.p0, this.q0, this.s0, this.r0);
    }

    public View getRenderInputView() {
        return this.q0;
    }

    public pj9 getRenderView() {
        return this.p0;
    }

    public h74 getSelectedEntity() {
        return this.k0;
    }

    public View getSelectionEntitiesView() {
        return this.r0;
    }

    public View getTextDimView() {
        return this.y0;
    }

    public View getTopLayout() {
        return this.t0;
    }

    public View getWeightChooserView() {
        return this.E0;
    }

    @Override // tlb
    public final boolean h(MotionEvent motionEvent) {
        if (this.R1) {
            return false;
        }
        if (this.k0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.p0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            n58 n58Var = this.s0;
            if (i >= n58Var.getChildCount()) {
                return;
            }
            View childAt = n58Var.getChildAt(i);
            if (childAt instanceof oy9) {
                byte b = 1;
                if (this.k0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(f73.h).withEndAction(new x48(this, (oy9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // f74
    public final boolean i(h74 h74Var) {
        return x0(h74Var, true);
    }

    public abstract void i0();

    public final la7 j0() {
        int i = 0;
        while (true) {
            n58 n58Var = this.s0;
            if (i >= n58Var.getChildCount()) {
                return null;
            }
            View childAt = n58Var.getChildAt(i);
            if (childAt instanceof la7) {
                return (la7) childAt;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, gib gibVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        n58 n58Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        la7 la7Var;
        ea7 ea7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        ih2 ih2Var;
        v4b v4bVar;
        ImageReceiver imageReceiver3;
        ImageReceiver imageReceiver4;
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        float scaleX;
        boolean z9;
        boolean z10;
        float radius;
        double d;
        TL_stories.MediaArea mediaArea;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates;
        Spanned spanned;
        boolean z11;
        s58 s58Var = this;
        m58 m58Var = s58Var.p0;
        int i6 = 0;
        n58 n58Var2 = s58Var.s0;
        byte b2 = 1;
        if (z) {
            createBitmap = m58Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, n58Var2.getMeasuredWidth()), Math.max(1, n58Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                s58Var.H0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < n58Var2.getChildCount(); i++) {
                    if (n58Var2.getChildAt(i) instanceof h74) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = n58Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = n58Var2.getChildAt(i7);
                        if (childAt instanceof h74) {
                            h74 h74Var = (h74) childAt;
                            h74Var.getPosition();
                            xoc xocVar = new xoc();
                            if (!(h74Var instanceof yd1)) {
                                if (arrayList != null) {
                                    boolean z12 = h74Var instanceof yvb;
                                    int i8 = s58Var.g1;
                                    if (z12) {
                                        xocVar.a = b2;
                                        yvb yvbVar = (yvb) h74Var;
                                        CharSequence text = yvbVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            n58Var = n58Var2;
                                            bn[] bnVarArr = (bn[]) spanned2.getSpans(i6, text.length(), bn.class);
                                            if (bnVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < bnVarArr.length) {
                                                    bn bnVar = bnVarArr[i9];
                                                    bn[] bnVarArr2 = bnVarArr;
                                                    TLRPC.Document document = bnVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = qm.e(i8, bnVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        qm.g(i8).e(document);
                                                    }
                                                    woc wocVar = new woc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    wocVar.document_id = bnVar.getDocumentId();
                                                    wocVar.document = document;
                                                    wocVar.offset = spanned2.getSpanStart(bnVar);
                                                    wocVar.length = spanned2.getSpanEnd(bnVar) - wocVar.offset;
                                                    xf4.H(i8);
                                                    wocVar.a = xf4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(wocVar.a).exists()) {
                                                            break;
                                                        }
                                                        xf4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        wocVar.a = xf4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean M2 = bb7.M2(wocVar.document, z11);
                                                    if (M2 || o0(wocVar.document)) {
                                                        wocVar.c = (byte) (wocVar.c | (M2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (bb7.D4(wocVar.document)) {
                                                        wocVar.c = (byte) (wocVar.c | 8);
                                                    }
                                                    xocVar.k.add(wocVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        s58Var.H0 = s58Var.H0.multiply(valueOf).divide(s58Var.H0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    bnVarArr = bnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            n58Var = n58Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        xocVar.j = text.toString();
                                        xocVar.b = (byte) yvbVar.getType();
                                        xocVar.l = yvbVar.getSwatch().a;
                                        xocVar.m = yvbVar.getTextSize();
                                        xocVar.n = yvbVar.getTypeface();
                                        xocVar.p = yvbVar.getAlign();
                                    } else {
                                        n58Var = n58Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (h74Var instanceof udb) {
                                            xocVar.a = (byte) 0;
                                            udb udbVar = (udb) h74Var;
                                            iwa baseSize = udbVar.getBaseSize();
                                            xocVar.f = baseSize.a;
                                            xocVar.g = baseSize.b;
                                            xocVar.B = udbVar.getSticker();
                                            xocVar.C = udbVar.getParentObject();
                                            TLRPC.Document sticker = udbVar.getSticker();
                                            xf4.H(glc.t0);
                                            xocVar.j = xf4.L(sticker, null, true, true).getAbsolutePath();
                                            if (bb7.M2(sticker, true) || o0(sticker)) {
                                                boolean M22 = bb7.M2(sticker, true);
                                                xocVar.b = (byte) (xocVar.b | (M22 ? (byte) 1 : (byte) 4));
                                                r21 = (M22 || o0(sticker)) ? udbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    s58Var.H0 = s58Var.H0.multiply(valueOf2).divide(s58Var.H0.gcd(valueOf2));
                                                }
                                            }
                                            if (bb7.D4(sticker)) {
                                                xocVar.l = -1;
                                                xocVar.b = (byte) (xocVar.b | 8);
                                            }
                                            if (udbVar.v0) {
                                                xocVar.b = (byte) (xocVar.b | 2);
                                            }
                                        } else if (h74Var instanceof mi8) {
                                            mi8 mi8Var = (mi8) h74Var;
                                            xocVar.a = (byte) 2;
                                            iwa baseSize2 = mi8Var.getBaseSize();
                                            xocVar.f = baseSize2.a;
                                            xocVar.g = baseSize2.b;
                                            xocVar.j = mi8Var.q(i8);
                                            xocVar.u = mi8Var.J0;
                                            if (mi8Var.v0) {
                                                xocVar.b = (byte) (xocVar.b | 2);
                                            }
                                        } else if (h74Var instanceof nk6) {
                                            nk6 nk6Var = (nk6) h74Var;
                                            fk6 fk6Var = nk6Var.s0;
                                            xocVar.a = (byte) 3;
                                            xocVar.b = (byte) nk6Var.getType();
                                            xocVar.f = fk6Var.getWidth();
                                            xocVar.g = fk6Var.getHeight();
                                            xocVar.j = fk6Var.getText();
                                            xocVar.l = nk6Var.t0 ? nk6Var.getColor() : 0;
                                            xocVar.Q = fk6Var.E;
                                            xocVar.O = nk6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = nk6Var.x0;
                                            xocVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = fk6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                woc wocVar2 = new woc();
                                                wocVar2.document_id = codeEmojiDocument.id;
                                                wocVar2.document = codeEmojiDocument;
                                                xf4.H(i8);
                                                wocVar2.a = xf4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean M23 = bb7.M2(wocVar2.document, true);
                                                if (M23 || o0(wocVar2.document)) {
                                                    wocVar2.c = (byte) (wocVar2.c | (M23 ? (byte) 1 : (byte) 4));
                                                }
                                                xocVar.k.add(wocVar2);
                                            }
                                        } else if (h74Var instanceof z7d) {
                                            z7d z7dVar = (z7d) h74Var;
                                            fk6 fk6Var2 = z7dVar.s0;
                                            xocVar.a = (byte) 8;
                                            xocVar.b = (byte) z7dVar.getType();
                                            xocVar.f = fk6Var2.getWidth();
                                            xocVar.g = fk6Var2.getHeight();
                                            xocVar.j = fk6Var2.getText();
                                            xocVar.l = z7dVar.t0 ? z7dVar.getColor() : 0;
                                            xocVar.Q = fk6Var2.E;
                                            xocVar.P = z7dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = z7dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = fk6Var2.f.getColor();
                                            xocVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = fk6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                woc wocVar3 = new woc();
                                                wocVar3.document_id = codeEmojiDocument2.id;
                                                wocVar3.document = codeEmojiDocument2;
                                                xf4.H(i8);
                                                wocVar3.a = xf4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean M24 = bb7.M2(wocVar3.document, true);
                                                if (M24 || o0(wocVar3.document)) {
                                                    wocVar3.c = (byte) (wocVar3.c | (M24 ? (byte) 1 : (byte) 4));
                                                }
                                                xocVar.k.add(wocVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(xocVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            xocVar.q = view.getWidth();
                                            xocVar.r = view.getHeight();
                                            xocVar.f = (view.getWidth() * scaleX) / n58Var.getMeasuredWidth();
                                            xocVar.g = (view.getHeight() * scaleY) / n58Var.getMeasuredHeight();
                                            xocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / n58Var.getMeasuredWidth();
                                            xocVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / n58Var.getMeasuredHeight();
                                            xocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            xocVar.y = ((view.getWidth() / 2.0f) + x) / n58Var.getMeasuredWidth();
                                            xocVar.z = ((view.getHeight() / 2.0f) + y) / n58Var.getMeasuredHeight();
                                            xocVar.w = xocVar.q / n58Var.getMeasuredWidth();
                                            xocVar.x = xocVar.r / n58Var.getMeasuredHeight();
                                            xocVar.v = scaleX;
                                            if (h74Var instanceof la7) {
                                                z9 = z7;
                                                if (h74Var instanceof udb) {
                                                    float v = ((udb) h74Var).z0.v();
                                                    float f = (xocVar.f / 2.0f) + xocVar.c;
                                                    float f2 = (xocVar.g / 2.0f) + xocVar.d;
                                                    float measuredWidth = n58Var.getMeasuredWidth() / n58Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (xocVar.f * measuredWidth) / v;
                                                        xocVar.g = f3;
                                                        xocVar.r = (int) (xocVar.q / v);
                                                        xocVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (xocVar.g / measuredWidth) * v;
                                                        xocVar.f = f4;
                                                        xocVar.q = (int) (xocVar.r * v);
                                                        xocVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = xocVar.N;
                                                    if (mediaArea3 != null && (((z10 = h74Var instanceof nk6)) || (h74Var instanceof z7d) || (h74Var instanceof jd6) || (h74Var instanceof vc9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = xocVar.c;
                                                        float f6 = xocVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((xocVar.g / 2.0f) + xocVar.d) * 100.0f;
                                                        if (z10) {
                                                            fk6 fk6Var3 = ((nk6) h74Var).s0;
                                                            mediaAreaCoordinates2.w = qs9.e((fk6Var3.J << 1) * scaleX, n58Var.getMeasuredWidth(), f6, 100.0f);
                                                            xocVar.N.coordinates.h = qs9.e((fk6Var3.K << 1) * scaleY, n58Var.getMeasuredHeight(), xocVar.g, 100.0f);
                                                        } else if (h74Var instanceof z7d) {
                                                            fk6 fk6Var4 = ((z7d) h74Var).s0;
                                                            mediaAreaCoordinates2.w = qs9.e((fk6Var4.J << 1) * scaleX, n58Var.getMeasuredWidth(), f6, 100.0f);
                                                            xocVar.N.coordinates.h = qs9.e((fk6Var4.K << 1) * scaleY, n58Var.getMeasuredHeight(), xocVar.g, 100.0f);
                                                        } else if (h74Var instanceof jd6) {
                                                            yc6 yc6Var = ((jd6) h74Var).s0;
                                                            mediaAreaCoordinates2.w = qs9.e((yc6Var.f << 1) * scaleX, n58Var.getMeasuredWidth(), f6, 100.0f);
                                                            xocVar.N.coordinates.h = qs9.e((yc6Var.h << 1) * scaleY, n58Var.getMeasuredHeight(), xocVar.g, 100.0f);
                                                        } else if (h74Var instanceof vc9) {
                                                            vc9 vc9Var = (vc9) h74Var;
                                                            float padding = ((vc9Var.getPadding() << 1) * scaleX) / n58Var.getMeasuredWidth();
                                                            float padding2 = ((vc9Var.getPadding() << 1) * scaleX) / n58Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = xocVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (xocVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (xocVar.g - padding2) * 100.0f;
                                                        }
                                                        xocVar.N.coordinates.rotation = ((-xocVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((nk6) h74Var).s0.getRadius();
                                                        } else if (h74Var instanceof z7d) {
                                                            radius = ((z7d) h74Var).s0.getRadius();
                                                        } else if (h74Var instanceof jd6) {
                                                            radius = ((jd6) h74Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                la7 la7Var2 = (la7) h74Var;
                                                fa7 fa7Var = la7Var2.t0;
                                                ea7 ea7Var2 = la7Var2.s0;
                                                RectF rectF = bm.P;
                                                z9 = z7;
                                                double r = la7Var2.r(rectF);
                                                rectF.offset(ea7Var2.getX(), ea7Var2.getY());
                                                rectF.offset(fa7Var.getX(), fa7Var.getY());
                                                xocVar.N.coordinates.x = (((rectF.centerX() * scaleX) + qs9.w(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / n58Var.getMeasuredWidth()) * 100.0f;
                                                xocVar.N.coordinates.y = (((rectF.centerY() * scaleY) + qs9.w(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / n58Var.getMeasuredHeight()) * 100.0f;
                                                xocVar.N.coordinates.w = ((rectF.width() * scaleX) / n58Var.getMeasuredWidth()) * 100.0f;
                                                xocVar.N.coordinates.h = ((rectF.height() * scaleY) / n58Var.getMeasuredHeight()) * 100.0f;
                                                xocVar.N.coordinates.rotation = ((-xocVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = xocVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (h74Var instanceof jd6) {
                                                jd6 jd6Var = (jd6) h74Var;
                                                yc6 yc6Var2 = jd6Var.s0;
                                                xocVar.a = (byte) 7;
                                                if (yc6Var2.e()) {
                                                    xocVar.b = (byte) yc6Var2.getPreviewType();
                                                } else {
                                                    xocVar.b = (byte) jd6Var.getType();
                                                }
                                                xocVar.f = yc6Var2.getWidth();
                                                xocVar.g = yc6Var2.getHeight();
                                                xocVar.l = jd6Var.v0 ? jd6Var.getColor() : 0;
                                                xocVar.Q = yc6Var2.e;
                                                xocVar.a0 = jd6Var.w0;
                                                boolean z13 = yc6Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = yc6Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        st5.z().L(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    xc6 xc6Var = xocVar.a0;
                                                    xc6Var.a |= 4;
                                                    xc6Var.i = yc6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                xocVar.N = tL_mediaAreaUrl;
                                                xc6 xc6Var2 = jd6Var.w0;
                                                if (xc6Var2 != null) {
                                                    TLRPC.WebPage webPage = xc6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? jd6Var.w0.c : jd6Var.w0.d.url;
                                                    xocVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (h74Var instanceof vc9) {
                                                    vc9 vc9Var2 = (vc9) h74Var;
                                                    xocVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    xocVar.N = tL_mediaAreaSuggestedReaction;
                                                    yd9 currentReaction = vc9Var2.getCurrentReaction();
                                                    if (currentReaction.f != null) {
                                                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                                                        tL_reactionEmoji.emoticon = currentReaction.f;
                                                        tL_reactionCustomEmoji = tL_reactionEmoji;
                                                    } else {
                                                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                                                        tL_reactionCustomEmoji2.document_id = currentReaction.g;
                                                        tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                                                    }
                                                    tL_mediaAreaSuggestedReaction.reaction = tL_reactionCustomEmoji;
                                                    xocVar.N.dark = vc9Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = xocVar.N;
                                                    mediaArea4.flipped = vc9Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (h74Var instanceof oy9) {
                                                    oy9 oy9Var = (oy9) h74Var;
                                                    iwa baseSize3 = oy9Var.getBaseSize();
                                                    xocVar.f = baseSize3.a;
                                                    xocVar.g = baseSize3.b;
                                                    xocVar.a = (byte) 5;
                                                    if (gibVar != null) {
                                                        xocVar.j = gibVar.o0.getAbsolutePath();
                                                        xocVar.R = gibVar.r0;
                                                        long j = gibVar.q0;
                                                        xocVar.U = j;
                                                        float f7 = j;
                                                        xocVar.S = (long) (gibVar.s0 * f7);
                                                        xocVar.T = (long) (gibVar.t0 * f7);
                                                    }
                                                    xocVar.b = (byte) 4;
                                                    if (oy9Var.t0) {
                                                        xocVar.b = (byte) 6;
                                                    }
                                                } else if (h74Var instanceof la7) {
                                                    la7 la7Var3 = (la7) h74Var;
                                                    ea7 ea7Var3 = la7Var3.s0;
                                                    ArrayList arrayList3 = la7Var3.u0;
                                                    fa7 fa7Var2 = la7Var3.t0;
                                                    xocVar.a = (byte) 6;
                                                    int width = la7Var3.getWidth();
                                                    xocVar.q = width;
                                                    xocVar.f = width;
                                                    int height = la7Var3.getHeight();
                                                    xocVar.r = height;
                                                    xocVar.g = height;
                                                    bb7 bb7Var = arrayList3.size() > 0 ? (bb7) arrayList3.get(0) : null;
                                                    if (bb7Var != null && (message = bb7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            xocVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= fa7Var2.getChildCount()) {
                                                                    ih2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = fa7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof ih2) {
                                                                    ih2Var = (ih2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (ih2Var == null || (v4bVar = ih2Var.E0) == null || (imageReceiver3 = v4bVar.d) == null) {
                                                                la7Var = la7Var3;
                                                                ea7Var = ea7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (gibVar != null) {
                                                                        Matrix matrix = gibVar.n0;
                                                                        if (gibVar.K) {
                                                                            matrix.reset();
                                                                            if (fa7Var2.getChildCount() == 1) {
                                                                                view3 = fa7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof yd2 ? ((yd2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, gibVar.k0), imageReceiver2.O0 / Math.max(1, gibVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((gibVar.k0 * max) / 2.0f), imageReceiver2.s() - ((gibVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(ea7Var.getX(), ea7Var.getY());
                                                                                matrix.postTranslate(fa7Var2.getX(), fa7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(la7Var.getScaleX(), la7Var.getScaleY(), la7Var.getPivotX(), la7Var.getPivotY());
                                                                                matrix.postRotate(la7Var.getRotation(), la7Var.getPivotX(), la7Var.getPivotY());
                                                                                matrix.postTranslate(la7Var.getX(), la7Var.getY());
                                                                                matrix.postScale(1.0f / n58Var.getWidth(), 1.0f / n58Var.getHeight());
                                                                                matrix.postScale(gibVar.i0, gibVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(xocVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                xocVar.q = view.getWidth();
                                                                xocVar.r = view.getHeight();
                                                                xocVar.f = (view.getWidth() * scaleX) / n58Var.getMeasuredWidth();
                                                                xocVar.g = (view.getHeight() * scaleY2) / n58Var.getMeasuredHeight();
                                                                xocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / n58Var.getMeasuredWidth();
                                                                xocVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / n58Var.getMeasuredHeight();
                                                                xocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                xocVar.y = ((view.getWidth() / 2.0f) + x2) / n58Var.getMeasuredWidth();
                                                                xocVar.z = ((view.getHeight() / 2.0f) + y2) / n58Var.getMeasuredHeight();
                                                                xocVar.w = xocVar.q / n58Var.getMeasuredWidth();
                                                                xocVar.x = xocVar.r / n58Var.getMeasuredHeight();
                                                                xocVar.v = scaleX;
                                                                if (h74Var instanceof la7) {
                                                                }
                                                                mediaArea = xocVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = bm.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + ih2Var.getX() + fa7Var2.getX() + ih2Var.z0;
                                                                    float s = imageReceiver3.s() + ih2Var.getY() + fa7Var2.getY() + ih2Var.A0;
                                                                    xoc xocVar2 = new xoc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    xocVar2.a = (byte) 0;
                                                                    xocVar2.f = M;
                                                                    xocVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    xocVar2.B = document2;
                                                                    xocVar2.C = starGift;
                                                                    xf4.H(glc.t0);
                                                                    xocVar2.j = xf4.M(document2, true).getAbsolutePath();
                                                                    if (bb7.M2(document2, true) || o0(document2)) {
                                                                        boolean M25 = bb7.M2(document2, true);
                                                                        xocVar2.b = (byte) (xocVar2.b | (M25 ? (byte) 1 : (byte) 4));
                                                                        eb9 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (M25 || o0(document2))) {
                                                                            r21 = y3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            s58Var.H0 = s58Var.H0.multiply(valueOf3).divide(s58Var.H0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    xocVar2.q = i15;
                                                                    xocVar2.r = i15;
                                                                    xocVar2.f = (M * scaleX2) / n58Var.getMeasuredWidth();
                                                                    xocVar2.g = (M * scaleY3) / n58Var.getMeasuredHeight();
                                                                    xocVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    xocVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float w = qs9.w(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    la7Var = la7Var3;
                                                                    ea7Var = ea7Var3;
                                                                    view = childAt;
                                                                    double d2 = w;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double w2 = qs9.w(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    xocVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * w2)) + xocVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * w2) + (Math.sin(rotation) * d2) + xocVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + xocVar2.c;
                                                                    xocVar2.c = f9;
                                                                    xocVar2.d = (f8 * scaleY3) + cos;
                                                                    xocVar2.c = f9 / n58Var.getMeasuredWidth();
                                                                    xocVar2.d /= n58Var.getMeasuredHeight();
                                                                    xocVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    xocVar2.v = scaleX2;
                                                                    arrayList.add(xocVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    la7Var = la7Var3;
                                                                    ea7Var = ea7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(xocVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                xocVar.q = view.getWidth();
                                                                xocVar.r = view.getHeight();
                                                                xocVar.f = (view.getWidth() * scaleX) / n58Var.getMeasuredWidth();
                                                                xocVar.g = (view.getHeight() * scaleY22) / n58Var.getMeasuredHeight();
                                                                xocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / n58Var.getMeasuredWidth();
                                                                xocVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / n58Var.getMeasuredHeight();
                                                                xocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                xocVar.y = ((view.getWidth() / 2.0f) + x22) / n58Var.getMeasuredWidth();
                                                                xocVar.z = ((view.getHeight() / 2.0f) + y22) / n58Var.getMeasuredHeight();
                                                                xocVar.w = xocVar.q / n58Var.getMeasuredWidth();
                                                                xocVar.x = xocVar.r / n58Var.getMeasuredHeight();
                                                                xocVar.v = scaleX;
                                                                if (h74Var instanceof la7) {
                                                                }
                                                                mediaArea = xocVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    la7Var = la7Var3;
                                                    ea7Var = ea7Var3;
                                                    view = childAt;
                                                    if (bb7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        xocVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) xocVar.N).channel = mj7.s1(i8).h1(-gib.p(bb7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) xocVar.N;
                                                        Boolean C = gib.C(bb7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? bb7Var.k.fwd_from.channel_post : bb7Var.f1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        xocVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(xocVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    xocVar.q = view.getWidth();
                                                    xocVar.r = view.getHeight();
                                                    xocVar.f = (view.getWidth() * scaleX) / n58Var.getMeasuredWidth();
                                                    xocVar.g = (view.getHeight() * scaleY222) / n58Var.getMeasuredHeight();
                                                    xocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / n58Var.getMeasuredWidth();
                                                    xocVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / n58Var.getMeasuredHeight();
                                                    xocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    xocVar.y = ((view.getWidth() / 2.0f) + x222) / n58Var.getMeasuredWidth();
                                                    xocVar.z = ((view.getHeight() / 2.0f) + y222) / n58Var.getMeasuredHeight();
                                                    xocVar.w = xocVar.q / n58Var.getMeasuredWidth();
                                                    xocVar.x = xocVar.r / n58Var.getMeasuredHeight();
                                                    xocVar.v = scaleX;
                                                    if (h74Var instanceof la7) {
                                                    }
                                                    mediaArea = xocVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(xocVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                xocVar.q = view.getWidth();
                                                xocVar.r = view.getHeight();
                                                xocVar.f = (view.getWidth() * scaleX) / n58Var.getMeasuredWidth();
                                                xocVar.g = (view.getHeight() * scaleY2222) / n58Var.getMeasuredHeight();
                                                xocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / n58Var.getMeasuredWidth();
                                                xocVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / n58Var.getMeasuredHeight();
                                                xocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                xocVar.y = ((view.getWidth() / 2.0f) + x2222) / n58Var.getMeasuredWidth();
                                                xocVar.z = ((view.getHeight() / 2.0f) + y2222) / n58Var.getMeasuredHeight();
                                                xocVar.w = xocVar.q / n58Var.getMeasuredWidth();
                                                xocVar.x = xocVar.r / n58Var.getMeasuredHeight();
                                                xocVar.v = scaleX;
                                                if (h74Var instanceof la7) {
                                                }
                                                mediaArea = xocVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            s58Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            n58Var2 = n58Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(xocVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    xocVar.q = view.getWidth();
                                    xocVar.r = view.getHeight();
                                    xocVar.f = (view.getWidth() * scaleX) / n58Var.getMeasuredWidth();
                                    xocVar.g = (view.getHeight() * scaleY22222) / n58Var.getMeasuredHeight();
                                    xocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / n58Var.getMeasuredWidth();
                                    xocVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / n58Var.getMeasuredHeight();
                                    xocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    xocVar.y = ((view.getWidth() / 2.0f) + x22222) / n58Var.getMeasuredWidth();
                                    xocVar.z = ((view.getHeight() / 2.0f) + y22222) / n58Var.getMeasuredHeight();
                                    xocVar.w = xocVar.q / n58Var.getMeasuredWidth();
                                    xocVar.x = xocVar.r / n58Var.getMeasuredHeight();
                                    xocVar.v = scaleX;
                                    if (h74Var instanceof la7) {
                                    }
                                    mediaArea = xocVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    n58Var = n58Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && xocVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / n58Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(xocVar.c * n58Var.getMeasuredWidth(), xocVar.d * n58Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((xocVar.f / 2.0f) / view.getScaleX()) * n58Var.getMeasuredWidth(), ((xocVar.g / 2.0f) / view.getScaleY()) * n58Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof yvb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof la7) {
                                                    la7 la7Var4 = (la7) view2;
                                                    fa7 fa7Var3 = la7Var4.t0;
                                                    boolean z14 = true;
                                                    la7Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < fa7Var3.getChildCount()) {
                                                        View childAt3 = fa7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof yd2) {
                                                            ((yd2) childAt3).bd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    la7Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < fa7Var3.getChildCount()) {
                                                        View childAt4 = fa7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof yd2) {
                                                            ((yd2) childAt4).bd = z15;
                                                        }
                                                        i18++;
                                                        z15 = false;
                                                    }
                                                } else {
                                                    view2.draw(canvas3);
                                                }
                                            } else {
                                                int scaleX3 = (int) (view2.getScaleX() * view2.getWidth());
                                                int scaleY4 = (int) (view2.getScaleY() * view2.getHeight());
                                                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                                Bitmap a = zd1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    cg4.f(e);
                                                }
                                                a.recycle();
                                            }
                                            canvas3.restore();
                                        }
                                        i16++;
                                        canvas2 = canvas;
                                        view = view2;
                                    }
                                    if (imageReceiver != null) {
                                        b = 1;
                                        i3 = 0;
                                        imageReceiver.v0(true, false);
                                        i7 = i5 + 1;
                                        s58Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        n58Var2 = n58Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                s58Var = this;
                                b2 = b;
                                i6 = i3;
                                n58Var2 = n58Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((yd1) h74Var).y(n58Var2.getMeasuredWidth(), n58Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        n58Var = n58Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        s58Var = this;
                        b2 = b;
                        i6 = i3;
                        n58Var2 = n58Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = m58Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        s58Var.H0 = BigInteger.ONE;
        i2 = 0;
        while (i < n58Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.e0.a() || this.Q1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.V1) {
            D0(0);
        }
        if (z) {
            p54 p54Var = this.U1;
            if (p54Var == null || p54Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.U1.getMeasuredHeight());
            ofFloat.addUpdateListener(new n48(this, b));
            this.X1 = true;
            ofFloat.addListener(new g58(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        p54 p54Var;
        if (!this.V1 && (p54Var = this.U1) != null && p54Var.getVisibility() != 8) {
            this.U1.setVisibility(8);
        }
        int i = this.Y1;
        this.Y1 = 0;
        if (i != 0) {
            this.p1.a();
        }
    }

    @Override // f74
    public final boolean o() {
        return !(this.k0 instanceof la7);
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.f(null);
            ud1 ud1Var = td1Var.c;
            if (ud1Var != null) {
                ud1Var.e();
                td1Var.c = null;
            }
            td1Var.a.l(false);
        }
        this.N1.l(false);
        kd9 kd9Var = this.A1;
        if (kd9Var != null) {
            bm.E2(kd9Var);
            this.A1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        od1 od1Var;
        this.h0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = bm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.d0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.i0.a;
        h74 h74Var = this.k0;
        if (h74Var != null) {
            h74Var.m();
        }
        measureChild(this.u0, i, i2);
        measureChild(this.E0, i, i2);
        measureChild(this.w0, i, i2);
        td1 td1Var = this.L1;
        if (td1Var != null && (od1Var = td1Var.e) != null) {
            od1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.v0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.Y1 - this.n1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        FrameLayout frameLayout = this.t0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), bm.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.h0 = false;
        if (bm.M(20.0f) >= 0 && !this.V1 && !this.X1) {
            this.h0 = true;
            n0();
            this.h0 = false;
        }
        if (bm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // f74
    public final boolean p() {
        return !this.l0;
    }

    public final void p0(rf8 rf8Var, Integer num) {
        rf8Var.h(num.intValue(), true);
        rf8Var.g();
        setNewColor(num.intValue());
        this.X0.setSelectedColorIndex(rf8Var.d());
        this.u1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.D1) {
            if (this.A1.getReactionsWindow() == null || this.A1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.A1.b();
            return true;
        }
        if (this.c1) {
            C0(false);
            return true;
        }
        if (this.V1) {
            m0(true);
            return true;
        }
        if (!this.l0) {
            return false;
        }
        if (!this.n0) {
            x0(null, true);
            return true;
        }
        this.n0 = false;
        this.p1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }

    @Override // d48
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        v58 v58Var = this.E0;
        if (z || (e21Var instanceof a21)) {
            v58Var.b(0.4f, 1.75f);
        } else {
            v58Var.b(0.05f, 1.0f);
        }
        v58Var.setDrawCenter(!(e21Var instanceof d21));
        m58 m58Var = this.p0;
        if (m58Var.getCurrentBrush() instanceof d21) {
            this.D0 = true;
        }
        m58Var.setBrush(e21Var);
        nqb nqbVar = this.b1;
        int i = nqbVar.a;
        nqbVar.a = rf8.e(this.g1).c();
        nqbVar.c = this.F0.get();
        y0(nqbVar, Integer.valueOf(i), false);
        this.q0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(cn0 cn0Var) {
        this.F1 = cn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.R1 != z) {
            this.R1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            n58 n58Var = this.s0;
            if (i >= n58Var.getChildCount()) {
                return;
            }
            View childAt = n58Var.getChildAt(i);
            if (childAt instanceof udb) {
                ImageReceiver imageReceiver = ((udb) childAt).z0;
                eb9 y = imageReceiver.y();
                imageReceiver.m();
                if (y != null) {
                    y.J(Math.round(((j % y.n()) / y.n()) * y.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.z1) {
            this.z1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.m1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.l1 = runnable;
    }

    @Override // y38
    public final void t() {
        if (!this.W1 && !this.V1) {
            this.Q1 = true;
            f0(true);
            return;
        }
        if (this.V1) {
            h74 h74Var = this.k0;
            if (h74Var instanceof yvb) {
                this.p1.e = true;
                bm.H3(((yvb) h74Var).getEditText());
            }
        }
        D0(!this.V1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new ln6((Object) this, (byte) 13), 350L);
        h58 h58Var = new h58(this, getContext(), this.h1, i);
        this.P1 = h58Var;
        wlb wlbVar = this.n1;
        Objects.requireNonNull(wlbVar);
        h58Var.s1 = new hy4((Object) wlbVar, (byte) 28);
        boolean[] zArr = {true};
        h58Var.setOnDismissListener(new t46(this, zArr, i, (byte) 1));
        h58Var.u1 = new w48(this);
        h58Var.E0(new r(this, zArr, h58Var, (byte) 2));
        h58Var.show();
        s0(true);
    }

    @Override // f74
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.p0.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null) {
            return;
        }
        float x = (f - view2.getX()) - view.getLeft();
        float y = (f2 - view2.getY()) - view.getTop();
        float pivotX = ((x - view2.getPivotX()) / view2.getScaleX()) + view2.getPivotX();
        float pivotY = ((y - view2.getPivotY()) / view2.getScaleY()) + view2.getPivotY();
        fArr[0] = pivotX;
        fArr[1] = pivotY;
    }

    public final void u0(h74 h74Var) {
        this.e0.b(h74Var.getUUID(), new u48(this, h74Var, (byte) 0));
    }

    @Override // nwa, xxb
    public final void updateColors() {
        this.f1.setColor(-15132391);
    }

    @Override // f74
    public final int[] v(h74 h74Var) {
        int i = (int) h74Var.getPosition().x;
        int[] iArr = this.T1;
        iArr[0] = i;
        iArr[1] = (int) h74Var.getPosition().y;
        return iArr;
    }

    public final void v0(h74 h74Var) {
        h74 h74Var2 = this.k0;
        if (h74Var == h74Var2 && h74Var2 != null) {
            h74Var2.l(h74Var2.o0, false);
            x0(null, true);
            if (h74Var instanceof yvb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(h74Var);
        W();
        if (h74Var != null) {
            UUID uuid = h74Var.getUUID();
            ijc ijcVar = this.e0;
            ijcVar.b.remove(uuid);
            ijcVar.c.remove(uuid);
            bm.f3(new fub(ijcVar, (byte) 25));
        }
        v58 v58Var = this.E0;
        w64 w64Var = this.F0;
        v58Var.setValueOverride(w64Var);
        v58Var.setShowPreview(true);
        float f = w64Var.get();
        nqb nqbVar = this.b1;
        nqbVar.c = f;
        y0(nqbVar, null, false);
        if (this.S1 || !(h74Var instanceof oy9)) {
            return;
        }
        xlb xlbVar = ((blb) this).f2;
        mlb mlbVar = xlbVar.Y0;
        if (mlbVar != null) {
            mlbVar.s(null, null, true);
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            blbVar.h0();
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null) {
            nlbVar.setHasRoundVideo(false);
        }
        gib gibVar = xlbVar.L1;
        if (gibVar != null) {
            File file = gibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                gibVar = xlbVar.L1;
                gibVar.o0 = null;
            }
            if (gibVar.p0 != null) {
                try {
                    new File(xlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                xlbVar.L1.p0 = null;
            }
        }
    }

    @Override // d48
    public final rf8 w() {
        return rf8.e(this.g1);
    }

    public final void w0(h74 h74Var) {
        x0(h74Var, true);
    }

    public final boolean x0(h74 h74Var, boolean z) {
        boolean z2;
        u2c u2cVar;
        u2c u2cVar2;
        kd9 kd9Var;
        int i;
        boolean z3 = h74Var instanceof yvb;
        byte b = 2;
        if (z3 && ((i = this.A0) != -1 ? i != 2 : this.z0 != 2)) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.c1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            yvb yvbVar = (yvb) h74Var;
            int gravity = yvbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            a48 a48Var = this.M0;
            a48Var.setAlignment(i2);
            k48 typeface = yvbVar.getTypeface();
            if (typeface != null) {
                a48Var.setTypeface(typeface.a);
            }
            a48Var.e(yvbVar.getType(), true);
            this.v0.invalidate();
        }
        h74 h74Var2 = this.k0;
        if (h74Var2 == null) {
            z2 = false;
        } else {
            if (h74Var2 == h74Var) {
                if (!h74Var.f0) {
                    if (h74Var instanceof nk6) {
                        nk6 nk6Var = (nk6) h74Var;
                        nk6Var.setType((nk6Var.getType() + 1) % nk6Var.getTypesCount());
                        return true;
                    }
                    if (h74Var instanceof z7d) {
                        z7d z7dVar = (z7d) h74Var;
                        z7dVar.setType((z7dVar.getType() + 1) % z7dVar.getTypesCount());
                        return true;
                    }
                    if (h74Var instanceof jd6) {
                        jd6 jd6Var = (jd6) h74Var;
                        yc6 yc6Var = jd6Var.s0;
                        if (yc6Var.e()) {
                            yc6Var.setPreviewType(yc6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        jd6Var.setType(jd6Var.getNextType());
                        return true;
                    }
                    if (!this.l0) {
                        if (h74Var instanceof yvb) {
                            this.n0 = true;
                            i0();
                            return true;
                        }
                        if (!(h74Var instanceof vc9)) {
                            G0(h74Var2);
                            return true;
                        }
                        vc9 vc9Var = (vc9) h74Var;
                        if (this.D1 && this.B1 == h74Var) {
                            vc9Var.q(true);
                            return true;
                        }
                        vc9 vc9Var2 = this.B1;
                        if (vc9Var2 != null && vc9Var2 != vc9Var && (kd9Var = this.A1) != null) {
                            kd9Var.animate().alpha(0.0f).setListener(new e58(kd9Var, r2));
                            this.A1 = null;
                            this.D1 = false;
                            this.C1 = 0.0f;
                        }
                        if (this.A1 == null) {
                            kd9 kd9Var2 = new kd9(2, this.g1, new yv0(new s83(), b), getContext(), LaunchActivity.Q());
                            this.A1 = kd9Var2;
                            gn0 gn0Var = new gn0(this.F1, kd9Var2, 0, false);
                            this.A1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                            this.n1.addView(this.A1, j3f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(hp2.o(-16777216, sv7.E1));
                            this.A1.setDelegate(new f58(this, gn0Var, paint));
                            this.A1.m(null, null, true);
                        }
                        this.A1.setFragment(LaunchActivity.Q());
                        this.B1 = vc9Var;
                        I0(true);
                        return true;
                    }
                    if (h74Var2 instanceof yvb) {
                        bm.H3(((yvb) h74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            h74Var2.l(h74Var2.o0, false);
            h74 h74Var3 = this.k0;
            if (h74Var3 instanceof yvb) {
                ((yvb) h74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.w1(((yvb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((h74Var3 instanceof oy9) && (u2cVar2 = ((blb) this).f2.a1) != null) {
                u2cVar2.l(false);
            }
            z2 = true;
        }
        h74 h74Var4 = this.k0;
        this.k0 = h74Var;
        if ((h74Var4 instanceof yvb) && TextUtils.isEmpty(((yvb) h74Var4).getText()) && !(h74Var4 instanceof yd1)) {
            v0(h74Var4);
        }
        h74 h74Var5 = this.k0;
        if (h74Var4 != h74Var5 && (h74Var5 instanceof oy9) && (u2cVar = ((blb) this).f2.a1) != null) {
            u2cVar.l(true);
        }
        h74 h74Var6 = this.k0;
        w64 w64Var = this.F0;
        nqb nqbVar = this.b1;
        v58 v58Var = this.E0;
        if (h74Var6 != null) {
            b58 b58Var = this.r0;
            h74Var6.o0 = b58Var;
            h74Var6.l(b58Var, true);
            h74 h74Var7 = this.k0;
            if (h74Var7 instanceof yvb) {
                yvb yvbVar2 = (yvb) h74Var7;
                yvbVar2.getSwatch().c = nqbVar.c;
                yvbVar2.B0 = false;
                z0(yvbVar2.getSwatch());
                float f = (int) (this.i0.a / 9.0f);
                setTextWeightRange(yvbVar2);
                v58Var.setValueOverride(new x46(yvbVar2, f, z4 ? (byte) 1 : (byte) 0));
                v58Var.setShowPreview(false);
            } else {
                v58Var.setValueOverride(w64Var);
                v58Var.setShowPreview(true);
                nqbVar.c = w64Var.get();
                y0(nqbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.C0;
            if (valueAnimator2 != null && this.A0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.c1) {
                C0(false);
            }
            L0(0);
            v58Var.setValueOverride(w64Var);
            v58Var.setShowPreview(true);
            nqbVar.c = w64Var.get();
            y0(nqbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(nqb nqbVar, Integer num, boolean z) {
        nqb nqbVar2 = this.b1;
        if (nqbVar2 != nqbVar) {
            nqbVar2.a = nqbVar.a;
            nqbVar2.b = nqbVar.b;
            nqbVar2.c = nqbVar.c;
            int i = this.g1;
            rf8.e(i).h(nqbVar.a, true);
            rf8.e(i).j(nqbVar.c);
        }
        int i2 = nqbVar.a;
        m58 m58Var = this.p0;
        m58Var.setColor(i2);
        m58Var.setBrushSize(nqbVar.c);
        int i3 = nqbVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            o58 o58Var = this.u0;
            if (o58Var != null) {
                o58Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new f64(this, num, i3, b));
            duration.start();
        }
        h74 h74Var = this.k0;
        if (h74Var instanceof yvb) {
            if (this.K1) {
                return;
            }
            ((yvb) h74Var).setSwatch(new nqb(nqbVar.b, nqbVar.c, nqbVar.a));
            return;
        }
        if (z) {
            if (h74Var instanceof nk6) {
                ((nk6) h74Var).setColor(nqbVar.a);
                ((nk6) this.k0).setType(3);
            } else if (h74Var instanceof z7d) {
                ((z7d) h74Var).setColor(nqbVar.a);
                ((z7d) this.k0).setType(3);
            } else if (h74Var instanceof jd6) {
                ((jd6) h74Var).setColor(nqbVar.a);
                ((jd6) this.k0).setType(0);
            }
        }
    }

    @Override // d48
    public final void z() {
        H0(new v48(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(nqb nqbVar) {
        y0(nqbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
