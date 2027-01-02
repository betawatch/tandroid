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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class q08 extends hla implements bz7, w34, xy7, fla, b9b {
    public h7 A0;
    public final boolean A1;
    public final View B0;
    public final File B1;
    public int C0;
    public final boolean C1;
    public int D0;
    public final boolean D1;
    public float E0;
    public boolean E1;
    public ValueAnimator F0;
    public o59 F1;
    public boolean G0;
    public a59 G1;
    public final t08 H0;
    public float H1;
    public final kg4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public kn0 K1;
    public TextView L0;
    public final j20 L1;
    public TextView M0;
    public final u8b M1;
    public TextView N0;
    public boolean N1;
    public final cz7 O0;
    public ObjectAnimator O1;
    public final zy7 P0;
    public boolean P1;
    public final kz7 Q0;
    public final bd1 Q1;
    public final ImageView R0;
    public final s5b R1;
    public final LinearLayout S0;
    public final d08 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public h08 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public d24 Z1;
    public boolean a1;
    public boolean a2;
    public eoa b1;
    public boolean b2;
    public final b08 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final qy7 e0;
    public final Paint e1;
    public boolean e2;
    public final uy7 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final ceb g1;
    public int g2;
    public final yff h0;
    public boolean h1;
    public int h2;
    public final lp3 i0;
    public eoa i1;
    public boolean i2;
    public final op6 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public ala l0;
    public final int l1;
    public boolean m0;
    public final fm5 m1;
    public y34 n0;
    public o8 n1;
    public boolean o0;
    public p08 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final l08 s0;
    public final d9b s1;
    public final wb t0;
    public AnimatorSet t1;
    public final a08 u0;
    public final c08 u1;
    public final m08 v0;
    public s5b v1;
    public final a08 w0;
    public ArrayList w1;
    public final zz7 x0;
    public int x1;
    public final a08 y0;
    public int y1;
    public final FrameLayout z0;
    public gm2 z1;

    public q08(Context context, boolean z, File file, boolean z2, boolean z3, d9b d9bVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, s5b s5bVar, int i3, int i4, op6 op6Var, kn0 kn0Var, e53 e53Var, j20 j20Var, u8b u8bVar) {
        super(context, activity);
        a18 a18Var;
        kn0 kn0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final j8b j8bVar = (j8b) this;
        kg4 kg4Var = new kg4(j8bVar);
        this.I0 = kg4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        ceb cebVar = new ceb(1.0f, 0.016773745f, -1);
        this.g1 = cebVar;
        this.k1 = new Paint(1);
        d08 d08Var = new d08(j8bVar);
        this.S1 = d08Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new ci6(j8bVar, (byte) 11);
        setDelegate(this);
        this.K1 = kn0Var;
        this.L1 = j20Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = d9bVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = u8bVar;
        this.l1 = i;
        if (z2 && !z3 && s5bVar != null && s5bVar.L != null && !s5bVar.v()) {
            this.R1 = s5bVar;
            File file2 = s5bVar.L;
            bd1 bd1Var = (file2 != null && file2.exists() && DictationAsr.T(i)) ? new bd1(file2, d08Var) : null;
            this.Q1 = bd1Var;
            if (bd1Var != null) {
                bd1Var.d = new pz7(j8bVar, (byte) 0);
            }
        }
        fm5 fm5Var = new fm5(e53Var);
        this.m1 = fm5Var;
        this.j0 = op6Var;
        this.r0 = context instanceof BubbleActivity;
        r98 e = r98.e(i);
        e.i(0, true);
        cebVar.a = e.c();
        cebVar.c = e.i;
        lp3 lp3Var = new lp3("Paint", true);
        this.i0 = lp3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        yff yffVar = new yff();
        this.h0 = yffVar;
        yffVar.a = new ws7(j8bVar, (byte) 5);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        a18 a18Var2 = new a18(getPaintingSize(), null, i2, kn0Var);
        if (s5bVar == null || !s5bVar.u) {
            a18Var = a18Var2;
            kn0Var2 = kn0Var;
        } else {
            a18Var = a18Var2;
            kn0Var2 = null;
        }
        byte b = 1;
        l08 l08Var = new l08(j8bVar, context, a18Var, bitmap, bitmap2, kn0Var2);
        this.s0 = l08Var;
        l08Var.setDelegate(new mq6((Object) j8bVar, (byte) 7));
        l08Var.setUndoStore(yffVar);
        l08Var.setQueue(lp3Var);
        l08Var.setVisibility(4);
        wb wbVar = new wb((byte) 26, context, j8bVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        m08 m08Var = new m08(j8bVar, context, new d08(j8bVar));
        this.v0 = m08Var;
        this.v1 = s5bVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        m08Var.setVisibility(4);
        this.u0 = new a08(j8bVar, context, b);
        a08 a08Var = new a08(j8bVar, context, (byte) 2);
        this.w0 = a08Var;
        a08Var.setPadding(pm.M(4.0f), pm.M(12.0f), pm.M(4.0f), pm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        a08Var.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(a08Var, f2i.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(eve.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: qz7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                j8b j8bVar2 = j8bVar;
                switch (b3) {
                    case 0:
                        if (!j8bVar2.h1) {
                            if (!j8bVar2.a2) {
                                if (!j8bVar2.o0) {
                                    Runnable runnable = j8bVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    j8bVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                j8bVar2.m0(true);
                                break;
                            }
                        } else {
                            j8bVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        l08 l08Var2 = j8bVar2.s0;
                        if (l08Var2 != null && (l08Var2.getCurrentBrush() instanceof w11)) {
                            l08Var2.b();
                            j8bVar2.O0.setSelectedIndex(1);
                            j8bVar2.s((x11) x11.a.get(0));
                            break;
                        } else {
                            j8bVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        l08 l08Var3 = j8bVar2.s0;
                        yff yffVar2 = j8bVar2.h0;
                        if (yffVar2.a()) {
                            if (l08Var3 != null && (l08Var3.getCurrentBrush() instanceof w11)) {
                                l08Var3.b();
                                j8bVar2.O0.setSelectedIndex(1);
                                j8bVar2.s((x11) x11.a.get(0));
                            }
                            if (l08Var3 != null) {
                                l08Var3.a();
                            }
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            j8bVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        y34 y34Var = j8bVar2.n0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (j8bVar2.a2) {
                            j8bVar2.m0(false);
                        }
                        j8bVar2.v0(j8bVar2.n0);
                        j8bVar2.x0(null, true);
                        break;
                    default:
                        j8bVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        a08Var.addView(imageView, f2i.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(eve.d0(822083583, 7, -1));
        linearLayout.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131746799, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, f2i.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, f2i.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new t20((byte) 13));
        a08Var.addView(linearLayout, f2i.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(eve.d0(822083583, 7, -1));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setText(md6.M0(2131746811, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: qz7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                j8b j8bVar2 = j8bVar;
                switch (b32) {
                    case 0:
                        if (!j8bVar2.h1) {
                            if (!j8bVar2.a2) {
                                if (!j8bVar2.o0) {
                                    Runnable runnable = j8bVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    j8bVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                j8bVar2.m0(true);
                                break;
                            }
                        } else {
                            j8bVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        l08 l08Var2 = j8bVar2.s0;
                        if (l08Var2 != null && (l08Var2.getCurrentBrush() instanceof w11)) {
                            l08Var2.b();
                            j8bVar2.O0.setSelectedIndex(1);
                            j8bVar2.s((x11) x11.a.get(0));
                            break;
                        } else {
                            j8bVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        l08 l08Var3 = j8bVar2.s0;
                        yff yffVar2 = j8bVar2.h0;
                        if (yffVar2.a()) {
                            if (l08Var3 != null && (l08Var3.getCurrentBrush() instanceof w11)) {
                                l08Var3.b();
                                j8bVar2.O0.setSelectedIndex(1);
                                j8bVar2.s((x11) x11.a.get(0));
                            }
                            if (l08Var3 != null) {
                                l08Var3.a();
                            }
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            j8bVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        y34 y34Var = j8bVar2.n0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (j8bVar2.a2) {
                            j8bVar2.m0(false);
                        }
                        j8bVar2.v0(j8bVar2.n0);
                        j8bVar2.x0(null, true);
                        break;
                    default:
                        j8bVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        a08Var.addView(textView2, f2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(eve.d0(822083583, 7, -1));
        textView3.setText(md6.M0(2131752024, null));
        textView3.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 16.0f);
        final byte b4 = 3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: qz7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                j8b j8bVar2 = j8bVar;
                switch (b32) {
                    case 0:
                        if (!j8bVar2.h1) {
                            if (!j8bVar2.a2) {
                                if (!j8bVar2.o0) {
                                    Runnable runnable = j8bVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    j8bVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                j8bVar2.m0(true);
                                break;
                            }
                        } else {
                            j8bVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        l08 l08Var2 = j8bVar2.s0;
                        if (l08Var2 != null && (l08Var2.getCurrentBrush() instanceof w11)) {
                            l08Var2.b();
                            j8bVar2.O0.setSelectedIndex(1);
                            j8bVar2.s((x11) x11.a.get(0));
                            break;
                        } else {
                            j8bVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        l08 l08Var3 = j8bVar2.s0;
                        yff yffVar2 = j8bVar2.h0;
                        if (yffVar2.a()) {
                            if (l08Var3 != null && (l08Var3.getCurrentBrush() instanceof w11)) {
                                l08Var3.b();
                                j8bVar2.O0.setSelectedIndex(1);
                                j8bVar2.s((x11) x11.a.get(0));
                            }
                            if (l08Var3 != null) {
                                l08Var3.a();
                            }
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            j8bVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        y34 y34Var = j8bVar2.n0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (j8bVar2.a2) {
                            j8bVar2.m0(false);
                        }
                        j8bVar2.v0(j8bVar2.n0);
                        j8bVar2.x0(null, true);
                        break;
                    default:
                        j8bVar2.x0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        a08Var.addView(textView3, f2i.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(eve.d0(822083583, 7, -1));
        textView4.setText(md6.M0(2131751277, null));
        textView4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(pm.o());
        textView4.setTextSize(1, 16.0f);
        final byte b5 = 4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: qz7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                j8b j8bVar2 = j8bVar;
                switch (b32) {
                    case 0:
                        if (!j8bVar2.h1) {
                            if (!j8bVar2.a2) {
                                if (!j8bVar2.o0) {
                                    Runnable runnable = j8bVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    j8bVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                j8bVar2.m0(true);
                                break;
                            }
                        } else {
                            j8bVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        l08 l08Var2 = j8bVar2.s0;
                        if (l08Var2 != null && (l08Var2.getCurrentBrush() instanceof w11)) {
                            l08Var2.b();
                            j8bVar2.O0.setSelectedIndex(1);
                            j8bVar2.s((x11) x11.a.get(0));
                            break;
                        } else {
                            j8bVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        l08 l08Var3 = j8bVar2.s0;
                        yff yffVar2 = j8bVar2.h0;
                        if (yffVar2.a()) {
                            if (l08Var3 != null && (l08Var3.getCurrentBrush() instanceof w11)) {
                                l08Var3.b();
                                j8bVar2.O0.setSelectedIndex(1);
                                j8bVar2.s((x11) x11.a.get(0));
                            }
                            if (l08Var3 != null) {
                                l08Var3.a();
                            }
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            j8bVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        y34 y34Var = j8bVar2.n0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (j8bVar2.a2) {
                            j8bVar2.m0(false);
                        }
                        j8bVar2.v0(j8bVar2.n0);
                        j8bVar2.x0(null, true);
                        break;
                    default:
                        j8bVar2.x0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        a08Var.addView(textView4, f2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        zz7 zz7Var = new zz7(j8bVar, context, e);
        this.x0 = zz7Var;
        zz7Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), 0);
        zz7Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(zz7Var, f2i.e(-1, jq7.o1, 80));
        cz7 cz7Var = new cz7(context, (s5bVar == null || s5bVar.v() || s5bVar.u || kn0Var == null) ? false : true);
        this.O0 = cz7Var;
        cz7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        cz7Var.setDelegate(this);
        cz7Var.setSelectedIndex(1);
        zz7Var.addView(cz7Var, f2i.c(48.0f, -1));
        zy7 zy7Var = new zy7(context);
        this.P0 = zy7Var;
        zy7Var.setPadding(pm.M(16.0f), 0, pm.M(8.0f), 0);
        zy7Var.setVisibility(8);
        zy7Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: rz7
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                j8b j8bVar2 = j8bVar;
                switch (b7) {
                    case 0:
                        ceb cebVar2 = j8bVar2.g1;
                        j8bVar2.z0(cebVar2);
                        r98.e(i5).j(cebVar2.c);
                        break;
                    default:
                        j8bVar2.P0.setTypeface(r98.e(i5).j);
                        break;
                }
            }
        });
        zy7Var.setAlignment(r98.e(i).g);
        zz7Var.addView(zy7Var, f2i.c(48.0f, -1));
        a08 a08Var2 = new a08(j8bVar, context);
        this.y0 = a08Var2;
        addView(a08Var2, f2i.c(-1.0f, -1));
        kz7 kz7Var = new kz7(context);
        this.Q0 = kz7Var;
        kz7Var.setVisibility(8);
        kz7Var.setOnItemClickListener(new ah4(j8bVar, (byte) 17));
        zy7Var.setTypefaceListView(kz7Var);
        a08Var2.addView(kz7Var, f2i.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(eve.u0(eve.A8, fm5Var));
        b08 b08Var = new b08(j8bVar, context);
        this.c1 = b08Var;
        b08Var.setVisibility(8);
        b08Var.setColorPalette(r98.e(i));
        b08Var.setColorListener(new lx(j8bVar, (byte) 11));
        zz7Var.addView(b08Var, f2i.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qy7 qy7Var = new qy7(context);
        this.e0 = qy7Var;
        qy7Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        qy7Var.setBackground(eve.d0(1090519039, 1, -1));
        zz7Var.addView(qy7Var, f2i.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        qy7Var.setOnClickListener(new View.OnClickListener() { // from class: qz7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                j8b j8bVar2 = j8bVar;
                switch (b32) {
                    case 0:
                        if (!j8bVar2.h1) {
                            if (!j8bVar2.a2) {
                                if (!j8bVar2.o0) {
                                    Runnable runnable = j8bVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    j8bVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                j8bVar2.m0(true);
                                break;
                            }
                        } else {
                            j8bVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        l08 l08Var2 = j8bVar2.s0;
                        if (l08Var2 != null && (l08Var2.getCurrentBrush() instanceof w11)) {
                            l08Var2.b();
                            j8bVar2.O0.setSelectedIndex(1);
                            j8bVar2.s((x11) x11.a.get(0));
                            break;
                        } else {
                            j8bVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        l08 l08Var3 = j8bVar2.s0;
                        yff yffVar2 = j8bVar2.h0;
                        if (yffVar2.a()) {
                            if (l08Var3 != null && (l08Var3.getCurrentBrush() instanceof w11)) {
                                l08Var3.b();
                                j8bVar2.O0.setSelectedIndex(1);
                                j8bVar2.s((x11) x11.a.get(0));
                            }
                            if (l08Var3 != null) {
                                l08Var3.a();
                            }
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            j8bVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        y34 y34Var = j8bVar2.n0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (j8bVar2.a2) {
                            j8bVar2.m0(false);
                        }
                        j8bVar2.v0(j8bVar2.n0);
                        j8bVar2.x0(null, true);
                        break;
                    default:
                        j8bVar2.x0(null, true);
                        break;
                }
            }
        });
        uy7 uy7Var = new uy7(context);
        this.f0 = uy7Var;
        uy7Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        uy7Var.setBackground(eve.d0(1090519039, 1, -1));
        uy7Var.setOnClickListener(new zy4(j8bVar, context, e, (byte) 12));
        zz7Var.addView(uy7Var, f2i.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        t08 t08Var = new t08(context);
        this.H0 = t08Var;
        t08Var.setColorSwatch(cebVar);
        t08Var.setRenderView(l08Var);
        t08Var.setValueOverride(kg4Var);
        cebVar.c = kg4Var.get();
        final byte b8 = 0;
        t08Var.setOnUpdate(new Runnable() { // from class: rz7
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                j8b j8bVar2 = j8bVar;
                switch (b72) {
                    case 0:
                        ceb cebVar2 = j8bVar2.g1;
                        j8bVar2.z0(cebVar2);
                        r98.e(i5).j(cebVar2.c);
                        break;
                    default:
                        j8bVar2.P0.setTypeface(r98.e(i5).j);
                        break;
                }
            }
        });
        addView(t08Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, f2i.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pm.M(2.0f));
        y0(cebVar, null, false);
        s((x11) x11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new c08(j8bVar, d9bVar, new m55((Object) j8bVar, (Object) d9bVar, (byte) 19));
        sx3.B1 = 1;
    }

    public static void A0(wse wseVar, int i) {
        wseVar.setAlign(i);
        int i2 = 2;
        wseVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = md6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        wseVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.C0 == 2 ? this.P0 : this.O0;
    }

    private int getFrameRotation() {
        int i = this.J0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private ala getPaintingSize() {
        ala alaVar = this.l0;
        if (alaVar != null) {
            return alaVar;
        }
        ala alaVar2 = new ala(1080.0f, 1920.0f);
        this.l0 = alaVar2;
        return alaVar2;
    }

    public static boolean o0(dsb dsbVar) {
        if (dsbVar != null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if ((esbVar instanceof msb) || (esbVar instanceof isb) || (esbVar instanceof psb)) {
                    return "video/webm".equals(dsbVar.mime_type) || "video/mp4".equals(dsbVar.mime_type);
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            m08 m08Var = this.v0;
            if (i >= m08Var.getChildCount()) {
                return;
            }
            View childAt = m08Var.getChildAt(i);
            if (childAt instanceof p1b) {
                ImageReceiver imageReceiver = ((p1b) childAt).C0;
                n39 x = imageReceiver.x();
                tn l = imageReceiver.l();
                boolean z2 = !z;
                imageReceiver.y0 = z2;
                imageReceiver.x0 = z2;
                if (x != null) {
                    if (z) {
                        x.stop();
                    } else {
                        x.start();
                    }
                } else if (l != null) {
                    l.H = z;
                    if (z) {
                        l.x(false);
                        l.stop();
                    } else {
                        l.start();
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        ceb cebVar = this.g1;
        int i2 = cebVar.a;
        cebVar.a = i;
        y0(cebVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ro(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        y34 y34Var = this.n0;
        if (y34Var instanceof wse) {
            ((wse) y34Var).setType(i);
        }
        r98 e = r98.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(y34 y34Var) {
        boolean z = y34Var instanceof gd1;
        t08 t08Var = this.H0;
        if (z) {
            t08Var.b(0.3f, 1.1f);
        } else {
            t08Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, f2i.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(md6.M0(2131746809, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = eve.c6;
        fm5 fm5Var = this.m1;
        fwe.R(textView2, eve.d0(eve.u0(i, fm5Var), 7, -1), null, fwe.M(i), fm5Var);
        this.L0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.L0.setTextColor(-1);
        final byte b2 = 1;
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(pm.o());
        this.L0.setSingleLine();
        final byte b3 = 2;
        this.L0.setOnClickListener(new View.OnClickListener(this) { // from class: mz7
            public final /* synthetic */ q08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                q08 q08Var = this.b;
                switch (b4) {
                    case 0:
                        q08Var.t0();
                        break;
                    case 1:
                        q08Var.L0(2);
                        if (!(q08Var.n0 instanceof wse)) {
                            q08Var.V1 = true;
                            q08Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!q08Var.o0) {
                            q08Var.L0(0);
                            break;
                        } else {
                            q08Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.L0, f2i.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(md6.M0(2131746808, null).toUpperCase());
        fwe.R(this.M0, eve.d0(eve.u0(i, fm5Var), 7, -1), null, fwe.M(i), fm5Var);
        this.M0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: mz7
            public final /* synthetic */ q08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                q08 q08Var = this.b;
                switch (b4) {
                    case 0:
                        q08Var.t0();
                        break;
                    case 1:
                        q08Var.L0(2);
                        if (!(q08Var.n0 instanceof wse)) {
                            q08Var.V1 = true;
                            q08Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!q08Var.o0) {
                            q08Var.L0(0);
                            break;
                        } else {
                            q08Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(pm.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, f2i.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(md6.M0(2131746807, null).toUpperCase());
        fwe.R(this.N0, eve.d0(eve.u0(i, fm5Var), 7, -1), null, fwe.M(i), fm5Var);
        this.N0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(pm.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: mz7
            public final /* synthetic */ q08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                q08 q08Var = this.b;
                switch (b4) {
                    case 0:
                        q08Var.t0();
                        break;
                    case 1:
                        q08Var.L0(2);
                        if (!(q08Var.n0 instanceof wse)) {
                            q08Var.V1 = true;
                            q08Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!q08Var.o0) {
                            q08Var.L0(0);
                            break;
                        } else {
                            q08Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.N0, f2i.p(0, -2, 1.0f, 16));
    }

    @Override // w34
    public final void A(y34 y34Var) {
        I0(false);
        G0(y34Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, m08] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        zlf zlfVar;
        float f;
        y34 y34Var;
        y34 y34Var2;
        iw3[] iw3VarArr;
        y34 y34Var3;
        ArrayList arrayList = this.w1;
        if (arrayList == null) {
            return;
        }
        s5b s5bVar = this.v1;
        this.v1 = null;
        this.w1 = null;
        int size = arrayList.size();
        boolean z = false;
        gd1 gd1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.v0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            zlf zlfVar2 = (zlf) arrayList.get(i2);
            byte b = zlfVar2.a;
            if (b == 11) {
                if (gd1Var != null) {
                    gd1Var.u(zlfVar2.V, zlfVar2.W, zlfVar2.j, zlfVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    gd1 Y = Y();
                    Y.setType(zlfVar2.b);
                    Y.setTypeface(zlfVar2.n);
                    Y.setBaseFontSize(zlfVar2.m);
                    A0(Y, zlfVar2.p);
                    ceb swatch = Y.getSwatch();
                    swatch.a = zlfVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(zlfVar2.V, zlfVar2.W, zlfVar2.j, zlfVar2.X);
                    f = 1.0f;
                    i = i2;
                    gd1Var = Y;
                    y34Var3 = Y;
                    zlfVar = zlfVar2;
                    y34Var = y34Var3;
                }
            } else if (b == 0) {
                k08 e0 = e0(zlfVar2.B, zlfVar2.C);
                if ((zlfVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = zlfVar2.q;
                layoutParams.height = zlfVar2.r;
                f = 1.0f;
                i = i2;
                y34Var3 = e0;
                zlfVar = zlfVar2;
                y34Var = y34Var3;
            } else {
                if (b == 1) {
                    wse f0 = f0(z);
                    f0.setType(zlfVar2.b);
                    f0.setTypeface(zlfVar2.n);
                    f0.setBaseFontSize(zlfVar2.m);
                    SpannableString spannableString = new SpannableString(zlfVar2.j);
                    ArrayList arrayList2 = zlfVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        ylf ylfVar = (ylf) r3.get(r6);
                        Object obj = r3;
                        pn pnVar = new pn(ylfVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = ylfVar.offset;
                        spannableString.setSpan(pnVar, i3, ylfVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = lw3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (iw3VarArr = (iw3[]) ((Spanned) m).getSpans(0, m.length(), iw3.class)) != null) {
                        for (iw3 iw3Var : iw3VarArr) {
                            iw3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, zlfVar2.p);
                    ceb swatch2 = f0.getSwatch();
                    swatch2.a = zlfVar2.l;
                    f0.setSwatch(swatch2);
                    y34Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        ic8 b0 = b0(zlfVar2.j, false);
                        b0.M0 = zlfVar2.u;
                        b0.G0 = false;
                        if ((zlfVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((zlfVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = zlfVar2.q;
                        layoutParams2.height = zlfVar2.r;
                        y34Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = s5bVar.v;
                        boolean z2 = s5bVar.K;
                        this.V1 = true;
                        f = 1.0f;
                        zlfVar = zlfVar2;
                        y34 j08Var = new j08(this, getContext(), V(), arrayList3, this.K1, z2, this.L1);
                        j08Var.setDelegate(this);
                        r15.addView(j08Var);
                        W();
                        if (zlfVar.q > 0 && zlfVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = j08Var.getLayoutParams();
                            layoutParams3.width = zlfVar.q;
                            layoutParams3.height = zlfVar.r;
                        }
                        y34Var = j08Var;
                    } else {
                        zlfVar = zlfVar2;
                        f = 1.0f;
                        if (b == 3) {
                            of6 a0 = a0(zlfVar.O, zlfVar.N);
                            int i4 = zlfVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(zlfVar.b);
                            y34Var = a0;
                        } else {
                            if (b == 8) {
                                w5g w5gVar = zlfVar.P;
                                if (w5gVar != null) {
                                    y5g g0 = g0(w5gVar);
                                    int i5 = zlfVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(zlfVar.b);
                                    y34Var = g0;
                                }
                            } else if (b == 7) {
                                a86 Z = Z(zlfVar.a0);
                                p76 p76Var = Z.v0;
                                int i6 = zlfVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = p76Var.e();
                                int i7 = p76Var.h;
                                int i8 = p76Var.f;
                                if (e) {
                                    p76Var.setPreviewType(zlfVar.b);
                                }
                                byte b2 = zlfVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    p76Var.d();
                                    zlfVar.q = ((int) Math.ceil(p76Var.e0)) + i8 + i8;
                                    zlfVar.r = ((int) Math.ceil(p76Var.f0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.y1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    y34Var = Z;
                                }
                            } else if (b == 4) {
                                a59 c0 = c0(false);
                                c0.s(a69.e(zlfVar.N.reaction), false);
                                if (zlfVar.N.flipped) {
                                    c0.r(false);
                                }
                                y34Var = c0;
                                if (zlfVar.N.dark) {
                                    c0.q(false);
                                    y34Var = c0;
                                }
                            } else if (b == 5 && s5bVar.o0 != null) {
                                np9 d0 = d0(s5bVar.p0, false);
                                e9b e9bVar = ((j8b) this).k2;
                                u8b u8bVar = e9bVar.b1;
                                if (u8bVar != null) {
                                    u8bVar.x = d0;
                                    aof aofVar = u8bVar.y;
                                    if (aofVar != null) {
                                        aofVar.z0(d0.z0);
                                    }
                                }
                                v8b v8bVar = e9bVar.g1;
                                if (v8bVar != null) {
                                    v8bVar.setHasRoundVideo(true);
                                }
                                y34Var = d0;
                                if ((zlfVar.b & 2) != 0) {
                                    boolean z3 = !d0.w0;
                                    d0.w0 = z3;
                                    d0.x0.g(z3, true);
                                    d0.invalidate();
                                    y34Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                zlfVar = zlfVar2;
                f = 1.0f;
                y34Var = y34Var2;
            }
            y34Var.setX((zlfVar.c * this.x1) - (((f - zlfVar.v) * zlfVar.q) / 2.0f));
            y34Var.setY((zlfVar.d * this.y1) - (((f - zlfVar.v) * zlfVar.r) / 2.0f));
            y34Var.setPosition(new PointF((zlfVar.q / 2.0f) + y34Var.getX(), (zlfVar.r / 2.0f) + y34Var.getY()));
            y34Var.setScale(zlfVar.v);
            y34Var.setRotation((float) (((-zlfVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            eoa eoaVar = this.i1;
            if (eoaVar != null) {
                eoaVar.d();
            }
            eoa eoaVar2 = new eoa(new jl4(z ? 0.0f : 1000.0f));
            this.i1 = eoaVar2;
            foa foaVar = new foa();
            foaVar.i = z ? 1000.0f : 0.0f;
            foaVar.b(1250.0f);
            foaVar.a(1.0f);
            eoaVar2.m = foaVar;
            byte b = 0;
            final boolean[] zArr = {this.u1.c() || this.d2 > 0};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new gt3() { // from class: nz7
                @Override // gt3
                public final void a(eoa eoaVar3, float f, float f2) {
                    float f3;
                    q08 q08Var = q08.this;
                    zz7 zz7Var = q08Var.x0;
                    float f4 = f / 1000.0f;
                    q08Var.j1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(q08Var.j1, 0.25f) * pm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(q08Var.j1, 0.25f) / 0.25f));
                    b08 b08Var = q08Var.c1;
                    float f6 = q08Var.j1;
                    boolean z2 = z;
                    b08Var.K1(z2, f6);
                    uy7 uy7Var = q08Var.f0;
                    uy7Var.setProgress(q08Var.j1);
                    qy7 qy7Var = q08Var.e0;
                    qy7Var.setProgress(q08Var.j1);
                    q08Var.A0.setTranslationY(pm.M(32.0f) * q08Var.j1);
                    AnimatorSet animatorSet = q08Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = q08Var.j1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        uy7Var.setAlpha(pm.V1(f8, f3, f7));
                        qy7Var.setAlpha(pm.V1(f8, z2 ? 1.0f : 0.0f, f7));
                        zz7Var.setTranslationY(translationY - ((pm.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    zz7Var.invalidate();
                    if (viewGroup == q08Var.P0) {
                        q08Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new oz7(this, z, b));
            this.i1.h();
            if (z) {
                b08 b08Var = this.c1;
                b08Var.setVisibility(0);
                b08Var.setSelectedColorIndex(r98.e(this.l1).d());
            }
        }
    }

    @Override // xy7
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        zy7 zy7Var = this.P0;
        c08 c08Var = this.u1;
        byte b = 1;
        if (i == 1) {
            d24 d24Var = this.Z1;
            boolean z = d24Var != null && d24Var.getVisibility() == 0;
            d24 d24Var2 = this.Z1;
            d9b d9bVar = this.s1;
            if (d24Var2 != null && d24Var2.g1 != yhf.w0) {
                d9bVar.removeView(d24Var2);
                d24Var2 = null;
                this.Z1 = null;
            }
            if (d24Var2 == null) {
                d24 d24Var3 = new d24(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = d24Var3;
                d24Var3.z2 = false;
                d24Var3.Y0 = true;
                d24Var3.setVisibility(8);
                if (pm.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new vm7(this, b));
                d9bVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            d24 d24Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (pm.S1()) {
                    this.f2 = pm.M(150.0f);
                } else {
                    this.f2 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (pm.S1()) {
                    i2 = pm.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = rd7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = pm.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = d9bVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d24Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            d24Var4.setLayoutParams(layoutParams);
            if (!pm.E && !pm.S1()) {
                y34 y34Var = this.n0;
                if (y34Var instanceof wse) {
                    pm.x1(((wse) y34Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            c08Var.a();
            requestLayout();
            wy1 emojiButton = zy7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(uy1.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new lz7(this, b));
                    ofFloat.addListener(new g08(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            wy1 emojiButton2 = zy7Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(uy1.e, true);
            }
            d24 d24Var5 = this.Z1;
            if (d24Var5 != null) {
                this.a2 = false;
                if (pm.D || pm.E) {
                    d24Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                c08Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(a86 a86Var) {
        h6b h6bVar = new h6b(getContext(), this.m1, this.M1, new m55((Object) this, (Object) a86Var, (byte) 21));
        if (a86Var != null) {
            o76 o76Var = a86Var.z0;
            h6bVar.W1 = true;
            qu3 qu3Var = h6bVar.T1;
            qu3 qu3Var2 = h6bVar.S1;
            if (o76Var != null) {
                h6bVar.a2 = o76Var.d;
                h6bVar.b2 = false;
                qu3Var2.setText(o76Var.c);
                qu3Var.setText(o76Var.b);
                h6bVar.g2 = !TextUtils.isEmpty(o76Var.b);
                h6bVar.h2 = o76Var.f;
                h6bVar.i2 = o76Var.e;
            } else {
                qu3Var2.setText("");
                qu3Var.setText("");
                h6bVar.h2 = true;
                h6bVar.i2 = false;
            }
            String M0 = md6.M0(2131744020, null);
            e61 e61Var = h6bVar.V1;
            e61Var.i(M0, false, true);
            d74 d74Var = h6bVar.R1;
            if (d74Var != null) {
                d74Var.O(false);
            }
            e61Var.setEnabled(h6bVar.W0(qu3Var2.getText().toString()));
            h6bVar.W1 = false;
        }
        h6bVar.setOnDismissListener(new yz7(this, (byte) 1));
        h6bVar.show();
        s0(true);
    }

    public final void F0(of6 of6Var, qjf qjfVar) {
        fec fecVar;
        dwb dwbVar;
        f12 f12Var = new f12(getContext(), new i08(this, qjfVar), false, true, false, this.m1);
        f12Var.g3 = new qh7((byte) 24);
        c02 c02Var = f12Var.E2;
        if (of6Var != null && (fecVar = of6Var.z0) != null && (dwbVar = fecVar.geo) != null) {
            f12Var.C4 = new double[]{dwbVar.lat, dwbVar._long};
            f12Var.S0 = true;
            c02Var.setVisibility(8);
        } else if (this.A1) {
            f12Var.A4 = this.C1;
            f12Var.B4 = this.B1;
            f12Var.S0 = true;
            c02Var.setVisibility(8);
        } else {
            f12Var.S0 = true;
            c02Var.setVisibility(8);
        }
        f12Var.setOnDismissListener(new yz7(this, (byte) 0));
        f12Var.v0();
        f12Var.show();
    }

    public final void G0(y34 y34Var) {
        byte b = 1;
        if (y34Var instanceof z47) {
            o8 o8Var = this.n1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.n1.d(true);
            return;
        }
        int[] iArr = this.Y1;
        y34Var.getLocationInWindow(iArr);
        float scaleX = y34Var.getScaleX() * y34Var.getWidth();
        m08 m08Var = this.v0;
        float scaleX2 = m08Var.getScaleX() * scaleX;
        float scaleY = m08Var.getScaleY() * y34Var.getScaleY() * y34Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new sz7(this, y34Var, b), this, 51, i, i2 - pm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, q08 q08Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            p08 p08Var = new p08(this, getContext());
            this.o1 = p08Var;
            p08Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new d7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new uz7(this));
            this.o1.setShownFromBottom(true);
        }
        p08 p08Var2 = this.o1;
        p08Var2.d0 = z;
        p08Var2.d();
        runnable.run();
        if (this.n1 == null) {
            o8 o8Var2 = new o8(this.o1, -2, -2);
            this.n1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new a7(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(pm.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(10000.0f), TLObject.FLAG_31));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(q08Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        p08 p08Var3 = this.o1;
        if (z) {
            p08Var3.setBackgroundDrawable(new nn0(new on0(this.K1, p08Var3, 5, false), measuredWidth, measuredHeight, mutate, pm.O(8.3f)));
        } else {
            p08Var3.setBackgroundDrawable(mutate);
            this.o1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.I1 != z) {
            if (z || this.F1 != null) {
                this.I1 = z;
                byte b = 0;
                if (!z) {
                    this.G1 = null;
                    if (this.F1.getReactionsWindow() != null) {
                        this.F1.getReactionsWindow().e();
                    }
                    this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new g08(this, b)).start();
                    return;
                }
                this.F1.k();
                this.F1.setVisibility(0);
                this.F1.setSelectedReaction(this.G1.getCurrentReaction());
                this.F1.getParent().bringChildToFront(this.F1);
                this.J1 = true;
                this.s1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H1, z ? 1.0f : 0.0f);
                this.F1.setTransitionProgress(this.H1);
                ofFloat.addUpdateListener(new lz7(this, (byte) 2));
                ofFloat.addListener(new ph4(this, z, (byte) 16));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q33.g);
                ofFloat.start();
            }
        }
    }

    @Override // hla, gla
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.a1 != z) {
            this.a1 = z;
            eoa eoaVar = this.b1;
            if (eoaVar != null) {
                eoaVar.d();
            }
            eoa eoaVar2 = new eoa(new jl4(z ? 0.0f : 1000.0f));
            this.b1 = eoaVar2;
            foa foaVar = new foa();
            foaVar.i = z ? 1000.0f : 0.0f;
            foaVar.b(1250.0f);
            foaVar.a(1.0f);
            eoaVar2.m = foaVar;
            if (z) {
                kz7 kz7Var = this.Q0;
                kz7Var.setAlpha(0.0f);
                kz7Var.setVisibility(0);
            }
            this.b1.b(new d30(this, (byte) 8));
            this.b1.a(new oz7(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(y34 y34Var) {
        float f;
        float f2;
        op6 op6Var = this.j0;
        float f3 = op6Var != null ? 200.0f / op6Var.c : 200.0f;
        float f4 = 0.2f;
        if (y34Var != null) {
            PointF position = y34Var.getPosition();
            float min = Math.min(y34Var.getHeight(), y34Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = op6Var != null ? 100.0f / op6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                m08 m08Var = this.v0;
                if (i2 >= m08Var.getChildCount()) {
                    break;
                }
                View childAt = m08Var.getChildAt(i2);
                if (!(childAt instanceof y34) || (childAt instanceof z47)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((y34) childAt).getPosition();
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
        if (this.C0 == i || this.D0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.C0;
        ViewGroup viewGroup = this.P0;
        ViewGroup viewGroup2 = this.O0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.D0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.l1;
        r98 e = r98.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = r98.e(i3).c();
        ceb cebVar = this.g1;
        cebVar.a = c;
        this.P1 = i != 2;
        y0(cebVar, null, false);
        this.P1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.F0 = duration;
        duration.setInterpolator(q33.f);
        this.F0.addUpdateListener(new vl(this, viewGroup3, viewGroup4, (byte) 3));
        this.F0.addListener(new oq1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.F0.start();
    }

    public final void M0() {
        c08 c08Var = this.u1;
        zy7 zy7Var = this.P0;
        if (zy7Var != null) {
            if (c08Var.c()) {
                zy7Var.a(R.drawable.input_smile);
            } else if (this.a2) {
                zy7Var.a(R.drawable.input_keyboard);
            } else {
                zy7Var.a(R.drawable.msg_add);
            }
        }
        boolean z = c08Var.c() || this.a2;
        boolean z2 = !z;
        pm.T3(1.0f, this.U0, z2, false);
        pm.T3(1.0f, this.R0, z2, false);
        pm.T3(1.0f, this.W0, z, false);
        pm.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        y34 y34Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        c08 c08Var = this.u1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!c08Var.c() || c08Var.d) && this.d2 <= 0) || (y34Var = this.n0) == null) ? 0.0f : view.getScaleY() * (-(y34Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(q33.h);
        this.O1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        byte b = 1;
        if (this.n0 instanceof wse) {
            c08 c08Var = this.u1;
            if ((c08Var.c() || this.d2 > 0) && !c08Var.d) {
                z = true;
                View view = this.B0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new hu7(this, z, b)).start();
            }
        }
        z = false;
        View view2 = this.B0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new hu7(this, z, b)).start();
    }

    @Override // fla
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > pm.M(50.0f) && this.b2 && !pm.E && !pm.S1()) {
            if (z) {
                this.g2 = i;
                rd7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                rd7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        c08 c08Var = this.u1;
        if (z4) {
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + (z ? this.g2 : this.f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = pm.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                c08Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        y34 y34Var = this.n0;
        if (y34Var instanceof wse) {
            z2 = ((wse) y34Var).getEditText().isFocused() && c08Var.c();
            this.b2 = z2;
        } else {
            this.b2 = false;
            z2 = false;
        }
        if (z2 && this.a2) {
            D0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z5 && !this.a2) {
            this.d2 = 0;
            c08Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.b2 && this.d2 > 0 && this.e2) {
            this.e2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new qo7(this, view, (byte) 18)).start();
    }

    public final PointF V() {
        m08 m08Var = this.v0;
        int measuredWidth = m08Var.getMeasuredWidth();
        int measuredHeight = m08Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.C1;
        m08 m08Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i >= m08Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = m08Var.getChildAt(i);
                boolean z3 = childAt instanceof wse;
                int i2 = this.l1;
                if (z3) {
                    CharSequence text = ((wse) childAt).getText();
                    if (text instanceof Spanned) {
                        for (pn pnVar : (pn[]) ((Spanned) text).getSpans(0, text.length(), pn.class)) {
                            dsb dsbVar = pnVar.document;
                            if (dsbVar == null) {
                                dsbVar = en.e(i2, pnVar.getDocumentId());
                            }
                            if (dsbVar != null) {
                                en.g(i2).e(dsbVar);
                            }
                            sc4.I(i2);
                            if (s5b.u(dsbVar, sc4.M(dsbVar, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof p1b) {
                    dsb sticker = ((p1b) childAt).getSticker();
                    sc4.I(i2);
                    if (s5b.u(sticker, sc4.M(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof np9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < m08Var.getChildCount(); i3++) {
            View childAt2 = m08Var.getChildAt(i3);
            if (childAt2 instanceof y34) {
                ((y34) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        fwe.X(textView, eve.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final gd1 Y() {
        ala paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        gd1 gd1Var = new gd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new ceb(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        tz7 tz7Var = new tz7(this, (byte) 2);
        gd1Var.B0 = (int) (0.5f * f);
        gd1Var.C0 = (int) (f * 2.0f);
        gd1Var.D0 = tz7Var;
        final byte b = 1;
        gd1Var.E0 = true;
        gd1Var.setStickyX(2);
        gd1Var.setDelegate(this);
        gd1Var.setMaxWidth(this.x1 - pm.M(32.0f));
        gd1Var.setTypeface(r98.e(this.l1).j);
        gd1Var.setType(3);
        bd1 bd1Var = this.Q1;
        if (bd1Var != null) {
            bd1Var.b(gd1Var);
        } else {
            final d08 d08Var = this.S1;
            Objects.requireNonNull(d08Var);
            gd1Var.setPositionProvider(new ws7(d08Var, (byte) 6));
            final byte b2 = 0;
            gd1Var.setOnEditing(new xjf() { // from class: xz7
                @Override // xjf
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            d08Var.c(((Boolean) obj).booleanValue());
                            break;
                        default:
                            d08Var.O(((Long) obj).longValue());
                            break;
                    }
                }
            });
            gd1Var.setOnSeek(new xjf() { // from class: xz7
                @Override // xjf
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            d08Var.c(((Boolean) obj).booleanValue());
                            break;
                        default:
                            d08Var.O(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.v0.addView(gd1Var, f2i.c(-2.0f, -2));
        A0(gd1Var, 1);
        W();
        op6 op6Var = this.j0;
        if (op6Var != null) {
            gd1Var.j(1.0f / op6Var.c);
            gd1Var.f(-(op6Var.k + op6Var.d));
        }
        return gd1Var;
    }

    public final a86 Z(o76 o76Var) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m08 m08Var = this.v0;
        float measuredWidth = m08Var.getMeasuredWidth() <= 0 ? this.x1 : m08Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - pm.M(58.0f);
        a86 a86Var = new a86(getContext(), K0, this.l1, o76Var, measuredWidth / 360.0f, M);
        if (K0.x == m08Var.getMeasuredWidth() / 2.0f) {
            a86Var.setStickyX(2);
        }
        if (K0.y == m08Var.getMeasuredHeight() / 2.0f) {
            a86Var.setStickyY(2);
        }
        ceb cebVar = this.g1;
        if (cebVar != null && (i = cebVar.a) != -47814) {
            a86Var.setColor(i);
        }
        a86Var.setDelegate(this);
        a86Var.setMaxWidth(M);
        m08Var.addView(a86Var, f2i.c(-2.0f, -2));
        W();
        op6 op6Var = this.j0;
        if (op6Var != null) {
            a86Var.j(1.0f / op6Var.c);
            a86Var.f(-(op6Var.k + op6Var.d));
        }
        return a86Var;
    }

    @Override // bz7, xy7
    public final void a() {
        C0(true);
    }

    public final of6 a0(fec fecVar, m8c m8cVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m08 m08Var = this.v0;
        float measuredWidth = m08Var.getMeasuredWidth() <= 0 ? this.x1 : m08Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - pm.M(58.0f);
        of6 of6Var = new of6(getContext(), K0, this.l1, fecVar, m8cVar, measuredWidth / 240.0f, M);
        if (K0.x == m08Var.getMeasuredWidth() / 2.0f) {
            of6Var.setStickyX(2);
        }
        if (K0.y == m08Var.getMeasuredHeight() / 2.0f) {
            of6Var.setStickyY(2);
        }
        ceb cebVar = this.g1;
        if (cebVar != null && (i = cebVar.a) != -47814) {
            of6Var.setColor(i);
        }
        of6Var.setDelegate(this);
        of6Var.setMaxWidth(M);
        m08Var.addView(of6Var, f2i.c(-2.0f, -2));
        W();
        op6 op6Var = this.j0;
        if (op6Var != null) {
            of6Var.j(1.0f / op6Var.c);
            of6Var.f(-(op6Var.k + op6Var.d));
        }
        return of6Var;
    }

    @Override // gla, xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A8));
        hashSet.add(Integer.valueOf(eve.b5));
        hashSet.add(Integer.valueOf(eve.d5));
        hashSet.add(Integer.valueOf(eve.l5));
        hashSet.add(Integer.valueOf(eve.tf));
        hashSet.add(Integer.valueOf(eve.wf));
        hashSet.add(Integer.valueOf(eve.zf));
        hashSet.add(Integer.valueOf(eve.Df));
        hashSet.add(Integer.valueOf(eve.yf));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.vi));
        hashSet.add(Integer.valueOf(eve.oi));
        hashSet.add(Integer.valueOf(eve.ni));
        hashSet.add(Integer.valueOf(eve.pi));
        hashSet.add(Integer.valueOf(eve.qi));
        hashSet.add(Integer.valueOf(eve.vf));
        hashSet.add(Integer.valueOf(eve.uf));
        hashSet.add(Integer.valueOf(eve.U6));
    }

    @Override // xy7
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final ic8 b0(String str, boolean z) {
        float f;
        ala alaVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            xc4.g(e, true);
            f = 1.0f;
        }
        m08 m08Var = this.v0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.x1, m08Var.getMeasuredWidth()) * 0.5d);
            alaVar = new ala(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, m08Var.getMeasuredHeight()) * 0.5d);
            alaVar = new ala(f * floor2, floor2);
        }
        ala alaVar2 = alaVar;
        Pair P0 = pm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = alaVar2.a;
            alaVar2.a = alaVar2.b;
            alaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        ic8 ic8Var = new ic8(context, V, alaVar2, str, intValue);
        ic8Var.setDelegate(this);
        m08Var.addView(ic8Var);
        W();
        return ic8Var;
    }

    @Override // xy7
    public final void c(int i) {
        y34 y34Var = this.n0;
        if (y34Var instanceof wse) {
            A0((wse) y34Var, i);
            r98 e = r98.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final a59 c0(boolean z) {
        String str;
        ala alaVar = new ala(pm.M(106.0f), pm.M(106.0f));
        PointF V = V();
        m08 m08Var = this.v0;
        if (m08Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < m08Var.getChildCount(); i++) {
                    View childAt = m08Var.getChildAt(i);
                    if (o3i.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < pm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (m08Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (m08Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, m08Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, m08Var.getMeasuredHeight(), 0.0f);
            }
        }
        a59 a59Var = new a59(getContext(), V);
        a59Var.w0 = new l7b(a59Var);
        a59Var.x0 = new l7b(a59Var);
        a59Var.y0 = new x49(a59Var);
        a59Var.z0 = new x49(a59Var);
        un unVar = new un(a59Var);
        a59Var.B0 = unVar;
        un unVar2 = new un(a59Var);
        a59Var.C0 = unVar2;
        a59Var.E0 = 1.0f;
        a59Var.v0 = alaVar;
        unVar2.f(true, 1.0f);
        unVar.f(true, 1.0f);
        ArrayList arrayList = ut6.e0(yhf.w0).h;
        x49 x49Var = a59Var.y0;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                str = ((tfb) arrayList.get(0)).reaction;
                break;
            }
            if (((tfb) arrayList.get(i2)).title.equals("Red Heart")) {
                str = ((tfb) arrayList.get(i2)).reaction;
                break;
            }
            i2++;
        }
        a69 c = a69.c(str);
        a59Var.A0 = c;
        x49Var.e(c);
        a59Var.k();
        a59Var.setDelegate(this);
        m08Var.addView(a59Var);
        W();
        if (z) {
            u0(a59Var);
            w0(a59Var);
        }
        return a59Var;
    }

    public final np9 d0(String str, boolean z) {
        this.V1 = true;
        this.X1 = true;
        h0();
        m08 m08Var = this.v0;
        int measuredWidth = m08Var.getMeasuredWidth();
        m08Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        ala alaVar = new ala(floor, floor);
        np9 np9Var = new np9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - pm.M(16.0f), (alaVar.b / 2.0f) + pm.M(72.0f)), alaVar, str);
        np9Var.setDelegate(this);
        m08Var.addView(np9Var);
        W();
        byte b = 0;
        if (z) {
            u0(np9Var);
            post(new vz7(this, np9Var, b));
        }
        this.X1 = false;
        return np9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        op6 op6Var;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (op6Var = this.j0) != null) {
            canvas.save();
            r1 = this.r0 ? 0 : pm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = op6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * op6Var.e)) / op6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * op6Var.f)) / op6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pm.M(48.0f))) - scaleY) / 2.0f) + pm.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final k08 e0(dsb dsbVar, Object obj) {
        float f;
        for (int i = 0; i < dsbVar.attributes.size() && !(dsbVar.attributes.get(i) instanceof msb); i++) {
        }
        float f2 = 0.75f;
        op6 op6Var = this.j0;
        if (op6Var != null) {
            f = -(op6Var.k + op6Var.d);
            f2 = 0.75f / op6Var.c;
        } else {
            f = 0.0f;
        }
        f06 f06Var = new f06(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        k08 k08Var = new k08(context, f06Var.a, f06Var.c, f06Var.b, new ala(floor, floor), dsbVar, obj);
        boolean P4 = n57.P4(dsbVar);
        ImageReceiver imageReceiver = k08Var.C0;
        if (P4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.k0(12);
        k08Var.setDelegate(this);
        this.v0.addView(k08Var);
        W();
        return k08Var;
    }

    public final wse f0(boolean z) {
        ala paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        wse wseVar = new wse(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        tz7 tz7Var = new tz7(this, (byte) 0);
        wseVar.B0 = (int) (0.5f * f);
        wseVar.C0 = (int) (f * 2.0f);
        wseVar.D0 = tz7Var;
        float f2 = K0.x;
        m08 m08Var = this.v0;
        if (f2 == m08Var.getMeasuredWidth() / 2.0f) {
            wseVar.setStickyX(2);
        }
        if (K0.y == m08Var.getMeasuredHeight() / 2.0f) {
            wseVar.setStickyY(2);
        }
        wseVar.setDelegate(this);
        wseVar.setMaxWidth(this.x1 - pm.M(32.0f));
        int i = this.l1;
        wseVar.setTypeface(r98.e(i).j);
        wseVar.setType(r98.e(i).h);
        m08Var.addView(wseVar, f2i.c(-2.0f, -2));
        W();
        op6 op6Var = this.j0;
        if (op6Var != null) {
            wseVar.j(1.0f / op6Var.c);
            wseVar.f(-(op6Var.k + op6Var.d));
        }
        if (z) {
            u0(wseVar);
            wseVar.q();
            x0(wseVar, false);
            wseVar.getFocusedView().requestFocus();
            pm.J3(wseVar.getFocusedView());
            this.o0 = true;
            int i2 = r98.e(i).g;
            zy7 zy7Var = this.P0;
            zy7Var.d(i2, true);
            zy7Var.setOutlineType(r98.e(i).h);
        }
        return wseVar;
    }

    public final y5g g0(w5g w5gVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m08 m08Var = this.v0;
        float measuredWidth = m08Var.getMeasuredWidth() <= 0 ? this.x1 : m08Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - pm.M(58.0f);
        y5g y5gVar = new y5g(getContext(), K0, this.l1, w5gVar, measuredWidth / 240.0f, M);
        if (K0.x == m08Var.getMeasuredWidth() / 2.0f) {
            y5gVar.setStickyX(2);
        }
        if (K0.y == m08Var.getMeasuredHeight() / 2.0f) {
            y5gVar.setStickyY(2);
        }
        ceb cebVar = this.g1;
        if (cebVar != null && (i = cebVar.a) != -47814) {
            y5gVar.setColor(i);
        }
        y5gVar.setDelegate(this);
        y5gVar.setMaxWidth(M);
        m08Var.addView(y5gVar, f2i.c(-2.0f, -2));
        W();
        op6 op6Var = this.j0;
        if (op6Var != null) {
            y5gVar.j(1.0f / op6Var.c);
            y5gVar.f(-(op6Var.k + op6Var.d));
        }
        return y5gVar;
    }

    public int getAdditionalBottom() {
        return pm.M(24.0f);
    }

    public int getAdditionalTop() {
        return pm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.s0.c(true, false);
    }

    public View getBottomLayout() {
        return this.x0;
    }

    public View getCancelView() {
        return this.e0;
    }

    public float getCropRotation() {
        op6 op6Var = this.j0;
        if (op6Var != null) {
            return op6Var.d + op6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public View getEntitiesView() {
        return this.v0;
    }

    public long getLcm() {
        return this.K0.longValue();
    }

    public List<hzb> getMasks() {
        pn[] pnVarArr;
        m08 m08Var = this.v0;
        int childCount = m08Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = m08Var.getChildAt(i);
            if (childAt instanceof p1b) {
                dsb sticker = ((p1b) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                izb izbVar = new izb((byte) 0);
                izbVar.id = sticker.id;
                izbVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                izbVar.file_reference = bArr;
                if (bArr == null) {
                    izbVar.file_reference = new byte[0];
                }
                arrayList.add(izbVar);
            } else if (childAt instanceof wse) {
                CharSequence text = ((wse) childAt).getText();
                if ((text instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) text).getSpans(0, text.length(), pn.class)) != null) {
                    for (pn pnVar : pnVarArr) {
                        if (pnVar != null) {
                            dsb dsbVar = pnVar.document;
                            if (dsbVar == null) {
                                dsbVar = en.e(this.l1, pnVar.getDocumentId());
                            }
                            if (dsbVar != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                izb izbVar2 = new izb((byte) 0);
                                izbVar2.id = dsbVar.id;
                                izbVar2.access_hash = dsbVar.access_hash;
                                byte[] bArr2 = dsbVar.file_reference;
                                izbVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    izbVar2.file_reference = new byte[0];
                                }
                                arrayList.add(izbVar2);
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
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public jb9 getRenderView() {
        return this.s0;
    }

    public y34 getSelectedEntity() {
        return this.n0;
    }

    public View getSelectionEntitiesView() {
        return this.u0;
    }

    public View getTextDimView() {
        return this.B0;
    }

    public View getTopLayout() {
        return this.w0;
    }

    public View getWeightChooserView() {
        return this.H0;
    }

    @Override // b9b
    public final boolean h(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        if (this.n0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.s0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            m08 m08Var = this.v0;
            if (i >= m08Var.getChildCount()) {
                return;
            }
            View childAt = m08Var.getChildAt(i);
            if (childAt instanceof np9) {
                byte b = 1;
                if (this.n0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(q33.h).withEndAction(new vz7(this, (np9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // w34
    public final boolean i(y34 y34Var) {
        return x0(y34Var, true);
    }

    public abstract void i0();

    public final z47 j0() {
        int i = 0;
        while (true) {
            m08 m08Var = this.v0;
            if (i >= m08Var.getChildCount()) {
                return null;
            }
            View childAt = m08Var.getChildAt(i);
            if (childAt instanceof z47) {
                return (z47) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, s5b s5bVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        m08 m08Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        z47 z47Var;
        t47 t47Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        a9c a9cVar;
        me2 me2Var;
        dta dtaVar;
        ImageReceiver imageReceiver3;
        ImageReceiver imageReceiver4;
        dqc dqcVar;
        float scaleX;
        boolean z9;
        boolean z10;
        float radius;
        double d;
        m8c m8cVar;
        n8c n8cVar;
        Spanned spanned;
        boolean z11;
        q08 q08Var = this;
        l08 l08Var = q08Var.s0;
        int i6 = 0;
        m08 m08Var2 = q08Var.v0;
        byte b2 = 1;
        if (z) {
            createBitmap = l08Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, m08Var2.getMeasuredWidth()), Math.max(1, m08Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                q08Var.K0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < m08Var2.getChildCount(); i++) {
                    if (m08Var2.getChildAt(i) instanceof y34) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = m08Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = m08Var2.getChildAt(i7);
                        if (childAt instanceof y34) {
                            y34 y34Var = (y34) childAt;
                            y34Var.getPosition();
                            zlf zlfVar = new zlf();
                            if (!(y34Var instanceof gd1)) {
                                if (arrayList != null) {
                                    boolean z12 = y34Var instanceof wse;
                                    int i8 = q08Var.l1;
                                    if (z12) {
                                        zlfVar.a = b2;
                                        wse wseVar = (wse) y34Var;
                                        CharSequence text = wseVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            m08Var = m08Var2;
                                            pn[] pnVarArr = (pn[]) spanned2.getSpans(i6, text.length(), pn.class);
                                            if (pnVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < pnVarArr.length) {
                                                    pn pnVar = pnVarArr[i9];
                                                    pn[] pnVarArr2 = pnVarArr;
                                                    dsb dsbVar = pnVar.document;
                                                    int i10 = i9;
                                                    if (dsbVar == null) {
                                                        dsbVar = en.e(i8, pnVar.getDocumentId());
                                                    }
                                                    if (dsbVar != null) {
                                                        en.g(i8).e(dsbVar);
                                                    }
                                                    ylf ylfVar = new ylf();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    ylfVar.document_id = pnVar.getDocumentId();
                                                    ylfVar.document = dsbVar;
                                                    ylfVar.offset = spanned2.getSpanStart(pnVar);
                                                    ylfVar.length = spanned2.getSpanEnd(pnVar) - ylfVar.offset;
                                                    sc4.I(i8);
                                                    ylfVar.b = sc4.M(dsbVar, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (dsbVar != null) {
                                                        ArrayList<qnc> arrayList2 = dsbVar.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(ylfVar.b).exists()) {
                                                            break;
                                                        }
                                                        sc4.I(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        ylfVar.b = sc4.M(dsbVar.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= dsbVar.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean W2 = n57.W2(ylfVar.document, z11);
                                                    if (W2 || o0(ylfVar.document)) {
                                                        ylfVar.d = (byte) (ylfVar.d | (W2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (n57.P4(ylfVar.document)) {
                                                        ylfVar.d = (byte) (ylfVar.d | 8);
                                                    }
                                                    zlfVar.k.add(ylfVar);
                                                    if (dsbVar != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        q08Var.K0 = q08Var.K0.multiply(valueOf).divide(q08Var.K0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    pnVarArr = pnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            m08Var = m08Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        zlfVar.j = text.toString();
                                        zlfVar.b = (byte) wseVar.getType();
                                        zlfVar.l = wseVar.getSwatch().a;
                                        zlfVar.m = wseVar.getTextSize();
                                        zlfVar.n = wseVar.getTypeface();
                                        zlfVar.p = wseVar.getAlign();
                                    } else {
                                        m08Var = m08Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (y34Var instanceof p1b) {
                                            zlfVar.a = (byte) 0;
                                            p1b p1bVar = (p1b) y34Var;
                                            ala baseSize = p1bVar.getBaseSize();
                                            zlfVar.f = baseSize.a;
                                            zlfVar.g = baseSize.b;
                                            zlfVar.B = p1bVar.getSticker();
                                            zlfVar.C = p1bVar.getParentObject();
                                            dsb sticker = p1bVar.getSticker();
                                            sc4.I(yhf.w0);
                                            zlfVar.j = sc4.M(sticker, null, true, true).getAbsolutePath();
                                            if (n57.W2(sticker, true) || o0(sticker)) {
                                                boolean W22 = n57.W2(sticker, true);
                                                zlfVar.b = (byte) (zlfVar.b | (W22 ? (byte) 1 : (byte) 4));
                                                r21 = (W22 || o0(sticker)) ? p1bVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    q08Var.K0 = q08Var.K0.multiply(valueOf2).divide(q08Var.K0.gcd(valueOf2));
                                                }
                                            }
                                            if (n57.P4(sticker)) {
                                                zlfVar.l = -1;
                                                zlfVar.b = (byte) (zlfVar.b | 8);
                                            }
                                            if (p1bVar.y0) {
                                                zlfVar.b = (byte) (zlfVar.b | 2);
                                            }
                                        } else if (y34Var instanceof ic8) {
                                            ic8 ic8Var = (ic8) y34Var;
                                            zlfVar.a = (byte) 2;
                                            ala baseSize2 = ic8Var.getBaseSize();
                                            zlfVar.f = baseSize2.a;
                                            zlfVar.g = baseSize2.b;
                                            zlfVar.j = ic8Var.q(i8);
                                            zlfVar.u = ic8Var.M0;
                                            if (ic8Var.y0) {
                                                zlfVar.b = (byte) (zlfVar.b | 2);
                                            }
                                        } else if (y34Var instanceof of6) {
                                            of6 of6Var = (of6) y34Var;
                                            gf6 gf6Var = of6Var.v0;
                                            zlfVar.a = (byte) 3;
                                            zlfVar.b = (byte) of6Var.getType();
                                            zlfVar.f = gf6Var.getWidth();
                                            zlfVar.g = gf6Var.getHeight();
                                            zlfVar.j = gf6Var.getText();
                                            zlfVar.l = of6Var.w0 ? of6Var.getColor() : 0;
                                            zlfVar.Q = gf6Var.H;
                                            zlfVar.O = of6Var.z0;
                                            m8c m8cVar2 = of6Var.A0;
                                            zlfVar.N = m8cVar2;
                                            m8cVar2.coordinates = new o8c();
                                            dsb codeEmojiDocument = gf6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                ylf ylfVar2 = new ylf();
                                                ylfVar2.document_id = codeEmojiDocument.id;
                                                ylfVar2.document = codeEmojiDocument;
                                                sc4.I(i8);
                                                ylfVar2.b = sc4.M(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean W23 = n57.W2(ylfVar2.document, true);
                                                if (W23 || o0(ylfVar2.document)) {
                                                    ylfVar2.d = (byte) (ylfVar2.d | (W23 ? (byte) 1 : (byte) 4));
                                                }
                                                zlfVar.k.add(ylfVar2);
                                            }
                                        } else if (y34Var instanceof y5g) {
                                            y5g y5gVar = (y5g) y34Var;
                                            gf6 gf6Var2 = y5gVar.v0;
                                            zlfVar.a = (byte) 8;
                                            zlfVar.b = (byte) y5gVar.getType();
                                            zlfVar.f = gf6Var2.getWidth();
                                            zlfVar.g = gf6Var2.getHeight();
                                            zlfVar.j = gf6Var2.getText();
                                            zlfVar.l = y5gVar.w0 ? y5gVar.getColor() : 0;
                                            zlfVar.Q = gf6Var2.H;
                                            zlfVar.P = y5gVar.z0;
                                            z8c z8cVar = new z8c();
                                            z8cVar.emoji = y5gVar.z0.c;
                                            z8cVar.temperature_c = Math.round(r4.d);
                                            z8cVar.color = gf6Var2.f.getColor();
                                            zlfVar.N = z8cVar;
                                            z8cVar.coordinates = new o8c();
                                            dsb codeEmojiDocument2 = gf6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                ylf ylfVar3 = new ylf();
                                                ylfVar3.document_id = codeEmojiDocument2.id;
                                                ylfVar3.document = codeEmojiDocument2;
                                                sc4.I(i8);
                                                ylfVar3.b = sc4.M(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean W24 = n57.W2(ylfVar3.document, true);
                                                if (W24 || o0(ylfVar3.document)) {
                                                    ylfVar3.d = (byte) (ylfVar3.d | (W24 ? (byte) 1 : (byte) 4));
                                                }
                                                zlfVar.k.add(ylfVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(zlfVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            zlfVar.q = view.getWidth();
                                            zlfVar.r = view.getHeight();
                                            zlfVar.f = (view.getWidth() * scaleX) / m08Var.getMeasuredWidth();
                                            zlfVar.g = (view.getHeight() * scaleY) / m08Var.getMeasuredHeight();
                                            zlfVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / m08Var.getMeasuredWidth();
                                            zlfVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / m08Var.getMeasuredHeight();
                                            zlfVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            zlfVar.y = ((view.getWidth() / 2.0f) + x) / m08Var.getMeasuredWidth();
                                            zlfVar.z = ((view.getHeight() / 2.0f) + y) / m08Var.getMeasuredHeight();
                                            zlfVar.w = zlfVar.q / m08Var.getMeasuredWidth();
                                            zlfVar.x = zlfVar.r / m08Var.getMeasuredHeight();
                                            zlfVar.v = scaleX;
                                            if (y34Var instanceof z47) {
                                                z9 = z7;
                                                if (y34Var instanceof p1b) {
                                                    float u = ((p1b) y34Var).C0.u();
                                                    float f = (zlfVar.f / 2.0f) + zlfVar.c;
                                                    float f2 = (zlfVar.g / 2.0f) + zlfVar.d;
                                                    float measuredWidth = m08Var.getMeasuredWidth() / m08Var.getMeasuredHeight();
                                                    if (u > 1.0f) {
                                                        float f3 = (zlfVar.f * measuredWidth) / u;
                                                        zlfVar.g = f3;
                                                        zlfVar.r = (int) (zlfVar.q / u);
                                                        zlfVar.d = f2 - (f3 / 2.0f);
                                                    } else if (u < 1.0f) {
                                                        float f4 = (zlfVar.g / measuredWidth) * u;
                                                        zlfVar.f = f4;
                                                        zlfVar.q = (int) (zlfVar.r * u);
                                                        zlfVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    m8c m8cVar3 = zlfVar.N;
                                                    if (m8cVar3 != null && (((z10 = y34Var instanceof of6)) || (y34Var instanceof y5g) || (y34Var instanceof a86) || (y34Var instanceof a59))) {
                                                        n8c n8cVar2 = m8cVar3.coordinates;
                                                        float f5 = zlfVar.c;
                                                        float f6 = zlfVar.f;
                                                        n8cVar2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        n8cVar2.y = ((zlfVar.g / 2.0f) + zlfVar.d) * 100.0f;
                                                        if (z10) {
                                                            gf6 gf6Var3 = ((of6) y34Var).v0;
                                                            n8cVar2.w = dja.e((gf6Var3.M << 1) * scaleX, m08Var.getMeasuredWidth(), f6, 100.0f);
                                                            zlfVar.N.coordinates.h = dja.e((gf6Var3.N << 1) * scaleY, m08Var.getMeasuredHeight(), zlfVar.g, 100.0f);
                                                        } else if (y34Var instanceof y5g) {
                                                            gf6 gf6Var4 = ((y5g) y34Var).v0;
                                                            n8cVar2.w = dja.e((gf6Var4.M << 1) * scaleX, m08Var.getMeasuredWidth(), f6, 100.0f);
                                                            zlfVar.N.coordinates.h = dja.e((gf6Var4.N << 1) * scaleY, m08Var.getMeasuredHeight(), zlfVar.g, 100.0f);
                                                        } else if (y34Var instanceof a86) {
                                                            p76 p76Var = ((a86) y34Var).v0;
                                                            n8cVar2.w = dja.e((p76Var.f << 1) * scaleX, m08Var.getMeasuredWidth(), f6, 100.0f);
                                                            zlfVar.N.coordinates.h = dja.e((p76Var.h << 1) * scaleY, m08Var.getMeasuredHeight(), zlfVar.g, 100.0f);
                                                        } else if (y34Var instanceof a59) {
                                                            a59 a59Var = (a59) y34Var;
                                                            float padding = ((a59Var.getPadding() << 1) * scaleX) / m08Var.getMeasuredWidth();
                                                            float padding2 = ((a59Var.getPadding() << 1) * scaleX) / m08Var.getMeasuredHeight();
                                                            n8c n8cVar3 = zlfVar.N.coordinates;
                                                            n8cVar3.w = (zlfVar.f - padding) * 100.0f;
                                                            n8cVar3.h = (zlfVar.g - padding2) * 100.0f;
                                                        }
                                                        zlfVar.N.coordinates.rotation = ((-zlfVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((of6) y34Var).v0.getRadius();
                                                        } else if (y34Var instanceof y5g) {
                                                            radius = ((y5g) y34Var).v0.getRadius();
                                                        } else if (y34Var instanceof a86) {
                                                            radius = ((a86) y34Var).v0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                z47 z47Var2 = (z47) y34Var;
                                                u47 u47Var = z47Var2.w0;
                                                t47 t47Var2 = z47Var2.v0;
                                                RectF rectF = pm.P;
                                                z9 = z7;
                                                double r = z47Var2.r(rectF);
                                                rectF.offset(t47Var2.getX(), t47Var2.getY());
                                                rectF.offset(u47Var.getX(), u47Var.getY());
                                                zlfVar.N.coordinates.x = (((rectF.centerX() * scaleX) + dja.w(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / m08Var.getMeasuredWidth()) * 100.0f;
                                                zlfVar.N.coordinates.y = (((rectF.centerY() * scaleY) + dja.w(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / m08Var.getMeasuredHeight()) * 100.0f;
                                                zlfVar.N.coordinates.w = ((rectF.width() * scaleX) / m08Var.getMeasuredWidth()) * 100.0f;
                                                zlfVar.N.coordinates.h = ((rectF.height() * scaleY) / m08Var.getMeasuredHeight()) * 100.0f;
                                                zlfVar.N.coordinates.rotation = ((-zlfVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            m8cVar = zlfVar.N;
                                            if (m8cVar != null && (n8cVar = m8cVar.coordinates) != null && d > 0.0d) {
                                                n8cVar.flags |= 1;
                                                n8cVar.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (y34Var instanceof a86) {
                                                a86 a86Var = (a86) y34Var;
                                                p76 p76Var2 = a86Var.v0;
                                                zlfVar.a = (byte) 7;
                                                if (p76Var2.e()) {
                                                    zlfVar.b = (byte) p76Var2.getPreviewType();
                                                } else {
                                                    zlfVar.b = (byte) a86Var.getType();
                                                }
                                                zlfVar.f = p76Var2.getWidth();
                                                zlfVar.g = p76Var2.getHeight();
                                                zlfVar.l = a86Var.y0 ? a86Var.getColor() : 0;
                                                zlfVar.Q = p76Var2.e;
                                                zlfVar.a0 = a86Var.z0;
                                                boolean z13 = p76Var2.V;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = p76Var2.a0;
                                                    if (z13 && imageReceiver5.B() && imageReceiver5.m() != null) {
                                                        uo5.z().L(new BitmapDrawable(imageReceiver5.m()), imageReceiver5.U, false);
                                                    }
                                                    o76 o76Var = zlfVar.a0;
                                                    o76Var.a |= 4;
                                                    o76Var.i = p76Var2.getPhotoSide();
                                                }
                                                x8c x8cVar = new x8c();
                                                zlfVar.N = x8cVar;
                                                o76 o76Var2 = a86Var.z0;
                                                if (o76Var2 != null) {
                                                    xcd xcdVar = o76Var2.d;
                                                    x8cVar.url = (xcdVar == null || TextUtils.isEmpty(xcdVar.url)) ? a86Var.z0.c : a86Var.z0.d.url;
                                                    zlfVar.N.coordinates = new o8c();
                                                }
                                            } else {
                                                if (y34Var instanceof a59) {
                                                    a59 a59Var2 = (a59) y34Var;
                                                    zlfVar.a = (byte) 4;
                                                    w8c w8cVar = new w8c();
                                                    zlfVar.N = w8cVar;
                                                    a69 currentReaction = a59Var2.getCurrentReaction();
                                                    if (currentReaction.f != null) {
                                                        eqc eqcVar = new eqc();
                                                        eqcVar.emoticon = currentReaction.f;
                                                        dqcVar = eqcVar;
                                                    } else {
                                                        dqc dqcVar2 = new dqc();
                                                        dqcVar2.document_id = currentReaction.g;
                                                        dqcVar = dqcVar2;
                                                    }
                                                    w8cVar.reaction = dqcVar;
                                                    zlfVar.N.dark = a59Var2.w0.a == 1;
                                                    m8c m8cVar4 = zlfVar.N;
                                                    m8cVar4.flipped = a59Var2.D0;
                                                    m8cVar4.coordinates = new o8c();
                                                } else if (y34Var instanceof np9) {
                                                    np9 np9Var = (np9) y34Var;
                                                    ala baseSize3 = np9Var.getBaseSize();
                                                    zlfVar.f = baseSize3.a;
                                                    zlfVar.g = baseSize3.b;
                                                    zlfVar.a = (byte) 5;
                                                    if (s5bVar != null) {
                                                        zlfVar.j = s5bVar.o0.getAbsolutePath();
                                                        zlfVar.R = s5bVar.r0;
                                                        long j = s5bVar.q0;
                                                        zlfVar.U = j;
                                                        float f7 = j;
                                                        zlfVar.S = (long) (s5bVar.s0 * f7);
                                                        zlfVar.T = (long) (s5bVar.t0 * f7);
                                                    }
                                                    zlfVar.b = (byte) 4;
                                                    if (np9Var.w0) {
                                                        zlfVar.b = (byte) 6;
                                                    }
                                                } else if (y34Var instanceof z47) {
                                                    z47 z47Var3 = (z47) y34Var;
                                                    t47 t47Var3 = z47Var3.v0;
                                                    ArrayList arrayList3 = z47Var3.x0;
                                                    u47 u47Var2 = z47Var3.w0;
                                                    zlfVar.a = (byte) 6;
                                                    int width = z47Var3.getWidth();
                                                    zlfVar.q = width;
                                                    zlfVar.f = width;
                                                    int height = z47Var3.getHeight();
                                                    zlfVar.r = height;
                                                    zlfVar.g = height;
                                                    n57 n57Var = arrayList3.size() > 0 ? (n57) arrayList3.get(0) : null;
                                                    if (n57Var != null && (a9cVar = n57Var.k) != null) {
                                                        b9c b9cVar = a9cVar.action;
                                                        if (b9cVar instanceof gcc) {
                                                            cwc cwcVar = ((gcc) b9cVar).gift;
                                                            v8c v8cVar = new v8c();
                                                            zlfVar.N = v8cVar;
                                                            v8cVar.slug = cwcVar.slug;
                                                            v8cVar.coordinates = new o8c();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= u47Var2.getChildCount()) {
                                                                    me2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = u47Var2.getChildAt(i14);
                                                                if (childAt2 instanceof me2) {
                                                                    me2Var = (me2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (me2Var == null || (dtaVar = me2Var.H0) == null || (imageReceiver3 = dtaVar.d) == null) {
                                                                z47Var = z47Var3;
                                                                t47Var = t47Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (s5bVar != null) {
                                                                        Matrix matrix = s5bVar.n0;
                                                                        if (s5bVar.K) {
                                                                            matrix.reset();
                                                                            if (u47Var2.getChildCount() == 1) {
                                                                                view3 = u47Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof nb2 ? ((nb2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.Q0 / Math.max(1, s5bVar.k0), imageReceiver2.R0 / Math.max(1, s5bVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.q() - ((s5bVar.k0 * max) / 2.0f), imageReceiver2.r() - ((s5bVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(t47Var.getX(), t47Var.getY());
                                                                                matrix.postTranslate(u47Var2.getX(), u47Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(z47Var.getScaleX(), z47Var.getScaleY(), z47Var.getPivotX(), z47Var.getPivotY());
                                                                                matrix.postRotate(z47Var.getRotation(), z47Var.getPivotX(), z47Var.getPivotY());
                                                                                matrix.postTranslate(z47Var.getX(), z47Var.getY());
                                                                                matrix.postScale(1.0f / m08Var.getWidth(), 1.0f / m08Var.getHeight());
                                                                                matrix.postScale(s5bVar.i0, s5bVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(zlfVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                zlfVar.q = view.getWidth();
                                                                zlfVar.r = view.getHeight();
                                                                zlfVar.f = (view.getWidth() * scaleX) / m08Var.getMeasuredWidth();
                                                                zlfVar.g = (view.getHeight() * scaleY2) / m08Var.getMeasuredHeight();
                                                                zlfVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / m08Var.getMeasuredWidth();
                                                                zlfVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / m08Var.getMeasuredHeight();
                                                                zlfVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                zlfVar.y = ((view.getWidth() / 2.0f) + x2) / m08Var.getMeasuredWidth();
                                                                zlfVar.z = ((view.getHeight() / 2.0f) + y2) / m08Var.getMeasuredHeight();
                                                                zlfVar.w = zlfVar.q / m08Var.getMeasuredWidth();
                                                                zlfVar.x = zlfVar.r / m08Var.getMeasuredHeight();
                                                                zlfVar.v = scaleX;
                                                                if (y34Var instanceof z47) {
                                                                }
                                                                m8cVar = zlfVar.N;
                                                                if (m8cVar != null) {
                                                                    n8cVar.flags |= 1;
                                                                    n8cVar.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.t0(false, false);
                                                                swc swcVar = (swc) nva.i(cwcVar.attributes, swc.class);
                                                                if (swcVar != null) {
                                                                    float M = pm.M(110.0f);
                                                                    float q = imageReceiver3.q() + me2Var.getX() + u47Var2.getX() + me2Var.C0;
                                                                    float r2 = imageReceiver3.r() + me2Var.getY() + u47Var2.getY() + me2Var.D0;
                                                                    zlf zlfVar2 = new zlf();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    zlfVar2.a = (byte) 0;
                                                                    zlfVar2.f = M;
                                                                    zlfVar2.g = M;
                                                                    dsb dsbVar2 = swcVar.document;
                                                                    zlfVar2.B = dsbVar2;
                                                                    zlfVar2.C = cwcVar;
                                                                    sc4.I(yhf.w0);
                                                                    zlfVar2.j = sc4.N(dsbVar2, true).getAbsolutePath();
                                                                    if (n57.W2(dsbVar2, true) || o0(dsbVar2)) {
                                                                        boolean W25 = n57.W2(dsbVar2, true);
                                                                        zlfVar2.b = (byte) (zlfVar2.b | (W25 ? (byte) 1 : (byte) 4));
                                                                        n39 x3 = imageReceiver4.x();
                                                                        if (x3 != null && (W25 || o0(dsbVar2))) {
                                                                            r21 = x3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            q08Var.K0 = q08Var.K0.multiply(valueOf3).divide(q08Var.K0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x4 = childAt.getX();
                                                                    float y3 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    zlfVar2.q = i15;
                                                                    zlfVar2.r = i15;
                                                                    zlfVar2.f = (M * scaleX2) / m08Var.getMeasuredWidth();
                                                                    zlfVar2.g = (M * scaleY3) / m08Var.getMeasuredHeight();
                                                                    zlfVar2.c = (childAt.getWidth() / 2.0f) + x4;
                                                                    zlfVar2.d = (childAt.getHeight() / 2.0f) + y3;
                                                                    float w = dja.w(childAt.getWidth(), 2.0f, scaleX2, q * scaleX2);
                                                                    z47Var = z47Var3;
                                                                    t47Var = t47Var3;
                                                                    view = childAt;
                                                                    double d2 = w;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double w2 = dja.w(childAt.getHeight(), 2.0f, scaleY3, r2 * scaleY3);
                                                                    zlfVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * w2)) + zlfVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * w2) + (Math.sin(rotation) * d2) + zlfVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + zlfVar2.c;
                                                                    zlfVar2.c = f9;
                                                                    zlfVar2.d = (f8 * scaleY3) + cos;
                                                                    zlfVar2.c = f9 / m08Var.getMeasuredWidth();
                                                                    zlfVar2.d /= m08Var.getMeasuredHeight();
                                                                    zlfVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    zlfVar2.v = scaleX2;
                                                                    arrayList.add(zlfVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    z47Var = z47Var3;
                                                                    t47Var = t47Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(zlfVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                zlfVar.q = view.getWidth();
                                                                zlfVar.r = view.getHeight();
                                                                zlfVar.f = (view.getWidth() * scaleX) / m08Var.getMeasuredWidth();
                                                                zlfVar.g = (view.getHeight() * scaleY22) / m08Var.getMeasuredHeight();
                                                                zlfVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / m08Var.getMeasuredWidth();
                                                                zlfVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / m08Var.getMeasuredHeight();
                                                                zlfVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                zlfVar.y = ((view.getWidth() / 2.0f) + x22) / m08Var.getMeasuredWidth();
                                                                zlfVar.z = ((view.getHeight() / 2.0f) + y22) / m08Var.getMeasuredHeight();
                                                                zlfVar.w = zlfVar.q / m08Var.getMeasuredWidth();
                                                                zlfVar.x = zlfVar.r / m08Var.getMeasuredHeight();
                                                                zlfVar.v = scaleX;
                                                                if (y34Var instanceof z47) {
                                                                }
                                                                m8cVar = zlfVar.N;
                                                                if (m8cVar != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    z47Var = z47Var3;
                                                    t47Var = t47Var3;
                                                    view = childAt;
                                                    if (n57Var != null) {
                                                        q8c q8cVar = new q8c();
                                                        zlfVar.N = q8cVar;
                                                        q8cVar.coordinates = new o8c();
                                                        ((q8c) zlfVar.N).channel = rd7.w1(i8).j1(-s5b.p(n57Var));
                                                        q8c q8cVar2 = (q8c) zlfVar.N;
                                                        Boolean C = s5b.C(n57Var);
                                                        q8cVar2.msg_id = C == null ? 0 : C.booleanValue() ? n57Var.k.fwd_from.channel_post : n57Var.j1();
                                                    } else {
                                                        q8c q8cVar3 = new q8c();
                                                        zlfVar.N = q8cVar3;
                                                        q8cVar3.coordinates = new o8c();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(zlfVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    zlfVar.q = view.getWidth();
                                                    zlfVar.r = view.getHeight();
                                                    zlfVar.f = (view.getWidth() * scaleX) / m08Var.getMeasuredWidth();
                                                    zlfVar.g = (view.getHeight() * scaleY222) / m08Var.getMeasuredHeight();
                                                    zlfVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / m08Var.getMeasuredWidth();
                                                    zlfVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / m08Var.getMeasuredHeight();
                                                    zlfVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    zlfVar.y = ((view.getWidth() / 2.0f) + x222) / m08Var.getMeasuredWidth();
                                                    zlfVar.z = ((view.getHeight() / 2.0f) + y222) / m08Var.getMeasuredHeight();
                                                    zlfVar.w = zlfVar.q / m08Var.getMeasuredWidth();
                                                    zlfVar.x = zlfVar.r / m08Var.getMeasuredHeight();
                                                    zlfVar.v = scaleX;
                                                    if (y34Var instanceof z47) {
                                                    }
                                                    m8cVar = zlfVar.N;
                                                    if (m8cVar != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(zlfVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                zlfVar.q = view.getWidth();
                                                zlfVar.r = view.getHeight();
                                                zlfVar.f = (view.getWidth() * scaleX) / m08Var.getMeasuredWidth();
                                                zlfVar.g = (view.getHeight() * scaleY2222) / m08Var.getMeasuredHeight();
                                                zlfVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / m08Var.getMeasuredWidth();
                                                zlfVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / m08Var.getMeasuredHeight();
                                                zlfVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                zlfVar.y = ((view.getWidth() / 2.0f) + x2222) / m08Var.getMeasuredWidth();
                                                zlfVar.z = ((view.getHeight() / 2.0f) + y2222) / m08Var.getMeasuredHeight();
                                                zlfVar.w = zlfVar.q / m08Var.getMeasuredWidth();
                                                zlfVar.x = zlfVar.r / m08Var.getMeasuredHeight();
                                                zlfVar.v = scaleX;
                                                if (y34Var instanceof z47) {
                                                }
                                                m8cVar = zlfVar.N;
                                                if (m8cVar != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            q08Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            m08Var2 = m08Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(zlfVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    zlfVar.q = view.getWidth();
                                    zlfVar.r = view.getHeight();
                                    zlfVar.f = (view.getWidth() * scaleX) / m08Var.getMeasuredWidth();
                                    zlfVar.g = (view.getHeight() * scaleY22222) / m08Var.getMeasuredHeight();
                                    zlfVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / m08Var.getMeasuredWidth();
                                    zlfVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / m08Var.getMeasuredHeight();
                                    zlfVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    zlfVar.y = ((view.getWidth() / 2.0f) + x22222) / m08Var.getMeasuredWidth();
                                    zlfVar.z = ((view.getHeight() / 2.0f) + y22222) / m08Var.getMeasuredHeight();
                                    zlfVar.w = zlfVar.q / m08Var.getMeasuredWidth();
                                    zlfVar.x = zlfVar.r / m08Var.getMeasuredHeight();
                                    zlfVar.v = scaleX;
                                    if (y34Var instanceof z47) {
                                    }
                                    m8cVar = zlfVar.N;
                                    if (m8cVar != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    m08Var = m08Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && zlfVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / m08Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(zlfVar.c * m08Var.getMeasuredWidth(), zlfVar.d * m08Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((zlfVar.f / 2.0f) / view.getScaleX()) * m08Var.getMeasuredWidth(), ((zlfVar.g / 2.0f) / view.getScaleY()) * m08Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof wse) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof z47) {
                                                    z47 z47Var4 = (z47) view2;
                                                    u47 u47Var3 = z47Var4.w0;
                                                    boolean z14 = true;
                                                    z47Var4.z0 = true;
                                                    int i17 = 0;
                                                    while (i17 < u47Var3.getChildCount()) {
                                                        View childAt3 = u47Var3.getChildAt(i17);
                                                        if (childAt3 instanceof nb2) {
                                                            ((nb2) childAt3).Fd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    z47Var4.z0 = false;
                                                    int i18 = 0;
                                                    while (i18 < u47Var3.getChildCount()) {
                                                        View childAt4 = u47Var3.getChildAt(i18);
                                                        if (childAt4 instanceof nb2) {
                                                            ((nb2) childAt4).Fd = z15;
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
                                                Bitmap a = py2.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    xc4.f(e);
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
                                        imageReceiver.t0(true, false);
                                        i7 = i5 + 1;
                                        q08Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        m08Var2 = m08Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                q08Var = this;
                                b2 = b;
                                i6 = i3;
                                m08Var2 = m08Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((gd1) y34Var).y(m08Var2.getMeasuredWidth(), m08Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        m08Var = m08Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        q08Var = this;
                        b2 = b;
                        i6 = i3;
                        m08Var2 = m08Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = l08Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        q08Var.K0 = BigInteger.ONE;
        i2 = 0;
        while (i < m08Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.h0.a() || this.V1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.a2) {
            D0(0);
        }
        if (z) {
            d24 d24Var = this.Z1;
            if (d24Var == null || d24Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
            ofFloat.addUpdateListener(new lz7(this, b));
            this.c2 = true;
            ofFloat.addListener(new g08(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        d24 d24Var;
        if (!this.a2 && (d24Var = this.Z1) != null && d24Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override // w34
    public final boolean o() {
        return !(this.n0 instanceof z47);
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        bd1 bd1Var = this.Q1;
        if (bd1Var != null) {
            bd1Var.f(null);
            cd1 cd1Var = bd1Var.c;
            if (cd1Var != null) {
                cd1Var.b();
                bd1Var.c = null;
            }
            bd1Var.a.c(false);
        }
        this.S1.c(false);
        o59 o59Var = this.F1;
        if (o59Var != null) {
            pm.F2(o59Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        wc1 wc1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = pm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.g0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.l0.a;
        y34 y34Var = this.n0;
        if (y34Var != null) {
            y34Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        bd1 bd1Var = this.Q1;
        if (bd1Var != null && (wc1Var = bd1Var.e) != null) {
            wc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        a08 a08Var = this.w0;
        a08Var.setPadding(a08Var.getPaddingLeft(), pm.M(12.0f), a08Var.getPaddingRight(), a08Var.getPaddingBottom());
        measureChild(a08Var, i, i2);
        this.k0 = false;
        if (pm.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (pm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // w34
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(r98 r98Var, Integer num) {
        r98Var.h(num.intValue(), true);
        r98Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(r98Var.d());
        this.z1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.I1) {
            if (this.F1.getReactionsWindow() == null || this.F1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.F1.b();
            return true;
        }
        if (this.h1) {
            C0(false);
            return true;
        }
        if (this.a2) {
            m0(true);
            return true;
        }
        if (!this.o0) {
            return false;
        }
        if (!this.q0) {
            x0(null, true);
            return true;
        }
        this.q0 = false;
        this.u1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k0) {
            return;
        }
        super.requestLayout();
    }

    @Override // bz7
    public final void s(x11 x11Var) {
        boolean z = x11Var instanceof r11;
        t08 t08Var = this.H0;
        if (z || (x11Var instanceof t11)) {
            t08Var.b(0.4f, 1.75f);
        } else {
            t08Var.b(0.05f, 1.0f);
        }
        t08Var.setDrawCenter(!(x11Var instanceof w11));
        l08 l08Var = this.s0;
        if (l08Var.getCurrentBrush() instanceof w11) {
            this.G0 = true;
        }
        l08Var.setBrush(x11Var);
        ceb cebVar = this.g1;
        int i = cebVar.a;
        cebVar.a = r98.e(this.l1).c();
        cebVar.c = this.I0.get();
        y0(cebVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(kn0 kn0Var) {
        this.K1 = kn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.W1 != z) {
            this.W1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            m08 m08Var = this.v0;
            if (i >= m08Var.getChildCount()) {
                return;
            }
            View childAt = m08Var.getChildAt(i);
            if (childAt instanceof p1b) {
                ImageReceiver imageReceiver = ((p1b) childAt).C0;
                n39 x = imageReceiver.x();
                imageReceiver.l();
                if (x != null) {
                    x.J(Math.round(((j % x.n()) / x.n()) * x.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.E1) {
            this.E1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.q1 = runnable;
    }

    @Override // xy7
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            y34 y34Var = this.n0;
            if (y34Var instanceof wse) {
                this.u1.e = true;
                pm.J3(((wse) y34Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new ph6((Object) this, (byte) 15), 350L);
        h08 h08Var = new h08(this, getContext(), this.m1, i);
        this.U1 = h08Var;
        d9b d9bVar = this.s1;
        Objects.requireNonNull(d9bVar);
        h08Var.v1 = new zu4((Object) d9bVar, (byte) 28);
        boolean[] zArr = {true};
        h08Var.setOnDismissListener(new qz5(this, zArr, i, (byte) 1));
        h08Var.x1 = new uz7(this);
        h08Var.F0(new q(this, zArr, h08Var, (byte) 2));
        h08Var.show();
        s0(true);
    }

    @Override // w34
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.s0.getParent();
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

    public final void u0(y34 y34Var) {
        this.h0.b(y34Var.getUUID(), new sz7(this, y34Var, (byte) 0));
    }

    @Override // gla, xue
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override // w34
    public final int[] v(y34 y34Var) {
        int i = (int) y34Var.getPosition().x;
        int[] iArr = this.Y1;
        iArr[0] = i;
        iArr[1] = (int) y34Var.getPosition().y;
        return iArr;
    }

    public final void v0(y34 y34Var) {
        y34 y34Var2 = this.n0;
        if (y34Var == y34Var2 && y34Var2 != null) {
            y34Var2.l(y34Var2.r0, false);
            x0(null, true);
            if (y34Var instanceof wse) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(y34Var);
        W();
        if (y34Var != null) {
            UUID uuid = y34Var.getUUID();
            yff yffVar = this.h0;
            yffVar.b.remove(uuid);
            yffVar.c.remove(uuid);
            pm.h3(new t9f(yffVar, (byte) 10));
        }
        t08 t08Var = this.H0;
        kg4 kg4Var = this.I0;
        t08Var.setValueOverride(kg4Var);
        t08Var.setShowPreview(true);
        float f = kg4Var.get();
        ceb cebVar = this.g1;
        cebVar.c = f;
        y0(cebVar, null, false);
        if (this.X1 || !(y34Var instanceof np9)) {
            return;
        }
        e9b e9bVar = ((j8b) this).k2;
        u8b u8bVar = e9bVar.b1;
        if (u8bVar != null) {
            u8bVar.s(null, null, true);
        }
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            j8bVar.h0();
        }
        v8b v8bVar = e9bVar.g1;
        if (v8bVar != null) {
            v8bVar.setHasRoundVideo(false);
        }
        s5b s5bVar = e9bVar.O1;
        if (s5bVar != null) {
            File file = s5bVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                s5bVar = e9bVar.O1;
                s5bVar.o0 = null;
            }
            if (s5bVar.p0 != null) {
                try {
                    new File(e9bVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                e9bVar.O1.p0 = null;
            }
        }
    }

    @Override // bz7
    public final r98 w() {
        return r98.e(this.l1);
    }

    public final void w0(y34 y34Var) {
        x0(y34Var, true);
    }

    public final boolean x0(y34 y34Var, boolean z) {
        boolean z2;
        sze szeVar;
        sze szeVar2;
        o59 o59Var;
        int i;
        boolean z3 = y34Var instanceof wse;
        byte b = 2;
        if (z3 && ((i = this.D0) != -1 ? i != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            wse wseVar = (wse) y34Var;
            int gravity = wseVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            zy7 zy7Var = this.P0;
            zy7Var.setAlignment(i2);
            iz7 typeface = wseVar.getTypeface();
            if (typeface != null) {
                zy7Var.setTypeface(typeface.a);
            }
            zy7Var.e(wseVar.getType(), true);
            this.y0.invalidate();
        }
        y34 y34Var2 = this.n0;
        if (y34Var2 == null) {
            z2 = false;
        } else {
            if (y34Var2 == y34Var) {
                if (!y34Var.i0) {
                    if (y34Var instanceof of6) {
                        of6 of6Var = (of6) y34Var;
                        of6Var.setType((of6Var.getType() + 1) % of6Var.getTypesCount());
                        return true;
                    }
                    if (y34Var instanceof y5g) {
                        y5g y5gVar = (y5g) y34Var;
                        y5gVar.setType((y5gVar.getType() + 1) % y5gVar.getTypesCount());
                        return true;
                    }
                    if (y34Var instanceof a86) {
                        a86 a86Var = (a86) y34Var;
                        p76 p76Var = a86Var.v0;
                        if (p76Var.e()) {
                            p76Var.setPreviewType(p76Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        a86Var.setType(a86Var.getNextType());
                        return true;
                    }
                    if (!this.o0) {
                        if (y34Var instanceof wse) {
                            this.q0 = true;
                            i0();
                            return true;
                        }
                        if (!(y34Var instanceof a59)) {
                            G0(y34Var2);
                            return true;
                        }
                        a59 a59Var = (a59) y34Var;
                        if (this.I1 && this.G1 == y34Var) {
                            a59Var.q(true);
                            return true;
                        }
                        a59 a59Var2 = this.G1;
                        if (a59Var2 != null && a59Var2 != a59Var && (o59Var = this.F1) != null) {
                            o59Var.animate().alpha(0.0f).setListener(new e08(o59Var, r2));
                            this.F1 = null;
                            this.I1 = false;
                            this.H1 = 0.0f;
                        }
                        if (this.F1 == null) {
                            o59 o59Var2 = new o59(2, this.l1, new rv0(new e53(), b), getContext(), LaunchActivity.R());
                            this.F1 = o59Var2;
                            on0 on0Var = new on0(this.K1, o59Var2, 0, false);
                            this.F1.setPadding(0, pm.M(22.0f), 0, pm.M(22.0f));
                            this.s1.addView(this.F1, f2i.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(im2.p(-16777216, jq7.E1));
                            this.F1.setDelegate(new f08(this, on0Var, paint));
                            this.F1.m(null, null, true);
                        }
                        this.F1.setFragment(LaunchActivity.R());
                        this.G1 = a59Var;
                        I0(true);
                        return true;
                    }
                    if (y34Var2 instanceof wse) {
                        pm.J3(((wse) y34Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            y34Var2.l(y34Var2.r0, false);
            y34 y34Var3 = this.n0;
            if (y34Var3 instanceof wse) {
                ((wse) y34Var3).r();
                if (!z3) {
                    this.o0 = false;
                    pm.x1(((wse) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((y34Var3 instanceof np9) && (szeVar2 = ((j8b) this).k2.d1) != null) {
                szeVar2.r(false);
            }
            z2 = true;
        }
        y34 y34Var4 = this.n0;
        this.n0 = y34Var;
        if ((y34Var4 instanceof wse) && TextUtils.isEmpty(((wse) y34Var4).getText()) && !(y34Var4 instanceof gd1)) {
            v0(y34Var4);
        }
        y34 y34Var5 = this.n0;
        if (y34Var4 != y34Var5 && (y34Var5 instanceof np9) && (szeVar = ((j8b) this).k2.d1) != null) {
            szeVar.r(true);
        }
        y34 y34Var6 = this.n0;
        kg4 kg4Var = this.I0;
        ceb cebVar = this.g1;
        t08 t08Var = this.H0;
        if (y34Var6 != null) {
            a08 a08Var = this.u0;
            y34Var6.r0 = a08Var;
            y34Var6.l(a08Var, true);
            y34 y34Var7 = this.n0;
            if (y34Var7 instanceof wse) {
                wse wseVar2 = (wse) y34Var7;
                wseVar2.getSwatch().c = cebVar.c;
                wseVar2.E0 = false;
                z0(wseVar2.getSwatch());
                float f = (int) (this.l0.a / 9.0f);
                setTextWeightRange(wseVar2);
                t08Var.setValueOverride(new vz5(wseVar2, f, z4 ? (byte) 1 : (byte) 0));
                t08Var.setShowPreview(false);
            } else {
                t08Var.setValueOverride(kg4Var);
                t08Var.setShowPreview(true);
                cebVar.c = kg4Var.get();
                y0(cebVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(0);
            t08Var.setValueOverride(kg4Var);
            t08Var.setShowPreview(true);
            cebVar.c = kg4Var.get();
            y0(cebVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(ceb cebVar, Integer num, boolean z) {
        ceb cebVar2 = this.g1;
        if (cebVar2 != cebVar) {
            cebVar2.a = cebVar.a;
            cebVar2.b = cebVar.b;
            cebVar2.c = cebVar.c;
            int i = this.l1;
            r98.e(i).h(cebVar.a, true);
            r98.e(i).j(cebVar.c);
        }
        int i2 = cebVar.a;
        l08 l08Var = this.s0;
        l08Var.setColor(i2);
        l08Var.setBrushSize(cebVar.c);
        int i3 = cebVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            zz7 zz7Var = this.x0;
            if (zz7Var != null) {
                zz7Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new u24(this, num, i3, b));
            duration.start();
        }
        y34 y34Var = this.n0;
        if (y34Var instanceof wse) {
            if (this.P1) {
                return;
            }
            ((wse) y34Var).setSwatch(new ceb(cebVar.b, cebVar.c, cebVar.a));
            return;
        }
        if (z) {
            if (y34Var instanceof of6) {
                ((of6) y34Var).setColor(cebVar.a);
                ((of6) this.n0).setType(3);
            } else if (y34Var instanceof y5g) {
                ((y5g) y34Var).setColor(cebVar.a);
                ((y5g) this.n0).setType(3);
            } else if (y34Var instanceof a86) {
                ((a86) y34Var).setColor(cebVar.a);
                ((a86) this.n0).setType(0);
            }
        }
    }

    @Override // bz7
    public final void z() {
        H0(new tz7(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(ceb cebVar) {
        y0(cebVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
