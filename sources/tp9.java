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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class tp9 extends FrameLayout implements kvb {
    public final LinearLayout E;
    public final ImageView F;
    public final hk3 G;
    public final gwb H;
    public final FrameLayout I;
    public final g99 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final un9 P;
    public final un9 Q;
    public final un9 R;
    public final un9 S;
    public final un9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final k92 a;
    public boolean a0;
    public final nvb b;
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
    public final o02 y;

    public tp9(Context context, final k92 k92Var) {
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
        this.a = k92Var;
        nvb nvbVar = k92Var.a.c;
        this.b = nvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = svb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{svb.w0(i, nvbVar), svb.r1(0.0f, svb.w0(i, nvbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, n0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{svb.r1(0.0f, svb.w0(i, nvbVar)), svb.w0(i, nvbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, n0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, n0f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = svb.Nl;
        int w0 = svb.w0(i2, nvbVar);
        int w02 = svb.w0(i2, nvbVar);
        int i3 = svb.i6;
        Drawable Z = svb.Z(w0, svb.v(w02, svb.w0(i3, nvbVar)), ul.M(22.0f), ul.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new xn9(Z));
        int i4 = svb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i4, nvbVar, mode);
        b7f.a(imageView);
        imageView.setContentDescription(fg6.M0(2131754874, null));
        imageView.setOnClickListener(new b20(k92Var, (byte) 14));
        frameLayout.addView(imageView, n0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = svb.b0(ul.M(22.0f), svb.w0(i2, nvbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new xn9(b0));
        frameLayout.addView(linearLayout, n0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
        mwb M = qwb.M(i3);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M, nvbVar);
        qwb.s(imageView2, i4, nvbVar, mode);
        b7f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                k92 k92Var2 = k92Var;
                switch (b2) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, n0f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        kg0 f02 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
        mwb M2 = qwb.M(i3);
        imageView3.setBackground(f02);
        qwb.j(imageView3, f02, null, M2, nvbVar);
        qwb.s(imageView3, i4, nvbVar, mode);
        b7f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, n0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, n0f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, n0f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout3.addView(linearLayout2, n0f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new rc(context));
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, i4, nvbVar, mode);
        Drawable Z2 = svb.Z(svb.w0(i2, nvbVar), svb.v(svb.w0(i2, nvbVar), svb.w0(i3, nvbVar)), ul.M(22.0f), ul.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new xn9(Z2));
        linearLayout2.addView(imageView4, n0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        b7f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = svb.b0(ul.M(22.0f), svb.w0(i, nvbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new xn9(b02));
        frameLayout4.addView(frameLayout5, n0f.e(-2, 44, 81));
        cc4 cc4Var = new cc4(context, (byte) 2);
        cc4Var.setClipToOutline(true);
        cc4Var.setOutlineProvider(new mj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        cc4Var.addView(linearLayout3);
        frameLayout5.addView(cc4Var, n0f.c(-1.0f, -1));
        o02 o02Var = new o02(context, 24);
        this.y = o02Var;
        o02Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        qwb.s(o02Var, i4, nvbVar, mode);
        kg0 Z3 = svb.Z(svb.w0(i, nvbVar), svb.w0(i3, nvbVar), ul.M(20.0f), ul.M(20.0f));
        mwb M3 = qwb.M(i);
        mwb M4 = qwb.M(i3);
        o02Var.setBackground(Z3);
        qwb.j(o02Var, Z3, M3, M4, nvbVar);
        o02Var.j(m02.e, false);
        linearLayout3.addView(o02Var, n0f.r(38, 38, 16));
        b7f.a(o02Var);
        o02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        o02Var.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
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
        qwb.s(imageView5, i4, nvbVar, mode);
        kg0 Z4 = svb.Z(svb.w0(i, nvbVar), svb.w0(i3, nvbVar), ul.M(20.0f), ul.M(20.0f));
        mwb M5 = qwb.M(i);
        mwb M6 = qwb.M(i3);
        imageView5.setBackground(Z4);
        qwb.j(imageView5, Z4, M5, M6, nvbVar);
        linearLayout3.addView(imageView5, n0f.t(38, 38, 16, 2, 0, 0, 0));
        b7f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, n0f.l(1.0f, 0, 44));
        gwb gwbVar = new gwb((byte) 14, context, this);
        this.H = gwbVar;
        gwbVar.setOrientation(0);
        gwbVar.setClipToPadding(false);
        gwbVar.setClipChildren(false);
        gwbVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout2.addView(gwbVar, n0f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout2.addView(frameLayout6, n0f.e(80, 60, 81));
        g99 g99Var = new g99(context);
        this.J = g99Var;
        g99Var.f(R.raw.group_pip_delete_icon, ul.M(16.0f), ul.M(16.0f), null);
        d99 animatedDrawable = g99Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        g99Var.setScaleType(scaleType);
        g99Var.setColorFilter(new PorterDuffColorFilter(svb.w0(i4, nvbVar), mode));
        Drawable b03 = svb.b0(ul.M(22.0f), svb.w0(i2, nvbVar));
        f(g99Var, i2, b03);
        g99Var.setBackground(new xn9(b03));
        frameLayout6.addView(g99Var, n0f.e(-1, -1, yt7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = svb.b0(ul.M(22.0f), svb.w0(i2, nvbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new xn9(b04));
        gwbVar.addView(frameLayout7, n0f.c(44.0f, -2));
        sp9 sp9Var = new sp9(this, context, (byte) 0);
        sp9Var.setHorizontalScrollBarEnabled(false);
        sp9Var.setClipToOutline(true);
        sp9Var.setOutlineProvider(new mj((byte) 16));
        frameLayout7.addView(sp9Var, n0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        sp9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        un9 un9Var = new un9(R.drawable.iv_quote, nvbVar, context);
        this.T = un9Var;
        un9Var.c(i2);
        un9Var.setContentDescription(fg6.M0(2131746115, null));
        final byte b6 = 0;
        un9Var.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(un9Var, n0f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        un9 un9Var2 = new un9(R.drawable.iv_button, nvbVar, context);
        this.Q = un9Var2;
        un9Var2.c(i2);
        un9Var2.setContentDescription(fg6.M0(2131745683, null));
        final byte b7 = 1;
        un9Var2.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(un9Var2, n0f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        Drawable b05 = svb.b0(ul.M(22.0f), svb.w0(i2, nvbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new xn9(b05));
        gwbVar.addView(linearLayout5, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var3 = new un9(R.drawable.media_link_24, nvbVar, context);
        this.P = un9Var3;
        un9Var3.c(i2);
        un9Var3.setContentDescription(fg6.M0(2131751702, null));
        final byte b8 = 2;
        un9Var3.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(un9Var3, n0f.r(38, 38, 16));
        un9 un9Var4 = new un9(R.drawable.msg_calendar2, nvbVar, context);
        this.R = un9Var4;
        un9Var4.c(i2);
        un9Var4.setContentDescription(fg6.M0(2131754857, null));
        final byte b9 = 3;
        un9Var4.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(un9Var4, n0f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        Drawable b06 = svb.b0(ul.M(22.0f), svb.w0(i2, nvbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new xn9(b06));
        gwbVar.addView(linearLayout6, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var5 = new un9(R.drawable.iv_math, nvbVar, context);
        this.S = un9Var5;
        un9Var5.c(i2);
        un9Var5.d();
        arrayList.add(un9Var5);
        un9Var5.setContentDescription(fg6.M0(2131754859, null));
        final byte b10 = 4;
        un9Var5.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(un9Var5, n0f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        Drawable b07 = svb.b0(ul.M(22.0f), svb.w0(i2, nvbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new xn9(b07));
        gwbVar.addView(linearLayout7, 0, n0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        un9 un9Var6 = new un9(R.drawable.input_ai, nvbVar, context);
        un9Var6.setImageDrawable(new rc(context));
        un9Var6.c(i2);
        un9Var6.setContentDescription(fg6.M0(2131755003, null));
        final byte b11 = 5;
        un9Var6.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(un9Var6, n0f.r(38, 38, 16));
        hk3 hk3Var = new hk3(this, context, nvbVar);
        this.G = hk3Var;
        int i5 = svb.Pe;
        Drawable b08 = svb.b0(ul.M(22.0f), svb.w0(i5, nvbVar));
        f(hk3Var, i5, b08);
        hk3Var.setBackground(new xn9(b08));
        b7f.a(hk3Var);
        linearLayout2.addView(hk3Var, n0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        hk3Var.setContentDescription("Send");
        final byte b12 = 6;
        hk3Var.setOnClickListener(new View.OnClickListener() { // from class: pp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                k92 k92Var2 = k92Var;
                switch (b22) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        break;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        k92Var2.a.K.h4();
                        break;
                    case 3:
                        k92Var2.a.K.e4();
                        break;
                    case 4:
                        k92Var2.a.K.i4();
                        break;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        break;
                    case 10:
                        k92Var2.a.q0();
                        break;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        break;
                }
            }
        });
        hk3Var.setOnLongClickListener(new rt(k92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        un9 un9Var = new un9(i, this.b, linearLayout.getContext());
        un9Var.c(svb.d6);
        if (z) {
            un9Var.d();
            this.W.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(yn9.d0(i2));
        un9Var.setOnClickListener(new kb(this, i2, (byte) 6));
        this.U.add(un9Var);
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        un9 un9Var = new un9(i, this.b, getContext());
        un9Var.c(svb.Nl);
        if (z) {
            un9Var.d();
            this.W.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(yn9.f0(i2));
        un9Var.setOnClickListener(new View.OnClickListener() { // from class: qp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tp9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(un9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            un9 un9Var = (un9) obj;
            int intValue = ((Integer) un9Var.getTag()).intValue();
            un9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                un9Var.setEnabled(z5);
            }
        }
        un9 un9Var2 = this.P;
        un9Var2.setSelected(z);
        un9 un9Var3 = this.R;
        un9Var3.setSelected(z2);
        un9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        un9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            un9 un9Var = (un9) obj;
            boolean z = i == ((Integer) un9Var.getTag()).intValue();
            un9Var.setSelected(z);
            if (!z || i2 == 0) {
                un9Var.a();
            } else {
                un9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        g99 g99Var = this.J;
        if (z2) {
            g99Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(n63.h).start();
        } else {
            g99Var.animate().cancel();
            g99Var.setScaleX(f);
            g99Var.setScaleY(f);
        }
        g99Var.setColorFilter(new PorterDuffColorFilter(svb.w0(z ? svb.q7 : svb.G6, this.b), PorterDuff.Mode.SRC_IN));
        d99 animatedDrawable = g99Var.getAnimatedDrawable();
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
        nvb nvbVar = this.b;
        this.j0.add(Integer.valueOf(svb.w0(i, nvbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? svb.v(svb.w0(i, nvbVar), svb.w0(svb.i6, nvbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        gwb gwbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : ul.M(30.0f)).setDuration(420L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new Runnable(this) { // from class: rp9
                public final /* synthetic */ tp9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    tp9 tp9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tp9Var.b0 != 0) {
                                tp9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (tp9Var.b0 != 1) {
                                tp9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (tp9Var.b0 != 2) {
                                tp9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            gwbVar.setVisibility(0);
            gwbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : ul.M(30.0f)).setDuration(420L).setInterpolator(n63Var).withEndAction(new Runnable(this) { // from class: rp9
                public final /* synthetic */ tp9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    tp9 tp9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tp9Var.b0 != 0) {
                                tp9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (tp9Var.b0 != 1) {
                                tp9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (tp9Var.b0 != 2) {
                                tp9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(n63Var).withEndAction(new Runnable(this) { // from class: rp9
                public final /* synthetic */ tp9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    tp9 tp9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tp9Var.b0 != 0) {
                                tp9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (tp9Var.b0 != 1) {
                                tp9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (tp9Var.b0 != 2) {
                                tp9Var.I.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : ul.M(30.0f));
        gwbVar.setVisibility(i == 1 ? 0 : 8);
        gwbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        gwbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        gwbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        gwbVar.setTranslationY(i == 1 ? 0.0f : ul.M(30.0f));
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

    public h02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        m02 m02Var = z ? m02.d : m02.e;
        o02 o02Var = this.y;
        o02Var.j(m02Var, true);
        o02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((un9) obj).setPremiumLocked(z);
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
        hk3 hk3Var = this.G;
        if (hk3Var.isEnabled() == z) {
            return;
        }
        hk3Var.setEnabled(z);
        er8.s(hk3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // kvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        nvb nvbVar = this.b;
        try {
            int w0 = svb.w0(svb.d6, nvbVar);
            if (!this.m0 || w0 != this.l0) {
                this.m0 = true;
                this.l0 = w0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{w0, svb.r1(0.0f, w0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{svb.r1(0.0f, w0), w0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int w02 = svb.w0(((Integer) this.i0.get(i)).intValue(), nvbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = svb.v(w02, svb.w0(svb.i6, nvbVar));
                    if (w02 != ((Integer) arrayList3.get(i)).intValue()) {
                        svb.H1(drawable, w02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        svb.H1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(w02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (w02 != ((Integer) arrayList3.get(i)).intValue()) {
                    svb.C1(w02, drawable);
                    z = true;
                    arrayList3.set(i, Integer.valueOf(w02));
                    if (!z) {
                        view.invalidate();
                    }
                } else {
                    z = false;
                    arrayList3.set(i, Integer.valueOf(w02));
                    if (!z) {
                    }
                }
            }
            g99 g99Var = this.J;
            if (g99Var != null) {
                int w03 = svb.w0(this.d0 ? svb.q7 : svb.G6, nvbVar);
                if (this.o0 && w03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = w03;
                g99Var.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
