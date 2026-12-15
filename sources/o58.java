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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class o58 extends kwa implements y38, c74, t38, iwa, jlb {
    public int A0;
    public gd9 A1;
    public float B0;
    public rc9 B1;
    public ValueAnimator C0;
    public float C1;
    public boolean D0;
    public boolean D1;
    public final r58 E0;
    public boolean E1;
    public final t64 F0;
    public cn0 F1;
    public final int G0;
    public final v10 G1;
    public BigInteger H0;
    public final clb H1;
    public TextView I0;
    public boolean I1;
    public TextView J0;
    public ObjectAnimator J1;
    public TextView K0;
    public boolean K1;
    public final z38 L0;
    public final td1 L1;
    public final v38 M0;
    public final whb M1;
    public final h48 N0;
    public final vl4 N1;
    public final ImageView O0;
    public final float[] O1;
    public final TextView P0;
    public d58 P1;
    public final TextView Q0;
    public boolean Q1;
    public final TextView R0;
    public boolean R1;
    public final Paint S0;
    public boolean S1;
    public final Paint T0;
    public final int[] T1;
    public float U0;
    public m54 U1;
    public boolean V0;
    public boolean V1;
    public jza W0;
    public boolean W1;
    public final y48 X0;
    public boolean X1;
    public final Paint Y0;
    public int Y1;
    public final Paint Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final l38 b0;
    public final cqb b1;
    public int b2;
    public final q38 c0;
    public boolean c1;
    public int c2;
    public final Bitmap d0;
    public jza d1;
    public boolean d2;
    public final zic e0;
    public float e1;
    public final rr3 f0;
    public final Paint f1;
    public final iu6 g0;
    public final int g1;
    public boolean h0;
    public final br5 h1;
    public ewa i0;
    public o8 i1;
    public boolean j0;
    public n58 j1;
    public e74 k0;
    public Rect k1;
    public boolean l0;
    public Runnable l1;
    public int m0;
    public Runnable m1;
    public boolean n0;
    public final mlb n1;
    public final boolean o0;
    public AnimatorSet o1;
    public final i58 p0;
    public final z48 p1;
    public final wb q0;
    public whb q1;
    public final x48 r0;
    public ArrayList r1;
    public final j58 s0;
    public int s1;
    public final FrameLayout t0;
    public int t1;
    public final k58 u0;
    public fp2 u1;
    public final x48 v0;
    public final boolean v1;
    public final FrameLayout w0;
    public final File w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final boolean y1;
    public int z0;
    public boolean z1;

    public o58(Context context, boolean z, File file, boolean z2, boolean z3, mlb mlbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, whb whbVar, int i3, int i4, iu6 iu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, clb clbVar) {
        super(context, activity);
        br5 br5Var;
        cn0 cn0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final rkb rkbVar = (rkb) this;
        t64 t64Var = new t64(rkbVar);
        this.F0 = t64Var;
        Paint paint = new Paint(1);
        this.S0 = paint;
        Paint paint2 = new Paint(1);
        this.T0 = paint2;
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.a1 = paint3;
        cqb cqbVar = new cqb(1.0f, 0.016773745f, -1);
        this.b1 = cqbVar;
        this.f1 = new Paint(1);
        vl4 vl4Var = new vl4((Object) rkbVar, (byte) 22);
        this.N1 = vl4Var;
        this.O1 = new float[2];
        this.R1 = false;
        this.T1 = new int[2];
        new dd7(rkbVar, (byte) 4);
        setDelegate(this);
        this.F1 = cn0Var;
        this.G1 = v10Var;
        this.v1 = z;
        this.w1 = file;
        this.x1 = z2;
        this.y1 = z3;
        this.n1 = mlbVar;
        this.s1 = i3;
        this.t1 = i4;
        this.H1 = clbVar;
        this.g1 = i;
        if (z2 && !z3 && whbVar != null && whbVar.L != null && !whbVar.v()) {
            this.M1 = whbVar;
            File file2 = whbVar.L;
            td1 td1Var = (file2 != null && file2.exists() && DictationAsr.I(i)) ? new td1(file2, vl4Var) : null;
            this.L1 = td1Var;
            if (td1Var != null) {
                td1Var.d = new m48(rkbVar, (byte) 0);
            }
        }
        br5 br5Var2 = new br5(s83Var);
        this.h1 = br5Var2;
        this.g0 = iu6Var;
        this.o0 = context instanceof BubbleActivity;
        nf8 e = nf8.e(i);
        e.i(0, true);
        cqbVar.a = e.c();
        cqbVar.c = e.i;
        rr3 rr3Var = new rr3("Paint", true);
        this.f0 = rr3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        zic zicVar = new zic();
        this.e0 = zicVar;
        zicVar.a = new rs6(rkbVar, (byte) 25);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        y58 y58Var = new y58(getPaintingSize(), null, i2, cn0Var);
        if (whbVar == null || !whbVar.u) {
            br5Var = br5Var2;
            cn0Var2 = cn0Var;
        } else {
            br5Var = br5Var2;
            cn0Var2 = null;
        }
        i58 i58Var = new i58(rkbVar, context, y58Var, bitmap, bitmap2, cn0Var2);
        this.p0 = i58Var;
        i58Var.setDelegate(new pd3(rkbVar, (byte) 25));
        i58Var.setUndoStore(zicVar);
        i58Var.setQueue(rr3Var);
        i58Var.setVisibility(4);
        byte b = 24;
        wb wbVar = new wb(b, context, rkbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        j58 j58Var = new j58(rkbVar, context, new ul4(rkbVar, b));
        this.s0 = j58Var;
        this.q1 = whbVar;
        this.r1 = arrayList;
        if (this.s1 > 0 && this.t1 > 0) {
            B0();
        }
        j58Var.setVisibility(4);
        this.r0 = new x48(rkbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.t0 = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, x2f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(vxb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: n48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                rkb rkbVar2 = rkbVar;
                switch (b3) {
                    case 0:
                        if (!rkbVar2.c1) {
                            if (!rkbVar2.V1) {
                                if (!rkbVar2.l0) {
                                    Runnable runnable = rkbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rkbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rkbVar2.m0(true);
                                break;
                            }
                        } else {
                            rkbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        i58 i58Var2 = rkbVar2.p0;
                        if (i58Var2 != null && (i58Var2.getCurrentBrush() instanceof d21)) {
                            i58Var2.b();
                            rkbVar2.L0.setSelectedIndex(1);
                            rkbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            rkbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        i58 i58Var3 = rkbVar2.p0;
                        zic zicVar2 = rkbVar2.e0;
                        if (zicVar2.a()) {
                            if (i58Var3 != null && (i58Var3.getCurrentBrush() instanceof d21)) {
                                i58Var3.b();
                                rkbVar2.L0.setSelectedIndex(1);
                                rkbVar2.s((e21) e21.a.get(0));
                            }
                            if (i58Var3 != null) {
                                i58Var3.a();
                            }
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            rkbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = rkbVar2.k0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (rkbVar2.V1) {
                            rkbVar2.m0(false);
                        }
                        rkbVar2.v0(rkbVar2.k0);
                        rkbVar2.x0(null, true);
                        break;
                    default:
                        rkbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, x2f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(vxb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(fi6.M0(2131746909, null));
        linearLayout.addView(go4.k(context, R.drawable.photo_zoomout), x2f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, x2f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 12));
        frameLayout.addView(linearLayout, x2f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.P0 = textView2;
        textView2.setBackground(vxb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(fi6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: n48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                rkb rkbVar2 = rkbVar;
                switch (b32) {
                    case 0:
                        if (!rkbVar2.c1) {
                            if (!rkbVar2.V1) {
                                if (!rkbVar2.l0) {
                                    Runnable runnable = rkbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rkbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rkbVar2.m0(true);
                                break;
                            }
                        } else {
                            rkbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        i58 i58Var2 = rkbVar2.p0;
                        if (i58Var2 != null && (i58Var2.getCurrentBrush() instanceof d21)) {
                            i58Var2.b();
                            rkbVar2.L0.setSelectedIndex(1);
                            rkbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            rkbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        i58 i58Var3 = rkbVar2.p0;
                        zic zicVar2 = rkbVar2.e0;
                        if (zicVar2.a()) {
                            if (i58Var3 != null && (i58Var3.getCurrentBrush() instanceof d21)) {
                                i58Var3.b();
                                rkbVar2.L0.setSelectedIndex(1);
                                rkbVar2.s((e21) e21.a.get(0));
                            }
                            if (i58Var3 != null) {
                                i58Var3.a();
                            }
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            rkbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = rkbVar2.k0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (rkbVar2.V1) {
                            rkbVar2.m0(false);
                        }
                        rkbVar2.v0(rkbVar2.k0);
                        rkbVar2.x0(null, true);
                        break;
                    default:
                        rkbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = zs8.l(frameLayout, textView2, x2f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Q0 = l;
        l.setBackground(vxb.c0(822083583, 7, -1));
        l.setText(fi6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        final byte b4 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: n48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                rkb rkbVar2 = rkbVar;
                switch (b32) {
                    case 0:
                        if (!rkbVar2.c1) {
                            if (!rkbVar2.V1) {
                                if (!rkbVar2.l0) {
                                    Runnable runnable = rkbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rkbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rkbVar2.m0(true);
                                break;
                            }
                        } else {
                            rkbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        i58 i58Var2 = rkbVar2.p0;
                        if (i58Var2 != null && (i58Var2.getCurrentBrush() instanceof d21)) {
                            i58Var2.b();
                            rkbVar2.L0.setSelectedIndex(1);
                            rkbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            rkbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        i58 i58Var3 = rkbVar2.p0;
                        zic zicVar2 = rkbVar2.e0;
                        if (zicVar2.a()) {
                            if (i58Var3 != null && (i58Var3.getCurrentBrush() instanceof d21)) {
                                i58Var3.b();
                                rkbVar2.L0.setSelectedIndex(1);
                                rkbVar2.s((e21) e21.a.get(0));
                            }
                            if (i58Var3 != null) {
                                i58Var3.a();
                            }
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            rkbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = rkbVar2.k0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (rkbVar2.V1) {
                            rkbVar2.m0(false);
                        }
                        rkbVar2.v0(rkbVar2.k0);
                        rkbVar2.x0(null, true);
                        break;
                    default:
                        rkbVar2.x0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = zs8.l(frameLayout, l, x2f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.R0 = l2;
        l2.setBackground(vxb.c0(822083583, 7, -1));
        l2.setText(fi6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        final byte b5 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: n48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                rkb rkbVar2 = rkbVar;
                switch (b32) {
                    case 0:
                        if (!rkbVar2.c1) {
                            if (!rkbVar2.V1) {
                                if (!rkbVar2.l0) {
                                    Runnable runnable = rkbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rkbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rkbVar2.m0(true);
                                break;
                            }
                        } else {
                            rkbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        i58 i58Var2 = rkbVar2.p0;
                        if (i58Var2 != null && (i58Var2.getCurrentBrush() instanceof d21)) {
                            i58Var2.b();
                            rkbVar2.L0.setSelectedIndex(1);
                            rkbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            rkbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        i58 i58Var3 = rkbVar2.p0;
                        zic zicVar2 = rkbVar2.e0;
                        if (zicVar2.a()) {
                            if (i58Var3 != null && (i58Var3.getCurrentBrush() instanceof d21)) {
                                i58Var3.b();
                                rkbVar2.L0.setSelectedIndex(1);
                                rkbVar2.s((e21) e21.a.get(0));
                            }
                            if (i58Var3 != null) {
                                i58Var3.a();
                            }
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            rkbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = rkbVar2.k0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (rkbVar2.V1) {
                            rkbVar2.m0(false);
                        }
                        rkbVar2.v0(rkbVar2.k0);
                        rkbVar2.x0(null, true);
                        break;
                    default:
                        rkbVar2.x0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, x2f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        k58 k58Var = new k58(rkbVar, context, e);
        this.u0 = k58Var;
        k58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        k58Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(k58Var, x2f.e(-1, ov7.o1, 80));
        z38 z38Var = new z38(context, (whbVar == null || whbVar.v() || whbVar.u || cn0Var == null) ? false : true);
        this.L0 = z38Var;
        z38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        z38Var.setDelegate(this);
        z38Var.setSelectedIndex(1);
        k58Var.addView(z38Var, x2f.c(48.0f, -1));
        v38 v38Var = new v38(context);
        this.M0 = v38Var;
        v38Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        v38Var.setVisibility(8);
        v38Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: o48
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                rkb rkbVar2 = rkbVar;
                switch (b7) {
                    case 0:
                        cqb cqbVar2 = rkbVar2.b1;
                        rkbVar2.z0(cqbVar2);
                        nf8.e(i5).j(cqbVar2.c);
                        break;
                    default:
                        rkbVar2.M0.setTypeface(nf8.e(i5).j);
                        break;
                }
            }
        });
        v38Var.setAlignment(nf8.e(i).g);
        k58Var.addView(v38Var, x2f.c(48.0f, -1));
        x48 x48Var = new x48(rkbVar, context, (byte) 0);
        this.v0 = x48Var;
        addView(x48Var, x2f.c(-1.0f, -1));
        h48 h48Var = new h48(context);
        this.N0 = h48Var;
        h48Var.setVisibility(8);
        h48Var.setOnItemClickListener(new xk4(rkbVar, (byte) 16));
        v38Var.setTypefaceListView(h48Var);
        x48Var.addView(h48Var, x2f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(vxb.u0(vxb.A8, br5Var));
        y48 y48Var = new y48(rkbVar, context);
        this.X0 = y48Var;
        y48Var.setVisibility(8);
        y48Var.setColorPalette(nf8.e(i));
        y48Var.setColorListener(new dx(rkbVar, (byte) 11));
        k58Var.addView(y48Var, x2f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        l38 l38Var = new l38(context);
        this.b0 = l38Var;
        l38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        l38Var.setBackground(vxb.c0(1090519039, 1, -1));
        k58Var.addView(l38Var, x2f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        l38Var.setOnClickListener(new View.OnClickListener() { // from class: n48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                rkb rkbVar2 = rkbVar;
                switch (b32) {
                    case 0:
                        if (!rkbVar2.c1) {
                            if (!rkbVar2.V1) {
                                if (!rkbVar2.l0) {
                                    Runnable runnable = rkbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    rkbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                rkbVar2.m0(true);
                                break;
                            }
                        } else {
                            rkbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        i58 i58Var2 = rkbVar2.p0;
                        if (i58Var2 != null && (i58Var2.getCurrentBrush() instanceof d21)) {
                            i58Var2.b();
                            rkbVar2.L0.setSelectedIndex(1);
                            rkbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            rkbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        i58 i58Var3 = rkbVar2.p0;
                        zic zicVar2 = rkbVar2.e0;
                        if (zicVar2.a()) {
                            if (i58Var3 != null && (i58Var3.getCurrentBrush() instanceof d21)) {
                                i58Var3.b();
                                rkbVar2.L0.setSelectedIndex(1);
                                rkbVar2.s((e21) e21.a.get(0));
                            }
                            if (i58Var3 != null) {
                                i58Var3.a();
                            }
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            rkbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = rkbVar2.k0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (rkbVar2.V1) {
                            rkbVar2.m0(false);
                        }
                        rkbVar2.v0(rkbVar2.k0);
                        rkbVar2.x0(null, true);
                        break;
                    default:
                        rkbVar2.x0(null, true);
                        break;
                }
            }
        });
        q38 q38Var = new q38(context);
        this.c0 = q38Var;
        q38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        q38Var.setBackground(vxb.c0(1090519039, 1, -1));
        q38Var.setOnClickListener(new rx4(rkbVar, context, e, (byte) 13));
        k58Var.addView(q38Var, x2f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        r58 r58Var = new r58(context);
        this.E0 = r58Var;
        r58Var.setColorSwatch(cqbVar);
        r58Var.setRenderView(i58Var);
        r58Var.setValueOverride(t64Var);
        cqbVar.c = t64Var.get();
        final byte b8 = 0;
        r58Var.setOnUpdate(new Runnable() { // from class: o48
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                rkb rkbVar2 = rkbVar;
                switch (b72) {
                    case 0:
                        cqb cqbVar2 = rkbVar2.b1;
                        rkbVar2.z0(cqbVar2);
                        nf8.e(i5).j(cqbVar2.c);
                        break;
                    default:
                        rkbVar2.M0.setTypeface(nf8.e(i5).j);
                        break;
                }
            }
        });
        addView(r58Var, x2f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w0 = frameLayout2;
        addView(frameLayout2, x2f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(cqbVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.p1 = new z48(rkbVar, mlbVar, new j85(rkbVar, mlbVar, (byte) 18));
        yz3.y1 = 1;
    }

    public static void A0(pvb pvbVar, int i) {
        pvbVar.setAlign(i);
        int i2 = 2;
        pvbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = fi6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        pvbVar.getEditText().setTextAlignment(i2);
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

    private ewa getPaintingSize() {
        ewa ewaVar = this.i0;
        if (ewaVar != null) {
            return ewaVar;
        }
        ewa ewaVar2 = new ewa(1080.0f, 1920.0f);
        this.i0 = ewaVar2;
        return ewaVar2;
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
            j58 j58Var = this.s0;
            if (i >= j58Var.getChildCount()) {
                return;
            }
            View childAt = j58Var.getChildAt(i);
            if (childAt instanceof qdb) {
                ImageReceiver imageReceiver = ((qdb) childAt).z0;
                ab9 y = imageReceiver.y();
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
        cqb cqbVar = this.b1;
        int i2 = cqbVar.a;
        cqbVar.a = i;
        y0(cqbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        e74 e74Var = this.k0;
        if (e74Var instanceof pvb) {
            ((pvb) e74Var).setType(i);
        }
        nf8 e = nf8.e(this.g1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(e74 e74Var) {
        boolean z = e74Var instanceof yd1;
        r58 r58Var = this.E0;
        if (z) {
            r58Var.b(0.3f, 1.1f);
        } else {
            r58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, x2f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(fi6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = vxb.c6;
        br5 br5Var = this.h1;
        xyb.R(textView2, vxb.c0(vxb.u0(i, br5Var), 7, -1), null, xyb.M(i), br5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        final byte b2 = 1;
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        final byte b3 = 2;
        this.I0.setOnClickListener(new View.OnClickListener(this) { // from class: j48
            public final /* synthetic */ o58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                o58 o58Var = this.b;
                switch (b4) {
                    case 0:
                        o58Var.t0();
                        break;
                    case 1:
                        o58Var.L0(2);
                        if (!(o58Var.k0 instanceof pvb)) {
                            o58Var.Q1 = true;
                            o58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!o58Var.l0) {
                            o58Var.L0(0);
                            break;
                        } else {
                            o58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.I0, x2f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(fi6.M0(2131746918, null).toUpperCase());
        xyb.R(this.J0, vxb.c0(vxb.u0(i, br5Var), 7, -1), null, xyb.M(i), br5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: j48
            public final /* synthetic */ o58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                o58 o58Var = this.b;
                switch (b4) {
                    case 0:
                        o58Var.t0();
                        break;
                    case 1:
                        o58Var.L0(2);
                        if (!(o58Var.k0 instanceof pvb)) {
                            o58Var.Q1 = true;
                            o58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!o58Var.l0) {
                            o58Var.L0(0);
                            break;
                        } else {
                            o58Var.x0(null, true);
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
        this.x0.addView(this.J0, x2f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(fi6.M0(2131746917, null).toUpperCase());
        xyb.R(this.K0, vxb.c0(vxb.u0(i, br5Var), 7, -1), null, xyb.M(i), br5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: j48
            public final /* synthetic */ o58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                o58 o58Var = this.b;
                switch (b4) {
                    case 0:
                        o58Var.t0();
                        break;
                    case 1:
                        o58Var.L0(2);
                        if (!(o58Var.k0 instanceof pvb)) {
                            o58Var.Q1 = true;
                            o58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!o58Var.l0) {
                            o58Var.L0(0);
                            break;
                        } else {
                            o58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.K0, x2f.l(1.0f, 0, -2));
    }

    @Override // c74
    public final void A(e74 e74Var) {
        I0(false);
        G0(e74Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, j58] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        ooc oocVar;
        float f;
        e74 e74Var;
        e74 e74Var2;
        ly3[] ly3VarArr;
        e74 e74Var3;
        ArrayList arrayList = this.r1;
        if (arrayList == null) {
            return;
        }
        whb whbVar = this.q1;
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
            ooc oocVar2 = (ooc) arrayList.get(i2);
            byte b = oocVar2.a;
            if (b == 11) {
                if (yd1Var != null) {
                    yd1Var.u(oocVar2.V, oocVar2.W, oocVar2.j, oocVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    yd1 Y = Y();
                    Y.setType(oocVar2.b);
                    Y.setTypeface(oocVar2.n);
                    Y.setBaseFontSize(oocVar2.m);
                    A0(Y, oocVar2.p);
                    cqb swatch = Y.getSwatch();
                    swatch.a = oocVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(oocVar2.V, oocVar2.W, oocVar2.j, oocVar2.X);
                    f = 1.0f;
                    i = i2;
                    yd1Var = Y;
                    e74Var3 = Y;
                    oocVar = oocVar2;
                    e74Var = e74Var3;
                }
            } else if (b == 0) {
                g58 e0 = e0(oocVar2.C, oocVar2.B);
                if ((oocVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = oocVar2.q;
                layoutParams.height = oocVar2.r;
                f = 1.0f;
                i = i2;
                e74Var3 = e0;
                oocVar = oocVar2;
                e74Var = e74Var3;
            } else {
                if (b == 1) {
                    pvb f0 = f0(z);
                    f0.setType(oocVar2.b);
                    f0.setTypeface(oocVar2.n);
                    f0.setBaseFontSize(oocVar2.m);
                    SpannableString spannableString = new SpannableString(oocVar2.j);
                    ArrayList arrayList2 = oocVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        noc nocVar = (noc) r3.get(r6);
                        Object obj = r3;
                        bn bnVar = new bn(nocVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = nocVar.offset;
                        spannableString.setSpan(bnVar, i3, nocVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = oy3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (ly3VarArr = (ly3[]) ((Spanned) m).getSpans(0, m.length(), ly3.class)) != null) {
                        for (ly3 ly3Var : ly3VarArr) {
                            ly3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, oocVar2.p);
                    cqb swatch2 = f0.getSwatch();
                    swatch2.a = oocVar2.l;
                    f0.setSwatch(swatch2);
                    e74Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        ii8 b0 = b0(oocVar2.j, false);
                        b0.J0 = oocVar2.u;
                        b0.D0 = false;
                        if ((oocVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((oocVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = oocVar2.q;
                        layoutParams2.height = oocVar2.r;
                        e74Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = whbVar.v;
                        boolean z2 = whbVar.K;
                        this.Q1 = true;
                        f = 1.0f;
                        oocVar = oocVar2;
                        e74 f58Var = new f58(this, getContext(), V(), arrayList3, this.F1, z2, this.G1);
                        f58Var.setDelegate(this);
                        r15.addView(f58Var);
                        W();
                        if (oocVar.q > 0 && oocVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = f58Var.getLayoutParams();
                            layoutParams3.width = oocVar.q;
                            layoutParams3.height = oocVar.r;
                        }
                        e74Var = f58Var;
                    } else {
                        oocVar = oocVar2;
                        f = 1.0f;
                        if (b == 3) {
                            kk6 a0 = a0(oocVar.O, oocVar.N);
                            int i4 = oocVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(oocVar.b);
                            e74Var = a0;
                        } else {
                            if (b == 8) {
                                k7d k7dVar = oocVar.P;
                                if (k7dVar != null) {
                                    n7d g0 = g0(k7dVar);
                                    int i5 = oocVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(oocVar.b);
                                    e74Var = g0;
                                }
                            } else if (b == 7) {
                                gd6 Z = Z(oocVar.a0);
                                vc6 vc6Var = Z.s0;
                                int i6 = oocVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = vc6Var.e();
                                int i7 = vc6Var.h;
                                int i8 = vc6Var.f;
                                if (e) {
                                    vc6Var.setPreviewType(oocVar.b);
                                }
                                byte b2 = oocVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    vc6Var.d();
                                    oocVar.q = ((int) Math.ceil(vc6Var.b0)) + i8 + i8;
                                    oocVar.r = ((int) Math.ceil(vc6Var.c0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.t1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    e74Var = Z;
                                }
                            } else if (b == 4) {
                                rc9 c0 = c0(false);
                                c0.s(ud9.d(oocVar.N.reaction), false);
                                if (oocVar.N.flipped) {
                                    c0.r(false);
                                }
                                e74Var = c0;
                                if (oocVar.N.dark) {
                                    c0.q(false);
                                    e74Var = c0;
                                }
                            } else if (b == 5 && whbVar.o0 != null) {
                                ky9 d0 = d0(whbVar.p0, false);
                                nlb nlbVar = ((rkb) this).f2;
                                clb clbVar = nlbVar.Y0;
                                if (clbVar != null) {
                                    clbVar.x = d0;
                                    mpc mpcVar = clbVar.y;
                                    if (mpcVar != null) {
                                        mpcVar.z0(d0.w0);
                                    }
                                }
                                dlb dlbVar = nlbVar.d1;
                                if (dlbVar != null) {
                                    dlbVar.setHasRoundVideo(true);
                                }
                                e74Var = d0;
                                if ((oocVar.b & 2) != 0) {
                                    boolean z3 = !d0.t0;
                                    d0.t0 = z3;
                                    d0.u0.f(z3, true);
                                    d0.invalidate();
                                    e74Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                oocVar = oocVar2;
                f = 1.0f;
                e74Var = e74Var2;
            }
            e74Var.setX((oocVar.c * this.s1) - (((f - oocVar.v) * oocVar.q) / 2.0f));
            e74Var.setY((oocVar.d * this.t1) - (((f - oocVar.v) * oocVar.r) / 2.0f));
            e74Var.setPosition(new PointF((oocVar.q / 2.0f) + e74Var.getX(), (oocVar.r / 2.0f) + e74Var.getY()));
            e74Var.setScale(oocVar.v);
            e74Var.setRotation((float) (((-oocVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.c1 != z) {
            this.c1 = z;
            jza jzaVar = this.d1;
            if (jzaVar != null) {
                jzaVar.d();
            }
            jza jzaVar2 = new jza(new so4(z ? 0.0f : 1000.0f));
            this.d1 = jzaVar2;
            kza kzaVar = new kza();
            kzaVar.i = z ? 1000.0f : 0.0f;
            kzaVar.b(1250.0f);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            byte b = 0;
            final boolean[] zArr = {this.p1.c() || this.Y1 > 0};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.d1.b(new ov3() { // from class: k48
                @Override // ov3
                public final void a(jza jzaVar3, float f, float f2) {
                    float f3;
                    o58 o58Var = o58.this;
                    k58 k58Var = o58Var.u0;
                    float f4 = f / 1000.0f;
                    o58Var.e1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(o58Var.e1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(o58Var.e1, 0.25f) / 0.25f));
                    y48 y48Var = o58Var.X0;
                    float f6 = o58Var.e1;
                    boolean z2 = z;
                    y48Var.I1(z2, f6);
                    q38 q38Var = o58Var.c0;
                    q38Var.setProgress(o58Var.e1);
                    l38 l38Var = o58Var.b0;
                    l38Var.setProgress(o58Var.e1);
                    o58Var.x0.setTranslationY(bm.M(32.0f) * o58Var.e1);
                    AnimatorSet animatorSet = o58Var.o1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = o58Var.e1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        q38Var.setAlpha(bm.U1(f8, f3, f7));
                        l38Var.setAlpha(bm.U1(f8, z2 ? 1.0f : 0.0f, f7));
                        k58Var.setTranslationY(translationY - ((bm.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    k58Var.invalidate();
                    if (viewGroup == o58Var.M0) {
                        o58Var.v0.invalidate();
                    }
                }
            });
            this.d1.a(new l48(this, z, b));
            this.d1.h();
            if (z) {
                y48 y48Var = this.X0;
                y48Var.setVisibility(0);
                y48Var.setSelectedColorIndex(nf8.e(this.g1).d());
            }
        }
    }

    @Override // t38
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        v38 v38Var = this.M0;
        z48 z48Var = this.p1;
        byte b = 1;
        if (i == 1) {
            m54 m54Var = this.U1;
            boolean z = m54Var != null && m54Var.getVisibility() == 0;
            m54 m54Var2 = this.U1;
            mlb mlbVar = this.n1;
            if (m54Var2 != null && m54Var2.d1 != wkc.t0) {
                mlbVar.removeView(m54Var2);
                m54Var2 = null;
                this.U1 = null;
            }
            if (m54Var2 == null) {
                m54 m54Var3 = new m54(null, true, false, false, getContext(), false, null, null, true, this.h1, false, false);
                this.U1 = m54Var3;
                m54Var3.x2 = false;
                m54Var3.V0 = true;
                m54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.U1.setForseMultiwindowLayout(true);
                }
                this.U1.setDelegate(new h58(this));
                mlbVar.addView(this.U1);
            }
            this.U1.setVisibility(0);
            this.V1 = true;
            m54 m54Var4 = this.U1;
            if (this.a2 <= 0) {
                if (bm.R1()) {
                    this.a2 = bm.M(150.0f);
                } else {
                    this.a2 = ij7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.b2;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.b2 = i2;
                } else {
                    i2 = ij7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.b2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.a2;
            }
            int paddingUnderContainer = mlbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            m54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                e74 e74Var = this.k0;
                if (e74Var instanceof pvb) {
                    bm.w1(((pvb) e74Var).getEditText());
                }
            }
            this.Y1 = paddingUnderContainer;
            z48Var.a();
            requestLayout();
            p02 emojiButton = v38Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            if (!z) {
                if (this.W1) {
                    this.Z1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, 0.0f);
                    ofFloat.addUpdateListener(new i48(this, b));
                    ofFloat.addListener(new c58(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            p02 emojiButton2 = v38Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            m54 m54Var5 = this.U1;
            if (m54Var5 != null) {
                this.V1 = false;
                if (bm.D || bm.E) {
                    m54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Y1 = 0;
                z48Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(gd6 gd6Var) {
        lib libVar = new lib(getContext(), this.h1, this.H1, new j85(this, gd6Var, (byte) 20));
        if (gd6Var != null) {
            uc6 uc6Var = gd6Var.w0;
            libVar.T1 = true;
            xw3 xw3Var = libVar.Q1;
            xw3 xw3Var2 = libVar.P1;
            if (uc6Var != null) {
                libVar.X1 = uc6Var.d;
                libVar.Y1 = false;
                xw3Var2.setText(uc6Var.c);
                xw3Var.setText(uc6Var.b);
                libVar.d2 = !TextUtils.isEmpty(uc6Var.b);
                libVar.e2 = uc6Var.f;
                libVar.f2 = uc6Var.e;
            } else {
                xw3Var2.setText("");
                xw3Var.setText("");
                libVar.e2 = true;
                libVar.f2 = false;
            }
            String M0 = fi6.M0(2131744198, null);
            o61 o61Var = libVar.S1;
            o61Var.i(M0, false, true);
            ea4 ea4Var = libVar.O1;
            if (ea4Var != null) {
                ea4Var.O(false);
            }
            o61Var.setEnabled(libVar.V0(xw3Var2.getText().toString()));
            libVar.T1 = false;
        }
        libVar.setOnDismissListener(new w48(this, (byte) 1));
        libVar.show();
        s0(true);
    }

    public final void F0(kk6 kk6Var, jmc jmcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new e58(this, jmcVar), false, true, false, this.h1);
        b32Var.d3 = new iuf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (kk6Var != null && (messageMedia = kk6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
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
        b32Var.setOnDismissListener(new w48(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(e74 e74Var) {
        byte b = 1;
        if (e74Var instanceof ha7) {
            o8 o8Var = this.i1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.i1.d(true);
            return;
        }
        int[] iArr = this.T1;
        e74Var.getLocationInWindow(iArr);
        float scaleX = e74Var.getScaleX() * e74Var.getWidth();
        j58 j58Var = this.s0;
        float scaleX2 = j58Var.getScaleX() * scaleX;
        float scaleY = j58Var.getScaleY() * e74Var.getScaleY() * e74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new q48(this, e74Var, b), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, o58 o58Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.i1;
        if (o8Var != null && o8Var.isShowing()) {
            this.i1.d(true);
            return;
        }
        if (this.j1 == null) {
            this.k1 = new Rect();
            n58 n58Var = new n58(this, getContext());
            this.j1 = n58Var;
            n58Var.setAnimationEnabled(true);
            this.j1.setOnTouchListener(new c7(this, (byte) 12));
            this.j1.setDispatchKeyEventListener(new s48(this));
            this.j1.setShownFromBottom(true);
        }
        n58 n58Var2 = this.j1;
        n58Var2.a0 = z;
        n58Var2.d();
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
        this.i1.showAtLocation(o58Var, i, measuredWidth, measuredHeight);
        o8.i(this.j1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        n58 n58Var3 = this.j1;
        if (z) {
            n58Var3.setBackgroundDrawable(new fn0(new gn0(this.F1, n58Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
        } else {
            n58Var3.setBackgroundDrawable(mutate);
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
                    this.A1.animate().alpha(0.0f).setDuration(150L).setListener(new c58(this, b)).start();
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
                ofFloat.addUpdateListener(new i48(this, (byte) 2));
                ofFloat.addListener(new dj4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        }
    }

    @Override // kwa, jwa
    public final int J() {
        return this.p1.l - this.n1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.V0 != z) {
            this.V0 = z;
            jza jzaVar = this.W0;
            if (jzaVar != null) {
                jzaVar.d();
            }
            jza jzaVar2 = new jza(new so4(z ? 0.0f : 1000.0f));
            this.W0 = jzaVar2;
            kza kzaVar = new kza();
            kzaVar.i = z ? 1000.0f : 0.0f;
            kzaVar.b(1250.0f);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            if (z) {
                h48 h48Var = this.N0;
                h48Var.setAlpha(0.0f);
                h48Var.setVisibility(0);
            }
            this.W0.b(new p20(this, (byte) 8));
            this.W0.a(new l48(this, z, (byte) 1));
            this.W0.h();
        }
    }

    public final PointF K0(e74 e74Var) {
        float f;
        float f2;
        iu6 iu6Var = this.g0;
        float f3 = iu6Var != null ? 200.0f / iu6Var.c : 200.0f;
        float f4 = 0.2f;
        if (e74Var != null) {
            PointF position = e74Var.getPosition();
            float min = Math.min(e74Var.getHeight(), e74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = iu6Var != null ? 100.0f / iu6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                j58 j58Var = this.s0;
                if (i2 >= j58Var.getChildCount()) {
                    break;
                }
                View childAt = j58Var.getChildAt(i2);
                if (!(childAt instanceof e74) || (childAt instanceof ha7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((e74) childAt).getPosition();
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
        nf8 e = nf8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = nf8.e(i3).c();
        cqb cqbVar = this.b1;
        cqbVar.a = c;
        this.K1 = i != 2;
        y0(cqbVar, null, false);
        this.K1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.C0 = duration;
        duration.setInterpolator(f73.f);
        this.C0.addUpdateListener(new hl(this, viewGroup3, viewGroup4, (byte) 3));
        this.C0.addListener(new mr1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.C0.start();
    }

    @Override // iwa
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > bm.M(50.0f) && this.W1 && !bm.E && !bm.R1()) {
            if (z) {
                this.b2 = i;
                ij7.d1().edit().putInt("kbd_height_land3", this.b2).commit();
            } else {
                this.a2 = i;
                ij7.d1().edit().putInt("kbd_height", this.a2).commit();
            }
        }
        boolean z4 = this.V1;
        z48 z48Var = this.p1;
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
                z48Var.a();
                requestLayout();
            }
        }
        if (this.c2 == i && this.d2 == z) {
            return;
        }
        this.c2 = i;
        this.d2 = z;
        boolean z5 = this.W1;
        e74 e74Var = this.k0;
        if (e74Var instanceof pvb) {
            z2 = ((pvb) e74Var).getEditText().isFocused() && z48Var.c();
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
            z48Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.W1 && this.Y1 > 0 && this.Z1) {
            this.Z1 = false;
        }
        M0();
    }

    public final void M0() {
        z48 z48Var = this.p1;
        v38 v38Var = this.M0;
        if (v38Var != null) {
            if (z48Var.c()) {
                v38Var.a(R.drawable.input_smile);
            } else if (this.V1) {
                v38Var.a(R.drawable.input_keyboard);
            } else {
                v38Var.a(R.drawable.msg_add);
            }
        }
        boolean z = z48Var.c() || this.V1;
        boolean z2 = !z;
        bm.R3(1.0f, this.P0, z2, false);
        bm.R3(1.0f, this.O0, z2, false);
        bm.R3(1.0f, this.R0, z, false);
        bm.R3(1.0f, this.Q0, z, false);
    }

    public final void N0() {
        e74 e74Var;
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        z48 z48Var = this.p1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!z48Var.c() || z48Var.d) && this.Y1 <= 0) || (e74Var = this.k0) == null) ? 0.0f : view.getScaleY() * (-(e74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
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
        if (this.k0 instanceof pvb) {
            z48 z48Var = this.p1;
            if ((z48Var.c() || this.Y1 > 0) && !z48Var.d) {
                z = true;
                View view = this.y0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new vkc((byte) 29, this, z)).start();
            }
        }
        z = false;
        View view2 = this.y0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new vkc((byte) 29, this, z)).start();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new p48(this, view, (byte) 0)).start();
    }

    public final PointF V() {
        j58 j58Var = this.s0;
        int measuredWidth = j58Var.getMeasuredWidth();
        int measuredHeight = j58Var.getMeasuredHeight();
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
        j58 j58Var = this.s0;
        boolean z2 = true;
        if (!z && !this.z1) {
            int i = 0;
            loop0: while (true) {
                if (i >= j58Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = j58Var.getChildAt(i);
                boolean z3 = childAt instanceof pvb;
                int i2 = this.g1;
                if (z3) {
                    CharSequence text = ((pvb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(i2, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                qm.g(i2).e(document);
                            }
                            uf4.H(i2);
                            if (whb.u(document, uf4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof qdb) {
                    TLRPC.Document sticker = ((qdb) childAt).getSticker();
                    uf4.H(i2);
                    if (whb.u(sticker, uf4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof ky9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < j58Var.getChildCount(); i3++) {
            View childAt2 = j58Var.getChildAt(i3);
            if (childAt2 instanceof e74) {
                ((e74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        xyb.X(textView, vxb.y8, this.h1);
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
        ewa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new cqb(1.0f, this.b1.c, -1));
        float f = paintingSize.a / 9.0f;
        r48 r48Var = new r48(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = r48Var;
        final byte b = 1;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth(this.s1 - bm.M(32.0f));
        yd1Var.setTypeface(nf8.e(this.g1).j);
        yd1Var.setType(3);
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final vl4 vl4Var = this.N1;
            Objects.requireNonNull(vl4Var);
            yd1Var.setPositionProvider(new rs6(vl4Var, (byte) 26));
            final byte b2 = 0;
            yd1Var.setOnEditing(new qmc() { // from class: v48
                @Override // qmc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            vl4Var.l(((Boolean) obj).booleanValue());
                            break;
                        default:
                            vl4Var.d0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            yd1Var.setOnSeek(new qmc() { // from class: v48
                @Override // qmc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            vl4Var.l(((Boolean) obj).booleanValue());
                            break;
                        default:
                            vl4Var.d0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.s0.addView(yd1Var, x2f.c(-2.0f, -2));
        A0(yd1Var, 1);
        W();
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            yd1Var.j(1.0f / iu6Var.c);
            yd1Var.f(-(iu6Var.k + iu6Var.d));
        }
        return yd1Var;
    }

    public final gd6 Z(uc6 uc6Var) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        j58 j58Var = this.s0;
        float measuredWidth = j58Var.getMeasuredWidth() <= 0 ? this.s1 : j58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        gd6 gd6Var = new gd6(getContext(), K0, this.g1, uc6Var, measuredWidth / 360.0f, M);
        if (K0.x == j58Var.getMeasuredWidth() / 2.0f) {
            gd6Var.setStickyX(2);
        }
        if (K0.y == j58Var.getMeasuredHeight() / 2.0f) {
            gd6Var.setStickyY(2);
        }
        cqb cqbVar = this.b1;
        if (cqbVar != null && (i = cqbVar.a) != -47814) {
            gd6Var.setColor(i);
        }
        gd6Var.setDelegate(this);
        gd6Var.setMaxWidth(M);
        j58Var.addView(gd6Var, x2f.c(-2.0f, -2));
        W();
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            gd6Var.j(1.0f / iu6Var.c);
            gd6Var.f(-(iu6Var.k + iu6Var.d));
        }
        return gd6Var;
    }

    @Override // y38, t38
    public final void a() {
        C0(true);
    }

    public final kk6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        j58 j58Var = this.s0;
        float measuredWidth = j58Var.getMeasuredWidth() <= 0 ? this.s1 : j58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        kk6 kk6Var = new kk6(getContext(), K0, this.g1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == j58Var.getMeasuredWidth() / 2.0f) {
            kk6Var.setStickyX(2);
        }
        if (K0.y == j58Var.getMeasuredHeight() / 2.0f) {
            kk6Var.setStickyY(2);
        }
        cqb cqbVar = this.b1;
        if (cqbVar != null && (i = cqbVar.a) != -47814) {
            kk6Var.setColor(i);
        }
        kk6Var.setDelegate(this);
        kk6Var.setMaxWidth(M);
        j58Var.addView(kk6Var, x2f.c(-2.0f, -2));
        W();
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            kk6Var.j(1.0f / iu6Var.c);
            kk6Var.f(-(iu6Var.k + iu6Var.d));
        }
        return kk6Var;
    }

    @Override // jwa, oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A8));
        hashSet.add(Integer.valueOf(vxb.b5));
        hashSet.add(Integer.valueOf(vxb.d5));
        hashSet.add(Integer.valueOf(vxb.l5));
        hashSet.add(Integer.valueOf(vxb.tf));
        hashSet.add(Integer.valueOf(vxb.wf));
        hashSet.add(Integer.valueOf(vxb.zf));
        hashSet.add(Integer.valueOf(vxb.Df));
        hashSet.add(Integer.valueOf(vxb.yf));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.vi));
        hashSet.add(Integer.valueOf(vxb.oi));
        hashSet.add(Integer.valueOf(vxb.ni));
        hashSet.add(Integer.valueOf(vxb.pi));
        hashSet.add(Integer.valueOf(vxb.qi));
        hashSet.add(Integer.valueOf(vxb.vf));
        hashSet.add(Integer.valueOf(vxb.uf));
        hashSet.add(Integer.valueOf(vxb.U6));
    }

    @Override // t38
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final ii8 b0(String str, boolean z) {
        float f;
        ewa ewaVar;
        this.Q1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            zf4.g(e, true);
            f = 1.0f;
        }
        j58 j58Var = this.s0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.s1, j58Var.getMeasuredWidth()) * 0.5d);
            ewaVar = new ewa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.t1, j58Var.getMeasuredHeight()) * 0.5d);
            ewaVar = new ewa(f * floor2, floor2);
        }
        ewa ewaVar2 = ewaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = ewaVar2.a;
            ewaVar2.a = ewaVar2.b;
            ewaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ii8 ii8Var = new ii8(context, V, ewaVar2, str, intValue);
        ii8Var.setDelegate(this);
        j58Var.addView(ii8Var);
        W();
        return ii8Var;
    }

    @Override // t38
    public final void c(int i) {
        e74 e74Var = this.k0;
        if (e74Var instanceof pvb) {
            A0((pvb) e74Var, i);
            nf8 e = nf8.e(this.g1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final rc9 c0(boolean z) {
        String str;
        ewa ewaVar = new ewa(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        j58 j58Var = this.s0;
        if (j58Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < j58Var.getChildCount(); i++) {
                    View childAt = j58Var.getChildAt(i);
                    if (b4f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (j58Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (j58Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, j58Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, j58Var.getMeasuredHeight(), 0.0f);
            }
        }
        rc9 rc9Var = new rc9(getContext(), V);
        rc9Var.t0 = new ujb(rc9Var);
        rc9Var.u0 = new ujb(rc9Var);
        rc9Var.v0 = new oc9(rc9Var);
        rc9Var.w0 = new oc9(rc9Var);
        gn gnVar = new gn(rc9Var);
        rc9Var.y0 = gnVar;
        gn gnVar2 = new gn(rc9Var);
        rc9Var.z0 = gnVar2;
        rc9Var.B0 = 1.0f;
        rc9Var.s0 = ewaVar;
        gnVar2.e(true, 1.0f);
        gnVar.e(true, 1.0f);
        ArrayList arrayList = my6.d0(wkc.t0).h;
        oc9 oc9Var = rc9Var.v0;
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
        ud9 b = ud9.b(str);
        rc9Var.x0 = b;
        oc9Var.e(b);
        rc9Var.k();
        rc9Var.setDelegate(this);
        j58Var.addView(rc9Var);
        W();
        if (z) {
            u0(rc9Var);
            w0(rc9Var);
        }
        return rc9Var;
    }

    public final ky9 d0(String str, boolean z) {
        this.Q1 = true;
        this.S1 = true;
        h0();
        j58 j58Var = this.s0;
        int measuredWidth = j58Var.getMeasuredWidth();
        j58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        ewa ewaVar = new ewa(floor, floor);
        ky9 ky9Var = new ky9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (ewaVar.b / 2.0f) + bm.M(72.0f)), ewaVar, str);
        ky9Var.setDelegate(this);
        j58Var.addView(ky9Var);
        W();
        byte b = 0;
        if (z) {
            u0(ky9Var);
            post(new t48(this, ky9Var, b));
        }
        this.S1 = false;
        return ky9Var;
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
        iu6 iu6Var;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (iu6Var = this.g0) != null) {
            canvas.save();
            r1 = this.o0 ? 0 : bm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = iu6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * iu6Var.e)) / iu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * iu6Var.f)) / iu6Var.c);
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

    public final g58 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            f = -(iu6Var.k + iu6Var.d);
            f2 = 0.75f / iu6Var.c;
        } else {
            f = 0.0f;
        }
        g56 g56Var = new g56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        g58 g58Var = new g58(context, g56Var.a, g56Var.c, g56Var.b, new ewa(floor, floor), document, obj);
        boolean D4 = xa7.D4(document);
        ImageReceiver imageReceiver = g58Var.z0;
        if (D4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        g58Var.setDelegate(this);
        this.s0.addView(g58Var);
        W();
        return g58Var;
    }

    public final pvb f0(boolean z) {
        ewa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        pvb pvbVar = new pvb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.b1, this.m0);
        float f = paintingSize.a / 9.0f;
        r48 r48Var = new r48(this, (byte) 0);
        pvbVar.y0 = (int) (0.5f * f);
        pvbVar.z0 = (int) (f * 2.0f);
        pvbVar.A0 = r48Var;
        float f2 = K0.x;
        j58 j58Var = this.s0;
        if (f2 == j58Var.getMeasuredWidth() / 2.0f) {
            pvbVar.setStickyX(2);
        }
        if (K0.y == j58Var.getMeasuredHeight() / 2.0f) {
            pvbVar.setStickyY(2);
        }
        pvbVar.setDelegate(this);
        pvbVar.setMaxWidth(this.s1 - bm.M(32.0f));
        int i = this.g1;
        pvbVar.setTypeface(nf8.e(i).j);
        pvbVar.setType(nf8.e(i).h);
        j58Var.addView(pvbVar, x2f.c(-2.0f, -2));
        W();
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            pvbVar.j(1.0f / iu6Var.c);
            pvbVar.f(-(iu6Var.k + iu6Var.d));
        }
        if (z) {
            u0(pvbVar);
            pvbVar.q();
            x0(pvbVar, false);
            pvbVar.getFocusedView().requestFocus();
            bm.H3(pvbVar.getFocusedView());
            this.l0 = true;
            int i2 = nf8.e(i).g;
            v38 v38Var = this.M0;
            v38Var.d(i2, true);
            v38Var.setOutlineType(nf8.e(i).h);
        }
        return pvbVar;
    }

    public final n7d g0(k7d k7dVar) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        j58 j58Var = this.s0;
        float measuredWidth = j58Var.getMeasuredWidth() <= 0 ? this.s1 : j58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        n7d n7dVar = new n7d(getContext(), K0, this.g1, k7dVar, measuredWidth / 240.0f, M);
        if (K0.x == j58Var.getMeasuredWidth() / 2.0f) {
            n7dVar.setStickyX(2);
        }
        if (K0.y == j58Var.getMeasuredHeight() / 2.0f) {
            n7dVar.setStickyY(2);
        }
        cqb cqbVar = this.b1;
        if (cqbVar != null && (i = cqbVar.a) != -47814) {
            n7dVar.setColor(i);
        }
        n7dVar.setDelegate(this);
        n7dVar.setMaxWidth(M);
        j58Var.addView(n7dVar, x2f.c(-2.0f, -2));
        W();
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            n7dVar.j(1.0f / iu6Var.c);
            n7dVar.f(-(iu6Var.k + iu6Var.d));
        }
        return n7dVar;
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
        iu6 iu6Var = this.g0;
        if (iu6Var != null) {
            return iu6Var.d + iu6Var.k;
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
        j58 j58Var = this.s0;
        int childCount = j58Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = j58Var.getChildAt(i);
            if (childAt instanceof qdb) {
                TLRPC.Document sticker = ((qdb) childAt).getSticker();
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
            } else if (childAt instanceof pvb) {
                CharSequence text = ((pvb) childAt).getText();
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

    public lj9 getRenderView() {
        return this.p0;
    }

    public e74 getSelectedEntity() {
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

    @Override // jlb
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
            j58 j58Var = this.s0;
            if (i >= j58Var.getChildCount()) {
                return;
            }
            View childAt = j58Var.getChildAt(i);
            if (childAt instanceof ky9) {
                byte b = 1;
                if (this.k0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(f73.h).withEndAction(new t48(this, (ky9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // c74
    public final boolean i(e74 e74Var) {
        return x0(e74Var, true);
    }

    public abstract void i0();

    public final ha7 j0() {
        int i = 0;
        while (true) {
            j58 j58Var = this.s0;
            if (i >= j58Var.getChildCount()) {
                return null;
            }
            View childAt = j58Var.getChildAt(i);
            if (childAt instanceof ha7) {
                return (ha7) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, whb whbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        j58 j58Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        ha7 ha7Var;
        aa7 aa7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        ih2 ih2Var;
        r4b r4bVar;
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
        o58 o58Var = this;
        i58 i58Var = o58Var.p0;
        int i6 = 0;
        j58 j58Var2 = o58Var.s0;
        byte b2 = 1;
        if (z) {
            createBitmap = i58Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, j58Var2.getMeasuredWidth()), Math.max(1, j58Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                o58Var.H0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < j58Var2.getChildCount(); i++) {
                    if (j58Var2.getChildAt(i) instanceof e74) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = j58Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = j58Var2.getChildAt(i7);
                        if (childAt instanceof e74) {
                            e74 e74Var = (e74) childAt;
                            e74Var.getPosition();
                            ooc oocVar = new ooc();
                            if (!(e74Var instanceof yd1)) {
                                if (arrayList != null) {
                                    boolean z12 = e74Var instanceof pvb;
                                    int i8 = o58Var.g1;
                                    if (z12) {
                                        oocVar.a = b2;
                                        pvb pvbVar = (pvb) e74Var;
                                        CharSequence text = pvbVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            j58Var = j58Var2;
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
                                                    noc nocVar = new noc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    nocVar.document_id = bnVar.getDocumentId();
                                                    nocVar.document = document;
                                                    nocVar.offset = spanned2.getSpanStart(bnVar);
                                                    nocVar.length = spanned2.getSpanEnd(bnVar) - nocVar.offset;
                                                    uf4.H(i8);
                                                    nocVar.a = uf4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(nocVar.a).exists()) {
                                                            break;
                                                        }
                                                        uf4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        nocVar.a = uf4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean M2 = xa7.M2(nocVar.document, z11);
                                                    if (M2 || o0(nocVar.document)) {
                                                        nocVar.c = (byte) (nocVar.c | (M2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (xa7.D4(nocVar.document)) {
                                                        nocVar.c = (byte) (nocVar.c | 8);
                                                    }
                                                    oocVar.k.add(nocVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        o58Var.H0 = o58Var.H0.multiply(valueOf).divide(o58Var.H0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    bnVarArr = bnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            j58Var = j58Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        oocVar.j = text.toString();
                                        oocVar.b = (byte) pvbVar.getType();
                                        oocVar.l = pvbVar.getSwatch().a;
                                        oocVar.m = pvbVar.getTextSize();
                                        oocVar.n = pvbVar.getTypeface();
                                        oocVar.p = pvbVar.getAlign();
                                    } else {
                                        j58Var = j58Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (e74Var instanceof qdb) {
                                            oocVar.a = (byte) 0;
                                            qdb qdbVar = (qdb) e74Var;
                                            ewa baseSize = qdbVar.getBaseSize();
                                            oocVar.f = baseSize.a;
                                            oocVar.g = baseSize.b;
                                            oocVar.B = qdbVar.getSticker();
                                            oocVar.C = qdbVar.getParentObject();
                                            TLRPC.Document sticker = qdbVar.getSticker();
                                            uf4.H(wkc.t0);
                                            oocVar.j = uf4.L(sticker, null, true, true).getAbsolutePath();
                                            if (xa7.M2(sticker, true) || o0(sticker)) {
                                                boolean M22 = xa7.M2(sticker, true);
                                                oocVar.b = (byte) (oocVar.b | (M22 ? (byte) 1 : (byte) 4));
                                                r21 = (M22 || o0(sticker)) ? qdbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    o58Var.H0 = o58Var.H0.multiply(valueOf2).divide(o58Var.H0.gcd(valueOf2));
                                                }
                                            }
                                            if (xa7.D4(sticker)) {
                                                oocVar.l = -1;
                                                oocVar.b = (byte) (oocVar.b | 8);
                                            }
                                            if (qdbVar.v0) {
                                                oocVar.b = (byte) (oocVar.b | 2);
                                            }
                                        } else if (e74Var instanceof ii8) {
                                            ii8 ii8Var = (ii8) e74Var;
                                            oocVar.a = (byte) 2;
                                            ewa baseSize2 = ii8Var.getBaseSize();
                                            oocVar.f = baseSize2.a;
                                            oocVar.g = baseSize2.b;
                                            oocVar.j = ii8Var.q(i8);
                                            oocVar.u = ii8Var.J0;
                                            if (ii8Var.v0) {
                                                oocVar.b = (byte) (oocVar.b | 2);
                                            }
                                        } else if (e74Var instanceof kk6) {
                                            kk6 kk6Var = (kk6) e74Var;
                                            ck6 ck6Var = kk6Var.s0;
                                            oocVar.a = (byte) 3;
                                            oocVar.b = (byte) kk6Var.getType();
                                            oocVar.f = ck6Var.getWidth();
                                            oocVar.g = ck6Var.getHeight();
                                            oocVar.j = ck6Var.getText();
                                            oocVar.l = kk6Var.t0 ? kk6Var.getColor() : 0;
                                            oocVar.Q = ck6Var.E;
                                            oocVar.O = kk6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = kk6Var.x0;
                                            oocVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = ck6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                noc nocVar2 = new noc();
                                                nocVar2.document_id = codeEmojiDocument.id;
                                                nocVar2.document = codeEmojiDocument;
                                                uf4.H(i8);
                                                nocVar2.a = uf4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean M23 = xa7.M2(nocVar2.document, true);
                                                if (M23 || o0(nocVar2.document)) {
                                                    nocVar2.c = (byte) (nocVar2.c | (M23 ? (byte) 1 : (byte) 4));
                                                }
                                                oocVar.k.add(nocVar2);
                                            }
                                        } else if (e74Var instanceof n7d) {
                                            n7d n7dVar = (n7d) e74Var;
                                            ck6 ck6Var2 = n7dVar.s0;
                                            oocVar.a = (byte) 8;
                                            oocVar.b = (byte) n7dVar.getType();
                                            oocVar.f = ck6Var2.getWidth();
                                            oocVar.g = ck6Var2.getHeight();
                                            oocVar.j = ck6Var2.getText();
                                            oocVar.l = n7dVar.t0 ? n7dVar.getColor() : 0;
                                            oocVar.Q = ck6Var2.E;
                                            oocVar.P = n7dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = n7dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = ck6Var2.f.getColor();
                                            oocVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = ck6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                noc nocVar3 = new noc();
                                                nocVar3.document_id = codeEmojiDocument2.id;
                                                nocVar3.document = codeEmojiDocument2;
                                                uf4.H(i8);
                                                nocVar3.a = uf4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean M24 = xa7.M2(nocVar3.document, true);
                                                if (M24 || o0(nocVar3.document)) {
                                                    nocVar3.c = (byte) (nocVar3.c | (M24 ? (byte) 1 : (byte) 4));
                                                }
                                                oocVar.k.add(nocVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(oocVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            oocVar.q = view.getWidth();
                                            oocVar.r = view.getHeight();
                                            oocVar.f = (view.getWidth() * scaleX) / j58Var.getMeasuredWidth();
                                            oocVar.g = (view.getHeight() * scaleY) / j58Var.getMeasuredHeight();
                                            oocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / j58Var.getMeasuredWidth();
                                            oocVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / j58Var.getMeasuredHeight();
                                            oocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            oocVar.y = ((view.getWidth() / 2.0f) + x) / j58Var.getMeasuredWidth();
                                            oocVar.z = ((view.getHeight() / 2.0f) + y) / j58Var.getMeasuredHeight();
                                            oocVar.w = oocVar.q / j58Var.getMeasuredWidth();
                                            oocVar.x = oocVar.r / j58Var.getMeasuredHeight();
                                            oocVar.v = scaleX;
                                            if (e74Var instanceof ha7) {
                                                z9 = z7;
                                                if (e74Var instanceof qdb) {
                                                    float v = ((qdb) e74Var).z0.v();
                                                    float f = (oocVar.f / 2.0f) + oocVar.c;
                                                    float f2 = (oocVar.g / 2.0f) + oocVar.d;
                                                    float measuredWidth = j58Var.getMeasuredWidth() / j58Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (oocVar.f * measuredWidth) / v;
                                                        oocVar.g = f3;
                                                        oocVar.r = (int) (oocVar.q / v);
                                                        oocVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (oocVar.g / measuredWidth) * v;
                                                        oocVar.f = f4;
                                                        oocVar.q = (int) (oocVar.r * v);
                                                        oocVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = oocVar.N;
                                                    if (mediaArea3 != null && (((z10 = e74Var instanceof kk6)) || (e74Var instanceof n7d) || (e74Var instanceof gd6) || (e74Var instanceof rc9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = oocVar.c;
                                                        float f6 = oocVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((oocVar.g / 2.0f) + oocVar.d) * 100.0f;
                                                        if (z10) {
                                                            ck6 ck6Var3 = ((kk6) e74Var).s0;
                                                            mediaAreaCoordinates2.w = ms9.e((ck6Var3.J << 1) * scaleX, j58Var.getMeasuredWidth(), f6, 100.0f);
                                                            oocVar.N.coordinates.h = ms9.e((ck6Var3.K << 1) * scaleY, j58Var.getMeasuredHeight(), oocVar.g, 100.0f);
                                                        } else if (e74Var instanceof n7d) {
                                                            ck6 ck6Var4 = ((n7d) e74Var).s0;
                                                            mediaAreaCoordinates2.w = ms9.e((ck6Var4.J << 1) * scaleX, j58Var.getMeasuredWidth(), f6, 100.0f);
                                                            oocVar.N.coordinates.h = ms9.e((ck6Var4.K << 1) * scaleY, j58Var.getMeasuredHeight(), oocVar.g, 100.0f);
                                                        } else if (e74Var instanceof gd6) {
                                                            vc6 vc6Var = ((gd6) e74Var).s0;
                                                            mediaAreaCoordinates2.w = ms9.e((vc6Var.f << 1) * scaleX, j58Var.getMeasuredWidth(), f6, 100.0f);
                                                            oocVar.N.coordinates.h = ms9.e((vc6Var.h << 1) * scaleY, j58Var.getMeasuredHeight(), oocVar.g, 100.0f);
                                                        } else if (e74Var instanceof rc9) {
                                                            rc9 rc9Var = (rc9) e74Var;
                                                            float padding = ((rc9Var.getPadding() << 1) * scaleX) / j58Var.getMeasuredWidth();
                                                            float padding2 = ((rc9Var.getPadding() << 1) * scaleX) / j58Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = oocVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (oocVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (oocVar.g - padding2) * 100.0f;
                                                        }
                                                        oocVar.N.coordinates.rotation = ((-oocVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((kk6) e74Var).s0.getRadius();
                                                        } else if (e74Var instanceof n7d) {
                                                            radius = ((n7d) e74Var).s0.getRadius();
                                                        } else if (e74Var instanceof gd6) {
                                                            radius = ((gd6) e74Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                ha7 ha7Var2 = (ha7) e74Var;
                                                ba7 ba7Var = ha7Var2.t0;
                                                aa7 aa7Var2 = ha7Var2.s0;
                                                RectF rectF = bm.P;
                                                z9 = z7;
                                                double r = ha7Var2.r(rectF);
                                                rectF.offset(aa7Var2.getX(), aa7Var2.getY());
                                                rectF.offset(ba7Var.getX(), ba7Var.getY());
                                                oocVar.N.coordinates.x = (((rectF.centerX() * scaleX) + ms9.w(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / j58Var.getMeasuredWidth()) * 100.0f;
                                                oocVar.N.coordinates.y = (((rectF.centerY() * scaleY) + ms9.w(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / j58Var.getMeasuredHeight()) * 100.0f;
                                                oocVar.N.coordinates.w = ((rectF.width() * scaleX) / j58Var.getMeasuredWidth()) * 100.0f;
                                                oocVar.N.coordinates.h = ((rectF.height() * scaleY) / j58Var.getMeasuredHeight()) * 100.0f;
                                                oocVar.N.coordinates.rotation = ((-oocVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = oocVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (e74Var instanceof gd6) {
                                                gd6 gd6Var = (gd6) e74Var;
                                                vc6 vc6Var2 = gd6Var.s0;
                                                oocVar.a = (byte) 7;
                                                if (vc6Var2.e()) {
                                                    oocVar.b = (byte) vc6Var2.getPreviewType();
                                                } else {
                                                    oocVar.b = (byte) gd6Var.getType();
                                                }
                                                oocVar.f = vc6Var2.getWidth();
                                                oocVar.g = vc6Var2.getHeight();
                                                oocVar.l = gd6Var.v0 ? gd6Var.getColor() : 0;
                                                oocVar.Q = vc6Var2.e;
                                                oocVar.a0 = gd6Var.w0;
                                                boolean z13 = vc6Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = vc6Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        pt5.z().L(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    uc6 uc6Var = oocVar.a0;
                                                    uc6Var.a |= 4;
                                                    uc6Var.i = vc6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                oocVar.N = tL_mediaAreaUrl;
                                                uc6 uc6Var2 = gd6Var.w0;
                                                if (uc6Var2 != null) {
                                                    TLRPC.WebPage webPage = uc6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? gd6Var.w0.c : gd6Var.w0.d.url;
                                                    oocVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (e74Var instanceof rc9) {
                                                    rc9 rc9Var2 = (rc9) e74Var;
                                                    oocVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    oocVar.N = tL_mediaAreaSuggestedReaction;
                                                    ud9 currentReaction = rc9Var2.getCurrentReaction();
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
                                                    oocVar.N.dark = rc9Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = oocVar.N;
                                                    mediaArea4.flipped = rc9Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (e74Var instanceof ky9) {
                                                    ky9 ky9Var = (ky9) e74Var;
                                                    ewa baseSize3 = ky9Var.getBaseSize();
                                                    oocVar.f = baseSize3.a;
                                                    oocVar.g = baseSize3.b;
                                                    oocVar.a = (byte) 5;
                                                    if (whbVar != null) {
                                                        oocVar.j = whbVar.o0.getAbsolutePath();
                                                        oocVar.R = whbVar.r0;
                                                        long j = whbVar.q0;
                                                        oocVar.U = j;
                                                        float f7 = j;
                                                        oocVar.S = (long) (whbVar.s0 * f7);
                                                        oocVar.T = (long) (whbVar.t0 * f7);
                                                    }
                                                    oocVar.b = (byte) 4;
                                                    if (ky9Var.t0) {
                                                        oocVar.b = (byte) 6;
                                                    }
                                                } else if (e74Var instanceof ha7) {
                                                    ha7 ha7Var3 = (ha7) e74Var;
                                                    aa7 aa7Var3 = ha7Var3.s0;
                                                    ArrayList arrayList3 = ha7Var3.u0;
                                                    ba7 ba7Var2 = ha7Var3.t0;
                                                    oocVar.a = (byte) 6;
                                                    int width = ha7Var3.getWidth();
                                                    oocVar.q = width;
                                                    oocVar.f = width;
                                                    int height = ha7Var3.getHeight();
                                                    oocVar.r = height;
                                                    oocVar.g = height;
                                                    xa7 xa7Var = arrayList3.size() > 0 ? (xa7) arrayList3.get(0) : null;
                                                    if (xa7Var != null && (message = xa7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            oocVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= ba7Var2.getChildCount()) {
                                                                    ih2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = ba7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof ih2) {
                                                                    ih2Var = (ih2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (ih2Var == null || (r4bVar = ih2Var.E0) == null || (imageReceiver3 = r4bVar.d) == null) {
                                                                ha7Var = ha7Var3;
                                                                aa7Var = aa7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (whbVar != null) {
                                                                        Matrix matrix = whbVar.n0;
                                                                        if (whbVar.K) {
                                                                            matrix.reset();
                                                                            if (ba7Var2.getChildCount() == 1) {
                                                                                view3 = ba7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof yd2 ? ((yd2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, whbVar.k0), imageReceiver2.O0 / Math.max(1, whbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((whbVar.k0 * max) / 2.0f), imageReceiver2.s() - ((whbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(aa7Var.getX(), aa7Var.getY());
                                                                                matrix.postTranslate(ba7Var2.getX(), ba7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(ha7Var.getScaleX(), ha7Var.getScaleY(), ha7Var.getPivotX(), ha7Var.getPivotY());
                                                                                matrix.postRotate(ha7Var.getRotation(), ha7Var.getPivotX(), ha7Var.getPivotY());
                                                                                matrix.postTranslate(ha7Var.getX(), ha7Var.getY());
                                                                                matrix.postScale(1.0f / j58Var.getWidth(), 1.0f / j58Var.getHeight());
                                                                                matrix.postScale(whbVar.i0, whbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(oocVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                oocVar.q = view.getWidth();
                                                                oocVar.r = view.getHeight();
                                                                oocVar.f = (view.getWidth() * scaleX) / j58Var.getMeasuredWidth();
                                                                oocVar.g = (view.getHeight() * scaleY2) / j58Var.getMeasuredHeight();
                                                                oocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / j58Var.getMeasuredWidth();
                                                                oocVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / j58Var.getMeasuredHeight();
                                                                oocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                oocVar.y = ((view.getWidth() / 2.0f) + x2) / j58Var.getMeasuredWidth();
                                                                oocVar.z = ((view.getHeight() / 2.0f) + y2) / j58Var.getMeasuredHeight();
                                                                oocVar.w = oocVar.q / j58Var.getMeasuredWidth();
                                                                oocVar.x = oocVar.r / j58Var.getMeasuredHeight();
                                                                oocVar.v = scaleX;
                                                                if (e74Var instanceof ha7) {
                                                                }
                                                                mediaArea = oocVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = bm.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + ih2Var.getX() + ba7Var2.getX() + ih2Var.z0;
                                                                    float s = imageReceiver3.s() + ih2Var.getY() + ba7Var2.getY() + ih2Var.A0;
                                                                    ooc oocVar2 = new ooc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    oocVar2.a = (byte) 0;
                                                                    oocVar2.f = M;
                                                                    oocVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    oocVar2.B = document2;
                                                                    oocVar2.C = starGift;
                                                                    uf4.H(wkc.t0);
                                                                    oocVar2.j = uf4.M(document2, true).getAbsolutePath();
                                                                    if (xa7.M2(document2, true) || o0(document2)) {
                                                                        boolean M25 = xa7.M2(document2, true);
                                                                        oocVar2.b = (byte) (oocVar2.b | (M25 ? (byte) 1 : (byte) 4));
                                                                        ab9 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (M25 || o0(document2))) {
                                                                            r21 = y3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            o58Var.H0 = o58Var.H0.multiply(valueOf3).divide(o58Var.H0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    oocVar2.q = i15;
                                                                    oocVar2.r = i15;
                                                                    oocVar2.f = (M * scaleX2) / j58Var.getMeasuredWidth();
                                                                    oocVar2.g = (M * scaleY3) / j58Var.getMeasuredHeight();
                                                                    oocVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    oocVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float w = ms9.w(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    ha7Var = ha7Var3;
                                                                    aa7Var = aa7Var3;
                                                                    view = childAt;
                                                                    double d2 = w;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double w2 = ms9.w(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    oocVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * w2)) + oocVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * w2) + (Math.sin(rotation) * d2) + oocVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + oocVar2.c;
                                                                    oocVar2.c = f9;
                                                                    oocVar2.d = (f8 * scaleY3) + cos;
                                                                    oocVar2.c = f9 / j58Var.getMeasuredWidth();
                                                                    oocVar2.d /= j58Var.getMeasuredHeight();
                                                                    oocVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    oocVar2.v = scaleX2;
                                                                    arrayList.add(oocVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    ha7Var = ha7Var3;
                                                                    aa7Var = aa7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(oocVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                oocVar.q = view.getWidth();
                                                                oocVar.r = view.getHeight();
                                                                oocVar.f = (view.getWidth() * scaleX) / j58Var.getMeasuredWidth();
                                                                oocVar.g = (view.getHeight() * scaleY22) / j58Var.getMeasuredHeight();
                                                                oocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / j58Var.getMeasuredWidth();
                                                                oocVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / j58Var.getMeasuredHeight();
                                                                oocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                oocVar.y = ((view.getWidth() / 2.0f) + x22) / j58Var.getMeasuredWidth();
                                                                oocVar.z = ((view.getHeight() / 2.0f) + y22) / j58Var.getMeasuredHeight();
                                                                oocVar.w = oocVar.q / j58Var.getMeasuredWidth();
                                                                oocVar.x = oocVar.r / j58Var.getMeasuredHeight();
                                                                oocVar.v = scaleX;
                                                                if (e74Var instanceof ha7) {
                                                                }
                                                                mediaArea = oocVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    ha7Var = ha7Var3;
                                                    aa7Var = aa7Var3;
                                                    view = childAt;
                                                    if (xa7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        oocVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) oocVar.N).channel = ij7.s1(i8).h1(-whb.p(xa7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) oocVar.N;
                                                        Boolean C = whb.C(xa7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? xa7Var.k.fwd_from.channel_post : xa7Var.f1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        oocVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(oocVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    oocVar.q = view.getWidth();
                                                    oocVar.r = view.getHeight();
                                                    oocVar.f = (view.getWidth() * scaleX) / j58Var.getMeasuredWidth();
                                                    oocVar.g = (view.getHeight() * scaleY222) / j58Var.getMeasuredHeight();
                                                    oocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / j58Var.getMeasuredWidth();
                                                    oocVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / j58Var.getMeasuredHeight();
                                                    oocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    oocVar.y = ((view.getWidth() / 2.0f) + x222) / j58Var.getMeasuredWidth();
                                                    oocVar.z = ((view.getHeight() / 2.0f) + y222) / j58Var.getMeasuredHeight();
                                                    oocVar.w = oocVar.q / j58Var.getMeasuredWidth();
                                                    oocVar.x = oocVar.r / j58Var.getMeasuredHeight();
                                                    oocVar.v = scaleX;
                                                    if (e74Var instanceof ha7) {
                                                    }
                                                    mediaArea = oocVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(oocVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                oocVar.q = view.getWidth();
                                                oocVar.r = view.getHeight();
                                                oocVar.f = (view.getWidth() * scaleX) / j58Var.getMeasuredWidth();
                                                oocVar.g = (view.getHeight() * scaleY2222) / j58Var.getMeasuredHeight();
                                                oocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / j58Var.getMeasuredWidth();
                                                oocVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / j58Var.getMeasuredHeight();
                                                oocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                oocVar.y = ((view.getWidth() / 2.0f) + x2222) / j58Var.getMeasuredWidth();
                                                oocVar.z = ((view.getHeight() / 2.0f) + y2222) / j58Var.getMeasuredHeight();
                                                oocVar.w = oocVar.q / j58Var.getMeasuredWidth();
                                                oocVar.x = oocVar.r / j58Var.getMeasuredHeight();
                                                oocVar.v = scaleX;
                                                if (e74Var instanceof ha7) {
                                                }
                                                mediaArea = oocVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            o58Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            j58Var2 = j58Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(oocVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    oocVar.q = view.getWidth();
                                    oocVar.r = view.getHeight();
                                    oocVar.f = (view.getWidth() * scaleX) / j58Var.getMeasuredWidth();
                                    oocVar.g = (view.getHeight() * scaleY22222) / j58Var.getMeasuredHeight();
                                    oocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / j58Var.getMeasuredWidth();
                                    oocVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / j58Var.getMeasuredHeight();
                                    oocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    oocVar.y = ((view.getWidth() / 2.0f) + x22222) / j58Var.getMeasuredWidth();
                                    oocVar.z = ((view.getHeight() / 2.0f) + y22222) / j58Var.getMeasuredHeight();
                                    oocVar.w = oocVar.q / j58Var.getMeasuredWidth();
                                    oocVar.x = oocVar.r / j58Var.getMeasuredHeight();
                                    oocVar.v = scaleX;
                                    if (e74Var instanceof ha7) {
                                    }
                                    mediaArea = oocVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    j58Var = j58Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && oocVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / j58Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(oocVar.c * j58Var.getMeasuredWidth(), oocVar.d * j58Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((oocVar.f / 2.0f) / view.getScaleX()) * j58Var.getMeasuredWidth(), ((oocVar.g / 2.0f) / view.getScaleY()) * j58Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof pvb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof ha7) {
                                                    ha7 ha7Var4 = (ha7) view2;
                                                    ba7 ba7Var3 = ha7Var4.t0;
                                                    boolean z14 = true;
                                                    ha7Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < ba7Var3.getChildCount()) {
                                                        View childAt3 = ba7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof yd2) {
                                                            ((yd2) childAt3).bd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    ha7Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < ba7Var3.getChildCount()) {
                                                        View childAt4 = ba7Var3.getChildAt(i18);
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
                                                    zf4.f(e);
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
                                        o58Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        j58Var2 = j58Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                o58Var = this;
                                b2 = b;
                                i6 = i3;
                                j58Var2 = j58Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((yd1) e74Var).y(j58Var2.getMeasuredWidth(), j58Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        j58Var = j58Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        o58Var = this;
                        b2 = b;
                        i6 = i3;
                        j58Var2 = j58Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = i58Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        o58Var.H0 = BigInteger.ONE;
        i2 = 0;
        while (i < j58Var2.getChildCount()) {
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
            m54 m54Var = this.U1;
            if (m54Var == null || m54Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.U1.getMeasuredHeight());
            ofFloat.addUpdateListener(new i48(this, b));
            this.X1 = true;
            ofFloat.addListener(new c58(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        m54 m54Var;
        if (!this.V1 && (m54Var = this.U1) != null && m54Var.getVisibility() != 8) {
            this.U1.setVisibility(8);
        }
        int i = this.Y1;
        this.Y1 = 0;
        if (i != 0) {
            this.p1.a();
        }
    }

    @Override // c74
    public final boolean o() {
        return !(this.k0 instanceof ha7);
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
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
        gd9 gd9Var = this.A1;
        if (gd9Var != null) {
            bm.E2(gd9Var);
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
        e74 e74Var = this.k0;
        if (e74Var != null) {
            e74Var.m();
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

    @Override // c74
    public final boolean p() {
        return !this.l0;
    }

    public final void p0(nf8 nf8Var, Integer num) {
        nf8Var.h(num.intValue(), true);
        nf8Var.g();
        setNewColor(num.intValue());
        this.X0.setSelectedColorIndex(nf8Var.d());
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

    @Override // y38
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        r58 r58Var = this.E0;
        if (z || (e21Var instanceof a21)) {
            r58Var.b(0.4f, 1.75f);
        } else {
            r58Var.b(0.05f, 1.0f);
        }
        r58Var.setDrawCenter(!(e21Var instanceof d21));
        i58 i58Var = this.p0;
        if (i58Var.getCurrentBrush() instanceof d21) {
            this.D0 = true;
        }
        i58Var.setBrush(e21Var);
        cqb cqbVar = this.b1;
        int i = cqbVar.a;
        cqbVar.a = nf8.e(this.g1).c();
        cqbVar.c = this.F0.get();
        y0(cqbVar, Integer.valueOf(i), false);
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
            j58 j58Var = this.s0;
            if (i >= j58Var.getChildCount()) {
                return;
            }
            View childAt = j58Var.getChildAt(i);
            if (childAt instanceof qdb) {
                ImageReceiver imageReceiver = ((qdb) childAt).z0;
                ab9 y = imageReceiver.y();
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

    @Override // t38
    public final void t() {
        if (!this.W1 && !this.V1) {
            this.Q1 = true;
            f0(true);
            return;
        }
        if (this.V1) {
            e74 e74Var = this.k0;
            if (e74Var instanceof pvb) {
                this.p1.e = true;
                bm.H3(((pvb) e74Var).getEditText());
            }
        }
        D0(!this.V1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new in6((Object) this, (byte) 13), 350L);
        d58 d58Var = new d58(this, getContext(), this.h1, i);
        this.P1 = d58Var;
        mlb mlbVar = this.n1;
        Objects.requireNonNull(mlbVar);
        d58Var.s1 = new ey4((Object) mlbVar, (byte) 28);
        boolean[] zArr = {true};
        d58Var.setOnDismissListener(new q46(this, zArr, i, (byte) 1));
        d58Var.u1 = new s48(this);
        d58Var.E0(new r(this, zArr, d58Var, (byte) 2));
        d58Var.show();
        s0(true);
    }

    @Override // c74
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

    public final void u0(e74 e74Var) {
        this.e0.b(e74Var.getUUID(), new q48(this, e74Var, (byte) 0));
    }

    @Override // jwa, oxb
    public final void updateColors() {
        this.f1.setColor(-15132391);
    }

    @Override // c74
    public final int[] v(e74 e74Var) {
        int i = (int) e74Var.getPosition().x;
        int[] iArr = this.T1;
        iArr[0] = i;
        iArr[1] = (int) e74Var.getPosition().y;
        return iArr;
    }

    public final void v0(e74 e74Var) {
        e74 e74Var2 = this.k0;
        if (e74Var == e74Var2 && e74Var2 != null) {
            e74Var2.l(e74Var2.o0, false);
            x0(null, true);
            if (e74Var instanceof pvb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(e74Var);
        W();
        if (e74Var != null) {
            UUID uuid = e74Var.getUUID();
            zic zicVar = this.e0;
            zicVar.b.remove(uuid);
            zicVar.c.remove(uuid);
            bm.f3(new vtb(zicVar, (byte) 25));
        }
        r58 r58Var = this.E0;
        t64 t64Var = this.F0;
        r58Var.setValueOverride(t64Var);
        r58Var.setShowPreview(true);
        float f = t64Var.get();
        cqb cqbVar = this.b1;
        cqbVar.c = f;
        y0(cqbVar, null, false);
        if (this.S1 || !(e74Var instanceof ky9)) {
            return;
        }
        nlb nlbVar = ((rkb) this).f2;
        clb clbVar = nlbVar.Y0;
        if (clbVar != null) {
            clbVar.s(null, null, true);
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            rkbVar.h0();
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null) {
            dlbVar.setHasRoundVideo(false);
        }
        whb whbVar = nlbVar.L1;
        if (whbVar != null) {
            File file = whbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                whbVar = nlbVar.L1;
                whbVar.o0 = null;
            }
            if (whbVar.p0 != null) {
                try {
                    new File(nlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                nlbVar.L1.p0 = null;
            }
        }
    }

    @Override // y38
    public final nf8 w() {
        return nf8.e(this.g1);
    }

    public final void w0(e74 e74Var) {
        x0(e74Var, true);
    }

    public final boolean x0(e74 e74Var, boolean z) {
        boolean z2;
        k2c k2cVar;
        k2c k2cVar2;
        gd9 gd9Var;
        int i;
        boolean z3 = e74Var instanceof pvb;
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
            pvb pvbVar = (pvb) e74Var;
            int gravity = pvbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            v38 v38Var = this.M0;
            v38Var.setAlignment(i2);
            f48 typeface = pvbVar.getTypeface();
            if (typeface != null) {
                v38Var.setTypeface(typeface.a);
            }
            v38Var.e(pvbVar.getType(), true);
            this.v0.invalidate();
        }
        e74 e74Var2 = this.k0;
        if (e74Var2 == null) {
            z2 = false;
        } else {
            if (e74Var2 == e74Var) {
                if (!e74Var.f0) {
                    if (e74Var instanceof kk6) {
                        kk6 kk6Var = (kk6) e74Var;
                        kk6Var.setType((kk6Var.getType() + 1) % kk6Var.getTypesCount());
                        return true;
                    }
                    if (e74Var instanceof n7d) {
                        n7d n7dVar = (n7d) e74Var;
                        n7dVar.setType((n7dVar.getType() + 1) % n7dVar.getTypesCount());
                        return true;
                    }
                    if (e74Var instanceof gd6) {
                        gd6 gd6Var = (gd6) e74Var;
                        vc6 vc6Var = gd6Var.s0;
                        if (vc6Var.e()) {
                            vc6Var.setPreviewType(vc6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        gd6Var.setType(gd6Var.getNextType());
                        return true;
                    }
                    if (!this.l0) {
                        if (e74Var instanceof pvb) {
                            this.n0 = true;
                            i0();
                            return true;
                        }
                        if (!(e74Var instanceof rc9)) {
                            G0(e74Var2);
                            return true;
                        }
                        rc9 rc9Var = (rc9) e74Var;
                        if (this.D1 && this.B1 == e74Var) {
                            rc9Var.q(true);
                            return true;
                        }
                        rc9 rc9Var2 = this.B1;
                        if (rc9Var2 != null && rc9Var2 != rc9Var && (gd9Var = this.A1) != null) {
                            gd9Var.animate().alpha(0.0f).setListener(new a58(gd9Var, r2));
                            this.A1 = null;
                            this.D1 = false;
                            this.C1 = 0.0f;
                        }
                        if (this.A1 == null) {
                            gd9 gd9Var2 = new gd9(2, this.g1, new yv0(new s83(), b), getContext(), LaunchActivity.Q());
                            this.A1 = gd9Var2;
                            gn0 gn0Var = new gn0(this.F1, gd9Var2, 0, false);
                            this.A1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                            this.n1.addView(this.A1, x2f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(hp2.o(-16777216, ov7.E1));
                            this.A1.setDelegate(new b58(this, gn0Var, paint));
                            this.A1.m(null, null, true);
                        }
                        this.A1.setFragment(LaunchActivity.Q());
                        this.B1 = rc9Var;
                        I0(true);
                        return true;
                    }
                    if (e74Var2 instanceof pvb) {
                        bm.H3(((pvb) e74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            e74Var2.l(e74Var2.o0, false);
            e74 e74Var3 = this.k0;
            if (e74Var3 instanceof pvb) {
                ((pvb) e74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.w1(((pvb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((e74Var3 instanceof ky9) && (k2cVar2 = ((rkb) this).f2.a1) != null) {
                k2cVar2.l(false);
            }
            z2 = true;
        }
        e74 e74Var4 = this.k0;
        this.k0 = e74Var;
        if ((e74Var4 instanceof pvb) && TextUtils.isEmpty(((pvb) e74Var4).getText()) && !(e74Var4 instanceof yd1)) {
            v0(e74Var4);
        }
        e74 e74Var5 = this.k0;
        if (e74Var4 != e74Var5 && (e74Var5 instanceof ky9) && (k2cVar = ((rkb) this).f2.a1) != null) {
            k2cVar.l(true);
        }
        e74 e74Var6 = this.k0;
        t64 t64Var = this.F0;
        cqb cqbVar = this.b1;
        r58 r58Var = this.E0;
        if (e74Var6 != null) {
            x48 x48Var = this.r0;
            e74Var6.o0 = x48Var;
            e74Var6.l(x48Var, true);
            e74 e74Var7 = this.k0;
            if (e74Var7 instanceof pvb) {
                pvb pvbVar2 = (pvb) e74Var7;
                pvbVar2.getSwatch().c = cqbVar.c;
                pvbVar2.B0 = false;
                z0(pvbVar2.getSwatch());
                float f = (int) (this.i0.a / 9.0f);
                setTextWeightRange(pvbVar2);
                r58Var.setValueOverride(new u46(pvbVar2, f, z4 ? (byte) 1 : (byte) 0));
                r58Var.setShowPreview(false);
            } else {
                r58Var.setValueOverride(t64Var);
                r58Var.setShowPreview(true);
                cqbVar.c = t64Var.get();
                y0(cqbVar, null, false);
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
            r58Var.setValueOverride(t64Var);
            r58Var.setShowPreview(true);
            cqbVar.c = t64Var.get();
            y0(cqbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(cqb cqbVar, Integer num, boolean z) {
        cqb cqbVar2 = this.b1;
        if (cqbVar2 != cqbVar) {
            cqbVar2.a = cqbVar.a;
            cqbVar2.b = cqbVar.b;
            cqbVar2.c = cqbVar.c;
            int i = this.g1;
            nf8.e(i).h(cqbVar.a, true);
            nf8.e(i).j(cqbVar.c);
        }
        int i2 = cqbVar.a;
        i58 i58Var = this.p0;
        i58Var.setColor(i2);
        i58Var.setBrushSize(cqbVar.c);
        int i3 = cqbVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            k58 k58Var = this.u0;
            if (k58Var != null) {
                k58Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new c64(this, num, i3, b));
            duration.start();
        }
        e74 e74Var = this.k0;
        if (e74Var instanceof pvb) {
            if (this.K1) {
                return;
            }
            ((pvb) e74Var).setSwatch(new cqb(cqbVar.b, cqbVar.c, cqbVar.a));
            return;
        }
        if (z) {
            if (e74Var instanceof kk6) {
                ((kk6) e74Var).setColor(cqbVar.a);
                ((kk6) this.k0).setType(3);
            } else if (e74Var instanceof n7d) {
                ((n7d) e74Var).setColor(cqbVar.a);
                ((n7d) this.k0).setType(3);
            } else if (e74Var instanceof gd6) {
                ((gd6) e74Var).setColor(cqbVar.a);
                ((gd6) this.k0).setType(0);
            }
        }
    }

    @Override // y38
    public final void z() {
        H0(new r48(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(cqb cqbVar) {
        y0(cqbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
