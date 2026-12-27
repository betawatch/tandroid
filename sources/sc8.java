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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class sc8 extends d5b implements cb8, ab4, ya8, b5b, jub {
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
    public wk9 F1;
    public boolean G0;
    public ik9 G1;
    public final vc8 H0;
    public float H1;
    public final yo4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public po0 K1;
    public TextView L0;
    public final e30 L1;
    public TextView M0;
    public final cub M1;
    public TextView N0;
    public boolean N1;
    public final db8 O0;
    public ObjectAnimator O1;
    public final ab8 P0;
    public boolean P1;
    public final lb8 Q0;
    public final df1 Q1;
    public final ImageView R0;
    public final vqb R1;
    public final LinearLayout S0;
    public final al3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public ic8 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public i94 Z1;
    public boolean a1;
    public boolean a2;
    public a8b b1;
    public boolean b2;
    public final dc8 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final qa8 e0;
    public final Paint e1;
    public boolean e2;
    public final va8 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final ezb g1;
    public int g2;
    public final zbe h0;
    public boolean h1;
    public int h2;
    public final jv3 i0;
    public a8b i1;
    public boolean i2;
    public final x07 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public w4b l0;
    public final int l1;
    public boolean m0;
    public final uw5 m1;
    public cb4 n0;
    public o8 n1;
    public boolean o0;
    public rc8 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final nc8 s0;
    public final mub s1;
    public final wb t0;
    public AnimatorSet t1;
    public final cc8 u0;
    public final ec8 u1;
    public final oc8 v0;
    public vqb v1;
    public final cc8 w0;
    public ArrayList w1;
    public final bc8 x0;
    public int x1;
    public final cc8 y0;
    public int y1;
    public final FrameLayout z0;
    public dr2 z1;

    public sc8(Context context, boolean z, File file, boolean z2, boolean z3, mub mubVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, vqb vqbVar, int i3, int i4, x07 x07Var, po0 po0Var, ta3 ta3Var, e30 e30Var, cub cubVar) {
        super(context, activity);
        ezb ezbVar;
        po0 po0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final rtb rtbVar = (rtb) this;
        yo4 yo4Var = new yo4((Object) rtbVar, (byte) 24);
        this.I0 = yo4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        ezb ezbVar2 = new ezb(1.0f, 0.016773745f, -1);
        this.g1 = ezbVar2;
        this.k1 = new Paint(1);
        al3 al3Var = new al3((Object) rtbVar, (byte) 25);
        this.S1 = al3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new mj7(rtbVar, (byte) 4);
        setDelegate(this);
        this.K1 = po0Var;
        this.L1 = e30Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = mubVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = cubVar;
        this.l1 = i;
        if (z2 && !z3 && vqbVar != null && vqbVar.L != null && !vqbVar.v()) {
            this.R1 = vqbVar;
            File file2 = vqbVar.L;
            df1 df1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new df1(file2, al3Var) : null;
            this.Q1 = df1Var;
            if (df1Var != null) {
                df1Var.d = new qb8(rtbVar, (byte) 0);
            }
        }
        uw5 uw5Var = new uw5(ta3Var);
        this.m1 = uw5Var;
        this.j0 = x07Var;
        this.r0 = context instanceof BubbleActivity;
        rm8 e = rm8.e(i);
        e.i(0, true);
        ezbVar2.a = e.c();
        ezbVar2.c = e.i;
        jv3 jv3Var = new jv3("Paint", true);
        this.i0 = jv3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        zbe zbeVar = new zbe();
        this.h0 = zbeVar;
        zbeVar.a = new as6(rtbVar, (byte) 29);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        cd8 cd8Var = new cd8(getPaintingSize(), null, i2, po0Var);
        if (vqbVar == null || !vqbVar.u) {
            ezbVar = ezbVar2;
            po0Var2 = po0Var;
        } else {
            ezbVar = ezbVar2;
            po0Var2 = null;
        }
        byte b = 1;
        nc8 nc8Var = new nc8(rtbVar, context, cd8Var, bitmap, bitmap2, po0Var2);
        this.s0 = nc8Var;
        nc8Var.setDelegate(new jc5(rtbVar, (byte) 15));
        nc8Var.setUndoStore(zbeVar);
        nc8Var.setQueue(jv3Var);
        nc8Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, rtbVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        oc8 oc8Var = new oc8(rtbVar, context, new gk3((Object) rtbVar, (byte) 29));
        this.v0 = oc8Var;
        this.v1 = vqbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        oc8Var.setVisibility(4);
        this.u0 = new cc8(rtbVar, context, b);
        cc8 cc8Var = new cc8(rtbVar, context, (byte) 2);
        this.w0 = cc8Var;
        cc8Var.setPadding(an.M(4.0f), an.M(12.0f), an.M(4.0f), an.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        cc8Var.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(cc8Var, hyg.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(fqd.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: rb8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                rtb rtbVar2 = rtbVar;
                switch (b3) {
                    case 0:
                        if (!rtbVar2.h1) {
                            if (!rtbVar2.a2) {
                                if (!rtbVar2.o0) {
                                    Runnable runnable = rtbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rtbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rtbVar2.m0(true);
                                break;
                            }
                        } else {
                            rtbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nc8 nc8Var2 = rtbVar2.s0;
                        if (nc8Var2 != null && (nc8Var2.getCurrentBrush() instanceof n31)) {
                            nc8Var2.b();
                            rtbVar2.O0.setSelectedIndex(1);
                            rtbVar2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            rtbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nc8 nc8Var3 = rtbVar2.s0;
                        zbe zbeVar2 = rtbVar2.h0;
                        if (zbeVar2.a()) {
                            if (nc8Var3 != null && (nc8Var3.getCurrentBrush() instanceof n31)) {
                                nc8Var3.b();
                                rtbVar2.O0.setSelectedIndex(1);
                                rtbVar2.s((o31) o31.a.get(0));
                            }
                            if (nc8Var3 != null) {
                                nc8Var3.a();
                            }
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            rtbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        cb4 cb4Var = rtbVar2.n0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (rtbVar2.a2) {
                            rtbVar2.m0(false);
                        }
                        rtbVar2.v0(rtbVar2.n0);
                        rtbVar2.x0(null, true);
                        break;
                    default:
                        rtbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        cc8Var.addView(imageView, hyg.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(fqd.d0(822083583, 7, -1));
        linearLayout.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, hyg.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, hyg.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new o30((byte) 12));
        cc8Var.addView(linearLayout, hyg.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(fqd.d0(822083583, 7, -1));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setText(oo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: rb8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                rtb rtbVar2 = rtbVar;
                switch (b32) {
                    case 0:
                        if (!rtbVar2.h1) {
                            if (!rtbVar2.a2) {
                                if (!rtbVar2.o0) {
                                    Runnable runnable = rtbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rtbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rtbVar2.m0(true);
                                break;
                            }
                        } else {
                            rtbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nc8 nc8Var2 = rtbVar2.s0;
                        if (nc8Var2 != null && (nc8Var2.getCurrentBrush() instanceof n31)) {
                            nc8Var2.b();
                            rtbVar2.O0.setSelectedIndex(1);
                            rtbVar2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            rtbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nc8 nc8Var3 = rtbVar2.s0;
                        zbe zbeVar2 = rtbVar2.h0;
                        if (zbeVar2.a()) {
                            if (nc8Var3 != null && (nc8Var3.getCurrentBrush() instanceof n31)) {
                                nc8Var3.b();
                                rtbVar2.O0.setSelectedIndex(1);
                                rtbVar2.s((o31) o31.a.get(0));
                            }
                            if (nc8Var3 != null) {
                                nc8Var3.a();
                            }
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            rtbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        cb4 cb4Var = rtbVar2.n0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (rtbVar2.a2) {
                            rtbVar2.m0(false);
                        }
                        rtbVar2.v0(rtbVar2.n0);
                        rtbVar2.x0(null, true);
                        break;
                    default:
                        rtbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        cc8Var.addView(textView2, hyg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(fqd.d0(822083583, 7, -1));
        textView3.setText(oo6.M0(2131752024, null));
        textView3.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 16.0f);
        final byte b4 = 3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: rb8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                rtb rtbVar2 = rtbVar;
                switch (b32) {
                    case 0:
                        if (!rtbVar2.h1) {
                            if (!rtbVar2.a2) {
                                if (!rtbVar2.o0) {
                                    Runnable runnable = rtbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rtbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rtbVar2.m0(true);
                                break;
                            }
                        } else {
                            rtbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nc8 nc8Var2 = rtbVar2.s0;
                        if (nc8Var2 != null && (nc8Var2.getCurrentBrush() instanceof n31)) {
                            nc8Var2.b();
                            rtbVar2.O0.setSelectedIndex(1);
                            rtbVar2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            rtbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nc8 nc8Var3 = rtbVar2.s0;
                        zbe zbeVar2 = rtbVar2.h0;
                        if (zbeVar2.a()) {
                            if (nc8Var3 != null && (nc8Var3.getCurrentBrush() instanceof n31)) {
                                nc8Var3.b();
                                rtbVar2.O0.setSelectedIndex(1);
                                rtbVar2.s((o31) o31.a.get(0));
                            }
                            if (nc8Var3 != null) {
                                nc8Var3.a();
                            }
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            rtbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        cb4 cb4Var = rtbVar2.n0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (rtbVar2.a2) {
                            rtbVar2.m0(false);
                        }
                        rtbVar2.v0(rtbVar2.n0);
                        rtbVar2.x0(null, true);
                        break;
                    default:
                        rtbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        cc8Var.addView(textView3, hyg.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(fqd.d0(822083583, 7, -1));
        textView4.setText(oo6.M0(2131751277, null));
        textView4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 16.0f);
        final byte b5 = 4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: rb8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                rtb rtbVar2 = rtbVar;
                switch (b32) {
                    case 0:
                        if (!rtbVar2.h1) {
                            if (!rtbVar2.a2) {
                                if (!rtbVar2.o0) {
                                    Runnable runnable = rtbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rtbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rtbVar2.m0(true);
                                break;
                            }
                        } else {
                            rtbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nc8 nc8Var2 = rtbVar2.s0;
                        if (nc8Var2 != null && (nc8Var2.getCurrentBrush() instanceof n31)) {
                            nc8Var2.b();
                            rtbVar2.O0.setSelectedIndex(1);
                            rtbVar2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            rtbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nc8 nc8Var3 = rtbVar2.s0;
                        zbe zbeVar2 = rtbVar2.h0;
                        if (zbeVar2.a()) {
                            if (nc8Var3 != null && (nc8Var3.getCurrentBrush() instanceof n31)) {
                                nc8Var3.b();
                                rtbVar2.O0.setSelectedIndex(1);
                                rtbVar2.s((o31) o31.a.get(0));
                            }
                            if (nc8Var3 != null) {
                                nc8Var3.a();
                            }
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            rtbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        cb4 cb4Var = rtbVar2.n0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (rtbVar2.a2) {
                            rtbVar2.m0(false);
                        }
                        rtbVar2.v0(rtbVar2.n0);
                        rtbVar2.x0(null, true);
                        break;
                    default:
                        rtbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        cc8Var.addView(textView4, hyg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        bc8 bc8Var = new bc8(rtbVar, context, e);
        this.x0 = bc8Var;
        bc8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), 0);
        bc8Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(bc8Var, hyg.e(-1, q28.o1, 80));
        db8 db8Var = new db8(context, (vqbVar == null || vqbVar.v() || vqbVar.u || po0Var == null) ? false : true);
        this.O0 = db8Var;
        db8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        db8Var.setDelegate(this);
        db8Var.setSelectedIndex(1);
        bc8Var.addView(db8Var, hyg.c(48.0f, -1));
        ab8 ab8Var = new ab8(context);
        this.P0 = ab8Var;
        ab8Var.setPadding(an.M(16.0f), 0, an.M(8.0f), 0);
        ab8Var.setVisibility(8);
        ab8Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: sb8
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                rtb rtbVar2 = rtbVar;
                switch (b7) {
                    case 0:
                        ezb ezbVar3 = rtbVar2.g1;
                        rtbVar2.z0(ezbVar3);
                        rm8.e(i5).j(ezbVar3.c);
                        break;
                    default:
                        rtbVar2.P0.setTypeface(rm8.e(i5).j);
                        break;
                }
            }
        });
        ab8Var.setAlignment(rm8.e(i).g);
        bc8Var.addView(ab8Var, hyg.c(48.0f, -1));
        cc8 cc8Var2 = new cc8(rtbVar, context);
        this.y0 = cc8Var2;
        addView(cc8Var2, hyg.c(-1.0f, -1));
        lb8 lb8Var = new lb8(context);
        this.Q0 = lb8Var;
        lb8Var.setVisibility(8);
        lb8Var.setOnItemClickListener(new to4(rtbVar, (byte) 17));
        ab8Var.setTypefaceListView(lb8Var);
        cc8Var2.addView(lb8Var, hyg.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(fqd.u0(fqd.A8, uw5Var));
        dc8 dc8Var = new dc8(rtbVar, context);
        this.c1 = dc8Var;
        dc8Var.setVisibility(8);
        dc8Var.setColorPalette(rm8.e(i));
        dc8Var.setColorListener(new ey(rtbVar, (byte) 11));
        bc8Var.addView(dc8Var, hyg.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qa8 qa8Var = new qa8(context);
        this.e0 = qa8Var;
        qa8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        qa8Var.setBackground(fqd.d0(1090519039, 1, -1));
        bc8Var.addView(qa8Var, hyg.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        qa8Var.setOnClickListener(new View.OnClickListener() { // from class: rb8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                rtb rtbVar2 = rtbVar;
                switch (b32) {
                    case 0:
                        if (!rtbVar2.h1) {
                            if (!rtbVar2.a2) {
                                if (!rtbVar2.o0) {
                                    Runnable runnable = rtbVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rtbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rtbVar2.m0(true);
                                break;
                            }
                        } else {
                            rtbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nc8 nc8Var2 = rtbVar2.s0;
                        if (nc8Var2 != null && (nc8Var2.getCurrentBrush() instanceof n31)) {
                            nc8Var2.b();
                            rtbVar2.O0.setSelectedIndex(1);
                            rtbVar2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            rtbVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nc8 nc8Var3 = rtbVar2.s0;
                        zbe zbeVar2 = rtbVar2.h0;
                        if (zbeVar2.a()) {
                            if (nc8Var3 != null && (nc8Var3.getCurrentBrush() instanceof n31)) {
                                nc8Var3.b();
                                rtbVar2.O0.setSelectedIndex(1);
                                rtbVar2.s((o31) o31.a.get(0));
                            }
                            if (nc8Var3 != null) {
                                nc8Var3.a();
                            }
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            rtbVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        cb4 cb4Var = rtbVar2.n0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (rtbVar2.a2) {
                            rtbVar2.m0(false);
                        }
                        rtbVar2.v0(rtbVar2.n0);
                        rtbVar2.x0(null, true);
                        break;
                    default:
                        rtbVar2.x0(null, true);
                        break;
                }
            }
        });
        va8 va8Var = new va8(context);
        this.f0 = va8Var;
        va8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        va8Var.setBackground(fqd.d0(1090519039, 1, -1));
        va8Var.setOnClickListener(new k75(rtbVar, context, e, (byte) 12));
        bc8Var.addView(va8Var, hyg.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        vc8 vc8Var = new vc8(context);
        this.H0 = vc8Var;
        ezb ezbVar3 = ezbVar;
        vc8Var.setColorSwatch(ezbVar3);
        vc8Var.setRenderView(nc8Var);
        vc8Var.setValueOverride(yo4Var);
        ezbVar3.c = yo4Var.get();
        final byte b8 = 0;
        vc8Var.setOnUpdate(new Runnable() { // from class: sb8
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                rtb rtbVar2 = rtbVar;
                switch (b72) {
                    case 0:
                        ezb ezbVar32 = rtbVar2.g1;
                        rtbVar2.z0(ezbVar32);
                        rm8.e(i5).j(ezbVar32.c);
                        break;
                    default:
                        rtbVar2.P0.setTypeface(rm8.e(i5).j);
                        break;
                }
            }
        });
        addView(vc8Var, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, hyg.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(an.M(2.0f));
        y0(ezbVar3, null, false);
        s((o31) o31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = an.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), an.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new ec8(rtbVar, mubVar, new de5((Object) rtbVar, (Object) mubVar, (byte) 20));
        x34.B1 = 1;
    }

    public static void A0(ynd yndVar, int i) {
        yndVar.setAlign(i);
        int i2 = 2;
        yndVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = oo6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        yndVar.getEditText().setTextAlignment(i2);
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

    private w4b getPaintingSize() {
        w4b w4bVar = this.l0;
        if (w4bVar != null) {
            return w4bVar;
        }
        w4b w4bVar2 = new w4b(1080.0f, 1920.0f);
        this.l0 = w4bVar2;
        return w4bVar2;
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
            oc8 oc8Var = this.v0;
            if (i >= oc8Var.getChildCount()) {
                return;
            }
            View childAt = oc8Var.getChildAt(i);
            if (childAt instanceof gmb) {
                ImageReceiver imageReceiver = ((gmb) childAt).C0;
                qi9 x = imageReceiver.x();
                fo l = imageReceiver.l();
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
        ezb ezbVar = this.g1;
        int i2 = ezbVar.a;
        ezbVar.a = i;
        y0(ezbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cp(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        cb4 cb4Var = this.n0;
        if (cb4Var instanceof ynd) {
            ((ynd) cb4Var).setType(i);
        }
        rm8 e = rm8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(cb4 cb4Var) {
        boolean z = cb4Var instanceof if1;
        vc8 vc8Var = this.H0;
        if (z) {
            vc8Var.b(0.3f, 1.1f);
        } else {
            vc8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, hyg.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(oo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = fqd.c6;
        uw5 uw5Var = this.m1;
        hrd.R(textView2, fqd.d0(fqd.u0(i, uw5Var), 7, -1), null, hrd.M(i), uw5Var);
        this.L0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.L0.setTextColor(-1);
        final byte b2 = 1;
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(an.o());
        this.L0.setSingleLine();
        final byte b3 = 2;
        this.L0.setOnClickListener(new View.OnClickListener(this) { // from class: nb8
            public final /* synthetic */ sc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                sc8 sc8Var = this.b;
                switch (b4) {
                    case 0:
                        sc8Var.t0();
                        break;
                    case 1:
                        sc8Var.L0(2);
                        if (!(sc8Var.n0 instanceof ynd)) {
                            sc8Var.V1 = true;
                            sc8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!sc8Var.o0) {
                            sc8Var.L0(0);
                            break;
                        } else {
                            sc8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.L0, hyg.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(oo6.M0(2131746841, null).toUpperCase());
        hrd.R(this.M0, fqd.d0(fqd.u0(i, uw5Var), 7, -1), null, hrd.M(i), uw5Var);
        this.M0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: nb8
            public final /* synthetic */ sc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                sc8 sc8Var = this.b;
                switch (b4) {
                    case 0:
                        sc8Var.t0();
                        break;
                    case 1:
                        sc8Var.L0(2);
                        if (!(sc8Var.n0 instanceof ynd)) {
                            sc8Var.V1 = true;
                            sc8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!sc8Var.o0) {
                            sc8Var.L0(0);
                            break;
                        } else {
                            sc8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(an.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, hyg.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(oo6.M0(2131746840, null).toUpperCase());
        hrd.R(this.N0, fqd.d0(fqd.u0(i, uw5Var), 7, -1), null, hrd.M(i), uw5Var);
        this.N0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(an.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: nb8
            public final /* synthetic */ sc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                sc8 sc8Var = this.b;
                switch (b4) {
                    case 0:
                        sc8Var.t0();
                        break;
                    case 1:
                        sc8Var.L0(2);
                        if (!(sc8Var.n0 instanceof ynd)) {
                            sc8Var.V1 = true;
                            sc8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!sc8Var.o0) {
                            sc8Var.L0(0);
                            break;
                        } else {
                            sc8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.N0, hyg.p(0, -2, 1.0f, 16));
    }

    @Override // ab4
    public final void A(cb4 cb4Var) {
        I0(false);
        G0(cb4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, oc8] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        bie bieVar;
        float f;
        cb4 cb4Var;
        cb4 cb4Var2;
        l24[] l24VarArr;
        cb4 cb4Var3;
        ArrayList arrayList = this.w1;
        if (arrayList == null) {
            return;
        }
        vqb vqbVar = this.v1;
        this.v1 = null;
        this.w1 = null;
        int size = arrayList.size();
        boolean z = false;
        if1 if1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.v0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            bie bieVar2 = (bie) arrayList.get(i2);
            byte b = bieVar2.a;
            if (b == 11) {
                if (if1Var != null) {
                    if1Var.u(bieVar2.V, bieVar2.W, bieVar2.j, bieVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    if1 Y = Y();
                    Y.setType(bieVar2.b);
                    Y.setTypeface(bieVar2.n);
                    Y.setBaseFontSize(bieVar2.m);
                    A0(Y, bieVar2.p);
                    ezb swatch = Y.getSwatch();
                    swatch.a = bieVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(bieVar2.V, bieVar2.W, bieVar2.j, bieVar2.X);
                    f = 1.0f;
                    i = i2;
                    if1Var = Y;
                    cb4Var3 = Y;
                    bieVar = bieVar2;
                    cb4Var = cb4Var3;
                }
            } else if (b == 0) {
                lc8 e0 = e0(bieVar2.C, bieVar2.B);
                if ((bieVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = bieVar2.q;
                layoutParams.height = bieVar2.r;
                f = 1.0f;
                i = i2;
                cb4Var3 = e0;
                bieVar = bieVar2;
                cb4Var = cb4Var3;
            } else {
                if (b == 1) {
                    ynd f0 = f0(z);
                    f0.setType(bieVar2.b);
                    f0.setTypeface(bieVar2.n);
                    f0.setBaseFontSize(bieVar2.m);
                    SpannableString spannableString = new SpannableString(bieVar2.j);
                    ArrayList arrayList2 = bieVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        aie aieVar = (aie) r3.get(r6);
                        Object obj = r3;
                        ao aoVar = new ao(aieVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = aieVar.offset;
                        spannableString.setSpan(aoVar, i3, aieVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = o24.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (l24VarArr = (l24[]) ((Spanned) m).getSpans(0, m.length(), l24.class)) != null) {
                        for (l24 l24Var : l24VarArr) {
                            l24Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, bieVar2.p);
                    ezb swatch2 = f0.getSwatch();
                    swatch2.a = bieVar2.l;
                    f0.setSwatch(swatch2);
                    cb4Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        np8 b0 = b0(bieVar2.j, false);
                        b0.M0 = bieVar2.u;
                        b0.G0 = false;
                        if ((bieVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((bieVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = bieVar2.q;
                        layoutParams2.height = bieVar2.r;
                        cb4Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = vqbVar.v;
                        boolean z2 = vqbVar.K;
                        this.V1 = true;
                        f = 1.0f;
                        bieVar = bieVar2;
                        cb4 kc8Var = new kc8(this, getContext(), V(), arrayList3, this.K1, z2, this.L1);
                        kc8Var.setDelegate(this);
                        r15.addView(kc8Var);
                        W();
                        if (bieVar.q > 0 && bieVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = kc8Var.getLayoutParams();
                            layoutParams3.width = bieVar.q;
                            layoutParams3.height = bieVar.r;
                        }
                        cb4Var = kc8Var;
                    } else {
                        bieVar = bieVar2;
                        f = 1.0f;
                        if (b == 3) {
                            uq6 a0 = a0(bieVar.O, bieVar.N);
                            int i4 = bieVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(bieVar.b);
                            cb4Var = a0;
                        } else {
                            if (b == 8) {
                                l2f l2fVar = bieVar.P;
                                if (l2fVar != null) {
                                    o2f g0 = g0(l2fVar);
                                    int i5 = bieVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(bieVar.b);
                                    cb4Var = g0;
                                }
                            } else if (b == 7) {
                                qj6 Z = Z(bieVar.a0);
                                fj6 fj6Var = Z.v0;
                                int i6 = bieVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = fj6Var.e();
                                int i7 = fj6Var.h;
                                int i8 = fj6Var.f;
                                if (e) {
                                    fj6Var.setPreviewType(bieVar.b);
                                }
                                byte b2 = bieVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    fj6Var.d();
                                    bieVar.q = ((int) Math.ceil(fj6Var.e0)) + i8 + i8;
                                    bieVar.r = ((int) Math.ceil(fj6Var.f0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.y1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    cb4Var = Z;
                                }
                            } else if (b == 4) {
                                ik9 c0 = c0(false);
                                c0.s(kl9.d(bieVar.N.reaction), false);
                                if (bieVar.N.flipped) {
                                    c0.r(false);
                                }
                                cb4Var = c0;
                                if (bieVar.N.dark) {
                                    c0.q(false);
                                    cb4Var = c0;
                                }
                            } else if (b == 5 && vqbVar.o0 != null) {
                                l6a d0 = d0(vqbVar.p0, false);
                                nub nubVar = ((rtb) this).k2;
                                cub cubVar = nubVar.b1;
                                if (cubVar != null) {
                                    cubVar.x = d0;
                                    cke ckeVar = cubVar.y;
                                    if (ckeVar != null) {
                                        ckeVar.z0(d0.z0);
                                    }
                                }
                                dub dubVar = nubVar.g1;
                                if (dubVar != null) {
                                    dubVar.setHasRoundVideo(true);
                                }
                                cb4Var = d0;
                                if ((bieVar.b & 2) != 0) {
                                    boolean z3 = !d0.w0;
                                    d0.w0 = z3;
                                    d0.x0.g(z3, true);
                                    d0.invalidate();
                                    cb4Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                bieVar = bieVar2;
                f = 1.0f;
                cb4Var = cb4Var2;
            }
            cb4Var.setX((bieVar.c * this.x1) - (((f - bieVar.v) * bieVar.q) / 2.0f));
            cb4Var.setY((bieVar.d * this.y1) - (((f - bieVar.v) * bieVar.r) / 2.0f));
            cb4Var.setPosition(new PointF((bieVar.q / 2.0f) + cb4Var.getX(), (bieVar.r / 2.0f) + cb4Var.getY()));
            cb4Var.setScale(bieVar.v);
            cb4Var.setRotation((float) (((-bieVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            a8b a8bVar = this.i1;
            if (a8bVar != null) {
                a8bVar.d();
            }
            a8b a8bVar2 = new a8b(new lt4(z ? 0.0f : 1000.0f));
            this.i1 = a8bVar2;
            b8b b8bVar = new b8b();
            b8bVar.i = z ? 1000.0f : 0.0f;
            b8bVar.b(1250.0f);
            b8bVar.a(1.0f);
            a8bVar2.m = b8bVar;
            byte b = 0;
            final boolean[] zArr = {this.u1.c() || this.d2 > 0};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new fz3() { // from class: ob8
                @Override // fz3
                public final void a(a8b a8bVar3, float f, float f2) {
                    float f3;
                    sc8 sc8Var = sc8.this;
                    bc8 bc8Var = sc8Var.x0;
                    float f4 = f / 1000.0f;
                    sc8Var.j1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(sc8Var.j1, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(sc8Var.j1, 0.25f) / 0.25f));
                    dc8 dc8Var = sc8Var.c1;
                    float f6 = sc8Var.j1;
                    boolean z2 = z;
                    dc8Var.K1(z2, f6);
                    va8 va8Var = sc8Var.f0;
                    va8Var.setProgress(sc8Var.j1);
                    qa8 qa8Var = sc8Var.e0;
                    qa8Var.setProgress(sc8Var.j1);
                    sc8Var.A0.setTranslationY(an.M(32.0f) * sc8Var.j1);
                    AnimatorSet animatorSet = sc8Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = sc8Var.j1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        va8Var.setAlpha(an.V1(f8, f3, f7));
                        qa8Var.setAlpha(an.V1(f8, z2 ? 1.0f : 0.0f, f7));
                        bc8Var.setTranslationY(translationY - ((an.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    bc8Var.invalidate();
                    if (viewGroup == sc8Var.P0) {
                        sc8Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new pb8(this, z, b));
            this.i1.h();
            if (z) {
                dc8 dc8Var = this.c1;
                dc8Var.setVisibility(0);
                dc8Var.setSelectedColorIndex(rm8.e(this.l1).d());
            }
        }
    }

    @Override // ya8
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        ab8 ab8Var = this.P0;
        ec8 ec8Var = this.u1;
        byte b = 1;
        if (i == 1) {
            i94 i94Var = this.Z1;
            boolean z = i94Var != null && i94Var.getVisibility() == 0;
            i94 i94Var2 = this.Z1;
            mub mubVar = this.s1;
            if (i94Var2 != null && i94Var2.g1 != aee.w0) {
                mubVar.removeView(i94Var2);
                i94Var2 = null;
                this.Z1 = null;
            }
            if (i94Var2 == null) {
                i94 i94Var3 = new i94(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = i94Var3;
                i94Var3.z2 = false;
                i94Var3.Y0 = true;
                i94Var3.setVisibility(8);
                if (an.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new mc8(this));
                mubVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            i94 i94Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (an.S1()) {
                    this.f2 = an.M(150.0f);
                } else {
                    this.f2 = wp7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (an.S1()) {
                    i2 = an.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = wp7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = mubVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i94Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            i94Var4.setLayoutParams(layoutParams);
            if (!an.E && !an.S1()) {
                cb4 cb4Var = this.n0;
                if (cb4Var instanceof ynd) {
                    an.x1(((ynd) cb4Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            ec8Var.a();
            requestLayout();
            g22 emojiButton = ab8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(e22.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new mb8(this, b));
                    ofFloat.addListener(new hc8(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            g22 emojiButton2 = ab8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(e22.e, true);
            }
            i94 i94Var5 = this.Z1;
            if (i94Var5 != null) {
                this.a2 = false;
                if (an.D || an.E) {
                    i94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                ec8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(qj6 qj6Var) {
        lrb lrbVar = new lrb(getContext(), this.m1, this.M1, new de5((Object) this, (Object) qj6Var, (byte) 22));
        if (qj6Var != null) {
            ej6 ej6Var = qj6Var.z0;
            lrbVar.W1 = true;
            p04 p04Var = lrbVar.T1;
            p04 p04Var2 = lrbVar.S1;
            if (ej6Var != null) {
                lrbVar.a2 = ej6Var.d;
                lrbVar.b2 = false;
                p04Var2.setText(ej6Var.c);
                p04Var.setText(ej6Var.b);
                lrbVar.g2 = !TextUtils.isEmpty(ej6Var.b);
                lrbVar.h2 = ej6Var.f;
                lrbVar.i2 = ej6Var.e;
            } else {
                p04Var2.setText("");
                p04Var.setText("");
                lrbVar.h2 = true;
                lrbVar.i2 = false;
            }
            String M0 = oo6.M0(2131744091, null);
            y71 y71Var = lrbVar.V1;
            y71Var.i(M0, false, true);
            je4 je4Var = lrbVar.R1;
            if (je4Var != null) {
                je4Var.O(false);
            }
            y71Var.setEnabled(lrbVar.W0(p04Var2.getText().toString()));
            lrbVar.W1 = false;
        }
        lrbVar.setOnDismissListener(new ac8(this, (byte) 1));
        lrbVar.show();
        s0(true);
    }

    public final void F0(uq6 uq6Var, xfe xfeVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        s42 s42Var = new s42(getContext(), new jc8(this, xfeVar), false, true, false, this.m1);
        s42Var.g3 = new hoh((byte) 23);
        m32 m32Var = s42Var.E2;
        if (uq6Var != null && (messageMedia = uq6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            s42Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            s42Var.S0 = true;
            m32Var.setVisibility(8);
        } else if (this.A1) {
            s42Var.A4 = this.C1;
            s42Var.B4 = this.B1;
            s42Var.S0 = true;
            m32Var.setVisibility(8);
        } else {
            s42Var.S0 = true;
            m32Var.setVisibility(8);
        }
        s42Var.setOnDismissListener(new ac8(this, (byte) 0));
        s42Var.v0();
        s42Var.show();
    }

    public final void G0(cb4 cb4Var) {
        byte b = 1;
        if (cb4Var instanceof rg7) {
            o8 o8Var = this.n1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.n1.d(true);
            return;
        }
        int[] iArr = this.Y1;
        cb4Var.getLocationInWindow(iArr);
        float scaleX = cb4Var.getScaleX() * cb4Var.getWidth();
        oc8 oc8Var = this.v0;
        float scaleX2 = oc8Var.getScaleX() * scaleX;
        float scaleY = oc8Var.getScaleY() * cb4Var.getScaleY() * cb4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new tb8(this, cb4Var, b), this, 51, i, i2 - an.M(32.0f), true);
    }

    public final void H0(Runnable runnable, sc8 sc8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            rc8 rc8Var = new rc8(this, getContext());
            this.o1 = rc8Var;
            rc8Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new c7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new vb8(this));
            this.o1.setShownFromBottom(true);
        }
        rc8 rc8Var2 = this.o1;
        rc8Var2.d0 = z;
        rc8Var2.d();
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
            this.n1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(an.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(10000.0f), TLObject.FLAG_31));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(sc8Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        rc8 rc8Var3 = this.o1;
        if (z) {
            rc8Var3.setBackgroundDrawable(new so0(new to0(this.K1, rc8Var3, 5, false), measuredWidth, measuredHeight, mutate, an.O(8.3f)));
        } else {
            rc8Var3.setBackgroundDrawable(mutate);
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
                    this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new hc8(this, b)).start();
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
                ofFloat.addUpdateListener(new mb8(this, (byte) 2));
                ofFloat.addListener(new op4((byte) 16, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(c93.g);
                ofFloat.start();
            }
        }
    }

    @Override // d5b, c5b
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.a1 != z) {
            this.a1 = z;
            a8b a8bVar = this.b1;
            if (a8bVar != null) {
                a8bVar.d();
            }
            a8b a8bVar2 = new a8b(new lt4(z ? 0.0f : 1000.0f));
            this.b1 = a8bVar2;
            b8b b8bVar = new b8b();
            b8bVar.i = z ? 1000.0f : 0.0f;
            b8bVar.b(1250.0f);
            b8bVar.a(1.0f);
            a8bVar2.m = b8bVar;
            if (z) {
                lb8 lb8Var = this.Q0;
                lb8Var.setAlpha(0.0f);
                lb8Var.setVisibility(0);
            }
            this.b1.b(new y30(this, (byte) 8));
            this.b1.a(new pb8(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(cb4 cb4Var) {
        float f;
        float f2;
        x07 x07Var = this.j0;
        float f3 = x07Var != null ? 200.0f / x07Var.c : 200.0f;
        float f4 = 0.2f;
        if (cb4Var != null) {
            PointF position = cb4Var.getPosition();
            float min = Math.min(cb4Var.getHeight(), cb4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = x07Var != null ? 100.0f / x07Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                oc8 oc8Var = this.v0;
                if (i2 >= oc8Var.getChildCount()) {
                    break;
                }
                View childAt = oc8Var.getChildAt(i2);
                if (!(childAt instanceof cb4) || (childAt instanceof rg7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((cb4) childAt).getPosition();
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
        rm8 e = rm8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = rm8.e(i3).c();
        ezb ezbVar = this.g1;
        ezbVar.a = c;
        this.P1 = i != 2;
        y0(ezbVar, null, false);
        this.P1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.F0 = duration;
        duration.setInterpolator(c93.f);
        this.F0.addUpdateListener(new gm(this, viewGroup3, viewGroup4, (byte) 3));
        this.F0.addListener(new xs1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.F0.start();
    }

    public final void M0() {
        ec8 ec8Var = this.u1;
        ab8 ab8Var = this.P0;
        if (ab8Var != null) {
            if (ec8Var.c()) {
                ab8Var.a(R.drawable.input_smile);
            } else if (this.a2) {
                ab8Var.a(R.drawable.input_keyboard);
            } else {
                ab8Var.a(R.drawable.msg_add);
            }
        }
        boolean z = ec8Var.c() || this.a2;
        boolean z2 = !z;
        an.T3(1.0f, this.U0, z2, false);
        an.T3(1.0f, this.R0, z2, false);
        an.T3(1.0f, this.W0, z, false);
        an.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        cb4 cb4Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        ec8 ec8Var = this.u1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!ec8Var.c() || ec8Var.d) && this.d2 <= 0) || (cb4Var = this.n0) == null) ? 0.0f : view.getScaleY() * (-(cb4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(c93.h);
        this.O1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        if (this.n0 instanceof ynd) {
            ec8 ec8Var = this.u1;
            if ((ec8Var.c() || this.d2 > 0) && !ec8Var.d) {
                z = true;
                View view = this.B0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new zde((byte) 29, this, z)).start();
            }
        }
        z = false;
        View view2 = this.B0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new zde((byte) 29, this, z)).start();
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > an.M(50.0f) && this.b2 && !an.E && !an.S1()) {
            if (z) {
                this.g2 = i;
                wp7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                wp7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        ec8 ec8Var = this.u1;
        if (z4) {
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + (z ? this.g2 : this.f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = an.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                ec8Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        cb4 cb4Var = this.n0;
        if (cb4Var instanceof ynd) {
            z2 = ((ynd) cb4Var).getEditText().isFocused() && ec8Var.c();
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
            ec8Var.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new n18(this, view, (byte) 13)).start();
    }

    public final PointF V() {
        oc8 oc8Var = this.v0;
        int measuredWidth = oc8Var.getMeasuredWidth();
        int measuredHeight = oc8Var.getMeasuredHeight();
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
        oc8 oc8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i >= oc8Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = oc8Var.getChildAt(i);
                boolean z3 = childAt instanceof ynd;
                int i2 = this.l1;
                if (z3) {
                    CharSequence text = ((ynd) childAt).getText();
                    if (text instanceof Spanned) {
                        for (ao aoVar : (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(i2, aoVar.getDocumentId());
                            }
                            if (document != null) {
                                pn.g(i2).e(document);
                            }
                            gk4.I(i2);
                            if (vqb.u(document, gk4.M(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof gmb) {
                    TLRPC.Document sticker = ((gmb) childAt).getSticker();
                    gk4.I(i2);
                    if (vqb.u(sticker, gk4.M(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof l6a) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < oc8Var.getChildCount(); i3++) {
            View childAt2 = oc8Var.getChildAt(i3);
            if (childAt2 instanceof cb4) {
                ((cb4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        hrd.X(textView, fqd.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final if1 Y() {
        w4b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        if1 if1Var = new if1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new ezb(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        ub8 ub8Var = new ub8(this, (byte) 2);
        if1Var.B0 = (int) (0.5f * f);
        if1Var.C0 = (int) (f * 2.0f);
        if1Var.D0 = ub8Var;
        final byte b = 1;
        if1Var.E0 = true;
        if1Var.setStickyX(2);
        if1Var.setDelegate(this);
        if1Var.setMaxWidth(this.x1 - an.M(32.0f));
        if1Var.setTypeface(rm8.e(this.l1).j);
        if1Var.setType(3);
        df1 df1Var = this.Q1;
        if (df1Var != null) {
            df1Var.b(if1Var);
        } else {
            final al3 al3Var = this.S1;
            Objects.requireNonNull(al3Var);
            final byte b2 = 0;
            if1Var.setPositionProvider(new yb8(al3Var, b2));
            if1Var.setOnEditing(new ege() { // from class: zb8
                @Override // ege
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            al3Var.r(((Boolean) obj).booleanValue());
                            break;
                        default:
                            al3Var.I0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            if1Var.setOnSeek(new ege() { // from class: zb8
                @Override // ege
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            al3Var.r(((Boolean) obj).booleanValue());
                            break;
                        default:
                            al3Var.I0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.v0.addView(if1Var, hyg.c(-2.0f, -2));
        A0(if1Var, 1);
        W();
        x07 x07Var = this.j0;
        if (x07Var != null) {
            if1Var.j(1.0f / x07Var.c);
            if1Var.f(-(x07Var.k + x07Var.d));
        }
        return if1Var;
    }

    public final qj6 Z(ej6 ej6Var) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        oc8 oc8Var = this.v0;
        float measuredWidth = oc8Var.getMeasuredWidth() <= 0 ? this.x1 : oc8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - an.M(58.0f);
        qj6 qj6Var = new qj6(getContext(), K0, this.l1, ej6Var, measuredWidth / 360.0f, M);
        if (K0.x == oc8Var.getMeasuredWidth() / 2.0f) {
            qj6Var.setStickyX(2);
        }
        if (K0.y == oc8Var.getMeasuredHeight() / 2.0f) {
            qj6Var.setStickyY(2);
        }
        ezb ezbVar = this.g1;
        if (ezbVar != null && (i = ezbVar.a) != -47814) {
            qj6Var.setColor(i);
        }
        qj6Var.setDelegate(this);
        qj6Var.setMaxWidth(M);
        oc8Var.addView(qj6Var, hyg.c(-2.0f, -2));
        W();
        x07 x07Var = this.j0;
        if (x07Var != null) {
            qj6Var.j(1.0f / x07Var.c);
            qj6Var.f(-(x07Var.k + x07Var.d));
        }
        return qj6Var;
    }

    @Override // cb8, ya8
    public final void a() {
        C0(true);
    }

    public final uq6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        oc8 oc8Var = this.v0;
        float measuredWidth = oc8Var.getMeasuredWidth() <= 0 ? this.x1 : oc8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - an.M(58.0f);
        uq6 uq6Var = new uq6(getContext(), K0, this.l1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == oc8Var.getMeasuredWidth() / 2.0f) {
            uq6Var.setStickyX(2);
        }
        if (K0.y == oc8Var.getMeasuredHeight() / 2.0f) {
            uq6Var.setStickyY(2);
        }
        ezb ezbVar = this.g1;
        if (ezbVar != null && (i = ezbVar.a) != -47814) {
            uq6Var.setColor(i);
        }
        uq6Var.setDelegate(this);
        uq6Var.setMaxWidth(M);
        oc8Var.addView(uq6Var, hyg.c(-2.0f, -2));
        W();
        x07 x07Var = this.j0;
        if (x07Var != null) {
            uq6Var.j(1.0f / x07Var.c);
            uq6Var.f(-(x07Var.k + x07Var.d));
        }
        return uq6Var;
    }

    @Override // c5b, ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A8));
        hashSet.add(Integer.valueOf(fqd.b5));
        hashSet.add(Integer.valueOf(fqd.d5));
        hashSet.add(Integer.valueOf(fqd.l5));
        hashSet.add(Integer.valueOf(fqd.tf));
        hashSet.add(Integer.valueOf(fqd.wf));
        hashSet.add(Integer.valueOf(fqd.zf));
        hashSet.add(Integer.valueOf(fqd.Df));
        hashSet.add(Integer.valueOf(fqd.yf));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.vi));
        hashSet.add(Integer.valueOf(fqd.oi));
        hashSet.add(Integer.valueOf(fqd.ni));
        hashSet.add(Integer.valueOf(fqd.pi));
        hashSet.add(Integer.valueOf(fqd.qi));
        hashSet.add(Integer.valueOf(fqd.vf));
        hashSet.add(Integer.valueOf(fqd.uf));
        hashSet.add(Integer.valueOf(fqd.U6));
    }

    @Override // ya8
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final np8 b0(String str, boolean z) {
        float f;
        w4b w4bVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            lk4.g(e, true);
            f = 1.0f;
        }
        oc8 oc8Var = this.v0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.x1, oc8Var.getMeasuredWidth()) * 0.5d);
            w4bVar = new w4b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, oc8Var.getMeasuredHeight()) * 0.5d);
            w4bVar = new w4b(f * floor2, floor2);
        }
        w4b w4bVar2 = w4bVar;
        Pair P0 = an.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = w4bVar2.a;
            w4bVar2.a = w4bVar2.b;
            w4bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        np8 np8Var = new np8(context, V, w4bVar2, str, intValue);
        np8Var.setDelegate(this);
        oc8Var.addView(np8Var);
        W();
        return np8Var;
    }

    @Override // ya8
    public final void c(int i) {
        cb4 cb4Var = this.n0;
        if (cb4Var instanceof ynd) {
            A0((ynd) cb4Var, i);
            rm8 e = rm8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final ik9 c0(boolean z) {
        String str;
        w4b w4bVar = new w4b(an.M(106.0f), an.M(106.0f));
        PointF V = V();
        oc8 oc8Var = this.v0;
        if (oc8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < oc8Var.getChildCount(); i++) {
                    View childAt = oc8Var.getChildAt(i);
                    if (izg.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < an.M(6.0f)) {
                        break;
                    }
                }
                V.x = (oc8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (oc8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, oc8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, oc8Var.getMeasuredHeight(), 0.0f);
            }
        }
        ik9 ik9Var = new ik9(getContext(), V);
        ik9Var.w0 = new tsb(ik9Var);
        ik9Var.x0 = new tsb(ik9Var);
        ik9Var.y0 = new fk9(ik9Var);
        ik9Var.z0 = new fk9(ik9Var);
        go goVar = new go(ik9Var);
        ik9Var.B0 = goVar;
        go goVar2 = new go(ik9Var);
        ik9Var.C0 = goVar2;
        ik9Var.E0 = 1.0f;
        ik9Var.v0 = w4bVar;
        goVar2.f(true, 1.0f);
        goVar.f(true, 1.0f);
        ArrayList arrayList = c57.e0(aee.w0).h;
        fk9 fk9Var = ik9Var.y0;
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
        kl9 b = kl9.b(str);
        ik9Var.A0 = b;
        fk9Var.e(b);
        ik9Var.k();
        ik9Var.setDelegate(this);
        oc8Var.addView(ik9Var);
        W();
        if (z) {
            u0(ik9Var);
            w0(ik9Var);
        }
        return ik9Var;
    }

    public final l6a d0(String str, boolean z) {
        this.V1 = true;
        this.X1 = true;
        h0();
        oc8 oc8Var = this.v0;
        int measuredWidth = oc8Var.getMeasuredWidth();
        oc8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        w4b w4bVar = new w4b(floor, floor);
        l6a l6aVar = new l6a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - an.M(16.0f), (w4bVar.b / 2.0f) + an.M(72.0f)), w4bVar, str);
        l6aVar.setDelegate(this);
        oc8Var.addView(l6aVar);
        W();
        byte b = 0;
        if (z) {
            u0(l6aVar);
            post(new wb8(this, l6aVar, b));
        }
        this.X1 = false;
        return l6aVar;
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
        x07 x07Var;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (x07Var = this.j0) != null) {
            canvas.save();
            r1 = this.r0 ? 0 : an.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = x07Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * x07Var.e)) / x07Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * x07Var.f)) / x07Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final lc8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        x07 x07Var = this.j0;
        if (x07Var != null) {
            f = -(x07Var.k + x07Var.d);
            f2 = 0.75f / x07Var.c;
        } else {
            f = 0.0f;
        }
        ob6 ob6Var = new ob6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        lc8 lc8Var = new lc8(context, ob6Var.a, ob6Var.c, ob6Var.b, new w4b(floor, floor), document, obj);
        boolean N4 = hh7.N4(document);
        ImageReceiver imageReceiver = lc8Var.C0;
        if (N4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        lc8Var.setDelegate(this);
        this.v0.addView(lc8Var);
        W();
        return lc8Var;
    }

    public final ynd f0(boolean z) {
        w4b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        ynd yndVar = new ynd(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        ub8 ub8Var = new ub8(this, (byte) 0);
        yndVar.B0 = (int) (0.5f * f);
        yndVar.C0 = (int) (f * 2.0f);
        yndVar.D0 = ub8Var;
        float f2 = K0.x;
        oc8 oc8Var = this.v0;
        if (f2 == oc8Var.getMeasuredWidth() / 2.0f) {
            yndVar.setStickyX(2);
        }
        if (K0.y == oc8Var.getMeasuredHeight() / 2.0f) {
            yndVar.setStickyY(2);
        }
        yndVar.setDelegate(this);
        yndVar.setMaxWidth(this.x1 - an.M(32.0f));
        int i = this.l1;
        yndVar.setTypeface(rm8.e(i).j);
        yndVar.setType(rm8.e(i).h);
        oc8Var.addView(yndVar, hyg.c(-2.0f, -2));
        W();
        x07 x07Var = this.j0;
        if (x07Var != null) {
            yndVar.j(1.0f / x07Var.c);
            yndVar.f(-(x07Var.k + x07Var.d));
        }
        if (z) {
            u0(yndVar);
            yndVar.q();
            x0(yndVar, false);
            yndVar.getFocusedView().requestFocus();
            an.J3(yndVar.getFocusedView());
            this.o0 = true;
            int i2 = rm8.e(i).g;
            ab8 ab8Var = this.P0;
            ab8Var.d(i2, true);
            ab8Var.setOutlineType(rm8.e(i).h);
        }
        return yndVar;
    }

    public final o2f g0(l2f l2fVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        oc8 oc8Var = this.v0;
        float measuredWidth = oc8Var.getMeasuredWidth() <= 0 ? this.x1 : oc8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - an.M(58.0f);
        o2f o2fVar = new o2f(getContext(), K0, this.l1, l2fVar, measuredWidth / 240.0f, M);
        if (K0.x == oc8Var.getMeasuredWidth() / 2.0f) {
            o2fVar.setStickyX(2);
        }
        if (K0.y == oc8Var.getMeasuredHeight() / 2.0f) {
            o2fVar.setStickyY(2);
        }
        ezb ezbVar = this.g1;
        if (ezbVar != null && (i = ezbVar.a) != -47814) {
            o2fVar.setColor(i);
        }
        o2fVar.setDelegate(this);
        o2fVar.setMaxWidth(M);
        oc8Var.addView(o2fVar, hyg.c(-2.0f, -2));
        W();
        x07 x07Var = this.j0;
        if (x07Var != null) {
            o2fVar.j(1.0f / x07Var.c);
            o2fVar.f(-(x07Var.k + x07Var.d));
        }
        return o2fVar;
    }

    public int getAdditionalBottom() {
        return an.M(24.0f);
    }

    public int getAdditionalTop() {
        return an.M(48.0f);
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
        x07 x07Var = this.j0;
        if (x07Var != null) {
            return x07Var.d + x07Var.k;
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

    public List<TLRPC.InputDocument> getMasks() {
        ao[] aoVarArr;
        oc8 oc8Var = this.v0;
        int childCount = oc8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = oc8Var.getChildAt(i);
            if (childAt instanceof gmb) {
                TLRPC.Document sticker = ((gmb) childAt).getSticker();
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
            } else if (childAt instanceof ynd) {
                CharSequence text = ((ynd) childAt).getText();
                if ((text instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) != null) {
                    for (ao aoVar : aoVarArr) {
                        if (aoVar != null) {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(this.l1, aoVar.getDocumentId());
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
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public ar9 getRenderView() {
        return this.s0;
    }

    public cb4 getSelectedEntity() {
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

    @Override // jub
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
            oc8 oc8Var = this.v0;
            if (i >= oc8Var.getChildCount()) {
                return;
            }
            View childAt = oc8Var.getChildAt(i);
            if (childAt instanceof l6a) {
                byte b = 1;
                if (this.n0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(c93.h).withEndAction(new wb8(this, (l6a) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // ab4
    public final boolean i(cb4 cb4Var) {
        return x0(cb4Var, true);
    }

    public abstract void i0();

    public final rg7 j0() {
        int i = 0;
        while (true) {
            oc8 oc8Var = this.v0;
            if (i >= oc8Var.getChildCount()) {
                return null;
            }
            View childAt = oc8Var.getChildAt(i);
            if (childAt instanceof rg7) {
                return (rg7) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, vqb vqbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        oc8 oc8Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        rg7 rg7Var;
        kg7 kg7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        fj2 fj2Var;
        jdb jdbVar;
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
        sc8 sc8Var = this;
        nc8 nc8Var = sc8Var.s0;
        int i6 = 0;
        oc8 oc8Var2 = sc8Var.v0;
        byte b2 = 1;
        if (z) {
            createBitmap = nc8Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, oc8Var2.getMeasuredWidth()), Math.max(1, oc8Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                sc8Var.K0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < oc8Var2.getChildCount(); i++) {
                    if (oc8Var2.getChildAt(i) instanceof cb4) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = oc8Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = oc8Var2.getChildAt(i7);
                        if (childAt instanceof cb4) {
                            cb4 cb4Var = (cb4) childAt;
                            cb4Var.getPosition();
                            bie bieVar = new bie();
                            if (!(cb4Var instanceof if1)) {
                                if (arrayList != null) {
                                    boolean z12 = cb4Var instanceof ynd;
                                    int i8 = sc8Var.l1;
                                    if (z12) {
                                        bieVar.a = b2;
                                        ynd yndVar = (ynd) cb4Var;
                                        CharSequence text = yndVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            oc8Var = oc8Var2;
                                            ao[] aoVarArr = (ao[]) spanned2.getSpans(i6, text.length(), ao.class);
                                            if (aoVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < aoVarArr.length) {
                                                    ao aoVar = aoVarArr[i9];
                                                    ao[] aoVarArr2 = aoVarArr;
                                                    TLRPC.Document document = aoVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = pn.e(i8, aoVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        pn.g(i8).e(document);
                                                    }
                                                    aie aieVar = new aie();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    aieVar.document_id = aoVar.getDocumentId();
                                                    aieVar.document = document;
                                                    aieVar.offset = spanned2.getSpanStart(aoVar);
                                                    aieVar.length = spanned2.getSpanEnd(aoVar) - aieVar.offset;
                                                    gk4.I(i8);
                                                    aieVar.a = gk4.M(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(aieVar.a).exists()) {
                                                            break;
                                                        }
                                                        gk4.I(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        aieVar.a = gk4.M(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean U2 = hh7.U2(aieVar.document, z11);
                                                    if (U2 || o0(aieVar.document)) {
                                                        aieVar.c = (byte) (aieVar.c | (U2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (hh7.N4(aieVar.document)) {
                                                        aieVar.c = (byte) (aieVar.c | 8);
                                                    }
                                                    bieVar.k.add(aieVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        sc8Var.K0 = sc8Var.K0.multiply(valueOf).divide(sc8Var.K0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    aoVarArr = aoVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            oc8Var = oc8Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        bieVar.j = text.toString();
                                        bieVar.b = (byte) yndVar.getType();
                                        bieVar.l = yndVar.getSwatch().a;
                                        bieVar.m = yndVar.getTextSize();
                                        bieVar.n = yndVar.getTypeface();
                                        bieVar.p = yndVar.getAlign();
                                    } else {
                                        oc8Var = oc8Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (cb4Var instanceof gmb) {
                                            bieVar.a = (byte) 0;
                                            gmb gmbVar = (gmb) cb4Var;
                                            w4b baseSize = gmbVar.getBaseSize();
                                            bieVar.f = baseSize.a;
                                            bieVar.g = baseSize.b;
                                            bieVar.B = gmbVar.getSticker();
                                            bieVar.C = gmbVar.getParentObject();
                                            TLRPC.Document sticker = gmbVar.getSticker();
                                            gk4.I(aee.w0);
                                            bieVar.j = gk4.M(sticker, null, true, true).getAbsolutePath();
                                            if (hh7.U2(sticker, true) || o0(sticker)) {
                                                boolean U22 = hh7.U2(sticker, true);
                                                bieVar.b = (byte) (bieVar.b | (U22 ? (byte) 1 : (byte) 4));
                                                r21 = (U22 || o0(sticker)) ? gmbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    sc8Var.K0 = sc8Var.K0.multiply(valueOf2).divide(sc8Var.K0.gcd(valueOf2));
                                                }
                                            }
                                            if (hh7.N4(sticker)) {
                                                bieVar.l = -1;
                                                bieVar.b = (byte) (bieVar.b | 8);
                                            }
                                            if (gmbVar.y0) {
                                                bieVar.b = (byte) (bieVar.b | 2);
                                            }
                                        } else if (cb4Var instanceof np8) {
                                            np8 np8Var = (np8) cb4Var;
                                            bieVar.a = (byte) 2;
                                            w4b baseSize2 = np8Var.getBaseSize();
                                            bieVar.f = baseSize2.a;
                                            bieVar.g = baseSize2.b;
                                            bieVar.j = np8Var.q(i8);
                                            bieVar.u = np8Var.M0;
                                            if (np8Var.y0) {
                                                bieVar.b = (byte) (bieVar.b | 2);
                                            }
                                        } else if (cb4Var instanceof uq6) {
                                            uq6 uq6Var = (uq6) cb4Var;
                                            mq6 mq6Var = uq6Var.v0;
                                            bieVar.a = (byte) 3;
                                            bieVar.b = (byte) uq6Var.getType();
                                            bieVar.f = mq6Var.getWidth();
                                            bieVar.g = mq6Var.getHeight();
                                            bieVar.j = mq6Var.getText();
                                            bieVar.l = uq6Var.w0 ? uq6Var.getColor() : 0;
                                            bieVar.Q = mq6Var.H;
                                            bieVar.O = uq6Var.z0;
                                            TL_stories.MediaArea mediaArea2 = uq6Var.A0;
                                            bieVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = mq6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                aie aieVar2 = new aie();
                                                aieVar2.document_id = codeEmojiDocument.id;
                                                aieVar2.document = codeEmojiDocument;
                                                gk4.I(i8);
                                                aieVar2.a = gk4.M(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean U23 = hh7.U2(aieVar2.document, true);
                                                if (U23 || o0(aieVar2.document)) {
                                                    aieVar2.c = (byte) (aieVar2.c | (U23 ? (byte) 1 : (byte) 4));
                                                }
                                                bieVar.k.add(aieVar2);
                                            }
                                        } else if (cb4Var instanceof o2f) {
                                            o2f o2fVar = (o2f) cb4Var;
                                            mq6 mq6Var2 = o2fVar.v0;
                                            bieVar.a = (byte) 8;
                                            bieVar.b = (byte) o2fVar.getType();
                                            bieVar.f = mq6Var2.getWidth();
                                            bieVar.g = mq6Var2.getHeight();
                                            bieVar.j = mq6Var2.getText();
                                            bieVar.l = o2fVar.w0 ? o2fVar.getColor() : 0;
                                            bieVar.Q = mq6Var2.H;
                                            bieVar.P = o2fVar.z0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = o2fVar.z0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = mq6Var2.f.getColor();
                                            bieVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = mq6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                aie aieVar3 = new aie();
                                                aieVar3.document_id = codeEmojiDocument2.id;
                                                aieVar3.document = codeEmojiDocument2;
                                                gk4.I(i8);
                                                aieVar3.a = gk4.M(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean U24 = hh7.U2(aieVar3.document, true);
                                                if (U24 || o0(aieVar3.document)) {
                                                    aieVar3.c = (byte) (aieVar3.c | (U24 ? (byte) 1 : (byte) 4));
                                                }
                                                bieVar.k.add(aieVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(bieVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            bieVar.q = view.getWidth();
                                            bieVar.r = view.getHeight();
                                            bieVar.f = (view.getWidth() * scaleX) / oc8Var.getMeasuredWidth();
                                            bieVar.g = (view.getHeight() * scaleY) / oc8Var.getMeasuredHeight();
                                            bieVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / oc8Var.getMeasuredWidth();
                                            bieVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / oc8Var.getMeasuredHeight();
                                            bieVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            bieVar.y = ((view.getWidth() / 2.0f) + x) / oc8Var.getMeasuredWidth();
                                            bieVar.z = ((view.getHeight() / 2.0f) + y) / oc8Var.getMeasuredHeight();
                                            bieVar.w = bieVar.q / oc8Var.getMeasuredWidth();
                                            bieVar.x = bieVar.r / oc8Var.getMeasuredHeight();
                                            bieVar.v = scaleX;
                                            if (cb4Var instanceof rg7) {
                                                z9 = z7;
                                                if (cb4Var instanceof gmb) {
                                                    float u = ((gmb) cb4Var).C0.u();
                                                    float f = (bieVar.f / 2.0f) + bieVar.c;
                                                    float f2 = (bieVar.g / 2.0f) + bieVar.d;
                                                    float measuredWidth = oc8Var.getMeasuredWidth() / oc8Var.getMeasuredHeight();
                                                    if (u > 1.0f) {
                                                        float f3 = (bieVar.f * measuredWidth) / u;
                                                        bieVar.g = f3;
                                                        bieVar.r = (int) (bieVar.q / u);
                                                        bieVar.d = f2 - (f3 / 2.0f);
                                                    } else if (u < 1.0f) {
                                                        float f4 = (bieVar.g / measuredWidth) * u;
                                                        bieVar.f = f4;
                                                        bieVar.q = (int) (bieVar.r * u);
                                                        bieVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = bieVar.N;
                                                    if (mediaArea3 != null && (((z10 = cb4Var instanceof uq6)) || (cb4Var instanceof o2f) || (cb4Var instanceof qj6) || (cb4Var instanceof ik9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = bieVar.c;
                                                        float f6 = bieVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((bieVar.g / 2.0f) + bieVar.d) * 100.0f;
                                                        if (z10) {
                                                            mq6 mq6Var3 = ((uq6) cb4Var).v0;
                                                            mediaAreaCoordinates2.w = dd9.u((mq6Var3.M << 1) * scaleX, oc8Var.getMeasuredWidth(), f6, 100.0f);
                                                            bieVar.N.coordinates.h = dd9.u((mq6Var3.N << 1) * scaleY, oc8Var.getMeasuredHeight(), bieVar.g, 100.0f);
                                                        } else if (cb4Var instanceof o2f) {
                                                            mq6 mq6Var4 = ((o2f) cb4Var).v0;
                                                            mediaAreaCoordinates2.w = dd9.u((mq6Var4.M << 1) * scaleX, oc8Var.getMeasuredWidth(), f6, 100.0f);
                                                            bieVar.N.coordinates.h = dd9.u((mq6Var4.N << 1) * scaleY, oc8Var.getMeasuredHeight(), bieVar.g, 100.0f);
                                                        } else if (cb4Var instanceof qj6) {
                                                            fj6 fj6Var = ((qj6) cb4Var).v0;
                                                            mediaAreaCoordinates2.w = dd9.u((fj6Var.f << 1) * scaleX, oc8Var.getMeasuredWidth(), f6, 100.0f);
                                                            bieVar.N.coordinates.h = dd9.u((fj6Var.h << 1) * scaleY, oc8Var.getMeasuredHeight(), bieVar.g, 100.0f);
                                                        } else if (cb4Var instanceof ik9) {
                                                            ik9 ik9Var = (ik9) cb4Var;
                                                            float padding = ((ik9Var.getPadding() << 1) * scaleX) / oc8Var.getMeasuredWidth();
                                                            float padding2 = ((ik9Var.getPadding() << 1) * scaleX) / oc8Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = bieVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (bieVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (bieVar.g - padding2) * 100.0f;
                                                        }
                                                        bieVar.N.coordinates.rotation = ((-bieVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((uq6) cb4Var).v0.getRadius();
                                                        } else if (cb4Var instanceof o2f) {
                                                            radius = ((o2f) cb4Var).v0.getRadius();
                                                        } else if (cb4Var instanceof qj6) {
                                                            radius = ((qj6) cb4Var).v0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                rg7 rg7Var2 = (rg7) cb4Var;
                                                lg7 lg7Var = rg7Var2.w0;
                                                kg7 kg7Var2 = rg7Var2.v0;
                                                RectF rectF = an.P;
                                                z9 = z7;
                                                double r = rg7Var2.r(rectF);
                                                rectF.offset(kg7Var2.getX(), kg7Var2.getY());
                                                rectF.offset(lg7Var.getX(), lg7Var.getY());
                                                bieVar.N.coordinates.x = (((rectF.centerX() * scaleX) + uwb.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / oc8Var.getMeasuredWidth()) * 100.0f;
                                                bieVar.N.coordinates.y = (((rectF.centerY() * scaleY) + uwb.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / oc8Var.getMeasuredHeight()) * 100.0f;
                                                bieVar.N.coordinates.w = ((rectF.width() * scaleX) / oc8Var.getMeasuredWidth()) * 100.0f;
                                                bieVar.N.coordinates.h = ((rectF.height() * scaleY) / oc8Var.getMeasuredHeight()) * 100.0f;
                                                bieVar.N.coordinates.rotation = ((-bieVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = bieVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (cb4Var instanceof qj6) {
                                                qj6 qj6Var = (qj6) cb4Var;
                                                fj6 fj6Var2 = qj6Var.v0;
                                                bieVar.a = (byte) 7;
                                                if (fj6Var2.e()) {
                                                    bieVar.b = (byte) fj6Var2.getPreviewType();
                                                } else {
                                                    bieVar.b = (byte) qj6Var.getType();
                                                }
                                                bieVar.f = fj6Var2.getWidth();
                                                bieVar.g = fj6Var2.getHeight();
                                                bieVar.l = qj6Var.y0 ? qj6Var.getColor() : 0;
                                                bieVar.Q = fj6Var2.e;
                                                bieVar.a0 = qj6Var.z0;
                                                boolean z13 = fj6Var2.V;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = fj6Var2.a0;
                                                    if (z13 && imageReceiver5.B() && imageReceiver5.m() != null) {
                                                        lz5.z().L(new BitmapDrawable(imageReceiver5.m()), imageReceiver5.U, false);
                                                    }
                                                    ej6 ej6Var = bieVar.a0;
                                                    ej6Var.a |= 4;
                                                    ej6Var.i = fj6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                bieVar.N = tL_mediaAreaUrl;
                                                ej6 ej6Var2 = qj6Var.z0;
                                                if (ej6Var2 != null) {
                                                    TLRPC.WebPage webPage = ej6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? qj6Var.z0.c : qj6Var.z0.d.url;
                                                    bieVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (cb4Var instanceof ik9) {
                                                    ik9 ik9Var2 = (ik9) cb4Var;
                                                    bieVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    bieVar.N = tL_mediaAreaSuggestedReaction;
                                                    kl9 currentReaction = ik9Var2.getCurrentReaction();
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
                                                    bieVar.N.dark = ik9Var2.w0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = bieVar.N;
                                                    mediaArea4.flipped = ik9Var2.D0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (cb4Var instanceof l6a) {
                                                    l6a l6aVar = (l6a) cb4Var;
                                                    w4b baseSize3 = l6aVar.getBaseSize();
                                                    bieVar.f = baseSize3.a;
                                                    bieVar.g = baseSize3.b;
                                                    bieVar.a = (byte) 5;
                                                    if (vqbVar != null) {
                                                        bieVar.j = vqbVar.o0.getAbsolutePath();
                                                        bieVar.R = vqbVar.r0;
                                                        long j = vqbVar.q0;
                                                        bieVar.U = j;
                                                        float f7 = j;
                                                        bieVar.S = (long) (vqbVar.s0 * f7);
                                                        bieVar.T = (long) (vqbVar.t0 * f7);
                                                    }
                                                    bieVar.b = (byte) 4;
                                                    if (l6aVar.w0) {
                                                        bieVar.b = (byte) 6;
                                                    }
                                                } else if (cb4Var instanceof rg7) {
                                                    rg7 rg7Var3 = (rg7) cb4Var;
                                                    kg7 kg7Var3 = rg7Var3.v0;
                                                    ArrayList arrayList3 = rg7Var3.x0;
                                                    lg7 lg7Var2 = rg7Var3.w0;
                                                    bieVar.a = (byte) 6;
                                                    int width = rg7Var3.getWidth();
                                                    bieVar.q = width;
                                                    bieVar.f = width;
                                                    int height = rg7Var3.getHeight();
                                                    bieVar.r = height;
                                                    bieVar.g = height;
                                                    hh7 hh7Var = arrayList3.size() > 0 ? (hh7) arrayList3.get(0) : null;
                                                    if (hh7Var != null && (message = hh7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            bieVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= lg7Var2.getChildCount()) {
                                                                    fj2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = lg7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof fj2) {
                                                                    fj2Var = (fj2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (fj2Var == null || (jdbVar = fj2Var.H0) == null || (imageReceiver3 = jdbVar.d) == null) {
                                                                rg7Var = rg7Var3;
                                                                kg7Var = kg7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (vqbVar != null) {
                                                                        Matrix matrix = vqbVar.n0;
                                                                        if (vqbVar.K) {
                                                                            matrix.reset();
                                                                            if (lg7Var2.getChildCount() == 1) {
                                                                                view3 = lg7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof vf2 ? ((vf2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.Q0 / Math.max(1, vqbVar.k0), imageReceiver2.R0 / Math.max(1, vqbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.q() - ((vqbVar.k0 * max) / 2.0f), imageReceiver2.r() - ((vqbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(kg7Var.getX(), kg7Var.getY());
                                                                                matrix.postTranslate(lg7Var2.getX(), lg7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(rg7Var.getScaleX(), rg7Var.getScaleY(), rg7Var.getPivotX(), rg7Var.getPivotY());
                                                                                matrix.postRotate(rg7Var.getRotation(), rg7Var.getPivotX(), rg7Var.getPivotY());
                                                                                matrix.postTranslate(rg7Var.getX(), rg7Var.getY());
                                                                                matrix.postScale(1.0f / oc8Var.getWidth(), 1.0f / oc8Var.getHeight());
                                                                                matrix.postScale(vqbVar.i0, vqbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(bieVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                bieVar.q = view.getWidth();
                                                                bieVar.r = view.getHeight();
                                                                bieVar.f = (view.getWidth() * scaleX) / oc8Var.getMeasuredWidth();
                                                                bieVar.g = (view.getHeight() * scaleY2) / oc8Var.getMeasuredHeight();
                                                                bieVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / oc8Var.getMeasuredWidth();
                                                                bieVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / oc8Var.getMeasuredHeight();
                                                                bieVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                bieVar.y = ((view.getWidth() / 2.0f) + x2) / oc8Var.getMeasuredWidth();
                                                                bieVar.z = ((view.getHeight() / 2.0f) + y2) / oc8Var.getMeasuredHeight();
                                                                bieVar.w = bieVar.q / oc8Var.getMeasuredWidth();
                                                                bieVar.x = bieVar.r / oc8Var.getMeasuredHeight();
                                                                bieVar.v = scaleX;
                                                                if (cb4Var instanceof rg7) {
                                                                }
                                                                mediaArea = bieVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.u0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = an.M(110.0f);
                                                                    float q = imageReceiver3.q() + fj2Var.getX() + lg7Var2.getX() + fj2Var.C0;
                                                                    float r2 = imageReceiver3.r() + fj2Var.getY() + lg7Var2.getY() + fj2Var.D0;
                                                                    bie bieVar2 = new bie();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    bieVar2.a = (byte) 0;
                                                                    bieVar2.f = M;
                                                                    bieVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    bieVar2.B = document2;
                                                                    bieVar2.C = starGift;
                                                                    gk4.I(aee.w0);
                                                                    bieVar2.j = gk4.N(document2, true).getAbsolutePath();
                                                                    if (hh7.U2(document2, true) || o0(document2)) {
                                                                        boolean U25 = hh7.U2(document2, true);
                                                                        bieVar2.b = (byte) (bieVar2.b | (U25 ? (byte) 1 : (byte) 4));
                                                                        qi9 x3 = imageReceiver4.x();
                                                                        if (x3 != null && (U25 || o0(document2))) {
                                                                            r21 = x3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            sc8Var.K0 = sc8Var.K0.multiply(valueOf3).divide(sc8Var.K0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x4 = childAt.getX();
                                                                    float y3 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    bieVar2.q = i15;
                                                                    bieVar2.r = i15;
                                                                    bieVar2.f = (M * scaleX2) / oc8Var.getMeasuredWidth();
                                                                    bieVar2.g = (M * scaleY3) / oc8Var.getMeasuredHeight();
                                                                    bieVar2.c = (childAt.getWidth() / 2.0f) + x4;
                                                                    bieVar2.d = (childAt.getHeight() / 2.0f) + y3;
                                                                    float x5 = uwb.x(childAt.getWidth(), 2.0f, scaleX2, q * scaleX2);
                                                                    rg7Var = rg7Var3;
                                                                    kg7Var = kg7Var3;
                                                                    view = childAt;
                                                                    double d2 = x5;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x6 = uwb.x(childAt.getHeight(), 2.0f, scaleY3, r2 * scaleY3);
                                                                    bieVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x6)) + bieVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x6) + (Math.sin(rotation) * d2) + bieVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + bieVar2.c;
                                                                    bieVar2.c = f9;
                                                                    bieVar2.d = (f8 * scaleY3) + cos;
                                                                    bieVar2.c = f9 / oc8Var.getMeasuredWidth();
                                                                    bieVar2.d /= oc8Var.getMeasuredHeight();
                                                                    bieVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    bieVar2.v = scaleX2;
                                                                    arrayList.add(bieVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    rg7Var = rg7Var3;
                                                                    kg7Var = kg7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(bieVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                bieVar.q = view.getWidth();
                                                                bieVar.r = view.getHeight();
                                                                bieVar.f = (view.getWidth() * scaleX) / oc8Var.getMeasuredWidth();
                                                                bieVar.g = (view.getHeight() * scaleY22) / oc8Var.getMeasuredHeight();
                                                                bieVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / oc8Var.getMeasuredWidth();
                                                                bieVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / oc8Var.getMeasuredHeight();
                                                                bieVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                bieVar.y = ((view.getWidth() / 2.0f) + x22) / oc8Var.getMeasuredWidth();
                                                                bieVar.z = ((view.getHeight() / 2.0f) + y22) / oc8Var.getMeasuredHeight();
                                                                bieVar.w = bieVar.q / oc8Var.getMeasuredWidth();
                                                                bieVar.x = bieVar.r / oc8Var.getMeasuredHeight();
                                                                bieVar.v = scaleX;
                                                                if (cb4Var instanceof rg7) {
                                                                }
                                                                mediaArea = bieVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    rg7Var = rg7Var3;
                                                    kg7Var = kg7Var3;
                                                    view = childAt;
                                                    if (hh7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        bieVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) bieVar.N).channel = wp7.w1(i8).j1(-vqb.p(hh7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) bieVar.N;
                                                        Boolean C = vqb.C(hh7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? hh7Var.k.fwd_from.channel_post : hh7Var.i1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        bieVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(bieVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    bieVar.q = view.getWidth();
                                                    bieVar.r = view.getHeight();
                                                    bieVar.f = (view.getWidth() * scaleX) / oc8Var.getMeasuredWidth();
                                                    bieVar.g = (view.getHeight() * scaleY222) / oc8Var.getMeasuredHeight();
                                                    bieVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / oc8Var.getMeasuredWidth();
                                                    bieVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / oc8Var.getMeasuredHeight();
                                                    bieVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    bieVar.y = ((view.getWidth() / 2.0f) + x222) / oc8Var.getMeasuredWidth();
                                                    bieVar.z = ((view.getHeight() / 2.0f) + y222) / oc8Var.getMeasuredHeight();
                                                    bieVar.w = bieVar.q / oc8Var.getMeasuredWidth();
                                                    bieVar.x = bieVar.r / oc8Var.getMeasuredHeight();
                                                    bieVar.v = scaleX;
                                                    if (cb4Var instanceof rg7) {
                                                    }
                                                    mediaArea = bieVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(bieVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                bieVar.q = view.getWidth();
                                                bieVar.r = view.getHeight();
                                                bieVar.f = (view.getWidth() * scaleX) / oc8Var.getMeasuredWidth();
                                                bieVar.g = (view.getHeight() * scaleY2222) / oc8Var.getMeasuredHeight();
                                                bieVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / oc8Var.getMeasuredWidth();
                                                bieVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / oc8Var.getMeasuredHeight();
                                                bieVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                bieVar.y = ((view.getWidth() / 2.0f) + x2222) / oc8Var.getMeasuredWidth();
                                                bieVar.z = ((view.getHeight() / 2.0f) + y2222) / oc8Var.getMeasuredHeight();
                                                bieVar.w = bieVar.q / oc8Var.getMeasuredWidth();
                                                bieVar.x = bieVar.r / oc8Var.getMeasuredHeight();
                                                bieVar.v = scaleX;
                                                if (cb4Var instanceof rg7) {
                                                }
                                                mediaArea = bieVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            sc8Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            oc8Var2 = oc8Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(bieVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    bieVar.q = view.getWidth();
                                    bieVar.r = view.getHeight();
                                    bieVar.f = (view.getWidth() * scaleX) / oc8Var.getMeasuredWidth();
                                    bieVar.g = (view.getHeight() * scaleY22222) / oc8Var.getMeasuredHeight();
                                    bieVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / oc8Var.getMeasuredWidth();
                                    bieVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / oc8Var.getMeasuredHeight();
                                    bieVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    bieVar.y = ((view.getWidth() / 2.0f) + x22222) / oc8Var.getMeasuredWidth();
                                    bieVar.z = ((view.getHeight() / 2.0f) + y22222) / oc8Var.getMeasuredHeight();
                                    bieVar.w = bieVar.q / oc8Var.getMeasuredWidth();
                                    bieVar.x = bieVar.r / oc8Var.getMeasuredHeight();
                                    bieVar.v = scaleX;
                                    if (cb4Var instanceof rg7) {
                                    }
                                    mediaArea = bieVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    oc8Var = oc8Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && bieVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / oc8Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(bieVar.c * oc8Var.getMeasuredWidth(), bieVar.d * oc8Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((bieVar.f / 2.0f) / view.getScaleX()) * oc8Var.getMeasuredWidth(), ((bieVar.g / 2.0f) / view.getScaleY()) * oc8Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof ynd) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof rg7) {
                                                    rg7 rg7Var4 = (rg7) view2;
                                                    lg7 lg7Var3 = rg7Var4.w0;
                                                    boolean z14 = true;
                                                    rg7Var4.z0 = true;
                                                    int i17 = 0;
                                                    while (i17 < lg7Var3.getChildCount()) {
                                                        View childAt3 = lg7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof vf2) {
                                                            ((vf2) childAt3).rd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    rg7Var4.z0 = false;
                                                    int i18 = 0;
                                                    while (i18 < lg7Var3.getChildCount()) {
                                                        View childAt4 = lg7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof vf2) {
                                                            ((vf2) childAt4).rd = z15;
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
                                                Bitmap a = x33.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    lk4.f(e);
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
                                        imageReceiver.u0(true, false);
                                        i7 = i5 + 1;
                                        sc8Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        oc8Var2 = oc8Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                sc8Var = this;
                                b2 = b;
                                i6 = i3;
                                oc8Var2 = oc8Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((if1) cb4Var).y(oc8Var2.getMeasuredWidth(), oc8Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        oc8Var = oc8Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        sc8Var = this;
                        b2 = b;
                        i6 = i3;
                        oc8Var2 = oc8Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = nc8Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        sc8Var.K0 = BigInteger.ONE;
        i2 = 0;
        while (i < oc8Var2.getChildCount()) {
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
            i94 i94Var = this.Z1;
            if (i94Var == null || i94Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
            ofFloat.addUpdateListener(new mb8(this, b));
            this.c2 = true;
            ofFloat.addListener(new hc8(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        i94 i94Var;
        if (!this.a2 && (i94Var = this.Z1) != null && i94Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override // ab4
    public final boolean o() {
        return !(this.n0 instanceof rg7);
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        df1 df1Var = this.Q1;
        if (df1Var != null) {
            df1Var.f(null);
            ef1 ef1Var = df1Var.c;
            if (ef1Var != null) {
                ef1Var.e();
                df1Var.c = null;
            }
            df1Var.a.r(false);
        }
        this.S1.r(false);
        wk9 wk9Var = this.F1;
        if (wk9Var != null) {
            an.F2(wk9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ye1 ye1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = an.q.y;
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
        cb4 cb4Var = this.n0;
        if (cb4Var != null) {
            cb4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        df1 df1Var = this.Q1;
        if (df1Var != null && (ye1Var = df1Var.e) != null) {
            ye1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        cc8 cc8Var = this.w0;
        cc8Var.setPadding(cc8Var.getPaddingLeft(), an.M(12.0f), cc8Var.getPaddingRight(), cc8Var.getPaddingBottom());
        measureChild(cc8Var, i, i2);
        this.k0 = false;
        if (an.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (an.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // ab4
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(rm8 rm8Var, Integer num) {
        rm8Var.h(num.intValue(), true);
        rm8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(rm8Var.d());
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

    @Override // cb8
    public final void s(o31 o31Var) {
        boolean z = o31Var instanceof i31;
        vc8 vc8Var = this.H0;
        if (z || (o31Var instanceof k31)) {
            vc8Var.b(0.4f, 1.75f);
        } else {
            vc8Var.b(0.05f, 1.0f);
        }
        vc8Var.setDrawCenter(!(o31Var instanceof n31));
        nc8 nc8Var = this.s0;
        if (nc8Var.getCurrentBrush() instanceof n31) {
            this.G0 = true;
        }
        nc8Var.setBrush(o31Var);
        ezb ezbVar = this.g1;
        int i = ezbVar.a;
        ezbVar.a = rm8.e(this.l1).c();
        ezbVar.c = this.I0.get();
        y0(ezbVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(po0 po0Var) {
        this.K1 = po0Var;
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
            oc8 oc8Var = this.v0;
            if (i >= oc8Var.getChildCount()) {
                return;
            }
            View childAt = oc8Var.getChildAt(i);
            if (childAt instanceof gmb) {
                ImageReceiver imageReceiver = ((gmb) childAt).C0;
                qi9 x = imageReceiver.x();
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

    @Override // ya8
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            cb4 cb4Var = this.n0;
            if (cb4Var instanceof ynd) {
                this.u1.e = true;
                an.J3(((ynd) cb4Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new i07((Object) this, (byte) 11), 350L);
        ic8 ic8Var = new ic8(this, getContext(), this.m1, i);
        this.U1 = ic8Var;
        mub mubVar = this.s1;
        Objects.requireNonNull(mubVar);
        ic8Var.v1 = new i35((Object) mubVar, (byte) 28);
        boolean[] zArr = {true};
        ic8Var.setOnDismissListener(new xa6(this, zArr, i, (byte) 1));
        ic8Var.x1 = new vb8(this);
        ic8Var.F0(new q(this, zArr, ic8Var, (byte) 2));
        ic8Var.show();
        s0(true);
    }

    @Override // ab4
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

    public final void u0(cb4 cb4Var) {
        this.h0.b(cb4Var.getUUID(), new tb8(this, cb4Var, (byte) 0));
    }

    @Override // c5b, ypd
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override // ab4
    public final int[] v(cb4 cb4Var) {
        int i = (int) cb4Var.getPosition().x;
        int[] iArr = this.Y1;
        iArr[0] = i;
        iArr[1] = (int) cb4Var.getPosition().y;
        return iArr;
    }

    public final void v0(cb4 cb4Var) {
        cb4 cb4Var2 = this.n0;
        if (cb4Var == cb4Var2 && cb4Var2 != null) {
            cb4Var2.l(cb4Var2.r0, false);
            x0(null, true);
            if (cb4Var instanceof ynd) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(cb4Var);
        W();
        if (cb4Var != null) {
            UUID uuid = cb4Var.getUUID();
            zbe zbeVar = this.h0;
            zbeVar.b.remove(uuid);
            zbeVar.c.remove(uuid);
            an.h3(new u6e(zbeVar, (byte) 5));
        }
        vc8 vc8Var = this.H0;
        yo4 yo4Var = this.I0;
        vc8Var.setValueOverride(yo4Var);
        vc8Var.setShowPreview(true);
        float f = yo4Var.get();
        ezb ezbVar = this.g1;
        ezbVar.c = f;
        y0(ezbVar, null, false);
        if (this.X1 || !(cb4Var instanceof l6a)) {
            return;
        }
        nub nubVar = ((rtb) this).k2;
        cub cubVar = nubVar.b1;
        if (cubVar != null) {
            cubVar.s(null, null, true);
        }
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            rtbVar.h0();
        }
        dub dubVar = nubVar.g1;
        if (dubVar != null) {
            dubVar.setHasRoundVideo(false);
        }
        vqb vqbVar = nubVar.O1;
        if (vqbVar != null) {
            File file = vqbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                vqbVar = nubVar.O1;
                vqbVar.o0 = null;
            }
            if (vqbVar.p0 != null) {
                try {
                    new File(nubVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                nubVar.O1.p0 = null;
            }
        }
    }

    @Override // cb8
    public final rm8 w() {
        return rm8.e(this.l1);
    }

    public final void w0(cb4 cb4Var) {
        x0(cb4Var, true);
    }

    public final boolean x0(cb4 cb4Var, boolean z) {
        boolean z2;
        bvd bvdVar;
        bvd bvdVar2;
        wk9 wk9Var;
        int i;
        boolean z3 = cb4Var instanceof ynd;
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
            ynd yndVar = (ynd) cb4Var;
            int gravity = yndVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            ab8 ab8Var = this.P0;
            ab8Var.setAlignment(i2);
            jb8 typeface = yndVar.getTypeface();
            if (typeface != null) {
                ab8Var.setTypeface(typeface.a);
            }
            ab8Var.e(yndVar.getType(), true);
            this.y0.invalidate();
        }
        cb4 cb4Var2 = this.n0;
        if (cb4Var2 == null) {
            z2 = false;
        } else {
            if (cb4Var2 == cb4Var) {
                if (!cb4Var.i0) {
                    if (cb4Var instanceof uq6) {
                        uq6 uq6Var = (uq6) cb4Var;
                        uq6Var.setType((uq6Var.getType() + 1) % uq6Var.getTypesCount());
                        return true;
                    }
                    if (cb4Var instanceof o2f) {
                        o2f o2fVar = (o2f) cb4Var;
                        o2fVar.setType((o2fVar.getType() + 1) % o2fVar.getTypesCount());
                        return true;
                    }
                    if (cb4Var instanceof qj6) {
                        qj6 qj6Var = (qj6) cb4Var;
                        fj6 fj6Var = qj6Var.v0;
                        if (fj6Var.e()) {
                            fj6Var.setPreviewType(fj6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        qj6Var.setType(qj6Var.getNextType());
                        return true;
                    }
                    if (!this.o0) {
                        if (cb4Var instanceof ynd) {
                            this.q0 = true;
                            i0();
                            return true;
                        }
                        if (!(cb4Var instanceof ik9)) {
                            G0(cb4Var2);
                            return true;
                        }
                        ik9 ik9Var = (ik9) cb4Var;
                        if (this.I1 && this.G1 == cb4Var) {
                            ik9Var.q(true);
                            return true;
                        }
                        ik9 ik9Var2 = this.G1;
                        if (ik9Var2 != null && ik9Var2 != ik9Var && (wk9Var = this.F1) != null) {
                            wk9Var.animate().alpha(0.0f).setListener(new fc8(wk9Var, r2));
                            this.F1 = null;
                            this.I1 = false;
                            this.H1 = 0.0f;
                        }
                        if (this.F1 == null) {
                            wk9 wk9Var2 = new wk9(2, this.l1, new gx0(new ta3(), b), getContext(), LaunchActivity.R());
                            this.F1 = wk9Var2;
                            to0 to0Var = new to0(this.K1, wk9Var2, 0, false);
                            this.F1.setPadding(0, an.M(22.0f), 0, an.M(22.0f));
                            this.s1.addView(this.F1, hyg.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(fr2.p(-16777216, q28.E1));
                            this.F1.setDelegate(new gc8(this, to0Var, paint));
                            this.F1.m(null, null, true);
                        }
                        this.F1.setFragment(LaunchActivity.R());
                        this.G1 = ik9Var;
                        I0(true);
                        return true;
                    }
                    if (cb4Var2 instanceof ynd) {
                        an.J3(((ynd) cb4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            cb4Var2.l(cb4Var2.r0, false);
            cb4 cb4Var3 = this.n0;
            if (cb4Var3 instanceof ynd) {
                ((ynd) cb4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    an.x1(((ynd) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((cb4Var3 instanceof l6a) && (bvdVar2 = ((rtb) this).k2.d1) != null) {
                bvdVar2.r(false);
            }
            z2 = true;
        }
        cb4 cb4Var4 = this.n0;
        this.n0 = cb4Var;
        if ((cb4Var4 instanceof ynd) && TextUtils.isEmpty(((ynd) cb4Var4).getText()) && !(cb4Var4 instanceof if1)) {
            v0(cb4Var4);
        }
        cb4 cb4Var5 = this.n0;
        if (cb4Var4 != cb4Var5 && (cb4Var5 instanceof l6a) && (bvdVar = ((rtb) this).k2.d1) != null) {
            bvdVar.r(true);
        }
        cb4 cb4Var6 = this.n0;
        yo4 yo4Var = this.I0;
        ezb ezbVar = this.g1;
        vc8 vc8Var = this.H0;
        if (cb4Var6 != null) {
            cc8 cc8Var = this.u0;
            cb4Var6.r0 = cc8Var;
            cb4Var6.l(cc8Var, true);
            cb4 cb4Var7 = this.n0;
            if (cb4Var7 instanceof ynd) {
                ynd yndVar2 = (ynd) cb4Var7;
                yndVar2.getSwatch().c = ezbVar.c;
                yndVar2.E0 = false;
                z0(yndVar2.getSwatch());
                float f = (int) (this.l0.a / 9.0f);
                setTextWeightRange(yndVar2);
                vc8Var.setValueOverride(new cb6(yndVar2, f, z4 ? (byte) 1 : (byte) 0));
                vc8Var.setShowPreview(false);
            } else {
                vc8Var.setValueOverride(yo4Var);
                vc8Var.setShowPreview(true);
                ezbVar.c = yo4Var.get();
                y0(ezbVar, null, false);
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
            vc8Var.setValueOverride(yo4Var);
            vc8Var.setShowPreview(true);
            ezbVar.c = yo4Var.get();
            y0(ezbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(ezb ezbVar, Integer num, boolean z) {
        ezb ezbVar2 = this.g1;
        if (ezbVar2 != ezbVar) {
            ezbVar2.a = ezbVar.a;
            ezbVar2.b = ezbVar.b;
            ezbVar2.c = ezbVar.c;
            int i = this.l1;
            rm8.e(i).h(ezbVar.a, true);
            rm8.e(i).j(ezbVar.c);
        }
        int i2 = ezbVar.a;
        nc8 nc8Var = this.s0;
        nc8Var.setColor(i2);
        nc8Var.setBrushSize(ezbVar.c);
        int i3 = ezbVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            bc8 bc8Var = this.x0;
            if (bc8Var != null) {
                bc8Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new y94(this, num, i3, b));
            duration.start();
        }
        cb4 cb4Var = this.n0;
        if (cb4Var instanceof ynd) {
            if (this.P1) {
                return;
            }
            ((ynd) cb4Var).setSwatch(new ezb(ezbVar.b, ezbVar.c, ezbVar.a));
            return;
        }
        if (z) {
            if (cb4Var instanceof uq6) {
                ((uq6) cb4Var).setColor(ezbVar.a);
                ((uq6) this.n0).setType(3);
            } else if (cb4Var instanceof o2f) {
                ((o2f) cb4Var).setColor(ezbVar.a);
                ((o2f) this.n0).setType(3);
            } else if (cb4Var instanceof qj6) {
                ((qj6) cb4Var).setColor(ezbVar.a);
                ((qj6) this.n0).setType(0);
            }
        }
    }

    @Override // cb8
    public final void z() {
        H0(new ub8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(ezb ezbVar) {
        y0(ezbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
