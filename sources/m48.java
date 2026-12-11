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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class m48 extends cva implements v28, n64, r28, ava, xjb {
    public float A0;
    public qb9 A1;
    public ValueAnimator B0;
    public float B1;
    public boolean C0;
    public boolean C1;
    public final p48 D0;
    public boolean D1;
    public final av4 E0;
    public cn0 E1;
    public final int F0;
    public final v10 F1;
    public BigInteger G0;
    public final qjb G1;
    public TextView H0;
    public boolean H1;
    public TextView I0;
    public ObjectAnimator I1;
    public TextView J0;
    public boolean J1;
    public final w28 K0;
    public final qd1 K1;
    public final t28 L0;
    public final kgb L1;
    public final e38 M0;
    public final fj4 M1;
    public final ImageView N0;
    public final float[] N1;
    public final TextView O0;
    public a48 O1;
    public final TextView P0;
    public boolean P1;
    public final TextView Q0;
    public boolean Q1;
    public final Paint R0;
    public boolean R1;
    public final Paint S0;
    public final int[] S1;
    public float T0;
    public y44 T1;
    public boolean U0;
    public boolean U1;
    public zxa V0;
    public boolean V1;
    public final v38 W0;
    public boolean W1;
    public final Paint X0;
    public int X1;
    public final Paint Y0;
    public boolean Y1;
    public final Paint Z0;
    public int Z1;
    public final j28 a0;
    public final rob a1;
    public int a2;
    public final o28 b0;
    public boolean b1;
    public int b2;
    public final Bitmap c0;
    public zxa c1;
    public boolean c2;
    public final ghc d0;
    public float d1;
    public final dr3 e0;
    public final Paint e1;
    public final nt6 f0;
    public final int f1;
    public boolean g0;
    public final gq5 g1;
    public wua h0;
    public o8 h1;
    public boolean i0;
    public l48 i1;
    public p64 j0;
    public Rect j1;
    public boolean k0;
    public Runnable k1;
    public int l0;
    public Runnable l1;
    public boolean m0;
    public final akb m1;
    public final boolean n0;
    public AnimatorSet n1;
    public final f48 o0;
    public final w38 o1;
    public final vb p0;
    public kgb p1;
    public final u38 q0;
    public ArrayList q1;
    public final g48 r0;
    public int r1;
    public final FrameLayout s0;
    public int s1;
    public final h48 t0;
    public to2 t1;
    public final u38 u0;
    public final boolean u1;
    public final FrameLayout v0;
    public final File v1;
    public h7 w0;
    public final boolean w1;
    public final View x0;
    public final boolean x1;
    public int y0;
    public boolean y1;
    public int z0;
    public ec9 z1;

    public m48(Context context, boolean z, File file, boolean z2, boolean z3, akb akbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kgb kgbVar, int i3, int i4, nt6 nt6Var, cn0 cn0Var, e83 e83Var, v10 v10Var, qjb qjbVar) {
        super(context, activity);
        x48 x48Var;
        cn0 cn0Var2;
        this.y0 = 0;
        this.z0 = -1;
        final fjb fjbVar = (fjb) this;
        av4 av4Var = new av4(fjbVar);
        this.E0 = av4Var;
        Paint paint = new Paint(1);
        this.R0 = paint;
        Paint paint2 = new Paint(1);
        this.S0 = paint2;
        this.X0 = new Paint(1);
        this.Y0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.Z0 = paint3;
        rob robVar = new rob(1.0f, 0.016773745f, -1);
        this.a1 = robVar;
        this.e1 = new Paint(1);
        fj4 fj4Var = new fj4((Object) fjbVar, (byte) 23);
        this.M1 = fj4Var;
        this.N1 = new float[2];
        this.Q1 = false;
        this.S1 = new int[2];
        new ic7(fjbVar, (byte) 4);
        setDelegate(this);
        this.E1 = cn0Var;
        this.F1 = v10Var;
        this.u1 = z;
        this.v1 = file;
        this.w1 = z2;
        this.x1 = z3;
        this.m1 = akbVar;
        this.r1 = i3;
        this.s1 = i4;
        this.G1 = qjbVar;
        this.f1 = i;
        if (z2 && !z3 && kgbVar != null && kgbVar.L != null && !kgbVar.v()) {
            this.L1 = kgbVar;
            File file2 = kgbVar.L;
            qd1 qd1Var = (file2 != null && file2.exists() && DictationAsr.H(i)) ? new qd1(file2, fj4Var) : null;
            this.K1 = qd1Var;
            if (qd1Var != null) {
                qd1Var.d = new j38(fjbVar, (byte) 0);
            }
        }
        gq5 gq5Var = new gq5(e83Var);
        this.g1 = gq5Var;
        this.f0 = nt6Var;
        this.n0 = context instanceof BubbleActivity;
        le8 e = le8.e(i);
        e.i(0, true);
        robVar.a = e.c();
        robVar.c = e.i;
        dr3 dr3Var = new dr3("Paint", true);
        this.e0 = dr3Var;
        this.c0 = bitmap;
        this.F0 = i2;
        ghc ghcVar = new ghc();
        this.d0 = ghcVar;
        ghcVar.a = new cp6(fjbVar, (byte) 26);
        View view = new View(context);
        this.x0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        x48 x48Var2 = new x48(getPaintingSize(), null, i2, cn0Var);
        if (kgbVar == null || !kgbVar.u) {
            x48Var = x48Var2;
            cn0Var2 = cn0Var;
        } else {
            x48Var = x48Var2;
            cn0Var2 = null;
        }
        f48 f48Var = new f48(fjbVar, context, x48Var, bitmap, bitmap2, cn0Var2);
        this.o0 = f48Var;
        f48Var.setDelegate(new w64((Object) fjbVar, (byte) 23));
        f48Var.setUndoStore(ghcVar);
        f48Var.setQueue(dr3Var);
        f48Var.setVisibility(4);
        vb vbVar = new vb((byte) 24, context, fjbVar);
        this.p0 = vbVar;
        vbVar.setVisibility(4);
        g48 g48Var = new g48(fjbVar, context, new dd3((Object) fjbVar, (byte) 28));
        this.r0 = g48Var;
        this.p1 = kgbVar;
        this.q1 = arrayList;
        if (this.r1 > 0 && this.s1 > 0) {
            B0();
        }
        g48Var.setVisibility(4);
        this.q0 = new u38(fjbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.s0 = frameLayout;
        frameLayout.setPadding(am.M(4.0f), am.M(12.0f), am.M(4.0f), am.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, b1f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.N0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
        final byte b = 1;
        imageView.setBackground(jwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: k38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                fjb fjbVar2 = fjbVar;
                switch (b2) {
                    case 0:
                        if (!fjbVar2.b1) {
                            if (!fjbVar2.U1) {
                                if (!fjbVar2.k0) {
                                    Runnable runnable = fjbVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    fjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                fjbVar2.m0(true);
                                break;
                            }
                        } else {
                            fjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        f48 f48Var2 = fjbVar2.o0;
                        if (f48Var2 != null && (f48Var2.getCurrentBrush() instanceof d21)) {
                            f48Var2.b();
                            fjbVar2.K0.setSelectedIndex(1);
                            fjbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            fjbVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        f48 f48Var3 = fjbVar2.o0;
                        ghc ghcVar2 = fjbVar2.d0;
                        if (ghcVar2.a()) {
                            if (f48Var3 != null && (f48Var3.getCurrentBrush() instanceof d21)) {
                                f48Var3.b();
                                fjbVar2.K0.setSelectedIndex(1);
                                fjbVar2.s((e21) e21.a.get(0));
                            }
                            if (f48Var3 != null) {
                                f48Var3.a();
                            }
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            fjbVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p64 p64Var = fjbVar2.j0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (fjbVar2.U1) {
                            fjbVar2.m0(false);
                        }
                        fjbVar2.v0(fjbVar2.j0);
                        fjbVar2.x0(null, true);
                        break;
                    default:
                        fjbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, b1f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(jwb.f0(822083583, 7, -1));
        linearLayout.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131746925, null));
        linearLayout.addView(ah4.k(context, R.drawable.photo_zoomout), b1f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, b1f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 12));
        frameLayout.addView(linearLayout, b1f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.O0 = textView2;
        textView2.setBackground(jwb.f0(822083583, 7, -1));
        textView2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        textView2.setText(jh6.M0(2131746937, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(am.o());
        textView2.setTextSize(1, 16.0f);
        final byte b2 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: k38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                fjb fjbVar2 = fjbVar;
                switch (b22) {
                    case 0:
                        if (!fjbVar2.b1) {
                            if (!fjbVar2.U1) {
                                if (!fjbVar2.k0) {
                                    Runnable runnable = fjbVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    fjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                fjbVar2.m0(true);
                                break;
                            }
                        } else {
                            fjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        f48 f48Var2 = fjbVar2.o0;
                        if (f48Var2 != null && (f48Var2.getCurrentBrush() instanceof d21)) {
                            f48Var2.b();
                            fjbVar2.K0.setSelectedIndex(1);
                            fjbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            fjbVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        f48 f48Var3 = fjbVar2.o0;
                        ghc ghcVar2 = fjbVar2.d0;
                        if (ghcVar2.a()) {
                            if (f48Var3 != null && (f48Var3.getCurrentBrush() instanceof d21)) {
                                f48Var3.b();
                                fjbVar2.K0.setSelectedIndex(1);
                                fjbVar2.s((e21) e21.a.get(0));
                            }
                            if (f48Var3 != null) {
                                f48Var3.a();
                            }
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            fjbVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p64 p64Var = fjbVar2.j0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (fjbVar2.U1) {
                            fjbVar2.m0(false);
                        }
                        fjbVar2.v0(fjbVar2.j0);
                        fjbVar2.x0(null, true);
                        break;
                    default:
                        fjbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = zr8.l(frameLayout, textView2, b1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.P0 = l;
        l.setBackground(jwb.f0(822083583, 7, -1));
        l.setText(jh6.M0(2131752060, null));
        l.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(am.o());
        l.setTextSize(1, 16.0f);
        final byte b3 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: k38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                fjb fjbVar2 = fjbVar;
                switch (b22) {
                    case 0:
                        if (!fjbVar2.b1) {
                            if (!fjbVar2.U1) {
                                if (!fjbVar2.k0) {
                                    Runnable runnable = fjbVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    fjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                fjbVar2.m0(true);
                                break;
                            }
                        } else {
                            fjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        f48 f48Var2 = fjbVar2.o0;
                        if (f48Var2 != null && (f48Var2.getCurrentBrush() instanceof d21)) {
                            f48Var2.b();
                            fjbVar2.K0.setSelectedIndex(1);
                            fjbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            fjbVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        f48 f48Var3 = fjbVar2.o0;
                        ghc ghcVar2 = fjbVar2.d0;
                        if (ghcVar2.a()) {
                            if (f48Var3 != null && (f48Var3.getCurrentBrush() instanceof d21)) {
                                f48Var3.b();
                                fjbVar2.K0.setSelectedIndex(1);
                                fjbVar2.s((e21) e21.a.get(0));
                            }
                            if (f48Var3 != null) {
                                f48Var3.a();
                            }
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            fjbVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p64 p64Var = fjbVar2.j0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (fjbVar2.U1) {
                            fjbVar2.m0(false);
                        }
                        fjbVar2.v0(fjbVar2.j0);
                        fjbVar2.x0(null, true);
                        break;
                    default:
                        fjbVar2.x0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = zr8.l(frameLayout, l, b1f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.Q0 = l2;
        l2.setBackground(jwb.f0(822083583, 7, -1));
        l2.setText(jh6.M0(2131751313, null));
        l2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(am.o());
        l2.setTextSize(1, 16.0f);
        final byte b4 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: k38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                fjb fjbVar2 = fjbVar;
                switch (b22) {
                    case 0:
                        if (!fjbVar2.b1) {
                            if (!fjbVar2.U1) {
                                if (!fjbVar2.k0) {
                                    Runnable runnable = fjbVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    fjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                fjbVar2.m0(true);
                                break;
                            }
                        } else {
                            fjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        f48 f48Var2 = fjbVar2.o0;
                        if (f48Var2 != null && (f48Var2.getCurrentBrush() instanceof d21)) {
                            f48Var2.b();
                            fjbVar2.K0.setSelectedIndex(1);
                            fjbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            fjbVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        f48 f48Var3 = fjbVar2.o0;
                        ghc ghcVar2 = fjbVar2.d0;
                        if (ghcVar2.a()) {
                            if (f48Var3 != null && (f48Var3.getCurrentBrush() instanceof d21)) {
                                f48Var3.b();
                                fjbVar2.K0.setSelectedIndex(1);
                                fjbVar2.s((e21) e21.a.get(0));
                            }
                            if (f48Var3 != null) {
                                f48Var3.a();
                            }
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            fjbVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p64 p64Var = fjbVar2.j0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (fjbVar2.U1) {
                            fjbVar2.m0(false);
                        }
                        fjbVar2.v0(fjbVar2.j0);
                        fjbVar2.x0(null, true);
                        break;
                    default:
                        fjbVar2.x0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, b1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        h48 h48Var = new h48(fjbVar, context, e);
        this.t0 = h48Var;
        h48Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), 0);
        h48Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(h48Var, b1f.e(-1, ru7.o1, 80));
        w28 w28Var = new w28(context, (kgbVar == null || kgbVar.v() || kgbVar.u || cn0Var == null) ? false : true);
        this.K0 = w28Var;
        w28Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        w28Var.setDelegate(this);
        w28Var.setSelectedIndex(1);
        h48Var.addView(w28Var, b1f.c(48.0f, -1));
        t28 t28Var = new t28(context);
        this.L0 = t28Var;
        t28Var.setPadding(am.M(16.0f), 0, am.M(8.0f), 0);
        t28Var.setVisibility(8);
        t28Var.setDelegate(this);
        final byte b5 = 1;
        post(new Runnable() { // from class: l38
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i5 = i;
                fjb fjbVar2 = fjbVar;
                switch (b6) {
                    case 0:
                        rob robVar2 = fjbVar2.a1;
                        fjbVar2.z0(robVar2);
                        le8.e(i5).j(robVar2.c);
                        break;
                    default:
                        fjbVar2.L0.setTypeface(le8.e(i5).j);
                        break;
                }
            }
        });
        t28Var.setAlignment(le8.e(i).g);
        h48Var.addView(t28Var, b1f.c(48.0f, -1));
        u38 u38Var = new u38(fjbVar, context, (byte) 0);
        this.u0 = u38Var;
        addView(u38Var, b1f.c(-1.0f, -1));
        e38 e38Var = new e38(context);
        this.M0 = e38Var;
        e38Var.setVisibility(8);
        e38Var.setOnItemClickListener(new lk4(fjbVar, (byte) 16));
        t28Var.setTypefaceListView(e38Var);
        u38Var.addView(e38Var, b1f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(jwb.w0(jwb.G8, gq5Var));
        v38 v38Var = new v38(fjbVar, context);
        this.W0 = v38Var;
        v38Var.setVisibility(8);
        v38Var.setColorPalette(le8.e(i));
        v38Var.setColorListener(new cx(fjbVar, (byte) 11));
        h48Var.addView(v38Var, b1f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        j28 j28Var = new j28(context);
        this.a0 = j28Var;
        j28Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        j28Var.setBackground(jwb.f0(1090519039, 1, -1));
        h48Var.addView(j28Var, b1f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b6 = 0;
        j28Var.setOnClickListener(new View.OnClickListener() { // from class: k38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b6;
                fjb fjbVar2 = fjbVar;
                switch (b22) {
                    case 0:
                        if (!fjbVar2.b1) {
                            if (!fjbVar2.U1) {
                                if (!fjbVar2.k0) {
                                    Runnable runnable = fjbVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    fjbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                fjbVar2.m0(true);
                                break;
                            }
                        } else {
                            fjbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        f48 f48Var2 = fjbVar2.o0;
                        if (f48Var2 != null && (f48Var2.getCurrentBrush() instanceof d21)) {
                            f48Var2.b();
                            fjbVar2.K0.setSelectedIndex(1);
                            fjbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            fjbVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        f48 f48Var3 = fjbVar2.o0;
                        ghc ghcVar2 = fjbVar2.d0;
                        if (ghcVar2.a()) {
                            if (f48Var3 != null && (f48Var3.getCurrentBrush() instanceof d21)) {
                                f48Var3.b();
                                fjbVar2.K0.setSelectedIndex(1);
                                fjbVar2.s((e21) e21.a.get(0));
                            }
                            if (f48Var3 != null) {
                                f48Var3.a();
                            }
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            fjbVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        p64 p64Var = fjbVar2.j0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (fjbVar2.U1) {
                            fjbVar2.m0(false);
                        }
                        fjbVar2.v0(fjbVar2.j0);
                        fjbVar2.x0(null, true);
                        break;
                    default:
                        fjbVar2.x0(null, true);
                        break;
                }
            }
        });
        o28 o28Var = new o28(context);
        this.b0 = o28Var;
        o28Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        o28Var.setBackground(jwb.f0(1090519039, 1, -1));
        o28Var.setOnClickListener(new n15(fjbVar, context, e, (byte) 12));
        h48Var.addView(o28Var, b1f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        p48 p48Var = new p48(context);
        this.D0 = p48Var;
        p48Var.setColorSwatch(robVar);
        p48Var.setRenderView(f48Var);
        p48Var.setValueOverride(av4Var);
        robVar.c = av4Var.get();
        final byte b7 = 0;
        p48Var.setOnUpdate(new Runnable() { // from class: l38
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i5 = i;
                fjb fjbVar2 = fjbVar;
                switch (b62) {
                    case 0:
                        rob robVar2 = fjbVar2.a1;
                        fjbVar2.z0(robVar2);
                        le8.e(i5).j(robVar2.c);
                        break;
                    default:
                        fjbVar2.L0.setTypeface(le8.e(i5).j);
                        break;
                }
            }
        });
        addView(p48Var, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v0 = frameLayout2;
        addView(frameLayout2, b1f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(am.M(2.0f));
        y0(robVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = am.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), am.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.o1 = new w38(fjbVar, akbVar, new t75(fjbVar, akbVar, (byte) 18));
        kz3.y1 = 1;
    }

    public static void A0(bub bubVar, int i) {
        bubVar.setAlign(i);
        int i2 = 2;
        bubVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = jh6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        bubVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.y0 == 2 ? this.L0 : this.K0;
    }

    private int getFrameRotation() {
        int i = this.F0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private wua getPaintingSize() {
        wua wuaVar = this.h0;
        if (wuaVar != null) {
            return wuaVar;
        }
        wua wuaVar2 = new wua(1080.0f, 1920.0f);
        this.h0 = wuaVar2;
        return wuaVar2;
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
            g48 g48Var = this.r0;
            if (i >= g48Var.getChildCount()) {
                return;
            }
            View childAt = g48Var.getChildAt(i);
            if (childAt instanceof dcb) {
                ImageReceiver imageReceiver = ((dcb) childAt).z0;
                z99 y = imageReceiver.y();
                en m = imageReceiver.m();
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
        rob robVar = this.a1;
        int i2 = robVar.a;
        robVar.a = i;
        y0(robVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bo(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.l0 = i;
        p64 p64Var = this.j0;
        if (p64Var instanceof bub) {
            ((bub) p64Var).setType(i);
        }
        le8 e = le8.e(this.f1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.L0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(p64 p64Var) {
        boolean z = p64Var instanceof vd1;
        p48 p48Var = this.D0;
        if (z) {
            p48Var.b(0.3f, 1.1f);
        } else {
            p48Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.w0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.w0.setOrientation(0);
        this.t0.addView(this.w0, b1f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.H0 = textView;
        textView.setText(jh6.M0(2131746935, null).toUpperCase());
        TextView textView2 = this.H0;
        int i = jwb.i6;
        gq5 gq5Var = this.g1;
        hxb.R(textView2, jwb.f0(jwb.w0(i, gq5Var), 7, -1), null, hxb.M(i), gq5Var);
        this.H0.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        this.H0.setTextColor(-1);
        final byte b2 = 1;
        this.H0.setTextSize(1, 14.0f);
        this.H0.setGravity(1);
        this.H0.setTypeface(am.o());
        this.H0.setSingleLine();
        final byte b3 = 2;
        this.H0.setOnClickListener(new View.OnClickListener(this) { // from class: g38
            public final /* synthetic */ m48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                m48 m48Var = this.b;
                switch (b4) {
                    case 0:
                        m48Var.t0();
                        break;
                    case 1:
                        m48Var.L0(2);
                        if (!(m48Var.j0 instanceof bub)) {
                            m48Var.P1 = true;
                            m48Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!m48Var.k0) {
                            m48Var.L0(0);
                            break;
                        } else {
                            m48Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.w0.addView(this.H0, b1f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.I0 = textView3;
        textView3.setText(jh6.M0(2131746934, null).toUpperCase());
        hxb.R(this.I0, jwb.f0(jwb.w0(i, gq5Var), 7, -1), null, hxb.M(i), gq5Var);
        this.I0.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        this.I0.setOnClickListener(new View.OnClickListener(this) { // from class: g38
            public final /* synthetic */ m48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                m48 m48Var = this.b;
                switch (b4) {
                    case 0:
                        m48Var.t0();
                        break;
                    case 1:
                        m48Var.L0(2);
                        if (!(m48Var.j0 instanceof bub)) {
                            m48Var.P1 = true;
                            m48Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!m48Var.k0) {
                            m48Var.L0(0);
                            break;
                        } else {
                            m48Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.I0.setTextColor(-1);
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(am.o());
        this.I0.setAlpha(0.6f);
        this.I0.setSingleLine();
        this.w0.addView(this.I0, b1f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.J0 = textView4;
        textView4.setText(jh6.M0(2131746933, null).toUpperCase());
        hxb.R(this.J0, jwb.f0(jwb.w0(i, gq5Var), 7, -1), null, hxb.M(i), gq5Var);
        this.J0.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(am.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: g38
            public final /* synthetic */ m48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                m48 m48Var = this.b;
                switch (b4) {
                    case 0:
                        m48Var.t0();
                        break;
                    case 1:
                        m48Var.L0(2);
                        if (!(m48Var.j0 instanceof bub)) {
                            m48Var.P1 = true;
                            m48Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!m48Var.k0) {
                            m48Var.L0(0);
                            break;
                        } else {
                            m48Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.w0.addView(this.J0, b1f.l(1.0f, 0, -2));
    }

    @Override // n64
    public final void A(p64 p64Var) {
        I0(false);
        G0(p64Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, g48] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        umc umcVar;
        float f;
        p64 p64Var;
        p64 p64Var2;
        xx3[] xx3VarArr;
        p64 p64Var3;
        ArrayList arrayList = this.q1;
        if (arrayList == null) {
            return;
        }
        kgb kgbVar = this.p1;
        this.p1 = null;
        this.q1 = null;
        int size = arrayList.size();
        boolean z = false;
        vd1 vd1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.r0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            umc umcVar2 = (umc) arrayList.get(i2);
            byte b = umcVar2.a;
            if (b == 11) {
                if (vd1Var != null) {
                    vd1Var.u(umcVar2.V, umcVar2.W, umcVar2.j, umcVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    vd1 Y = Y();
                    Y.setType(umcVar2.b);
                    Y.setTypeface(umcVar2.n);
                    Y.setBaseFontSize(umcVar2.m);
                    A0(Y, umcVar2.p);
                    rob swatch = Y.getSwatch();
                    swatch.a = umcVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(umcVar2.V, umcVar2.W, umcVar2.j, umcVar2.X);
                    f = 1.0f;
                    i = i2;
                    vd1Var = Y;
                    p64Var3 = Y;
                    umcVar = umcVar2;
                    p64Var = p64Var3;
                }
            } else if (b == 0) {
                d48 e0 = e0(umcVar2.C, umcVar2.B);
                if ((umcVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = umcVar2.q;
                layoutParams.height = umcVar2.r;
                f = 1.0f;
                i = i2;
                p64Var3 = e0;
                umcVar = umcVar2;
                p64Var = p64Var3;
            } else {
                if (b == 1) {
                    bub f0 = f0(z);
                    f0.setType(umcVar2.b);
                    f0.setTypeface(umcVar2.n);
                    f0.setBaseFontSize(umcVar2.m);
                    SpannableString spannableString = new SpannableString(umcVar2.j);
                    ArrayList arrayList2 = umcVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        tmc tmcVar = (tmc) r3.get(r6);
                        Object obj = r3;
                        an anVar = new an(tmcVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = tmcVar.offset;
                        spannableString.setSpan(anVar, i3, tmcVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = ay3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (xx3VarArr = (xx3[]) ((Spanned) m).getSpans(0, m.length(), xx3.class)) != null) {
                        for (xx3 xx3Var : xx3VarArr) {
                            xx3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, umcVar2.p);
                    rob swatch2 = f0.getSwatch();
                    swatch2.a = umcVar2.l;
                    f0.setSwatch(swatch2);
                    p64Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        hh8 b0 = b0(umcVar2.j, false);
                        b0.J0 = umcVar2.u;
                        b0.D0 = false;
                        if ((umcVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((umcVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = umcVar2.q;
                        layoutParams2.height = umcVar2.r;
                        p64Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = kgbVar.v;
                        boolean z2 = kgbVar.K;
                        this.P1 = true;
                        f = 1.0f;
                        umcVar = umcVar2;
                        p64 c48Var = new c48(this, getContext(), V(), arrayList3, this.E1, z2, this.F1);
                        c48Var.setDelegate(this);
                        r15.addView(c48Var);
                        W();
                        if (umcVar.q > 0 && umcVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = c48Var.getLayoutParams();
                            layoutParams3.width = umcVar.q;
                            layoutParams3.height = umcVar.r;
                        }
                        p64Var = c48Var;
                    } else {
                        umcVar = umcVar2;
                        f = 1.0f;
                        if (b == 3) {
                            oj6 a0 = a0(umcVar.O, umcVar.N);
                            int i4 = umcVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(umcVar.b);
                            p64Var = a0;
                        } else {
                            if (b == 8) {
                                q5d q5dVar = umcVar.P;
                                if (q5dVar != null) {
                                    t5d g0 = g0(q5dVar);
                                    int i5 = umcVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(umcVar.b);
                                    p64Var = g0;
                                }
                            } else if (b == 7) {
                                kc6 Z = Z(umcVar.a0);
                                zb6 zb6Var = Z.s0;
                                int i6 = umcVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = zb6Var.e();
                                int i7 = zb6Var.h;
                                int i8 = zb6Var.f;
                                if (e) {
                                    zb6Var.setPreviewType(umcVar.b);
                                }
                                byte b2 = umcVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    zb6Var.d();
                                    umcVar.q = ((int) Math.ceil(zb6Var.b0)) + i8 + i8;
                                    umcVar.r = ((int) Math.ceil(zb6Var.c0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.s1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    p64Var = Z;
                                }
                            } else if (b == 4) {
                                qb9 c0 = c0(false);
                                c0.s(sc9.d(umcVar.N.reaction), false);
                                if (umcVar.N.flipped) {
                                    c0.r(false);
                                }
                                p64Var = c0;
                                if (umcVar.N.dark) {
                                    c0.q(false);
                                    p64Var = c0;
                                }
                            } else if (b == 5 && kgbVar.o0 != null) {
                                ex9 d0 = d0(kgbVar.p0, false);
                                bkb bkbVar = ((fjb) this).e2;
                                qjb qjbVar = bkbVar.Y0;
                                if (qjbVar != null) {
                                    qjbVar.x = d0;
                                    tnc tncVar = qjbVar.y;
                                    if (tncVar != null) {
                                        tncVar.z0(d0.w0);
                                    }
                                }
                                rjb rjbVar = bkbVar.d1;
                                if (rjbVar != null) {
                                    rjbVar.setHasRoundVideo(true);
                                }
                                p64Var = d0;
                                if ((umcVar.b & 2) != 0) {
                                    boolean z3 = !d0.t0;
                                    d0.t0 = z3;
                                    d0.u0.f(z3, true);
                                    d0.invalidate();
                                    p64Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                umcVar = umcVar2;
                f = 1.0f;
                p64Var = p64Var2;
            }
            p64Var.setX((umcVar.c * this.r1) - (((f - umcVar.v) * umcVar.q) / 2.0f));
            p64Var.setY((umcVar.d * this.s1) - (((f - umcVar.v) * umcVar.r) / 2.0f));
            p64Var.setPosition(new PointF((umcVar.q / 2.0f) + p64Var.getX(), (umcVar.r / 2.0f) + p64Var.getY()));
            p64Var.setScale(umcVar.v);
            p64Var.setRotation((float) (((-umcVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.b1 != z) {
            this.b1 = z;
            zxa zxaVar = this.c1;
            if (zxaVar != null) {
                zxaVar.d();
            }
            zxa zxaVar2 = new zxa(new eo4(z ? 0.0f : 1000.0f));
            this.c1 = zxaVar2;
            aya ayaVar = new aya();
            ayaVar.i = z ? 1000.0f : 0.0f;
            ayaVar.b(1250.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            byte b = 0;
            final boolean[] zArr = {this.o1.c() || this.X1 > 0};
            final float translationY = this.t0.getTranslationY();
            final float alpha = this.b0.getAlpha();
            final ViewGroup barView = getBarView();
            this.c1.b(new av3() { // from class: h38
                @Override // av3
                public final void a(zxa zxaVar3, float f, float f2) {
                    float f3;
                    m48 m48Var = m48.this;
                    h48 h48Var = m48Var.t0;
                    float f4 = f / 1000.0f;
                    m48Var.d1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(m48Var.d1, 0.25f) * am.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(m48Var.d1, 0.25f) / 0.25f));
                    v38 v38Var = m48Var.W0;
                    float f6 = m48Var.d1;
                    boolean z2 = z;
                    v38Var.I1(z2, f6);
                    o28 o28Var = m48Var.b0;
                    o28Var.setProgress(m48Var.d1);
                    j28 j28Var = m48Var.a0;
                    j28Var.setProgress(m48Var.d1);
                    m48Var.w0.setTranslationY(am.M(32.0f) * m48Var.d1);
                    AnimatorSet animatorSet = m48Var.n1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = m48Var.d1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        o28Var.setAlpha(am.U1(f8, f3, f7));
                        j28Var.setAlpha(am.U1(f8, z2 ? 1.0f : 0.0f, f7));
                        h48Var.setTranslationY(translationY - ((am.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    h48Var.invalidate();
                    if (viewGroup == m48Var.L0) {
                        m48Var.u0.invalidate();
                    }
                }
            });
            this.c1.a(new i38(this, z, b));
            this.c1.h();
            if (z) {
                v38 v38Var = this.W0;
                v38Var.setVisibility(0);
                v38Var.setSelectedColorIndex(le8.e(this.f1).d());
            }
        }
    }

    @Override // r28
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        t28 t28Var = this.L0;
        w38 w38Var = this.o1;
        byte b = 1;
        if (i == 1) {
            y44 y44Var = this.T1;
            boolean z = y44Var != null && y44Var.getVisibility() == 0;
            y44 y44Var2 = this.T1;
            akb akbVar = this.m1;
            if (y44Var2 != null && y44Var2.d1 != djc.t0) {
                akbVar.removeView(y44Var2);
                y44Var2 = null;
                this.T1 = null;
            }
            if (y44Var2 == null) {
                y44 y44Var3 = new y44(null, true, false, false, getContext(), false, null, null, true, this.g1, false, false);
                this.T1 = y44Var3;
                y44Var3.x2 = false;
                y44Var3.V0 = true;
                y44Var3.setVisibility(8);
                if (am.R1()) {
                    this.T1.setForseMultiwindowLayout(true);
                }
                this.T1.setDelegate(new e48(this));
                akbVar.addView(this.T1);
            }
            this.T1.setVisibility(0);
            this.U1 = true;
            y44 y44Var4 = this.T1;
            if (this.Z1 <= 0) {
                if (am.R1()) {
                    this.Z1 = am.M(150.0f);
                } else {
                    this.Z1 = li7.d1().getInt("kbd_height", am.M(200.0f));
                }
            }
            int i2 = this.a2;
            if (i2 <= 0) {
                if (am.R1()) {
                    i2 = am.M(150.0f);
                    this.a2 = i2;
                } else {
                    i2 = li7.d1().getInt("kbd_height_land3", am.M(200.0f));
                    this.a2 = i2;
                }
            }
            Point point = am.q;
            if (point.x <= point.y) {
                i2 = this.Z1;
            }
            int paddingUnderContainer = akbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y44Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            y44Var4.setLayoutParams(layoutParams);
            if (!am.E && !am.R1()) {
                p64 p64Var = this.j0;
                if (p64Var instanceof bub) {
                    am.w1(((bub) p64Var).getEditText());
                }
            }
            this.X1 = paddingUnderContainer;
            w38Var.a();
            requestLayout();
            p02 emojiButton = t28Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            if (!z) {
                if (this.V1) {
                    this.Y1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, 0.0f);
                    ofFloat.addUpdateListener(new f38(this, b));
                    ofFloat.addListener(new z38(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(jb.w);
                    ofFloat.start();
                }
            }
        } else {
            p02 emojiButton2 = t28Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            y44 y44Var5 = this.T1;
            if (y44Var5 != null) {
                this.U1 = false;
                if (am.D || am.E) {
                    y44Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.X1 = 0;
                w38Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(kc6 kc6Var) {
        zgb zgbVar = new zgb(getContext(), this.g1, this.G1, new t75(this, kc6Var, (byte) 20));
        if (kc6Var != null) {
            yb6 yb6Var = kc6Var.w0;
            zgbVar.T1 = true;
            jw3 jw3Var = zgbVar.Q1;
            jw3 jw3Var2 = zgbVar.P1;
            if (yb6Var != null) {
                zgbVar.X1 = yb6Var.d;
                zgbVar.Y1 = false;
                jw3Var2.setText(yb6Var.c);
                jw3Var.setText(yb6Var.b);
                zgbVar.d2 = !TextUtils.isEmpty(yb6Var.b);
                zgbVar.e2 = yb6Var.f;
                zgbVar.f2 = yb6Var.e;
            } else {
                jw3Var2.setText("");
                jw3Var.setText("");
                zgbVar.e2 = true;
                zgbVar.f2 = false;
            }
            String M0 = jh6.M0(2131744214, null);
            l61 l61Var = zgbVar.S1;
            l61Var.i(M0, false, true);
            q94 q94Var = zgbVar.O1;
            if (q94Var != null) {
                q94Var.O(false);
            }
            l61Var.setEnabled(zgbVar.V0(jw3Var2.getText().toString()));
            zgbVar.T1 = false;
        }
        zgbVar.setOnDismissListener(new t38(this, (byte) 1));
        zgbVar.show();
        s0(true);
    }

    public final void F0(oj6 oj6Var, qkc qkcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new b48(this, qkcVar), false, true, false, this.g1);
        b32Var.d3 = new psf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (oj6Var != null && (messageMedia = oj6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            b32Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else if (this.u1) {
            b32Var.x4 = this.w1;
            b32Var.y4 = this.v1;
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else {
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        }
        b32Var.setOnDismissListener(new t38(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(p64 p64Var) {
        byte b = 1;
        if (p64Var instanceof m97) {
            o8 o8Var = this.h1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.h1.d(true);
            return;
        }
        int[] iArr = this.S1;
        p64Var.getLocationInWindow(iArr);
        float scaleX = p64Var.getScaleX() * p64Var.getWidth();
        g48 g48Var = this.r0;
        float scaleX2 = g48Var.getScaleX() * scaleX;
        float scaleY = g48Var.getScaleY() * p64Var.getScaleY() * p64Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new n38(this, p64Var, b), this, 51, i, i2 - am.M(32.0f), true);
    }

    public final void H0(Runnable runnable, m48 m48Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.h1;
        if (o8Var != null && o8Var.isShowing()) {
            this.h1.d(true);
            return;
        }
        if (this.i1 == null) {
            this.j1 = new Rect();
            l48 l48Var = new l48(this, getContext());
            this.i1 = l48Var;
            l48Var.setAnimationEnabled(true);
            this.i1.setOnTouchListener(new c7(this, (byte) 12));
            this.i1.setDispatchKeyEventListener(new p38(this));
            this.i1.setShownFromBottom(true);
        }
        l48 l48Var2 = this.i1;
        l48Var2.a0 = z;
        l48Var2.d();
        runnable.run();
        if (this.h1 == null) {
            o8 o8Var2 = new o8(this.i1, -2, -2);
            this.h1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.h1.setOutsideTouchable(true);
            this.h1.setClippingEnabled(true);
            this.h1.setInputMethodMode(2);
            this.h1.setSoftInputMode(0);
            this.h1.getContentView().setFocusableInTouchMode(true);
            this.h1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.i1.measure(View.MeasureSpec.makeMeasureSpec(am.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(10000.0f), TLObject.FLAG_31));
        this.h1.setFocusable(true);
        int measuredWidth = i2 - (this.i1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.i1.getMeasuredHeight();
        this.h1.showAtLocation(m48Var, i, measuredWidth, measuredHeight);
        o8.i(this.i1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        l48 l48Var3 = this.i1;
        if (z) {
            l48Var3.setBackgroundDrawable(new fn0(new gn0(this.E1, l48Var3, 5, false), measuredWidth, measuredHeight, mutate, am.O(8.3f)));
        } else {
            l48Var3.setBackgroundDrawable(mutate);
            this.i1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.C1 != z) {
            if (z || this.z1 != null) {
                this.C1 = z;
                byte b = 0;
                if (!z) {
                    this.A1 = null;
                    if (this.z1.getReactionsWindow() != null) {
                        this.z1.getReactionsWindow().e();
                    }
                    this.z1.animate().alpha(0.0f).setDuration(150L).setListener(new z38(this, b)).start();
                    return;
                }
                this.z1.k();
                this.z1.setVisibility(0);
                this.z1.setSelectedReaction(this.A1.getCurrentReaction());
                this.z1.getParent().bringChildToFront(this.z1);
                this.D1 = true;
                this.m1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B1, z ? 1.0f : 0.0f);
                this.z1.setTransitionProgress(this.B1);
                ofFloat.addUpdateListener(new f38(this, (byte) 2));
                ofFloat.addListener(new ri4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(r63.g);
                ofFloat.start();
            }
        }
    }

    @Override // cva, bva
    public final int J() {
        return this.o1.l - this.m1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            zxa zxaVar = this.V0;
            if (zxaVar != null) {
                zxaVar.d();
            }
            zxa zxaVar2 = new zxa(new eo4(z ? 0.0f : 1000.0f));
            this.V0 = zxaVar2;
            aya ayaVar = new aya();
            ayaVar.i = z ? 1000.0f : 0.0f;
            ayaVar.b(1250.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            if (z) {
                e38 e38Var = this.M0;
                e38Var.setAlpha(0.0f);
                e38Var.setVisibility(0);
            }
            this.V0.b(new p20(this, (byte) 8));
            this.V0.a(new i38(this, z, (byte) 1));
            this.V0.h();
        }
    }

    public final PointF K0(p64 p64Var) {
        float f;
        float f2;
        nt6 nt6Var = this.f0;
        float f3 = nt6Var != null ? 200.0f / nt6Var.c : 200.0f;
        float f4 = 0.2f;
        if (p64Var != null) {
            PointF position = p64Var.getPosition();
            float min = Math.min(p64Var.getHeight(), p64Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = nt6Var != null ? 100.0f / nt6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                g48 g48Var = this.r0;
                if (i2 >= g48Var.getChildCount()) {
                    break;
                }
                View childAt = g48Var.getChildAt(i2);
                if (!(childAt instanceof p64) || (childAt instanceof m97)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((p64) childAt).getPosition();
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
        if (this.y0 == i || this.z0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.y0;
        ViewGroup viewGroup = this.L0;
        ViewGroup viewGroup2 = this.K0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.z0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.f1;
        le8 e = le8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = le8.e(i3).c();
        rob robVar = this.a1;
        robVar.a = c;
        this.J1 = i != 2;
        y0(robVar, null, false);
        this.J1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.B0 = duration;
        duration.setInterpolator(r63.f);
        this.B0.addUpdateListener(new gl(this, viewGroup3, viewGroup4, (byte) 3));
        this.B0.addListener(new or1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.B0.start();
    }

    @Override // ava
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > am.M(50.0f) && this.V1 && !am.E && !am.R1()) {
            if (z) {
                this.a2 = i;
                li7.d1().edit().putInt("kbd_height_land3", this.a2).commit();
            } else {
                this.Z1 = i;
                li7.d1().edit().putInt("kbd_height", this.Z1).commit();
            }
        }
        boolean z4 = this.U1;
        w38 w38Var = this.o1;
        if (z4) {
            int paddingUnderContainer = this.m1.getPaddingUnderContainer() + (z ? this.a2 : this.Z1);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = am.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.T1.setLayoutParams(layoutParams);
                this.X1 = layoutParams.height;
                w38Var.a();
                requestLayout();
            }
        }
        if (this.b2 == i && this.c2 == z) {
            return;
        }
        this.b2 = i;
        this.c2 = z;
        boolean z5 = this.V1;
        p64 p64Var = this.j0;
        if (p64Var instanceof bub) {
            z2 = ((bub) p64Var).getEditText().isFocused() && w38Var.c();
            this.V1 = z2;
        } else {
            this.V1 = false;
            z2 = false;
        }
        if (z2 && this.U1) {
            D0(0);
        }
        if (this.X1 != 0 && !(z3 = this.V1) && z3 != z5 && !this.U1) {
            this.X1 = 0;
            w38Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.V1 && this.X1 > 0 && this.Y1) {
            this.Y1 = false;
        }
        M0();
    }

    public final void M0() {
        w38 w38Var = this.o1;
        t28 t28Var = this.L0;
        if (t28Var != null) {
            if (w38Var.c()) {
                t28Var.a(R.drawable.input_smile);
            } else if (this.U1) {
                t28Var.a(R.drawable.input_keyboard);
            } else {
                t28Var.a(R.drawable.msg_add);
            }
        }
        boolean z = w38Var.c() || this.U1;
        boolean z2 = !z;
        am.R3(1.0f, this.O0, z2, false);
        am.R3(1.0f, this.N0, z2, false);
        am.R3(1.0f, this.Q0, z, false);
        am.R3(1.0f, this.P0, z, false);
    }

    public final void N0() {
        p64 p64Var;
        ObjectAnimator objectAnimator = this.I1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.o0.getParent();
        if (view == null) {
            return;
        }
        w38 w38Var = this.o1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!w38Var.c() || w38Var.d) && this.X1 <= 0) || (p64Var = this.j0) == null) ? 0.0f : view.getScaleY() * (-(p64Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.I1 = ofFloat;
        ofFloat.setDuration(350L);
        this.I1.setInterpolator(r63.h);
        this.I1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        if (this.j0 instanceof bub) {
            w38 w38Var = this.o1;
            if ((w38Var.c() || this.X1 > 0) && !w38Var.d) {
                z = true;
                View view = this.x0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new cjc((byte) 29, this, z)).start();
            }
        }
        z = false;
        View view2 = this.x0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new cjc((byte) 29, this, z)).start();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new m38(this, view, (byte) 0)).start();
    }

    public final PointF V() {
        g48 g48Var = this.r0;
        int measuredWidth = g48Var.getMeasuredWidth();
        int measuredHeight = g48Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.r1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.s1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.w1;
        g48 g48Var = this.r0;
        boolean z2 = true;
        if (!z && !this.y1) {
            int i = 0;
            loop0: while (true) {
                if (i >= g48Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = g48Var.getChildAt(i);
                boolean z3 = childAt instanceof bub;
                int i2 = this.f1;
                if (z3) {
                    CharSequence text = ((bub) childAt).getText();
                    if (text instanceof Spanned) {
                        for (an anVar : (an[]) ((Spanned) text).getSpans(0, text.length(), an.class)) {
                            TLRPC.Document document = anVar.document;
                            if (document == null) {
                                document = pm.e(i2, anVar.getDocumentId());
                            }
                            if (document != null) {
                                pm.g(i2).e(document);
                            }
                            gf4.H(i2);
                            if (kgb.u(document, gf4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof dcb) {
                    TLRPC.Document sticker = ((dcb) childAt).getSticker();
                    gf4.H(i2);
                    if (kgb.u(sticker, gf4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof ex9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < g48Var.getChildCount(); i3++) {
            View childAt2 = g48Var.getChildAt(i3);
            if (childAt2 instanceof p64) {
                ((p64) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        hxb.X(textView, jwb.E8, this.g1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(am.o());
        textView.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final vd1 Y() {
        wua paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new rob(1.0f, this.a1.c, -1));
        float f = paintingSize.a / 9.0f;
        o38 o38Var = new o38(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = o38Var;
        final byte b = 1;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth(this.r1 - am.M(32.0f));
        vd1Var.setTypeface(le8.e(this.f1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.K1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final fj4 fj4Var = this.M1;
            Objects.requireNonNull(fj4Var);
            vd1Var.setPositionProvider(new cp6(fj4Var, (byte) 27));
            final byte b2 = 0;
            vd1Var.setOnEditing(new xkc() { // from class: s38
                @Override // xkc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            fj4Var.k(((Boolean) obj).booleanValue());
                            break;
                        default:
                            fj4Var.Q(((Long) obj).longValue());
                            break;
                    }
                }
            });
            vd1Var.setOnSeek(new xkc() { // from class: s38
                @Override // xkc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            fj4Var.k(((Boolean) obj).booleanValue());
                            break;
                        default:
                            fj4Var.Q(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.r0.addView(vd1Var, b1f.c(-2.0f, -2));
        A0(vd1Var, 1);
        W();
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            vd1Var.j(1.0f / nt6Var.c);
            vd1Var.f(-(nt6Var.k + nt6Var.d));
        }
        return vd1Var;
    }

    public final kc6 Z(yb6 yb6Var) {
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        g48 g48Var = this.r0;
        float measuredWidth = g48Var.getMeasuredWidth() <= 0 ? this.r1 : g48Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - am.M(58.0f);
        kc6 kc6Var = new kc6(getContext(), K0, this.f1, yb6Var, measuredWidth / 360.0f, M);
        if (K0.x == g48Var.getMeasuredWidth() / 2.0f) {
            kc6Var.setStickyX(2);
        }
        if (K0.y == g48Var.getMeasuredHeight() / 2.0f) {
            kc6Var.setStickyY(2);
        }
        rob robVar = this.a1;
        if (robVar != null && (i = robVar.a) != -47814) {
            kc6Var.setColor(i);
        }
        kc6Var.setDelegate(this);
        kc6Var.setMaxWidth(M);
        g48Var.addView(kc6Var, b1f.c(-2.0f, -2));
        W();
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            kc6Var.j(1.0f / nt6Var.c);
            kc6Var.f(-(nt6Var.k + nt6Var.d));
        }
        return kc6Var;
    }

    @Override // v28, r28
    public final void a() {
        C0(true);
    }

    public final oj6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        g48 g48Var = this.r0;
        float measuredWidth = g48Var.getMeasuredWidth() <= 0 ? this.r1 : g48Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - am.M(58.0f);
        oj6 oj6Var = new oj6(getContext(), K0, this.f1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == g48Var.getMeasuredWidth() / 2.0f) {
            oj6Var.setStickyX(2);
        }
        if (K0.y == g48Var.getMeasuredHeight() / 2.0f) {
            oj6Var.setStickyY(2);
        }
        rob robVar = this.a1;
        if (robVar != null && (i = robVar.a) != -47814) {
            oj6Var.setColor(i);
        }
        oj6Var.setDelegate(this);
        oj6Var.setMaxWidth(M);
        g48Var.addView(oj6Var, b1f.c(-2.0f, -2));
        W();
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            oj6Var.j(1.0f / nt6Var.c);
            oj6Var.f(-(nt6Var.k + nt6Var.d));
        }
        return oj6Var;
    }

    @Override // bva, bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G8));
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.j5));
        hashSet.add(Integer.valueOf(jwb.r5));
        hashSet.add(Integer.valueOf(jwb.zf));
        hashSet.add(Integer.valueOf(jwb.Cf));
        hashSet.add(Integer.valueOf(jwb.Ff));
        hashSet.add(Integer.valueOf(jwb.Jf));
        hashSet.add(Integer.valueOf(jwb.Ef));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Bi));
        hashSet.add(Integer.valueOf(jwb.ui));
        hashSet.add(Integer.valueOf(jwb.ti));
        hashSet.add(Integer.valueOf(jwb.vi));
        hashSet.add(Integer.valueOf(jwb.wi));
        hashSet.add(Integer.valueOf(jwb.Bf));
        hashSet.add(Integer.valueOf(jwb.Af));
        hashSet.add(Integer.valueOf(jwb.a7));
    }

    @Override // r28
    public final void b() {
        setTextType((this.l0 + 1) % 4);
    }

    public final hh8 b0(String str, boolean z) {
        float f;
        wua wuaVar;
        this.P1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            lf4.g(e, true);
            f = 1.0f;
        }
        g48 g48Var = this.r0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.r1, g48Var.getMeasuredWidth()) * 0.5d);
            wuaVar = new wua(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.s1, g48Var.getMeasuredHeight()) * 0.5d);
            wuaVar = new wua(f * floor2, floor2);
        }
        wua wuaVar2 = wuaVar;
        Pair O0 = am.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = wuaVar2.a;
            wuaVar2.a = wuaVar2.b;
            wuaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        hh8 hh8Var = new hh8(context, V, wuaVar2, str, intValue);
        hh8Var.setDelegate(this);
        g48Var.addView(hh8Var);
        W();
        return hh8Var;
    }

    @Override // r28
    public final void c(int i) {
        p64 p64Var = this.j0;
        if (p64Var instanceof bub) {
            A0((bub) p64Var, i);
            le8 e = le8.e(this.f1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final qb9 c0(boolean z) {
        String str;
        wua wuaVar = new wua(am.M(106.0f), am.M(106.0f));
        PointF V = V();
        g48 g48Var = this.r0;
        if (g48Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < g48Var.getChildCount(); i++) {
                    View childAt = g48Var.getChildAt(i);
                    if (e2f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < am.M(6.0f)) {
                        break;
                    }
                }
                V.x = (g48Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (g48Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, g48Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, g48Var.getMeasuredHeight(), 0.0f);
            }
        }
        qb9 qb9Var = new qb9(getContext(), V);
        qb9Var.t0 = new hib(qb9Var);
        qb9Var.u0 = new hib(qb9Var);
        qb9Var.v0 = new nb9(qb9Var);
        qb9Var.w0 = new nb9(qb9Var);
        fn fnVar = new fn(qb9Var);
        qb9Var.y0 = fnVar;
        fn fnVar2 = new fn(qb9Var);
        qb9Var.z0 = fnVar2;
        qb9Var.B0 = 1.0f;
        qb9Var.s0 = wuaVar;
        fnVar2.e(true, 1.0f);
        fnVar.e(true, 1.0f);
        ArrayList arrayList = rx6.d0(djc.t0).h;
        nb9 nb9Var = qb9Var.v0;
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
        sc9 b = sc9.b(str);
        qb9Var.x0 = b;
        nb9Var.e(b);
        qb9Var.k();
        qb9Var.setDelegate(this);
        g48Var.addView(qb9Var);
        W();
        if (z) {
            u0(qb9Var);
            x0(qb9Var, true);
        }
        return qb9Var;
    }

    public final ex9 d0(String str, boolean z) {
        this.P1 = true;
        this.R1 = true;
        h0();
        g48 g48Var = this.r0;
        int measuredWidth = g48Var.getMeasuredWidth();
        g48Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.r1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        wua wuaVar = new wua(floor, floor);
        ex9 ex9Var = new ex9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - am.M(16.0f), (wuaVar.b / 2.0f) + am.M(72.0f)), wuaVar, str);
        ex9Var.setDelegate(this);
        g48Var.addView(ex9Var);
        W();
        byte b = 0;
        if (z) {
            u0(ex9Var);
            post(new q38(this, ex9Var, b));
        }
        this.R1 = false;
        return ex9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Q1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nt6 nt6Var;
        if ((view == this.o0 || view == this.p0 || view == this.r0 || view == this.q0) && (nt6Var = this.f0) != null) {
            canvas.save();
            r1 = this.n0 ? 0 : am.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = nt6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nt6Var.e)) / nt6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nt6Var.f)) / nt6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - am.M(48.0f))) - scaleY) / 2.0f) + am.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final d48 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            f = -(nt6Var.k + nt6Var.d);
            f2 = 0.75f / nt6Var.c;
        } else {
            f = 0.0f;
        }
        k46 k46Var = new k46(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        d48 d48Var = new d48(context, k46Var.a, k46Var.c, k46Var.b, new wua(floor, floor), document, obj);
        boolean C4 = ca7.C4(document);
        ImageReceiver imageReceiver = d48Var.z0;
        if (C4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        d48Var.setDelegate(this);
        this.r0.addView(d48Var);
        W();
        return d48Var;
    }

    public final bub f0(boolean z) {
        wua paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        bub bubVar = new bub(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.a1, this.l0);
        float f = paintingSize.a / 9.0f;
        o38 o38Var = new o38(this, (byte) 0);
        bubVar.y0 = (int) (0.5f * f);
        bubVar.z0 = (int) (f * 2.0f);
        bubVar.A0 = o38Var;
        float f2 = K0.x;
        g48 g48Var = this.r0;
        if (f2 == g48Var.getMeasuredWidth() / 2.0f) {
            bubVar.setStickyX(2);
        }
        if (K0.y == g48Var.getMeasuredHeight() / 2.0f) {
            bubVar.setStickyY(2);
        }
        bubVar.setDelegate(this);
        bubVar.setMaxWidth(this.r1 - am.M(32.0f));
        int i = this.f1;
        bubVar.setTypeface(le8.e(i).j);
        bubVar.setType(le8.e(i).h);
        g48Var.addView(bubVar, b1f.c(-2.0f, -2));
        W();
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            bubVar.j(1.0f / nt6Var.c);
            bubVar.f(-(nt6Var.k + nt6Var.d));
        }
        if (z) {
            u0(bubVar);
            bubVar.q();
            x0(bubVar, false);
            bubVar.getFocusedView().requestFocus();
            am.H3(bubVar.getFocusedView());
            this.k0 = true;
            int i2 = le8.e(i).g;
            t28 t28Var = this.L0;
            t28Var.d(i2, true);
            t28Var.setOutlineType(le8.e(i).h);
        }
        return bubVar;
    }

    public final t5d g0(q5d q5dVar) {
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        g48 g48Var = this.r0;
        float measuredWidth = g48Var.getMeasuredWidth() <= 0 ? this.r1 : g48Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - am.M(58.0f);
        t5d t5dVar = new t5d(getContext(), K0, this.f1, q5dVar, measuredWidth / 240.0f, M);
        if (K0.x == g48Var.getMeasuredWidth() / 2.0f) {
            t5dVar.setStickyX(2);
        }
        if (K0.y == g48Var.getMeasuredHeight() / 2.0f) {
            t5dVar.setStickyY(2);
        }
        rob robVar = this.a1;
        if (robVar != null && (i = robVar.a) != -47814) {
            t5dVar.setColor(i);
        }
        t5dVar.setDelegate(this);
        t5dVar.setMaxWidth(M);
        g48Var.addView(t5dVar, b1f.c(-2.0f, -2));
        W();
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            t5dVar.j(1.0f / nt6Var.c);
            t5dVar.f(-(nt6Var.k + nt6Var.d));
        }
        return t5dVar;
    }

    public int getAdditionalBottom() {
        return am.M(24.0f);
    }

    public int getAdditionalTop() {
        return am.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.o0.c(true, false);
    }

    public View getBottomLayout() {
        return this.t0;
    }

    public View getCancelView() {
        return this.a0;
    }

    public float getCropRotation() {
        nt6 nt6Var = this.f0;
        if (nt6Var != null) {
            return nt6Var.d + nt6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.b0;
    }

    public View getEntitiesView() {
        return this.r0;
    }

    public long getLcm() {
        return this.G0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        an[] anVarArr;
        g48 g48Var = this.r0;
        int childCount = g48Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = g48Var.getChildAt(i);
            if (childAt instanceof dcb) {
                TLRPC.Document sticker = ((dcb) childAt).getSticker();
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
            } else if (childAt instanceof bub) {
                CharSequence text = ((bub) childAt).getText();
                if ((text instanceof Spanned) && (anVarArr = (an[]) ((Spanned) text).getSpans(0, text.length(), an.class)) != null) {
                    for (an anVar : anVarArr) {
                        if (anVar != null) {
                            TLRPC.Document document = anVar.document;
                            if (document == null) {
                                document = pm.e(this.f1, anVar.getDocumentId());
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
        return Arrays.asList(this.o0, this.p0, this.r0, this.q0);
    }

    public View getRenderInputView() {
        return this.p0;
    }

    public ji9 getRenderView() {
        return this.o0;
    }

    public p64 getSelectedEntity() {
        return this.j0;
    }

    public View getSelectionEntitiesView() {
        return this.q0;
    }

    public View getTextDimView() {
        return this.x0;
    }

    public View getTopLayout() {
        return this.s0;
    }

    public View getWeightChooserView() {
        return this.D0;
    }

    @Override // xjb
    public final boolean h(MotionEvent motionEvent) {
        if (this.Q1) {
            return false;
        }
        if (this.j0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.o0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            g48 g48Var = this.r0;
            if (i >= g48Var.getChildCount()) {
                return;
            }
            View childAt = g48Var.getChildAt(i);
            if (childAt instanceof ex9) {
                if (this.j0 == childAt) {
                    w0();
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(r63.h).withEndAction(new q38(this, (ex9) childAt, (byte) 1)).start();
            }
            i++;
        }
    }

    @Override // n64
    public final boolean i(p64 p64Var) {
        return x0(p64Var, true);
    }

    public abstract void i0();

    public final m97 j0() {
        int i = 0;
        while (true) {
            g48 g48Var = this.r0;
            if (i >= g48Var.getChildCount()) {
                return null;
            }
            View childAt = g48Var.getChildAt(i);
            if (childAt instanceof m97) {
                return (m97) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, kgb kgbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        g48 g48Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        m97 m97Var;
        e97 e97Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        mm1 mm1Var;
        f3b f3bVar;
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
        m48 m48Var = this;
        f48 f48Var = m48Var.o0;
        int i6 = 0;
        g48 g48Var2 = m48Var.r0;
        byte b2 = 1;
        if (z) {
            createBitmap = f48Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, g48Var2.getMeasuredWidth()), Math.max(1, g48Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                m48Var.G0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < g48Var2.getChildCount(); i++) {
                    if (g48Var2.getChildAt(i) instanceof p64) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = g48Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = g48Var2.getChildAt(i7);
                        if (childAt instanceof p64) {
                            p64 p64Var = (p64) childAt;
                            p64Var.getPosition();
                            umc umcVar = new umc();
                            if (!(p64Var instanceof vd1)) {
                                if (arrayList != null) {
                                    boolean z12 = p64Var instanceof bub;
                                    int i8 = m48Var.f1;
                                    if (z12) {
                                        umcVar.a = b2;
                                        bub bubVar = (bub) p64Var;
                                        CharSequence text = bubVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            g48Var = g48Var2;
                                            an[] anVarArr = (an[]) spanned2.getSpans(i6, text.length(), an.class);
                                            if (anVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < anVarArr.length) {
                                                    an anVar = anVarArr[i9];
                                                    an[] anVarArr2 = anVarArr;
                                                    TLRPC.Document document = anVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = pm.e(i8, anVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        pm.g(i8).e(document);
                                                    }
                                                    tmc tmcVar = new tmc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    tmcVar.document_id = anVar.getDocumentId();
                                                    tmcVar.document = document;
                                                    tmcVar.offset = spanned2.getSpanStart(anVar);
                                                    tmcVar.length = spanned2.getSpanEnd(anVar) - tmcVar.offset;
                                                    gf4.H(i8);
                                                    tmcVar.a = gf4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(tmcVar.a).exists()) {
                                                            break;
                                                        }
                                                        gf4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        tmcVar.a = gf4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean L2 = ca7.L2(tmcVar.document, z11);
                                                    if (L2 || o0(tmcVar.document)) {
                                                        tmcVar.c = (byte) (tmcVar.c | (L2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (ca7.C4(tmcVar.document)) {
                                                        tmcVar.c = (byte) (tmcVar.c | 8);
                                                    }
                                                    umcVar.k.add(tmcVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        m48Var.G0 = m48Var.G0.multiply(valueOf).divide(m48Var.G0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    anVarArr = anVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            g48Var = g48Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        umcVar.j = text.toString();
                                        umcVar.b = (byte) bubVar.getType();
                                        umcVar.l = bubVar.getSwatch().a;
                                        umcVar.m = bubVar.getTextSize();
                                        umcVar.n = bubVar.getTypeface();
                                        umcVar.p = bubVar.getAlign();
                                    } else {
                                        g48Var = g48Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (p64Var instanceof dcb) {
                                            umcVar.a = (byte) 0;
                                            dcb dcbVar = (dcb) p64Var;
                                            wua baseSize = dcbVar.getBaseSize();
                                            umcVar.f = baseSize.a;
                                            umcVar.g = baseSize.b;
                                            umcVar.B = dcbVar.getSticker();
                                            umcVar.C = dcbVar.getParentObject();
                                            TLRPC.Document sticker = dcbVar.getSticker();
                                            gf4.H(djc.t0);
                                            umcVar.j = gf4.L(sticker, null, true, true).getAbsolutePath();
                                            if (ca7.L2(sticker, true) || o0(sticker)) {
                                                boolean L22 = ca7.L2(sticker, true);
                                                umcVar.b = (byte) (umcVar.b | (L22 ? (byte) 1 : (byte) 4));
                                                r21 = (L22 || o0(sticker)) ? dcbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    m48Var.G0 = m48Var.G0.multiply(valueOf2).divide(m48Var.G0.gcd(valueOf2));
                                                }
                                            }
                                            if (ca7.C4(sticker)) {
                                                umcVar.l = -1;
                                                umcVar.b = (byte) (umcVar.b | 8);
                                            }
                                            if (dcbVar.v0) {
                                                umcVar.b = (byte) (umcVar.b | 2);
                                            }
                                        } else if (p64Var instanceof hh8) {
                                            hh8 hh8Var = (hh8) p64Var;
                                            umcVar.a = (byte) 2;
                                            wua baseSize2 = hh8Var.getBaseSize();
                                            umcVar.f = baseSize2.a;
                                            umcVar.g = baseSize2.b;
                                            umcVar.j = hh8Var.q(i8);
                                            umcVar.u = hh8Var.J0;
                                            if (hh8Var.v0) {
                                                umcVar.b = (byte) (umcVar.b | 2);
                                            }
                                        } else if (p64Var instanceof oj6) {
                                            oj6 oj6Var = (oj6) p64Var;
                                            gj6 gj6Var = oj6Var.s0;
                                            umcVar.a = (byte) 3;
                                            umcVar.b = (byte) oj6Var.getType();
                                            umcVar.f = gj6Var.getWidth();
                                            umcVar.g = gj6Var.getHeight();
                                            umcVar.j = gj6Var.getText();
                                            umcVar.l = oj6Var.t0 ? oj6Var.getColor() : 0;
                                            umcVar.Q = gj6Var.E;
                                            umcVar.O = oj6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = oj6Var.x0;
                                            umcVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = gj6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                tmc tmcVar2 = new tmc();
                                                tmcVar2.document_id = codeEmojiDocument.id;
                                                tmcVar2.document = codeEmojiDocument;
                                                gf4.H(i8);
                                                tmcVar2.a = gf4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean L23 = ca7.L2(tmcVar2.document, true);
                                                if (L23 || o0(tmcVar2.document)) {
                                                    tmcVar2.c = (byte) (tmcVar2.c | (L23 ? (byte) 1 : (byte) 4));
                                                }
                                                umcVar.k.add(tmcVar2);
                                            }
                                        } else if (p64Var instanceof t5d) {
                                            t5d t5dVar = (t5d) p64Var;
                                            gj6 gj6Var2 = t5dVar.s0;
                                            umcVar.a = (byte) 8;
                                            umcVar.b = (byte) t5dVar.getType();
                                            umcVar.f = gj6Var2.getWidth();
                                            umcVar.g = gj6Var2.getHeight();
                                            umcVar.j = gj6Var2.getText();
                                            umcVar.l = t5dVar.t0 ? t5dVar.getColor() : 0;
                                            umcVar.Q = gj6Var2.E;
                                            umcVar.P = t5dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = t5dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = gj6Var2.f.getColor();
                                            umcVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = gj6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                tmc tmcVar3 = new tmc();
                                                tmcVar3.document_id = codeEmojiDocument2.id;
                                                tmcVar3.document = codeEmojiDocument2;
                                                gf4.H(i8);
                                                tmcVar3.a = gf4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean L24 = ca7.L2(tmcVar3.document, true);
                                                if (L24 || o0(tmcVar3.document)) {
                                                    tmcVar3.c = (byte) (tmcVar3.c | (L24 ? (byte) 1 : (byte) 4));
                                                }
                                                umcVar.k.add(tmcVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(umcVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            umcVar.q = view.getWidth();
                                            umcVar.r = view.getHeight();
                                            umcVar.f = (view.getWidth() * scaleX) / g48Var.getMeasuredWidth();
                                            umcVar.g = (view.getHeight() * scaleY) / g48Var.getMeasuredHeight();
                                            umcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / g48Var.getMeasuredWidth();
                                            umcVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / g48Var.getMeasuredHeight();
                                            umcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            umcVar.y = ((view.getWidth() / 2.0f) + x) / g48Var.getMeasuredWidth();
                                            umcVar.z = ((view.getHeight() / 2.0f) + y) / g48Var.getMeasuredHeight();
                                            umcVar.w = umcVar.q / g48Var.getMeasuredWidth();
                                            umcVar.x = umcVar.r / g48Var.getMeasuredHeight();
                                            umcVar.v = scaleX;
                                            if (p64Var instanceof m97) {
                                                z9 = z7;
                                                if (p64Var instanceof dcb) {
                                                    float v = ((dcb) p64Var).z0.v();
                                                    float f = (umcVar.f / 2.0f) + umcVar.c;
                                                    float f2 = (umcVar.g / 2.0f) + umcVar.d;
                                                    float measuredWidth = g48Var.getMeasuredWidth() / g48Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (umcVar.f * measuredWidth) / v;
                                                        umcVar.g = f3;
                                                        umcVar.r = (int) (umcVar.q / v);
                                                        umcVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (umcVar.g / measuredWidth) * v;
                                                        umcVar.f = f4;
                                                        umcVar.q = (int) (umcVar.r * v);
                                                        umcVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = umcVar.N;
                                                    if (mediaArea3 != null && (((z10 = p64Var instanceof oj6)) || (p64Var instanceof t5d) || (p64Var instanceof kc6) || (p64Var instanceof qb9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = umcVar.c;
                                                        float f6 = umcVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((umcVar.g / 2.0f) + umcVar.d) * 100.0f;
                                                        if (z10) {
                                                            gj6 gj6Var3 = ((oj6) p64Var).s0;
                                                            mediaAreaCoordinates2.w = gp9.e((gj6Var3.J << 1) * scaleX, g48Var.getMeasuredWidth(), f6, 100.0f);
                                                            umcVar.N.coordinates.h = gp9.e((gj6Var3.K << 1) * scaleY, g48Var.getMeasuredHeight(), umcVar.g, 100.0f);
                                                        } else if (p64Var instanceof t5d) {
                                                            gj6 gj6Var4 = ((t5d) p64Var).s0;
                                                            mediaAreaCoordinates2.w = gp9.e((gj6Var4.J << 1) * scaleX, g48Var.getMeasuredWidth(), f6, 100.0f);
                                                            umcVar.N.coordinates.h = gp9.e((gj6Var4.K << 1) * scaleY, g48Var.getMeasuredHeight(), umcVar.g, 100.0f);
                                                        } else if (p64Var instanceof kc6) {
                                                            zb6 zb6Var = ((kc6) p64Var).s0;
                                                            mediaAreaCoordinates2.w = gp9.e((zb6Var.f << 1) * scaleX, g48Var.getMeasuredWidth(), f6, 100.0f);
                                                            umcVar.N.coordinates.h = gp9.e((zb6Var.h << 1) * scaleY, g48Var.getMeasuredHeight(), umcVar.g, 100.0f);
                                                        } else if (p64Var instanceof qb9) {
                                                            qb9 qb9Var = (qb9) p64Var;
                                                            float padding = ((qb9Var.getPadding() << 1) * scaleX) / g48Var.getMeasuredWidth();
                                                            float padding2 = ((qb9Var.getPadding() << 1) * scaleX) / g48Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = umcVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (umcVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (umcVar.g - padding2) * 100.0f;
                                                        }
                                                        umcVar.N.coordinates.rotation = ((-umcVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((oj6) p64Var).s0.getRadius();
                                                        } else if (p64Var instanceof t5d) {
                                                            radius = ((t5d) p64Var).s0.getRadius();
                                                        } else if (p64Var instanceof kc6) {
                                                            radius = ((kc6) p64Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                m97 m97Var2 = (m97) p64Var;
                                                f97 f97Var = m97Var2.t0;
                                                e97 e97Var2 = m97Var2.s0;
                                                RectF rectF = am.P;
                                                z9 = z7;
                                                double r = m97Var2.r(rectF);
                                                rectF.offset(e97Var2.getX(), e97Var2.getY());
                                                rectF.offset(f97Var.getX(), f97Var.getY());
                                                umcVar.N.coordinates.x = (((rectF.centerX() * scaleX) + gp9.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / g48Var.getMeasuredWidth()) * 100.0f;
                                                umcVar.N.coordinates.y = (((rectF.centerY() * scaleY) + gp9.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / g48Var.getMeasuredHeight()) * 100.0f;
                                                umcVar.N.coordinates.w = ((rectF.width() * scaleX) / g48Var.getMeasuredWidth()) * 100.0f;
                                                umcVar.N.coordinates.h = ((rectF.height() * scaleY) / g48Var.getMeasuredHeight()) * 100.0f;
                                                umcVar.N.coordinates.rotation = ((-umcVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = umcVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (p64Var instanceof kc6) {
                                                kc6 kc6Var = (kc6) p64Var;
                                                zb6 zb6Var2 = kc6Var.s0;
                                                umcVar.a = (byte) 7;
                                                if (zb6Var2.e()) {
                                                    umcVar.b = (byte) zb6Var2.getPreviewType();
                                                } else {
                                                    umcVar.b = (byte) kc6Var.getType();
                                                }
                                                umcVar.f = zb6Var2.getWidth();
                                                umcVar.g = zb6Var2.getHeight();
                                                umcVar.l = kc6Var.v0 ? kc6Var.getColor() : 0;
                                                umcVar.Q = zb6Var2.e;
                                                umcVar.a0 = kc6Var.w0;
                                                boolean z13 = zb6Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = zb6Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        us5.z().L(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    yb6 yb6Var = umcVar.a0;
                                                    yb6Var.a |= 4;
                                                    yb6Var.i = zb6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                umcVar.N = tL_mediaAreaUrl;
                                                yb6 yb6Var2 = kc6Var.w0;
                                                if (yb6Var2 != null) {
                                                    TLRPC.WebPage webPage = yb6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? kc6Var.w0.c : kc6Var.w0.d.url;
                                                    umcVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (p64Var instanceof qb9) {
                                                    qb9 qb9Var2 = (qb9) p64Var;
                                                    umcVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    umcVar.N = tL_mediaAreaSuggestedReaction;
                                                    sc9 currentReaction = qb9Var2.getCurrentReaction();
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
                                                    umcVar.N.dark = qb9Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = umcVar.N;
                                                    mediaArea4.flipped = qb9Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (p64Var instanceof ex9) {
                                                    ex9 ex9Var = (ex9) p64Var;
                                                    wua baseSize3 = ex9Var.getBaseSize();
                                                    umcVar.f = baseSize3.a;
                                                    umcVar.g = baseSize3.b;
                                                    umcVar.a = (byte) 5;
                                                    if (kgbVar != null) {
                                                        umcVar.j = kgbVar.o0.getAbsolutePath();
                                                        umcVar.R = kgbVar.r0;
                                                        long j = kgbVar.q0;
                                                        umcVar.U = j;
                                                        float f7 = j;
                                                        umcVar.S = (long) (kgbVar.s0 * f7);
                                                        umcVar.T = (long) (kgbVar.t0 * f7);
                                                    }
                                                    umcVar.b = (byte) 4;
                                                    if (ex9Var.t0) {
                                                        umcVar.b = (byte) 6;
                                                    }
                                                } else if (p64Var instanceof m97) {
                                                    m97 m97Var3 = (m97) p64Var;
                                                    e97 e97Var3 = m97Var3.s0;
                                                    ArrayList arrayList3 = m97Var3.u0;
                                                    f97 f97Var2 = m97Var3.t0;
                                                    umcVar.a = (byte) 6;
                                                    int width = m97Var3.getWidth();
                                                    umcVar.q = width;
                                                    umcVar.f = width;
                                                    int height = m97Var3.getHeight();
                                                    umcVar.r = height;
                                                    umcVar.g = height;
                                                    ca7 ca7Var = arrayList3.size() > 0 ? (ca7) arrayList3.get(0) : null;
                                                    if (ca7Var != null && (message = ca7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            umcVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= f97Var2.getChildCount()) {
                                                                    mm1Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = f97Var2.getChildAt(i14);
                                                                if (childAt2 instanceof mm1) {
                                                                    mm1Var = (mm1) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (mm1Var == null || (f3bVar = mm1Var.H0) == null || (imageReceiver3 = f3bVar.d) == null) {
                                                                m97Var = m97Var3;
                                                                e97Var = e97Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (kgbVar != null) {
                                                                        Matrix matrix = kgbVar.n0;
                                                                        if (kgbVar.K) {
                                                                            matrix.reset();
                                                                            if (f97Var2.getChildCount() == 1) {
                                                                                view3 = f97Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof td2 ? ((td2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, kgbVar.k0), imageReceiver2.O0 / Math.max(1, kgbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((kgbVar.k0 * max) / 2.0f), imageReceiver2.s() - ((kgbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(e97Var.getX(), e97Var.getY());
                                                                                matrix.postTranslate(f97Var2.getX(), f97Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(m97Var.getScaleX(), m97Var.getScaleY(), m97Var.getPivotX(), m97Var.getPivotY());
                                                                                matrix.postRotate(m97Var.getRotation(), m97Var.getPivotX(), m97Var.getPivotY());
                                                                                matrix.postTranslate(m97Var.getX(), m97Var.getY());
                                                                                matrix.postScale(1.0f / g48Var.getWidth(), 1.0f / g48Var.getHeight());
                                                                                matrix.postScale(kgbVar.i0, kgbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(umcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                umcVar.q = view.getWidth();
                                                                umcVar.r = view.getHeight();
                                                                umcVar.f = (view.getWidth() * scaleX) / g48Var.getMeasuredWidth();
                                                                umcVar.g = (view.getHeight() * scaleY2) / g48Var.getMeasuredHeight();
                                                                umcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / g48Var.getMeasuredWidth();
                                                                umcVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / g48Var.getMeasuredHeight();
                                                                umcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                umcVar.y = ((view.getWidth() / 2.0f) + x2) / g48Var.getMeasuredWidth();
                                                                umcVar.z = ((view.getHeight() / 2.0f) + y2) / g48Var.getMeasuredHeight();
                                                                umcVar.w = umcVar.q / g48Var.getMeasuredWidth();
                                                                umcVar.x = umcVar.r / g48Var.getMeasuredHeight();
                                                                umcVar.v = scaleX;
                                                                if (p64Var instanceof m97) {
                                                                }
                                                                mediaArea = umcVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) o5b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = am.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + mm1Var.getX() + f97Var2.getX() + mm1Var.F0;
                                                                    float s = imageReceiver3.s() + mm1Var.getY() + f97Var2.getY() + mm1Var.G0;
                                                                    umc umcVar2 = new umc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    umcVar2.a = (byte) 0;
                                                                    umcVar2.f = M;
                                                                    umcVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    umcVar2.B = document2;
                                                                    umcVar2.C = starGift;
                                                                    gf4.H(djc.t0);
                                                                    umcVar2.j = gf4.M(document2, true).getAbsolutePath();
                                                                    if (ca7.L2(document2, true) || o0(document2)) {
                                                                        boolean L25 = ca7.L2(document2, true);
                                                                        umcVar2.b = (byte) (umcVar2.b | (L25 ? (byte) 1 : (byte) 4));
                                                                        z99 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (L25 || o0(document2))) {
                                                                            r21 = y3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            m48Var.G0 = m48Var.G0.multiply(valueOf3).divide(m48Var.G0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    umcVar2.q = i15;
                                                                    umcVar2.r = i15;
                                                                    umcVar2.f = (M * scaleX2) / g48Var.getMeasuredWidth();
                                                                    umcVar2.g = (M * scaleY3) / g48Var.getMeasuredHeight();
                                                                    umcVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    umcVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float x4 = gp9.x(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    m97Var = m97Var3;
                                                                    e97Var = e97Var3;
                                                                    view = childAt;
                                                                    double d2 = x4;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x5 = gp9.x(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    umcVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x5)) + umcVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x5) + (Math.sin(rotation) * d2) + umcVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + umcVar2.c;
                                                                    umcVar2.c = f9;
                                                                    umcVar2.d = (f8 * scaleY3) + cos;
                                                                    umcVar2.c = f9 / g48Var.getMeasuredWidth();
                                                                    umcVar2.d /= g48Var.getMeasuredHeight();
                                                                    umcVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    umcVar2.v = scaleX2;
                                                                    arrayList.add(umcVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    m97Var = m97Var3;
                                                                    e97Var = e97Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(umcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                umcVar.q = view.getWidth();
                                                                umcVar.r = view.getHeight();
                                                                umcVar.f = (view.getWidth() * scaleX) / g48Var.getMeasuredWidth();
                                                                umcVar.g = (view.getHeight() * scaleY22) / g48Var.getMeasuredHeight();
                                                                umcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / g48Var.getMeasuredWidth();
                                                                umcVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / g48Var.getMeasuredHeight();
                                                                umcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                umcVar.y = ((view.getWidth() / 2.0f) + x22) / g48Var.getMeasuredWidth();
                                                                umcVar.z = ((view.getHeight() / 2.0f) + y22) / g48Var.getMeasuredHeight();
                                                                umcVar.w = umcVar.q / g48Var.getMeasuredWidth();
                                                                umcVar.x = umcVar.r / g48Var.getMeasuredHeight();
                                                                umcVar.v = scaleX;
                                                                if (p64Var instanceof m97) {
                                                                }
                                                                mediaArea = umcVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    m97Var = m97Var3;
                                                    e97Var = e97Var3;
                                                    view = childAt;
                                                    if (ca7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        umcVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) umcVar.N).channel = li7.s1(i8).h1(-kgb.p(ca7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) umcVar.N;
                                                        Boolean C = kgb.C(ca7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? ca7Var.k.fwd_from.channel_post : ca7Var.f1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        umcVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(umcVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    umcVar.q = view.getWidth();
                                                    umcVar.r = view.getHeight();
                                                    umcVar.f = (view.getWidth() * scaleX) / g48Var.getMeasuredWidth();
                                                    umcVar.g = (view.getHeight() * scaleY222) / g48Var.getMeasuredHeight();
                                                    umcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / g48Var.getMeasuredWidth();
                                                    umcVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / g48Var.getMeasuredHeight();
                                                    umcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    umcVar.y = ((view.getWidth() / 2.0f) + x222) / g48Var.getMeasuredWidth();
                                                    umcVar.z = ((view.getHeight() / 2.0f) + y222) / g48Var.getMeasuredHeight();
                                                    umcVar.w = umcVar.q / g48Var.getMeasuredWidth();
                                                    umcVar.x = umcVar.r / g48Var.getMeasuredHeight();
                                                    umcVar.v = scaleX;
                                                    if (p64Var instanceof m97) {
                                                    }
                                                    mediaArea = umcVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(umcVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                umcVar.q = view.getWidth();
                                                umcVar.r = view.getHeight();
                                                umcVar.f = (view.getWidth() * scaleX) / g48Var.getMeasuredWidth();
                                                umcVar.g = (view.getHeight() * scaleY2222) / g48Var.getMeasuredHeight();
                                                umcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / g48Var.getMeasuredWidth();
                                                umcVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / g48Var.getMeasuredHeight();
                                                umcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                umcVar.y = ((view.getWidth() / 2.0f) + x2222) / g48Var.getMeasuredWidth();
                                                umcVar.z = ((view.getHeight() / 2.0f) + y2222) / g48Var.getMeasuredHeight();
                                                umcVar.w = umcVar.q / g48Var.getMeasuredWidth();
                                                umcVar.x = umcVar.r / g48Var.getMeasuredHeight();
                                                umcVar.v = scaleX;
                                                if (p64Var instanceof m97) {
                                                }
                                                mediaArea = umcVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            m48Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            g48Var2 = g48Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(umcVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    umcVar.q = view.getWidth();
                                    umcVar.r = view.getHeight();
                                    umcVar.f = (view.getWidth() * scaleX) / g48Var.getMeasuredWidth();
                                    umcVar.g = (view.getHeight() * scaleY22222) / g48Var.getMeasuredHeight();
                                    umcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / g48Var.getMeasuredWidth();
                                    umcVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / g48Var.getMeasuredHeight();
                                    umcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    umcVar.y = ((view.getWidth() / 2.0f) + x22222) / g48Var.getMeasuredWidth();
                                    umcVar.z = ((view.getHeight() / 2.0f) + y22222) / g48Var.getMeasuredHeight();
                                    umcVar.w = umcVar.q / g48Var.getMeasuredWidth();
                                    umcVar.x = umcVar.r / g48Var.getMeasuredHeight();
                                    umcVar.v = scaleX;
                                    if (p64Var instanceof m97) {
                                    }
                                    mediaArea = umcVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    g48Var = g48Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && umcVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / g48Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(umcVar.c * g48Var.getMeasuredWidth(), umcVar.d * g48Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((umcVar.f / 2.0f) / view.getScaleX()) * g48Var.getMeasuredWidth(), ((umcVar.g / 2.0f) / view.getScaleY()) * g48Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof bub) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof m97) {
                                                    m97 m97Var4 = (m97) view2;
                                                    f97 f97Var3 = m97Var4.t0;
                                                    boolean z14 = true;
                                                    m97Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < f97Var3.getChildCount()) {
                                                        View childAt3 = f97Var3.getChildAt(i17);
                                                        if (childAt3 instanceof td2) {
                                                            ((td2) childAt3).Yc = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    m97Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < f97Var3.getChildCount()) {
                                                        View childAt4 = f97Var3.getChildAt(i18);
                                                        if (childAt4 instanceof td2) {
                                                            ((td2) childAt4).Yc = z15;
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
                                                Bitmap a = wd1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    lf4.f(e);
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
                                        m48Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        g48Var2 = g48Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                m48Var = this;
                                b2 = b;
                                i6 = i3;
                                g48Var2 = g48Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((vd1) p64Var).y(g48Var2.getMeasuredWidth(), g48Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        g48Var = g48Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        m48Var = this;
                        b2 = b;
                        i6 = i3;
                        g48Var2 = g48Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = f48Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        m48Var.G0 = BigInteger.ONE;
        i2 = 0;
        while (i < g48Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.d0.a() || this.P1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.U1) {
            D0(0);
        }
        if (z) {
            y44 y44Var = this.T1;
            if (y44Var == null || y44Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T1.getMeasuredHeight());
            ofFloat.addUpdateListener(new f38(this, b));
            this.W1 = true;
            ofFloat.addListener(new z38(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(jb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        y44 y44Var;
        if (!this.U1 && (y44Var = this.T1) != null && y44Var.getVisibility() != 8) {
            this.T1.setVisibility(8);
        }
        int i = this.X1;
        this.X1 = 0;
        if (i != 0) {
            this.o1.a();
        }
    }

    @Override // n64
    public final boolean o() {
        return !(this.j0 instanceof m97);
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        qd1 qd1Var = this.K1;
        if (qd1Var != null) {
            qd1Var.f(null);
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
            qd1Var.a.k(false);
        }
        this.M1.k(false);
        ec9 ec9Var = this.z1;
        if (ec9Var != null) {
            am.E2(ec9Var);
            this.z1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ld1 ld1Var;
        this.g0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = am.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.c0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.h0.a;
        p64 p64Var = this.j0;
        if (p64Var != null) {
            p64Var.m();
        }
        measureChild(this.t0, i, i2);
        measureChild(this.D0, i, i2);
        measureChild(this.v0, i, i2);
        qd1 qd1Var = this.K1;
        if (qd1Var != null && (ld1Var = qd1Var.e) != null) {
            ld1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.u0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.X1 - this.m1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        FrameLayout frameLayout = this.s0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), am.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.g0 = false;
        if (am.M(20.0f) >= 0 && !this.U1 && !this.W1) {
            this.g0 = true;
            n0();
            this.g0 = false;
        }
        if (am.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // n64
    public final boolean p() {
        return !this.k0;
    }

    public final void p0(le8 le8Var, Integer num) {
        le8Var.h(num.intValue(), true);
        le8Var.g();
        setNewColor(num.intValue());
        this.W0.setSelectedColorIndex(le8Var.d());
        this.t1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.C1) {
            if (this.z1.getReactionsWindow() == null || this.z1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.z1.b();
            return true;
        }
        if (this.b1) {
            C0(false);
            return true;
        }
        if (this.U1) {
            m0(true);
            return true;
        }
        if (!this.k0) {
            return false;
        }
        if (!this.m0) {
            x0(null, true);
            return true;
        }
        this.m0 = false;
        this.o1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }

    @Override // v28
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        p48 p48Var = this.D0;
        if (z || (e21Var instanceof a21)) {
            p48Var.b(0.4f, 1.75f);
        } else {
            p48Var.b(0.05f, 1.0f);
        }
        p48Var.setDrawCenter(!(e21Var instanceof d21));
        f48 f48Var = this.o0;
        if (f48Var.getCurrentBrush() instanceof d21) {
            this.C0 = true;
        }
        f48Var.setBrush(e21Var);
        rob robVar = this.a1;
        int i = robVar.a;
        robVar.a = le8.e(this.f1).c();
        robVar.c = this.E0.get();
        y0(robVar, Integer.valueOf(i), false);
        this.p0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(cn0 cn0Var) {
        this.E1 = cn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.Q1 != z) {
            this.Q1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            g48 g48Var = this.r0;
            if (i >= g48Var.getChildCount()) {
                return;
            }
            View childAt = g48Var.getChildAt(i);
            if (childAt instanceof dcb) {
                ImageReceiver imageReceiver = ((dcb) childAt).z0;
                z99 y = imageReceiver.y();
                imageReceiver.m();
                if (y != null) {
                    y.J(Math.round(((j % y.n()) / y.n()) * y.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.y1) {
            this.y1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.l1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.k1 = runnable;
    }

    @Override // r28
    public final void t() {
        if (!this.V1 && !this.U1) {
            this.P1 = true;
            f0(true);
            return;
        }
        if (this.U1) {
            p64 p64Var = this.j0;
            if (p64Var instanceof bub) {
                this.o1.e = true;
                am.H3(((bub) p64Var).getEditText());
            }
        }
        D0(!this.U1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.y0;
        L0(1);
        postDelayed(new km6((Object) this, (byte) 14), 350L);
        a48 a48Var = new a48(this, getContext(), this.g1, i);
        this.O1 = a48Var;
        akb akbVar = this.m1;
        Objects.requireNonNull(akbVar);
        a48Var.s1 = new qx4((Object) akbVar, (byte) 28);
        boolean[] zArr = {true};
        a48Var.setOnDismissListener(new u36(this, zArr, i, (byte) 1));
        a48Var.u1 = new p38(this);
        a48Var.E0(new r(this, zArr, a48Var, (byte) 2));
        a48Var.show();
        s0(true);
    }

    @Override // n64
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.o0.getParent();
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

    public final void u0(p64 p64Var) {
        this.d0.b(p64Var.getUUID(), new n38(this, p64Var, (byte) 0));
    }

    @Override // bva, bwb
    public final void updateColors() {
        this.e1.setColor(-15132391);
    }

    @Override // n64
    public final int[] v(p64 p64Var) {
        int i = (int) p64Var.getPosition().x;
        int[] iArr = this.S1;
        iArr[0] = i;
        iArr[1] = (int) p64Var.getPosition().y;
        return iArr;
    }

    public final void v0(p64 p64Var) {
        p64 p64Var2 = this.j0;
        if (p64Var == p64Var2 && p64Var2 != null) {
            p64Var2.l(p64Var2.o0, false);
            w0();
            if (p64Var instanceof bub) {
                ValueAnimator valueAnimator = this.B0;
                if (valueAnimator != null && this.z0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.r0.removeView(p64Var);
        W();
        if (p64Var != null) {
            UUID uuid = p64Var.getUUID();
            ghc ghcVar = this.d0;
            ghcVar.b.remove(uuid);
            ghcVar.c.remove(uuid);
            am.f3(new hub(ghcVar, (byte) 22));
        }
        p48 p48Var = this.D0;
        av4 av4Var = this.E0;
        p48Var.setValueOverride(av4Var);
        p48Var.setShowPreview(true);
        float f = av4Var.get();
        rob robVar = this.a1;
        robVar.c = f;
        y0(robVar, null, false);
        if (this.R1 || !(p64Var instanceof ex9)) {
            return;
        }
        bkb bkbVar = ((fjb) this).e2;
        qjb qjbVar = bkbVar.Y0;
        if (qjbVar != null) {
            qjbVar.s(null, null, true);
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            fjbVar.h0();
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null) {
            rjbVar.setHasRoundVideo(false);
        }
        kgb kgbVar = bkbVar.L1;
        if (kgbVar != null) {
            File file = kgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kgbVar = bkbVar.L1;
                kgbVar.o0 = null;
            }
            if (kgbVar.p0 != null) {
                try {
                    new File(bkbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                bkbVar.L1.p0 = null;
            }
        }
    }

    @Override // v28
    public final le8 w() {
        return le8.e(this.f1);
    }

    public final void w0() {
        x0(null, true);
    }

    public final boolean x0(p64 p64Var, boolean z) {
        boolean z2;
        t0c t0cVar;
        t0c t0cVar2;
        ec9 ec9Var;
        int i;
        boolean z3 = p64Var instanceof bub;
        byte b = 2;
        if (z3 && ((i = this.z0) != -1 ? i != 2 : this.y0 != 2)) {
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.b1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            bub bubVar = (bub) p64Var;
            int gravity = bubVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            t28 t28Var = this.L0;
            t28Var.setAlignment(i2);
            c38 typeface = bubVar.getTypeface();
            if (typeface != null) {
                t28Var.setTypeface(typeface.a);
            }
            t28Var.e(bubVar.getType(), true);
            this.u0.invalidate();
        }
        p64 p64Var2 = this.j0;
        if (p64Var2 == null) {
            z2 = false;
        } else {
            if (p64Var2 == p64Var) {
                if (!p64Var.f0) {
                    if (p64Var instanceof oj6) {
                        oj6 oj6Var = (oj6) p64Var;
                        oj6Var.setType((oj6Var.getType() + 1) % oj6Var.getTypesCount());
                        return true;
                    }
                    if (p64Var instanceof t5d) {
                        t5d t5dVar = (t5d) p64Var;
                        t5dVar.setType((t5dVar.getType() + 1) % t5dVar.getTypesCount());
                        return true;
                    }
                    if (p64Var instanceof kc6) {
                        kc6 kc6Var = (kc6) p64Var;
                        zb6 zb6Var = kc6Var.s0;
                        if (zb6Var.e()) {
                            zb6Var.setPreviewType(zb6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        kc6Var.setType(kc6Var.getNextType());
                        return true;
                    }
                    if (!this.k0) {
                        if (p64Var instanceof bub) {
                            this.m0 = true;
                            i0();
                            return true;
                        }
                        if (!(p64Var instanceof qb9)) {
                            G0(p64Var2);
                            return true;
                        }
                        qb9 qb9Var = (qb9) p64Var;
                        if (this.C1 && this.A1 == p64Var) {
                            qb9Var.q(true);
                            return true;
                        }
                        qb9 qb9Var2 = this.A1;
                        if (qb9Var2 != null && qb9Var2 != qb9Var && (ec9Var = this.z1) != null) {
                            ec9Var.animate().alpha(0.0f).setListener(new x38(ec9Var, r2));
                            this.z1 = null;
                            this.C1 = false;
                            this.B1 = 0.0f;
                        }
                        if (this.z1 == null) {
                            ec9 ec9Var2 = new ec9(2, this.f1, new yv0(new e83(), b), getContext(), LaunchActivity.Q());
                            this.z1 = ec9Var2;
                            gn0 gn0Var = new gn0(this.E1, ec9Var2, 0, false);
                            this.z1.setPadding(0, am.M(22.0f), 0, am.M(22.0f));
                            this.m1.addView(this.z1, b1f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(vo2.o(-16777216, ru7.E1));
                            this.z1.setDelegate(new y38(this, gn0Var, paint));
                            this.z1.m(null, null, true);
                        }
                        this.z1.setFragment(LaunchActivity.Q());
                        this.A1 = qb9Var;
                        I0(true);
                        return true;
                    }
                    if (p64Var2 instanceof bub) {
                        am.H3(((bub) p64Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            p64Var2.l(p64Var2.o0, false);
            p64 p64Var3 = this.j0;
            if (p64Var3 instanceof bub) {
                ((bub) p64Var3).r();
                if (!z3) {
                    this.k0 = false;
                    am.w1(((bub) this.j0).getFocusedView());
                    m0(false);
                }
            } else if ((p64Var3 instanceof ex9) && (t0cVar2 = ((fjb) this).e2.a1) != null) {
                t0cVar2.l(false);
            }
            z2 = true;
        }
        p64 p64Var4 = this.j0;
        this.j0 = p64Var;
        if ((p64Var4 instanceof bub) && TextUtils.isEmpty(((bub) p64Var4).getText()) && !(p64Var4 instanceof vd1)) {
            v0(p64Var4);
        }
        p64 p64Var5 = this.j0;
        if (p64Var4 != p64Var5 && (p64Var5 instanceof ex9) && (t0cVar = ((fjb) this).e2.a1) != null) {
            t0cVar.l(true);
        }
        p64 p64Var6 = this.j0;
        av4 av4Var = this.E0;
        rob robVar = this.a1;
        p48 p48Var = this.D0;
        if (p64Var6 != null) {
            u38 u38Var = this.q0;
            p64Var6.o0 = u38Var;
            p64Var6.l(u38Var, true);
            p64 p64Var7 = this.j0;
            if (p64Var7 instanceof bub) {
                bub bubVar2 = (bub) p64Var7;
                bubVar2.getSwatch().c = robVar.c;
                bubVar2.B0 = false;
                z0(bubVar2.getSwatch());
                float f = (int) (this.h0.a / 9.0f);
                setTextWeightRange(bubVar2);
                p48Var.setValueOverride(new y36(bubVar2, f, z4 ? (byte) 1 : (byte) 0));
                p48Var.setShowPreview(false);
            } else {
                p48Var.setValueOverride(av4Var);
                p48Var.setShowPreview(true);
                robVar.c = av4Var.get();
                y0(robVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.B0;
            if (valueAnimator2 != null && this.z0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.b1) {
                C0(false);
            }
            L0(0);
            p48Var.setValueOverride(av4Var);
            p48Var.setShowPreview(true);
            robVar.c = av4Var.get();
            y0(robVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(rob robVar, Integer num, boolean z) {
        rob robVar2 = this.a1;
        if (robVar2 != robVar) {
            robVar2.a = robVar.a;
            robVar2.b = robVar.b;
            robVar2.c = robVar.c;
            int i = this.f1;
            le8.e(i).h(robVar.a, true);
            le8.e(i).j(robVar.c);
        }
        int i2 = robVar.a;
        f48 f48Var = this.o0;
        f48Var.setColor(i2);
        f48Var.setBrushSize(robVar.c);
        int i3 = robVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            h48 h48Var = this.t0;
            if (h48Var != null) {
                h48Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new o54(this, num, i3, b));
            duration.start();
        }
        p64 p64Var = this.j0;
        if (p64Var instanceof bub) {
            if (this.J1) {
                return;
            }
            ((bub) p64Var).setSwatch(new rob(robVar.b, robVar.c, robVar.a));
            return;
        }
        if (z) {
            if (p64Var instanceof oj6) {
                ((oj6) p64Var).setColor(robVar.a);
                ((oj6) this.j0).setType(3);
            } else if (p64Var instanceof t5d) {
                ((t5d) p64Var).setColor(robVar.a);
                ((t5d) this.j0).setType(3);
            } else if (p64Var instanceof kc6) {
                ((kc6) p64Var).setColor(robVar.a);
                ((kc6) this.j0).setType(0);
            }
        }
    }

    @Override // v28
    public final void z() {
        H0(new o38(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(rob robVar) {
        y0(robVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
