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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class l18 extends wra implements wz7, n54, sz7, ura, qgb {
    public boolean A0;
    public Runnable A1;
    public int B0;
    public Runnable B1;
    public boolean C0;
    public final tgb C1;
    public final boolean D0;
    public AnimatorSet D1;
    public final f18 E0;
    public final w08 E1;
    public final sb F0;
    public cdb F1;
    public final u08 G0;
    public ArrayList G1;
    public final g18 H0;
    public int H1;
    public final FrameLayout I0;
    public int I1;
    public final h18 J0;
    public vn2 J1;
    public final u08 K0;
    public final boolean K1;
    public final FrameLayout L0;
    public final File L1;
    public f7 M0;
    public final boolean M1;
    public final View N0;
    public final boolean N1;
    public int O0;
    public boolean O1;
    public int P0;
    public y89 P1;
    public float Q0;
    public j89 Q1;
    public ValueAnimator R0;
    public float R1;
    public boolean S0;
    public boolean S1;
    public final o18 T0;
    public boolean T1;
    public final mi4 U0;
    public em0 U1;
    public final int V0;
    public final y00 V1;
    public BigInteger W0;
    public final jgb W1;
    public TextView X0;
    public boolean X1;
    public TextView Y0;
    public ObjectAnimator Y1;
    public TextView Z0;
    public boolean Z1;
    public final xz7 a1;
    public final tc1 a2;
    public final uz7 b1;
    public final cdb b2;
    public final f08 c1;
    public final uh4 c2;
    public final ImageView d1;
    public final float[] d2;
    public final TextView e1;
    public a18 e2;
    public final TextView f1;
    public boolean f2;
    public final TextView g1;
    public boolean g2;
    public final Paint h1;
    public boolean h2;
    public final Paint i1;
    public final int[] i2;
    public float j1;
    public x34 j2;
    public boolean k1;
    public boolean k2;
    public tua l1;
    public boolean l2;
    public final v08 m1;
    public boolean m2;
    public final Paint n1;
    public int n2;
    public final Paint o1;
    public boolean o2;
    public final Paint p1;
    public int p2;
    public final kz7 q0;
    public final klb q1;
    public int q2;
    public final pz7 r0;
    public boolean r1;
    public int r2;
    public final Bitmap s0;
    public tua s1;
    public boolean s2;
    public final eec t0;
    public float t1;
    public final bq3 u0;
    public final Paint u1;
    public final kr6 v0;
    public final int v1;
    public boolean w0;
    public final vn5 w1;
    public pra x0;
    public m8 x1;
    public boolean y0;
    public k18 y1;
    public p54 z0;
    public Rect z1;

    public l18(Context context, boolean z, File file, boolean z2, boolean z3, tgb tgbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, cdb cdbVar, int i3, int i4, kr6 kr6Var, em0 em0Var, d73 d73Var, y00 y00Var, jgb jgbVar) {
        super(context, activity);
        bq3 bq3Var;
        em0 em0Var2;
        int i5;
        this.O0 = 0;
        this.P0 = -1;
        final yfb yfbVar = (yfb) this;
        mi4 mi4Var = new mi4((Object) yfbVar, (byte) 21);
        this.U0 = mi4Var;
        Paint paint = new Paint(1);
        this.h1 = paint;
        Paint paint2 = new Paint(1);
        this.i1 = paint2;
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.p1 = paint3;
        klb klbVar = new klb(1.0f, 0.016773745f, -1);
        this.q1 = klbVar;
        this.u1 = new Paint(1);
        uh4 uh4Var = new uh4((Object) yfbVar, (byte) 24);
        this.c2 = uh4Var;
        this.d2 = new float[2];
        this.g2 = false;
        this.i2 = new int[2];
        new g87(yfbVar, (byte) 5);
        setDelegate(this);
        this.U1 = em0Var;
        this.V1 = y00Var;
        this.K1 = z;
        this.L1 = file;
        this.M1 = z2;
        this.N1 = z3;
        this.C1 = tgbVar;
        this.H1 = i3;
        this.I1 = i4;
        this.W1 = jgbVar;
        this.v1 = i;
        if (z2 && !z3 && cdbVar != null && cdbVar.L != null && !cdbVar.v()) {
            this.b2 = cdbVar;
            File file2 = cdbVar.L;
            tc1 tc1Var = (file2 != null && file2.exists() && DictationAsr.x(i) && xo3.h()) ? new tc1(file2, uh4Var) : null;
            this.a2 = tc1Var;
            if (tc1Var != null) {
                tc1Var.d = new k08(yfbVar, (byte) 0);
            }
        }
        vn5 vn5Var = new vn5(d73Var);
        this.w1 = vn5Var;
        this.v0 = kr6Var;
        this.D0 = context instanceof BubbleActivity;
        jb8 e = jb8.e(i);
        e.i(0, true);
        klbVar.a = e.c();
        klbVar.c = e.i;
        bq3 bq3Var2 = new bq3("Paint", true);
        this.u0 = bq3Var2;
        this.s0 = bitmap;
        this.V0 = i2;
        eec eecVar = new eec();
        this.t0 = eecVar;
        eecVar.a = new hp6(yfbVar, (byte) 26);
        View view = new View(context);
        this.N0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        v18 v18Var = new v18(getPaintingSize(), null, i2, em0Var);
        if (cdbVar == null || !cdbVar.u) {
            bq3Var = bq3Var2;
            em0Var2 = em0Var;
        } else {
            bq3Var = bq3Var2;
            em0Var2 = null;
        }
        f18 f18Var = new f18(yfbVar, context, v18Var, bitmap, bitmap2, em0Var2);
        this.E0 = f18Var;
        f18Var.setDelegate(new fo3((Object) yfbVar, (byte) 22));
        f18Var.setUndoStore(eecVar);
        f18Var.setQueue(bq3Var);
        f18Var.setVisibility(4);
        sb sbVar = new sb((byte) 24, context, yfbVar);
        this.F0 = sbVar;
        sbVar.setVisibility(4);
        g18 g18Var = new g18(yfbVar, context, new tq3(yfbVar));
        this.H0 = g18Var;
        this.F1 = cdbVar;
        this.G1 = arrayList;
        if (this.H1 > 0 && this.I1 > 0) {
            G0();
        }
        g18Var.setVisibility(4);
        this.G0 = new u08(yfbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        frameLayout.setPadding(gl.M(4.0f), gl.M(12.0f), gl.M(4.0f), gl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, uxe.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.d1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        final byte b = 1;
        imageView.setBackground(ctb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: l08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                yfb yfbVar2 = yfbVar;
                switch (b2) {
                    case 0:
                        if (!yfbVar2.r1) {
                            if (!yfbVar2.k2) {
                                if (!yfbVar2.A0) {
                                    Runnable runnable = yfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    yfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                yfbVar2.s0(true);
                                break;
                            }
                        } else {
                            yfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        f18 f18Var2 = yfbVar2.E0;
                        if (f18Var2 != null && (f18Var2.getCurrentBrush() instanceof g11)) {
                            f18Var2.b();
                            yfbVar2.a1.setSelectedIndex(1);
                            yfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            yfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        f18 f18Var3 = yfbVar2.E0;
                        eec eecVar2 = yfbVar2.t0;
                        if (eecVar2.a()) {
                            if (f18Var3 != null && (f18Var3.getCurrentBrush() instanceof g11)) {
                                f18Var3.b();
                                yfbVar2.a1.setSelectedIndex(1);
                                yfbVar2.s((h11) h11.a.get(0));
                            }
                            if (f18Var3 != null) {
                                f18Var3.a();
                            }
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            yfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p54 p54Var = yfbVar2.z0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (yfbVar2.k2) {
                            yfbVar2.s0(false);
                        }
                        yfbVar2.B0(yfbVar2.z0);
                        yfbVar2.C0(null, true);
                        break;
                    default:
                        yfbVar2.C0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, uxe.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ctb.f0(822083583, 7, -1));
        linearLayout.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ve6.M0(2131746986, null));
        linearLayout.addView(of4.k(context, R.drawable.photo_zoomout), uxe.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, uxe.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new i10((byte) 12));
        frameLayout.addView(linearLayout, uxe.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.e1 = textView2;
        textView2.setBackground(ctb.f0(822083583, 7, -1));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setText(ve6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        final byte b2 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: l08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                yfb yfbVar2 = yfbVar;
                switch (b22) {
                    case 0:
                        if (!yfbVar2.r1) {
                            if (!yfbVar2.k2) {
                                if (!yfbVar2.A0) {
                                    Runnable runnable = yfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    yfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                yfbVar2.s0(true);
                                break;
                            }
                        } else {
                            yfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        f18 f18Var2 = yfbVar2.E0;
                        if (f18Var2 != null && (f18Var2.getCurrentBrush() instanceof g11)) {
                            f18Var2.b();
                            yfbVar2.a1.setSelectedIndex(1);
                            yfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            yfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        f18 f18Var3 = yfbVar2.E0;
                        eec eecVar2 = yfbVar2.t0;
                        if (eecVar2.a()) {
                            if (f18Var3 != null && (f18Var3.getCurrentBrush() instanceof g11)) {
                                f18Var3.b();
                                yfbVar2.a1.setSelectedIndex(1);
                                yfbVar2.s((h11) h11.a.get(0));
                            }
                            if (f18Var3 != null) {
                                f18Var3.a();
                            }
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            yfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p54 p54Var = yfbVar2.z0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (yfbVar2.k2) {
                            yfbVar2.s0(false);
                        }
                        yfbVar2.B0(yfbVar2.z0);
                        yfbVar2.C0(null, true);
                        break;
                    default:
                        yfbVar2.C0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = yo8.l(frameLayout, textView2, uxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.f1 = l;
        l.setBackground(ctb.f0(822083583, 7, -1));
        l.setText(ve6.M0(2131752058, null));
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setTextSize(1, 16.0f);
        final byte b3 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: l08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                yfb yfbVar2 = yfbVar;
                switch (b22) {
                    case 0:
                        if (!yfbVar2.r1) {
                            if (!yfbVar2.k2) {
                                if (!yfbVar2.A0) {
                                    Runnable runnable = yfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    yfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                yfbVar2.s0(true);
                                break;
                            }
                        } else {
                            yfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        f18 f18Var2 = yfbVar2.E0;
                        if (f18Var2 != null && (f18Var2.getCurrentBrush() instanceof g11)) {
                            f18Var2.b();
                            yfbVar2.a1.setSelectedIndex(1);
                            yfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            yfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        f18 f18Var3 = yfbVar2.E0;
                        eec eecVar2 = yfbVar2.t0;
                        if (eecVar2.a()) {
                            if (f18Var3 != null && (f18Var3.getCurrentBrush() instanceof g11)) {
                                f18Var3.b();
                                yfbVar2.a1.setSelectedIndex(1);
                                yfbVar2.s((h11) h11.a.get(0));
                            }
                            if (f18Var3 != null) {
                                f18Var3.a();
                            }
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            yfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p54 p54Var = yfbVar2.z0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (yfbVar2.k2) {
                            yfbVar2.s0(false);
                        }
                        yfbVar2.B0(yfbVar2.z0);
                        yfbVar2.C0(null, true);
                        break;
                    default:
                        yfbVar2.C0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = yo8.l(frameLayout, l, uxe.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.g1 = l2;
        l2.setBackground(ctb.f0(822083583, 7, -1));
        l2.setText(ve6.M0(2131751311, null));
        l2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(gl.o());
        l2.setTextSize(1, 16.0f);
        final byte b4 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: l08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                yfb yfbVar2 = yfbVar;
                switch (b22) {
                    case 0:
                        if (!yfbVar2.r1) {
                            if (!yfbVar2.k2) {
                                if (!yfbVar2.A0) {
                                    Runnable runnable = yfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    yfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                yfbVar2.s0(true);
                                break;
                            }
                        } else {
                            yfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        f18 f18Var2 = yfbVar2.E0;
                        if (f18Var2 != null && (f18Var2.getCurrentBrush() instanceof g11)) {
                            f18Var2.b();
                            yfbVar2.a1.setSelectedIndex(1);
                            yfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            yfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        f18 f18Var3 = yfbVar2.E0;
                        eec eecVar2 = yfbVar2.t0;
                        if (eecVar2.a()) {
                            if (f18Var3 != null && (f18Var3.getCurrentBrush() instanceof g11)) {
                                f18Var3.b();
                                yfbVar2.a1.setSelectedIndex(1);
                                yfbVar2.s((h11) h11.a.get(0));
                            }
                            if (f18Var3 != null) {
                                f18Var3.a();
                            }
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            yfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p54 p54Var = yfbVar2.z0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (yfbVar2.k2) {
                            yfbVar2.s0(false);
                        }
                        yfbVar2.B0(yfbVar2.z0);
                        yfbVar2.C0(null, true);
                        break;
                    default:
                        yfbVar2.C0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, uxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        h18 h18Var = new h18(yfbVar, context, e);
        this.J0 = h18Var;
        h18Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), 0);
        h18Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(h18Var, uxe.e(-1, nr7.o1, 80));
        xz7 xz7Var = new xz7(context, (cdbVar == null || cdbVar.v() || cdbVar.u || em0Var == null) ? false : true);
        this.a1 = xz7Var;
        xz7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        xz7Var.setDelegate(this);
        xz7Var.setSelectedIndex(1);
        h18Var.addView(xz7Var, uxe.c(48.0f, -1));
        uz7 uz7Var = new uz7(context);
        this.b1 = uz7Var;
        uz7Var.setPadding(gl.M(16.0f), 0, gl.M(8.0f), 0);
        uz7Var.setVisibility(8);
        uz7Var.setDelegate(this);
        final byte b5 = 1;
        post(new Runnable() { // from class: m08
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i6 = i;
                yfb yfbVar2 = yfbVar;
                switch (b6) {
                    case 0:
                        klb klbVar2 = yfbVar2.q1;
                        yfbVar2.E0(klbVar2);
                        jb8.e(i6).j(klbVar2.c);
                        break;
                    default:
                        yfbVar2.b1.setTypeface(jb8.e(i6).j);
                        break;
                }
            }
        });
        uz7Var.setAlignment(jb8.e(i).g);
        h18Var.addView(uz7Var, uxe.c(48.0f, -1));
        u08 u08Var = new u08(yfbVar, context, (byte) 0);
        this.K0 = u08Var;
        addView(u08Var, uxe.c(-1.0f, -1));
        f08 f08Var = new f08(context);
        this.c1 = f08Var;
        f08Var.setVisibility(8);
        f08Var.setOnItemClickListener(new bj4(yfbVar, (byte) 15));
        uz7Var.setTypefaceListView(f08Var);
        u08Var.addView(f08Var, uxe.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(ctb.v0(ctb.G8, vn5Var));
        v08 v08Var = new v08(yfbVar, context);
        this.m1 = v08Var;
        v08Var.setVisibility(8);
        v08Var.setColorPalette(jb8.e(i));
        v08Var.setColorListener(new fw(yfbVar, (byte) 11));
        h18Var.addView(v08Var, uxe.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        kz7 kz7Var = new kz7(context);
        this.q0 = kz7Var;
        kz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        kz7Var.setBackground(ctb.f0(1090519039, 1, -1));
        h18Var.addView(kz7Var, uxe.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b6 = 0;
        kz7Var.setOnClickListener(new View.OnClickListener() { // from class: l08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b6;
                yfb yfbVar2 = yfbVar;
                switch (b22) {
                    case 0:
                        if (!yfbVar2.r1) {
                            if (!yfbVar2.k2) {
                                if (!yfbVar2.A0) {
                                    Runnable runnable = yfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    yfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                yfbVar2.s0(true);
                                break;
                            }
                        } else {
                            yfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        f18 f18Var2 = yfbVar2.E0;
                        if (f18Var2 != null && (f18Var2.getCurrentBrush() instanceof g11)) {
                            f18Var2.b();
                            yfbVar2.a1.setSelectedIndex(1);
                            yfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            yfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        f18 f18Var3 = yfbVar2.E0;
                        eec eecVar2 = yfbVar2.t0;
                        if (eecVar2.a()) {
                            if (f18Var3 != null && (f18Var3.getCurrentBrush() instanceof g11)) {
                                f18Var3.b();
                                yfbVar2.a1.setSelectedIndex(1);
                                yfbVar2.s((h11) h11.a.get(0));
                            }
                            if (f18Var3 != null) {
                                f18Var3.a();
                            }
                            eecVar2.c.clear();
                            eecVar2.b.clear();
                            gl.d3(new ixb(eecVar2, (byte) 12));
                            yfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p54 p54Var = yfbVar2.z0;
                        if (p54Var instanceof vqb) {
                            gl.u1(((vqb) p54Var).getFocusedView());
                        }
                        if (yfbVar2.k2) {
                            yfbVar2.s0(false);
                        }
                        yfbVar2.B0(yfbVar2.z0);
                        yfbVar2.C0(null, true);
                        break;
                    default:
                        yfbVar2.C0(null, true);
                        break;
                }
            }
        });
        pz7 pz7Var = new pz7(context);
        this.r0 = pz7Var;
        pz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        pz7Var.setBackground(ctb.f0(1090519039, 1, -1));
        pz7Var.setOnClickListener(new az4(yfbVar, context, e, (byte) 12));
        h18Var.addView(pz7Var, uxe.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        o18 o18Var = new o18(context);
        this.T0 = o18Var;
        o18Var.setColorSwatch(klbVar);
        o18Var.setRenderView(f18Var);
        o18Var.setValueOverride(mi4Var);
        klbVar.c = mi4Var.get();
        final byte b7 = 0;
        o18Var.setOnUpdate(new Runnable() { // from class: m08
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i6 = i;
                yfb yfbVar2 = yfbVar;
                switch (b62) {
                    case 0:
                        klb klbVar2 = yfbVar2.q1;
                        yfbVar2.E0(klbVar2);
                        jb8.e(i6).j(klbVar2.c);
                        break;
                    default:
                        yfbVar2.b1.setTypeface(jb8.e(i6).j);
                        break;
                }
            }
        });
        addView(o18Var, uxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L0 = frameLayout2;
        addView(frameLayout2, uxe.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(2.0f));
        D0(klbVar, null, false);
        s((h11) h11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = gl.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), gl.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.E1 = new w08(yfbVar, tgbVar, new a65(yfbVar, tgbVar, (byte) 16));
        jy3.y1 = i5;
    }

    public static void F0(vqb vqbVar, int i) {
        vqbVar.setAlign(i);
        int i2 = 2;
        vqbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = ve6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        vqbVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.O0 == 2 ? this.b1 : this.a1;
    }

    private int getFrameRotation() {
        int i = this.V0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private pra getPaintingSize() {
        pra praVar = this.x0;
        if (praVar != null) {
            return praVar;
        }
        pra praVar2 = new pra(1080.0f, 1920.0f);
        this.x0 = praVar2;
        return praVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            g18 g18Var = this.H0;
            if (i >= g18Var.getChildCount()) {
                return;
            }
            View childAt = g18Var.getChildAt(i);
            if (childAt instanceof w8b) {
                ImageReceiver imageReceiver = ((w8b) childAt).z0;
                r69 y = imageReceiver.y();
                km m = imageReceiver.m();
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
        klb klbVar = this.q1;
        int i2 = klbVar.a;
        klbVar.a = i;
        D0(klbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bn(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.B0 = i;
        p54 p54Var = this.z0;
        if (p54Var instanceof vqb) {
            ((vqb) p54Var).setType(i);
        }
        jb8 e = jb8.e(this.v1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.b1.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(p54 p54Var) {
        boolean z = p54Var instanceof yc1;
        o18 o18Var = this.T0;
        if (z) {
            o18Var.b(0.3f, 1.1f);
        } else {
            o18Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.M0 = f7Var;
        final byte b = 0;
        f7Var.setClipToPadding(false);
        this.M0.setOrientation(0);
        this.J0.addView(this.M0, uxe.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.X0 = textView;
        textView.setText(ve6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.X0;
        int i = ctb.i6;
        vn5 vn5Var = this.w1;
        aub.R(textView2, ctb.f0(ctb.v0(i, vn5Var), 7, -1), null, aub.M(i), vn5Var);
        this.X0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.X0.setTextColor(-1);
        final byte b2 = 1;
        this.X0.setTextSize(1, 14.0f);
        this.X0.setGravity(1);
        this.X0.setTypeface(gl.o());
        this.X0.setSingleLine();
        final byte b3 = 2;
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: h08
            public final /* synthetic */ l18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                l18 l18Var = this.b;
                switch (b4) {
                    case 0:
                        l18Var.z0();
                        break;
                    case 1:
                        l18Var.Q0(2);
                        if (!(l18Var.z0 instanceof vqb)) {
                            l18Var.f2 = true;
                            l18Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!l18Var.A0) {
                            l18Var.Q0(0);
                            break;
                        } else {
                            l18Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.addView(this.X0, uxe.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.Y0 = textView3;
        textView3.setText(ve6.M0(2131746995, null).toUpperCase());
        aub.R(this.Y0, ctb.f0(ctb.v0(i, vn5Var), 7, -1), null, aub.M(i), vn5Var);
        this.Y0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.Y0.setOnClickListener(new View.OnClickListener(this) { // from class: h08
            public final /* synthetic */ l18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                l18 l18Var = this.b;
                switch (b4) {
                    case 0:
                        l18Var.z0();
                        break;
                    case 1:
                        l18Var.Q0(2);
                        if (!(l18Var.z0 instanceof vqb)) {
                            l18Var.f2 = true;
                            l18Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!l18Var.A0) {
                            l18Var.Q0(0);
                            break;
                        } else {
                            l18Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.Y0.setTextColor(-1);
        this.Y0.setTextSize(1, 14.0f);
        this.Y0.setGravity(1);
        this.Y0.setTypeface(gl.o());
        this.Y0.setAlpha(0.6f);
        this.Y0.setSingleLine();
        this.M0.addView(this.Y0, uxe.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.Z0 = textView4;
        textView4.setText(ve6.M0(2131746994, null).toUpperCase());
        aub.R(this.Z0, ctb.f0(ctb.v0(i, vn5Var), 7, -1), null, aub.M(i), vn5Var);
        this.Z0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.Z0.setTextColor(-1);
        this.Z0.setTextSize(1, 14.0f);
        this.Z0.setGravity(1);
        this.Z0.setTypeface(gl.o());
        this.Z0.setAlpha(0.6f);
        this.Z0.setSingleLine();
        this.Z0.setOnClickListener(new View.OnClickListener(this) { // from class: h08
            public final /* synthetic */ l18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                l18 l18Var = this.b;
                switch (b4) {
                    case 0:
                        l18Var.z0();
                        break;
                    case 1:
                        l18Var.Q0(2);
                        if (!(l18Var.z0 instanceof vqb)) {
                            l18Var.f2 = true;
                            l18Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!l18Var.A0) {
                            l18Var.Q0(0);
                            break;
                        } else {
                            l18Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.addView(this.Z0, uxe.l(1.0f, 0, -2));
    }

    public static boolean u0(TLRPC.Document document) {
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

    @Override // n54
    public final void A(p54 p54Var) {
        N0(false);
        L0(p54Var);
    }

    public final void A0(p54 p54Var) {
        this.t0.b(p54Var.getUUID(), new n08(this, p54Var, (byte) 0));
    }

    public final void B0(p54 p54Var) {
        p54 p54Var2 = this.z0;
        if (p54Var == p54Var2 && p54Var2 != null) {
            p54Var2.l(p54Var2.o0, false);
            C0(null, true);
            if (p54Var instanceof vqb) {
                ValueAnimator valueAnimator = this.R0;
                if (valueAnimator != null && this.P0 != 0) {
                    valueAnimator.cancel();
                }
                Q0(0);
            }
        }
        this.H0.removeView(p54Var);
        c0();
        if (p54Var != null) {
            UUID uuid = p54Var.getUUID();
            eec eecVar = this.t0;
            eecVar.b.remove(uuid);
            eecVar.c.remove(uuid);
            gl.d3(new ixb(eecVar, (byte) 12));
        }
        o18 o18Var = this.T0;
        mi4 mi4Var = this.U0;
        o18Var.setValueOverride(mi4Var);
        o18Var.setShowPreview(true);
        float f = mi4Var.get();
        klb klbVar = this.q1;
        klbVar.c = f;
        D0(klbVar, null, false);
        if (this.h2 || !(p54Var instanceof iu9)) {
            return;
        }
        ugb ugbVar = ((yfb) this).u2;
        jgb jgbVar = ugbVar.Y0;
        if (jgbVar != null) {
            jgbVar.s(null, null, true);
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            yfbVar.n0();
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null) {
            kgbVar.setHasRoundVideo(false);
        }
        cdb cdbVar = ugbVar.L1;
        if (cdbVar != null) {
            File file = cdbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                cdbVar = ugbVar.L1;
                cdbVar.o0 = null;
            }
            if (cdbVar.p0 != null) {
                try {
                    new File(ugbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ugbVar.L1.p0 = null;
            }
        }
    }

    public final boolean C0(p54 p54Var, boolean z) {
        boolean z2;
        nxb nxbVar;
        nxb nxbVar2;
        y89 y89Var;
        int i;
        boolean z3 = p54Var instanceof vqb;
        byte b = 2;
        if (z3 && ((i = this.P0) != -1 ? i != 2 : this.O0 != 2)) {
            ValueAnimator valueAnimator = this.R0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.r1) {
                H0(false);
            }
            Q0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            vqb vqbVar = (vqb) p54Var;
            int gravity = vqbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            uz7 uz7Var = this.b1;
            uz7Var.setAlignment(i2);
            d08 typeface = vqbVar.getTypeface();
            if (typeface != null) {
                uz7Var.setTypeface(typeface.a);
            }
            uz7Var.e(vqbVar.getType(), true);
            this.K0.invalidate();
        }
        p54 p54Var2 = this.z0;
        if (p54Var2 == null) {
            z2 = false;
        } else {
            if (p54Var2 == p54Var) {
                if (!p54Var.f0) {
                    if (p54Var instanceof ah6) {
                        ah6 ah6Var = (ah6) p54Var;
                        ah6Var.setType((ah6Var.getType() + 1) % ah6Var.getTypesCount());
                        return true;
                    }
                    if (p54Var instanceof m2d) {
                        m2d m2dVar = (m2d) p54Var;
                        m2dVar.setType((m2dVar.getType() + 1) % m2dVar.getTypesCount());
                        return true;
                    }
                    if (p54Var instanceof w96) {
                        w96 w96Var = (w96) p54Var;
                        l96 l96Var = w96Var.s0;
                        if (l96Var.e()) {
                            l96Var.setPreviewType(l96Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        w96Var.setType(w96Var.getNextType());
                        return true;
                    }
                    if (!this.A0) {
                        if (p54Var instanceof vqb) {
                            this.C0 = true;
                            o0();
                            return true;
                        }
                        if (!(p54Var instanceof j89)) {
                            L0(p54Var2);
                            return true;
                        }
                        j89 j89Var = (j89) p54Var;
                        if (this.S1 && this.Q1 == p54Var) {
                            j89Var.q(true);
                            return true;
                        }
                        j89 j89Var2 = this.Q1;
                        if (j89Var2 != null && j89Var2 != j89Var && (y89Var = this.P1) != null) {
                            y89Var.animate().alpha(0.0f).setListener(new x08(y89Var, r2));
                            this.P1 = null;
                            this.S1 = false;
                            this.R1 = 0.0f;
                        }
                        if (this.P1 == null) {
                            y89 y89Var2 = new y89(2, this.v1, new bv0(new d73(), b), getContext(), LaunchActivity.Q());
                            this.P1 = y89Var2;
                            im0 im0Var = new im0(this.U1, y89Var2, 0, false);
                            this.P1.setPadding(0, gl.M(22.0f), 0, gl.M(22.0f));
                            this.C1.addView(this.P1, uxe.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(yn2.o(-16777216, nr7.E1));
                            this.P1.setDelegate(new y08(this, im0Var, paint));
                            this.P1.m(null, null, true);
                        }
                        this.P1.setFragment(LaunchActivity.Q());
                        this.Q1 = j89Var;
                        N0(true);
                        return true;
                    }
                    if (p54Var2 instanceof vqb) {
                        gl.F3(((vqb) p54Var2).getFocusedView());
                        s0(false);
                    }
                }
                return true;
            }
            p54Var2.l(p54Var2.o0, false);
            p54 p54Var3 = this.z0;
            if (p54Var3 instanceof vqb) {
                ((vqb) p54Var3).r();
                if (!z3) {
                    this.A0 = false;
                    gl.u1(((vqb) this.z0).getFocusedView());
                    s0(false);
                }
            } else if ((p54Var3 instanceof iu9) && (nxbVar2 = ((yfb) this).u2.a1) != null) {
                nxbVar2.l(false);
            }
            z2 = true;
        }
        p54 p54Var4 = this.z0;
        this.z0 = p54Var;
        if ((p54Var4 instanceof vqb) && TextUtils.isEmpty(((vqb) p54Var4).getText()) && !(p54Var4 instanceof yc1)) {
            B0(p54Var4);
        }
        p54 p54Var5 = this.z0;
        if (p54Var4 != p54Var5 && (p54Var5 instanceof iu9) && (nxbVar = ((yfb) this).u2.a1) != null) {
            nxbVar.l(true);
        }
        p54 p54Var6 = this.z0;
        mi4 mi4Var = this.U0;
        klb klbVar = this.q1;
        o18 o18Var = this.T0;
        if (p54Var6 != null) {
            u08 u08Var = this.G0;
            p54Var6.o0 = u08Var;
            p54Var6.l(u08Var, true);
            p54 p54Var7 = this.z0;
            if (p54Var7 instanceof vqb) {
                vqb vqbVar2 = (vqb) p54Var7;
                vqbVar2.getSwatch().c = klbVar.c;
                vqbVar2.B0 = false;
                E0(vqbVar2.getSwatch());
                float f = (int) (this.x0.a / 9.0f);
                setTextWeightRange(vqbVar2);
                o18Var.setValueOverride(new m16(vqbVar2, f, z4 ? (byte) 1 : (byte) 0));
                o18Var.setShowPreview(false);
            } else {
                o18Var.setValueOverride(mi4Var);
                o18Var.setShowPreview(true);
                klbVar.c = mi4Var.get();
                D0(klbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.R0;
            if (valueAnimator2 != null && this.P0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.r1) {
                H0(false);
            }
            Q0(0);
            o18Var.setValueOverride(mi4Var);
            o18Var.setShowPreview(true);
            klbVar.c = mi4Var.get();
            D0(klbVar, null, false);
            z4 = z2;
        }
        T0();
        return z4;
    }

    @Override // sz7
    public final void D() {
        O0(true);
    }

    public final void D0(klb klbVar, Integer num, boolean z) {
        klb klbVar2 = this.q1;
        if (klbVar2 != klbVar) {
            klbVar2.a = klbVar.a;
            klbVar2.b = klbVar.b;
            klbVar2.c = klbVar.c;
            int i = this.v1;
            jb8.e(i).h(klbVar.a, true);
            jb8.e(i).j(klbVar.c);
        }
        int i2 = klbVar.a;
        f18 f18Var = this.E0;
        f18Var.setColor(i2);
        f18Var.setBrushSize(klbVar.c);
        int i3 = klbVar2.a;
        if (num == null || num.intValue() == i3) {
            h18 h18Var = this.J0;
            if (h18Var != null) {
                h18Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new n44(this, num, i3, (byte) 2));
            duration.start();
        }
        p54 p54Var = this.z0;
        if (p54Var instanceof vqb) {
            if (this.Z1) {
                return;
            }
            ((vqb) p54Var).setSwatch(new klb(klbVar.b, klbVar.c, klbVar.a));
            return;
        }
        if (z) {
            if (p54Var instanceof ah6) {
                ((ah6) p54Var).setColor(klbVar.a);
                ((ah6) this.z0).setType(3);
            } else if (p54Var instanceof m2d) {
                ((m2d) p54Var).setColor(klbVar.a);
                ((m2d) this.z0).setType(3);
            } else if (p54Var instanceof w96) {
                ((w96) p54Var).setColor(klbVar.a);
                ((w96) this.z0).setType(0);
            }
        }
    }

    public final void E0(klb klbVar) {
        D0(klbVar, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, g18] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void G0() {
        int i;
        qjc qjcVar;
        float f;
        p54 p54Var;
        p54 p54Var2;
        ww3[] ww3VarArr;
        p54 p54Var3;
        ArrayList arrayList = this.G1;
        if (arrayList == null) {
            return;
        }
        cdb cdbVar = this.F1;
        this.F1 = null;
        this.G1 = null;
        int size = arrayList.size();
        boolean z = false;
        yc1 yc1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.H0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            qjc qjcVar2 = (qjc) arrayList.get(i2);
            byte b = qjcVar2.a;
            if (b == 11) {
                if (yc1Var != null) {
                    yc1Var.u(qjcVar2.V, qjcVar2.W, qjcVar2.j, qjcVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    yc1 e0 = e0();
                    e0.setType(qjcVar2.b);
                    e0.setTypeface(qjcVar2.n);
                    e0.setBaseFontSize(qjcVar2.m);
                    F0(e0, qjcVar2.p);
                    klb swatch = e0.getSwatch();
                    swatch.a = qjcVar2.l;
                    e0.setSwatch(swatch);
                    e0.u(qjcVar2.V, qjcVar2.W, qjcVar2.j, qjcVar2.X);
                    f = 1.0f;
                    i = i2;
                    yc1Var = e0;
                    p54Var3 = e0;
                    qjcVar = qjcVar2;
                    p54Var = p54Var3;
                }
            } else if (b == 0) {
                d18 k0 = k0(qjcVar2.C, qjcVar2.B);
                if ((qjcVar2.b & 2) != 0) {
                    k0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = k0.getLayoutParams();
                layoutParams.width = qjcVar2.q;
                layoutParams.height = qjcVar2.r;
                f = 1.0f;
                i = i2;
                p54Var3 = k0;
                qjcVar = qjcVar2;
                p54Var = p54Var3;
            } else {
                if (b == 1) {
                    vqb l0 = l0(z);
                    l0.setType(qjcVar2.b);
                    l0.setTypeface(qjcVar2.n);
                    l0.setBaseFontSize(qjcVar2.m);
                    SpannableString spannableString = new SpannableString(qjcVar2.j);
                    ArrayList arrayList2 = qjcVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        pjc pjcVar = (pjc) r3.get(r6);
                        Object obj = r3;
                        gm gmVar = new gm(pjcVar.document_id, 1.0f, l0.getFontMetricsInt());
                        int i3 = pjcVar.offset;
                        spannableString.setSpan(gmVar, i3, pjcVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = zw3.m(spannableString, l0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (ww3VarArr = (ww3[]) ((Spanned) m).getSpans(0, m.length(), ww3.class)) != null) {
                        for (ww3 ww3Var : ww3VarArr) {
                            ww3Var.b = 0.85f;
                        }
                    }
                    l0.setText(m);
                    F0(l0, qjcVar2.p);
                    klb swatch2 = l0.getSwatch();
                    swatch2.a = qjcVar2.l;
                    l0.setSwatch(swatch2);
                    p54Var2 = l0;
                } else {
                    i = i2;
                    if (b == 2) {
                        fe8 h0 = h0(qjcVar2.j, false);
                        h0.J0 = qjcVar2.u;
                        h0.D0 = false;
                        if ((qjcVar2.b & 2) != 0) {
                            h0.r(false);
                        }
                        if ((qjcVar2.b & 16) != 0) {
                            h0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = h0.getLayoutParams();
                        layoutParams2.width = qjcVar2.q;
                        layoutParams2.height = qjcVar2.r;
                        p54Var2 = h0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = cdbVar.v;
                        boolean z2 = cdbVar.K;
                        this.f2 = true;
                        f = 1.0f;
                        qjcVar = qjcVar2;
                        p54 c18Var = new c18(this, getContext(), b0(), arrayList3, this.U1, z2, this.V1);
                        c18Var.setDelegate(this);
                        r15.addView(c18Var);
                        c0();
                        if (qjcVar.q > 0 && qjcVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = c18Var.getLayoutParams();
                            layoutParams3.width = qjcVar.q;
                            layoutParams3.height = qjcVar.r;
                        }
                        p54Var = c18Var;
                    } else {
                        qjcVar = qjcVar2;
                        f = 1.0f;
                        if (b == 3) {
                            ah6 g0 = g0(qjcVar.O, qjcVar.N);
                            int i4 = qjcVar.l;
                            if (i4 != 0) {
                                g0.setColor(i4);
                            }
                            g0.setType(qjcVar.b);
                            p54Var = g0;
                        } else {
                            if (b == 8) {
                                j2d j2dVar = qjcVar.P;
                                if (j2dVar != null) {
                                    m2d m0 = m0(j2dVar);
                                    int i5 = qjcVar.l;
                                    if (i5 != 0) {
                                        m0.setColor(i5);
                                    }
                                    m0.setType(qjcVar.b);
                                    p54Var = m0;
                                }
                            } else if (b == 7) {
                                w96 f0 = f0(qjcVar.a0);
                                l96 l96Var = f0.s0;
                                int i6 = qjcVar.l;
                                if (i6 != 0) {
                                    f0.setColor(i6);
                                }
                                boolean e = l96Var.e();
                                int i7 = l96Var.h;
                                int i8 = l96Var.f;
                                if (e) {
                                    l96Var.setPreviewType(qjcVar.b);
                                }
                                byte b2 = qjcVar.b;
                                if (b2 == -1) {
                                    f0.setType(3);
                                    l96Var.d();
                                    qjcVar.q = ((int) Math.ceil(l96Var.b0)) + i8 + i8;
                                    qjcVar.r = ((int) Math.ceil(l96Var.c0)) + i7 + i7;
                                    PointF position = f0.getPosition();
                                    position.y = (this.I1 * 0.3f) + position.y;
                                    f0.setPosition(position);
                                } else {
                                    f0.setType(b2);
                                    p54Var = f0;
                                }
                            } else if (b == 4) {
                                j89 i0 = i0(false);
                                i0.s(m99.d(qjcVar.N.reaction), false);
                                if (qjcVar.N.flipped) {
                                    i0.r(false);
                                }
                                p54Var = i0;
                                if (qjcVar.N.dark) {
                                    i0.q(false);
                                    p54Var = i0;
                                }
                            } else if (b == 5 && cdbVar.o0 != null) {
                                iu9 j0 = j0(cdbVar.p0, false);
                                ugb ugbVar = ((yfb) this).u2;
                                jgb jgbVar = ugbVar.Y0;
                                if (jgbVar != null) {
                                    jgbVar.x = j0;
                                    okc okcVar = jgbVar.y;
                                    if (okcVar != null) {
                                        okcVar.z0(j0.w0);
                                    }
                                }
                                kgb kgbVar = ugbVar.d1;
                                if (kgbVar != null) {
                                    kgbVar.setHasRoundVideo(true);
                                }
                                p54Var = j0;
                                if ((qjcVar.b & 2) != 0) {
                                    boolean z3 = !j0.t0;
                                    j0.t0 = z3;
                                    j0.u0.f(z3, true);
                                    j0.invalidate();
                                    p54Var = j0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                qjcVar = qjcVar2;
                f = 1.0f;
                p54Var = p54Var2;
            }
            p54Var.setX((qjcVar.c * this.H1) - (((f - qjcVar.v) * qjcVar.q) / 2.0f));
            p54Var.setY((qjcVar.d * this.I1) - (((f - qjcVar.v) * qjcVar.r) / 2.0f));
            p54Var.setPosition(new PointF((qjcVar.q / 2.0f) + p54Var.getX(), (qjcVar.r / 2.0f) + p54Var.getY()));
            p54Var.setScale(qjcVar.v);
            p54Var.setRotation((float) (((-qjcVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void H0(final boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            tua tuaVar = this.s1;
            if (tuaVar != null) {
                tuaVar.d();
            }
            tua tuaVar2 = new tua(new wm4(z ? 0.0f : 1000.0f));
            this.s1 = tuaVar2;
            uua uuaVar = new uua();
            uuaVar.i = z ? 1000.0f : 0.0f;
            uuaVar.b(1250.0f);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            byte b = 0;
            final boolean[] zArr = {this.E1.c() || this.n2 > 0};
            final float translationY = this.J0.getTranslationY();
            final float alpha = this.r0.getAlpha();
            final ViewGroup barView = getBarView();
            this.s1.b(new zt3() { // from class: i08
                @Override // zt3
                public final void a(tua tuaVar3, float f, float f2) {
                    float f3;
                    l18 l18Var = l18.this;
                    h18 h18Var = l18Var.J0;
                    float f4 = f / 1000.0f;
                    l18Var.t1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(l18Var.t1, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(l18Var.t1, 0.25f) / 0.25f));
                    v08 v08Var = l18Var.m1;
                    float f6 = l18Var.t1;
                    boolean z2 = z;
                    v08Var.H1(z2, f6);
                    pz7 pz7Var = l18Var.r0;
                    pz7Var.setProgress(l18Var.t1);
                    kz7 kz7Var = l18Var.q0;
                    kz7Var.setProgress(l18Var.t1);
                    l18Var.M0.setTranslationY(gl.M(32.0f) * l18Var.t1);
                    AnimatorSet animatorSet = l18Var.D1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = l18Var.t1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        pz7Var.setAlpha(gl.S1(f8, f3, f7));
                        kz7Var.setAlpha(gl.S1(f8, z2 ? 1.0f : 0.0f, f7));
                        h18Var.setTranslationY(translationY - ((gl.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    h18Var.invalidate();
                    if (viewGroup == l18Var.b1) {
                        l18Var.K0.invalidate();
                    }
                }
            });
            this.s1.a(new j08(this, z, b));
            this.s1.h();
            if (z) {
                v08 v08Var = this.m1;
                v08Var.setVisibility(0);
                v08Var.setSelectedColorIndex(jb8.e(this.v1).d());
            }
        }
    }

    public final void I0(int i) {
        uz7 uz7Var = this.b1;
        w08 w08Var = this.E1;
        byte b = 1;
        if (i == 1) {
            x34 x34Var = this.j2;
            boolean z = x34Var != null && x34Var.getVisibility() == 0;
            x34 x34Var2 = this.j2;
            tgb tgbVar = this.C1;
            if (x34Var2 != null && x34Var2.d1 != bgc.t0) {
                tgbVar.removeView(x34Var2);
                x34Var2 = null;
                this.j2 = null;
            }
            if (x34Var2 == null) {
                x34 x34Var3 = new x34(null, true, false, false, getContext(), false, null, null, true, this.w1, false, false);
                this.j2 = x34Var3;
                x34Var3.x2 = false;
                x34Var3.V0 = true;
                x34Var3.setVisibility(8);
                if (gl.P1()) {
                    this.j2.setForseMultiwindowLayout(true);
                }
                this.j2.setDelegate(new e18(this));
                tgbVar.addView(this.j2);
            }
            this.j2.setVisibility(0);
            this.k2 = true;
            x34 x34Var4 = this.j2;
            if (this.p2 <= 0) {
                if (gl.P1()) {
                    this.p2 = gl.M(150.0f);
                } else {
                    this.p2 = fg7.d1().getInt("kbd_height", gl.M(200.0f));
                }
            }
            int i2 = this.q2;
            if (i2 <= 0) {
                if (gl.P1()) {
                    i2 = gl.M(150.0f);
                    this.q2 = i2;
                } else {
                    i2 = fg7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                    this.q2 = i2;
                }
            }
            Point point = gl.q;
            if (point.x <= point.y) {
                i2 = this.p2;
            }
            int paddingUnderContainer = tgbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x34Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            x34Var4.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1()) {
                p54 p54Var = this.z0;
                if (p54Var instanceof vqb) {
                    gl.u1(((vqb) p54Var).getEditText());
                }
            }
            this.n2 = paddingUnderContainer;
            w08Var.a();
            requestLayout();
            wz1 emojiButton = uz7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(uz1.d, true);
            }
            if (!z) {
                if (this.l2) {
                    this.o2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n2, 0.0f);
                    ofFloat.addUpdateListener(new g08(this, b));
                    ofFloat.addListener(new z08(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(gb.w);
                    ofFloat.start();
                }
            }
        } else {
            wz1 emojiButton2 = uz7Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(uz1.e, true);
            }
            x34 x34Var5 = this.j2;
            if (x34Var5 != null) {
                this.k2 = false;
                if (gl.D || gl.E) {
                    x34Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n2 = 0;
                w08Var.a();
            }
            requestLayout();
        }
        R0();
    }

    public final void J0(w96 w96Var) {
        rdb rdbVar = new rdb(getContext(), this.w1, this.W1, new a65(this, w96Var, (byte) 18));
        if (w96Var != null) {
            k96 k96Var = w96Var.w0;
            rdbVar.T1 = true;
            iv3 iv3Var = rdbVar.Q1;
            iv3 iv3Var2 = rdbVar.P1;
            if (k96Var != null) {
                rdbVar.X1 = k96Var.d;
                rdbVar.Y1 = false;
                iv3Var2.setText(k96Var.c);
                iv3Var.setText(k96Var.b);
                rdbVar.d2 = !TextUtils.isEmpty(k96Var.b);
                rdbVar.e2 = k96Var.f;
                rdbVar.f2 = k96Var.e;
            } else {
                iv3Var2.setText("");
                iv3Var.setText("");
                rdbVar.e2 = true;
                rdbVar.f2 = false;
            }
            String M0 = ve6.M0(2131744287, null);
            o51 o51Var = rdbVar.S1;
            o51Var.i(M0, false, true);
            p84 p84Var = rdbVar.O1;
            if (p84Var != null) {
                p84Var.O(false);
            }
            o51Var.setEnabled(rdbVar.V0(iv3Var2.getText().toString()));
            rdbVar.T1 = false;
        }
        rdbVar.setOnDismissListener(new t08(this, (byte) 1));
        rdbVar.show();
        y0(true);
    }

    public final void K0(ah6 ah6Var, lhc lhcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        j22 j22Var = new j22(getContext(), new b18(this, lhcVar), false, true, false, this.w1);
        j22Var.d3 = new jpf((byte) 22);
        d12 d12Var = j22Var.B2;
        if (ah6Var != null && (messageMedia = ah6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            j22Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            j22Var.P0 = true;
            d12Var.setVisibility(8);
        } else if (this.K1) {
            j22Var.x4 = this.M1;
            j22Var.y4 = this.L1;
            j22Var.P0 = true;
            d12Var.setVisibility(8);
        } else {
            j22Var.P0 = true;
            d12Var.setVisibility(8);
        }
        j22Var.setOnDismissListener(new t08(this, (byte) 0));
        j22Var.v0();
        j22Var.show();
    }

    @Override // ura
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > gl.M(50.0f) && this.l2 && !gl.E && !gl.P1()) {
            if (z) {
                this.q2 = i;
                fg7.d1().edit().putInt("kbd_height_land3", this.q2).commit();
            } else {
                this.p2 = i;
                fg7.d1().edit().putInt("kbd_height", this.p2).commit();
            }
        }
        boolean z4 = this.k2;
        w08 w08Var = this.E1;
        if (z4) {
            int paddingUnderContainer = this.C1.getPaddingUnderContainer() + (z ? this.q2 : this.p2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j2.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = gl.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.j2.setLayoutParams(layoutParams);
                this.n2 = layoutParams.height;
                w08Var.a();
                requestLayout();
            }
        }
        if (this.r2 == i && this.s2 == z) {
            return;
        }
        this.r2 = i;
        this.s2 = z;
        boolean z5 = this.l2;
        p54 p54Var = this.z0;
        if (p54Var instanceof vqb) {
            z2 = ((vqb) p54Var).getEditText().isFocused() && w08Var.c();
            this.l2 = z2;
        } else {
            this.l2 = false;
            z2 = false;
        }
        if (z2 && this.k2) {
            I0(0);
        }
        if (this.n2 != 0 && !(z3 = this.l2) && z3 != z5 && !this.k2) {
            this.n2 = 0;
            w08Var.a();
            requestLayout();
        }
        T0();
        if (z5 && !this.l2 && this.n2 > 0 && this.o2) {
            this.o2 = false;
        }
        R0();
    }

    public final void L0(p54 p54Var) {
        byte b = 1;
        if (p54Var instanceof k77) {
            m8 m8Var = this.x1;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            this.x1.d(true);
            return;
        }
        int[] iArr = this.i2;
        p54Var.getLocationInWindow(iArr);
        float scaleX = p54Var.getScaleX() * p54Var.getWidth();
        g18 g18Var = this.H0;
        float scaleX2 = g18Var.getScaleX() * scaleX;
        float scaleY = g18Var.getScaleY() * p54Var.getScaleY() * p54Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        M0(new n08(this, p54Var, b), this, 51, i, i2 - gl.M(32.0f), true);
    }

    public final void M0(Runnable runnable, l18 l18Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.x1;
        if (m8Var != null && m8Var.isShowing()) {
            this.x1.d(true);
            return;
        }
        if (this.y1 == null) {
            this.z1 = new Rect();
            k18 k18Var = new k18(this, getContext());
            this.y1 = k18Var;
            k18Var.setAnimationEnabled(true);
            this.y1.setOnTouchListener(new a7(this, (byte) 12));
            this.y1.setDispatchKeyEventListener(new p08(this));
            this.y1.setShownFromBottom(true);
        }
        k18 k18Var2 = this.y1;
        k18Var2.a0 = z;
        k18Var2.d();
        runnable.run();
        if (this.x1 == null) {
            m8 m8Var2 = new m8(this.y1, -2, -2);
            this.x1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.x1.setOutsideTouchable(true);
            this.x1.setClippingEnabled(true);
            this.x1.setInputMethodMode(2);
            this.x1.setSoftInputMode(0);
            this.x1.getContentView().setFocusableInTouchMode(true);
            this.x1.setOnDismissListener(new x6(this, (byte) 6));
        }
        this.y1.measure(View.MeasureSpec.makeMeasureSpec(gl.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(10000.0f), TLObject.FLAG_31));
        this.x1.setFocusable(true);
        int measuredWidth = i2 - (this.y1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.y1.getMeasuredHeight();
        this.x1.showAtLocation(l18Var, i, measuredWidth, measuredHeight);
        m8.i(this.y1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        k18 k18Var3 = this.y1;
        if (z) {
            k18Var3.setBackgroundDrawable(new hm0(new im0(this.U1, k18Var3, 5, false), measuredWidth, measuredHeight, mutate, gl.O(8.3f)));
        } else {
            k18Var3.setBackgroundDrawable(mutate);
            this.y1.setBackgroundColor(-14145495);
        }
    }

    public final void N0(boolean z) {
        if (this.S1 != z) {
            if (z || this.P1 != null) {
                this.S1 = z;
                byte b = 0;
                if (!z) {
                    this.Q1 = null;
                    if (this.P1.getReactionsWindow() != null) {
                        this.P1.getReactionsWindow().e();
                    }
                    this.P1.animate().alpha(0.0f).setDuration(150L).setListener(new z08(this, b)).start();
                    return;
                }
                this.P1.k();
                this.P1.setVisibility(0);
                this.P1.setSelectedReaction(this.Q1.getCurrentReaction());
                this.P1.getParent().bringChildToFront(this.P1);
                this.T1 = true;
                this.C1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R1, z ? 1.0f : 0.0f);
                this.P1.setTransitionProgress(this.R1);
                ofFloat.addUpdateListener(new g08(this, (byte) 2));
                ofFloat.addListener(new fh4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q53.g);
                ofFloat.start();
            }
        }
    }

    public final void O0(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            tua tuaVar = this.l1;
            if (tuaVar != null) {
                tuaVar.d();
            }
            tua tuaVar2 = new tua(new wm4(z ? 0.0f : 1000.0f));
            this.l1 = tuaVar2;
            uua uuaVar = new uua();
            uuaVar.i = z ? 1000.0f : 0.0f;
            uuaVar.b(1250.0f);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            if (z) {
                f08 f08Var = this.c1;
                f08Var.setAlpha(0.0f);
                f08Var.setVisibility(0);
            }
            this.l1.b(new s10(this, (byte) 8));
            this.l1.a(new j08(this, z, (byte) 1));
            this.l1.h();
        }
    }

    public final PointF P0(p54 p54Var) {
        float f;
        float f2;
        kr6 kr6Var = this.v0;
        float f3 = kr6Var != null ? 200.0f / kr6Var.c : 200.0f;
        float f4 = 0.2f;
        if (p54Var != null) {
            PointF position = p54Var.getPosition();
            float min = Math.min(p54Var.getHeight(), p54Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = kr6Var != null ? 100.0f / kr6Var.c : 100.0f;
        PointF b0 = b0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                g18 g18Var = this.H0;
                if (i2 >= g18Var.getChildCount()) {
                    break;
                }
                View childAt = g18Var.getChildAt(i2);
                if (!(childAt instanceof p54) || (childAt instanceof k77)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((p54) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - b0.y, 2.0d) + Math.pow(position2.x - b0.x, 2.0d))) < f2) {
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
            b0 = new PointF(b0.x + f3, b0.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return b0;
    }

    @Override // wra, vra
    public final int Q() {
        return this.E1.l - this.C1.getBottomPadding2();
    }

    public final void Q0(int i) {
        if (this.O0 == i || this.P0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.R0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.O0;
        ViewGroup viewGroup = this.b1;
        ViewGroup viewGroup2 = this.a1;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.P0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.v1;
        jb8 e = jb8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = jb8.e(i3).c();
        klb klbVar = this.q1;
        klbVar.a = c;
        this.Z1 = i != 2;
        D0(klbVar, null, false);
        this.Z1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.R0 = duration;
        duration.setInterpolator(q53.f);
        this.R0.addUpdateListener(new mk(this, viewGroup3, viewGroup4, (byte) 3));
        this.R0.addListener(new sq1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.R0.start();
    }

    public final void R0() {
        w08 w08Var = this.E1;
        uz7 uz7Var = this.b1;
        if (uz7Var != null) {
            if (w08Var.c()) {
                uz7Var.a(R.drawable.input_smile);
            } else if (this.k2) {
                uz7Var.a(R.drawable.input_keyboard);
            } else {
                uz7Var.a(R.drawable.msg_add);
            }
        }
        boolean z = w08Var.c() || this.k2;
        boolean z2 = !z;
        gl.P3(1.0f, this.e1, z2, false);
        gl.P3(1.0f, this.d1, z2, false);
        gl.P3(1.0f, this.g1, z, false);
        gl.P3(1.0f, this.f1, z, false);
    }

    public final void S0() {
        p54 p54Var;
        ObjectAnimator objectAnimator = this.Y1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.E0.getParent();
        if (view == null) {
            return;
        }
        w08 w08Var = this.E1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!w08Var.c() || w08Var.d) && this.n2 <= 0) || (p54Var = this.z0) == null) ? 0.0f : view.getScaleY() * (-(p54Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.Y1 = ofFloat;
        ofFloat.setDuration(350L);
        this.Y1.setInterpolator(q53.h);
        this.Y1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0() {
        boolean z;
        byte b = 1;
        if (this.z0 instanceof vqb) {
            w08 w08Var = this.E1;
            if ((w08Var.c() || this.n2 > 0) && !w08Var.d) {
                z = true;
                View view = this.N0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new r6d(b, this, z)).start();
            }
        }
        z = false;
        View view2 = this.N0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new r6d(b, this, z)).start();
    }

    @Override // wz7, sz7
    public final void a() {
        H0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new cp7(this, view, (byte) 17)).start();
    }

    @Override // vra, vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G8));
        hashSet.add(Integer.valueOf(ctb.h5));
        hashSet.add(Integer.valueOf(ctb.j5));
        hashSet.add(Integer.valueOf(ctb.r5));
        hashSet.add(Integer.valueOf(ctb.zf));
        hashSet.add(Integer.valueOf(ctb.Cf));
        hashSet.add(Integer.valueOf(ctb.Ff));
        hashSet.add(Integer.valueOf(ctb.Jf));
        hashSet.add(Integer.valueOf(ctb.Ef));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.Di));
        hashSet.add(Integer.valueOf(ctb.wi));
        hashSet.add(Integer.valueOf(ctb.vi));
        hashSet.add(Integer.valueOf(ctb.xi));
        hashSet.add(Integer.valueOf(ctb.yi));
        hashSet.add(Integer.valueOf(ctb.Bf));
        hashSet.add(Integer.valueOf(ctb.Af));
        hashSet.add(Integer.valueOf(ctb.a7));
    }

    @Override // sz7
    public final void b() {
        setTextType((this.B0 + 1) % 4);
    }

    public final PointF b0() {
        g18 g18Var = this.H0;
        int measuredWidth = g18Var.getMeasuredWidth();
        int measuredHeight = g18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.I1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    @Override // sz7
    public final void c(int i) {
        p54 p54Var = this.z0;
        if (p54Var instanceof vqb) {
            F0((vqb) p54Var, i);
            jb8 e = jb8.e(this.v1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0() {
        boolean z = this.M1;
        g18 g18Var = this.H0;
        boolean z2 = true;
        if (!z && !this.O1) {
            int i = 0;
            loop0: while (true) {
                if (i >= g18Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = g18Var.getChildAt(i);
                boolean z3 = childAt instanceof vqb;
                int i2 = this.v1;
                if (z3) {
                    CharSequence text = ((vqb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (gm gmVar : (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) {
                            TLRPC.Document document = gmVar.document;
                            if (document == null) {
                                document = vl.e(i2, gmVar.getDocumentId());
                            }
                            if (document != null) {
                                vl.g(i2).e(document);
                            }
                            vd4.H(i2);
                            if (cdb.u(document, vd4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof w8b) {
                    TLRPC.Document sticker = ((w8b) childAt).getSticker();
                    vd4.H(i2);
                    if (cdb.u(sticker, vd4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof iu9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < g18Var.getChildCount(); i3++) {
            View childAt2 = g18Var.getChildAt(i3);
            if (childAt2 instanceof p54) {
                ((p54) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView d0(int i, String str) {
        TextView textView = new TextView(getContext());
        aub.X(textView, ctb.E8, this.w1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kr6 kr6Var;
        if ((view == this.E0 || view == this.F0 || view == this.H0 || view == this.G0) && (kr6Var = this.v0) != null) {
            canvas.save();
            r1 = this.D0 ? 0 : gl.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = kr6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * kr6Var.e)) / kr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * kr6Var.f)) / kr6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - gl.M(48.0f))) - scaleY) / 2.0f) + gl.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final yc1 e0() {
        pra paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        yc1 yc1Var = new yc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new klb(1.0f, this.q1.c, -1));
        float f = paintingSize.a / 9.0f;
        o08 o08Var = new o08(this, (byte) 2);
        yc1Var.y0 = (int) (0.5f * f);
        yc1Var.z0 = (int) (f * 2.0f);
        yc1Var.A0 = o08Var;
        final byte b = 1;
        yc1Var.B0 = true;
        yc1Var.setStickyX(2);
        yc1Var.setDelegate(this);
        yc1Var.setMaxWidth(this.H1 - gl.M(32.0f));
        yc1Var.setTypeface(jb8.e(this.v1).j);
        yc1Var.setType(3);
        tc1 tc1Var = this.a2;
        if (tc1Var != null) {
            tc1Var.b(yc1Var);
        } else {
            final uh4 uh4Var = this.c2;
            Objects.requireNonNull(uh4Var);
            yc1Var.setPositionProvider(new hp6(uh4Var, (byte) 27));
            final byte b2 = 0;
            yc1Var.setOnEditing(new shc() { // from class: s08
                @Override // shc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            uh4Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            uh4Var.H(((Long) obj).longValue());
                            break;
                    }
                }
            });
            yc1Var.setOnSeek(new shc() { // from class: s08
                @Override // shc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            uh4Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            uh4Var.H(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.H0.addView(yc1Var, uxe.c(-2.0f, -2));
        F0(yc1Var, 1);
        c0();
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            yc1Var.j(1.0f / kr6Var.c);
            yc1Var.f(-(kr6Var.k + kr6Var.d));
        }
        return yc1Var;
    }

    public final w96 f0(k96 k96Var) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        g18 g18Var = this.H0;
        float measuredWidth = g18Var.getMeasuredWidth() <= 0 ? this.H1 : g18Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - gl.M(58.0f);
        w96 w96Var = new w96(getContext(), P0, this.v1, k96Var, measuredWidth / 360.0f, M);
        if (P0.x == g18Var.getMeasuredWidth() / 2.0f) {
            w96Var.setStickyX(2);
        }
        if (P0.y == g18Var.getMeasuredHeight() / 2.0f) {
            w96Var.setStickyY(2);
        }
        klb klbVar = this.q1;
        if (klbVar != null && (i = klbVar.a) != -47814) {
            w96Var.setColor(i);
        }
        w96Var.setDelegate(this);
        w96Var.setMaxWidth(M);
        g18Var.addView(w96Var, uxe.c(-2.0f, -2));
        c0();
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            w96Var.j(1.0f / kr6Var.c);
            w96Var.f(-(kr6Var.k + kr6Var.d));
        }
        return w96Var;
    }

    public final ah6 g0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        g18 g18Var = this.H0;
        float measuredWidth = g18Var.getMeasuredWidth() <= 0 ? this.H1 : g18Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - gl.M(58.0f);
        ah6 ah6Var = new ah6(getContext(), P0, this.v1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (P0.x == g18Var.getMeasuredWidth() / 2.0f) {
            ah6Var.setStickyX(2);
        }
        if (P0.y == g18Var.getMeasuredHeight() / 2.0f) {
            ah6Var.setStickyY(2);
        }
        klb klbVar = this.q1;
        if (klbVar != null && (i = klbVar.a) != -47814) {
            ah6Var.setColor(i);
        }
        ah6Var.setDelegate(this);
        ah6Var.setMaxWidth(M);
        g18Var.addView(ah6Var, uxe.c(-2.0f, -2));
        c0();
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            ah6Var.j(1.0f / kr6Var.c);
            ah6Var.f(-(kr6Var.k + kr6Var.d));
        }
        return ah6Var;
    }

    public int getAdditionalBottom() {
        return gl.M(24.0f);
    }

    public int getAdditionalTop() {
        return gl.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.E0.c(true, false);
    }

    public View getBottomLayout() {
        return this.J0;
    }

    public View getCancelView() {
        return this.q0;
    }

    public float getCropRotation() {
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            return kr6Var.d + kr6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.r0;
    }

    public View getEntitiesView() {
        return this.H0;
    }

    public long getLcm() {
        return this.W0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        gm[] gmVarArr;
        g18 g18Var = this.H0;
        int childCount = g18Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = g18Var.getChildAt(i);
            if (childAt instanceof w8b) {
                TLRPC.Document sticker = ((w8b) childAt).getSticker();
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
            } else if (childAt instanceof vqb) {
                CharSequence text = ((vqb) childAt).getText();
                if ((text instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) != null) {
                    for (gm gmVar : gmVarArr) {
                        if (gmVar != null) {
                            TLRPC.Document document = gmVar.document;
                            if (document == null) {
                                document = vl.e(this.v1, gmVar.getDocumentId());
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
        return Arrays.asList(this.E0, this.F0, this.H0, this.G0);
    }

    public View getRenderInputView() {
        return this.F0;
    }

    public if9 getRenderView() {
        return this.E0;
    }

    public p54 getSelectedEntity() {
        return this.z0;
    }

    public View getSelectionEntitiesView() {
        return this.G0;
    }

    public View getTextDimView() {
        return this.N0;
    }

    public View getTopLayout() {
        return this.I0;
    }

    public View getWeightChooserView() {
        return this.T0;
    }

    @Override // qgb
    public final boolean h(MotionEvent motionEvent) {
        if (this.g2) {
            return false;
        }
        if (this.z0 != null) {
            C0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.E0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final fe8 h0(String str, boolean z) {
        float f;
        pra praVar;
        this.f2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ae4.g(e, true);
            f = 1.0f;
        }
        g18 g18Var = this.H0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.H1, g18Var.getMeasuredWidth()) * 0.5d);
            praVar = new pra(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.I1, g18Var.getMeasuredHeight()) * 0.5d);
            praVar = new pra(f * floor2, floor2);
        }
        pra praVar2 = praVar;
        Pair O0 = gl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = praVar2.a;
            praVar2.a = praVar2.b;
            praVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        fe8 fe8Var = new fe8(context, b0, praVar2, str, intValue);
        fe8Var.setDelegate(this);
        g18Var.addView(fe8Var);
        c0();
        return fe8Var;
    }

    @Override // n54
    public final boolean i(p54 p54Var) {
        return C0(p54Var, true);
    }

    public final j89 i0(boolean z) {
        String str;
        pra praVar = new pra(gl.M(106.0f), gl.M(106.0f));
        PointF b0 = b0();
        g18 g18Var = this.H0;
        if (g18Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < g18Var.getChildCount(); i++) {
                    View childAt = g18Var.getChildAt(i);
                    if (zye.a(b0.x, b0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < gl.M(6.0f)) {
                        break;
                    }
                }
                b0.x = (g18Var.getMeasuredWidth() * 0.05f) + b0.x;
                b0.y = (g18Var.getMeasuredHeight() * 0.05f) + b0.y;
                b0.x = Utilities.i(b0.x, g18Var.getMeasuredWidth(), 0.0f);
                b0.y = Utilities.i(b0.y, g18Var.getMeasuredHeight(), 0.0f);
            }
        }
        j89 j89Var = new j89(getContext(), b0);
        j89Var.t0 = new bfb(j89Var);
        j89Var.u0 = new bfb(j89Var);
        j89Var.v0 = new g89(j89Var);
        j89Var.w0 = new g89(j89Var);
        lm lmVar = new lm(j89Var);
        j89Var.y0 = lmVar;
        lm lmVar2 = new lm(j89Var);
        j89Var.z0 = lmVar2;
        j89Var.B0 = 1.0f;
        j89Var.s0 = praVar;
        lmVar2.e(true, 1.0f);
        lmVar.e(true, 1.0f);
        ArrayList arrayList = ov6.d0(bgc.t0).h;
        g89 g89Var = j89Var.v0;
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
        m99 b = m99.b(str);
        j89Var.x0 = b;
        g89Var.e(b);
        j89Var.k();
        j89Var.setDelegate(this);
        g18Var.addView(j89Var);
        c0();
        if (z) {
            A0(j89Var);
            C0(j89Var, true);
        }
        return j89Var;
    }

    public final iu9 j0(String str, boolean z) {
        this.f2 = true;
        this.h2 = true;
        n0();
        g18 g18Var = this.H0;
        int measuredWidth = g18Var.getMeasuredWidth();
        g18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        pra praVar = new pra(floor, floor);
        iu9 iu9Var = new iu9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - gl.M(16.0f), (praVar.b / 2.0f) + gl.M(72.0f)), praVar, str);
        iu9Var.setDelegate(this);
        g18Var.addView(iu9Var);
        c0();
        byte b = 0;
        if (z) {
            A0(iu9Var);
            post(new q08(this, iu9Var, b));
        }
        this.h2 = false;
        return iu9Var;
    }

    public final d18 k0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            f = -(kr6Var.k + kr6Var.d);
            f2 = 0.75f / kr6Var.c;
        } else {
            f = 0.0f;
        }
        y16 y16Var = new y16(b0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        d18 d18Var = new d18(context, y16Var.a, y16Var.c, y16Var.b, new pra(floor, floor), document, obj);
        boolean B4 = a87.B4(document);
        ImageReceiver imageReceiver = d18Var.z0;
        if (B4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        d18Var.setDelegate(this);
        this.H0.addView(d18Var);
        c0();
        return d18Var;
    }

    public final vqb l0(boolean z) {
        pra paintingSize = getPaintingSize();
        PointF P0 = P0(null);
        vqb vqbVar = new vqb(getContext(), P0, (int) (paintingSize.a / 9.0f), "", this.q1, this.B0);
        float f = paintingSize.a / 9.0f;
        o08 o08Var = new o08(this, (byte) 0);
        vqbVar.y0 = (int) (0.5f * f);
        vqbVar.z0 = (int) (f * 2.0f);
        vqbVar.A0 = o08Var;
        float f2 = P0.x;
        g18 g18Var = this.H0;
        if (f2 == g18Var.getMeasuredWidth() / 2.0f) {
            vqbVar.setStickyX(2);
        }
        if (P0.y == g18Var.getMeasuredHeight() / 2.0f) {
            vqbVar.setStickyY(2);
        }
        vqbVar.setDelegate(this);
        vqbVar.setMaxWidth(this.H1 - gl.M(32.0f));
        int i = this.v1;
        vqbVar.setTypeface(jb8.e(i).j);
        vqbVar.setType(jb8.e(i).h);
        g18Var.addView(vqbVar, uxe.c(-2.0f, -2));
        c0();
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            vqbVar.j(1.0f / kr6Var.c);
            vqbVar.f(-(kr6Var.k + kr6Var.d));
        }
        if (z) {
            A0(vqbVar);
            vqbVar.q();
            C0(vqbVar, false);
            vqbVar.getFocusedView().requestFocus();
            gl.F3(vqbVar.getFocusedView());
            this.A0 = true;
            int i2 = jb8.e(i).g;
            uz7 uz7Var = this.b1;
            uz7Var.d(i2, true);
            uz7Var.setOutlineType(jb8.e(i).h);
        }
        return vqbVar;
    }

    public final m2d m0(j2d j2dVar) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        g18 g18Var = this.H0;
        float measuredWidth = g18Var.getMeasuredWidth() <= 0 ? this.H1 : g18Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - gl.M(58.0f);
        m2d m2dVar = new m2d(getContext(), P0, this.v1, j2dVar, measuredWidth / 240.0f, M);
        if (P0.x == g18Var.getMeasuredWidth() / 2.0f) {
            m2dVar.setStickyX(2);
        }
        if (P0.y == g18Var.getMeasuredHeight() / 2.0f) {
            m2dVar.setStickyY(2);
        }
        klb klbVar = this.q1;
        if (klbVar != null && (i = klbVar.a) != -47814) {
            m2dVar.setColor(i);
        }
        m2dVar.setDelegate(this);
        m2dVar.setMaxWidth(M);
        g18Var.addView(m2dVar, uxe.c(-2.0f, -2));
        c0();
        kr6 kr6Var = this.v0;
        if (kr6Var != null) {
            m2dVar.j(1.0f / kr6Var.c);
            m2dVar.f(-(kr6Var.k + kr6Var.d));
        }
        return m2dVar;
    }

    public final void n0() {
        int i = 0;
        while (true) {
            g18 g18Var = this.H0;
            if (i >= g18Var.getChildCount()) {
                return;
            }
            View childAt = g18Var.getChildAt(i);
            if (childAt instanceof iu9) {
                byte b = 1;
                if (this.z0 == childAt) {
                    C0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(q53.h).withEndAction(new q08(this, (iu9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // n54
    public final boolean o() {
        return !(this.z0 instanceof k77);
    }

    public abstract void o0();

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        tc1 tc1Var = this.a2;
        if (tc1Var != null) {
            tc1Var.f(null);
            uc1 uc1Var = tc1Var.c;
            if (uc1Var != null) {
                uc1Var.e();
                tc1Var.c = null;
            }
            tc1Var.a.f(false);
        }
        this.c2.f(false);
        y89 y89Var = this.P1;
        if (y89Var != null) {
            gl.C2(y89Var);
            this.P1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        oc1 oc1Var;
        this.w0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = gl.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.s0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.x0.a;
        p54 p54Var = this.z0;
        if (p54Var != null) {
            p54Var.m();
        }
        measureChild(this.J0, i, i2);
        measureChild(this.T0, i, i2);
        measureChild(this.L0, i, i2);
        tc1 tc1Var = this.a2;
        if (tc1Var != null && (oc1Var = tc1Var.e) != null) {
            oc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.K0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.n2 - this.C1.getPaddingUnderContainer(), Q()), TLObject.FLAG_30));
        FrameLayout frameLayout = this.I0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), gl.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.w0 = false;
        if (gl.M(20.0f) >= 0 && !this.k2 && !this.m2) {
            this.w0 = true;
            t0();
            this.w0 = false;
        }
        if (gl.M(20.0f) >= 0) {
            return;
        }
        t0();
    }

    @Override // n54
    public final boolean p() {
        return !this.A0;
    }

    public final k77 p0() {
        int i = 0;
        while (true) {
            g18 g18Var = this.H0;
            if (i >= g18Var.getChildCount()) {
                return null;
            }
            View childAt = g18Var.getChildAt(i);
            if (childAt instanceof k77) {
                return (k77) childAt;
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
    public final Bitmap q0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, cdb cdbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        g18 g18Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        k77 k77Var;
        c77 c77Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        rl1 rl1Var;
        yza yzaVar;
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
        l18 l18Var = this;
        f18 f18Var = l18Var.E0;
        int i6 = 0;
        g18 g18Var2 = l18Var.H0;
        byte b2 = 1;
        if (z) {
            createBitmap = f18Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, g18Var2.getMeasuredWidth()), Math.max(1, g18Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                l18Var.W0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < g18Var2.getChildCount(); i++) {
                    if (g18Var2.getChildAt(i) instanceof p54) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = g18Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = g18Var2.getChildAt(i7);
                        if (childAt instanceof p54) {
                            p54 p54Var = (p54) childAt;
                            p54Var.getPosition();
                            qjc qjcVar = new qjc();
                            if (!(p54Var instanceof yc1)) {
                                if (arrayList != null) {
                                    boolean z12 = p54Var instanceof vqb;
                                    int i8 = l18Var.v1;
                                    if (z12) {
                                        qjcVar.a = b2;
                                        vqb vqbVar = (vqb) p54Var;
                                        CharSequence text = vqbVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            g18Var = g18Var2;
                                            gm[] gmVarArr = (gm[]) spanned2.getSpans(i6, text.length(), gm.class);
                                            if (gmVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < gmVarArr.length) {
                                                    gm gmVar = gmVarArr[i9];
                                                    gm[] gmVarArr2 = gmVarArr;
                                                    TLRPC.Document document = gmVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = vl.e(i8, gmVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        vl.g(i8).e(document);
                                                    }
                                                    pjc pjcVar = new pjc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    pjcVar.document_id = gmVar.getDocumentId();
                                                    pjcVar.document = document;
                                                    pjcVar.offset = spanned2.getSpanStart(gmVar);
                                                    pjcVar.length = spanned2.getSpanEnd(gmVar) - pjcVar.offset;
                                                    vd4.H(i8);
                                                    pjcVar.a = vd4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(pjcVar.a).exists()) {
                                                            break;
                                                        }
                                                        vd4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        pjcVar.a = vd4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean K2 = a87.K2(pjcVar.document, z11);
                                                    if (K2 || u0(pjcVar.document)) {
                                                        pjcVar.c = (byte) (pjcVar.c | (K2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (a87.B4(pjcVar.document)) {
                                                        pjcVar.c = (byte) (pjcVar.c | 8);
                                                    }
                                                    qjcVar.k.add(pjcVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        l18Var.W0 = l18Var.W0.multiply(valueOf).divide(l18Var.W0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    gmVarArr = gmVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            g18Var = g18Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        qjcVar.j = text.toString();
                                        qjcVar.b = (byte) vqbVar.getType();
                                        qjcVar.l = vqbVar.getSwatch().a;
                                        qjcVar.m = vqbVar.getTextSize();
                                        qjcVar.n = vqbVar.getTypeface();
                                        qjcVar.p = vqbVar.getAlign();
                                    } else {
                                        g18Var = g18Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (p54Var instanceof w8b) {
                                            qjcVar.a = (byte) 0;
                                            w8b w8bVar = (w8b) p54Var;
                                            pra baseSize = w8bVar.getBaseSize();
                                            qjcVar.f = baseSize.a;
                                            qjcVar.g = baseSize.b;
                                            qjcVar.B = w8bVar.getSticker();
                                            qjcVar.C = w8bVar.getParentObject();
                                            TLRPC.Document sticker = w8bVar.getSticker();
                                            vd4.H(bgc.t0);
                                            qjcVar.j = vd4.L(sticker, null, true, true).getAbsolutePath();
                                            if (a87.K2(sticker, true) || u0(sticker)) {
                                                boolean K22 = a87.K2(sticker, true);
                                                qjcVar.b = (byte) (qjcVar.b | (K22 ? (byte) 1 : (byte) 4));
                                                r21 = (K22 || u0(sticker)) ? w8bVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    l18Var.W0 = l18Var.W0.multiply(valueOf2).divide(l18Var.W0.gcd(valueOf2));
                                                }
                                            }
                                            if (a87.B4(sticker)) {
                                                qjcVar.l = -1;
                                                qjcVar.b = (byte) (qjcVar.b | 8);
                                            }
                                            if (w8bVar.v0) {
                                                qjcVar.b = (byte) (qjcVar.b | 2);
                                            }
                                        } else if (p54Var instanceof fe8) {
                                            fe8 fe8Var = (fe8) p54Var;
                                            qjcVar.a = (byte) 2;
                                            pra baseSize2 = fe8Var.getBaseSize();
                                            qjcVar.f = baseSize2.a;
                                            qjcVar.g = baseSize2.b;
                                            qjcVar.j = fe8Var.q(i8);
                                            qjcVar.u = fe8Var.J0;
                                            if (fe8Var.v0) {
                                                qjcVar.b = (byte) (qjcVar.b | 2);
                                            }
                                        } else if (p54Var instanceof ah6) {
                                            ah6 ah6Var = (ah6) p54Var;
                                            sg6 sg6Var = ah6Var.s0;
                                            qjcVar.a = (byte) 3;
                                            qjcVar.b = (byte) ah6Var.getType();
                                            qjcVar.f = sg6Var.getWidth();
                                            qjcVar.g = sg6Var.getHeight();
                                            qjcVar.j = sg6Var.getText();
                                            qjcVar.l = ah6Var.t0 ? ah6Var.getColor() : 0;
                                            qjcVar.Q = sg6Var.E;
                                            qjcVar.O = ah6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = ah6Var.x0;
                                            qjcVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = sg6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                pjc pjcVar2 = new pjc();
                                                pjcVar2.document_id = codeEmojiDocument.id;
                                                pjcVar2.document = codeEmojiDocument;
                                                vd4.H(i8);
                                                pjcVar2.a = vd4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean K23 = a87.K2(pjcVar2.document, true);
                                                if (K23 || u0(pjcVar2.document)) {
                                                    pjcVar2.c = (byte) (pjcVar2.c | (K23 ? (byte) 1 : (byte) 4));
                                                }
                                                qjcVar.k.add(pjcVar2);
                                            }
                                        } else if (p54Var instanceof m2d) {
                                            m2d m2dVar = (m2d) p54Var;
                                            sg6 sg6Var2 = m2dVar.s0;
                                            qjcVar.a = (byte) 8;
                                            qjcVar.b = (byte) m2dVar.getType();
                                            qjcVar.f = sg6Var2.getWidth();
                                            qjcVar.g = sg6Var2.getHeight();
                                            qjcVar.j = sg6Var2.getText();
                                            qjcVar.l = m2dVar.t0 ? m2dVar.getColor() : 0;
                                            qjcVar.Q = sg6Var2.E;
                                            qjcVar.P = m2dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = m2dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = sg6Var2.f.getColor();
                                            qjcVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = sg6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                pjc pjcVar3 = new pjc();
                                                pjcVar3.document_id = codeEmojiDocument2.id;
                                                pjcVar3.document = codeEmojiDocument2;
                                                vd4.H(i8);
                                                pjcVar3.a = vd4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean K24 = a87.K2(pjcVar3.document, true);
                                                if (K24 || u0(pjcVar3.document)) {
                                                    pjcVar3.c = (byte) (pjcVar3.c | (K24 ? (byte) 1 : (byte) 4));
                                                }
                                                qjcVar.k.add(pjcVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(qjcVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            qjcVar.q = view.getWidth();
                                            qjcVar.r = view.getHeight();
                                            qjcVar.f = (view.getWidth() * scaleX) / g18Var.getMeasuredWidth();
                                            qjcVar.g = (view.getHeight() * scaleY) / g18Var.getMeasuredHeight();
                                            qjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / g18Var.getMeasuredWidth();
                                            qjcVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / g18Var.getMeasuredHeight();
                                            qjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            qjcVar.y = ((view.getWidth() / 2.0f) + x) / g18Var.getMeasuredWidth();
                                            qjcVar.z = ((view.getHeight() / 2.0f) + y) / g18Var.getMeasuredHeight();
                                            qjcVar.w = qjcVar.q / g18Var.getMeasuredWidth();
                                            qjcVar.x = qjcVar.r / g18Var.getMeasuredHeight();
                                            qjcVar.v = scaleX;
                                            if (p54Var instanceof k77) {
                                                z9 = z7;
                                                if (p54Var instanceof w8b) {
                                                    float v = ((w8b) p54Var).z0.v();
                                                    float f = (qjcVar.f / 2.0f) + qjcVar.c;
                                                    float f2 = (qjcVar.g / 2.0f) + qjcVar.d;
                                                    float measuredWidth = g18Var.getMeasuredWidth() / g18Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (qjcVar.f * measuredWidth) / v;
                                                        qjcVar.g = f3;
                                                        qjcVar.r = (int) (qjcVar.q / v);
                                                        qjcVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (qjcVar.g / measuredWidth) * v;
                                                        qjcVar.f = f4;
                                                        qjcVar.q = (int) (qjcVar.r * v);
                                                        qjcVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = qjcVar.N;
                                                    if (mediaArea3 != null && (((z10 = p54Var instanceof ah6)) || (p54Var instanceof m2d) || (p54Var instanceof w96) || (p54Var instanceof j89))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = qjcVar.c;
                                                        float f6 = qjcVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((qjcVar.g / 2.0f) + qjcVar.d) * 100.0f;
                                                        if (z10) {
                                                            sg6 sg6Var3 = ((ah6) p54Var).s0;
                                                            mediaAreaCoordinates2.w = mm9.e((sg6Var3.J << 1) * scaleX, g18Var.getMeasuredWidth(), f6, 100.0f);
                                                            qjcVar.N.coordinates.h = mm9.e((sg6Var3.K << 1) * scaleY, g18Var.getMeasuredHeight(), qjcVar.g, 100.0f);
                                                        } else if (p54Var instanceof m2d) {
                                                            sg6 sg6Var4 = ((m2d) p54Var).s0;
                                                            mediaAreaCoordinates2.w = mm9.e((sg6Var4.J << 1) * scaleX, g18Var.getMeasuredWidth(), f6, 100.0f);
                                                            qjcVar.N.coordinates.h = mm9.e((sg6Var4.K << 1) * scaleY, g18Var.getMeasuredHeight(), qjcVar.g, 100.0f);
                                                        } else if (p54Var instanceof w96) {
                                                            l96 l96Var = ((w96) p54Var).s0;
                                                            mediaAreaCoordinates2.w = mm9.e((l96Var.f << 1) * scaleX, g18Var.getMeasuredWidth(), f6, 100.0f);
                                                            qjcVar.N.coordinates.h = mm9.e((l96Var.h << 1) * scaleY, g18Var.getMeasuredHeight(), qjcVar.g, 100.0f);
                                                        } else if (p54Var instanceof j89) {
                                                            j89 j89Var = (j89) p54Var;
                                                            float padding = ((j89Var.getPadding() << 1) * scaleX) / g18Var.getMeasuredWidth();
                                                            float padding2 = ((j89Var.getPadding() << 1) * scaleX) / g18Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = qjcVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (qjcVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (qjcVar.g - padding2) * 100.0f;
                                                        }
                                                        qjcVar.N.coordinates.rotation = ((-qjcVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((ah6) p54Var).s0.getRadius();
                                                        } else if (p54Var instanceof m2d) {
                                                            radius = ((m2d) p54Var).s0.getRadius();
                                                        } else if (p54Var instanceof w96) {
                                                            radius = ((w96) p54Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                k77 k77Var2 = (k77) p54Var;
                                                d77 d77Var = k77Var2.t0;
                                                c77 c77Var2 = k77Var2.s0;
                                                RectF rectF = gl.P;
                                                z9 = z7;
                                                double r = k77Var2.r(rectF);
                                                rectF.offset(c77Var2.getX(), c77Var2.getY());
                                                rectF.offset(d77Var.getX(), d77Var.getY());
                                                qjcVar.N.coordinates.x = (((rectF.centerX() * scaleX) + mm9.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / g18Var.getMeasuredWidth()) * 100.0f;
                                                qjcVar.N.coordinates.y = (((rectF.centerY() * scaleY) + mm9.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / g18Var.getMeasuredHeight()) * 100.0f;
                                                qjcVar.N.coordinates.w = ((rectF.width() * scaleX) / g18Var.getMeasuredWidth()) * 100.0f;
                                                qjcVar.N.coordinates.h = ((rectF.height() * scaleY) / g18Var.getMeasuredHeight()) * 100.0f;
                                                qjcVar.N.coordinates.rotation = ((-qjcVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = qjcVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (p54Var instanceof w96) {
                                                w96 w96Var = (w96) p54Var;
                                                l96 l96Var2 = w96Var.s0;
                                                qjcVar.a = (byte) 7;
                                                if (l96Var2.e()) {
                                                    qjcVar.b = (byte) l96Var2.getPreviewType();
                                                } else {
                                                    qjcVar.b = (byte) w96Var.getType();
                                                }
                                                qjcVar.f = l96Var2.getWidth();
                                                qjcVar.g = l96Var2.getHeight();
                                                qjcVar.l = w96Var.v0 ? w96Var.getColor() : 0;
                                                qjcVar.Q = l96Var2.e;
                                                qjcVar.a0 = w96Var.w0;
                                                boolean z13 = l96Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = l96Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        iq5.z().K(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    k96 k96Var = qjcVar.a0;
                                                    k96Var.a |= 4;
                                                    k96Var.i = l96Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                qjcVar.N = tL_mediaAreaUrl;
                                                k96 k96Var2 = w96Var.w0;
                                                if (k96Var2 != null) {
                                                    TLRPC.WebPage webPage = k96Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? w96Var.w0.c : w96Var.w0.d.url;
                                                    qjcVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (p54Var instanceof j89) {
                                                    j89 j89Var2 = (j89) p54Var;
                                                    qjcVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    qjcVar.N = tL_mediaAreaSuggestedReaction;
                                                    m99 currentReaction = j89Var2.getCurrentReaction();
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
                                                    qjcVar.N.dark = j89Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = qjcVar.N;
                                                    mediaArea4.flipped = j89Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (p54Var instanceof iu9) {
                                                    iu9 iu9Var = (iu9) p54Var;
                                                    pra baseSize3 = iu9Var.getBaseSize();
                                                    qjcVar.f = baseSize3.a;
                                                    qjcVar.g = baseSize3.b;
                                                    qjcVar.a = (byte) 5;
                                                    if (cdbVar != null) {
                                                        qjcVar.j = cdbVar.o0.getAbsolutePath();
                                                        qjcVar.R = cdbVar.r0;
                                                        long j = cdbVar.q0;
                                                        qjcVar.U = j;
                                                        float f7 = j;
                                                        qjcVar.S = (long) (cdbVar.s0 * f7);
                                                        qjcVar.T = (long) (cdbVar.t0 * f7);
                                                    }
                                                    qjcVar.b = (byte) 4;
                                                    if (iu9Var.t0) {
                                                        qjcVar.b = (byte) 6;
                                                    }
                                                } else if (p54Var instanceof k77) {
                                                    k77 k77Var3 = (k77) p54Var;
                                                    c77 c77Var3 = k77Var3.s0;
                                                    ArrayList arrayList3 = k77Var3.u0;
                                                    d77 d77Var2 = k77Var3.t0;
                                                    qjcVar.a = (byte) 6;
                                                    int width = k77Var3.getWidth();
                                                    qjcVar.q = width;
                                                    qjcVar.f = width;
                                                    int height = k77Var3.getHeight();
                                                    qjcVar.r = height;
                                                    qjcVar.g = height;
                                                    a87 a87Var = arrayList3.size() > 0 ? (a87) arrayList3.get(0) : null;
                                                    if (a87Var != null && (message = a87Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            qjcVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= d77Var2.getChildCount()) {
                                                                    rl1Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = d77Var2.getChildAt(i14);
                                                                if (childAt2 instanceof rl1) {
                                                                    rl1Var = (rl1) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (rl1Var == null || (yzaVar = rl1Var.I0) == null || (imageReceiver3 = yzaVar.d) == null) {
                                                                k77Var = k77Var3;
                                                                c77Var = c77Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (cdbVar != null) {
                                                                        Matrix matrix = cdbVar.n0;
                                                                        if (cdbVar.K) {
                                                                            matrix.reset();
                                                                            if (d77Var2.getChildCount() == 1) {
                                                                                view3 = d77Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof yc2 ? ((yc2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, cdbVar.k0), imageReceiver2.O0 / Math.max(1, cdbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((cdbVar.k0 * max) / 2.0f), imageReceiver2.s() - ((cdbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(c77Var.getX(), c77Var.getY());
                                                                                matrix.postTranslate(d77Var2.getX(), d77Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(k77Var.getScaleX(), k77Var.getScaleY(), k77Var.getPivotX(), k77Var.getPivotY());
                                                                                matrix.postRotate(k77Var.getRotation(), k77Var.getPivotX(), k77Var.getPivotY());
                                                                                matrix.postTranslate(k77Var.getX(), k77Var.getY());
                                                                                matrix.postScale(1.0f / g18Var.getWidth(), 1.0f / g18Var.getHeight());
                                                                                matrix.postScale(cdbVar.i0, cdbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(qjcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                qjcVar.q = view.getWidth();
                                                                qjcVar.r = view.getHeight();
                                                                qjcVar.f = (view.getWidth() * scaleX) / g18Var.getMeasuredWidth();
                                                                qjcVar.g = (view.getHeight() * scaleY2) / g18Var.getMeasuredHeight();
                                                                qjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / g18Var.getMeasuredWidth();
                                                                qjcVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / g18Var.getMeasuredHeight();
                                                                qjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                qjcVar.y = ((view.getWidth() / 2.0f) + x2) / g18Var.getMeasuredWidth();
                                                                qjcVar.z = ((view.getHeight() / 2.0f) + y2) / g18Var.getMeasuredHeight();
                                                                qjcVar.w = qjcVar.q / g18Var.getMeasuredWidth();
                                                                qjcVar.x = qjcVar.r / g18Var.getMeasuredHeight();
                                                                qjcVar.v = scaleX;
                                                                if (p54Var instanceof k77) {
                                                                }
                                                                mediaArea = qjcVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) i2b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = gl.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + rl1Var.getX() + d77Var2.getX() + rl1Var.G0;
                                                                    float s = imageReceiver3.s() + rl1Var.getY() + d77Var2.getY() + rl1Var.H0;
                                                                    qjc qjcVar2 = new qjc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    qjcVar2.a = (byte) 0;
                                                                    qjcVar2.f = M;
                                                                    qjcVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    qjcVar2.B = document2;
                                                                    qjcVar2.C = starGift;
                                                                    vd4.H(bgc.t0);
                                                                    qjcVar2.j = vd4.M(document2, true).getAbsolutePath();
                                                                    if (a87.K2(document2, true) || u0(document2)) {
                                                                        boolean K25 = a87.K2(document2, true);
                                                                        qjcVar2.b = (byte) (qjcVar2.b | (K25 ? (byte) 1 : (byte) 4));
                                                                        r69 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (K25 || u0(document2))) {
                                                                            r21 = y3.m();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            l18Var.W0 = l18Var.W0.multiply(valueOf3).divide(l18Var.W0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    qjcVar2.q = i15;
                                                                    qjcVar2.r = i15;
                                                                    qjcVar2.f = (M * scaleX2) / g18Var.getMeasuredWidth();
                                                                    qjcVar2.g = (M * scaleY3) / g18Var.getMeasuredHeight();
                                                                    qjcVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    qjcVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float x4 = mm9.x(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    k77Var = k77Var3;
                                                                    c77Var = c77Var3;
                                                                    view = childAt;
                                                                    double d2 = x4;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x5 = mm9.x(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    qjcVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x5)) + qjcVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x5) + (Math.sin(rotation) * d2) + qjcVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + qjcVar2.c;
                                                                    qjcVar2.c = f9;
                                                                    qjcVar2.d = (f8 * scaleY3) + cos;
                                                                    qjcVar2.c = f9 / g18Var.getMeasuredWidth();
                                                                    qjcVar2.d /= g18Var.getMeasuredHeight();
                                                                    qjcVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    qjcVar2.v = scaleX2;
                                                                    arrayList.add(qjcVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    k77Var = k77Var3;
                                                                    c77Var = c77Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(qjcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                qjcVar.q = view.getWidth();
                                                                qjcVar.r = view.getHeight();
                                                                qjcVar.f = (view.getWidth() * scaleX) / g18Var.getMeasuredWidth();
                                                                qjcVar.g = (view.getHeight() * scaleY22) / g18Var.getMeasuredHeight();
                                                                qjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / g18Var.getMeasuredWidth();
                                                                qjcVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / g18Var.getMeasuredHeight();
                                                                qjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                qjcVar.y = ((view.getWidth() / 2.0f) + x22) / g18Var.getMeasuredWidth();
                                                                qjcVar.z = ((view.getHeight() / 2.0f) + y22) / g18Var.getMeasuredHeight();
                                                                qjcVar.w = qjcVar.q / g18Var.getMeasuredWidth();
                                                                qjcVar.x = qjcVar.r / g18Var.getMeasuredHeight();
                                                                qjcVar.v = scaleX;
                                                                if (p54Var instanceof k77) {
                                                                }
                                                                mediaArea = qjcVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    k77Var = k77Var3;
                                                    c77Var = c77Var3;
                                                    view = childAt;
                                                    if (a87Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        qjcVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) qjcVar.N).channel = fg7.s1(i8).h1(-cdb.p(a87Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) qjcVar.N;
                                                        Boolean C = cdb.C(a87Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? a87Var.k.fwd_from.channel_post : a87Var.e1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        qjcVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(qjcVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    qjcVar.q = view.getWidth();
                                                    qjcVar.r = view.getHeight();
                                                    qjcVar.f = (view.getWidth() * scaleX) / g18Var.getMeasuredWidth();
                                                    qjcVar.g = (view.getHeight() * scaleY222) / g18Var.getMeasuredHeight();
                                                    qjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / g18Var.getMeasuredWidth();
                                                    qjcVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / g18Var.getMeasuredHeight();
                                                    qjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    qjcVar.y = ((view.getWidth() / 2.0f) + x222) / g18Var.getMeasuredWidth();
                                                    qjcVar.z = ((view.getHeight() / 2.0f) + y222) / g18Var.getMeasuredHeight();
                                                    qjcVar.w = qjcVar.q / g18Var.getMeasuredWidth();
                                                    qjcVar.x = qjcVar.r / g18Var.getMeasuredHeight();
                                                    qjcVar.v = scaleX;
                                                    if (p54Var instanceof k77) {
                                                    }
                                                    mediaArea = qjcVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(qjcVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                qjcVar.q = view.getWidth();
                                                qjcVar.r = view.getHeight();
                                                qjcVar.f = (view.getWidth() * scaleX) / g18Var.getMeasuredWidth();
                                                qjcVar.g = (view.getHeight() * scaleY2222) / g18Var.getMeasuredHeight();
                                                qjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / g18Var.getMeasuredWidth();
                                                qjcVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / g18Var.getMeasuredHeight();
                                                qjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                qjcVar.y = ((view.getWidth() / 2.0f) + x2222) / g18Var.getMeasuredWidth();
                                                qjcVar.z = ((view.getHeight() / 2.0f) + y2222) / g18Var.getMeasuredHeight();
                                                qjcVar.w = qjcVar.q / g18Var.getMeasuredWidth();
                                                qjcVar.x = qjcVar.r / g18Var.getMeasuredHeight();
                                                qjcVar.v = scaleX;
                                                if (p54Var instanceof k77) {
                                                }
                                                mediaArea = qjcVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            l18Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            g18Var2 = g18Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(qjcVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    qjcVar.q = view.getWidth();
                                    qjcVar.r = view.getHeight();
                                    qjcVar.f = (view.getWidth() * scaleX) / g18Var.getMeasuredWidth();
                                    qjcVar.g = (view.getHeight() * scaleY22222) / g18Var.getMeasuredHeight();
                                    qjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / g18Var.getMeasuredWidth();
                                    qjcVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / g18Var.getMeasuredHeight();
                                    qjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    qjcVar.y = ((view.getWidth() / 2.0f) + x22222) / g18Var.getMeasuredWidth();
                                    qjcVar.z = ((view.getHeight() / 2.0f) + y22222) / g18Var.getMeasuredHeight();
                                    qjcVar.w = qjcVar.q / g18Var.getMeasuredWidth();
                                    qjcVar.x = qjcVar.r / g18Var.getMeasuredHeight();
                                    qjcVar.v = scaleX;
                                    if (p54Var instanceof k77) {
                                    }
                                    mediaArea = qjcVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    g18Var = g18Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && qjcVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / g18Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(qjcVar.c * g18Var.getMeasuredWidth(), qjcVar.d * g18Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((qjcVar.f / 2.0f) / view.getScaleX()) * g18Var.getMeasuredWidth(), ((qjcVar.g / 2.0f) / view.getScaleY()) * g18Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof vqb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof k77) {
                                                    k77 k77Var4 = (k77) view2;
                                                    d77 d77Var3 = k77Var4.t0;
                                                    boolean z14 = true;
                                                    k77Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < d77Var3.getChildCount()) {
                                                        View childAt3 = d77Var3.getChildAt(i17);
                                                        if (childAt3 instanceof yc2) {
                                                            ((yc2) childAt3).Uc = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    k77Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < d77Var3.getChildCount()) {
                                                        View childAt4 = d77Var3.getChildAt(i18);
                                                        if (childAt4 instanceof yc2) {
                                                            ((yc2) childAt4).Uc = z15;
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
                                                Bitmap a = zc1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    ae4.f(e);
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
                                        l18Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        g18Var2 = g18Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                l18Var = this;
                                b2 = b;
                                i6 = i3;
                                g18Var2 = g18Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((yc1) p54Var).y(g18Var2.getMeasuredWidth(), g18Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        g18Var = g18Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        l18Var = this;
                        b2 = b;
                        i6 = i3;
                        g18Var2 = g18Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = f18Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        l18Var.W0 = BigInteger.ONE;
        i2 = 0;
        while (i < g18Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean r0() {
        return this.t0.a() || this.f2;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.w0) {
            return;
        }
        super.requestLayout();
    }

    @Override // wz7
    public final void s(h11 h11Var) {
        boolean z = h11Var instanceof b11;
        o18 o18Var = this.T0;
        if (z || (h11Var instanceof d11)) {
            o18Var.b(0.4f, 1.75f);
        } else {
            o18Var.b(0.05f, 1.0f);
        }
        o18Var.setDrawCenter(!(h11Var instanceof g11));
        f18 f18Var = this.E0;
        if (f18Var.getCurrentBrush() instanceof g11) {
            this.S0 = true;
        }
        f18Var.setBrush(h11Var);
        klb klbVar = this.q1;
        int i = klbVar.a;
        klbVar.a = jb8.e(this.v1).c();
        klbVar.c = this.U0.get();
        D0(klbVar, Integer.valueOf(i), false);
        this.F0.invalidate();
    }

    public final void s0(boolean z) {
        byte b = 0;
        if (this.k2) {
            I0(0);
        }
        if (z) {
            x34 x34Var = this.j2;
            if (x34Var == null || x34Var.getVisibility() != 0) {
                t0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.j2.getMeasuredHeight());
            ofFloat.addUpdateListener(new g08(this, b));
            this.m2 = true;
            ofFloat.addListener(new z08(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(gb.w);
            ofFloat.start();
        }
    }

    public void setBlurManager(em0 em0Var) {
        this.U1 = em0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.g2 != z) {
            this.g2 = z;
            if (z) {
                C0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            g18 g18Var = this.H0;
            if (i >= g18Var.getChildCount()) {
                return;
            }
            View childAt = g18Var.getChildAt(i);
            if (childAt instanceof w8b) {
                ImageReceiver imageReceiver = ((w8b) childAt).z0;
                r69 y = imageReceiver.y();
                imageReceiver.m();
                if (y != null) {
                    y.I(Math.round(((j % y.m()) / y.m()) * y.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.O1) {
            this.O1 = z;
            c0();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.B1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.A1 = runnable;
    }

    @Override // sz7
    public final void t() {
        if (!this.l2 && !this.k2) {
            this.f2 = true;
            l0(true);
            return;
        }
        if (this.k2) {
            p54 p54Var = this.z0;
            if (p54Var instanceof vqb) {
                this.E1.e = true;
                gl.F3(((vqb) p54Var).getEditText());
            }
        }
        I0(!this.k2 ? 1 : 0);
    }

    public final void t0() {
        x34 x34Var;
        if (!this.k2 && (x34Var = this.j2) != null && x34Var.getVisibility() != 8) {
            this.j2.setVisibility(8);
        }
        int i = this.n2;
        this.n2 = 0;
        if (i != 0) {
            this.E1.a();
        }
    }

    @Override // n54
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.E0.getParent();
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

    @Override // vra, vsb
    public final void updateColors() {
        this.u1.setColor(-15132391);
    }

    @Override // n54
    public final int[] v(p54 p54Var) {
        int i = (int) p54Var.getPosition().x;
        int[] iArr = this.i2;
        iArr[0] = i;
        iArr[1] = (int) p54Var.getPosition().y;
        return iArr;
    }

    public final void v0(jb8 jb8Var, Integer num) {
        jb8Var.h(num.intValue(), true);
        jb8Var.g();
        setNewColor(num.intValue());
        this.m1.setSelectedColorIndex(jb8Var.d());
        this.J1 = null;
    }

    @Override // wz7
    public final jb8 w() {
        return jb8.e(this.v1);
    }

    public final /* synthetic */ void w0(Integer num) {
        setNewColor(num.intValue());
        H0(false);
    }

    public final boolean x0() {
        if (this.S1) {
            if (this.P1.getReactionsWindow() == null || this.P1.getReactionsWindow().r) {
                N0(false);
                return true;
            }
            this.P1.b();
            return true;
        }
        if (this.r1) {
            H0(false);
            return true;
        }
        if (this.k2) {
            s0(true);
            return true;
        }
        if (!this.A0) {
            return false;
        }
        if (!this.C0) {
            C0(null, true);
            return true;
        }
        this.C0 = false;
        this.E1.b(true);
        return false;
    }

    public abstract void y0(boolean z);

    @Override // wz7
    public final void z() {
        M0(new o08(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0() {
        int i = this.O0;
        Q0(1);
        postDelayed(new xj6((Object) this, (byte) 13), 350L);
        a18 a18Var = new a18(this, getContext(), this.w1, i);
        this.e2 = a18Var;
        tgb tgbVar = this.C1;
        Objects.requireNonNull(tgbVar);
        a18Var.s1 = new fw4((Object) tgbVar, (byte) 27);
        boolean[] zArr = {true};
        a18Var.setOnDismissListener(new i16(this, zArr, i, (byte) 1));
        a18Var.u1 = new p08(this);
        a18Var.E0(new r(this, zArr, a18Var, (byte) 2));
        a18Var.show();
        y0(true);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
