// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lr9 extends FrameLayout implements oxb {
    public final LinearLayout E;
    public final ImageView F;
    public final xk3 G;
    public final jyb H;
    public final FrameLayout I;
    public final db9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final lp9 P;
    public final lp9 Q;
    public final lp9 R;
    public final lp9 S;
    public final lp9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final m92 a;
    public boolean a0;
    public final rxb b;
    public int b0;
    public final View c;
    public int c0;
    public final View d;
    public boolean d0;
    public final FrameLayout e;
    public final GradientDrawable e0;
    public final ImageView f;
    public final GradientDrawable f0;
    public final ArrayList g0;
    public final LinearLayout h;
    public final ArrayList h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public int l0;
    public boolean m0;
    public final ImageView n;
    public int n0;
    public boolean o0;
    public final ImageView r;
    public final FrameLayout s;
    public final FrameLayout w;
    public final LinearLayout x;
    public final p02 y;

    public lr9(Context context, final m92 m92Var) {
        super(context);
        this.L = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.U = new ArrayList();
        this.V = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W = arrayList;
        this.b0 = -1;
        this.c0 = 0;
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.a = m92Var;
        rxb rxbVar = m92Var.a.c;
        this.b = rxbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = vxb.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{vxb.u0(i, rxbVar), vxb.p1(0.0f, vxb.u0(i, rxbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, x2f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{vxb.p1(0.0f, vxb.u0(i, rxbVar)), vxb.u0(i, rxbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, x2f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, x2f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = vxb.Hl;
        int u0 = vxb.u0(i2, rxbVar);
        int u02 = vxb.u0(i2, rxbVar);
        int i3 = vxb.c6;
        Drawable W = vxb.W(u0, vxb.s(u02, vxb.u0(i3, rxbVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView, i2, W);
        imageView.setBackground(new op9(W));
        int i4 = vxb.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        xyb.s(imageView, i4, rxbVar, mode);
        h9f.a(imageView);
        imageView.setContentDescription(fi6.M0(2131754874, null));
        imageView.setOnClickListener(new f20(m92Var, (byte) 14));
        frameLayout.addView(imageView, x2f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Y = vxb.Y(bm.M(22.0f), vxb.u0(i2, rxbVar));
        f(linearLayout, i2, Y);
        linearLayout.setBackground(new op9(Y));
        frameLayout.addView(linearLayout, x2f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        tv9 c0 = vxb.c0(vxb.u0(i3, rxbVar), 1, -1);
        tyb M = xyb.M(i3);
        imageView2.setBackground(c0);
        xyb.j(imageView2, c0, null, M, rxbVar);
        xyb.s(imageView2, i4, rxbVar, mode);
        h9f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                m92 m92Var2 = m92Var;
                switch (b2) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, x2f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        tv9 c02 = vxb.c0(vxb.u0(i3, rxbVar), 1, -1);
        tyb M2 = xyb.M(i3);
        imageView3.setBackground(c02);
        xyb.j(imageView3, c02, null, M2, rxbVar);
        xyb.s(imageView3, i4, rxbVar, mode);
        h9f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, x2f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, x2f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, x2f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout3.addView(linearLayout2, x2f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        xyb.s(imageView4, i4, rxbVar, mode);
        Drawable W2 = vxb.W(vxb.u0(i2, rxbVar), vxb.s(vxb.u0(i2, rxbVar), vxb.u0(i3, rxbVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView4, i2, W2);
        imageView4.setBackground(new op9(W2));
        linearLayout2.addView(imageView4, x2f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        h9f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Y2 = vxb.Y(bm.M(22.0f), vxb.u0(i, rxbVar));
        f(frameLayout5, i, Y2);
        frameLayout5.setBackground(new op9(Y2));
        frameLayout4.addView(frameLayout5, x2f.e(-2, 44, 81));
        tc4 tc4Var = new tc4(context, (byte) 2);
        tc4Var.setClipToOutline(true);
        tc4Var.setOutlineProvider(new sj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        tc4Var.addView(linearLayout3);
        frameLayout5.addView(tc4Var, x2f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.y = p02Var;
        p02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        xyb.s(p02Var, i4, rxbVar, mode);
        tv9 W3 = vxb.W(vxb.u0(i, rxbVar), vxb.u0(i3, rxbVar), bm.M(20.0f), bm.M(20.0f));
        tyb M3 = xyb.M(i);
        tyb M4 = xyb.M(i3);
        p02Var.setBackground(W3);
        xyb.j(p02Var, W3, M3, M4, rxbVar);
        p02Var.j(n02.e, false);
        linearLayout3.addView(p02Var, x2f.r(38, 38, 16));
        h9f.a(p02Var);
        p02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        p02Var.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        a(R.drawable.iv_text, 1, false);
        a(R.drawable.iv_lists, 2, true);
        a(R.drawable.iv_table, 4, true);
        a(R.drawable.iv_math, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.F = imageView5;
        imageView5.setImageResource(R.drawable.outline_poll_attach_24);
        imageView5.setScaleType(scaleType);
        xyb.s(imageView5, i4, rxbVar, mode);
        tv9 W4 = vxb.W(vxb.u0(i, rxbVar), vxb.u0(i3, rxbVar), bm.M(20.0f), bm.M(20.0f));
        tyb M5 = xyb.M(i);
        tyb M6 = xyb.M(i3);
        imageView5.setBackground(W4);
        xyb.j(imageView5, W4, M5, M6, rxbVar);
        linearLayout3.addView(imageView5, x2f.t(38, 38, 16, 2, 0, 0, 0));
        h9f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, x2f.l(1.0f, 0, 44));
        jyb jybVar = new jyb((byte) 13, context, this);
        this.H = jybVar;
        jybVar.setOrientation(0);
        jybVar.setClipToPadding(false);
        jybVar.setClipChildren(false);
        jybVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(jybVar, x2f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(frameLayout6, x2f.e(80, 60, 81));
        db9 db9Var = new db9(context);
        this.J = db9Var;
        db9Var.f(R.raw.group_pip_delete_icon, bm.M(16.0f), bm.M(16.0f), null);
        ab9 animatedDrawable = db9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        db9Var.setScaleType(scaleType);
        db9Var.setColorFilter(new PorterDuffColorFilter(vxb.u0(i4, rxbVar), mode));
        Drawable Y3 = vxb.Y(bm.M(22.0f), vxb.u0(i2, rxbVar));
        f(db9Var, i2, Y3);
        db9Var.setBackground(new op9(Y3));
        frameLayout6.addView(db9Var, x2f.e(-1, -1, ov7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Y4 = vxb.Y(bm.M(22.0f), vxb.u0(i2, rxbVar));
        f(frameLayout7, i2, Y4);
        frameLayout7.setBackground(new op9(Y4));
        jybVar.addView(frameLayout7, x2f.c(44.0f, -2));
        kr9 kr9Var = new kr9(this, context, (byte) 0);
        kr9Var.setHorizontalScrollBarEnabled(false);
        kr9Var.setClipToOutline(true);
        kr9Var.setOutlineProvider(new sj((byte) 16));
        frameLayout7.addView(kr9Var, x2f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        kr9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        lp9 lp9Var = new lp9(R.drawable.iv_quote, rxbVar, context);
        this.T = lp9Var;
        lp9Var.c(i2);
        lp9Var.setContentDescription(fi6.M0(2131746082, null));
        final byte b6 = 0;
        lp9Var.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(lp9Var, x2f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        lp9 lp9Var2 = new lp9(R.drawable.iv_button, rxbVar, context);
        this.Q = lp9Var2;
        lp9Var2.c(i2);
        lp9Var2.setContentDescription(fi6.M0(2131745650, null));
        final byte b7 = 1;
        lp9Var2.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(lp9Var2, x2f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable Y5 = vxb.Y(bm.M(22.0f), vxb.u0(i2, rxbVar));
        f(linearLayout5, i2, Y5);
        linearLayout5.setBackground(new op9(Y5));
        jybVar.addView(linearLayout5, x2f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        lp9 lp9Var3 = new lp9(R.drawable.media_link_24, rxbVar, context);
        this.P = lp9Var3;
        lp9Var3.c(i2);
        lp9Var3.setContentDescription(fi6.M0(2131751703, null));
        final byte b8 = 2;
        lp9Var3.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(lp9Var3, x2f.r(38, 38, 16));
        lp9 lp9Var4 = new lp9(R.drawable.msg_calendar2, rxbVar, context);
        this.R = lp9Var4;
        lp9Var4.c(i2);
        lp9Var4.setContentDescription(fi6.M0(2131754857, null));
        final byte b9 = 3;
        lp9Var4.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(lp9Var4, x2f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable Y6 = vxb.Y(bm.M(22.0f), vxb.u0(i2, rxbVar));
        f(linearLayout6, i2, Y6);
        linearLayout6.setBackground(new op9(Y6));
        jybVar.addView(linearLayout6, x2f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        lp9 lp9Var5 = new lp9(R.drawable.iv_math, rxbVar, context);
        this.S = lp9Var5;
        lp9Var5.c(i2);
        lp9Var5.d();
        arrayList.add(lp9Var5);
        lp9Var5.setContentDescription(fi6.M0(2131754859, null));
        final byte b10 = 4;
        lp9Var5.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(lp9Var5, x2f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable Y7 = vxb.Y(bm.M(22.0f), vxb.u0(i2, rxbVar));
        f(linearLayout7, i2, Y7);
        linearLayout7.setBackground(new op9(Y7));
        jybVar.addView(linearLayout7, 0, x2f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        lp9 lp9Var6 = new lp9(R.drawable.input_ai, rxbVar, context);
        lp9Var6.setImageDrawable(new sc(context));
        lp9Var6.c(i2);
        lp9Var6.setContentDescription(fi6.M0(2131755003, null));
        final byte b11 = 5;
        lp9Var6.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(lp9Var6, x2f.r(38, 38, 16));
        xk3 xk3Var = new xk3(this, context, rxbVar);
        this.G = xk3Var;
        int i5 = vxb.Je;
        Drawable Y8 = vxb.Y(bm.M(22.0f), vxb.u0(i5, rxbVar));
        f(xk3Var, i5, Y8);
        xk3Var.setBackground(new op9(Y8));
        h9f.a(xk3Var);
        linearLayout2.addView(xk3Var, x2f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        xk3Var.setContentDescription("Send");
        final byte b12 = 6;
        xk3Var.setOnClickListener(new View.OnClickListener() { // from class: hr9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        xq9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        tp9 tp9Var = m92Var2.a.K.S3;
                        if (tp9Var != null) {
                            tp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        tp9 tp9Var2 = m92Var2.a.K.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new nn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.r0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        break;
                }
            }
        });
        xk3Var.setOnLongClickListener(new yt(m92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        lp9 lp9Var = new lp9(i, this.b, linearLayout.getContext());
        lp9Var.c(vxb.X5);
        if (z) {
            lp9Var.d();
            this.W.add(lp9Var);
        }
        lp9Var.setTag(Integer.valueOf(i2));
        lp9Var.setContentDescription(pp9.e0(i2));
        lp9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.U.add(lp9Var);
        linearLayout.addView(lp9Var, x2f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        lp9 lp9Var = new lp9(i, this.b, getContext());
        lp9Var.c(vxb.Hl);
        if (z) {
            lp9Var.d();
            this.W.add(lp9Var);
        }
        lp9Var.setTag(Integer.valueOf(i2));
        lp9Var.setContentDescription(pp9.g0(i2));
        lp9Var.setOnClickListener(new View.OnClickListener() { // from class: ir9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lr9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(lp9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(lp9Var, x2f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lp9 lp9Var = (lp9) obj;
            int intValue = ((Integer) lp9Var.getTag()).intValue();
            lp9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                lp9Var.setEnabled(z5);
            }
        }
        lp9 lp9Var2 = this.P;
        lp9Var2.setSelected(z);
        lp9 lp9Var3 = this.R;
        lp9Var3.setSelected(z2);
        lp9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        lp9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            lp9 lp9Var = (lp9) obj;
            boolean z = i == ((Integer) lp9Var.getTag()).intValue();
            lp9Var.setSelected(z);
            if (!z || i2 == 0) {
                lp9Var.a();
            } else {
                lp9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        db9 db9Var = this.J;
        if (z2) {
            db9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(f73.h).start();
        } else {
            db9Var.animate().cancel();
            db9Var.setScaleX(f);
            db9Var.setScaleY(f);
        }
        db9Var.setColorFilter(new PorterDuffColorFilter(vxb.u0(z ? vxb.k7 : vxb.A6, this.b), PorterDuff.Mode.SRC_IN));
        ab9 animatedDrawable = db9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.b0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public final void f(View view, int i, Drawable drawable) {
        this.g0.add(view);
        this.h0.add(drawable);
        this.i0.add(Integer.valueOf(i));
        rxb rxbVar = this.b;
        this.j0.add(Integer.valueOf(vxb.u0(i, rxbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? vxb.s(vxb.u0(i, rxbVar), vxb.u0(vxb.c6, rxbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        jyb jybVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : bm.M(30.0f)).setDuration(420L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: jr9
                public final /* synthetic */ lr9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    lr9 lr9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lr9Var.b0 != 0) {
                                lr9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (lr9Var.b0 != 1) {
                                lr9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (lr9Var.b0 != 2) {
                                lr9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            jybVar.setVisibility(0);
            jybVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : bm.M(30.0f)).setDuration(420L).setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: jr9
                public final /* synthetic */ lr9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    lr9 lr9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lr9Var.b0 != 0) {
                                lr9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (lr9Var.b0 != 1) {
                                lr9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (lr9Var.b0 != 2) {
                                lr9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: jr9
                public final /* synthetic */ lr9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    lr9 lr9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lr9Var.b0 != 0) {
                                lr9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (lr9Var.b0 != 1) {
                                lr9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (lr9Var.b0 != 2) {
                                lr9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        linearLayout.setAlpha(i == 0 ? 1.0f : 0.0f);
        linearLayout.setScaleX(i == 0 ? 1.0f : 0.8f);
        linearLayout.setScaleY(i == 0 ? 1.0f : 0.8f);
        linearLayout.setTranslationY(i == 0 ? 0.0f : bm.M(30.0f));
        jybVar.setVisibility(i == 1 ? 0 : 8);
        jybVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        jybVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        jybVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        jybVar.setTranslationY(i == 1 ? 0.0f : bm.M(30.0f));
        frameLayout.setVisibility(i != 2 ? (byte) 8 : (byte) 0);
        frameLayout.setAlpha(i == 2 ? 1.0f : 0.0f);
        frameLayout.setScaleX(i == 2 ? 1.0f : 0.8f);
        frameLayout.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public ImageView getAddButton() {
        return this.F;
    }

    public FrameLayout getBottomContainer() {
        return this.s;
    }

    public FrameLayout getBottomInnerContainer() {
        return this.w;
    }

    public LinearLayout getBottomPanel() {
        return this.x;
    }

    public View getEmojiButton() {
        return this.y;
    }

    public i02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        n02 n02Var = z ? n02.d : n02.e;
        p02 p02Var = this.y;
        p02Var.j(n02Var, true);
        p02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lp9) obj).setPremiumLocked(z);
        }
    }

    public void setQuoteState(boolean z) {
        this.T.setSelected(z);
    }

    public void setSelectedBlockType(int i) {
        d(i, 0);
    }

    public void setSendEditing(boolean z) {
        this.G.setResourceId(z ? R.drawable.input_done : R.drawable.send_plane_24);
    }

    public void setSendEnabled(boolean z) {
        xk3 xk3Var = this.G;
        if (xk3Var.isEnabled() == z) {
            return;
        }
        xk3Var.setEnabled(z);
        zs8.t(xk3Var.animate(), z ? 1.0f : 0.5f, 150L);
    }

    public void setSendLoading(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        this.G.invalidate();
    }

    public void setTopButtonsOffset(int i) {
        LinearLayout linearLayout = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.topMargin != i) {
            layoutParams.topMargin = i;
            linearLayout.setLayoutParams(layoutParams);
        }
        ImageView imageView = this.f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (layoutParams2.topMargin != i) {
            layoutParams2.topMargin = i;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    public void setTopButtonsTranslationY(float f) {
        this.h.setTranslationY(f);
        this.f.setTranslationY(f);
    }

    public void setTopGradientVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }

    public void setTopPanelVisible(boolean z) {
        this.e.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:3:0x0007, B:5:0x0011, B:8:0x003a, B:10:0x0040, B:13:0x005c, B:15:0x0072, B:16:0x0078, B:18:0x0084, B:20:0x00a1, B:22:0x00aa, B:24:0x00b4, B:30:0x008f, B:32:0x009b, B:37:0x00be, B:39:0x00c2, B:40:0x00c7, B:42:0x00cf, B:46:0x00d3, B:49:0x00c5, B:51:0x0015, B:53:0x001e, B:54:0x0029, B:56:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7 A[ADDED_TO_REGION, SYNTHETIC] */
    @Override // oxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        rxb rxbVar = this.b;
        try {
            int u0 = vxb.u0(vxb.X5, rxbVar);
            if (!this.m0 || u0 != this.l0) {
                this.m0 = true;
                this.l0 = u0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, vxb.p1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{vxb.p1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = vxb.u0(((Integer) this.i0.get(i)).intValue(), rxbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int s = vxb.s(u02, vxb.u0(vxb.c6, rxbVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        vxb.F1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        vxb.F1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    vxb.A1(u02, drawable);
                    z = true;
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z) {
                        view.invalidate();
                    }
                } else {
                    z = false;
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z) {
                    }
                }
            }
            db9 db9Var = this.J;
            if (db9Var != null) {
                int u03 = vxb.u0(this.d0 ? vxb.k7 : vxb.A6, rxbVar);
                if (this.o0 && u03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = u03;
                db9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
