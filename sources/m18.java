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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class m18 extends xra implements xz7, m54, tz7, vra, rgb {
    public boolean A0;
    public Runnable A1;
    public int B0;
    public Runnable B1;
    public boolean C0;
    public final ugb C1;
    public final boolean D0;
    public AnimatorSet D1;
    public final g18 E0;
    public final x08 E1;
    public final sb F0;
    public ddb F1;
    public final v08 G0;
    public ArrayList G1;
    public final h18 H0;
    public int H1;
    public final FrameLayout I0;
    public int I1;
    public final i18 J0;
    public vn2 J1;
    public final v08 K0;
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
    public a99 P1;
    public float Q0;
    public k89 Q1;
    public ValueAnimator R0;
    public float R1;
    public boolean S0;
    public boolean S1;
    public final p18 T0;
    public boolean T1;
    public final li4 U0;
    public em0 U1;
    public final int V0;
    public final y00 V1;
    public BigInteger W0;
    public final kgb W1;
    public TextView X0;
    public boolean X1;
    public TextView Y0;
    public ObjectAnimator Y1;
    public TextView Z0;
    public boolean Z1;
    public final yz7 a1;
    public final tc1 a2;
    public final vz7 b1;
    public final ddb b2;
    public final g08 c1;
    public final th4 c2;
    public final ImageView d1;
    public final float[] d2;
    public final TextView e1;
    public b18 e2;
    public final TextView f1;
    public boolean f2;
    public final TextView g1;
    public boolean g2;
    public final Paint h1;
    public boolean h2;
    public final Paint i1;
    public final int[] i2;
    public float j1;
    public w34 j2;
    public boolean k1;
    public boolean k2;
    public uua l1;
    public boolean l2;
    public final w08 m1;
    public boolean m2;
    public final Paint n1;
    public int n2;
    public final Paint o1;
    public boolean o2;
    public final Paint p1;
    public int p2;
    public final lz7 q0;
    public final llb q1;
    public int q2;
    public final qz7 r0;
    public boolean r1;
    public int r2;
    public final Bitmap s0;
    public uua s1;
    public boolean s2;
    public final gec t0;
    public float t1;
    public final aq3 u0;
    public final Paint u1;
    public final jr6 v0;
    public final int v1;
    public boolean w0;
    public final un5 w1;
    public qra x0;
    public m8 x1;
    public boolean y0;
    public l18 y1;
    public o54 z0;
    public Rect z1;

    public m18(Context context, boolean z, File file, boolean z2, boolean z3, ugb ugbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ddb ddbVar, int i3, int i4, jr6 jr6Var, em0 em0Var, d73 d73Var, y00 y00Var, kgb kgbVar) {
        super(context, activity);
        aq3 aq3Var;
        em0 em0Var2;
        int i5;
        this.O0 = 0;
        this.P0 = -1;
        final zfb zfbVar = (zfb) this;
        li4 li4Var = new li4((Object) zfbVar, (byte) 21);
        this.U0 = li4Var;
        Paint paint = new Paint(1);
        this.h1 = paint;
        Paint paint2 = new Paint(1);
        this.i1 = paint2;
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.p1 = paint3;
        llb llbVar = new llb(1.0f, 0.016773745f, -1);
        this.q1 = llbVar;
        this.u1 = new Paint(1);
        th4 th4Var = new th4((Object) zfbVar, (byte) 24);
        this.c2 = th4Var;
        this.d2 = new float[2];
        this.g2 = false;
        this.i2 = new int[2];
        new f87(zfbVar, (byte) 5);
        setDelegate(this);
        this.U1 = em0Var;
        this.V1 = y00Var;
        this.K1 = z;
        this.L1 = file;
        this.M1 = z2;
        this.N1 = z3;
        this.C1 = ugbVar;
        this.H1 = i3;
        this.I1 = i4;
        this.W1 = kgbVar;
        this.v1 = i;
        if (z2 && !z3 && ddbVar != null && ddbVar.L != null && !ddbVar.v()) {
            this.b2 = ddbVar;
            File file2 = ddbVar.L;
            tc1 tc1Var = (file2 != null && file2.exists() && DictationAsr.x(i) && wo3.h()) ? new tc1(file2, th4Var) : null;
            this.a2 = tc1Var;
            if (tc1Var != null) {
                tc1Var.d = new l08(zfbVar, (byte) 0);
            }
        }
        un5 un5Var = new un5(d73Var);
        this.w1 = un5Var;
        this.v0 = jr6Var;
        this.D0 = context instanceof BubbleActivity;
        kb8 e = kb8.e(i);
        e.i(0, true);
        llbVar.a = e.c();
        llbVar.c = e.i;
        aq3 aq3Var2 = new aq3("Paint", true);
        this.u0 = aq3Var2;
        this.s0 = bitmap;
        this.V0 = i2;
        gec gecVar = new gec();
        this.t0 = gecVar;
        gecVar.a = new gp6(zfbVar, (byte) 25);
        View view = new View(context);
        this.N0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        w18 w18Var = new w18(getPaintingSize(), null, i2, em0Var);
        if (ddbVar == null || !ddbVar.u) {
            aq3Var = aq3Var2;
            em0Var2 = em0Var;
        } else {
            aq3Var = aq3Var2;
            em0Var2 = null;
        }
        g18 g18Var = new g18(zfbVar, context, w18Var, bitmap, bitmap2, em0Var2);
        this.E0 = g18Var;
        g18Var.setDelegate(new eo3((Object) zfbVar, (byte) 22));
        g18Var.setUndoStore(gecVar);
        g18Var.setQueue(aq3Var);
        g18Var.setVisibility(4);
        sb sbVar = new sb((byte) 24, context, zfbVar);
        this.F0 = sbVar;
        sbVar.setVisibility(4);
        h18 h18Var = new h18(zfbVar, context, new sq3(zfbVar));
        this.H0 = h18Var;
        this.F1 = ddbVar;
        this.G1 = arrayList;
        if (this.H1 > 0 && this.I1 > 0) {
            G0();
        }
        h18Var.setVisibility(4);
        this.G0 = new v08(zfbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        frameLayout.setPadding(gl.M(4.0f), gl.M(12.0f), gl.M(4.0f), gl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, vxe.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.d1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        final byte b = 1;
        imageView.setBackground(etb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: m08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                zfb zfbVar2 = zfbVar;
                switch (b2) {
                    case 0:
                        if (!zfbVar2.r1) {
                            if (!zfbVar2.k2) {
                                if (!zfbVar2.A0) {
                                    Runnable runnable = zfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    zfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                zfbVar2.s0(true);
                                break;
                            }
                        } else {
                            zfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        g18 g18Var2 = zfbVar2.E0;
                        if (g18Var2 != null && (g18Var2.getCurrentBrush() instanceof g11)) {
                            g18Var2.b();
                            zfbVar2.a1.setSelectedIndex(1);
                            zfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            zfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        g18 g18Var3 = zfbVar2.E0;
                        gec gecVar2 = zfbVar2.t0;
                        if (gecVar2.a()) {
                            if (g18Var3 != null && (g18Var3.getCurrentBrush() instanceof g11)) {
                                g18Var3.b();
                                zfbVar2.a1.setSelectedIndex(1);
                                zfbVar2.s((h11) h11.a.get(0));
                            }
                            if (g18Var3 != null) {
                                g18Var3.a();
                            }
                            gecVar2.c.clear();
                            gecVar2.b.clear();
                            gl.d3(new hxb(gecVar2, (byte) 14));
                            zfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        o54 o54Var = zfbVar2.z0;
                        if (o54Var instanceof xqb) {
                            gl.u1(((xqb) o54Var).getFocusedView());
                        }
                        if (zfbVar2.k2) {
                            zfbVar2.s0(false);
                        }
                        zfbVar2.B0(zfbVar2.z0);
                        zfbVar2.C0(null, true);
                        break;
                    default:
                        zfbVar2.C0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, vxe.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(etb.f0(822083583, 7, -1));
        linearLayout.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131746981, null));
        linearLayout.addView(nf4.k(context, R.drawable.photo_zoomout), vxe.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, vxe.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new i10((byte) 12));
        frameLayout.addView(linearLayout, vxe.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.e1 = textView2;
        textView2.setBackground(etb.f0(822083583, 7, -1));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setText(ue6.M0(2131746993, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        final byte b2 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: m08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                zfb zfbVar2 = zfbVar;
                switch (b22) {
                    case 0:
                        if (!zfbVar2.r1) {
                            if (!zfbVar2.k2) {
                                if (!zfbVar2.A0) {
                                    Runnable runnable = zfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    zfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                zfbVar2.s0(true);
                                break;
                            }
                        } else {
                            zfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        g18 g18Var2 = zfbVar2.E0;
                        if (g18Var2 != null && (g18Var2.getCurrentBrush() instanceof g11)) {
                            g18Var2.b();
                            zfbVar2.a1.setSelectedIndex(1);
                            zfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            zfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        g18 g18Var3 = zfbVar2.E0;
                        gec gecVar2 = zfbVar2.t0;
                        if (gecVar2.a()) {
                            if (g18Var3 != null && (g18Var3.getCurrentBrush() instanceof g11)) {
                                g18Var3.b();
                                zfbVar2.a1.setSelectedIndex(1);
                                zfbVar2.s((h11) h11.a.get(0));
                            }
                            if (g18Var3 != null) {
                                g18Var3.a();
                            }
                            gecVar2.c.clear();
                            gecVar2.b.clear();
                            gl.d3(new hxb(gecVar2, (byte) 14));
                            zfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        o54 o54Var = zfbVar2.z0;
                        if (o54Var instanceof xqb) {
                            gl.u1(((xqb) o54Var).getFocusedView());
                        }
                        if (zfbVar2.k2) {
                            zfbVar2.s0(false);
                        }
                        zfbVar2.B0(zfbVar2.z0);
                        zfbVar2.C0(null, true);
                        break;
                    default:
                        zfbVar2.C0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = zo8.l(frameLayout, textView2, vxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.f1 = l;
        l.setBackground(etb.f0(822083583, 7, -1));
        l.setText(ue6.M0(2131752058, null));
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setTextSize(1, 16.0f);
        final byte b3 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: m08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                zfb zfbVar2 = zfbVar;
                switch (b22) {
                    case 0:
                        if (!zfbVar2.r1) {
                            if (!zfbVar2.k2) {
                                if (!zfbVar2.A0) {
                                    Runnable runnable = zfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    zfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                zfbVar2.s0(true);
                                break;
                            }
                        } else {
                            zfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        g18 g18Var2 = zfbVar2.E0;
                        if (g18Var2 != null && (g18Var2.getCurrentBrush() instanceof g11)) {
                            g18Var2.b();
                            zfbVar2.a1.setSelectedIndex(1);
                            zfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            zfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        g18 g18Var3 = zfbVar2.E0;
                        gec gecVar2 = zfbVar2.t0;
                        if (gecVar2.a()) {
                            if (g18Var3 != null && (g18Var3.getCurrentBrush() instanceof g11)) {
                                g18Var3.b();
                                zfbVar2.a1.setSelectedIndex(1);
                                zfbVar2.s((h11) h11.a.get(0));
                            }
                            if (g18Var3 != null) {
                                g18Var3.a();
                            }
                            gecVar2.c.clear();
                            gecVar2.b.clear();
                            gl.d3(new hxb(gecVar2, (byte) 14));
                            zfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        o54 o54Var = zfbVar2.z0;
                        if (o54Var instanceof xqb) {
                            gl.u1(((xqb) o54Var).getFocusedView());
                        }
                        if (zfbVar2.k2) {
                            zfbVar2.s0(false);
                        }
                        zfbVar2.B0(zfbVar2.z0);
                        zfbVar2.C0(null, true);
                        break;
                    default:
                        zfbVar2.C0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = zo8.l(frameLayout, l, vxe.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.g1 = l2;
        l2.setBackground(etb.f0(822083583, 7, -1));
        l2.setText(ue6.M0(2131751311, null));
        l2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(gl.o());
        l2.setTextSize(1, 16.0f);
        final byte b4 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: m08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                zfb zfbVar2 = zfbVar;
                switch (b22) {
                    case 0:
                        if (!zfbVar2.r1) {
                            if (!zfbVar2.k2) {
                                if (!zfbVar2.A0) {
                                    Runnable runnable = zfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    zfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                zfbVar2.s0(true);
                                break;
                            }
                        } else {
                            zfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        g18 g18Var2 = zfbVar2.E0;
                        if (g18Var2 != null && (g18Var2.getCurrentBrush() instanceof g11)) {
                            g18Var2.b();
                            zfbVar2.a1.setSelectedIndex(1);
                            zfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            zfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        g18 g18Var3 = zfbVar2.E0;
                        gec gecVar2 = zfbVar2.t0;
                        if (gecVar2.a()) {
                            if (g18Var3 != null && (g18Var3.getCurrentBrush() instanceof g11)) {
                                g18Var3.b();
                                zfbVar2.a1.setSelectedIndex(1);
                                zfbVar2.s((h11) h11.a.get(0));
                            }
                            if (g18Var3 != null) {
                                g18Var3.a();
                            }
                            gecVar2.c.clear();
                            gecVar2.b.clear();
                            gl.d3(new hxb(gecVar2, (byte) 14));
                            zfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        o54 o54Var = zfbVar2.z0;
                        if (o54Var instanceof xqb) {
                            gl.u1(((xqb) o54Var).getFocusedView());
                        }
                        if (zfbVar2.k2) {
                            zfbVar2.s0(false);
                        }
                        zfbVar2.B0(zfbVar2.z0);
                        zfbVar2.C0(null, true);
                        break;
                    default:
                        zfbVar2.C0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, vxe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        i18 i18Var = new i18(zfbVar, context, e);
        this.J0 = i18Var;
        i18Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), 0);
        i18Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(i18Var, vxe.e(-1, or7.o1, 80));
        yz7 yz7Var = new yz7(context, (ddbVar == null || ddbVar.v() || ddbVar.u || em0Var == null) ? false : true);
        this.a1 = yz7Var;
        yz7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        yz7Var.setDelegate(this);
        yz7Var.setSelectedIndex(1);
        i18Var.addView(yz7Var, vxe.c(48.0f, -1));
        vz7 vz7Var = new vz7(context);
        this.b1 = vz7Var;
        vz7Var.setPadding(gl.M(16.0f), 0, gl.M(8.0f), 0);
        vz7Var.setVisibility(8);
        vz7Var.setDelegate(this);
        final byte b5 = 1;
        post(new Runnable() { // from class: n08
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i6 = i;
                zfb zfbVar2 = zfbVar;
                switch (b6) {
                    case 0:
                        llb llbVar2 = zfbVar2.q1;
                        zfbVar2.E0(llbVar2);
                        kb8.e(i6).j(llbVar2.c);
                        break;
                    default:
                        zfbVar2.b1.setTypeface(kb8.e(i6).j);
                        break;
                }
            }
        });
        vz7Var.setAlignment(kb8.e(i).g);
        i18Var.addView(vz7Var, vxe.c(48.0f, -1));
        v08 v08Var = new v08(zfbVar, context, (byte) 0);
        this.K0 = v08Var;
        addView(v08Var, vxe.c(-1.0f, -1));
        g08 g08Var = new g08(context);
        this.c1 = g08Var;
        g08Var.setVisibility(8);
        g08Var.setOnItemClickListener(new aj4(zfbVar, (byte) 15));
        vz7Var.setTypefaceListView(g08Var);
        v08Var.addView(g08Var, vxe.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(etb.v0(etb.G8, un5Var));
        w08 w08Var = new w08(zfbVar, context);
        this.m1 = w08Var;
        w08Var.setVisibility(8);
        w08Var.setColorPalette(kb8.e(i));
        w08Var.setColorListener(new fw(zfbVar, (byte) 11));
        i18Var.addView(w08Var, vxe.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        lz7 lz7Var = new lz7(context);
        this.q0 = lz7Var;
        lz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        lz7Var.setBackground(etb.f0(1090519039, 1, -1));
        i18Var.addView(lz7Var, vxe.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b6 = 0;
        lz7Var.setOnClickListener(new View.OnClickListener() { // from class: m08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b6;
                zfb zfbVar2 = zfbVar;
                switch (b22) {
                    case 0:
                        if (!zfbVar2.r1) {
                            if (!zfbVar2.k2) {
                                if (!zfbVar2.A0) {
                                    Runnable runnable = zfbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    zfbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                zfbVar2.s0(true);
                                break;
                            }
                        } else {
                            zfbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        g18 g18Var2 = zfbVar2.E0;
                        if (g18Var2 != null && (g18Var2.getCurrentBrush() instanceof g11)) {
                            g18Var2.b();
                            zfbVar2.a1.setSelectedIndex(1);
                            zfbVar2.s((h11) h11.a.get(0));
                            break;
                        } else {
                            zfbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        g18 g18Var3 = zfbVar2.E0;
                        gec gecVar2 = zfbVar2.t0;
                        if (gecVar2.a()) {
                            if (g18Var3 != null && (g18Var3.getCurrentBrush() instanceof g11)) {
                                g18Var3.b();
                                zfbVar2.a1.setSelectedIndex(1);
                                zfbVar2.s((h11) h11.a.get(0));
                            }
                            if (g18Var3 != null) {
                                g18Var3.a();
                            }
                            gecVar2.c.clear();
                            gecVar2.b.clear();
                            gl.d3(new hxb(gecVar2, (byte) 14));
                            zfbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        o54 o54Var = zfbVar2.z0;
                        if (o54Var instanceof xqb) {
                            gl.u1(((xqb) o54Var).getFocusedView());
                        }
                        if (zfbVar2.k2) {
                            zfbVar2.s0(false);
                        }
                        zfbVar2.B0(zfbVar2.z0);
                        zfbVar2.C0(null, true);
                        break;
                    default:
                        zfbVar2.C0(null, true);
                        break;
                }
            }
        });
        qz7 qz7Var = new qz7(context);
        this.r0 = qz7Var;
        qz7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        qz7Var.setBackground(etb.f0(1090519039, 1, -1));
        qz7Var.setOnClickListener(new zy4(zfbVar, context, e, (byte) 12));
        i18Var.addView(qz7Var, vxe.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        p18 p18Var = new p18(context);
        this.T0 = p18Var;
        p18Var.setColorSwatch(llbVar);
        p18Var.setRenderView(g18Var);
        p18Var.setValueOverride(li4Var);
        llbVar.c = li4Var.get();
        final byte b7 = 0;
        p18Var.setOnUpdate(new Runnable() { // from class: n08
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i6 = i;
                zfb zfbVar2 = zfbVar;
                switch (b62) {
                    case 0:
                        llb llbVar2 = zfbVar2.q1;
                        zfbVar2.E0(llbVar2);
                        kb8.e(i6).j(llbVar2.c);
                        break;
                    default:
                        zfbVar2.b1.setTypeface(kb8.e(i6).j);
                        break;
                }
            }
        });
        addView(p18Var, vxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L0 = frameLayout2;
        addView(frameLayout2, vxe.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(2.0f));
        D0(llbVar, null, false);
        s((h11) h11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = gl.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), gl.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.E1 = new x08(zfbVar, ugbVar, new z55(zfbVar, ugbVar, (byte) 16));
        iy3.y1 = i5;
    }

    public static void F0(xqb xqbVar, int i) {
        xqbVar.setAlign(i);
        int i2 = 2;
        xqbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = ue6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        xqbVar.getEditText().setTextAlignment(i2);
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

    private qra getPaintingSize() {
        qra qraVar = this.x0;
        if (qraVar != null) {
            return qraVar;
        }
        qra qraVar2 = new qra(1080.0f, 1920.0f);
        this.x0 = qraVar2;
        return qraVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            h18 h18Var = this.H0;
            if (i >= h18Var.getChildCount()) {
                return;
            }
            View childAt = h18Var.getChildAt(i);
            if (childAt instanceof x8b) {
                ImageReceiver imageReceiver = ((x8b) childAt).z0;
                t69 y = imageReceiver.y();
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
        llb llbVar = this.q1;
        int i2 = llbVar.a;
        llbVar.a = i;
        D0(llbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bn(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.B0 = i;
        o54 o54Var = this.z0;
        if (o54Var instanceof xqb) {
            ((xqb) o54Var).setType(i);
        }
        kb8 e = kb8.e(this.v1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.b1.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(o54 o54Var) {
        boolean z = o54Var instanceof yc1;
        p18 p18Var = this.T0;
        if (z) {
            p18Var.b(0.3f, 1.1f);
        } else {
            p18Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.M0 = f7Var;
        final byte b = 0;
        f7Var.setClipToPadding(false);
        this.M0.setOrientation(0);
        this.J0.addView(this.M0, vxe.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.X0 = textView;
        textView.setText(ue6.M0(2131746991, null).toUpperCase());
        TextView textView2 = this.X0;
        int i = etb.i6;
        un5 un5Var = this.w1;
        cub.R(textView2, etb.f0(etb.v0(i, un5Var), 7, -1), null, cub.M(i), un5Var);
        this.X0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.X0.setTextColor(-1);
        final byte b2 = 1;
        this.X0.setTextSize(1, 14.0f);
        this.X0.setGravity(1);
        this.X0.setTypeface(gl.o());
        this.X0.setSingleLine();
        final byte b3 = 2;
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: i08
            public final /* synthetic */ m18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                m18 m18Var = this.b;
                switch (b4) {
                    case 0:
                        m18Var.z0();
                        break;
                    case 1:
                        m18Var.Q0(2);
                        if (!(m18Var.z0 instanceof xqb)) {
                            m18Var.f2 = true;
                            m18Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!m18Var.A0) {
                            m18Var.Q0(0);
                            break;
                        } else {
                            m18Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.addView(this.X0, vxe.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.Y0 = textView3;
        textView3.setText(ue6.M0(2131746990, null).toUpperCase());
        cub.R(this.Y0, etb.f0(etb.v0(i, un5Var), 7, -1), null, cub.M(i), un5Var);
        this.Y0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.Y0.setOnClickListener(new View.OnClickListener(this) { // from class: i08
            public final /* synthetic */ m18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                m18 m18Var = this.b;
                switch (b4) {
                    case 0:
                        m18Var.z0();
                        break;
                    case 1:
                        m18Var.Q0(2);
                        if (!(m18Var.z0 instanceof xqb)) {
                            m18Var.f2 = true;
                            m18Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!m18Var.A0) {
                            m18Var.Q0(0);
                            break;
                        } else {
                            m18Var.C0(null, true);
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
        this.M0.addView(this.Y0, vxe.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.Z0 = textView4;
        textView4.setText(ue6.M0(2131746989, null).toUpperCase());
        cub.R(this.Z0, etb.f0(etb.v0(i, un5Var), 7, -1), null, cub.M(i), un5Var);
        this.Z0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.Z0.setTextColor(-1);
        this.Z0.setTextSize(1, 14.0f);
        this.Z0.setGravity(1);
        this.Z0.setTypeface(gl.o());
        this.Z0.setAlpha(0.6f);
        this.Z0.setSingleLine();
        this.Z0.setOnClickListener(new View.OnClickListener(this) { // from class: i08
            public final /* synthetic */ m18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                m18 m18Var = this.b;
                switch (b4) {
                    case 0:
                        m18Var.z0();
                        break;
                    case 1:
                        m18Var.Q0(2);
                        if (!(m18Var.z0 instanceof xqb)) {
                            m18Var.f2 = true;
                            m18Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!m18Var.A0) {
                            m18Var.Q0(0);
                            break;
                        } else {
                            m18Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.addView(this.Z0, vxe.l(1.0f, 0, -2));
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

    @Override // m54
    public final void A(o54 o54Var) {
        N0(false);
        L0(o54Var);
    }

    public final void A0(o54 o54Var) {
        this.t0.b(o54Var.getUUID(), new o08(this, o54Var, (byte) 0));
    }

    public final void B0(o54 o54Var) {
        o54 o54Var2 = this.z0;
        if (o54Var == o54Var2 && o54Var2 != null) {
            o54Var2.l(o54Var2.o0, false);
            C0(null, true);
            if (o54Var instanceof xqb) {
                ValueAnimator valueAnimator = this.R0;
                if (valueAnimator != null && this.P0 != 0) {
                    valueAnimator.cancel();
                }
                Q0(0);
            }
        }
        this.H0.removeView(o54Var);
        c0();
        if (o54Var != null) {
            UUID uuid = o54Var.getUUID();
            gec gecVar = this.t0;
            gecVar.b.remove(uuid);
            gecVar.c.remove(uuid);
            gl.d3(new hxb(gecVar, (byte) 14));
        }
        p18 p18Var = this.T0;
        li4 li4Var = this.U0;
        p18Var.setValueOverride(li4Var);
        p18Var.setShowPreview(true);
        float f = li4Var.get();
        llb llbVar = this.q1;
        llbVar.c = f;
        D0(llbVar, null, false);
        if (this.h2 || !(o54Var instanceof ju9)) {
            return;
        }
        vgb vgbVar = ((zfb) this).u2;
        kgb kgbVar = vgbVar.Y0;
        if (kgbVar != null) {
            kgbVar.s(null, null, true);
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            zfbVar.n0();
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null) {
            lgbVar.setHasRoundVideo(false);
        }
        ddb ddbVar = vgbVar.L1;
        if (ddbVar != null) {
            File file = ddbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ddbVar = vgbVar.L1;
                ddbVar.o0 = null;
            }
            if (ddbVar.p0 != null) {
                try {
                    new File(vgbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                vgbVar.L1.p0 = null;
            }
        }
    }

    public final boolean C0(o54 o54Var, boolean z) {
        boolean z2;
        pxb pxbVar;
        pxb pxbVar2;
        a99 a99Var;
        int i;
        boolean z3 = o54Var instanceof xqb;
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
            xqb xqbVar = (xqb) o54Var;
            int gravity = xqbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            vz7 vz7Var = this.b1;
            vz7Var.setAlignment(i2);
            e08 typeface = xqbVar.getTypeface();
            if (typeface != null) {
                vz7Var.setTypeface(typeface.a);
            }
            vz7Var.e(xqbVar.getType(), true);
            this.K0.invalidate();
        }
        o54 o54Var2 = this.z0;
        if (o54Var2 == null) {
            z2 = false;
        } else {
            if (o54Var2 == o54Var) {
                if (!o54Var.f0) {
                    if (o54Var instanceof zg6) {
                        zg6 zg6Var = (zg6) o54Var;
                        zg6Var.setType((zg6Var.getType() + 1) % zg6Var.getTypesCount());
                        return true;
                    }
                    if (o54Var instanceof n2d) {
                        n2d n2dVar = (n2d) o54Var;
                        n2dVar.setType((n2dVar.getType() + 1) % n2dVar.getTypesCount());
                        return true;
                    }
                    if (o54Var instanceof w96) {
                        w96 w96Var = (w96) o54Var;
                        l96 l96Var = w96Var.s0;
                        if (l96Var.e()) {
                            l96Var.setPreviewType(l96Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        w96Var.setType(w96Var.getNextType());
                        return true;
                    }
                    if (!this.A0) {
                        if (o54Var instanceof xqb) {
                            this.C0 = true;
                            o0();
                            return true;
                        }
                        if (!(o54Var instanceof k89)) {
                            L0(o54Var2);
                            return true;
                        }
                        k89 k89Var = (k89) o54Var;
                        if (this.S1 && this.Q1 == o54Var) {
                            k89Var.q(true);
                            return true;
                        }
                        k89 k89Var2 = this.Q1;
                        if (k89Var2 != null && k89Var2 != k89Var && (a99Var = this.P1) != null) {
                            a99Var.animate().alpha(0.0f).setListener(new y08(a99Var, r2));
                            this.P1 = null;
                            this.S1 = false;
                            this.R1 = 0.0f;
                        }
                        if (this.P1 == null) {
                            a99 a99Var2 = new a99(2, this.v1, new bv0(new d73(), b), getContext(), LaunchActivity.Q());
                            this.P1 = a99Var2;
                            im0 im0Var = new im0(this.U1, a99Var2, 0, false);
                            this.P1.setPadding(0, gl.M(22.0f), 0, gl.M(22.0f));
                            this.C1.addView(this.P1, vxe.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(yn2.o(-16777216, or7.E1));
                            this.P1.setDelegate(new z08(this, im0Var, paint));
                            this.P1.m(null, null, true);
                        }
                        this.P1.setFragment(LaunchActivity.Q());
                        this.Q1 = k89Var;
                        N0(true);
                        return true;
                    }
                    if (o54Var2 instanceof xqb) {
                        gl.F3(((xqb) o54Var2).getFocusedView());
                        s0(false);
                    }
                }
                return true;
            }
            o54Var2.l(o54Var2.o0, false);
            o54 o54Var3 = this.z0;
            if (o54Var3 instanceof xqb) {
                ((xqb) o54Var3).r();
                if (!z3) {
                    this.A0 = false;
                    gl.u1(((xqb) this.z0).getFocusedView());
                    s0(false);
                }
            } else if ((o54Var3 instanceof ju9) && (pxbVar2 = ((zfb) this).u2.a1) != null) {
                pxbVar2.l(false);
            }
            z2 = true;
        }
        o54 o54Var4 = this.z0;
        this.z0 = o54Var;
        if ((o54Var4 instanceof xqb) && TextUtils.isEmpty(((xqb) o54Var4).getText()) && !(o54Var4 instanceof yc1)) {
            B0(o54Var4);
        }
        o54 o54Var5 = this.z0;
        if (o54Var4 != o54Var5 && (o54Var5 instanceof ju9) && (pxbVar = ((zfb) this).u2.a1) != null) {
            pxbVar.l(true);
        }
        o54 o54Var6 = this.z0;
        li4 li4Var = this.U0;
        llb llbVar = this.q1;
        p18 p18Var = this.T0;
        if (o54Var6 != null) {
            v08 v08Var = this.G0;
            o54Var6.o0 = v08Var;
            o54Var6.l(v08Var, true);
            o54 o54Var7 = this.z0;
            if (o54Var7 instanceof xqb) {
                xqb xqbVar2 = (xqb) o54Var7;
                xqbVar2.getSwatch().c = llbVar.c;
                xqbVar2.B0 = false;
                E0(xqbVar2.getSwatch());
                float f = (int) (this.x0.a / 9.0f);
                setTextWeightRange(xqbVar2);
                p18Var.setValueOverride(new l16(xqbVar2, f, z4 ? (byte) 1 : (byte) 0));
                p18Var.setShowPreview(false);
            } else {
                p18Var.setValueOverride(li4Var);
                p18Var.setShowPreview(true);
                llbVar.c = li4Var.get();
                D0(llbVar, null, false);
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
            p18Var.setValueOverride(li4Var);
            p18Var.setShowPreview(true);
            llbVar.c = li4Var.get();
            D0(llbVar, null, false);
            z4 = z2;
        }
        T0();
        return z4;
    }

    @Override // tz7
    public final void D() {
        O0(true);
    }

    public final void D0(llb llbVar, Integer num, boolean z) {
        llb llbVar2 = this.q1;
        if (llbVar2 != llbVar) {
            llbVar2.a = llbVar.a;
            llbVar2.b = llbVar.b;
            llbVar2.c = llbVar.c;
            int i = this.v1;
            kb8.e(i).h(llbVar.a, true);
            kb8.e(i).j(llbVar.c);
        }
        int i2 = llbVar.a;
        g18 g18Var = this.E0;
        g18Var.setColor(i2);
        g18Var.setBrushSize(llbVar.c);
        int i3 = llbVar2.a;
        if (num == null || num.intValue() == i3) {
            i18 i18Var = this.J0;
            if (i18Var != null) {
                i18Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new m44(this, num, i3, (byte) 2));
            duration.start();
        }
        o54 o54Var = this.z0;
        if (o54Var instanceof xqb) {
            if (this.Z1) {
                return;
            }
            ((xqb) o54Var).setSwatch(new llb(llbVar.b, llbVar.c, llbVar.a));
            return;
        }
        if (z) {
            if (o54Var instanceof zg6) {
                ((zg6) o54Var).setColor(llbVar.a);
                ((zg6) this.z0).setType(3);
            } else if (o54Var instanceof n2d) {
                ((n2d) o54Var).setColor(llbVar.a);
                ((n2d) this.z0).setType(3);
            } else if (o54Var instanceof w96) {
                ((w96) o54Var).setColor(llbVar.a);
                ((w96) this.z0).setType(0);
            }
        }
    }

    public final void E0(llb llbVar) {
        D0(llbVar, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, h18] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void G0() {
        int i;
        tjc tjcVar;
        float f;
        o54 o54Var;
        o54 o54Var2;
        vw3[] vw3VarArr;
        o54 o54Var3;
        ArrayList arrayList = this.G1;
        if (arrayList == null) {
            return;
        }
        ddb ddbVar = this.F1;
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
            tjc tjcVar2 = (tjc) arrayList.get(i2);
            byte b = tjcVar2.a;
            if (b == 11) {
                if (yc1Var != null) {
                    yc1Var.u(tjcVar2.V, tjcVar2.W, tjcVar2.j, tjcVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    yc1 e0 = e0();
                    e0.setType(tjcVar2.b);
                    e0.setTypeface(tjcVar2.n);
                    e0.setBaseFontSize(tjcVar2.m);
                    F0(e0, tjcVar2.p);
                    llb swatch = e0.getSwatch();
                    swatch.a = tjcVar2.l;
                    e0.setSwatch(swatch);
                    e0.u(tjcVar2.V, tjcVar2.W, tjcVar2.j, tjcVar2.X);
                    f = 1.0f;
                    i = i2;
                    yc1Var = e0;
                    o54Var3 = e0;
                    tjcVar = tjcVar2;
                    o54Var = o54Var3;
                }
            } else if (b == 0) {
                e18 k0 = k0(tjcVar2.C, tjcVar2.B);
                if ((tjcVar2.b & 2) != 0) {
                    k0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = k0.getLayoutParams();
                layoutParams.width = tjcVar2.q;
                layoutParams.height = tjcVar2.r;
                f = 1.0f;
                i = i2;
                o54Var3 = k0;
                tjcVar = tjcVar2;
                o54Var = o54Var3;
            } else {
                if (b == 1) {
                    xqb l0 = l0(z);
                    l0.setType(tjcVar2.b);
                    l0.setTypeface(tjcVar2.n);
                    l0.setBaseFontSize(tjcVar2.m);
                    SpannableString spannableString = new SpannableString(tjcVar2.j);
                    ArrayList arrayList2 = tjcVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        sjc sjcVar = (sjc) r3.get(r6);
                        Object obj = r3;
                        gm gmVar = new gm(sjcVar.document_id, 1.0f, l0.getFontMetricsInt());
                        int i3 = sjcVar.offset;
                        spannableString.setSpan(gmVar, i3, sjcVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = yw3.m(spannableString, l0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (vw3VarArr = (vw3[]) ((Spanned) m).getSpans(0, m.length(), vw3.class)) != null) {
                        for (vw3 vw3Var : vw3VarArr) {
                            vw3Var.b = 0.85f;
                        }
                    }
                    l0.setText(m);
                    F0(l0, tjcVar2.p);
                    llb swatch2 = l0.getSwatch();
                    swatch2.a = tjcVar2.l;
                    l0.setSwatch(swatch2);
                    o54Var2 = l0;
                } else {
                    i = i2;
                    if (b == 2) {
                        ge8 h0 = h0(tjcVar2.j, false);
                        h0.J0 = tjcVar2.u;
                        h0.D0 = false;
                        if ((tjcVar2.b & 2) != 0) {
                            h0.r(false);
                        }
                        if ((tjcVar2.b & 16) != 0) {
                            h0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = h0.getLayoutParams();
                        layoutParams2.width = tjcVar2.q;
                        layoutParams2.height = tjcVar2.r;
                        o54Var2 = h0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = ddbVar.v;
                        boolean z2 = ddbVar.K;
                        this.f2 = true;
                        f = 1.0f;
                        tjcVar = tjcVar2;
                        o54 d18Var = new d18(this, getContext(), b0(), arrayList3, this.U1, z2, this.V1);
                        d18Var.setDelegate(this);
                        r15.addView(d18Var);
                        c0();
                        if (tjcVar.q > 0 && tjcVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = d18Var.getLayoutParams();
                            layoutParams3.width = tjcVar.q;
                            layoutParams3.height = tjcVar.r;
                        }
                        o54Var = d18Var;
                    } else {
                        tjcVar = tjcVar2;
                        f = 1.0f;
                        if (b == 3) {
                            zg6 g0 = g0(tjcVar.O, tjcVar.N);
                            int i4 = tjcVar.l;
                            if (i4 != 0) {
                                g0.setColor(i4);
                            }
                            g0.setType(tjcVar.b);
                            o54Var = g0;
                        } else {
                            if (b == 8) {
                                k2d k2dVar = tjcVar.P;
                                if (k2dVar != null) {
                                    n2d m0 = m0(k2dVar);
                                    int i5 = tjcVar.l;
                                    if (i5 != 0) {
                                        m0.setColor(i5);
                                    }
                                    m0.setType(tjcVar.b);
                                    o54Var = m0;
                                }
                            } else if (b == 7) {
                                w96 f0 = f0(tjcVar.a0);
                                l96 l96Var = f0.s0;
                                int i6 = tjcVar.l;
                                if (i6 != 0) {
                                    f0.setColor(i6);
                                }
                                boolean e = l96Var.e();
                                int i7 = l96Var.h;
                                int i8 = l96Var.f;
                                if (e) {
                                    l96Var.setPreviewType(tjcVar.b);
                                }
                                byte b2 = tjcVar.b;
                                if (b2 == -1) {
                                    f0.setType(3);
                                    l96Var.d();
                                    tjcVar.q = ((int) Math.ceil(l96Var.b0)) + i8 + i8;
                                    tjcVar.r = ((int) Math.ceil(l96Var.c0)) + i7 + i7;
                                    PointF position = f0.getPosition();
                                    position.y = (this.I1 * 0.3f) + position.y;
                                    f0.setPosition(position);
                                } else {
                                    f0.setType(b2);
                                    o54Var = f0;
                                }
                            } else if (b == 4) {
                                k89 i0 = i0(false);
                                i0.s(o99.d(tjcVar.N.reaction), false);
                                if (tjcVar.N.flipped) {
                                    i0.r(false);
                                }
                                o54Var = i0;
                                if (tjcVar.N.dark) {
                                    i0.q(false);
                                    o54Var = i0;
                                }
                            } else if (b == 5 && ddbVar.o0 != null) {
                                ju9 j0 = j0(ddbVar.p0, false);
                                vgb vgbVar = ((zfb) this).u2;
                                kgb kgbVar = vgbVar.Y0;
                                if (kgbVar != null) {
                                    kgbVar.x = j0;
                                    rkc rkcVar = kgbVar.y;
                                    if (rkcVar != null) {
                                        rkcVar.z0(j0.w0);
                                    }
                                }
                                lgb lgbVar = vgbVar.d1;
                                if (lgbVar != null) {
                                    lgbVar.setHasRoundVideo(true);
                                }
                                o54Var = j0;
                                if ((tjcVar.b & 2) != 0) {
                                    boolean z3 = !j0.t0;
                                    j0.t0 = z3;
                                    j0.u0.f(z3, true);
                                    j0.invalidate();
                                    o54Var = j0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                tjcVar = tjcVar2;
                f = 1.0f;
                o54Var = o54Var2;
            }
            o54Var.setX((tjcVar.c * this.H1) - (((f - tjcVar.v) * tjcVar.q) / 2.0f));
            o54Var.setY((tjcVar.d * this.I1) - (((f - tjcVar.v) * tjcVar.r) / 2.0f));
            o54Var.setPosition(new PointF((tjcVar.q / 2.0f) + o54Var.getX(), (tjcVar.r / 2.0f) + o54Var.getY()));
            o54Var.setScale(tjcVar.v);
            o54Var.setRotation((float) (((-tjcVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void H0(final boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            uua uuaVar = this.s1;
            if (uuaVar != null) {
                uuaVar.d();
            }
            uua uuaVar2 = new uua(new vm4(z ? 0.0f : 1000.0f));
            this.s1 = uuaVar2;
            vua vuaVar = new vua();
            vuaVar.i = z ? 1000.0f : 0.0f;
            vuaVar.b(1250.0f);
            vuaVar.a(1.0f);
            uuaVar2.m = vuaVar;
            byte b = 0;
            final boolean[] zArr = {this.E1.c() || this.n2 > 0};
            final float translationY = this.J0.getTranslationY();
            final float alpha = this.r0.getAlpha();
            final ViewGroup barView = getBarView();
            this.s1.b(new yt3() { // from class: j08
                @Override // yt3
                public final void a(uua uuaVar3, float f, float f2) {
                    float f3;
                    m18 m18Var = m18.this;
                    i18 i18Var = m18Var.J0;
                    float f4 = f / 1000.0f;
                    m18Var.t1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(m18Var.t1, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(m18Var.t1, 0.25f) / 0.25f));
                    w08 w08Var = m18Var.m1;
                    float f6 = m18Var.t1;
                    boolean z2 = z;
                    w08Var.H1(z2, f6);
                    qz7 qz7Var = m18Var.r0;
                    qz7Var.setProgress(m18Var.t1);
                    lz7 lz7Var = m18Var.q0;
                    lz7Var.setProgress(m18Var.t1);
                    m18Var.M0.setTranslationY(gl.M(32.0f) * m18Var.t1);
                    AnimatorSet animatorSet = m18Var.D1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = m18Var.t1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        qz7Var.setAlpha(gl.S1(f8, f3, f7));
                        lz7Var.setAlpha(gl.S1(f8, z2 ? 1.0f : 0.0f, f7));
                        i18Var.setTranslationY(translationY - ((gl.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    i18Var.invalidate();
                    if (viewGroup == m18Var.b1) {
                        m18Var.K0.invalidate();
                    }
                }
            });
            this.s1.a(new k08(this, z, b));
            this.s1.h();
            if (z) {
                w08 w08Var = this.m1;
                w08Var.setVisibility(0);
                w08Var.setSelectedColorIndex(kb8.e(this.v1).d());
            }
        }
    }

    public final void I0(int i) {
        vz7 vz7Var = this.b1;
        x08 x08Var = this.E1;
        byte b = 1;
        if (i == 1) {
            w34 w34Var = this.j2;
            boolean z = w34Var != null && w34Var.getVisibility() == 0;
            w34 w34Var2 = this.j2;
            ugb ugbVar = this.C1;
            if (w34Var2 != null && w34Var2.d1 != dgc.t0) {
                ugbVar.removeView(w34Var2);
                w34Var2 = null;
                this.j2 = null;
            }
            if (w34Var2 == null) {
                w34 w34Var3 = new w34(null, true, false, false, getContext(), false, null, null, true, this.w1, false, false);
                this.j2 = w34Var3;
                w34Var3.x2 = false;
                w34Var3.V0 = true;
                w34Var3.setVisibility(8);
                if (gl.P1()) {
                    this.j2.setForseMultiwindowLayout(true);
                }
                this.j2.setDelegate(new f18(this));
                ugbVar.addView(this.j2);
            }
            this.j2.setVisibility(0);
            this.k2 = true;
            w34 w34Var4 = this.j2;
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
            int paddingUnderContainer = ugbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            w34Var4.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1()) {
                o54 o54Var = this.z0;
                if (o54Var instanceof xqb) {
                    gl.u1(((xqb) o54Var).getEditText());
                }
            }
            this.n2 = paddingUnderContainer;
            x08Var.a();
            requestLayout();
            wz1 emojiButton = vz7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(uz1.d, true);
            }
            if (!z) {
                if (this.l2) {
                    this.o2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n2, 0.0f);
                    ofFloat.addUpdateListener(new h08(this, b));
                    ofFloat.addListener(new a18(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(gb.w);
                    ofFloat.start();
                }
            }
        } else {
            wz1 emojiButton2 = vz7Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(uz1.e, true);
            }
            w34 w34Var5 = this.j2;
            if (w34Var5 != null) {
                this.k2 = false;
                if (gl.D || gl.E) {
                    w34Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n2 = 0;
                x08Var.a();
            }
            requestLayout();
        }
        R0();
    }

    public final void J0(w96 w96Var) {
        tdb tdbVar = new tdb(getContext(), this.w1, this.W1, new z55(this, w96Var, (byte) 18));
        if (w96Var != null) {
            k96 k96Var = w96Var.w0;
            tdbVar.T1 = true;
            hv3 hv3Var = tdbVar.Q1;
            hv3 hv3Var2 = tdbVar.P1;
            if (k96Var != null) {
                tdbVar.X1 = k96Var.d;
                tdbVar.Y1 = false;
                hv3Var2.setText(k96Var.c);
                hv3Var.setText(k96Var.b);
                tdbVar.d2 = !TextUtils.isEmpty(k96Var.b);
                tdbVar.e2 = k96Var.f;
                tdbVar.f2 = k96Var.e;
            } else {
                hv3Var2.setText("");
                hv3Var.setText("");
                tdbVar.e2 = true;
                tdbVar.f2 = false;
            }
            String M0 = ue6.M0(2131744282, null);
            o51 o51Var = tdbVar.S1;
            o51Var.i(M0, false, true);
            o84 o84Var = tdbVar.O1;
            if (o84Var != null) {
                o84Var.O(false);
            }
            o51Var.setEnabled(tdbVar.V0(hv3Var2.getText().toString()));
            tdbVar.T1 = false;
        }
        tdbVar.setOnDismissListener(new u08(this, (byte) 1));
        tdbVar.show();
        y0(true);
    }

    public final void K0(zg6 zg6Var, ohc ohcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        j22 j22Var = new j22(getContext(), new c18(this, ohcVar), false, true, false, this.w1);
        j22Var.d3 = new kpf((byte) 22);
        d12 d12Var = j22Var.B2;
        if (zg6Var != null && (messageMedia = zg6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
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
        j22Var.setOnDismissListener(new u08(this, (byte) 0));
        j22Var.v0();
        j22Var.show();
    }

    public final void L0(o54 o54Var) {
        byte b = 1;
        if (o54Var instanceof j77) {
            m8 m8Var = this.x1;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            this.x1.d(true);
            return;
        }
        int[] iArr = this.i2;
        o54Var.getLocationInWindow(iArr);
        float scaleX = o54Var.getScaleX() * o54Var.getWidth();
        h18 h18Var = this.H0;
        float scaleX2 = h18Var.getScaleX() * scaleX;
        float scaleY = h18Var.getScaleY() * o54Var.getScaleY() * o54Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        M0(new o08(this, o54Var, b), this, 51, i, i2 - gl.M(32.0f), true);
    }

    @Override // vra
    public final void M(int i, boolean z) {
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
        x08 x08Var = this.E1;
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
                x08Var.a();
                requestLayout();
            }
        }
        if (this.r2 == i && this.s2 == z) {
            return;
        }
        this.r2 = i;
        this.s2 = z;
        boolean z5 = this.l2;
        o54 o54Var = this.z0;
        if (o54Var instanceof xqb) {
            z2 = ((xqb) o54Var).getEditText().isFocused() && x08Var.c();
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
            x08Var.a();
            requestLayout();
        }
        T0();
        if (z5 && !this.l2 && this.n2 > 0 && this.o2) {
            this.o2 = false;
        }
        R0();
    }

    public final void M0(Runnable runnable, m18 m18Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.x1;
        if (m8Var != null && m8Var.isShowing()) {
            this.x1.d(true);
            return;
        }
        if (this.y1 == null) {
            this.z1 = new Rect();
            l18 l18Var = new l18(this, getContext());
            this.y1 = l18Var;
            l18Var.setAnimationEnabled(true);
            this.y1.setOnTouchListener(new a7(this, (byte) 12));
            this.y1.setDispatchKeyEventListener(new q08(this));
            this.y1.setShownFromBottom(true);
        }
        l18 l18Var2 = this.y1;
        l18Var2.a0 = z;
        l18Var2.d();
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
        this.x1.showAtLocation(m18Var, i, measuredWidth, measuredHeight);
        m8.i(this.y1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        l18 l18Var3 = this.y1;
        if (z) {
            l18Var3.setBackgroundDrawable(new hm0(new im0(this.U1, l18Var3, 5, false), measuredWidth, measuredHeight, mutate, gl.O(8.3f)));
        } else {
            l18Var3.setBackgroundDrawable(mutate);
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
                    this.P1.animate().alpha(0.0f).setDuration(150L).setListener(new a18(this, b)).start();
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
                ofFloat.addUpdateListener(new h08(this, (byte) 2));
                ofFloat.addListener(new eh4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q53.g);
                ofFloat.start();
            }
        }
    }

    public final void O0(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            uua uuaVar = this.l1;
            if (uuaVar != null) {
                uuaVar.d();
            }
            uua uuaVar2 = new uua(new vm4(z ? 0.0f : 1000.0f));
            this.l1 = uuaVar2;
            vua vuaVar = new vua();
            vuaVar.i = z ? 1000.0f : 0.0f;
            vuaVar.b(1250.0f);
            vuaVar.a(1.0f);
            uuaVar2.m = vuaVar;
            if (z) {
                g08 g08Var = this.c1;
                g08Var.setAlpha(0.0f);
                g08Var.setVisibility(0);
            }
            this.l1.b(new s10(this, (byte) 8));
            this.l1.a(new k08(this, z, (byte) 1));
            this.l1.h();
        }
    }

    public final PointF P0(o54 o54Var) {
        float f;
        float f2;
        jr6 jr6Var = this.v0;
        float f3 = jr6Var != null ? 200.0f / jr6Var.c : 200.0f;
        float f4 = 0.2f;
        if (o54Var != null) {
            PointF position = o54Var.getPosition();
            float min = Math.min(o54Var.getHeight(), o54Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = jr6Var != null ? 100.0f / jr6Var.c : 100.0f;
        PointF b0 = b0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                h18 h18Var = this.H0;
                if (i2 >= h18Var.getChildCount()) {
                    break;
                }
                View childAt = h18Var.getChildAt(i2);
                if (!(childAt instanceof o54) || (childAt instanceof j77)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((o54) childAt).getPosition();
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

    @Override // xra, wra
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
        kb8 e = kb8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = kb8.e(i3).c();
        llb llbVar = this.q1;
        llbVar.a = c;
        this.Z1 = i != 2;
        D0(llbVar, null, false);
        this.Z1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.R0 = duration;
        duration.setInterpolator(q53.f);
        this.R0.addUpdateListener(new mk(this, viewGroup3, viewGroup4, (byte) 3));
        this.R0.addListener(new sq1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.R0.start();
    }

    public final void R0() {
        x08 x08Var = this.E1;
        vz7 vz7Var = this.b1;
        if (vz7Var != null) {
            if (x08Var.c()) {
                vz7Var.a(R.drawable.input_smile);
            } else if (this.k2) {
                vz7Var.a(R.drawable.input_keyboard);
            } else {
                vz7Var.a(R.drawable.msg_add);
            }
        }
        boolean z = x08Var.c() || this.k2;
        boolean z2 = !z;
        gl.P3(1.0f, this.e1, z2, false);
        gl.P3(1.0f, this.d1, z2, false);
        gl.P3(1.0f, this.g1, z, false);
        gl.P3(1.0f, this.f1, z, false);
    }

    public final void S0() {
        o54 o54Var;
        ObjectAnimator objectAnimator = this.Y1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.E0.getParent();
        if (view == null) {
            return;
        }
        x08 x08Var = this.E1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!x08Var.c() || x08Var.d) && this.n2 <= 0) || (o54Var = this.z0) == null) ? 0.0f : view.getScaleY() * (-(o54Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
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
        if (this.z0 instanceof xqb) {
            x08 x08Var = this.E1;
            if ((x08Var.c() || this.n2 > 0) && !x08Var.d) {
                z = true;
                View view = this.N0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new s6d(b, this, z)).start();
            }
        }
        z = false;
        View view2 = this.N0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new s6d(b, this, z)).start();
    }

    @Override // xz7, tz7
    public final void a() {
        H0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new cp7(this, view, (byte) 18)).start();
    }

    @Override // wra, xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G8));
        hashSet.add(Integer.valueOf(etb.h5));
        hashSet.add(Integer.valueOf(etb.j5));
        hashSet.add(Integer.valueOf(etb.r5));
        hashSet.add(Integer.valueOf(etb.zf));
        hashSet.add(Integer.valueOf(etb.Cf));
        hashSet.add(Integer.valueOf(etb.Ff));
        hashSet.add(Integer.valueOf(etb.Jf));
        hashSet.add(Integer.valueOf(etb.Ef));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.Di));
        hashSet.add(Integer.valueOf(etb.wi));
        hashSet.add(Integer.valueOf(etb.vi));
        hashSet.add(Integer.valueOf(etb.xi));
        hashSet.add(Integer.valueOf(etb.yi));
        hashSet.add(Integer.valueOf(etb.Bf));
        hashSet.add(Integer.valueOf(etb.Af));
        hashSet.add(Integer.valueOf(etb.a7));
    }

    @Override // tz7
    public final void b() {
        setTextType((this.B0 + 1) % 4);
    }

    public final PointF b0() {
        h18 h18Var = this.H0;
        int measuredWidth = h18Var.getMeasuredWidth();
        int measuredHeight = h18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.I1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    @Override // tz7
    public final void c(int i) {
        o54 o54Var = this.z0;
        if (o54Var instanceof xqb) {
            F0((xqb) o54Var, i);
            kb8 e = kb8.e(this.v1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0() {
        boolean z = this.M1;
        h18 h18Var = this.H0;
        boolean z2 = true;
        if (!z && !this.O1) {
            int i = 0;
            loop0: while (true) {
                if (i >= h18Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = h18Var.getChildAt(i);
                boolean z3 = childAt instanceof xqb;
                int i2 = this.v1;
                if (z3) {
                    CharSequence text = ((xqb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (gm gmVar : (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) {
                            TLRPC.Document document = gmVar.document;
                            if (document == null) {
                                document = vl.e(i2, gmVar.getDocumentId());
                            }
                            if (document != null) {
                                vl.g(i2).e(document);
                            }
                            ud4.H(i2);
                            if (ddb.u(document, ud4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof x8b) {
                    TLRPC.Document sticker = ((x8b) childAt).getSticker();
                    ud4.H(i2);
                    if (ddb.u(sticker, ud4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof ju9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < h18Var.getChildCount(); i3++) {
            View childAt2 = h18Var.getChildAt(i3);
            if (childAt2 instanceof o54) {
                ((o54) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView d0(int i, String str) {
        TextView textView = new TextView(getContext());
        cub.X(textView, etb.E8, this.w1);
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
        jr6 jr6Var;
        if ((view == this.E0 || view == this.F0 || view == this.H0 || view == this.G0) && (jr6Var = this.v0) != null) {
            canvas.save();
            r1 = this.D0 ? 0 : gl.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = jr6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * jr6Var.e)) / jr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * jr6Var.f)) / jr6Var.c);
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
        qra paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        yc1 yc1Var = new yc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new llb(1.0f, this.q1.c, -1));
        float f = paintingSize.a / 9.0f;
        p08 p08Var = new p08(this, (byte) 2);
        yc1Var.y0 = (int) (0.5f * f);
        yc1Var.z0 = (int) (f * 2.0f);
        yc1Var.A0 = p08Var;
        final byte b = 1;
        yc1Var.B0 = true;
        yc1Var.setStickyX(2);
        yc1Var.setDelegate(this);
        yc1Var.setMaxWidth(this.H1 - gl.M(32.0f));
        yc1Var.setTypeface(kb8.e(this.v1).j);
        yc1Var.setType(3);
        tc1 tc1Var = this.a2;
        if (tc1Var != null) {
            tc1Var.b(yc1Var);
        } else {
            final th4 th4Var = this.c2;
            Objects.requireNonNull(th4Var);
            yc1Var.setPositionProvider(new gp6(th4Var, (byte) 26));
            final byte b2 = 0;
            yc1Var.setOnEditing(new vhc() { // from class: t08
                @Override // vhc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            th4Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            th4Var.H(((Long) obj).longValue());
                            break;
                    }
                }
            });
            yc1Var.setOnSeek(new vhc() { // from class: t08
                @Override // vhc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            th4Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            th4Var.H(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.H0.addView(yc1Var, vxe.c(-2.0f, -2));
        F0(yc1Var, 1);
        c0();
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            yc1Var.j(1.0f / jr6Var.c);
            yc1Var.f(-(jr6Var.k + jr6Var.d));
        }
        return yc1Var;
    }

    public final w96 f0(k96 k96Var) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        h18 h18Var = this.H0;
        float measuredWidth = h18Var.getMeasuredWidth() <= 0 ? this.H1 : h18Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - gl.M(58.0f);
        w96 w96Var = new w96(getContext(), P0, this.v1, k96Var, measuredWidth / 360.0f, M);
        if (P0.x == h18Var.getMeasuredWidth() / 2.0f) {
            w96Var.setStickyX(2);
        }
        if (P0.y == h18Var.getMeasuredHeight() / 2.0f) {
            w96Var.setStickyY(2);
        }
        llb llbVar = this.q1;
        if (llbVar != null && (i = llbVar.a) != -47814) {
            w96Var.setColor(i);
        }
        w96Var.setDelegate(this);
        w96Var.setMaxWidth(M);
        h18Var.addView(w96Var, vxe.c(-2.0f, -2));
        c0();
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            w96Var.j(1.0f / jr6Var.c);
            w96Var.f(-(jr6Var.k + jr6Var.d));
        }
        return w96Var;
    }

    public final zg6 g0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        h18 h18Var = this.H0;
        float measuredWidth = h18Var.getMeasuredWidth() <= 0 ? this.H1 : h18Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - gl.M(58.0f);
        zg6 zg6Var = new zg6(getContext(), P0, this.v1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (P0.x == h18Var.getMeasuredWidth() / 2.0f) {
            zg6Var.setStickyX(2);
        }
        if (P0.y == h18Var.getMeasuredHeight() / 2.0f) {
            zg6Var.setStickyY(2);
        }
        llb llbVar = this.q1;
        if (llbVar != null && (i = llbVar.a) != -47814) {
            zg6Var.setColor(i);
        }
        zg6Var.setDelegate(this);
        zg6Var.setMaxWidth(M);
        h18Var.addView(zg6Var, vxe.c(-2.0f, -2));
        c0();
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            zg6Var.j(1.0f / jr6Var.c);
            zg6Var.f(-(jr6Var.k + jr6Var.d));
        }
        return zg6Var;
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
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            return jr6Var.d + jr6Var.k;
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
        h18 h18Var = this.H0;
        int childCount = h18Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = h18Var.getChildAt(i);
            if (childAt instanceof x8b) {
                TLRPC.Document sticker = ((x8b) childAt).getSticker();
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
            } else if (childAt instanceof xqb) {
                CharSequence text = ((xqb) childAt).getText();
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

    public jf9 getRenderView() {
        return this.E0;
    }

    public o54 getSelectedEntity() {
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

    @Override // rgb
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

    public final ge8 h0(String str, boolean z) {
        float f;
        qra qraVar;
        this.f2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            zd4.g(e, true);
            f = 1.0f;
        }
        h18 h18Var = this.H0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.H1, h18Var.getMeasuredWidth()) * 0.5d);
            qraVar = new qra(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.I1, h18Var.getMeasuredHeight()) * 0.5d);
            qraVar = new qra(f * floor2, floor2);
        }
        qra qraVar2 = qraVar;
        Pair O0 = gl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = qraVar2.a;
            qraVar2.a = qraVar2.b;
            qraVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ge8 ge8Var = new ge8(context, b0, qraVar2, str, intValue);
        ge8Var.setDelegate(this);
        h18Var.addView(ge8Var);
        c0();
        return ge8Var;
    }

    @Override // m54
    public final boolean i(o54 o54Var) {
        return C0(o54Var, true);
    }

    public final k89 i0(boolean z) {
        String str;
        qra qraVar = new qra(gl.M(106.0f), gl.M(106.0f));
        PointF b0 = b0();
        h18 h18Var = this.H0;
        if (h18Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < h18Var.getChildCount(); i++) {
                    View childAt = h18Var.getChildAt(i);
                    if (aze.a(b0.x, b0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < gl.M(6.0f)) {
                        break;
                    }
                }
                b0.x = (h18Var.getMeasuredWidth() * 0.05f) + b0.x;
                b0.y = (h18Var.getMeasuredHeight() * 0.05f) + b0.y;
                b0.x = Utilities.i(b0.x, h18Var.getMeasuredWidth(), 0.0f);
                b0.y = Utilities.i(b0.y, h18Var.getMeasuredHeight(), 0.0f);
            }
        }
        k89 k89Var = new k89(getContext(), b0);
        k89Var.t0 = new cfb(k89Var);
        k89Var.u0 = new cfb(k89Var);
        k89Var.v0 = new h89(k89Var);
        k89Var.w0 = new h89(k89Var);
        lm lmVar = new lm(k89Var);
        k89Var.y0 = lmVar;
        lm lmVar2 = new lm(k89Var);
        k89Var.z0 = lmVar2;
        k89Var.B0 = 1.0f;
        k89Var.s0 = qraVar;
        lmVar2.e(true, 1.0f);
        lmVar.e(true, 1.0f);
        ArrayList arrayList = nv6.d0(dgc.t0).h;
        h89 h89Var = k89Var.v0;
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
        o99 b = o99.b(str);
        k89Var.x0 = b;
        h89Var.e(b);
        k89Var.k();
        k89Var.setDelegate(this);
        h18Var.addView(k89Var);
        c0();
        if (z) {
            A0(k89Var);
            C0(k89Var, true);
        }
        return k89Var;
    }

    public final ju9 j0(String str, boolean z) {
        this.f2 = true;
        this.h2 = true;
        n0();
        h18 h18Var = this.H0;
        int measuredWidth = h18Var.getMeasuredWidth();
        h18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        qra qraVar = new qra(floor, floor);
        ju9 ju9Var = new ju9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - gl.M(16.0f), (qraVar.b / 2.0f) + gl.M(72.0f)), qraVar, str);
        ju9Var.setDelegate(this);
        h18Var.addView(ju9Var);
        c0();
        byte b = 0;
        if (z) {
            A0(ju9Var);
            post(new r08(this, ju9Var, b));
        }
        this.h2 = false;
        return ju9Var;
    }

    public final e18 k0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            f = -(jr6Var.k + jr6Var.d);
            f2 = 0.75f / jr6Var.c;
        } else {
            f = 0.0f;
        }
        x16 x16Var = new x16(b0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        e18 e18Var = new e18(context, x16Var.a, x16Var.c, x16Var.b, new qra(floor, floor), document, obj);
        boolean B4 = z77.B4(document);
        ImageReceiver imageReceiver = e18Var.z0;
        if (B4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        e18Var.setDelegate(this);
        this.H0.addView(e18Var);
        c0();
        return e18Var;
    }

    public final xqb l0(boolean z) {
        qra paintingSize = getPaintingSize();
        PointF P0 = P0(null);
        xqb xqbVar = new xqb(getContext(), P0, (int) (paintingSize.a / 9.0f), "", this.q1, this.B0);
        float f = paintingSize.a / 9.0f;
        p08 p08Var = new p08(this, (byte) 0);
        xqbVar.y0 = (int) (0.5f * f);
        xqbVar.z0 = (int) (f * 2.0f);
        xqbVar.A0 = p08Var;
        float f2 = P0.x;
        h18 h18Var = this.H0;
        if (f2 == h18Var.getMeasuredWidth() / 2.0f) {
            xqbVar.setStickyX(2);
        }
        if (P0.y == h18Var.getMeasuredHeight() / 2.0f) {
            xqbVar.setStickyY(2);
        }
        xqbVar.setDelegate(this);
        xqbVar.setMaxWidth(this.H1 - gl.M(32.0f));
        int i = this.v1;
        xqbVar.setTypeface(kb8.e(i).j);
        xqbVar.setType(kb8.e(i).h);
        h18Var.addView(xqbVar, vxe.c(-2.0f, -2));
        c0();
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            xqbVar.j(1.0f / jr6Var.c);
            xqbVar.f(-(jr6Var.k + jr6Var.d));
        }
        if (z) {
            A0(xqbVar);
            xqbVar.q();
            C0(xqbVar, false);
            xqbVar.getFocusedView().requestFocus();
            gl.F3(xqbVar.getFocusedView());
            this.A0 = true;
            int i2 = kb8.e(i).g;
            vz7 vz7Var = this.b1;
            vz7Var.d(i2, true);
            vz7Var.setOutlineType(kb8.e(i).h);
        }
        return xqbVar;
    }

    public final n2d m0(k2d k2dVar) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        h18 h18Var = this.H0;
        float measuredWidth = h18Var.getMeasuredWidth() <= 0 ? this.H1 : h18Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - gl.M(58.0f);
        n2d n2dVar = new n2d(getContext(), P0, this.v1, k2dVar, measuredWidth / 240.0f, M);
        if (P0.x == h18Var.getMeasuredWidth() / 2.0f) {
            n2dVar.setStickyX(2);
        }
        if (P0.y == h18Var.getMeasuredHeight() / 2.0f) {
            n2dVar.setStickyY(2);
        }
        llb llbVar = this.q1;
        if (llbVar != null && (i = llbVar.a) != -47814) {
            n2dVar.setColor(i);
        }
        n2dVar.setDelegate(this);
        n2dVar.setMaxWidth(M);
        h18Var.addView(n2dVar, vxe.c(-2.0f, -2));
        c0();
        jr6 jr6Var = this.v0;
        if (jr6Var != null) {
            n2dVar.j(1.0f / jr6Var.c);
            n2dVar.f(-(jr6Var.k + jr6Var.d));
        }
        return n2dVar;
    }

    public final void n0() {
        int i = 0;
        while (true) {
            h18 h18Var = this.H0;
            if (i >= h18Var.getChildCount()) {
                return;
            }
            View childAt = h18Var.getChildAt(i);
            if (childAt instanceof ju9) {
                byte b = 1;
                if (this.z0 == childAt) {
                    C0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(q53.h).withEndAction(new r08(this, (ju9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // m54
    public final boolean o() {
        return !(this.z0 instanceof j77);
    }

    public abstract void o0();

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // wra, android.view.ViewGroup, android.view.View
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
        a99 a99Var = this.P1;
        if (a99Var != null) {
            gl.C2(a99Var);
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
        o54 o54Var = this.z0;
        if (o54Var != null) {
            o54Var.m();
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

    @Override // m54
    public final boolean p() {
        return !this.A0;
    }

    public final j77 p0() {
        int i = 0;
        while (true) {
            h18 h18Var = this.H0;
            if (i >= h18Var.getChildCount()) {
                return null;
            }
            View childAt = h18Var.getChildAt(i);
            if (childAt instanceof j77) {
                return (j77) childAt;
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
    public final Bitmap q0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, ddb ddbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        h18 h18Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        j77 j77Var;
        b77 b77Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        rl1 rl1Var;
        zza zzaVar;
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
        m18 m18Var = this;
        g18 g18Var = m18Var.E0;
        int i6 = 0;
        h18 h18Var2 = m18Var.H0;
        byte b2 = 1;
        if (z) {
            createBitmap = g18Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, h18Var2.getMeasuredWidth()), Math.max(1, h18Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                m18Var.W0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < h18Var2.getChildCount(); i++) {
                    if (h18Var2.getChildAt(i) instanceof o54) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = h18Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = h18Var2.getChildAt(i7);
                        if (childAt instanceof o54) {
                            o54 o54Var = (o54) childAt;
                            o54Var.getPosition();
                            tjc tjcVar = new tjc();
                            if (!(o54Var instanceof yc1)) {
                                if (arrayList != null) {
                                    boolean z12 = o54Var instanceof xqb;
                                    int i8 = m18Var.v1;
                                    if (z12) {
                                        tjcVar.a = b2;
                                        xqb xqbVar = (xqb) o54Var;
                                        CharSequence text = xqbVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            h18Var = h18Var2;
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
                                                    sjc sjcVar = new sjc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    sjcVar.document_id = gmVar.getDocumentId();
                                                    sjcVar.document = document;
                                                    sjcVar.offset = spanned2.getSpanStart(gmVar);
                                                    sjcVar.length = spanned2.getSpanEnd(gmVar) - sjcVar.offset;
                                                    ud4.H(i8);
                                                    sjcVar.a = ud4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(sjcVar.a).exists()) {
                                                            break;
                                                        }
                                                        ud4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        sjcVar.a = ud4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean K2 = z77.K2(sjcVar.document, z11);
                                                    if (K2 || u0(sjcVar.document)) {
                                                        sjcVar.c = (byte) (sjcVar.c | (K2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (z77.B4(sjcVar.document)) {
                                                        sjcVar.c = (byte) (sjcVar.c | 8);
                                                    }
                                                    tjcVar.k.add(sjcVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        m18Var.W0 = m18Var.W0.multiply(valueOf).divide(m18Var.W0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    gmVarArr = gmVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            h18Var = h18Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        tjcVar.j = text.toString();
                                        tjcVar.b = (byte) xqbVar.getType();
                                        tjcVar.l = xqbVar.getSwatch().a;
                                        tjcVar.m = xqbVar.getTextSize();
                                        tjcVar.n = xqbVar.getTypeface();
                                        tjcVar.p = xqbVar.getAlign();
                                    } else {
                                        h18Var = h18Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (o54Var instanceof x8b) {
                                            tjcVar.a = (byte) 0;
                                            x8b x8bVar = (x8b) o54Var;
                                            qra baseSize = x8bVar.getBaseSize();
                                            tjcVar.f = baseSize.a;
                                            tjcVar.g = baseSize.b;
                                            tjcVar.B = x8bVar.getSticker();
                                            tjcVar.C = x8bVar.getParentObject();
                                            TLRPC.Document sticker = x8bVar.getSticker();
                                            ud4.H(dgc.t0);
                                            tjcVar.j = ud4.L(sticker, null, true, true).getAbsolutePath();
                                            if (z77.K2(sticker, true) || u0(sticker)) {
                                                boolean K22 = z77.K2(sticker, true);
                                                tjcVar.b = (byte) (tjcVar.b | (K22 ? (byte) 1 : (byte) 4));
                                                r21 = (K22 || u0(sticker)) ? x8bVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    m18Var.W0 = m18Var.W0.multiply(valueOf2).divide(m18Var.W0.gcd(valueOf2));
                                                }
                                            }
                                            if (z77.B4(sticker)) {
                                                tjcVar.l = -1;
                                                tjcVar.b = (byte) (tjcVar.b | 8);
                                            }
                                            if (x8bVar.v0) {
                                                tjcVar.b = (byte) (tjcVar.b | 2);
                                            }
                                        } else if (o54Var instanceof ge8) {
                                            ge8 ge8Var = (ge8) o54Var;
                                            tjcVar.a = (byte) 2;
                                            qra baseSize2 = ge8Var.getBaseSize();
                                            tjcVar.f = baseSize2.a;
                                            tjcVar.g = baseSize2.b;
                                            tjcVar.j = ge8Var.q(i8);
                                            tjcVar.u = ge8Var.J0;
                                            if (ge8Var.v0) {
                                                tjcVar.b = (byte) (tjcVar.b | 2);
                                            }
                                        } else if (o54Var instanceof zg6) {
                                            zg6 zg6Var = (zg6) o54Var;
                                            rg6 rg6Var = zg6Var.s0;
                                            tjcVar.a = (byte) 3;
                                            tjcVar.b = (byte) zg6Var.getType();
                                            tjcVar.f = rg6Var.getWidth();
                                            tjcVar.g = rg6Var.getHeight();
                                            tjcVar.j = rg6Var.getText();
                                            tjcVar.l = zg6Var.t0 ? zg6Var.getColor() : 0;
                                            tjcVar.Q = rg6Var.E;
                                            tjcVar.O = zg6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = zg6Var.x0;
                                            tjcVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = rg6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                sjc sjcVar2 = new sjc();
                                                sjcVar2.document_id = codeEmojiDocument.id;
                                                sjcVar2.document = codeEmojiDocument;
                                                ud4.H(i8);
                                                sjcVar2.a = ud4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean K23 = z77.K2(sjcVar2.document, true);
                                                if (K23 || u0(sjcVar2.document)) {
                                                    sjcVar2.c = (byte) (sjcVar2.c | (K23 ? (byte) 1 : (byte) 4));
                                                }
                                                tjcVar.k.add(sjcVar2);
                                            }
                                        } else if (o54Var instanceof n2d) {
                                            n2d n2dVar = (n2d) o54Var;
                                            rg6 rg6Var2 = n2dVar.s0;
                                            tjcVar.a = (byte) 8;
                                            tjcVar.b = (byte) n2dVar.getType();
                                            tjcVar.f = rg6Var2.getWidth();
                                            tjcVar.g = rg6Var2.getHeight();
                                            tjcVar.j = rg6Var2.getText();
                                            tjcVar.l = n2dVar.t0 ? n2dVar.getColor() : 0;
                                            tjcVar.Q = rg6Var2.E;
                                            tjcVar.P = n2dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = n2dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = rg6Var2.f.getColor();
                                            tjcVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = rg6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                sjc sjcVar3 = new sjc();
                                                sjcVar3.document_id = codeEmojiDocument2.id;
                                                sjcVar3.document = codeEmojiDocument2;
                                                ud4.H(i8);
                                                sjcVar3.a = ud4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean K24 = z77.K2(sjcVar3.document, true);
                                                if (K24 || u0(sjcVar3.document)) {
                                                    sjcVar3.c = (byte) (sjcVar3.c | (K24 ? (byte) 1 : (byte) 4));
                                                }
                                                tjcVar.k.add(sjcVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(tjcVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            tjcVar.q = view.getWidth();
                                            tjcVar.r = view.getHeight();
                                            tjcVar.f = (view.getWidth() * scaleX) / h18Var.getMeasuredWidth();
                                            tjcVar.g = (view.getHeight() * scaleY) / h18Var.getMeasuredHeight();
                                            tjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / h18Var.getMeasuredWidth();
                                            tjcVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / h18Var.getMeasuredHeight();
                                            tjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            tjcVar.y = ((view.getWidth() / 2.0f) + x) / h18Var.getMeasuredWidth();
                                            tjcVar.z = ((view.getHeight() / 2.0f) + y) / h18Var.getMeasuredHeight();
                                            tjcVar.w = tjcVar.q / h18Var.getMeasuredWidth();
                                            tjcVar.x = tjcVar.r / h18Var.getMeasuredHeight();
                                            tjcVar.v = scaleX;
                                            if (o54Var instanceof j77) {
                                                z9 = z7;
                                                if (o54Var instanceof x8b) {
                                                    float v = ((x8b) o54Var).z0.v();
                                                    float f = (tjcVar.f / 2.0f) + tjcVar.c;
                                                    float f2 = (tjcVar.g / 2.0f) + tjcVar.d;
                                                    float measuredWidth = h18Var.getMeasuredWidth() / h18Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (tjcVar.f * measuredWidth) / v;
                                                        tjcVar.g = f3;
                                                        tjcVar.r = (int) (tjcVar.q / v);
                                                        tjcVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (tjcVar.g / measuredWidth) * v;
                                                        tjcVar.f = f4;
                                                        tjcVar.q = (int) (tjcVar.r * v);
                                                        tjcVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = tjcVar.N;
                                                    if (mediaArea3 != null && (((z10 = o54Var instanceof zg6)) || (o54Var instanceof n2d) || (o54Var instanceof w96) || (o54Var instanceof k89))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = tjcVar.c;
                                                        float f6 = tjcVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((tjcVar.g / 2.0f) + tjcVar.d) * 100.0f;
                                                        if (z10) {
                                                            rg6 rg6Var3 = ((zg6) o54Var).s0;
                                                            mediaAreaCoordinates2.w = nm9.e((rg6Var3.J << 1) * scaleX, h18Var.getMeasuredWidth(), f6, 100.0f);
                                                            tjcVar.N.coordinates.h = nm9.e((rg6Var3.K << 1) * scaleY, h18Var.getMeasuredHeight(), tjcVar.g, 100.0f);
                                                        } else if (o54Var instanceof n2d) {
                                                            rg6 rg6Var4 = ((n2d) o54Var).s0;
                                                            mediaAreaCoordinates2.w = nm9.e((rg6Var4.J << 1) * scaleX, h18Var.getMeasuredWidth(), f6, 100.0f);
                                                            tjcVar.N.coordinates.h = nm9.e((rg6Var4.K << 1) * scaleY, h18Var.getMeasuredHeight(), tjcVar.g, 100.0f);
                                                        } else if (o54Var instanceof w96) {
                                                            l96 l96Var = ((w96) o54Var).s0;
                                                            mediaAreaCoordinates2.w = nm9.e((l96Var.f << 1) * scaleX, h18Var.getMeasuredWidth(), f6, 100.0f);
                                                            tjcVar.N.coordinates.h = nm9.e((l96Var.h << 1) * scaleY, h18Var.getMeasuredHeight(), tjcVar.g, 100.0f);
                                                        } else if (o54Var instanceof k89) {
                                                            k89 k89Var = (k89) o54Var;
                                                            float padding = ((k89Var.getPadding() << 1) * scaleX) / h18Var.getMeasuredWidth();
                                                            float padding2 = ((k89Var.getPadding() << 1) * scaleX) / h18Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = tjcVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (tjcVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (tjcVar.g - padding2) * 100.0f;
                                                        }
                                                        tjcVar.N.coordinates.rotation = ((-tjcVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((zg6) o54Var).s0.getRadius();
                                                        } else if (o54Var instanceof n2d) {
                                                            radius = ((n2d) o54Var).s0.getRadius();
                                                        } else if (o54Var instanceof w96) {
                                                            radius = ((w96) o54Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                j77 j77Var2 = (j77) o54Var;
                                                c77 c77Var = j77Var2.t0;
                                                b77 b77Var2 = j77Var2.s0;
                                                RectF rectF = gl.P;
                                                z9 = z7;
                                                double r = j77Var2.r(rectF);
                                                rectF.offset(b77Var2.getX(), b77Var2.getY());
                                                rectF.offset(c77Var.getX(), c77Var.getY());
                                                tjcVar.N.coordinates.x = (((rectF.centerX() * scaleX) + nm9.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / h18Var.getMeasuredWidth()) * 100.0f;
                                                tjcVar.N.coordinates.y = (((rectF.centerY() * scaleY) + nm9.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / h18Var.getMeasuredHeight()) * 100.0f;
                                                tjcVar.N.coordinates.w = ((rectF.width() * scaleX) / h18Var.getMeasuredWidth()) * 100.0f;
                                                tjcVar.N.coordinates.h = ((rectF.height() * scaleY) / h18Var.getMeasuredHeight()) * 100.0f;
                                                tjcVar.N.coordinates.rotation = ((-tjcVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = tjcVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (o54Var instanceof w96) {
                                                w96 w96Var = (w96) o54Var;
                                                l96 l96Var2 = w96Var.s0;
                                                tjcVar.a = (byte) 7;
                                                if (l96Var2.e()) {
                                                    tjcVar.b = (byte) l96Var2.getPreviewType();
                                                } else {
                                                    tjcVar.b = (byte) w96Var.getType();
                                                }
                                                tjcVar.f = l96Var2.getWidth();
                                                tjcVar.g = l96Var2.getHeight();
                                                tjcVar.l = w96Var.v0 ? w96Var.getColor() : 0;
                                                tjcVar.Q = l96Var2.e;
                                                tjcVar.a0 = w96Var.w0;
                                                boolean z13 = l96Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = l96Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        hq5.z().K(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    k96 k96Var = tjcVar.a0;
                                                    k96Var.a |= 4;
                                                    k96Var.i = l96Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                tjcVar.N = tL_mediaAreaUrl;
                                                k96 k96Var2 = w96Var.w0;
                                                if (k96Var2 != null) {
                                                    TLRPC.WebPage webPage = k96Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? w96Var.w0.c : w96Var.w0.d.url;
                                                    tjcVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (o54Var instanceof k89) {
                                                    k89 k89Var2 = (k89) o54Var;
                                                    tjcVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    tjcVar.N = tL_mediaAreaSuggestedReaction;
                                                    o99 currentReaction = k89Var2.getCurrentReaction();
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
                                                    tjcVar.N.dark = k89Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = tjcVar.N;
                                                    mediaArea4.flipped = k89Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (o54Var instanceof ju9) {
                                                    ju9 ju9Var = (ju9) o54Var;
                                                    qra baseSize3 = ju9Var.getBaseSize();
                                                    tjcVar.f = baseSize3.a;
                                                    tjcVar.g = baseSize3.b;
                                                    tjcVar.a = (byte) 5;
                                                    if (ddbVar != null) {
                                                        tjcVar.j = ddbVar.o0.getAbsolutePath();
                                                        tjcVar.R = ddbVar.r0;
                                                        long j = ddbVar.q0;
                                                        tjcVar.U = j;
                                                        float f7 = j;
                                                        tjcVar.S = (long) (ddbVar.s0 * f7);
                                                        tjcVar.T = (long) (ddbVar.t0 * f7);
                                                    }
                                                    tjcVar.b = (byte) 4;
                                                    if (ju9Var.t0) {
                                                        tjcVar.b = (byte) 6;
                                                    }
                                                } else if (o54Var instanceof j77) {
                                                    j77 j77Var3 = (j77) o54Var;
                                                    b77 b77Var3 = j77Var3.s0;
                                                    ArrayList arrayList3 = j77Var3.u0;
                                                    c77 c77Var2 = j77Var3.t0;
                                                    tjcVar.a = (byte) 6;
                                                    int width = j77Var3.getWidth();
                                                    tjcVar.q = width;
                                                    tjcVar.f = width;
                                                    int height = j77Var3.getHeight();
                                                    tjcVar.r = height;
                                                    tjcVar.g = height;
                                                    z77 z77Var = arrayList3.size() > 0 ? (z77) arrayList3.get(0) : null;
                                                    if (z77Var != null && (message = z77Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            tjcVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= c77Var2.getChildCount()) {
                                                                    rl1Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = c77Var2.getChildAt(i14);
                                                                if (childAt2 instanceof rl1) {
                                                                    rl1Var = (rl1) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (rl1Var == null || (zzaVar = rl1Var.I0) == null || (imageReceiver3 = zzaVar.d) == null) {
                                                                j77Var = j77Var3;
                                                                b77Var = b77Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (ddbVar != null) {
                                                                        Matrix matrix = ddbVar.n0;
                                                                        if (ddbVar.K) {
                                                                            matrix.reset();
                                                                            if (c77Var2.getChildCount() == 1) {
                                                                                view3 = c77Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof yc2 ? ((yc2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, ddbVar.k0), imageReceiver2.O0 / Math.max(1, ddbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((ddbVar.k0 * max) / 2.0f), imageReceiver2.s() - ((ddbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(b77Var.getX(), b77Var.getY());
                                                                                matrix.postTranslate(c77Var2.getX(), c77Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(j77Var.getScaleX(), j77Var.getScaleY(), j77Var.getPivotX(), j77Var.getPivotY());
                                                                                matrix.postRotate(j77Var.getRotation(), j77Var.getPivotX(), j77Var.getPivotY());
                                                                                matrix.postTranslate(j77Var.getX(), j77Var.getY());
                                                                                matrix.postScale(1.0f / h18Var.getWidth(), 1.0f / h18Var.getHeight());
                                                                                matrix.postScale(ddbVar.i0, ddbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(tjcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                tjcVar.q = view.getWidth();
                                                                tjcVar.r = view.getHeight();
                                                                tjcVar.f = (view.getWidth() * scaleX) / h18Var.getMeasuredWidth();
                                                                tjcVar.g = (view.getHeight() * scaleY2) / h18Var.getMeasuredHeight();
                                                                tjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / h18Var.getMeasuredWidth();
                                                                tjcVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / h18Var.getMeasuredHeight();
                                                                tjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                tjcVar.y = ((view.getWidth() / 2.0f) + x2) / h18Var.getMeasuredWidth();
                                                                tjcVar.z = ((view.getHeight() / 2.0f) + y2) / h18Var.getMeasuredHeight();
                                                                tjcVar.w = tjcVar.q / h18Var.getMeasuredWidth();
                                                                tjcVar.x = tjcVar.r / h18Var.getMeasuredHeight();
                                                                tjcVar.v = scaleX;
                                                                if (o54Var instanceof j77) {
                                                                }
                                                                mediaArea = tjcVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) j2b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = gl.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + rl1Var.getX() + c77Var2.getX() + rl1Var.G0;
                                                                    float s = imageReceiver3.s() + rl1Var.getY() + c77Var2.getY() + rl1Var.H0;
                                                                    tjc tjcVar2 = new tjc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    tjcVar2.a = (byte) 0;
                                                                    tjcVar2.f = M;
                                                                    tjcVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    tjcVar2.B = document2;
                                                                    tjcVar2.C = starGift;
                                                                    ud4.H(dgc.t0);
                                                                    tjcVar2.j = ud4.M(document2, true).getAbsolutePath();
                                                                    if (z77.K2(document2, true) || u0(document2)) {
                                                                        boolean K25 = z77.K2(document2, true);
                                                                        tjcVar2.b = (byte) (tjcVar2.b | (K25 ? (byte) 1 : (byte) 4));
                                                                        t69 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (K25 || u0(document2))) {
                                                                            r21 = y3.m();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            m18Var.W0 = m18Var.W0.multiply(valueOf3).divide(m18Var.W0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    tjcVar2.q = i15;
                                                                    tjcVar2.r = i15;
                                                                    tjcVar2.f = (M * scaleX2) / h18Var.getMeasuredWidth();
                                                                    tjcVar2.g = (M * scaleY3) / h18Var.getMeasuredHeight();
                                                                    tjcVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    tjcVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float x4 = nm9.x(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    j77Var = j77Var3;
                                                                    b77Var = b77Var3;
                                                                    view = childAt;
                                                                    double d2 = x4;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x5 = nm9.x(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    tjcVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x5)) + tjcVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x5) + (Math.sin(rotation) * d2) + tjcVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + tjcVar2.c;
                                                                    tjcVar2.c = f9;
                                                                    tjcVar2.d = (f8 * scaleY3) + cos;
                                                                    tjcVar2.c = f9 / h18Var.getMeasuredWidth();
                                                                    tjcVar2.d /= h18Var.getMeasuredHeight();
                                                                    tjcVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    tjcVar2.v = scaleX2;
                                                                    arrayList.add(tjcVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    j77Var = j77Var3;
                                                                    b77Var = b77Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(tjcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                tjcVar.q = view.getWidth();
                                                                tjcVar.r = view.getHeight();
                                                                tjcVar.f = (view.getWidth() * scaleX) / h18Var.getMeasuredWidth();
                                                                tjcVar.g = (view.getHeight() * scaleY22) / h18Var.getMeasuredHeight();
                                                                tjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / h18Var.getMeasuredWidth();
                                                                tjcVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / h18Var.getMeasuredHeight();
                                                                tjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                tjcVar.y = ((view.getWidth() / 2.0f) + x22) / h18Var.getMeasuredWidth();
                                                                tjcVar.z = ((view.getHeight() / 2.0f) + y22) / h18Var.getMeasuredHeight();
                                                                tjcVar.w = tjcVar.q / h18Var.getMeasuredWidth();
                                                                tjcVar.x = tjcVar.r / h18Var.getMeasuredHeight();
                                                                tjcVar.v = scaleX;
                                                                if (o54Var instanceof j77) {
                                                                }
                                                                mediaArea = tjcVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    j77Var = j77Var3;
                                                    b77Var = b77Var3;
                                                    view = childAt;
                                                    if (z77Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        tjcVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) tjcVar.N).channel = fg7.s1(i8).h1(-ddb.p(z77Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) tjcVar.N;
                                                        Boolean C = ddb.C(z77Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? z77Var.k.fwd_from.channel_post : z77Var.e1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        tjcVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(tjcVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    tjcVar.q = view.getWidth();
                                                    tjcVar.r = view.getHeight();
                                                    tjcVar.f = (view.getWidth() * scaleX) / h18Var.getMeasuredWidth();
                                                    tjcVar.g = (view.getHeight() * scaleY222) / h18Var.getMeasuredHeight();
                                                    tjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / h18Var.getMeasuredWidth();
                                                    tjcVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / h18Var.getMeasuredHeight();
                                                    tjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    tjcVar.y = ((view.getWidth() / 2.0f) + x222) / h18Var.getMeasuredWidth();
                                                    tjcVar.z = ((view.getHeight() / 2.0f) + y222) / h18Var.getMeasuredHeight();
                                                    tjcVar.w = tjcVar.q / h18Var.getMeasuredWidth();
                                                    tjcVar.x = tjcVar.r / h18Var.getMeasuredHeight();
                                                    tjcVar.v = scaleX;
                                                    if (o54Var instanceof j77) {
                                                    }
                                                    mediaArea = tjcVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(tjcVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                tjcVar.q = view.getWidth();
                                                tjcVar.r = view.getHeight();
                                                tjcVar.f = (view.getWidth() * scaleX) / h18Var.getMeasuredWidth();
                                                tjcVar.g = (view.getHeight() * scaleY2222) / h18Var.getMeasuredHeight();
                                                tjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / h18Var.getMeasuredWidth();
                                                tjcVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / h18Var.getMeasuredHeight();
                                                tjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                tjcVar.y = ((view.getWidth() / 2.0f) + x2222) / h18Var.getMeasuredWidth();
                                                tjcVar.z = ((view.getHeight() / 2.0f) + y2222) / h18Var.getMeasuredHeight();
                                                tjcVar.w = tjcVar.q / h18Var.getMeasuredWidth();
                                                tjcVar.x = tjcVar.r / h18Var.getMeasuredHeight();
                                                tjcVar.v = scaleX;
                                                if (o54Var instanceof j77) {
                                                }
                                                mediaArea = tjcVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            m18Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            h18Var2 = h18Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(tjcVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    tjcVar.q = view.getWidth();
                                    tjcVar.r = view.getHeight();
                                    tjcVar.f = (view.getWidth() * scaleX) / h18Var.getMeasuredWidth();
                                    tjcVar.g = (view.getHeight() * scaleY22222) / h18Var.getMeasuredHeight();
                                    tjcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / h18Var.getMeasuredWidth();
                                    tjcVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / h18Var.getMeasuredHeight();
                                    tjcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    tjcVar.y = ((view.getWidth() / 2.0f) + x22222) / h18Var.getMeasuredWidth();
                                    tjcVar.z = ((view.getHeight() / 2.0f) + y22222) / h18Var.getMeasuredHeight();
                                    tjcVar.w = tjcVar.q / h18Var.getMeasuredWidth();
                                    tjcVar.x = tjcVar.r / h18Var.getMeasuredHeight();
                                    tjcVar.v = scaleX;
                                    if (o54Var instanceof j77) {
                                    }
                                    mediaArea = tjcVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    h18Var = h18Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && tjcVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / h18Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(tjcVar.c * h18Var.getMeasuredWidth(), tjcVar.d * h18Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((tjcVar.f / 2.0f) / view.getScaleX()) * h18Var.getMeasuredWidth(), ((tjcVar.g / 2.0f) / view.getScaleY()) * h18Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof xqb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof j77) {
                                                    j77 j77Var4 = (j77) view2;
                                                    c77 c77Var3 = j77Var4.t0;
                                                    boolean z14 = true;
                                                    j77Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < c77Var3.getChildCount()) {
                                                        View childAt3 = c77Var3.getChildAt(i17);
                                                        if (childAt3 instanceof yc2) {
                                                            ((yc2) childAt3).Uc = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    j77Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < c77Var3.getChildCount()) {
                                                        View childAt4 = c77Var3.getChildAt(i18);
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
                                                    zd4.f(e);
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
                                        m18Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        h18Var2 = h18Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                m18Var = this;
                                b2 = b;
                                i6 = i3;
                                h18Var2 = h18Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((yc1) o54Var).y(h18Var2.getMeasuredWidth(), h18Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        h18Var = h18Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        m18Var = this;
                        b2 = b;
                        i6 = i3;
                        h18Var2 = h18Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = g18Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        m18Var.W0 = BigInteger.ONE;
        i2 = 0;
        while (i < h18Var2.getChildCount()) {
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

    @Override // xz7
    public final void s(h11 h11Var) {
        boolean z = h11Var instanceof b11;
        p18 p18Var = this.T0;
        if (z || (h11Var instanceof d11)) {
            p18Var.b(0.4f, 1.75f);
        } else {
            p18Var.b(0.05f, 1.0f);
        }
        p18Var.setDrawCenter(!(h11Var instanceof g11));
        g18 g18Var = this.E0;
        if (g18Var.getCurrentBrush() instanceof g11) {
            this.S0 = true;
        }
        g18Var.setBrush(h11Var);
        llb llbVar = this.q1;
        int i = llbVar.a;
        llbVar.a = kb8.e(this.v1).c();
        llbVar.c = this.U0.get();
        D0(llbVar, Integer.valueOf(i), false);
        this.F0.invalidate();
    }

    public final void s0(boolean z) {
        byte b = 0;
        if (this.k2) {
            I0(0);
        }
        if (z) {
            w34 w34Var = this.j2;
            if (w34Var == null || w34Var.getVisibility() != 0) {
                t0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.j2.getMeasuredHeight());
            ofFloat.addUpdateListener(new h08(this, b));
            this.m2 = true;
            ofFloat.addListener(new a18(this, (byte) 2));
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
            h18 h18Var = this.H0;
            if (i >= h18Var.getChildCount()) {
                return;
            }
            View childAt = h18Var.getChildAt(i);
            if (childAt instanceof x8b) {
                ImageReceiver imageReceiver = ((x8b) childAt).z0;
                t69 y = imageReceiver.y();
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

    @Override // tz7
    public final void t() {
        if (!this.l2 && !this.k2) {
            this.f2 = true;
            l0(true);
            return;
        }
        if (this.k2) {
            o54 o54Var = this.z0;
            if (o54Var instanceof xqb) {
                this.E1.e = true;
                gl.F3(((xqb) o54Var).getEditText());
            }
        }
        I0(!this.k2 ? 1 : 0);
    }

    public final void t0() {
        w34 w34Var;
        if (!this.k2 && (w34Var = this.j2) != null && w34Var.getVisibility() != 8) {
            this.j2.setVisibility(8);
        }
        int i = this.n2;
        this.n2 = 0;
        if (i != 0) {
            this.E1.a();
        }
    }

    @Override // m54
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

    @Override // wra, xsb
    public final void updateColors() {
        this.u1.setColor(-15132391);
    }

    @Override // m54
    public final int[] v(o54 o54Var) {
        int i = (int) o54Var.getPosition().x;
        int[] iArr = this.i2;
        iArr[0] = i;
        iArr[1] = (int) o54Var.getPosition().y;
        return iArr;
    }

    public final void v0(kb8 kb8Var, Integer num) {
        kb8Var.h(num.intValue(), true);
        kb8Var.g();
        setNewColor(num.intValue());
        this.m1.setSelectedColorIndex(kb8Var.d());
        this.J1 = null;
    }

    @Override // xz7
    public final kb8 w() {
        return kb8.e(this.v1);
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

    @Override // xz7
    public final void z() {
        M0(new p08(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0() {
        int i = this.O0;
        Q0(1);
        postDelayed(new wj6((Object) this, (byte) 13), 350L);
        b18 b18Var = new b18(this, getContext(), this.w1, i);
        this.e2 = b18Var;
        ugb ugbVar = this.C1;
        Objects.requireNonNull(ugbVar);
        b18Var.s1 = new ew4((Object) ugbVar, (byte) 27);
        boolean[] zArr = {true};
        b18Var.setOnDismissListener(new h16(this, zArr, i, (byte) 1));
        b18Var.u1 = new q08(this);
        b18Var.E0(new r(this, zArr, b18Var, (byte) 2));
        b18Var.show();
        y0(true);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
